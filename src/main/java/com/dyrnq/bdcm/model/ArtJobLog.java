package com.dyrnq.bdcm.model;

import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

@Table("art_job_log")
public class ArtJobLog {
    @Column("id")
    @PrimaryKey
    private Long id;

    @Column("art_job_id")
    private Long artJobId;

    @Column("log")
    private String log;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getArtJobId() {
        return this.artJobId;
    }

    public void setArtJobId(Long artJobId) {
        this.artJobId = artJobId;
    }

    public String getLog() {
        return this.log;
    }

    public void setLog(String log) {
        this.log = log;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtJobLog)) {
            return false;
        }
        ArtJobLog other = (ArtJobLog) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.artJobId, other.artJobId)
                && Objects.equals(this.log, other.log);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.artJobId);
        result = 31 * result + Objects.hashCode(this.log);
        return result;
    }

    @Override
    public String toString() {
        return "ArtJobLog(" + "id=" + this.id + ", artJobId=" + this.artJobId + ", log=" + this.log + ")";
    }

    public ArtJobLog() {}
}
