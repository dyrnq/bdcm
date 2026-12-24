package com.dyrnq.bdcm.model;

import java.util.Date;
import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

@Table("artifact")
public class Artifact {
    @Column("id")
    @PrimaryKey
    private Long id;

    @Column("url")
    private String url;

    @Column("insert_time")
    private Date insertTime;

    @Column("update_time")
    private Date updateTime;

    @Column("final_status")
    private Integer finalStatus;

    @Column("name")
    private String name;

    @Column("_lock")
    private Integer lock;

    @Column("begin_lock")
    private Date beginLock;

    @Column("auto_job")
    private Integer autoJob;

    @Column("current_job_id")
    private Long currentJobId;

    @Column("etag")
    private String etag;

    @Column("file_size")
    private Long fileSize;

    @Column("last_modified")
    private String lastModified;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Date getInsertTime() {
        return this.insertTime;
    }

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getFinalStatus() {
        return this.finalStatus;
    }

    public void setFinalStatus(Integer finalStatus) {
        this.finalStatus = finalStatus;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getLock() {
        return this.lock;
    }

    public void setLock(Integer lock) {
        this.lock = lock;
    }

    public Date getBeginLock() {
        return this.beginLock;
    }

    public void setBeginLock(Date beginLock) {
        this.beginLock = beginLock;
    }

    public Integer getAutoJob() {
        return this.autoJob;
    }

    public void setAutoJob(Integer autoJob) {
        this.autoJob = autoJob;
    }

    public Long getCurrentJobId() {
        return this.currentJobId;
    }

    public void setCurrentJobId(Long currentJobId) {
        this.currentJobId = currentJobId;
    }

    public String getEtag() {
        return this.etag;
    }

    public void setEtag(String etag) {
        this.etag = etag;
    }

    public Long getFileSize() {
        return this.fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getLastModified() {
        return this.lastModified;
    }

    public void setLastModified(String lastModified) {
        this.lastModified = lastModified;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Artifact)) {
            return false;
        }
        Artifact other = (Artifact) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.url, other.url)
                && Objects.equals(this.insertTime, other.insertTime)
                && Objects.equals(this.updateTime, other.updateTime)
                && Objects.equals(this.finalStatus, other.finalStatus)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.lock, other.lock)
                && Objects.equals(this.beginLock, other.beginLock)
                && Objects.equals(this.autoJob, other.autoJob)
                && Objects.equals(this.currentJobId, other.currentJobId)
                && Objects.equals(this.etag, other.etag)
                && Objects.equals(this.fileSize, other.fileSize)
                && Objects.equals(this.lastModified, other.lastModified);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.url);
        result = 31 * result + Objects.hashCode(this.insertTime);
        result = 31 * result + Objects.hashCode(this.updateTime);
        result = 31 * result + Objects.hashCode(this.finalStatus);
        result = 31 * result + Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.lock);
        result = 31 * result + Objects.hashCode(this.beginLock);
        result = 31 * result + Objects.hashCode(this.autoJob);
        result = 31 * result + Objects.hashCode(this.currentJobId);
        result = 31 * result + Objects.hashCode(this.etag);
        result = 31 * result + Objects.hashCode(this.fileSize);
        result = 31 * result + Objects.hashCode(this.lastModified);
        return result;
    }

    @Override
    public String toString() {
        return "Artifact(" + "id=" + this.id + ", url=" + this.url + ", insertTime=" + this.insertTime + ", updateTime="
                + this.updateTime + ", finalStatus=" + this.finalStatus + ", name=" + this.name + ", lock=" + this.lock
                + ", beginLock=" + this.beginLock + ", autoJob=" + this.autoJob + ", currentJobId=" + this.currentJobId
                + ", etag=" + this.etag + ", fileSize=" + this.fileSize + ", lastModified=" + this.lastModified + ")";
    }

    public Artifact() {}
}
