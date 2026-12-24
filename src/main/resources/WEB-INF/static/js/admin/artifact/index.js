//var editor1 = ace.edit("editor1");
//editor1.setTheme("ace/theme/twilight");
//editor1.session.setMode("ace/mode/yaml");
//editor1.setFontSize(16);
//editor1.setOptions({
//    minLines: 20,
//    maxLines: Infinity
//});
//editor1.resize();

function escAttr(s) {
    if (s == null) return '';
    return String(s).replace(/&/g, '&amp;').replace(/"/g, '&quot;').replace(/'/g, '&#39;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
}

function cleanData(d){
    console.log(d)
    $('#addForm1 input, #addForm1 select, #addForm1 textarea, #addForm1 checkbox').val('');
    if( d === true ){
        $("#div_id").hide();
        $('#addForm1 input[name="u"]').val("update");
    }else{
        $('#addForm1 input[name="u"]').val("add");
        $("#div_id").show();
    }
    layui.form.render('select');
    layui.form.render('checkbox');

//    console.log($('#addForm1 input[name="autoJob"]').val())
    $('#addForm1 input[name="autoJob"]').prop('checked', true);

}

function addLink(d) {
    var addLink = d.id;
    let editBtn = '<button type="button" class="layui-btn layui-btn-normal layui-btn-xs" lay-event="edit">' + commonStr.edit + '</button>'
    let delBtn  = '<button type="button" class="layui-btn layui-btn-danger layui-btn-xs" lay-event="del">' + commonStr.del + '</button>'
    let copyBtn = '<button type="button" class="layui-btn layui-btn-normal layui-btn-xs" onclick="copyUrl(\'' + escAttr(d.url) + '\')">copy</button>'

    return editBtn+'&nbsp;'+delBtn+'&nbsp;'+copyBtn;
}

function copyUrl(url) {
    if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(url).then(function() {
            layer.msg(commonStr.copiedToClip);
        }).catch(function() {
            layer.msg(commonStr.copyFailed);
        });
    } else {
        // fallback for older browsers
        var textarea = document.createElement('textarea');
        textarea.value = url;
        textarea.style.position = 'fixed';
        textarea.style.opacity = '0';
        document.body.appendChild(textarea);
        textarea.select();
        try {
            document.execCommand('copy');
            layer.msg(commonStr.copiedToClip);
        } catch (e) {
            layer.msg(commonStr.copyFailed);
        }
        document.body.removeChild(textarea);
    }
}
function addLog(d) {
    if (typeof d !== 'undefined' && d !== null && typeof d.currentJobId !== 'undefined' && d.currentJobId !== null) {
        return '<button class="layui-btn layui-btn-normal layui-btn-xs" onclick="viewLog(\'' + d.currentJobId + '\')">log</button>'
    } else {
        return '';
    }
}

function viewLog(jobId) {
    window._currentLogJobId = jobId;
    var loadIdx = layer.load();
    var jobInfo = null;
    var jobLoad = $.ajax({
        type: 'GET',
        url: ctx + '/api/artJob/get',
        data: { id: jobId },
        dataType: 'json'
    });
    layui.jquery.ajax({
        type: 'GET',
        url: ctx + '/api/artJob/log/' + jobId,
        dataType: 'json'
    }).always(function(logRes) {
        $.when(jobLoad).done(function(jobRes) {
            layer.close(loadIdx);
            if (jobRes && jobRes.code == 200) {
                jobInfo = jobRes.data;
            }
            if (logRes && logRes.code == 200 && logRes.data && logRes.data.length > 0) {
                var logs = logRes.data;
                var html = '';
                html += '<div style="margin-bottom:10px"><button class="layui-btn layui-btn-xs layui-btn-normal" onclick="downloadLog()"><i class="layui-icon layui-icon-download-circle"></i> ' + commonStr.downloadLog + '</button></div>';
                html += '<div id="logContent">';
                for (var i = 0; i < logs.length; i++) {
                    html += '<pre style="margin:0;white-space:pre-wrap;word-break:break-all">' + escHtml(logs[i].log) + '</pre>';
                }
                html += '</div>';
                layer.open({
                    type: 1,
                    title: commonStr.logJobTitle + jobId,
                    area: ['900px', '600px'],
                    content: '<div style="padding:15px;max-height:550px;overflow:auto">' + html + '</div>',
                    shadeClose: true,
                    maxmin: true
                });
            } else {
                var summary = '';
                if (jobInfo) {
                    var statusMap = {0:commonStr.downloading,1:commonStr.done,2:commonStr.abnormal};
                    var statusText = statusMap[jobInfo.status] || jobInfo.status;
                    summary += '<div style="margin-bottom:15px;padding:10px;background:#f8f8f8;border-radius:4px">';
                    summary += '<div><b>' + commonStr.statusLabel + '</b>' + statusText + '</div>';
                    if (jobInfo.progress) summary += '<div><b>' + commonStr.progressLabel + '</b>' + jobInfo.progress + '</div>';
                    if (jobInfo.beginTime) summary += '<div><b>' + commonStr.beginTimeLabel + '</b>' + layui.util.toDateString(jobInfo.beginTime, 'yyyy-MM-dd HH:mm:ss') + '</div>';
                    if (jobInfo.endTime) summary += '<div><b>' + commonStr.endTimeLabel + '</b>' + layui.util.toDateString(jobInfo.endTime, 'yyyy-MM-dd HH:mm:ss') + '</div>';
                    summary += '</div>';
                }
                layer.open({
                    type: 1,
                    title: commonStr.logJobTitle + jobId,
                    area: ['600px', '400px'],
                    content: '<div style="padding:15px">' + summary + '<div style="text-align:center;padding:30px;color:#999">' + commonStr.noLog + '</div></div>',
                    shadeClose: true,
                    maxmin: true
                });
            }
        }).fail(function() {
            layer.close(loadIdx);
            layer.msg(commonStr.getLogFailed);
        });
    });
}

