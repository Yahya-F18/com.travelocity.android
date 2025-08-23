package com.quantummetric.instrument.internal;

import android.view.View;

/* renamed from: com.quantummetric.instrument.internal.bt */
/* loaded from: classes11.dex */
public final class C19952bt extends C19963cc {

    /* renamed from: p */
    public boolean f67056p;

    /* renamed from: q */
    float f67057q;

    public C19952bt(View view) {
        super(view);
        this.f67057q = 0.0f;
    }

    /* renamed from: a */
    public final boolean m56541a(View view) {
        int[] iArr = {0, 0};
        view.getLocationOnScreen(iArr);
        return this.f67057q != ((float) C20020ed.m57222b((double) iArr[1]));
    }

    /* renamed from: c */
    public final boolean m56542c() {
        boolean z14 = this.f67056p;
        if (z14 || this.f67057q >= 0.0f) {
            return C19994df.f67411s && z14;
        }
        return true;
    }
}
