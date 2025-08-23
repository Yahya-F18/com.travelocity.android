package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* renamed from: qn3.o */
/* loaded from: classes10.dex */
public final class C62706o extends AbstractC62696f0.e.d.a.b.AbstractC90071a {

    /* renamed from: a */
    public final long f249960a;

    /* renamed from: b */
    public final long f249961b;

    /* renamed from: c */
    public final String f249962c;

    /* renamed from: d */
    public final String f249963d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    /* renamed from: qn3.o$b */
    public static final class b extends AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a {

        /* renamed from: a */
        public long f249964a;

        /* renamed from: b */
        public long f249965b;

        /* renamed from: c */
        public String f249966c;

        /* renamed from: d */
        public String f249967d;

        /* renamed from: e */
        public byte f249968e;

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a
        /* renamed from: a */
        public AbstractC62696f0.e.d.a.b.AbstractC90071a mo195291a() {
            String str;
            if (this.f249968e == 3 && (str = this.f249966c) != null) {
                return new C62706o(this.f249964a, this.f249965b, str, this.f249967d);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((this.f249968e & 1) == 0) {
                sb4.append(" baseAddress");
            }
            if ((this.f249968e & 2) == 0) {
                sb4.append(" size");
            }
            if (this.f249966c == null) {
                sb4.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a
        /* renamed from: b */
        public AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a mo195292b(long j14) {
            this.f249964a = j14;
            this.f249968e = (byte) (this.f249968e | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a
        /* renamed from: c */
        public AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a mo195293c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f249966c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a
        /* renamed from: d */
        public AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a mo195294d(long j14) {
            this.f249965b = j14;
            this.f249968e = (byte) (this.f249968e | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a
        /* renamed from: e */
        public AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a mo195295e(String str) {
            this.f249967d = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a
    @NonNull
    /* renamed from: b */
    public long mo195286b() {
        return this.f249960a;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a
    @NonNull
    /* renamed from: c */
    public String mo195287c() {
        return this.f249962c;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a
    /* renamed from: d */
    public long mo195288d() {
        return this.f249961b;
    }

    @Override // qn3.AbstractC62696f0.e.d.a.b.AbstractC90071a
    /* renamed from: e */
    public String mo195289e() {
        return this.f249963d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.d.a.b.AbstractC90071a) {
            AbstractC62696f0.e.d.a.b.AbstractC90071a abstractC90071a = (AbstractC62696f0.e.d.a.b.AbstractC90071a) obj;
            if (this.f249960a == abstractC90071a.mo195286b() && this.f249961b == abstractC90071a.mo195288d() && this.f249962c.equals(abstractC90071a.mo195287c()) && ((str = this.f249963d) != null ? str.equals(abstractC90071a.mo195289e()) : abstractC90071a.mo195289e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j14 = this.f249960a;
        long j15 = this.f249961b;
        int iHashCode = (((((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j15 >>> 32) ^ j15))) * 1000003) ^ this.f249962c.hashCode()) * 1000003;
        String str = this.f249963d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f249960a + ", size=" + this.f249961b + ", name=" + this.f249962c + ", uuid=" + this.f249963d + "}";
    }

    public C62706o(long j14, long j15, String str, String str2) {
        this.f249960a = j14;
        this.f249961b = j15;
        this.f249962c = str;
        this.f249963d = str2;
    }
}