function downloadLog() {
    var rawText = '';
    var pres = document.querySelectorAll('#logContent pre');
    for (var i = 0; i < pres.length; i++) {
        rawText += pres[i].textContent + '\n';
    }
    if (!rawText) { layer.msg(commonStr.noLogContent); return; }
    var blob = new Blob([rawText], { type: 'text/plain;charset=utf-8' });
    var link = document.createElement('a');
    link.href = URL.createObjectURL(blob);
    link.download = 'log-job-' + (window._currentLogJobId || 'unknown') + '.txt';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(link.href);
}

function add_finalStatus(d) {
    if (typeof d !== 'undefined' && d !== null && typeof d.finalStatus !== 'undefined' && d.finalStatus!==null) {
        if (d.finalStatus == 1) {
            return commonStr.done;
        }else if(d.finalStatus == 2) {
            return commonStr.abnormal;
        }else {
            return d.finalStatus;
        }
    }else{
        return '';
    }
}

function formatFileSize(d) {
    if (typeof d !== 'undefined' && d !== null && typeof d.fileSize !== 'undefined' && d.fileSize !== null) {
        var size = d.fileSize;
        if (size < 1024) return size + ' B';
        if (size < 1024 * 1024) return (size / 1024).toFixed(1) + ' KB';
        if (size < 1024 * 1024 * 1024) return (size / (1024 * 1024)).toFixed(1) + ' MB';
        return (size / (1024 * 1024 * 1024)).toFixed(2) + ' GB';
    } else {
        return '-';
    }
}


