package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* renamed from: qn3.q */
/* loaded from: classes10.dex */
public final class C62708q extends AbstractC62696f0.e.d.a.b.AbstractC90075d {

    /* renamed from: a */
    public final String f249980a;

    /* renamed from: b */
    public final String f249981b;

    /* renamed from: c */
    public final long f249982c;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    /* renamed from: qn3.q$b */
    public static final class b extends AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a {

        /* renamed from: a */
        public String f249983a;

        /* renamed from: b */
        public String f249984b;

        /* renamed from: c */
        public long f249985c;

        /* renamed from: d */
        public byte f249986d;

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b.AbstractC90075d mo195319a() {
            String str;
            String str2;
            if (this.f249986d == 1 && (str = this.f249983a) != null && (str2 = this.f249984b) != null) {
                return new C62708q(str, str2, this.f249985c);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249983a == null) {
                sb4.append(" name");
            }
            if (this.f249984b == null) {
                sb4.append(" code");
            }
            if ((this.f249986d & 1) == 0) {
                sb4.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a mo195320b(long j14) {
            this.f249985c = j14;
            this.f249986d = (byte) (this.f249986d | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a mo195321c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f249984b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a mo195322d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f249983a = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d
    @NonNull
    /* renamed from: b */
    public long mo195316b() {
        return this.f249982c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d
    @NonNull
    /* renamed from: c */
    public String mo195317c() {
        return this.f249981b;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90075d
    @NonNull
    /* renamed from: d */
    public String mo195318d() {
        return this.f249980a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.b.AbstractC90075d) {
            AbstractC62696f0.e.d.a.b.AbstractC90075d abstractC90075d = (AbstractC62696f0.e.d.a.b.AbstractC90075d) obj;
            if (this.f249980a.equals(abstractC90075d.mo195318d()) && this.f249981b.equals(abstractC90075d.mo195317c()) && this.f249982c == abstractC90075d.mo195316b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f249980a.hashCode() ^ 1000003) * 1000003) ^ this.f249981b.hashCode()) * 1000003;
        long j14 = this.f249982c;
        return ((int) (j14 ^ (j14 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "Signal{name=" + this.f249980a + ", code=" + this.f249981b + ", address=" + this.f249982c + "}";
    }

    public C62708q(String str, String str2, long j14) {
        this.f249980a = str;
        this.f249981b = str2;
        this.f249982c = j14;
    }
}
