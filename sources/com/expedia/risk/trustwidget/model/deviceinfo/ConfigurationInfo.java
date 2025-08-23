package com.expedia.risk.trustwidget.model.deviceinfo;

/* loaded from: classes6.dex */
public class ConfigurationInfo {
    private String glesVersion;
    private int inputFeatures;
    private int keyboardType;
    private int navigation;
    private int touchScreen;

    public String getGlesVersion() {
        return this.glesVersion;
    }

    public int getInputFeatures() {
        return this.inputFeatures;
    }

    public int getKeyboardType() {
        return this.keyboardType;
    }

    public int getNavigation() {
        return this.navigation;
    }

    public int getTouchScreen() {
        return this.touchScreen;
    }

    public void setGlesVersion(String str) {
        this.glesVersion = str;
    }

    public void setInputFeatures(int i14) {
        this.inputFeatures = i14;
    }

    public void setKeyboardType(int i14) {
        this.keyboardType = i14;
    }

    public void setNavigation(int i14) {
        this.navigation = i14;
    }

    public void setTouchScreen(int i14) {
        this.touchScreen = i14;
    }
}
