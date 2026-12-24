package com.dyrnq.bdcm.model;

import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

@Table("user")
public class User {
    @Column("id")
    @PrimaryKey
    private String id;

    @Column("name")
    private String name;

    @Column("pass")
    private String pass;

    @Column("email")
    private String email;

    @Column("phone")
    private String phone;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPass() {
        return this.pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        User other = (User) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.pass, other.pass)
                && Objects.equals(this.email, other.email)
                && Objects.equals(this.phone, other.phone);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.pass);
        result = 31 * result + Objects.hashCode(this.email);
        result = 31 * result + Objects.hashCode(this.phone);
        return result;
    }

    @Override
    public String toString() {
        return "User(" + "id=" + this.id + ", name=" + this.name + ", pass=" + this.pass + ", email=" + this.email
                + ", phone=" + this.phone + ")";
    }

    public User() {}
}
