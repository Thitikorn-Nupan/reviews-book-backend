package com.ttknp.reviewsbookbackendmodify.entities;

import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.IgnoreGenerateSQL;
import org.springframework.data.relational.core.mapping.Table;
import java.util.List;

@Table(name = "books")
public class Book {

    @IgnoreGenerateSQL
    private Long bid;
    private String title;
    private String description;
    private Double price;
    private String image; // "http://www.thitikorn-nupan.com/app/assets/image-reviews-book/1001.jpg"
    private Long btid;
    @IgnoreGenerateSQL
    private List<Review> reviews;
    @IgnoreGenerateSQL
    private Integer totalReviews;

    public Book() {
    }

    public Long getBid() {
        return bid;
    }

    public void setBid(Long bid) {
        this.bid = bid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Long getBtid() {
        return btid;
    }

    public void setBtid(Long btid) {
        this.btid = btid;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public Integer getTotalReviews() {
        return totalReviews;
    }

    public void setTotalReviews(Integer totalReviews) {
        this.totalReviews = totalReviews;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Book{");
        sb.append("bid=").append(bid);
        sb.append(", title='").append(title).append('\'');
        sb.append(", description='").append(description).append('\'');
        sb.append(", price=").append(price);
        sb.append(", image='").append(image).append('\'');
        sb.append(", btid=").append(btid);
        sb.append('}');
        return sb.toString();
    }
}
