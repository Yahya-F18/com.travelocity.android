package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* renamed from: qn3.k */
/* loaded from: classes10.dex */
public final class C62702k extends AbstractC62696f0.e.c {

    /* renamed from: a */
    public final int f249903a;

    /* renamed from: b */
    public final String f249904b;

    /* renamed from: c */
    public final int f249905c;

    /* renamed from: d */
    public final long f249906d;

    /* renamed from: e */
    public final long f249907e;

    /* renamed from: f */
    public final boolean f249908f;

    /* renamed from: g */
    public final int f249909g;

    /* renamed from: h */
    public final String f249910h;

    /* renamed from: i */
    public final String f249911i;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    /* renamed from: qn3.k$b */
    public static final class b extends AbstractC62696f0.e.c.a {

        /* renamed from: a */
        public int f249912a;

        /* renamed from: b */
        public String f249913b;

        /* renamed from: c */
        public int f249914c;

        /* renamed from: d */
        public long f249915d;

        /* renamed from: e */
        public long f249916e;

        /* renamed from: f */
        public boolean f249917f;

        /* renamed from: g */
        public int f249918g;

        /* renamed from: h */
        public String f249919h;

        /* renamed from: i */
        public String f249920i;

        /* renamed from: j */
        public byte f249921j;

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: a */
        public AbstractC62696f0.e.c mo195244a() {
            String str;
            String str2;
            String str3;
            if (this.f249921j == 63 && (str = this.f249913b) != null && (str2 = this.f249919h) != null && (str3 = this.f249920i) != null) {
                return new C62702k(this.f249912a, str, this.f249914c, this.f249915d, this.f249916e, this.f249917f, this.f249918g, str2, str3);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((this.f249921j & 1) == 0) {
                sb4.append(" arch");
            }
            if (this.f249913b == null) {
                sb4.append(" model");
            }
            if ((this.f249921j & 2) == 0) {
                sb4.append(" cores");
            }
            if ((this.f249921j & 4) == 0) {
                sb4.append(" ram");
            }
            if ((this.f249921j & 8) == 0) {
                sb4.append(" diskSpace");
            }
            if ((this.f249921j & 16) == 0) {
                sb4.append(" simulator");
            }
            if ((this.f249921j & 32) == 0) {
                sb4.append(" state");
            }
            if (this.f249919h == null) {
                sb4.append(" manufacturer");
            }
            if (this.f249920i == null) {
                sb4.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: b */
        public AbstractC62696f0.e.c.a mo195245b(int i14) {
            this.f249912a = i14;
            this.f249921j = (byte) (this.f249921j | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: c */
        public AbstractC62696f0.e.c.a mo195246c(int i14) {
            this.f249914c = i14;
            this.f249921j = (byte) (this.f249921j | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: d */
        public AbstractC62696f0.e.c.a mo195247d(long j14) {
            this.f249916e = j14;
            this.f249921j = (byte) (this.f249921j | 8);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: e */
        public AbstractC62696f0.e.c.a mo195248e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f249919h = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: f */
        public AbstractC62696f0.e.c.a mo195249f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f249913b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: g */
        public AbstractC62696f0.e.c.a mo195250g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f249920i = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: h */
        public AbstractC62696f0.e.c.a mo195251h(long j14) {
            this.f249915d = j14;
            this.f249921j = (byte) (this.f249921j | 4);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: i */
        public AbstractC62696f0.e.c.a mo195252i(boolean z14) {
            this.f249917f = z14;
            this.f249921j = (byte) (this.f249921j | 16);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.c.a
        /* renamed from: j */
        public AbstractC62696f0.e.c.a mo195253j(int i14) {
            this.f249918g = i14;
            this.f249921j = (byte) (this.f249921j | 32);
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.c
    @NonNull
    /* renamed from: b */
    public int mo195235b() {
        return this.f249903a;
    }

    @Override // qn3.AbstractC62696f0.e.c
    /* renamed from: c */
    public int mo195236c() {
        return this.f249905c;
    }

    @Override // qn3.AbstractC62696f0.e.c
    /* renamed from: d */
    public long mo195237d() {
        return this.f249907e;
    }

    @Override // qn3.AbstractC62696f0.e.c
    @NonNull
    /* renamed from: e */
    public String mo195238e() {
        return this.f249910h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.c) {
            AbstractC62696f0.e.c cVar = (AbstractC62696f0.e.c) obj;
            if (this.f249903a == cVar.mo195235b() && this.f249904b.equals(cVar.mo195239f()) && this.f249905c == cVar.mo195236c() && this.f249906d == cVar.mo195241h() && this.f249907e == cVar.mo195237d() && this.f249908f == cVar.mo195243j() && this.f249909g == cVar.mo195242i() && this.f249910h.equals(cVar.mo195238e()) && this.f249911i.equals(cVar.mo195240g())) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.c
    @NonNull
    /* renamed from: f */
    public String mo195239f() {
        return this.f249904b;
    }

    @Override // qn3.AbstractC62696f0.e.c
    @NonNull
    /* renamed from: g */
    public String mo195240g() {
        return this.f249911i;
    }

    @Override // qn3.AbstractC62696f0.e.c
    /* renamed from: h */
    public long mo195241h() {
        return this.f249906d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f249903a ^ 1000003) * 1000003) ^ this.f249904b.hashCode()) * 1000003) ^ this.f249905c) * 1000003;
        long j14 = this.f249906d;
        int i14 = (iHashCode ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        long j15 = this.f249907e;
        return this.f249911i.hashCode() ^ ((((((((i14 ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003) ^ (this.f249908f ? 1231 : 1237)) * 1000003) ^ this.f249909g) * 1000003) ^ this.f249910h.hashCode()) * 1000003);
    }

    @Override // qn3.AbstractC62696f0.e.c
    /* renamed from: i */
    public int mo195242i() {
        return this.f249909g;
    }

    @Override // qn3.AbstractC62696f0.e.c
    /* renamed from: j */
    public boolean mo195243j() {
        return this.f249908f;
    }

    public String toString() {
        return "Device{arch=" + this.f249903a + ", model=" + this.f249904b + ", cores=" + this.f249905c + ", ram=" + this.f249906d + ", diskSpace=" + this.f249907e + ", simulator=" + this.f249908f + ", state=" + this.f249909g + ", manufacturer=" + this.f249910h + ", modelClass=" + this.f249911i + "}";
    }

    public C62702k(int i14, String str, int i15, long j14, long j15, boolean z14, int i16, String str2, String str3) {
        this.f249903a = i14;
        this.f249904b = str;
        this.f249905c = i15;
        this.f249906d = j14;
        this.f249907e = j15;
        this.f249908f = z14;
        this.f249909g = i16;
        this.f249910h = str2;
        this.f249911i = str3;
    }
}