layui.use(function(){

var layer = layui.layer;
var laypage = layui.laypage;
var table = layui.table;
var form = layui.form;
var upload = layui.upload;

var default_limit = localStorage.getItem('pageLimit');
if ('' == default_limit || null == default_limit || undefined == default_limit) {
    default_limit = cfg.pageLimit;
}

setTimeout(function() {

  // 发送ajax请求
  layui.jquery.ajax({
    type: "GET",
    url: ctx + '/api/system/jwtSecret',
    dataType: "json",
    success: function(data) {
      // 渲染数据到页面的div
      //console.log(data.data);
      try {
        //var jsonString = JSON.stringify(data.data, null, 2);
        if(data.code=='200'){
            var jsonString = data.data;
            layui.jquery("#jwtDiv").html(jsonString);
            layui.jquery("#jwtDiv").show();
        }
      } catch (error) {
        layui.jquery("#jwtDiv").hide();
      }
    }
  });
}, 3000);

layui.code({
    elem: '.code-demo',
    wordWrap: false,
    layout: ['code'],
    ln: false,
    lang: 'yaml',
    preview: false,
    header: true,
    text: {
      code: commonStr.multiLineFormat, // 默认:  </>
      preview: commonStr.previewTitle // 默认: Preview
    }
});

form.on('switch(demo-checkbox-filter)', function(data){
    var elem = data.elem; // 获得 checkbox 原始 DOM 对象
    var checked = elem.checked; // 获得 checkbox 选中状态
    var value = elem.value; // 获得 checkbox 值
    var othis = data.othis; // 获得 checkbox 元素被替换后的 jQuery 对象
    if(checked){
        $(elem).val("1");
    }else{
        $(elem).val("0");
    }
//    console.log('#########autoJob checked 状态: '+ elem.checked);
//    console.log('#########autoJob 值: '+ $(elem).val());
    layui.form.render('checkbox');
});

 form.on('submit(demo-table-search)', function(data){
     var field = data.field; // 获得表单字段
     // 执行搜索重载
     table.reload('demo', {
       page: {
         curr: 1 // 重新从第 1 页开始
       },
       where: field // 搜索的字段
     });
     return false; // 阻止默认 form 跳转
   });

 form.on('submit(demo-table-export)', function(data){
     window.open(ctx + '/api/artifact/export');
     return false;
   });

$('#add').click(function(){
    cleanData(false);
    layer.open({
        type: 1,
        area: ['800px', '600px'],
        title: 'Add',
        content : $('#windowDiv'),
        anim: 'slideRight',
        shade: 0.6, // 遮罩透明度
        shadeClose: true, // 点击遮罩区域，关闭弹层
        maxmin: true, // 允许全屏最小化
        skin: 'layui-layer-win10'
    });

});

$('#addOver').click(function(){
    let u = $('#addForm1 input[name="u"]').val();
    var formData = $('#addForm1').serializeArray();
    var fieldName = 'autoJob'; // 要判断的参数名
    $.each(formData, function() {
      if (this.name === fieldName) {
        //console.log('包含字段：' + fieldName);
        if ( $('#addForm1 input[name="autoJob"]').prop('checked') === false){
            this.value = '0';
        }else{
            this.value = '1';
        }
      }
    });
    var serializedData = formData.reduce(function(acc, curr) {
      return acc + (acc ? '&' : '') + curr.name + '=' + curr.value;
    }, '');

//    console.log(serializedData);
    $.ajax({
        type : 'POST',
        url: ctx + '/api/artifact/'+u,
        data : serializedData,
        dataType : 'json',
        success : function(data) {
            if(data.code=='200'){
                layer.closeAll();
                layer.msg(commonStr.success);
                table.reload('demo',{});
            } else {
                layer.msg(data.description);
            }
        },
        error : function() {
            layer.alert(commonStr.errorInfo);
        }
    });
});



$('#addOver3').click(function(){

    var formData = $('#addForm3').serialize();
    $.ajax({
        type : 'POST',
        url: ctx + '/api/artifact/batchAdd',
        data : formData,
        dataType : 'json',
        success : function(data) {
            if(data.code=='200'){
                layer.closeAll();
                layer.msg(data.data);
                table.reload('demo',{});
            } else {
                layer.msg(data.description);
            }
        },
        error : function() {
            layer.alert(commonStr.errorInfo);
        }
    });
});

    //执行一个 table 实例
    table.render({
        elem: '#demo'
        , height: 'full-30'
        , even: true
        , url: ctx + '/api/artifact' //数据接口
        , title: commonStr.userTable
        , page: true //开启分页
        , limit: default_limit
        , limits: cfg.pageLimits
        , toolbar: '#toolbarDemo' //开启工具栏，此处显示默认图标，可以自定义模板，详见文档
        , defaultToolbar: ['filter', 'exports', 'print', { //自定义头部工具栏右侧图标。如无需自定义，去除该参数即可
            title: commonStr.prompt
            , layEvent: 'LAYTABLE_TIPS'
            , icon: 'layui-icon-tips'
        }]
        , totalRow: false //开启合计行
        , cols: [[ //表头
            {type: 'checkbox', fixed: 'left'}
            , {field: 'id', title: 'id', width: 200, sort: true, fixed: 'left', totalRowText: commonStr.totalRow}
            , {field: 'name', title: 'name', width: 200}
            , {field: 'url', title: 'url', width: 300, sort: true}
            , {field: 'autoJob', title: 'auto',width: 50, templet: "<div>{{d.autoJob === 1 ? 'yes' : ''}}</div>", }
            , {field: 'lock', title: 'lock', templet: "<div>{{d.lock === 1 ? '" + commonStr.locked + "' : ''}}</div>", width: 50 }
            , {field: 'finalStatus', title: 'final', width: 80, templet: add_finalStatus}
            , {field: 'etag', title: 'etag'}
            , {field: 'fileSize', title: 'fileSize', width: 120, templet: formatFileSize }
            , {field: 'currentJobId', title: 'log', width: 50, templet: addLog}
            , {field: 'upstream', title: 'operation', fixed: 'right', templet: addLink}

//            , {field: 'insertTime', title: 'insert_time', sort: true, width: 300, templet: "<div>{{!d.insertTime?'-':layui.util.toDateString(d.insertTime, 'yyyy-MM-dd HH:mm:ss') }}</div>" }
//            , {field: 'updateTime', title: 'update_time', sort: true, width: 300, templet: "<div>{{!d.updateTime?'-':layui.util.toDateString(d.updateTime, 'yyyy-MM-dd HH:mm:ss') }}</div>" }


        ]]
        , done: function (res, curr, count){
            //如果是异步请求数据方式，res即为你接口返回的信息。
            //如果是直接赋值的方式，res即为：{data: [], count: 99} data为当前页数据、count为数据总长度
            //console.log(res);
            //得到当前页码
            //console.log(curr);
            //得到数据总量
            //console.log(count);


            // 获取配置项
            var thisOptions = table.getOptions('demo');
            //console.log(thisOptions);
            localStorage.setItem('pageLimit', thisOptions.limit);


            if(res.data && res.data.length == 0){
                if(curr>1){
                    toPage=curr-1;
                    //console.log(toPage);
                    table.reload('demo',{page: {curr:toPage}});
                }
            }
        }
        , response: {
            statusCode: 200
        }
        , parseData: function (res) { //将原始数据解析成 table 组件所规定的数据
            return {
                "code": res.code, //解析接口状态
                "msg": res.description, //解析提示文本
                "count": res.total, //解析数据长度
                "data": res.data //解析数据列表
            };
        }
    });

//头部工具条监听事件
    table.on('toolbar(test)', function (obj) {
        var checkStatus = table.checkStatus(obj.config.id);
        switch (obj.event) {
//            case 'getCheckData':
//                var dataX = checkStatus.data;
//                layer.alert(JSON.stringify(dataX));
//                break;
            case 'deleteSelected':
                var dataX = checkStatus.data;
                var allId = [];
                if (dataX.length === 0) {
                    layer.msg(commonStr.pleaseSelect);
                } else {
                    layer.confirm(commonStr.confirmBatchDelete, function(index) {
                        for (let i = 0; i < dataX.length; i++) {
                            const val = dataX[i];
                            if(val.id == "1"){
                                continue;//在id=1的情况下跳过剩余循环，直接进入id=2的循环。
                            }else{
                                allId.push(val.id)
                            }
                        }

                        $.ajax({
                            url: ctx + '/api/artifact/del',
                            type:'post',
                            contentType: 'application/json',
                            data: JSON.stringify({id: allId}),
                            success:function (data,statusText) {
                                if(data.code=='200'){
                                    table.reload('demo',{});
                                    layer.msg(commonStr.delSuccess);
                                }else{
                                    layer.msg(data.description);
                                }
                            },
                            'error':function () {
                                layer.msg(commonStr.errorInfo);
                            }
                        });
                        layer.close(index);
                    });

                }
                break;
            case 'add':
                cleanData(false);
                layer.open({
                    type: 1,
                    area: ['800px', '600px'],
                    title: 'Add',
                    content : $('#windowDiv'),
                    anim: 'slideRight',
                    shade: 0.6, // 遮罩透明度
                    shadeClose: true, // 点击遮罩区域，关闭弹层
                    maxmin: true, // 允许全屏最小化
                    skin: 'layui-layer-win10'
                });
                break;
            case 'batchAdd':
                cleanData(false);
                layer.open({
                    type: 1,
                    area: ['800px', '600px'],
                    title: 'Add',
                    content : $('#guideDiv'),
                    anim: 'slideRight',
                    shade: 0.6, // 遮罩透明度
                    shadeClose: true, // 点击遮罩区域，关闭弹层
                    maxmin: true, // 允许全屏最小化
                    skin: 'layui-layer-win10'
                });
                break;
            case 'more':
                var that = this;
                dropdown.render({
                    elem: that,
                    show: true,
                    data: [
                        {title: commonStr.del, id: 'del'},
                        {title: commonStr.autoE, id: 'enable'},
                        {title: commonStr.autoD, id: 'disable'},
                        {title: commonStr.download, id: 'download'},
                        {title: commonStr.reset, id: 'reset'},

                        ],
                    click: function(data, othis){
                        var dataX = table.checkStatus(obj.config.id).data;
                        var url = ctx + '/api/artifact/'+ data.id;
                        var confirmMsg = commonStr.confirm + ' ' + data.title +'?';
                        var allId = [];
                        if (dataX.length === 0) {
                            layer.msg(commonStr.pleaseSelect);
                        } else {
                            layer.confirm(confirmMsg , function(index) {
                                for (let i = 0; i < dataX.length; i++) {
                                    const val = dataX[i];
                                    allId.push(val.id);
                                }
                                $.ajax({
                                    url: url,
                                    type: 'post',
                                    contentType: 'application/json',
                                    data: JSON.stringify({id: allId}),
                                    success:function (data,statusText) {
                                    if(data.code=='200'){
                                        table.reload('demo',{});
                                        layer.msg(commonStr.success);
                                    }else{
                                        layer.msg(data.description);
                                    }
                                    },
                                    'error':function () {
                                        layer.msg(commonStr.errorInfo);
                                    }
                                });
                                layer.close(index);
                            });
                        }
                    },
                    align: 'right', // 右对齐弹出
                    style: 'box-shadow: 1px 1px 10px rgb(0 0 0 / 12%);' //设置额外样式
                })
                dropdown.reload(that,{});
              break;

        }

})




//工具条事件
    table.on('tool(test)', function(obj){ //注：tool 是工具条事件名，test 是 table 原始容器的属性 lay-filter="对应的值"
        var data = obj.data; //获得当前行数据
        var layEvent = obj.event; //获得 lay-event 对应的值（也可以是表头的 event 参数对应的值）
        var tr = obj.tr; //获得当前行 tr 的 DOM 对象（如果有的话）


        if(layEvent === 'detail'){ //查看

        } else if(layEvent === 'del'){ //删除

                layer.confirm(commonStr.confirmDel, function(index){

                    $.ajax({
                    url: ctx + '/api/artifact/del',
                    type: 'post',
                    contentType: 'application/json',
                    data: JSON.stringify({id: [obj.data.id] }),
                    success:function (data,statusText) {
                         if(data.code=='200'){
                             obj.del();
                             layer.msg(commonStr.delSuccess);

                         }else{
                             layer.msg(data.description);
                         }
                    },
                    'error':function () {
                        layer.msg(commonStr.errorInfo);
                    }
                    });

                    layer.close(index);
                });

        } else if (layEvent === 'edit'){

                //console.log(obj.data.id);
                cleanData(true);
                $.ajax({
                    url: ctx + '/api/artifact/get',
                    type:'post',
                    contentType: 'application/json',
                    data:JSON.stringify({id:obj.data.id}),
                    success:function (data,statusText) {


                        if(data.code=='200'){

                            //批量回添数据
                            $('#addForm1 input, #addForm1 select, #addForm1 textarea, #addForm1 checkbox').each(function() {
                              var elementName = $(this).attr('name');
                              if (elementName in data.data) { // 判断对象中是否有该属性
                                $(this).val(data.data[elementName]); // 将属性对应的值填充到表单元素中
                              }
                              if ( elementName == 'autoJob') {
                                if (data.data[elementName] == 1) {
                                    $(this).prop('checked', true);
                                }else {
                                    $(this).prop('checked', false);
                                }
                              }
                            });
                            layui.form.render('select');
                            layui.form.render('checkbox');

                            layer.open({
                                type: 1,
                                area: ['800px', '600px'],
                                title: 'Edit',
                                content : $('#windowDiv'),
                                anim: 'slideRight',
                                shade: 0.6, // 遮罩透明度
                                shadeClose: true, // 点击遮罩区域，关闭弹层
                                maxmin: true, // 允许全屏最小化
                                skin: 'layui-layer-win10'
                            });
                        }else{
                             layer.msg(data.description);
                        }
                    },
                    'error':function () {
                        layer.msg(commonStr.errorInfo);
                    }
                });
            }


    });

  //监听Tab切换
  element.on('tab(demo)', function(data){
    layer.tips(commonStr.switchedTip + ' ' + data.index + commonStr.colon + this.innerHTML, this, {
      tips: 1
    });
  });})
