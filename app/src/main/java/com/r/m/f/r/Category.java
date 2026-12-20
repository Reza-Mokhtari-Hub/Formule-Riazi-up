package com.r.m.f.r;

public class Category {
    private String title;
    private int iconRes;
    private int color;
    private Class<?> targetActivity;

    public Category(String title, int iconRes, int color, Class<?> targetActivity) {
        this.title = title;
        this.iconRes = iconRes;
        this.color = color;
        this.targetActivity = targetActivity;
    }

    public String getTitle() {
        return title;
    }

    public int getIconRes() {
        return iconRes;
    }

    public int getColor() {
        return color;
    }

    public Class<?> getTargetActivity() {
        return targetActivity;
    }
}