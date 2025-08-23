package com.fasterxml.jackson.core;

import bj3.C6656g;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class JacksonException extends IOException {
    private static final long serialVersionUID = 123;

    public JacksonException(String str) {
        super(str);
    }

    /* renamed from: a */
    public abstract C6656g mo49461a();

    /* renamed from: b */
    public abstract String mo49462b();

    /* renamed from: c */
    public abstract Object mo49463c();

    public JacksonException(String str, Throwable th4) {
        super(str, th4);
    }
}
