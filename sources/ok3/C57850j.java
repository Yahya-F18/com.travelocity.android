package ok3;

import java.util.Arrays;
import ok3.AbstractC57860t;

/* compiled from: AutoValue_LogEvent.java */
/* renamed from: ok3.j */
/* loaded from: classes10.dex */
public final class C57850j extends AbstractC57860t {

    /* renamed from: a */
    public final long f230093a;

    /* renamed from: b */
    public final Integer f230094b;

    /* renamed from: c */
    public final AbstractC57856p f230095c;

    /* renamed from: d */
    public final long f230096d;

    /* renamed from: e */
    public final byte[] f230097e;

    /* renamed from: f */
    public final String f230098f;

    /* renamed from: g */
    public final long f230099g;

    /* renamed from: h */
    public final AbstractC57863w f230100h;

    /* renamed from: i */
    public final AbstractC57857q f230101i;

    /* compiled from: AutoValue_LogEvent.java */
    /* renamed from: ok3.j$b */
    public static final class b extends AbstractC57860t.a {

        /* renamed from: a */
        public Long f230102a;

        /* renamed from: b */
        public Integer f230103b;

        /* renamed from: c */
        public AbstractC57856p f230104c;

        /* renamed from: d */
        public Long f230105d;

        /* renamed from: e */
        public byte[] f230106e;

        /* renamed from: f */
        public String f230107f;

        /* renamed from: g */
        public Long f230108g;

        /* renamed from: h */
        public AbstractC57863w f230109h;

        /* renamed from: i */
        public AbstractC57857q f230110i;

        @Override // ok3.AbstractC57860t.a
        /* renamed from: a */
        public AbstractC57860t mo181022a() {
            String str = "";
            if (this.f230102a == null) {
                str = " eventTimeMs";
            }
            if (this.f230105d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f230108g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new C57850j(this.f230102a.longValue(), this.f230103b, this.f230104c, this.f230105d.longValue(), this.f230106e, this.f230107f, this.f230108g.longValue(), this.f230109h, this.f230110i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: b */
        public AbstractC57860t.a mo181023b(AbstractC57856p abstractC57856p) {
            this.f230104c = abstractC57856p;
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: c */
        public AbstractC57860t.a mo181024c(Integer num) {
            this.f230103b = num;
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: d */
        public AbstractC57860t.a mo181025d(long j14) {
            this.f230102a = Long.valueOf(j14);
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: e */
        public AbstractC57860t.a mo181026e(long j14) {
            this.f230105d = Long.valueOf(j14);
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: f */
        public AbstractC57860t.a mo181027f(AbstractC57857q abstractC57857q) {
            this.f230110i = abstractC57857q;
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: g */
        public AbstractC57860t.a mo181028g(AbstractC57863w abstractC57863w) {
            this.f230109h = abstractC57863w;
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: h */
        public AbstractC57860t.a mo181029h(byte[] bArr) {
            this.f230106e = bArr;
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: i */
        public AbstractC57860t.a mo181030i(String str) {
            this.f230107f = str;
            return this;
        }

        @Override // ok3.AbstractC57860t.a
        /* renamed from: j */
        public AbstractC57860t.a mo181031j(long j14) {
            this.f230108g = Long.valueOf(j14);
            return this;
        }
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: b */
    public AbstractC57856p mo181013b() {
        return this.f230095c;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: c */
    public Integer mo181014c() {
        return this.f230094b;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: d */
    public long mo181015d() {
        return this.f230093a;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: e */
    public long mo181016e() {
        return this.f230096d;
    }

    public boolean equals(Object obj) {
        Integer num;
        AbstractC57856p abstractC57856p;
        String str;
        AbstractC57863w abstractC57863w;
        AbstractC57857q abstractC57857q;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57860t) {
            AbstractC57860t abstractC57860t = (AbstractC57860t) obj;
            if (this.f230093a == abstractC57860t.mo181015d() && ((num = this.f230094b) != null ? num.equals(abstractC57860t.mo181014c()) : abstractC57860t.mo181014c() == null) && ((abstractC57856p = this.f230095c) != null ? abstractC57856p.equals(abstractC57860t.mo181013b()) : abstractC57860t.mo181013b() == null) && this.f230096d == abstractC57860t.mo181016e()) {
                if (Arrays.equals(this.f230097e, abstractC57860t instanceof C57850j ? ((C57850j) abstractC57860t).f230097e : abstractC57860t.mo181019h()) && ((str = this.f230098f) != null ? str.equals(abstractC57860t.mo181020i()) : abstractC57860t.mo181020i() == null) && this.f230099g == abstractC57860t.mo181021j() && ((abstractC57863w = this.f230100h) != null ? abstractC57863w.equals(abstractC57860t.mo181018g()) : abstractC57860t.mo181018g() == null) && ((abstractC57857q = this.f230101i) != null ? abstractC57857q.equals(abstractC57860t.mo181017f()) : abstractC57860t.mo181017f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: f */
    public AbstractC57857q mo181017f() {
        return this.f230101i;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: g */
    public AbstractC57863w mo181018g() {
        return this.f230100h;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: h */
    public byte[] mo181019h() {
        return this.f230097e;
    }

    public int hashCode() {
        long j14 = this.f230093a;
        int i14 = (((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f230094b;
        int iHashCode = (i14 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        AbstractC57856p abstractC57856p = this.f230095c;
        int iHashCode2 = abstractC57856p == null ? 0 : abstractC57856p.hashCode();
        long j15 = this.f230096d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f230097e)) * 1000003;
        String str = this.f230098f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j16 = this.f230099g;
        int i15 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j16 >>> 32) ^ j16))) * 1000003;
        AbstractC57863w abstractC57863w = this.f230100h;
        int iHashCode5 = (i15 ^ (abstractC57863w == null ? 0 : abstractC57863w.hashCode())) * 1000003;
        AbstractC57857q abstractC57857q = this.f230101i;
        return iHashCode5 ^ (abstractC57857q != null ? abstractC57857q.hashCode() : 0);
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: i */
    public String mo181020i() {
        return this.f230098f;
    }

    @Override // ok3.AbstractC57860t
    /* renamed from: j */
    public long mo181021j() {
        return this.f230099g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f230093a + ", eventCode=" + this.f230094b + ", complianceData=" + this.f230095c + ", eventUptimeMs=" + this.f230096d + ", sourceExtension=" + Arrays.toString(this.f230097e) + ", sourceExtensionJsonProto3=" + this.f230098f + ", timezoneOffsetSeconds=" + this.f230099g + ", networkConnectionInfo=" + this.f230100h + ", experimentIds=" + this.f230101i + "}";
    }

    public C57850j(long j14, Integer num, AbstractC57856p abstractC57856p, long j15, byte[] bArr, String str, long j16, AbstractC57863w abstractC57863w, AbstractC57857q abstractC57857q) {
        this.f230093a = j14;
        this.f230094b = num;
        this.f230095c = abstractC57856p;
        this.f230096d = j15;
        this.f230097e = bArr;
        this.f230098f = str;
        this.f230099g = j16;
        this.f230100h = abstractC57863w;
        this.f230101i = abstractC57857q;
    }
}
