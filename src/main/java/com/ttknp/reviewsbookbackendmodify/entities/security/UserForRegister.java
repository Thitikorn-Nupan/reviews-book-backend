package com.ttknp.reviewsbookbackendmodify.entities.security;

import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.IgnoreGenerateSQL;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "users")
public class UserForRegister {

    @IgnoreGenerateSQL
    private Long uid;
    private String username;
    private String password;
    @IgnoreGenerateSQL
    private String authorities;

    public UserForRegister() {
    }

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAuthorities() {
        return authorities;
    }

    public void setAuthorities(String authorities) {
        this.authorities = authorities;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("UserForRegister{");
        sb.append("uid=").append(uid);
        sb.append(", username='").append(username).append('\'');
        sb.append(", password='").append(password).append('\'');
        sb.append(", authorities='").append(authorities).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
