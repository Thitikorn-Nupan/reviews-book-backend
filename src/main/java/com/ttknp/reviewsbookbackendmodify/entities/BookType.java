package com.ttknp.reviewsbookbackendmodify.entities;

import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.IgnoreGenerateSQL;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "book_types")
public class BookType {

    @IgnoreGenerateSQL
    private Long btid;
    private String type;

    public BookType() {
    }

    public Long getBtid() {
        return btid;
    }

    public void setBtid(Long btid) {
        this.btid = btid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("BookType{");
        sb.append("btid=").append(btid);
        sb.append(", type='").append(type).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
