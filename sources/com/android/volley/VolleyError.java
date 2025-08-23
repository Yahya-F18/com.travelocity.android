package com.android.volley;

import p376ka.C38987h;

/* loaded from: classes12.dex */
public class VolleyError extends Exception {

    /* renamed from: d */
    public final C38987h f43764d;

    /* renamed from: e */
    public long f43765e;

    public VolleyError() {
        this.f43764d = null;
    }

    /* renamed from: a */
    public void m34931a(long j14) {
        this.f43765e = j14;
    }

    public VolleyError(C38987h c38987h) {
        this.f43764d = c38987h;
    }

    public VolleyError(Throwable th4) {
        super(th4);
        this.f43764d = null;
    }
}
