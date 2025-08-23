package com.quantummetric.instrument.internal;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: com.quantummetric.instrument.internal.bv */
/* loaded from: classes11.dex */
public final class C19954bv extends C19963cc {

    /* renamed from: p */
    private long f67065p;

    public C19954bv(View view) {
        super(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final boolean m56556a(Drawable drawable) {
        return (drawable instanceof Animatable) && ((Animatable) drawable).isRunning() && this.f67065p > 0 && System.currentTimeMillis() - this.f67065p >= ((long) (C19938bf.f66959C * 1000));
    }

    /* renamed from: c */
    public final void m56557c() {
        this.f67065p = System.currentTimeMillis();
    }

    /* renamed from: d */
    public final long m56558d() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f67065p;
        this.f67065p = 0L;
        return jCurrentTimeMillis;
    }

    /* renamed from: a */
    public static boolean m56555a(String str) {
        return C19938bf.f66960D.contains(str);
    }
}
