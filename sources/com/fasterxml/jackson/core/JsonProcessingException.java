package com.fasterxml.jackson.core;

import bj3.C6656g;

/* loaded from: classes9.dex */
public class JsonProcessingException extends JacksonException {
    private static final long serialVersionUID = 123;

    /* renamed from: d */
    public C6656g f61037d;

    public JsonProcessingException(String str, C6656g c6656g, Throwable th4) {
        super(str, th4);
        this.f61037d = c6656g;
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    /* renamed from: a */
    public C6656g mo49461a() {
        return this.f61037d;
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    /* renamed from: b */
    public String mo49462b() {
        return super.getMessage();
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    /* renamed from: c */
    public Object mo49463c() {
        return null;
    }

    /* renamed from: d */
    public String mo49467d() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        C6656g c6656gMo49461a = mo49461a();
        String strMo49467d = mo49467d();
        if (c6656gMo49461a == null && strMo49467d == null) {
            return message;
        }
        StringBuilder sb4 = new StringBuilder(100);
        sb4.append(message);
        if (strMo49467d != null) {
            sb4.append(strMo49467d);
        }
        if (c6656gMo49461a != null) {
            sb4.append('\n');
            sb4.append(" at ");
            sb4.append(c6656gMo49461a.toString());
        }
        return sb4.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    public JsonProcessingException(String str) {
        super(str);
    }

    public JsonProcessingException(String str, C6656g c6656g) {
        this(str, c6656g, null);
    }
}
