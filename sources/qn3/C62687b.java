package qn3;

import androidx.annotation.NonNull;
import qn3.AbstractC62696f0;

/* compiled from: AutoValue_CrashlyticsReport.java */
/* renamed from: qn3.b */
/* loaded from: classes10.dex */
public final class C62687b extends AbstractC62696f0 {

    /* renamed from: b */
    public final String f249779b;

    /* renamed from: c */
    public final String f249780c;

    /* renamed from: d */
    public final int f249781d;

    /* renamed from: e */
    public final String f249782e;

    /* renamed from: f */
    public final String f249783f;

    /* renamed from: g */
    public final String f249784g;

    /* renamed from: h */
    public final String f249785h;

    /* renamed from: i */
    public final String f249786i;

    /* renamed from: j */
    public final String f249787j;

    /* renamed from: k */
    public final AbstractC62696f0.e f249788k;

    /* renamed from: l */
    public final AbstractC62696f0.d f249789l;

    /* renamed from: m */
    public final AbstractC62696f0.a f249790m;

    /* compiled from: AutoValue_CrashlyticsReport.java */
    /* renamed from: qn3.b$b */
    public static final class b extends AbstractC62696f0.b {

        /* renamed from: a */
        public String f249791a;

        /* renamed from: b */
        public String f249792b;

        /* renamed from: c */
        public int f249793c;

        /* renamed from: d */
        public String f249794d;

        /* renamed from: e */
        public String f249795e;

        /* renamed from: f */
        public String f249796f;

        /* renamed from: g */
        public String f249797g;

        /* renamed from: h */
        public String f249798h;

        /* renamed from: i */
        public String f249799i;

        /* renamed from: j */
        public AbstractC62696f0.e f249800j;

        /* renamed from: k */
        public AbstractC62696f0.d f249801k;

        /* renamed from: l */
        public AbstractC62696f0.a f249802l;

