package com.dyrnq.bdcm;

import java.util.Objects;
import org.noear.solon.annotation.BindProps;
import org.noear.solon.annotation.Configuration;

@Configuration
@BindProps(prefix = "https-proxy")
public class HttpsProxy {
    private boolean enable;
    private String type;
    private String host;
    private int port;
    private String exclude;
    private String username;
    private String password;

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getHost() {
        return this.host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getPort() {
        return this.port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getExclude() {
        return this.exclude;
    }

    public void setExclude(String exclude) {
        this.exclude = exclude;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HttpsProxy)) {
            return false;
        }
        HttpsProxy other = (HttpsProxy) o;
        return this.enable == other.enable
                && Objects.equals(this.type, other.type)
                && Objects.equals(this.host, other.host)
                && this.port == other.port
                && Objects.equals(this.exclude, other.exclude)
                && Objects.equals(this.username, other.username)
                && Objects.equals(this.password, other.password);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + (this.enable ? 1 : 0);
        result = 31 * result + Objects.hashCode(this.type);
        result = 31 * result + Objects.hashCode(this.host);
        result = 31 * result + (int) this.port;
        result = 31 * result + Objects.hashCode(this.exclude);
        result = 31 * result + Objects.hashCode(this.username);
        result = 31 * result + Objects.hashCode(this.password);
        return result;
    }

    @Override
    public String toString() {
        return "HttpsProxy(" + "enable=" + this.enable + ", type=" + this.type + ", host=" + this.host + ", port="
                + this.port + ", exclude=" + this.exclude + ", username=" + this.username + ", password="
                + this.password + ")";
    }

    public HttpsProxy() {}
}
