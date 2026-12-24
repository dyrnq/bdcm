package com.dyrnq.bdcm.service.dto;

import com.dyrnq.bdcm.model.ArtJob;
import java.util.Objects;
import org.noear.wood.annotation.Column;

public class ArtJobView extends ArtJob {
    @Column("art_name")
    private String artName;

    @Column("art_url")
    private String artUrl;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtJobView)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        ArtJobView other = (ArtJobView) o;
        return Objects.equals(this.artName, other.artName) && Objects.equals(this.artUrl, other.artUrl);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(this.artName);
        result = 31 * result + Objects.hashCode(this.artUrl);
        return result;
    }

    @Override
    public String toString() {
        return "ArtJobView(" + "artName=" + this.artName + ", artUrl=" + this.artUrl + ")";
    }

    public ArtJobView() {}
}
