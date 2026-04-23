package com.beckytech.faarsaacuuphaa.model;

import java.io.Serializable;

public class Model implements Serializable {
    private final String title;
    private final String subTitle;

    public Model(String title, String subTitle) {
        this.title = title;
        this.subTitle = subTitle;
    }

    public String getTitle() {
        return title;
    }

    public String getSubTitle() {
        return subTitle;
    }
}
