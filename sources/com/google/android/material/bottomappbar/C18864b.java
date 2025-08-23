package com.google.android.material.bottomappbar;

import androidx.annotation.NonNull;
import com.google.android.material.shape.C19008c;
import yl3.C85708f;

/* compiled from: BottomAppBarTopEdgeTreatment.java */
/* renamed from: com.google.android.material.bottomappbar.b */
/* loaded from: classes10.dex */
public class C18864b extends C85708f implements Cloneable {

    /* renamed from: d */
    public float f61554d;

    /* renamed from: e */
    public float f61555e;

    /* renamed from: f */
    public float f61556f;

    /* renamed from: g */
    public float f61557g;

    /* renamed from: h */
    public float f61558h;

    /* renamed from: i */
    public float f61559i;

    @Override // yl3.C85708f
    /* renamed from: c */
    public void mo50077c(float f14, float f15, float f16, @NonNull C19008c c19008c) {
        float f17;
        float f18;
        float f19 = this.f61556f;
        if (f19 == 0.0f) {
            c19008c.m51404m(f14, 0.0f);
            return;
        }
        float f24 = ((this.f61555e * 2.0f) + f19) / 2.0f;
        float f25 = f16 * this.f61554d;
        float f26 = f15 + this.f61558h;
        float f27 = (this.f61557g * f16) + ((1.0f - f16) * f24);
        if (f27 / f24 >= 1.0f) {
            c19008c.m51404m(f14, 0.0f);
            return;
        }
        float f28 = this.f61559i;
        float f29 = f28 * f16;
        boolean z14 = f28 == -1.0f || Math.abs((f28 * 2.0f) - f19) < 0.1f;
        if (z14) {
            f17 = f27;
            f18 = 0.0f;
        } else {
            f18 = 1.75f;
            f17 = 0.0f;
        }
        float f34 = f24 + f25;
        float f35 = f17 + f25;
        float fSqrt = (float) Math.sqrt((f34 * f34) - (f35 * f35));
        float f36 = f26 - fSqrt;
        float f37 = f26 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f35));
        float f38 = (90.0f - degrees) + f18;
        c19008c.m51404m(f36, 0.0f);
        float f39 = f36 - f25;
        float f44 = f36 + f25;
        float f45 = f25 * 2.0f;
        c19008c.m51392a(f39, 0.0f, f44, f45, 270.0f, degrees);
        if (z14) {
            c19008c.m51392a(f26 - f24, (-f24) - f17, f26 + f24, f24 - f17, 180.0f - f38, (f38 * 2.0f) - 180.0f);
        } else {
            float f46 = this.f61555e;
            float f47 = f29 * 2.0f;
            float f48 = f46 + f47;
            float f49 = f26 - f24;
            c19008c.m51392a(f49, -(f29 + f46), f48 + f49, f46 + f29, 180.0f - f38, ((f38 * 2.0f) - 180.0f) / 2.0f);
            float f54 = f26 + f24;
            float f55 = this.f61555e;
            c19008c.m51404m(f54 - ((f55 / 2.0f) + f29), f55 + f29);
            float f56 = this.f61555e;
            c19008c.m51392a(f54 - (f47 + f56), -(f29 + f56), f54, f56 + f29, 90.0f, f38 - 90.0f);
        }
        c19008c.m51392a(f37 - f25, 0.0f, f37 + f25, f45, 270.0f - degrees, degrees);
        c19008c.m51404m(f14, 0.0f);
    }

    /* renamed from: d */
    public float m50078d() {
        return this.f61557g;
    }

    /* renamed from: e */
    public float m50079e() {
        return this.f61559i;
    }

    /* renamed from: f */
    public float m50080f() {
        return this.f61555e;
    }

    /* renamed from: g */
    public float m50081g() {
        return this.f61554d;
    }

    /* renamed from: h */
    public float m50082h() {
        return this.f61556f;
    }

    /* renamed from: i */
    public void m50083i(float f14) {
        if (f14 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f61557g = f14;
    }

    /* renamed from: j */
    public void m50084j(float f14) {
        this.f61559i = f14;
    }

    /* renamed from: k */
    public void m50085k(float f14) {
        this.f61555e = f14;
    }

    /* renamed from: l */
    public void m50086l(float f14) {
        this.f61554d = f14;
    }

    /* renamed from: m */
    public void m50087m(float f14) {
        this.f61556f = f14;
    }

    /* renamed from: n */
    public void m50088n(float f14) {
        this.f61558h = f14;
    }
}
