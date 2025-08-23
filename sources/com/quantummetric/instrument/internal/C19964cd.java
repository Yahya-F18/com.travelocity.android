package com.quantummetric.instrument.internal;

import android.view.View;
import android.webkit.WebView;

/* renamed from: com.quantummetric.instrument.internal.cd */
/* loaded from: classes11.dex */
public final class C19964cd extends C19963cc {

    /* renamed from: p */
    private C20044t f67126p;

    /* renamed from: q */
    private boolean f67127q;

    public C19964cd(View view) {
        super(view);
        if (view instanceof WebView) {
            this.f67126p = C20044t.m57435b((WebView) view);
        }
    }

    /* renamed from: a */
    public final void m56599a(C20044t c20044t) {
        if (this.f67126p != null || c20044t == null) {
            return;
        }
        this.f67126p = c20044t;
        if (this.f67127q) {
            this.f67127q = false;
            c20044t.m57480c();
        }
    }

    /* renamed from: c */
    public final void m56600c() {
        C20044t c20044t = this.f67126p;
        if (c20044t != null) {
            c20044t.m57480c();
        } else {
            this.f67127q = true;
        }
    }
}
