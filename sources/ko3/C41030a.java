package ko3;

import ko3.AbstractC41033d;

/* compiled from: AutoValue_InstallationResponse.java */
/* renamed from: ko3.a */
/* loaded from: classes10.dex */
public final class C41030a extends AbstractC41033d {

    /* renamed from: a */
    public final String f159837a;

    /* renamed from: b */
    public final String f159838b;

    /* renamed from: c */
    public final String f159839c;

    /* renamed from: d */
    public final AbstractC41035f f159840d;

    /* renamed from: e */
    public final AbstractC41033d.b f159841e;

    /* compiled from: AutoValue_InstallationResponse.java */
    /* renamed from: ko3.a$b */
    public static final class b extends AbstractC41033d.a {

        /* renamed from: a */
        public String f159842a;

        /* renamed from: b */
        public String f159843b;

        /* renamed from: c */
        public String f159844c;

        /* renamed from: d */
        public AbstractC41035f f159845d;

        /* renamed from: e */
        public AbstractC41033d.b f159846e;

        @Override // ko3.AbstractC41033d.a
        /* renamed from: a */
        public AbstractC41033d mo122907a() {
            return new C41030a(this.f159842a, this.f159843b, this.f159844c, this.f159845d, this.f159846e);
        }

        @Override // ko3.AbstractC41033d.a
        /* renamed from: b */
        public AbstractC41033d.a mo122908b(AbstractC41035f abstractC41035f) {
            this.f159845d = abstractC41035f;
            return this;
        }

        @Override // ko3.AbstractC41033d.a
        /* renamed from: c */
        public AbstractC41033d.a mo122909c(String str) {
            this.f159843b = str;
            return this;
        }

        @Override // ko3.AbstractC41033d.a
        /* renamed from: d */
        public AbstractC41033d.a mo122910d(String str) {
            this.f159844c = str;
            return this;
        }

        @Override // ko3.AbstractC41033d.a
        /* renamed from: e */
        public AbstractC41033d.a mo122911e(AbstractC41033d.b bVar) {
            this.f159846e = bVar;
            return this;
        }

        @Override // ko3.AbstractC41033d.a
        /* renamed from: f */
        public AbstractC41033d.a mo122912f(String str) {
            this.f159842a = str;
            return this;
        }
    }

    @Override // ko3.AbstractC41033d
    /* renamed from: b */
    public AbstractC41035f mo122902b() {
        return this.f159840d;
    }

    @Override // ko3.AbstractC41033d
    /* renamed from: c */
    public String mo122903c() {
        return this.f159838b;
    }

    @Override // ko3.AbstractC41033d
    /* renamed from: d */
    public String mo122904d() {
        return this.f159839c;
    }

    @Override // ko3.AbstractC41033d
    /* renamed from: e */
    public AbstractC41033d.b mo122905e() {
        return this.f159841e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC41033d) {
            AbstractC41033d abstractC41033d = (AbstractC41033d) obj;
            String str = this.f159837a;
            if (str != null ? str.equals(abstractC41033d.mo122906f()) : abstractC41033d.mo122906f() == null) {
                String str2 = this.f159838b;
                if (str2 != null ? str2.equals(abstractC41033d.mo122903c()) : abstractC41033d.mo122903c() == null) {
                    String str3 = this.f159839c;
                    if (str3 != null ? str3.equals(abstractC41033d.mo122904d()) : abstractC41033d.mo122904d() == null) {
                        AbstractC41035f abstractC41035f = this.f159840d;
                        if (abstractC41035f != null ? abstractC41035f.equals(abstractC41033d.mo122902b()) : abstractC41033d.mo122902b() == null) {
                            AbstractC41033d.b bVar = this.f159841e;
                            if (bVar != null ? bVar.equals(abstractC41033d.mo122905e()) : abstractC41033d.mo122905e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // ko3.AbstractC41033d
    /* renamed from: f */
    public String mo122906f() {
        return this.f159837a;
    }

    public int hashCode() {
        String str = this.f159837a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f159838b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f159839c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AbstractC41035f abstractC41035f = this.f159840d;
        int iHashCode4 = (iHashCode3 ^ (abstractC41035f == null ? 0 : abstractC41035f.hashCode())) * 1000003;
        AbstractC41033d.b bVar = this.f159841e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f159837a + ", fid=" + this.f159838b + ", refreshToken=" + this.f159839c + ", authToken=" + this.f159840d + ", responseCode=" + this.f159841e + "}";
    }

    public C41030a(String str, String str2, String str3, AbstractC41035f abstractC41035f, AbstractC41033d.b bVar) {
        this.f159837a = str;
        this.f159838b = str2;
        this.f159839c = str3;
        this.f159840d = abstractC41035f;
        this.f159841e = bVar;
    }
}
