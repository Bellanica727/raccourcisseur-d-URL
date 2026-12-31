package org.example.dto;

public class CreationDeLien {
    public String url;

    public CreationDeLien() {} // nécessaire pour Jackson

    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

}
