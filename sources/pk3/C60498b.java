package pk3;

import java.util.Arrays;
import java.util.Map;
import pk3.AbstractC60505i;

/* compiled from: AutoValue_EventInternal.java */
/* renamed from: pk3.b */
/* loaded from: classes10.dex */
public final class C60498b extends AbstractC60505i {

    /* renamed from: a */
    public final String f240560a;

    /* renamed from: b */
    public final Integer f240561b;

    /* renamed from: c */
    public final C60504h f240562c;

    /* renamed from: d */
    public final long f240563d;

    /* renamed from: e */
    public final long f240564e;

    /* renamed from: f */
    public final Map<String, String> f240565f;

    /* renamed from: g */
    public final Integer f240566g;

    /* renamed from: h */
    public final String f240567h;

    /* renamed from: i */
    public final byte[] f240568i;

    /* renamed from: j */
    public final byte[] f240569j;

    /* compiled from: AutoValue_EventInternal.java */
    /* renamed from: pk3.b$b */
    public static final class b extends AbstractC60505i.a {

        /* renamed from: a */
        public String f240570a;

        /* renamed from: b */
        public Integer f240571b;

        /* renamed from: c */
        public C60504h f240572c;

        /* renamed from: d */
        public Long f240573d;

        /* renamed from: e */
        public Long f240574e;

        /* renamed from: f */
        public Map<String, String> f240575f;

        /* renamed from: g */
        public Integer f240576g;

        /* renamed from: h */
        public String f240577h;

        /* renamed from: i */
        public byte[] f240578i;

        /* renamed from: j */
        public byte[] f240579j;

        @Override // pk3.AbstractC60505i.a
        /* renamed from: d */
        public AbstractC60505i mo188997d() {
            String str = "";
            if (this.f240570a == null) {
                str = " transportName";
            }
            if (this.f240572c == null) {
                str = str + " encodedPayload";
            }
            if (this.f240573d == null) {
                str = str + " eventMillis";
            }
            if (this.f240574e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f240575f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new C60498b(this.f240570a, this.f240571b, this.f240572c, this.f240573d.longValue(), this.f240574e.longValue(), this.f240575f, this.f240576g, this.f240577h, this.f240578i, this.f240579j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: e */
        public Map<String, String> mo188998e() {
            Map<String, String> map = this.f240575f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: f */
        public AbstractC60505i.a mo188999f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f240575f = map;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: g */
        public AbstractC60505i.a mo189000g(Integer num) {
            this.f240571b = num;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: h */
        public AbstractC60505i.a mo189001h(C60504h c60504h) {
            if (c60504h == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f240572c = c60504h;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: i */
        public AbstractC60505i.a mo189002i(long j14) {
            this.f240573d = Long.valueOf(j14);
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: j */
        public AbstractC60505i.a mo189003j(byte[] bArr) {
            this.f240578i = bArr;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: k */
        public AbstractC60505i.a mo189004k(byte[] bArr) {
            this.f240579j = bArr;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: l */
        public AbstractC60505i.a mo189005l(Integer num) {
            this.f240576g = num;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: m */
        public AbstractC60505i.a mo189006m(String str) {
            this.f240577h = str;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: n */
        public AbstractC60505i.a mo189007n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f240570a = str;
            return this;
        }

        @Override // pk3.AbstractC60505i.a
        /* renamed from: o */
        public AbstractC60505i.a mo189008o(long j14) {
            this.f240574e = Long.valueOf(j14);
            return this;
        }
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: c */
    public Map<String, String> mo188987c() {
        return this.f240565f;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: d */
    public Integer mo188988d() {
        return this.f240561b;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: e */
    public C60504h mo188989e() {
        return this.f240562c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC60505i) {
            AbstractC60505i abstractC60505i = (AbstractC60505i) obj;
            if (this.f240560a.equals(abstractC60505i.mo188995n()) && ((num = this.f240561b) != null ? num.equals(abstractC60505i.mo188988d()) : abstractC60505i.mo188988d() == null) && this.f240562c.equals(abstractC60505i.mo188989e()) && this.f240563d == abstractC60505i.mo188990f() && this.f240564e == abstractC60505i.mo188996o() && this.f240565f.equals(abstractC60505i.mo188987c()) && ((num2 = this.f240566g) != null ? num2.equals(abstractC60505i.mo188993l()) : abstractC60505i.mo188993l() == null) && ((str = this.f240567h) != null ? str.equals(abstractC60505i.mo188994m()) : abstractC60505i.mo188994m() == null)) {
                boolean z14 = abstractC60505i instanceof C60498b;
                if (Arrays.equals(this.f240568i, z14 ? ((C60498b) abstractC60505i).f240568i : abstractC60505i.mo188991g())) {
                    if (Arrays.equals(this.f240569j, z14 ? ((C60498b) abstractC60505i).f240569j : abstractC60505i.mo188992h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: f */
    public long mo188990f() {
        return this.f240563d;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: g */
    public byte[] mo188991g() {
        return this.f240568i;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: h */
    public byte[] mo188992h() {
        return this.f240569j;
    }

    public int hashCode() {
        int iHashCode = (this.f240560a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f240561b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f240562c.hashCode()) * 1000003;
        long j14 = this.f240563d;
        int i14 = (iHashCode2 ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        long j15 = this.f240564e;
        int iHashCode3 = (((i14 ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003) ^ this.f240565f.hashCode()) * 1000003;
        Integer num2 = this.f240566g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f240567h;
        return Arrays.hashCode(this.f240569j) ^ ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f240568i)) * 1000003);
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: l */
    public Integer mo188993l() {
        return this.f240566g;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: m */
    public String mo188994m() {
        return this.f240567h;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: n */
    public String mo188995n() {
        return this.f240560a;
    }

    @Override // pk3.AbstractC60505i
    /* renamed from: o */
    public long mo188996o() {
        return this.f240564e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f240560a + ", code=" + this.f240561b + ", encodedPayload=" + this.f240562c + ", eventMillis=" + this.f240563d + ", uptimeMillis=" + this.f240564e + ", autoMetadata=" + this.f240565f + ", productId=" + this.f240566g + ", pseudonymousId=" + this.f240567h + ", experimentIdsClear=" + Arrays.toString(this.f240568i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f240569j) + "}";
    }

    public C60498b(String str, Integer num, C60504h c60504h, long j14, long j15, Map<String, String> map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f240560a = str;
        this.f240561b = num;
        this.f240562c = c60504h;
        this.f240563d = j14;
        this.f240564e = j15;
        this.f240565f = map;
        this.f240566g = num2;
        this.f240567h = str2;
        this.f240568i = bArr;
        this.f240569j = bArr2;
    }
}
