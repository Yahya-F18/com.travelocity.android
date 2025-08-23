package jo3;

import androidx.annotation.NonNull;
import jo3.AbstractC37722d;
import jo3.C37721c;

/* compiled from: AutoValue_PersistedInstallationEntry.java */
/* renamed from: jo3.a */
/* loaded from: classes10.dex */
public final class C37719a extends AbstractC37722d {

    /* renamed from: b */
    public final String f144784b;

    /* renamed from: c */
    public final C37721c.a f144785c;

    /* renamed from: d */
    public final String f144786d;

    /* renamed from: e */
    public final String f144787e;

    /* renamed from: f */
    public final long f144788f;

    /* renamed from: g */
    public final long f144789g;

    /* renamed from: h */
    public final String f144790h;

    /* compiled from: AutoValue_PersistedInstallationEntry.java */
    /* renamed from: jo3.a$b */
    public static final class b extends AbstractC37722d.a {

        /* renamed from: a */
        public String f144791a;

        /* renamed from: b */
        public C37721c.a f144792b;

        /* renamed from: c */
        public String f144793c;

        /* renamed from: d */
        public String f144794d;

        /* renamed from: e */
        public Long f144795e;

        /* renamed from: f */
        public Long f144796f;

        /* renamed from: g */
        public String f144797g;

        @Override // jo3.AbstractC37722d.a
        /* renamed from: a */
        public AbstractC37722d mo112890a() {
            String str = "";
            if (this.f144792b == null) {
                str = " registrationStatus";
            }
            if (this.f144795e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f144796f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new C37719a(this.f144791a, this.f144792b, this.f144793c, this.f144794d, this.f144795e.longValue(), this.f144796f.longValue(), this.f144797g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: b */
        public AbstractC37722d.a mo112891b(String str) {
            this.f144793c = str;
            return this;
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: c */
        public AbstractC37722d.a mo112892c(long j14) {
            this.f144795e = Long.valueOf(j14);
            return this;
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: d */
        public AbstractC37722d.a mo112893d(String str) {
            this.f144791a = str;
            return this;
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: e */
        public AbstractC37722d.a mo112894e(String str) {
            this.f144797g = str;
            return this;
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: f */
        public AbstractC37722d.a mo112895f(String str) {
            this.f144794d = str;
            return this;
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: g */
        public AbstractC37722d.a mo112896g(C37721c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f144792b = aVar;
            return this;
        }

        @Override // jo3.AbstractC37722d.a
        /* renamed from: h */
        public AbstractC37722d.a mo112897h(long j14) {
            this.f144796f = Long.valueOf(j14);
            return this;
        }

        public b() {
        }

        public b(AbstractC37722d abstractC37722d) {
            this.f144791a = abstractC37722d.mo112884d();
            this.f144792b = abstractC37722d.mo112887g();
            this.f144793c = abstractC37722d.mo112882b();
            this.f144794d = abstractC37722d.mo112886f();
            this.f144795e = Long.valueOf(abstractC37722d.mo112883c());
            this.f144796f = Long.valueOf(abstractC37722d.mo112888h());
            this.f144797g = abstractC37722d.mo112885e();
        }
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: b */
    public String mo112882b() {
        return this.f144786d;
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: c */
    public long mo112883c() {
        return this.f144788f;
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: d */
    public String mo112884d() {
        return this.f144784b;
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: e */
    public String mo112885e() {
        return this.f144790h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC37722d) {
            AbstractC37722d abstractC37722d = (AbstractC37722d) obj;
            String str4 = this.f144784b;
            if (str4 != null ? str4.equals(abstractC37722d.mo112884d()) : abstractC37722d.mo112884d() == null) {
                if (this.f144785c.equals(abstractC37722d.mo112887g()) && ((str = this.f144786d) != null ? str.equals(abstractC37722d.mo112882b()) : abstractC37722d.mo112882b() == null) && ((str2 = this.f144787e) != null ? str2.equals(abstractC37722d.mo112886f()) : abstractC37722d.mo112886f() == null) && this.f144788f == abstractC37722d.mo112883c() && this.f144789g == abstractC37722d.mo112888h() && ((str3 = this.f144790h) != null ? str3.equals(abstractC37722d.mo112885e()) : abstractC37722d.mo112885e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: f */
    public String mo112886f() {
        return this.f144787e;
    }

    @Override // jo3.AbstractC37722d
    @NonNull
    /* renamed from: g */
    public C37721c.a mo112887g() {
        return this.f144785c;
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: h */
    public long mo112888h() {
        return this.f144789g;
    }

    public int hashCode() {
        String str = this.f144784b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f144785c.hashCode()) * 1000003;
        String str2 = this.f144786d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f144787e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j14 = this.f144788f;
        int i14 = (iHashCode3 ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        long j15 = this.f144789g;
        int i15 = (i14 ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003;
        String str4 = this.f144790h;
        return i15 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // jo3.AbstractC37722d
    /* renamed from: n */
    public AbstractC37722d.a mo112889n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f144784b + ", registrationStatus=" + this.f144785c + ", authToken=" + this.f144786d + ", refreshToken=" + this.f144787e + ", expiresInSecs=" + this.f144788f + ", tokenCreationEpochInSecs=" + this.f144789g + ", fisError=" + this.f144790h + "}";
    }

    public C37719a(String str, C37721c.a aVar, String str2, String str3, long j14, long j15, String str4) {
        this.f144784b = str;
        this.f144785c = aVar;
        this.f144786d = str2;
        this.f144787e = str3;
        this.f144788f = j14;
        this.f144789g = j15;
        this.f144790h = str4;
    }
}
