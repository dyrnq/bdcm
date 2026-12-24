package com.dyrnq.bdcm;

import java.io.Serializable;
import java.util.Objects;
import org.noear.solon.annotation.BindProps;
import org.noear.solon.annotation.Configuration;

@Configuration
@BindProps(prefix = "repo")
public class RepoProps implements Serializable {
    private String type;
    private String externalUrl;
    private RepoLocal local = new RepoLocal();
    private RepoS3 s3 = new RepoS3();

    public static class RepoS3 implements Serializable {
        private String endpoint;
        private String accessKey;
        private String secretKey;
        private String bucket;

        public String getEndpoint() {
            return this.endpoint;
        }

        public void setEndpoint(String endpoint) {
            this.endpoint = endpoint;
        }

        public String getAccessKey() {
            return this.accessKey;
        }

        public void setAccessKey(String accessKey) {
            this.accessKey = accessKey;
        }

        public String getSecretKey() {
            return this.secretKey;
        }

        public void setSecretKey(String secretKey) {
            this.secretKey = secretKey;
        }

        public String getBucket() {
            return this.bucket;
        }

        public void setBucket(String bucket) {
            this.bucket = bucket;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof RepoS3)) {
                return false;
            }
            RepoS3 other = (RepoS3) o;
            return Objects.equals(this.endpoint, other.endpoint)
                    && Objects.equals(this.accessKey, other.accessKey)
                    && Objects.equals(this.secretKey, other.secretKey)
                    && Objects.equals(this.bucket, other.bucket);
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.endpoint);
            result = 31 * result + Objects.hashCode(this.accessKey);
            result = 31 * result + Objects.hashCode(this.secretKey);
            result = 31 * result + Objects.hashCode(this.bucket);
            return result;
        }

        @Override
        public String toString() {
            return "RepoS3(" + "endpoint=" + this.endpoint + ", accessKey=" + this.accessKey + ", secretKey="
                    + this.secretKey + ", bucket=" + this.bucket + ")";
        }

        public RepoS3() {}

        public RepoS3(String endpoint, String accessKey, String secretKey, String bucket) {
            this.endpoint = endpoint;
            this.accessKey = accessKey;
            this.secretKey = secretKey;
            this.bucket = bucket;
        }
    }

    public static class RepoLocal implements Serializable {
        private String path;
        private String listen;
        private String additionalPrefixMapping;

        public String getPath() {
            return this.path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public String getListen() {
            return this.listen;
        }

        public void setListen(String listen) {
            this.listen = listen;
        }

        public String getAdditionalPrefixMapping() {
            return this.additionalPrefixMapping;
        }

        public void setAdditionalPrefixMapping(String additionalPrefixMapping) {
            this.additionalPrefixMapping = additionalPrefixMapping;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof RepoLocal)) {
                return false;
            }
            RepoLocal other = (RepoLocal) o;
            return Objects.equals(this.path, other.path)
                    && Objects.equals(this.listen, other.listen)
                    && Objects.equals(this.additionalPrefixMapping, other.additionalPrefixMapping);
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.path);
            result = 31 * result + Objects.hashCode(this.listen);
            result = 31 * result + Objects.hashCode(this.additionalPrefixMapping);
            return result;
        }

        @Override
        public String toString() {
            return "RepoLocal(" + "path=" + this.path + ", listen=" + this.listen + ", additionalPrefixMapping="
                    + this.additionalPrefixMapping + ")";
        }

        public RepoLocal() {}

        public RepoLocal(String path, String listen, String additionalPrefixMapping) {
            this.path = path;
            this.listen = listen;
            this.additionalPrefixMapping = additionalPrefixMapping;
        }
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getExternalUrl() {
        return this.externalUrl;
    }

    public void setExternalUrl(String externalUrl) {
        this.externalUrl = externalUrl;
    }

    public RepoLocal getLocal() {
        return this.local;
    }

    public void setLocal(RepoLocal local) {
        this.local = local;
    }

    public RepoS3 getS3() {
        return this.s3;
    }

    public void setS3(RepoS3 s3) {
        this.s3 = s3;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RepoProps)) {
            return false;
        }
        RepoProps other = (RepoProps) o;
        return Objects.equals(this.type, other.type)
                && Objects.equals(this.externalUrl, other.externalUrl)
                && Objects.equals(this.local, other.local)
                && Objects.equals(this.s3, other.s3);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.type);
        result = 31 * result + Objects.hashCode(this.externalUrl);
        result = 31 * result + Objects.hashCode(this.local);
        result = 31 * result + Objects.hashCode(this.s3);
        return result;
    }

    @Override
    public String toString() {
        return "RepoProps(" + "type=" + this.type + ", externalUrl=" + this.externalUrl + ", local=" + this.local
                + ", s3=" + this.s3 + ")";
    }

    public RepoProps() {}

    public RepoProps(String type, String externalUrl, RepoLocal local, RepoS3 s3) {
        this.type = type;
        this.externalUrl = externalUrl;
        this.local = local;
        this.s3 = s3;
    }
}
