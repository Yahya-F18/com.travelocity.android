package pn3;

/* compiled from: AutoValue_RolloutAssignment.java */
/* renamed from: pn3.b */
/* loaded from: classes10.dex */
public final class C60631b extends AbstractC60639j {

    /* renamed from: b */
    public final String f241033b;

    /* renamed from: c */
    public final String f241034c;

    /* renamed from: d */
    public final String f241035d;

    /* renamed from: e */
    public final String f241036e;

    /* renamed from: f */
    public final long f241037f;

    public C60631b(String str, String str2, String str3, String str4, long j14) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f241033b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f241034c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f241035d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f241036e = str4;
        this.f241037f = j14;
    }

    @Override // pn3.AbstractC60639j
    /* renamed from: c */
    public String mo189318c() {
        return this.f241034c;
    }

    @Override // pn3.AbstractC60639j
    /* renamed from: d */
    public String mo189319d() {
        return this.f241035d;
    }

    @Override // pn3.AbstractC60639j
    /* renamed from: e */
    public String mo189320e() {
        return this.f241033b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC60639j) {
            AbstractC60639j abstractC60639j = (AbstractC60639j) obj;
            if (this.f241033b.equals(abstractC60639j.mo189320e()) && this.f241034c.equals(abstractC60639j.mo189318c()) && this.f241035d.equals(abstractC60639j.mo189319d()) && this.f241036e.equals(abstractC60639j.mo189322g()) && this.f241037f == abstractC60639j.mo189321f()) {
                return true;
            }
        }
        return false;
    }

    @Override // pn3.AbstractC60639j
    /* renamed from: f */
    public long mo189321f() {
        return this.f241037f;
    }

    @Override // pn3.AbstractC60639j
    /* renamed from: g */
    public String mo189322g() {
        return this.f241036e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f241033b.hashCode() ^ 1000003) * 1000003) ^ this.f241034c.hashCode()) * 1000003) ^ this.f241035d.hashCode()) * 1000003) ^ this.f241036e.hashCode()) * 1000003;
        long j14 = this.f241037f;
        return ((int) (j14 ^ (j14 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f241033b + ", parameterKey=" + this.f241034c + ", parameterValue=" + this.f241035d + ", variantId=" + this.f241036e + ", templateVersion=" + this.f241037f + "}";
    }
}
