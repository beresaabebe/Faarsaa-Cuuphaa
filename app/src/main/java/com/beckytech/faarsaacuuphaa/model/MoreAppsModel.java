package com.beckytech.faarsaacuuphaa.model;

public class MoreAppsModel {
    private final String appName;
    private final String url;
    private final int image;

    public MoreAppsModel(String appName, String url, int image) {
        this.appName = appName;
        this.url = url;
        this.image = image;
    }

    public String getAppName() {
        return appName;
    }

    public String getUrl() {
        return url;
    }

    public int getImage() {
        return image;
    }
}
