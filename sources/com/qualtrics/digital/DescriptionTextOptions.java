package com.qualtrics.digital;

/* compiled from: CreativeJsonClasses.java */
/* loaded from: classes11.dex */
class DescriptionTextOptions extends TextOptions {
    @Override // com.qualtrics.digital.TextOptions
    public int getTextSize() {
        String str = this.Size;
        if (str == null) {
            return 13;
        }
        str.getClass();
        if (str.equals("medium")) {
            return 15;
        }
        return !str.equals("large") ? 13 : 17;
    }
}
