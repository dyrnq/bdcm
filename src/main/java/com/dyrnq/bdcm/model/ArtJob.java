package com.dyrnq.bdcm.model;

import java.util.Date;
import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

@Table("art_job")
public class ArtJob {
    @Column("id")
    @PrimaryKey
    private Long id;

    @Column("art_id")
    private Long artId;

    @Column("user_id")
    private String userId;

    @Column("status")
    private Integer status;

    @Column("begin_time")
    private Date beginTime;

    @Column("end_time")
    private Date endTime;

    @Column("progress")
    private String progress;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getArtId() {
        return this.artId;
    }

    public void setArtId(Long artId) {
        this.artId = artId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Integer getStatus() {
        return this.status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getBeginTime() {
        return this.beginTime;
    }

    public void setBeginTime(Date beginTime) {
        this.beginTime = beginTime;
    }

    public Date getEndTime() {
        return this.endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getProgress() {
        return this.progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtJob)) {
            return false;
        }
        ArtJob other = (ArtJob) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.artId, other.artId)
                && Objects.equals(this.userId, other.userId)
                && Objects.equals(this.status, other.status)
                && Objects.equals(this.beginTime, other.beginTime)
                && Objects.equals(this.endTime, other.endTime)
                && Objects.equals(this.progress, other.progress);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.artId);
        result = 31 * result + Objects.hashCode(this.userId);
        result = 31 * result + Objects.hashCode(this.status);
        result = 31 * result + Objects.hashCode(this.beginTime);
        result = 31 * result + Objects.hashCode(this.endTime);
        result = 31 * result + Objects.hashCode(this.progress);
        return result;
    }

    @Override
    public String toString() {
        return "ArtJob(" + "id=" + this.id + ", artId=" + this.artId + ", userId=" + this.userId + ", status="
                + this.status + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", progress="
                + this.progress + ")";
    }

    public ArtJob() {}
}
