package p335j4;

import com.expedia.p125lx.common.MapConstants;
import p335j4.AbstractC36112b;

/* compiled from: SpringForce.java */
/* renamed from: j4.e */
/* loaded from: classes.dex */
public final class C36115e {

    /* renamed from: a */
    public double f138572a;

    /* renamed from: b */
    public double f138573b;

    /* renamed from: c */
    public boolean f138574c;

    /* renamed from: d */
    public double f138575d;

    /* renamed from: e */
    public double f138576e;

    /* renamed from: f */
    public double f138577f;

    /* renamed from: g */
    public double f138578g;

    /* renamed from: h */
    public double f138579h;

    /* renamed from: i */
    public double f138580i;

    /* renamed from: j */
    public final AbstractC36112b.o f138581j;

    public C36115e() {
        this.f138572a = Math.sqrt(1500.0d);
        this.f138573b = 0.5d;
        this.f138574c = false;
        this.f138580i = Double.MAX_VALUE;
        this.f138581j = new AbstractC36112b.o();
    }

    /* renamed from: a */
    public float m108138a() {
        return (float) this.f138580i;
    }

    /* renamed from: b */
    public final void m108139b() {
        if (this.f138574c) {
            return;
        }
        if (this.f138580i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d14 = this.f138573b;
        if (d14 > 1.0d) {
            double d15 = this.f138572a;
            this.f138577f = ((-d14) * d15) + (d15 * Math.sqrt((d14 * d14) - 1.0d));
            double d16 = this.f138573b;
            double d17 = this.f138572a;
            this.f138578g = ((-d16) * d17) - (d17 * Math.sqrt((d16 * d16) - 1.0d));
        } else if (d14 >= MapConstants.DEFAULT_COORDINATE && d14 < 1.0d) {
            this.f138579h = this.f138572a * Math.sqrt(1.0d - (d14 * d14));
        }
        this.f138574c = true;
    }

    /* renamed from: c */
    public boolean m108140c(float f14, float f15) {
        return ((double) Math.abs(f15)) < this.f138576e && ((double) Math.abs(f14 - m108138a())) < this.f138575d;
    }

    /* renamed from: d */
    public C36115e m108141d(float f14) {
        if (f14 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f138573b = f14;
        this.f138574c = false;
        return this;
    }

    /* renamed from: e */
    public C36115e m108142e(float f14) {
        this.f138580i = f14;
        return this;
    }

    /* renamed from: f */
    public C36115e m108143f(float f14) {
        if (f14 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f138572a = Math.sqrt(f14);
        this.f138574c = false;
        return this;
    }

    /* renamed from: g */
    public void m108144g(double d14) {
        double dAbs = Math.abs(d14);
        this.f138575d = dAbs;
        this.f138576e = dAbs * 62.5d;
    }

    /* renamed from: h */
    public AbstractC36112b.o m108145h(double d14, double d15, long j14) {
        double dPow;
        double dCos;
        m108139b();
        double d16 = j14 / 1000.0d;
        double d17 = d14 - this.f138580i;
        double d18 = this.f138573b;
        if (d18 > 1.0d) {
            double d19 = this.f138578g;
            double d24 = this.f138577f;
            double d25 = d17 - (((d19 * d17) - d15) / (d19 - d24));
            double d26 = ((d17 * d19) - d15) / (d19 - d24);
            dPow = (Math.pow(2.718281828459045d, d19 * d16) * d25) + (Math.pow(2.718281828459045d, this.f138577f * d16) * d26);
            double d27 = this.f138578g;
            double dPow2 = d25 * d27 * Math.pow(2.718281828459045d, d27 * d16);
            double d28 = this.f138577f;
            dCos = dPow2 + (d26 * d28 * Math.pow(2.718281828459045d, d28 * d16));
        } else if (d18 == 1.0d) {
            double d29 = this.f138572a;
            double d34 = d15 + (d29 * d17);
            double d35 = d17 + (d34 * d16);
            dPow = Math.pow(2.718281828459045d, (-d29) * d16) * d35;
            double dPow3 = d35 * Math.pow(2.718281828459045d, (-this.f138572a) * d16);
            double d36 = this.f138572a;
            dCos = (d34 * Math.pow(2.718281828459045d, (-d36) * d16)) + (dPow3 * (-d36));
        } else {
            double d37 = 1.0d / this.f138579h;
            double d38 = this.f138572a;
            double d39 = d37 * ((d18 * d38 * d17) + d15);
            dPow = Math.pow(2.718281828459045d, (-d18) * d38 * d16) * ((Math.cos(this.f138579h * d16) * d17) + (Math.sin(this.f138579h * d16) * d39));
            double d44 = this.f138572a;
            double d45 = this.f138573b;
            double dPow4 = Math.pow(2.718281828459045d, (-d45) * d44 * d16);
            double d46 = this.f138579h;
            double dSin = (-d46) * d17 * Math.sin(d46 * d16);
            double d47 = this.f138579h;
            dCos = ((-d44) * dPow * d45) + (dPow4 * (dSin + (d39 * d47 * Math.cos(d47 * d16))));
        }
        AbstractC36112b.o oVar = this.f138581j;
        oVar.f138566a = (float) (dPow + this.f138580i);
        oVar.f138567b = (float) dCos;
        return oVar;
    }

    public C36115e(float f14) {
        this.f138572a = Math.sqrt(1500.0d);
        this.f138573b = 0.5d;
        this.f138574c = false;
        this.f138580i = Double.MAX_VALUE;
        this.f138581j = new AbstractC36112b.o();
        this.f138580i = f14;
    }
}
