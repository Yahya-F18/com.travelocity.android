package com.android.volley.toolbox;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import p376ka.C38984e;

/* compiled from: HttpResponse.java */
/* renamed from: com.android.volley.toolbox.f */
/* loaded from: classes12.dex */
public final class C8658f {

    /* renamed from: a */
    public final int f43788a;

    /* renamed from: b */
    public final List<C38984e> f43789b;

    /* renamed from: c */
    public final int f43790c;

    /* renamed from: d */
    public final InputStream f43791d;

    /* renamed from: e */
    public final byte[] f43792e;

    public C8658f(int i14, List<C38984e> list) {
        this(i14, list, -1, null);
    }

    /* renamed from: a */
    public final InputStream m34973a() {
        InputStream inputStream = this.f43791d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f43792e != null) {
            return new ByteArrayInputStream(this.f43792e);
        }
        return null;
    }

    /* renamed from: b */
    public final int m34974b() {
        return this.f43790c;
    }

    /* renamed from: c */
    public final List<C38984e> m34975c() {
        return Collections.unmodifiableList(this.f43789b);
    }

    /* renamed from: d */
    public final int m34976d() {
        return this.f43788a;
    }

    public C8658f(int i14, List<C38984e> list, int i15, InputStream inputStream) {
        this.f43788a = i14;
        this.f43789b = list;
        this.f43790c = i15;
        this.f43791d = inputStream;
        this.f43792e = null;
    }
}
