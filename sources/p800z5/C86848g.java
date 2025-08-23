package p800z5;

import java.util.Arrays;

/* compiled from: FixedFrameRateEstimator.java */
/* renamed from: z5.g */
/* loaded from: classes.dex */
public final class C86848g {

    /* renamed from: c */
    public boolean f358541c;

    /* renamed from: d */
    public boolean f358542d;

    /* renamed from: f */
    public int f358544f;

    /* renamed from: a */
    public a f358539a = new a();

    /* renamed from: b */
    public a f358540b = new a();

    /* renamed from: e */
    public long f358543e = -9223372036854775807L;

    /* compiled from: FixedFrameRateEstimator.java */
    /* renamed from: z5.g$a */
    public static final class a {

        /* renamed from: a */
        public long f358545a;

        /* renamed from: b */
        public long f358546b;

        /* renamed from: c */
        public long f358547c;

        /* renamed from: d */
        public long f358548d;

        /* renamed from: e */
        public long f358549e;

        /* renamed from: f */
        public long f358550f;

        /* renamed from: g */
        public final boolean[] f358551g = new boolean[15];

        /* renamed from: h */
        public int f358552h;

        /* renamed from: c */
        public static int m272580c(long j14) {
            return (int) (j14 % 15);
        }

        /* renamed from: a */
        public long m272581a() {
            long j14 = this.f358549e;
            if (j14 == 0) {
                return 0L;
            }
            return this.f358550f / j14;
        }

        /* renamed from: b */
        public long m272582b() {
            return this.f358550f;
        }

        /* renamed from: d */
        public boolean m272583d() {
            long j14 = this.f358548d;
            if (j14 == 0) {
                return false;
            }
            return this.f358551g[m272580c(j14 - 1)];
        }

        /* renamed from: e */
        public boolean m272584e() {
            return this.f358548d > 15 && this.f358552h == 0;
        }

        /* renamed from: f */
        public void m272585f(long j14) {
            long j15 = this.f358548d;
            if (j15 == 0) {
                this.f358545a = j14;
            } else if (j15 == 1) {
                long j16 = j14 - this.f358545a;
                this.f358546b = j16;
                this.f358550f = j16;
                this.f358549e = 1L;
            } else {
                long j17 = j14 - this.f358547c;
                int iM272580c = m272580c(j15);
                if (Math.abs(j17 - this.f358546b) <= 1000000) {
                    this.f358549e++;
                    this.f358550f += j17;
                    boolean[] zArr = this.f358551g;
                    if (zArr[iM272580c]) {
                        zArr[iM272580c] = false;
                        this.f358552h--;
                    }
                } else {
                    boolean[] zArr2 = this.f358551g;
                    if (!zArr2[iM272580c]) {
                        zArr2[iM272580c] = true;
                        this.f358552h++;
                    }
                }
            }
            this.f358548d++;
            this.f358547c = j14;
        }

        /* renamed from: g */
        public void m272586g() {
            this.f358548d = 0L;
            this.f358549e = 0L;
            this.f358550f = 0L;
            this.f358552h = 0;
            Arrays.fill(this.f358551g, false);
        }
    }

    /* renamed from: a */
    public long m272573a() {
        if (m272577e()) {
            return this.f358539a.m272581a();
        }
        return -9223372036854775807L;
    }

    /* renamed from: b */
    public float m272574b() {
        if (m272577e()) {
            return (float) (1.0E9d / this.f358539a.m272581a());
        }
        return -1.0f;
    }

    /* renamed from: c */
    public int m272575c() {
        return this.f358544f;
    }

    /* renamed from: d */
    public long m272576d() {
        if (m272577e()) {
            return this.f358539a.m272582b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: e */
    public boolean m272577e() {
        return this.f358539a.m272584e();
    }

    /* renamed from: f */
    public void m272578f(long j14) {
        this.f358539a.m272585f(j14);
        if (this.f358539a.m272584e() && !this.f358542d) {
            this.f358541c = false;
        } else if (this.f358543e != -9223372036854775807L) {
            if (!this.f358541c || this.f358540b.m272583d()) {
                this.f358540b.m272586g();
                this.f358540b.m272585f(this.f358543e);
            }
            this.f358541c = true;
            this.f358540b.m272585f(j14);
        }
        if (this.f358541c && this.f358540b.m272584e()) {
            a aVar = this.f358539a;
            this.f358539a = this.f358540b;
            this.f358540b = aVar;
            this.f358541c = false;
            this.f358542d = false;
        }
        this.f358543e = j14;
        this.f358544f = this.f358539a.m272584e() ? 0 : this.f358544f + 1;
    }

    /* renamed from: g */
    public void m272579g() {
        this.f358539a.m272586g();
        this.f358540b.m272586g();
        this.f358541c = false;
        this.f358543e = -9223372036854775807L;
        this.f358544f = 0;
    }
}
