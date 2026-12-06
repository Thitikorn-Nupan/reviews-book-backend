package com.ttknp.reviewsbookbackendmodify.entities;

public class FileResponse {

    private String image;
    private Long size;

    public FileResponse() {
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("FileResponse{");
        sb.append("image='").append(image).append('\'');
        sb.append(", size=").append(size);
        sb.append('}');
        return sb.toString();
    }
}
