package com.affirm.android;

/* loaded from: classes12.dex */
class AffirmHttpBody {
    private final String content;
    private final String contentType;

    public AffirmHttpBody(String str, String str2) {
        this.contentType = str;
        this.content = str2;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentType() {
        return this.contentType;
    }
}
