package ok3;

import java.util.List;
import ok3.AbstractC57861u;

/* compiled from: AutoValue_LogRequest.java */
/* renamed from: ok3.k */
/* loaded from: classes10.dex */
public final class C57851k extends AbstractC57861u {

    /* renamed from: a */
    public final long f230111a;

    /* renamed from: b */
    public final long f230112b;

    /* renamed from: c */
    public final AbstractC57855o f230113c;

    /* renamed from: d */
    public final Integer f230114d;

    /* renamed from: e */
    public final String f230115e;

    /* renamed from: f */
    public final List<AbstractC57860t> f230116f;

    /* renamed from: g */
    public final EnumC57864x f230117g;

    /* compiled from: AutoValue_LogRequest.java */
    /* renamed from: ok3.k$b */
    public static final class b extends AbstractC57861u.a {

        /* renamed from: a */
        public Long f230118a;

        /* renamed from: b */
        public Long f230119b;

        /* renamed from: c */
        public AbstractC57855o f230120c;

        /* renamed from: d */
        public Integer f230121d;

        /* renamed from: e */
        public String f230122e;

        /* renamed from: f */
        public List<AbstractC57860t> f230123f;

        /* renamed from: g */
        public EnumC57864x f230124g;

        @Override // ok3.AbstractC57861u.a
        /* renamed from: a */
        public AbstractC57861u mo181039a() {
            String str = "";
            if (this.f230118a == null) {
                str = " requestTimeMs";
            }
            if (this.f230119b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new C57851k(this.f230118a.longValue(), this.f230119b.longValue(), this.f230120c, this.f230121d, this.f230122e, this.f230123f, this.f230124g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: b */
        public AbstractC57861u.a mo181040b(AbstractC57855o abstractC57855o) {
            this.f230120c = abstractC57855o;
            return this;
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: c */
        public AbstractC57861u.a mo181041c(List<AbstractC57860t> list) {
            this.f230123f = list;
            return this;
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: d */
        public AbstractC57861u.a mo181042d(Integer num) {
            this.f230121d = num;
            return this;
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: e */
        public AbstractC57861u.a mo181043e(String str) {
            this.f230122e = str;
            return this;
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: f */
        public AbstractC57861u.a mo181044f(EnumC57864x enumC57864x) {
            this.f230124g = enumC57864x;
            return this;
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: g */
        public AbstractC57861u.a mo181045g(long j14) {
            this.f230118a = Long.valueOf(j14);
            return this;
        }

        @Override // ok3.AbstractC57861u.a
        /* renamed from: h */
        public AbstractC57861u.a mo181046h(long j14) {
            this.f230119b = Long.valueOf(j14);
            return this;
        }
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: b */
    public AbstractC57855o mo181032b() {
        return this.f230113c;
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: c */
    public List<AbstractC57860t> mo181033c() {
        return this.f230116f;
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: d */
    public Integer mo181034d() {
        return this.f230114d;
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: e */
    public String mo181035e() {
        return this.f230115e;
    }

    public boolean equals(Object obj) {
        AbstractC57855o abstractC57855o;
        Integer num;
        String str;
        List<AbstractC57860t> list;
        EnumC57864x enumC57864x;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57861u) {
            AbstractC57861u abstractC57861u = (AbstractC57861u) obj;
            if (this.f230111a == abstractC57861u.mo181037g() && this.f230112b == abstractC57861u.mo181038h() && ((abstractC57855o = this.f230113c) != null ? abstractC57855o.equals(abstractC57861u.mo181032b()) : abstractC57861u.mo181032b() == null) && ((num = this.f230114d) != null ? num.equals(abstractC57861u.mo181034d()) : abstractC57861u.mo181034d() == null) && ((str = this.f230115e) != null ? str.equals(abstractC57861u.mo181035e()) : abstractC57861u.mo181035e() == null) && ((list = this.f230116f) != null ? list.equals(abstractC57861u.mo181033c()) : abstractC57861u.mo181033c() == null) && ((enumC57864x = this.f230117g) != null ? enumC57864x.equals(abstractC57861u.mo181036f()) : abstractC57861u.mo181036f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: f */
    public EnumC57864x mo181036f() {
        return this.f230117g;
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: g */
    public long mo181037g() {
        return this.f230111a;
    }

    @Override // ok3.AbstractC57861u
    /* renamed from: h */
    public long mo181038h() {
        return this.f230112b;
    }

    public int hashCode() {
        long j14 = this.f230111a;
        long j15 = this.f230112b;
        int i14 = (((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j15 >>> 32) ^ j15))) * 1000003;
        AbstractC57855o abstractC57855o = this.f230113c;
        int iHashCode = (i14 ^ (abstractC57855o == null ? 0 : abstractC57855o.hashCode())) * 1000003;
        Integer num = this.f230114d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f230115e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<AbstractC57860t> list = this.f230116f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        EnumC57864x enumC57864x = this.f230117g;
        return iHashCode4 ^ (enumC57864x != null ? enumC57864x.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f230111a + ", requestUptimeMs=" + this.f230112b + ", clientInfo=" + this.f230113c + ", logSource=" + this.f230114d + ", logSourceName=" + this.f230115e + ", logEvents=" + this.f230116f + ", qosTier=" + this.f230117g + "}";
    }

    public C57851k(long j14, long j15, AbstractC57855o abstractC57855o, Integer num, String str, List<AbstractC57860t> list, EnumC57864x enumC57864x) {
        this.f230111a = j14;
        this.f230112b = j15;
        this.f230113c = abstractC57855o;
        this.f230114d = num;
        this.f230115e = str;
        this.f230116f = list;
        this.f230117g = enumC57864x;
    }
}
