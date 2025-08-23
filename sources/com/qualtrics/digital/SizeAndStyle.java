package com.qualtrics.digital;

/* compiled from: CreativeJsonClasses.java */
/* loaded from: classes11.dex */
class SizeAndStyle {
    String BackgroundScreen;
    int BorderRadius;
    String ContentSpacing;
    String DropShadow;
    String InterceptColor;

    public int getContentSpacing() {
        String str = this.ContentSpacing;
        if (str == null) {
            return 7;
        }
        str.getClass();
        switch (str) {
            case "medium":
                return 10;
            case "compact":
                return 3;
            case "spacious":
                return 15;
            default:
                return 10;
        }
    }

    public float getDropShadow() {
        String str = this.DropShadow;
        if (str == null) {
            return 0.0f;
        }
        str.getClass();
        switch (str) {
        }
        return 0.0f;
    }

    public int getShadowBoxColor() {
        String str = this.BackgroundScreen;
        if (str == null) {
            return 0;
        }
        str.getClass();
        switch (str) {
        }
        return 0;
    }
}
