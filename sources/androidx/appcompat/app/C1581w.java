package androidx.appcompat.app;

/* compiled from: TwilightCalculator.java */
/* renamed from: androidx.appcompat.app.w */
/* loaded from: classes.dex */
public class C1581w {

    /* renamed from: d */
    public static C1581w f7593d;

    /* renamed from: a */
    public long f7594a;

    /* renamed from: b */
    public long f7595b;

    /* renamed from: c */
    public int f7596c;

    /* renamed from: b */
    public static C1581w m5100b() {
        if (f7593d == null) {
            f7593d = new C1581w();
        }
        return f7593d;
    }

    /* renamed from: a */
    public void m5101a(long j14, double d14, double d15) {
        double d16 = (0.01720197f * ((j14 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(d16) * 0.03341960161924362d) + d16 + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double dRound = Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d15) / 360.0d) + (Math.sin(d16) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d17 = 0.01745329238474369d * d14;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d17) * Math.sin(dAsin))) / (Math.cos(d17) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f7596c = 1;
            this.f7594a = -1L;
            this.f7595b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f7596c = 0;
                this.f7594a = -1L;
                this.f7595b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f7594a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f7595b = jRound;
            if (jRound >= j14 || this.f7594a <= j14) {
                this.f7596c = 1;
            } else {
                this.f7596c = 0;
            }
        }
    }
}
