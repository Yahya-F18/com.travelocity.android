package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* renamed from: qn3.z */
/* loaded from: classes10.dex */
public final class C62717z extends AbstractC62696f0.e.AbstractC90084e {

    /* renamed from: a */
    public final int f250044a;

    /* renamed from: b */
    public final String f250045b;

    /* renamed from: c */
    public final String f250046c;

    /* renamed from: d */
    public final boolean f250047d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    /* renamed from: qn3.z$b */
    public static final class b extends AbstractC62696f0.e.AbstractC90084e.a {

        /* renamed from: a */
        public int f250048a;

        /* renamed from: b */
        public String f250049b;

        /* renamed from: c */
        public String f250050c;

        /* renamed from: d */
        public boolean f250051d;

        /* renamed from: e */
        public byte f250052e;

        @Override // qn3.AbstractC62696f0.e.AbstractC90084e.a
        /* renamed from: a */
        public AbstractC62696f0.e.AbstractC90084e mo195403a() {
            String str;
            String str2;
            if (this.f250052e == 3 && (str = this.f250049b) != null && (str2 = this.f250050c) != null) {
                return new C62717z(this.f250048a, str, str2, this.f250051d);
            }
            StringBuilder sb4 = new StringBuilder();
            if ((this.f250052e & 1) == 0) {
                sb4.append(" platform");
            }
            if (this.f250049b == null) {
                sb4.append(" version");
            }
            if (this.f250050c == null) {
                sb4.append(" buildVersion");
            }
            if ((this.f250052e & 2) == 0) {
                sb4.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.e.AbstractC90084e.a
        /* renamed from: b */
        public AbstractC62696f0.e.AbstractC90084e.a mo195404b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f250050c = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.AbstractC90084e.a
        /* renamed from: c */
        public AbstractC62696f0.e.AbstractC90084e.a mo195405c(boolean z14) {
            this.f250051d = z14;
            this.f250052e = (byte) (this.f250052e | 2);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.AbstractC90084e.a
        /* renamed from: d */
        public AbstractC62696f0.e.AbstractC90084e.a mo195406d(int i14) {
            this.f250048a = i14;
            this.f250052e = (byte) (this.f250052e | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.e.AbstractC90084e.a
        /* renamed from: e */
        public AbstractC62696f0.e.AbstractC90084e.a mo195407e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f250049b = str;
            return this;
        }
    }

    @Override // qn3.AbstractC62696f0.e.AbstractC90084e
    @NonNull
    /* renamed from: b */
    public String mo195399b() {
        return this.f250046c;
    }

    @Override // qn3.AbstractC62696f0.e.AbstractC90084e
    /* renamed from: c */
    public int mo195400c() {
        return this.f250044a;
    }

    @Override // qn3.AbstractC62696f0.e.AbstractC90084e
    @NonNull
    /* renamed from: d */
    public String mo195401d() {
        return this.f250045b;
    }

    @Override // qn3.AbstractC62696f0.e.AbstractC90084e
    /* renamed from: e */
    public boolean mo195402e() {
        return this.f250047d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0.e.AbstractC90084e) {
            AbstractC62696f0.e.AbstractC90084e abstractC90084e = (AbstractC62696f0.e.AbstractC90084e) obj;
            if (this.f250044a == abstractC90084e.mo195400c() && this.f250045b.equals(abstractC90084e.mo195401d()) && this.f250046c.equals(abstractC90084e.mo195399b()) && this.f250047d == abstractC90084e.mo195402e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f250047d ? 1231 : 1237) ^ ((((((this.f250044a ^ 1000003) * 1000003) ^ this.f250045b.hashCode()) * 1000003) ^ this.f250046c.hashCode()) * 1000003);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f250044a + ", version=" + this.f250045b + ", buildVersion=" + this.f250046c + ", jailbroken=" + this.f250047d + "}";
    }

    public C62717z(int i14, String str, String str2, boolean z14) {
        this.f250044a = i14;
        this.f250045b = str;
        this.f250046c = str2;
        this.f250047d = z14;
    }
}
