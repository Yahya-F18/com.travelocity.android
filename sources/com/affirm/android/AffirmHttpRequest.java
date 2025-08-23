package com.affirm.android;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class AffirmHttpRequest {
    private final AffirmHttpBody body;
    private final Map<String, String> headers;
    private final Method method;
    private final String tag;
    private final String url;

    public static final class Builder {
        private Map<String, String> headers;
        private AffirmHttpBody mBody;
        private Method mMethod;
        private String mTag;
        private String mUrl;

        public AffirmHttpRequest build() {
            return new AffirmHttpRequest(this);
        }

        public Builder setBody(AffirmHttpBody affirmHttpBody) {
            this.mBody = affirmHttpBody;
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.headers = new HashMap(map);
            return this;
        }

        public Builder setMethod(Method method) {
            this.mMethod = method;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }

        public Builder setUrl(String str) {
            this.mUrl = str;
            return this;
        }
    }

    public enum Method {
        GET,
        POST,
        PUT,
        DELETE
    }

    public Map<String, String> getAllHeaders() {
        return this.headers;
    }

    public AffirmHttpBody getBody() {
        return this.body;
    }

    public Method getMethod() {
        return this.method;
    }

    public String getTag() {
        return this.tag;
    }

    public String getUrl() {
        return this.url;
    }

    private AffirmHttpRequest(Builder builder) {
        this.url = builder.mUrl;
        this.method = builder.mMethod;
        this.body = builder.mBody;
        this.tag = builder.mTag;
        this.headers = builder.headers;
    }
}
