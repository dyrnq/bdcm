package com.dyrnq.bdcm.service.dto;

import java.util.Objects;

public class ArtQuery {
    String artName;
    String artUrl;
    Long artId;
    Integer artAutoJob;
    Integer artLock;
    Integer finalStatus;

    public String getArtName() {
        return this.artName;
    }

    public void setArtName(String artName) {
        this.artName = artName;
    }

    public String getArtUrl() {
        return this.artUrl;
    }

    public void setArtUrl(String artUrl) {
        this.artUrl = artUrl;
    }

    public Long getArtId() {
        return this.artId;
    }

    public void setArtId(Long artId) {
        this.artId = artId;
    }

    public Integer getArtAutoJob() {
        return this.artAutoJob;
    }

    public void setArtAutoJob(Integer artAutoJob) {
        this.artAutoJob = artAutoJob;
    }

    public Integer getArtLock() {
        return this.artLock;
    }

    public void setArtLock(Integer artLock) {
        this.artLock = artLock;
    }

    public Integer getFinalStatus() {
        return this.finalStatus;
    }

    public void setFinalStatus(Integer finalStatus) {
        this.finalStatus = finalStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtQuery)) {
            return false;
        }
        ArtQuery other = (ArtQuery) o;
        return Objects.equals(this.artName, other.artName)
                && Objects.equals(this.artUrl, other.artUrl)
                && Objects.equals(this.artId, other.artId)
                && Objects.equals(this.artAutoJob, other.artAutoJob)
                && Objects.equals(this.artLock, other.artLock)
                && Objects.equals(this.finalStatus, other.finalStatus);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.artName);
        result = 31 * result + Objects.hashCode(this.artUrl);
        result = 31 * result + Objects.hashCode(this.artId);
        result = 31 * result + Objects.hashCode(this.artAutoJob);
        result = 31 * result + Objects.hashCode(this.artLock);
        result = 31 * result + Objects.hashCode(this.finalStatus);
        return result;
    }

    @Override
    public String toString() {
        return "ArtQuery(" + "artName=" + this.artName + ", artUrl=" + this.artUrl + ", artId=" + this.artId
                + ", artAutoJob=" + this.artAutoJob + ", artLock=" + this.artLock + ", finalStatus=" + this.finalStatus
                + ")";
    }

    public ArtQuery() {}
}
