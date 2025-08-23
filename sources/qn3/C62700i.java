package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* renamed from: qn3.i */
/* loaded from: classes10.dex */
public final class C62700i extends AbstractC62696f0.e.a {

    /* renamed from: a */
    public final String f249888a;

    /* renamed from: b */
    public final String f249889b;

    /* renamed from: c */
    public final String f249890c;

    /* renamed from: d */
    public final AbstractC62696f0.e.a.b f249891d;

    /* renamed from: e */
    public final String f249892e;

    /* renamed from: f */
    public final String f249893f;

    /* renamed from: g */
    public final String f249894g;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    /* renamed from: qn3.i$b */
    public static final class b extends AbstractC62696f0.e.a.AbstractC90069a {

        /* renamed from: a */
        public String f249895a;

        /* renamed from: b */
        public String f249896b;

        /* renamed from: c */
        public String f249897c;

        /* renamed from: d */
        public AbstractC62696f0.e.a.b f249898d;

        /* renamed from: e */
        public String f249899e;

        /* renamed from: f */
        public String f249900f;

        /* renamed from: g */
        public String f249901g;

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: a */
        public AbstractC62696f0.e.a mo195212a() {
            String str;
            String str2 = this.f249895a;
            if (str2 != null && (str = this.f249896b) != null) {
                return new C62700i(str2, str, this.f249897c, this.f249898d, this.f249899e, this.f249900f, this.f249901g);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249895a == null) {
                sb4.append(" identifier");
            }
            if (this.f249896b == null) {
                sb4.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: b */
        public AbstractC62696f0.e.a.AbstractC90069a mo195213b(String str) {
            this.f249900f = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: c */
        public AbstractC62696f0.e.a.AbstractC90069a mo195214c(String str) {
            this.f249901g = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: d */
        public AbstractC62696f0.e.a.AbstractC90069a mo195215d(String str) {
            this.f249897c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: e */
        public AbstractC62696f0.e.a.AbstractC90069a mo195216e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f249895a = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: f */
        public AbstractC62696f0.e.a.AbstractC90069a mo195217f(String str) {
            this.f249899e = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.a.AbstractC90069a
        /* renamed from: g */
        public AbstractC62696f0.e.a.AbstractC90069a mo195218g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f249896b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.a
    /* renamed from: b */
    public String mo195205b() {
        return this.f249893f;
    }

    @Override // qn3.AbstractC62696f0.e.a
    /* renamed from: c */
    public String mo195206c() {
        return this.f249894g;
    }

    @Override // qn3.AbstractC62696f0.e.a
    /* renamed from: d */
    public String mo195207d() {
        return this.f249890c;
    }

    @Override // qn3.AbstractC62696f0.e.a
    @NonNull
    /* renamed from: e */
    public String mo195208e() {
        return this.f249888a;
    }

    public boolean equals(Object obj) {
        String str;
        AbstractC62696f0.e.a.b bVar;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.a) {
            AbstractC62696f0.e.a aVar = (AbstractC62696f0.e.a) obj;
            if (this.f249888a.equals(aVar.mo195208e()) && this.f249889b.equals(aVar.mo195211h()) && ((str = this.f249890c) != null ? str.equals(aVar.mo195207d()) : aVar.mo195207d() == null) && ((bVar = this.f249891d) != null ? bVar.equals(aVar.mo195210g()) : aVar.mo195210g() == null) && ((str2 = this.f249892e) != null ? str2.equals(aVar.mo195209f()) : aVar.mo195209f() == null) && ((str3 = this.f249893f) != null ? str3.equals(aVar.mo195205b()) : aVar.mo195205b() == null) && ((str4 = this.f249894g) != null ? str4.equals(aVar.mo195206c()) : aVar.mo195206c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0.e.a
    /* renamed from: f */
    public String mo195209f() {
        return this.f249892e;
    }

    @Override // qn3.AbstractC62696f0.e.a
    /* renamed from: g */
    public AbstractC62696f0.e.a.b mo195210g() {
        return this.f249891d;
    }

    @Override // qn3.AbstractC62696f0.e.a
    @NonNull
    /* renamed from: h */
    public String mo195211h() {
        return this.f249889b;
    }

    public int hashCode() {
        int iHashCode = (((this.f249888a.hashCode() ^ 1000003) * 1000003) ^ this.f249889b.hashCode()) * 1000003;
        String str = this.f249890c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        AbstractC62696f0.e.a.b bVar = this.f249891d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.f249892e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f249893f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f249894g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f249888a + ", version=" + this.f249889b + ", displayVersion=" + this.f249890c + ", organization=" + this.f249891d + ", installationUuid=" + this.f249892e + ", developmentPlatform=" + this.f249893f + ", developmentPlatformVersion=" + this.f249894g + "}";
    }

    public C62700i(String str, String str2, String str3, AbstractC62696f0.e.a.b bVar, String str4, String str5, String str6) {
        this.f249888a = str;
        this.f249889b = str2;
        this.f249890c = str3;
        this.f249891d = bVar;
        this.f249892e = str4;
        this.f249893f = str5;
        this.f249894g = str6;
    }
}
