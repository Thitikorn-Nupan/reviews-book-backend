package com.ttknp.reviewsbookbackendmodify.entities;

import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.IgnoreGenerateSQL;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "users")
public class UserForSelect {

    @IgnoreGenerateSQL
    private Long uid;
    private String username;
    private String authorities;

    public UserForSelect() {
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

    public String getAuthorities() {
        return authorities;
    }

    public void setAuthorities(String authorities) {
        this.authorities = authorities;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("User{");
        sb.append("uid=").append(uid);
        sb.append(", username='").append(username).append('\'');
        sb.append(", authorities='").append(authorities).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
