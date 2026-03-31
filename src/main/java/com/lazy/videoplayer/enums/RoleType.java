package com.lazy.videoplayer.enums;

import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.STRING)
public enum RoleType {
    EXTERNAL("External"),
    INTERNAL("Internal");
    private String text;

    RoleType(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
