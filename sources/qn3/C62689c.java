package qn3;

import androidx.annotation.NonNull;
import java.util.List;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* renamed from: qn3.c */
/* loaded from: classes10.dex */
public final class C62689c extends AbstractC62696f0.a {

    /* renamed from: a */
    public final int f249807a;

    /* renamed from: b */
    public final String f249808b;

    /* renamed from: c */
    public final int f249809c;

    /* renamed from: d */
    public final int f249810d;

    /* renamed from: e */
    public final long f249811e;

    /* renamed from: f */
    public final long f249812f;

    /* renamed from: g */
    public final long f249813g;

    /* renamed from: h */
    public final String f249814h;

    /* renamed from: i */
    public final List<AbstractC62696f0.a.AbstractC90067a> f249815i;

    /* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    /* renamed from: qn3.c$b */
    public static final class b extends AbstractC62696f0.a.b {

        /* renamed from: a */
        public int f249816a;

        /* renamed from: b */
        public String f249817b;

        /* renamed from: c */
        public int f249818c;

        /* renamed from: d */
        public int f249819d;

        /* renamed from: e */
        public long f249820e;

        /* renamed from: f */
        public long f249821f;

        /* renamed from: g */
        public long f249822g;

        /* renamed from: h */
        public String f249823h;

        /* renamed from: i */
        public List<AbstractC62696f0.a.AbstractC90067a> f249824i;

        /* renamed from: j */
        public byte f249825j;

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: a */
        public AbstractC62696f0.a mo195122a() {
            String str;
            if (this.f249825j == 63 && (str = this.f249817b) != null) {
                return new C62689c(this.f249816a, str, this.f249818c, this.f249819d, this.f249820e, this.f249821f, this.f249822g, this.f249823h, this.f249824i);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((this.f249825j & 1) == 0) {
                sb4.append(" pid");
            }
            if (this.f249817b == null) {
                sb4.append(" processName");
            }
            if ((this.f249825j & 2) == 0) {
                sb4.append(" reasonCode");
            }
            if ((this.f249825j & 4) == 0) {
                sb4.append(" importance");
            }
            if ((this.f249825j & 8) == 0) {
                sb4.append(" pss");
            }
            if ((this.f249825j & 16) == 0) {
                sb4.append(" rss");
            }
            if ((this.f249825j & 32) == 0) {
                sb4.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: b */
        public AbstractC62696f0.a.b mo195123b(List<AbstractC62696f0.a.AbstractC90067a> list) {
            this.f249824i = list;
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: c */
        public AbstractC62696f0.a.b mo195124c(int i14) {
            this.f249819d = i14;
            this.f249825j = (byte) (this.f249825j | 4);
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: d */
        public AbstractC62696f0.a.b mo195125d(int i14) {
            this.f249816a = i14;
            this.f249825j = (byte) (this.f249825j | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: e */
        public AbstractC62696f0.a.b mo195126e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f249817b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: f */
        public AbstractC62696f0.a.b mo195127f(long j14) {
            this.f249820e = j14;
            this.f249825j = (byte) (this.f249825j | 8);
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: g */
        public AbstractC62696f0.a.b mo195128g(int i14) {
            this.f249818c = i14;
            this.f249825j = (byte) (this.f249825j | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: h */
        public AbstractC62696f0.a.b mo195129h(long j14) {
            this.f249821f = j14;
            this.f249825j = (byte) (this.f249825j | 16);
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: i */
        public AbstractC62696f0.a.b mo195130i(long j14) {
            this.f249822g = j14;
            this.f249825j = (byte) (this.f249825j | 32);
            return this;
        }

        @Override // qn3.AbstractC62696f0.a.b
        /* renamed from: j */
        public AbstractC62696f0.a.b mo195131j(String str) {
            this.f249823h = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.a
    /* renamed from: b */
    public List<AbstractC62696f0.a.AbstractC90067a> mo195113b() {
        return this.f249815i;
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: c */
    public int mo195114c() {
        return this.f249810d;
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: d */
    public int mo195115d() {
        return this.f249807a;
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: e */
    public String mo195116e() {
        return this.f249808b;
    }

    public boolean equals(Object obj) {
        String str;
        List<AbstractC62696f0.a.AbstractC90067a> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.a) {
            AbstractC62696f0.a aVar = (AbstractC62696f0.a) obj;
            if (this.f249807a == aVar.mo195115d() && this.f249808b.equals(aVar.mo195116e()) && this.f249809c == aVar.mo195118g() && this.f249810d == aVar.mo195114c() && this.f249811e == aVar.mo195117f() && this.f249812f == aVar.mo195119h() && this.f249813g == aVar.mo195120i() && ((str = this.f249814h) != null ? str.equals(aVar.mo195121j()) : aVar.mo195121j() == null) && ((list = this.f249815i) != null ? list.equals(aVar.mo195113b()) : aVar.mo195113b() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: f */
    public long mo195117f() {
        return this.f249811e;
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: g */
    public int mo195118g() {
        return this.f249809c;
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: h */
    public long mo195119h() {
        return this.f249812f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f249807a ^ 1000003) * 1000003) ^ this.f249808b.hashCode()) * 1000003) ^ this.f249809c) * 1000003) ^ this.f249810d) * 1000003;
        long j14 = this.f249811e;
        int i14 = (iHashCode ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        long j15 = this.f249812f;
        int i15 = (i14 ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003;
        long j16 = this.f249813g;
        int i16 = (i15 ^ ((int) (j16 ^ (j16 >>> 32)))) * 1000003;
        String str = this.f249814h;
        int iHashCode2 = (i16 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<AbstractC62696f0.a.AbstractC90067a> list = this.f249815i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // qn3.AbstractC62696f0.a
    @NonNull
    /* renamed from: i */
    public long mo195120i() {
        return this.f249813g;
    }

    @Override // qn3.AbstractC62696f0.a
    /* renamed from: j */
    public String mo195121j() {
        return this.f249814h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f249807a + ", processName=" + this.f249808b + ", reasonCode=" + this.f249809c + ", importance=" + this.f249810d + ", pss=" + this.f249811e + ", rss=" + this.f249812f + ", timestamp=" + this.f249813g + ", traceFile=" + this.f249814h + ", buildIdMappingForArch=" + this.f249815i + "}";
    }

    public C62689c(int i14, String str, int i15, int i16, long j14, long j15, long j16, String str2, List<AbstractC62696f0.a.AbstractC90067a> list) {
        this.f249807a = i14;
        this.f249808b = str;
        this.f249809c = i15;
        this.f249810d = i16;
        this.f249811e = j14;
        this.f249812f = j15;
        this.f249813g = j16;
        this.f249814h = str2;
        this.f249815i = list;
    }
}