        /* renamed from: m */
        public byte f249803m;

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: a */
        public AbstractC62696f0 mo195097a() {
            if (this.f249803m == 1 && this.f249791a != null && this.f249792b != null && this.f249794d != null && this.f249798h != null && this.f249799i != null) {
                return new C62687b(this.f249791a, this.f249792b, this.f249793c, this.f249794d, this.f249795e, this.f249796f, this.f249797g, this.f249798h, this.f249799i, this.f249800j, this.f249801k, this.f249802l);
            }
            StringBuilder sb4 = new StringBuilder();
            if (this.f249791a == null) {
                sb4.append(" sdkVersion");
            }
            if (this.f249792b == null) {
                sb4.append(" gmpAppId");
            }
            if ((1 & this.f249803m) == 0) {
                sb4.append(" platform");
            }
            if (this.f249794d == null) {
                sb4.append(" installationUuid");
            }
            if (this.f249798h == null) {
                sb4.append(" buildVersion");
            }
            if (this.f249799i == null) {
                sb4.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb4));
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: b */
        public AbstractC62696f0.b mo195098b(AbstractC62696f0.a aVar) {
            this.f249802l = aVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: c */
        public AbstractC62696f0.b mo195099c(String str) {
            this.f249797g = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: d */
        public AbstractC62696f0.b mo195100d(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f249798h = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: e */
        public AbstractC62696f0.b mo195101e(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f249799i = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: f */
        public AbstractC62696f0.b mo195102f(String str) {
            this.f249796f = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: g */
        public AbstractC62696f0.b mo195103g(String str) {
            this.f249795e = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: h */
        public AbstractC62696f0.b mo195104h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f249792b = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: i */
        public AbstractC62696f0.b mo195105i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f249794d = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: j */
        public AbstractC62696f0.b mo195106j(AbstractC62696f0.d dVar) {
            this.f249801k = dVar;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: k */
        public AbstractC62696f0.b mo195107k(int i14) {
            this.f249793c = i14;
            this.f249803m = (byte) (this.f249803m | 1);
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: l */
        public AbstractC62696f0.b mo195108l(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f249791a = str;
            return this;
        }

        @Override // qn3.AbstractC62696f0.b
        /* renamed from: m */
        public AbstractC62696f0.b mo195109m(AbstractC62696f0.e eVar) {
            this.f249800j = eVar;
            return this;
        }

        public b() {
        }

        public b(AbstractC62696f0 abstractC62696f0) {
            this.f249791a = abstractC62696f0.mo195094m();
            this.f249792b = abstractC62696f0.mo195090i();
            this.f249793c = abstractC62696f0.mo195093l();
            this.f249794d = abstractC62696f0.mo195091j();
            this.f249795e = abstractC62696f0.mo195089h();
            this.f249796f = abstractC62696f0.mo195088g();
            this.f249797g = abstractC62696f0.mo195085d();
            this.f249798h = abstractC62696f0.mo195086e();
            this.f249799i = abstractC62696f0.mo195087f();
            this.f249800j = abstractC62696f0.mo195095n();
            this.f249801k = abstractC62696f0.mo195092k();
            this.f249802l = abstractC62696f0.mo195084c();
            this.f249803m = (byte) 1;
        }
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: c */
    public AbstractC62696f0.a mo195084c() {
        return this.f249790m;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: d */
    public String mo195085d() {
        return this.f249785h;
    }

    @Override // qn3.AbstractC62696f0
    @NonNull
    /* renamed from: e */
    public String mo195086e() {
        return this.f249786i;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        AbstractC62696f0.e eVar;
        AbstractC62696f0.d dVar;
        AbstractC62696f0.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62696f0) {
            AbstractC62696f0 abstractC62696f0 = (AbstractC62696f0) obj;
            if (this.f249779b.equals(abstractC62696f0.mo195094m()) && this.f249780c.equals(abstractC62696f0.mo195090i()) && this.f249781d == abstractC62696f0.mo195093l() && this.f249782e.equals(abstractC62696f0.mo195091j()) && ((str = this.f249783f) != null ? str.equals(abstractC62696f0.mo195089h()) : abstractC62696f0.mo195089h() == null) && ((str2 = this.f249784g) != null ? str2.equals(abstractC62696f0.mo195088g()) : abstractC62696f0.mo195088g() == null) && ((str3 = this.f249785h) != null ? str3.equals(abstractC62696f0.mo195085d()) : abstractC62696f0.mo195085d() == null) && this.f249786i.equals(abstractC62696f0.mo195086e()) && this.f249787j.equals(abstractC62696f0.mo195087f()) && ((eVar = this.f249788k) != null ? eVar.equals(abstractC62696f0.mo195095n()) : abstractC62696f0.mo195095n() == null) && ((dVar = this.f249789l) != null ? dVar.equals(abstractC62696f0.mo195092k()) : abstractC62696f0.mo195092k() == null) && ((aVar = this.f249790m) != null ? aVar.equals(abstractC62696f0.mo195084c()) : abstractC62696f0.mo195084c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62696f0
    @NonNull
    /* renamed from: f */
    public String mo195087f() {
        return this.f249787j;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: g */
    public String mo195088g() {
        return this.f249784g;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: h */
    public String mo195089h() {
        return this.f249783f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f249779b.hashCode() ^ 1000003) * 1000003) ^ this.f249780c.hashCode()) * 1000003) ^ this.f249781d) * 1000003) ^ this.f249782e.hashCode()) * 1000003;
        String str = this.f249783f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f249784g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f249785h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f249786i.hashCode()) * 1000003) ^ this.f249787j.hashCode()) * 1000003;
        AbstractC62696f0.e eVar = this.f249788k;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        AbstractC62696f0.d dVar = this.f249789l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        AbstractC62696f0.a aVar = this.f249790m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // qn3.AbstractC62696f0
    @NonNull
    /* renamed from: i */
    public String mo195090i() {
        return this.f249780c;
    }

    @Override // qn3.AbstractC62696f0
    @NonNull
    /* renamed from: j */
    public String mo195091j() {
        return this.f249782e;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: k */
    public AbstractC62696f0.d mo195092k() {
        return this.f249789l;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: l */
    public int mo195093l() {
        return this.f249781d;
    }

    @Override // qn3.AbstractC62696f0
    @NonNull
    /* renamed from: m */
    public String mo195094m() {
        return this.f249779b;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: n */
    public AbstractC62696f0.e mo195095n() {
        return this.f249788k;
    }

    @Override // qn3.AbstractC62696f0
    /* renamed from: o */
    public AbstractC62696f0.b mo195096o() {
        return new b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f249779b + ", gmpAppId=" + this.f249780c + ", platform=" + this.f249781d + ", installationUuid=" + this.f249782e + ", firebaseInstallationId=" + this.f249783f + ", firebaseAuthenticationToken=" + this.f249784g + ", appQualitySessionId=" + this.f249785h + ", buildVersion=" + this.f249786i + ", displayVersion=" + this.f249787j + ", session=" + this.f249788k + ", ndkPayload=" + this.f249789l + ", appExitInfo=" + this.f249790m + "}";
    }

    public C62687b(String str, String str2, int i14, String str3, String str4, String str5, String str6, String str7, String str8, AbstractC62696f0.e eVar, AbstractC62696f0.d dVar, AbstractC62696f0.a aVar) {
        this.f249779b = str;
        this.f249780c = str2;
        this.f249781d = i14;
        this.f249782e = str3;
        this.f249783f = str4;
        this.f249784g = str5;
        this.f249785h = str6;
        this.f249786i = str7;
        this.f249787j = str8;
        this.f249788k = eVar;
        this.f249789l = dVar;
        this.f249790m = aVar;
    }
}
