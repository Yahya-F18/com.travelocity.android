package com.quantummetric.instrument.internal;

import android.view.View;
import android.widget.AbsListView;
import com.quantummetric.instrument.internal.C20021f;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.bz */
/* loaded from: classes11.dex */
public class C19958bz extends C19963cc {

    /* renamed from: A */
    public boolean f67073A;

    /* renamed from: p */
    private WeakReference<View> f67074p;

    /* renamed from: q */
    private C20021f.a f67075q;

    /* renamed from: t */
    public int f67076t;

    /* renamed from: u */
    public int f67077u;

    /* renamed from: v */
    public boolean f67078v;

    /* renamed from: w */
    public boolean f67079w;

    /* renamed from: x */
    public boolean f67080x;

    /* renamed from: y */
    public boolean f67081y;

    /* renamed from: z */
    public boolean f67082z;

    public C19958bz(View view) {
        super(view);
        boolean z14 = false;
        this.f67076t = 0;
        this.f67077u = 0;
        this.f67081y = true;
        this.f67075q = C19985cy.m56806a().m56835u().m57263a(view, C20021f.c.SCROLL);
        if (C19941bi.f66972A && (C19941bi.f66973B || (!C20029j.m57328a(view) && !(view instanceof AbsListView)))) {
            z14 = true;
        }
        this.f67073A = z14;
        if (C19941bi.m56495c(view)) {
            m56564b(view);
        }
    }

    /* renamed from: a */
    public void mo56563a(int i14, int i15) {
        if (i14 == 0 && i15 == 0) {
            return;
        }
        this.f67076t += i14;
        this.f67077u += i15;
        WindowCallbackC19917am.m56303a(i14, i15);
        C20021f.a aVar = this.f67075q;
        if (aVar != null) {
            aVar.m57271a();
        }
    }

    /* renamed from: b */
    public final boolean m56564b(View view) {
        if (view == null) {
            return false;
        }
        if (this.f67076t == view.getScrollX() && this.f67077u == view.getScrollY()) {
            return false;
        }
        int i14 = this.f67076t;
        int i15 = this.f67077u;
        this.f67076t = view.getScrollX();
        int scrollY = view.getScrollY();
        this.f67077u = scrollY;
        WindowCallbackC19917am.m56303a(this.f67076t - i14, scrollY - i15);
        C20021f.a aVar = this.f67075q;
        if (aVar == null) {
            return true;
        }
        aVar.m57271a();
        return true;
    }

    /* renamed from: c */
    public final View m56565c() {
        WeakReference<View> weakReference = this.f67074p;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: c */
    public final void m56566c(View view) {
        this.f67074p = new WeakReference<>(view);
    }
}
