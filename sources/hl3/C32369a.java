package hl3;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p631u4.C74756a;
import p631u4.C74757b;
import p631u4.C74758c;

/* compiled from: AnimationUtils.java */
/* renamed from: hl3.a */
/* loaded from: classes10.dex */
public class C32369a {

    /* renamed from: a */
    public static final TimeInterpolator f121740a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f121741b = new C74757b();

    /* renamed from: c */
    public static final TimeInterpolator f121742c = new C74756a();

    /* renamed from: d */
    public static final TimeInterpolator f121743d = new C74758c();

    /* renamed from: e */
    public static final TimeInterpolator f121744e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m95828a(float f14, float f15, float f16) {
        return f14 + (f16 * (f15 - f14));
    }

    /* renamed from: b */
    public static float m95829b(float f14, float f15, float f16, float f17, float f18) {
        return f18 <= f16 ? f14 : f18 >= f17 ? f15 : m95828a(f14, f15, (f18 - f16) / (f17 - f16));
    }

    /* renamed from: c */
    public static int m95830c(int i14, int i15, float f14) {
        return i14 + Math.round(f14 * (i15 - i14));
    }
}
