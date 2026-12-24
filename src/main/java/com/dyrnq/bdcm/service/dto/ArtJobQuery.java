package com.dyrnq.bdcm.service.dto;

import java.util.Objects;

public class ArtJobQuery {
    String artName;
    String artUrl;
    Long artId;
    Integer status;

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

    public Integer getStatus() {
        return this.status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtJobQuery)) {
            return false;
        }
        ArtJobQuery other = (ArtJobQuery) o;
        return Objects.equals(this.artName, other.artName)
                && Objects.equals(this.artUrl, other.artUrl)
                && Objects.equals(this.artId, other.artId)
                && Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.artName);
        result = 31 * result + Objects.hashCode(this.artUrl);
        result = 31 * result + Objects.hashCode(this.artId);
        result = 31 * result + Objects.hashCode(this.status);
        return result;
    }

    @Override
    public String toString() {
        return "ArtJobQuery(" + "artName=" + this.artName + ", artUrl=" + this.artUrl + ", artId=" + this.artId
                + ", status=" + this.status + ")";
    }

    public ArtJobQuery() {}
}
