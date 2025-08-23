package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* renamed from: qn3.s */
/* loaded from: classes10.dex */
public final class C62710s extends AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b {

    /* renamed from: a */
    public final long f249994a;

    /* renamed from: b */
    public final String f249995b;

    /* renamed from: c */
    public final String f249996c;

    /* renamed from: d */
    public final long f249997d;

    /* renamed from: e */
    public final int f249998e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    /* renamed from: qn3.s$b */
    public static final class b extends AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a {

        /* renamed from: a */
        public long f249999a;

        /* renamed from: b */
        public String f250000b;

        /* renamed from: c */
        public String f250001c;

        /* renamed from: d */
        public long f250002d;

        /* renamed from: e */
        public int f250003e;

        /* renamed from: f */
        public byte f250004f;

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b mo195337a() {
            String str;
            if (this.f250004f == 7 && (str = this.f250000b) != null) {
                return new C62710s(this.f249999a, str, this.f250001c, this.f250002d, this.f250003e);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((this.f250004f & 1) == 0) {
                sb4.append(" pc");
            }
            if (this.f250000b == null) {
                sb4.append(" symbol");
            }
            if ((this.f250004f & 2) == 0) {
                sb4.append(" offset");
            }
            if ((this.f250004f & 4) == 0) {
                sb4.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a mo195338b(String str) {
            this.f250001c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a mo195339c(int i14) {
            this.f250003e = i14;
            this.f250004f = (byte) (this.f250004f | 4);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a mo195340d(long j14) {
            this.f250002d = j14;
            this.f250004f = (byte) (this.f250004f | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a
        /* renamed from: e */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a mo195341e(long j14) {
            this.f249999a = j14;
            this.f250004f = (byte) (this.f250004f | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a
        /* renamed from: f */
        public AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a mo195342f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f250000b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b
    /* renamed from: b */
    public String mo195332b() {
        return this.f249996c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b
    /* renamed from: c */
    public int mo195333c() {
        return this.f249998e;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b
    /* renamed from: d */
    public long mo195334d() {
        return this.f249997d;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b
    /* renamed from: e */
    public long mo195335e() {
        return this.f249994a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b) {
            AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b abstractC90079b = (AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b) obj;
            if (this.f249994a == abstractC90079b.mo195335e() && this.f249995b.equals(abstractC90079b.mo195336f()) && ((str = this.f249996c) != null ? str.equals(abstractC90079b.mo195332b()) : abstractC90079b.mo195332b() == null) && this.f249997d == abstractC90079b.mo195334d() && this.f249998e == abstractC90079b.mo195333c()) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b
    @NonNull
    /* renamed from: f */
    public String mo195336f() {
        return this.f249995b;
    }

    public int hashCode() {
        long j14 = this.f249994a;
        int iHashCode = (((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ this.f249995b.hashCode()) * 1000003;
        String str = this.f249996c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j15 = this.f249997d;
        return this.f249998e ^ ((iHashCode2 ^ ((int) ((j15 >>> 32) ^ j15))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.f249994a + ", symbol=" + this.f249995b + ", file=" + this.f249996c + ", offset=" + this.f249997d + ", importance=" + this.f249998e + "}";
    }

    public C62710s(long j14, String str, String str2, long j15, int i14) {
        this.f249994a = j14;
        this.f249995b = str;
        this.f249996c = str2;
        this.f249997d = j15;
        this.f249998e = i14;
    }
}
