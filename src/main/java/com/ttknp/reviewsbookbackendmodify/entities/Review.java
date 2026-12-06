package com.ttknp.reviewsbookbackendmodify.entities;

import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.IgnoreGenerateSQL;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "reviews")
public class Review {

    @IgnoreGenerateSQL
    private Long rid;
    private String comment;
    private Float rating;
    private Integer datetime;
    private Long bid;
    private Long uid;
    @IgnoreGenerateSQL
    private Book book;
    @IgnoreGenerateSQL
    private UserForSelect user;

    public Review() {

    }

    public Long getRid() {
        return rid;
    }

    public void setRid(Long rid) {
        this.rid = rid;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Float getRating() {
        return rating;
    }

    public void setRating(Float rating) {
        this.rating = rating;
    }

    public Integer getDatetime() {
        return datetime;
    }

    public void setDatetime(Integer datetime) {
        this.datetime = datetime;
    }

    public UserForSelect getUser() {
        return user;
    }

    public void setUser(UserForSelect user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Long getBid() {
        return bid;
    }

    public void setBid(Long bid) {
        this.bid = bid;
    }

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Review{");
        sb.append("rid=").append(rid);
        sb.append(", comment='").append(comment).append('\'');
        sb.append(", rating=").append(rating);
        sb.append(", datetime=").append(datetime);
        sb.append('}');
        return sb.toString();
    }
}
