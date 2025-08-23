package com.quantummetric.instrument.internal;

import android.view.View;

/* renamed from: com.quantummetric.instrument.internal.bx */
/* loaded from: classes11.dex */
public final class C19956bx extends C19963cc {

    /* renamed from: p */
    private final C19997di f67067p;

    /* renamed from: q */
    private String f67068q;

    public C19956bx(View view) {
        super(view);
        String strM56562b = m56562b(view);
        this.f67068q = strM56562b;
        if (!C20020ed.m57232b(strM56562b)) {
            C20012dx.m57161a(-35, this.f67068q, null, new C19991dc[0]);
            this.f67067p.m56921a(this.f67068q);
        }
        this.f67067p = C19985cy.m56806a().m56831q();
    }

    /* renamed from: b */
    public static String m56562b(View view) {
        try {
            return (String) C19905aa.m56164a(view, "componentName");
        } catch (Exception unused) {
            return "";
        }
    }
}
