package qn3;

import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* renamed from: qn3.u */
/* loaded from: classes10.dex */
public final class C62712u extends AbstractC62696f0.e.d.c {

    /* renamed from: a */
    public final Double f250014a;

    /* renamed from: b */
    public final int f250015b;

    /* renamed from: c */
    public final boolean f250016c;

    /* renamed from: d */
    public final int f250017d;

    /* renamed from: e */
    public final long f250018e;

    /* renamed from: f */
    public final long f250019f;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    /* renamed from: qn3.u$b */
    public static final class b extends AbstractC62696f0.e.d.c.a {

        /* renamed from: a */
        public Double f250020a;

        /* renamed from: b */
        public int f250021b;

        /* renamed from: c */
        public boolean f250022c;

        /* renamed from: d */
        public int f250023d;

        /* renamed from: e */
        public long f250024e;

        /* renamed from: f */
        public long f250025f;

        /* renamed from: g */
        public byte f250026g;

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: a */
        public AbstractC62696f0.e.d.c mo195367a() {
            if (this.f250026g == 31) {
                return new C62712u(this.f250020a, this.f250021b, this.f250022c, this.f250023d, this.f250024e, this.f250025f);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((this.f250026g & 1) == 0) {
                sb4.append(" batteryVelocity");
            }
            if ((this.f250026g & 2) == 0) {
                sb4.append(" proximityOn");
            }
            if ((this.f250026g & 4) == 0) {
                sb4.append(" orientation");
            }
            if ((this.f250026g & 8) == 0) {
                sb4.append(" ramUsed");
            }
            if ((this.f250026g & 16) == 0) {
                sb4.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: b */
        public AbstractC62696f0.e.d.c.a mo195368b(Double d14) {
            this.f250020a = d14;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: c */
        public AbstractC62696f0.e.d.c.a mo195369c(int i14) {
            this.f250021b = i14;
            this.f250026g = (byte) (this.f250026g | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: d */
        public AbstractC62696f0.e.d.c.a mo195370d(long j14) {
            this.f250025f = j14;
            this.f250026g = (byte) (this.f250026g | 16);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: e */
        public AbstractC62696f0.e.d.c.a mo195371e(int i14) {
            this.f250023d = i14;
            this.f250026g = (byte) (this.f250026g | 4);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: f */
        public AbstractC62696f0.e.d.c.a mo195372f(boolean z14) {
            this.f250022c = z14;
            this.f250026g = (byte) (this.f250026g | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.c.a
        /* renamed from: g */
        public AbstractC62696f0.e.d.c.a mo195373g(long j14) {
            this.f250024e = j14;
            this.f250026g = (byte) (this.f250026g | 8);
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.c
    /* renamed from: b */
    public Double mo195361b() {
        return this.f250014a;
    }

    @Override // qn3.AbstractC62696f0.e.d.c
    /* renamed from: c */
    public int mo195362c() {
        return this.f250015b;
    }

    @Override // qn3.AbstractC62696f0.e.d.c
    /* renamed from: d */
    public long mo195363d() {
        return this.f250019f;
    }

    @Override // qn3.AbstractC62696f0.e.d.c
    /* renamed from: e */
    public int mo195364e() {
        return this.f250017d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.c) {
            AbstractC62696f0.e.d.c cVar = (AbstractC62696f0.e.d.c) obj;
            Double d14 = this.f250014a;
            if (d14 != null ? d14.equals(cVar.mo195361b()) : cVar.mo195361b() == null) {
                if (this.f250015b == cVar.mo195362c() && this.f250016c == cVar.mo195366g() && this.f250017d == cVar.mo195364e() && this.f250018e == cVar.mo195365f() && this.f250019f == cVar.mo195363d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.d.c
    /* renamed from: f */
    public long mo195365f() {
        return this.f250018e;
    }

    @Override // qn3.AbstractC62696f0.e.d.c
    /* renamed from: g */
    public boolean mo195366g() {
        return this.f250016c;
    }

    public int hashCode() {
        Double d14 = this.f250014a;
        int iHashCode = ((((((((d14 == null ? 0 : d14.hashCode()) ^ 1000003) * 1000003) ^ this.f250015b) * 1000003) ^ (this.f250016c ? 1231 : 1237)) * 1000003) ^ this.f250017d) * 1000003;
        long j14 = this.f250018e;
        long j15 = this.f250019f;
        return ((int) (j15 ^ (j15 >>> 32))) ^ ((iHashCode ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f250014a + ", batteryVelocity=" + this.f250015b + ", proximityOn=" + this.f250016c + ", orientation=" + this.f250017d + ", ramUsed=" + this.f250018e + ", diskUsed=" + this.f250019f + "}";
    }

    public C62712u(Double d14, int i14, boolean z14, int i15, long j14, long j15) {
        this.f250014a = d14;
        this.f250015b = i14;
        this.f250016c = z14;
        this.f250017d = i15;
        this.f250018e = j14;
        this.f250019f = j15;
    }
}
