package p341ja;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.C8619h;

/* compiled from: Keyframe.java */
/* renamed from: ja.a */
/* loaded from: classes12.dex */
public class C36308a<T> {

    /* renamed from: a */
    public final C8619h f139355a;

    /* renamed from: b */
    public final T f139356b;

    /* renamed from: c */
    public T f139357c;

    /* renamed from: d */
    public final Interpolator f139358d;

    /* renamed from: e */
    public final Interpolator f139359e;

    /* renamed from: f */
    public final Interpolator f139360f;

    /* renamed from: g */
    public final float f139361g;

    /* renamed from: h */
    public Float f139362h;

    /* renamed from: i */
    public float f139363i;

    /* renamed from: j */
    public float f139364j;

    /* renamed from: k */
    public int f139365k;

    /* renamed from: l */
    public int f139366l;

    /* renamed from: m */
    public float f139367m;

    /* renamed from: n */
    public float f139368n;

    /* renamed from: o */
    public PointF f139369o;

    /* renamed from: p */
    public PointF f139370p;

    public C36308a(C8619h c8619h, T t14, T t15, Interpolator interpolator, float f14, Float f15) {
        this.f139363i = -3987645.8f;
        this.f139364j = -3987645.8f;
        this.f139365k = 784923401;
        this.f139366l = 784923401;
        this.f139367m = Float.MIN_VALUE;
        this.f139368n = Float.MIN_VALUE;
        this.f139369o = null;
        this.f139370p = null;
        this.f139355a = c8619h;
        this.f139356b = t14;
        this.f139357c = t15;
        this.f139358d = interpolator;
        this.f139359e = null;
        this.f139360f = null;
        this.f139361g = f14;
        this.f139362h = f15;
    }

    /* renamed from: a */
    public boolean m108584a(float f14) {
        return f14 >= m108589f() && f14 < m108586c();
    }

    /* renamed from: b */
    public C36308a<T> m108585b(T t14, T t15) {
        return new C36308a<>(t14, t15);
    }

    /* renamed from: c */
    public float m108586c() {
        if (this.f139355a == null) {
            return 1.0f;
        }
        if (this.f139368n == Float.MIN_VALUE) {
            if (this.f139362h == null) {
                this.f139368n = 1.0f;
            } else {
                this.f139368n = m108589f() + ((this.f139362h.floatValue() - this.f139361g) / this.f139355a.m34851e());
            }
        }
        return this.f139368n;
    }

    /* renamed from: d */
    public float m108587d() {
        if (this.f139364j == -3987645.8f) {
            this.f139364j = ((Float) this.f139357c).floatValue();
        }
        return this.f139364j;
    }

    /* renamed from: e */
    public int m108588e() {
        if (this.f139366l == 784923401) {
            this.f139366l = ((Integer) this.f139357c).intValue();
        }
        return this.f139366l;
    }

    /* renamed from: f */
    public float m108589f() {
        C8619h c8619h = this.f139355a;
        if (c8619h == null) {
            return 0.0f;
        }
        if (this.f139367m == Float.MIN_VALUE) {
            this.f139367m = (this.f139361g - c8619h.m34862p()) / this.f139355a.m34851e();
        }
        return this.f139367m;
    }

    /* renamed from: g */
    public float m108590g() {
        if (this.f139363i == -3987645.8f) {
            this.f139363i = ((Float) this.f139356b).floatValue();
        }
        return this.f139363i;
    }

    /* renamed from: h */
    public int m108591h() {
        if (this.f139365k == 784923401) {
            this.f139365k = ((Integer) this.f139356b).intValue();
        }
        return this.f139365k;
    }

    /* renamed from: i */
    public boolean m108592i() {
        return this.f139358d == null && this.f139359e == null && this.f139360f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f139356b + ", endValue=" + this.f139357c + ", startFrame=" + this.f139361g + ", endFrame=" + this.f139362h + ", interpolator=" + this.f139358d + '}';
    }

    public C36308a(C8619h c8619h, T t14, T t15, Interpolator interpolator, Interpolator interpolator2, float f14, Float f15) {
        this.f139363i = -3987645.8f;
        this.f139364j = -3987645.8f;
        this.f139365k = 784923401;
        this.f139366l = 784923401;
        this.f139367m = Float.MIN_VALUE;
        this.f139368n = Float.MIN_VALUE;
        this.f139369o = null;
        this.f139370p = null;
        this.f139355a = c8619h;
        this.f139356b = t14;
        this.f139357c = t15;
        this.f139358d = null;
        this.f139359e = interpolator;
        this.f139360f = interpolator2;
        this.f139361g = f14;
        this.f139362h = f15;
    }

    public C36308a(C8619h c8619h, T t14, T t15, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f14, Float f15) {
        this.f139363i = -3987645.8f;
        this.f139364j = -3987645.8f;
        this.f139365k = 784923401;
        this.f139366l = 784923401;
        this.f139367m = Float.MIN_VALUE;
        this.f139368n = Float.MIN_VALUE;
        this.f139369o = null;
        this.f139370p = null;
        this.f139355a = c8619h;
        this.f139356b = t14;
        this.f139357c = t15;
        this.f139358d = interpolator;
        this.f139359e = interpolator2;
        this.f139360f = interpolator3;
        this.f139361g = f14;
        this.f139362h = f15;
    }

    public C36308a(T t14) {
        this.f139363i = -3987645.8f;
        this.f139364j = -3987645.8f;
        this.f139365k = 784923401;
        this.f139366l = 784923401;
        this.f139367m = Float.MIN_VALUE;
        this.f139368n = Float.MIN_VALUE;
        this.f139369o = null;
        this.f139370p = null;
        this.f139355a = null;
        this.f139356b = t14;
        this.f139357c = t14;
        this.f139358d = null;
        this.f139359e = null;
        this.f139360f = null;
        this.f139361g = Float.MIN_VALUE;
        this.f139362h = Float.valueOf(Float.MAX_VALUE);
    }

    public C36308a(T t14, T t15) {
        this.f139363i = -3987645.8f;
        this.f139364j = -3987645.8f;
        this.f139365k = 784923401;
        this.f139366l = 784923401;
        this.f139367m = Float.MIN_VALUE;
        this.f139368n = Float.MIN_VALUE;
        this.f139369o = null;
        this.f139370p = null;
        this.f139355a = null;
        this.f139356b = t14;
        this.f139357c = t15;
        this.f139358d = null;
        this.f139359e = null;
        this.f139360f = null;
        this.f139361g = Float.MIN_VALUE;
        this.f139362h = Float.valueOf(Float.MAX_VALUE);
    }
}
