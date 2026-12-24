package com.dyrnq.bdcm;

import java.util.List;
import java.util.Objects;
import org.noear.solon.annotation.BindProps;
import org.noear.solon.annotation.Configuration;

@Configuration
@BindProps(prefix = "grab")
public class GrabProps {
    //    private HostAndPort httpProxy = new HostAndPort();
    //    private HostAndPort httpsProxy = new HostAndPort();
    private ThreadPool threadPool = new ThreadPool();
    private List<KeyVal> httpHeaders;
    private int retry;
    private int retryInterval;
    private int connectTimeout;
    private int readTimeout;

    public static class KeyVal {
        String name;
        String value;

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof KeyVal)) {
                return false;
            }
            KeyVal other = (KeyVal) o;
            return Objects.equals(this.name, other.name) && Objects.equals(this.value, other.value);
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.name);
            result = 31 * result + Objects.hashCode(this.value);
            return result;
        }

        @Override
        public String toString() {
            return "KeyVal(" + "name=" + this.name + ", value=" + this.value + ")";
        }

        public KeyVal() {}

        public KeyVal(String name, String value) {
            this.name = name;
            this.value = value;
        }
    }

    //    @Data
    //    @AllArgsConstructor
    //    @NoArgsConstructor
    //    static
    //    public class HostAndPort {
    //        private boolean enable;
    //        private String host;
    //        private int port;
    //        private String exclude;
    //    }

    public static class ThreadPool {
        private String corePoolSize;
        private String maxPoolSize;
        private int queueCapacity;
        private int keepAliveSeconds;

        public String getCorePoolSize() {
            return this.corePoolSize;
        }

        public void setCorePoolSize(String corePoolSize) {
            this.corePoolSize = corePoolSize;
        }

        public String getMaxPoolSize() {
            return this.maxPoolSize;
        }

        public void setMaxPoolSize(String maxPoolSize) {
            this.maxPoolSize = maxPoolSize;
        }

        public int getQueueCapacity() {
            return this.queueCapacity;
        }

        public void setQueueCapacity(int queueCapacity) {
            this.queueCapacity = queueCapacity;
        }

        public int getKeepAliveSeconds() {
            return this.keepAliveSeconds;
        }

        public void setKeepAliveSeconds(int keepAliveSeconds) {
            this.keepAliveSeconds = keepAliveSeconds;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ThreadPool)) {
                return false;
            }
            ThreadPool other = (ThreadPool) o;
            return Objects.equals(this.corePoolSize, other.corePoolSize)
                    && Objects.equals(this.maxPoolSize, other.maxPoolSize)
                    && this.queueCapacity == other.queueCapacity
                    && this.keepAliveSeconds == other.keepAliveSeconds;
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.corePoolSize);
            result = 31 * result + Objects.hashCode(this.maxPoolSize);
            result = 31 * result + (int) this.queueCapacity;
            result = 31 * result + (int) this.keepAliveSeconds;
            return result;
        }

        @Override
        public String toString() {
            return "ThreadPool(" + "corePoolSize=" + this.corePoolSize + ", maxPoolSize=" + this.maxPoolSize
                    + ", queueCapacity=" + this.queueCapacity + ", keepAliveSeconds=" + this.keepAliveSeconds + ")";
        }

        public ThreadPool() {}

        public ThreadPool(String corePoolSize, String maxPoolSize, int queueCapacity, int keepAliveSeconds) {
            this.corePoolSize = corePoolSize;
            this.maxPoolSize = maxPoolSize;
            this.queueCapacity = queueCapacity;
            this.keepAliveSeconds = keepAliveSeconds;
        }
    }

    public ThreadPool getThreadPool() {
        return this.threadPool;
    }

    public void setThreadPool(ThreadPool threadPool) {
        this.threadPool = threadPool;
    }

    public List<KeyVal> getHttpHeaders() {
        return this.httpHeaders;
    }

    public void setHttpHeaders(List<KeyVal> httpHeaders) {
        this.httpHeaders = httpHeaders;
    }

    public int getRetry() {
        return this.retry;
    }

    public void setRetry(int retry) {
        this.retry = retry;
    }

    public int getRetryInterval() {
        return this.retryInterval;
    }

    public void setRetryInterval(int retryInterval) {
        this.retryInterval = retryInterval;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public void setConnectTimeout(int connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public void setReadTimeout(int readTimeout) {
        this.readTimeout = readTimeout;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GrabProps)) {
            return false;
        }
        GrabProps other = (GrabProps) o;
        return Objects.equals(this.threadPool, other.threadPool)
                && Objects.equals(this.httpHeaders, other.httpHeaders)
                && this.retry == other.retry
                && this.retryInterval == other.retryInterval
                && this.connectTimeout == other.connectTimeout
                && this.readTimeout == other.readTimeout;
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.threadPool);
        result = 31 * result + Objects.hashCode(this.httpHeaders);
        result = 31 * result + (int) this.retry;
        result = 31 * result + (int) this.retryInterval;
        result = 31 * result + (int) this.connectTimeout;
        result = 31 * result + (int) this.readTimeout;
        return result;
    }

    @Override
    public String toString() {
        return "GrabProps(" + "threadPool=" + this.threadPool + ", httpHeaders=" + this.httpHeaders + ", retry="
                + this.retry + ", retryInterval=" + this.retryInterval + ", connectTimeout=" + this.connectTimeout
                + ", readTimeout=" + this.readTimeout + ")";
    }

    public GrabProps() {}

    public GrabProps(
            ThreadPool threadPool,
            List<KeyVal> httpHeaders,
            int retry,
            int retryInterval,
            int connectTimeout,
            int readTimeout) {
        this.threadPool = threadPool;
        this.httpHeaders = httpHeaders;
        this.retry = retry;
        this.retryInterval = retryInterval;
        this.connectTimeout = connectTimeout;
        this.readTimeout = readTimeout;
    }
}
