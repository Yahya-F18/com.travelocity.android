package ko3;

import androidx.annotation.NonNull;
import ko3.AbstractC41035f;

/* compiled from: AutoValue_TokenResult.java */
/* renamed from: ko3.b */
/* loaded from: classes10.dex */
public final class C41031b extends AbstractC41035f {

    /* renamed from: a */
    public final String f159847a;

    /* renamed from: b */
    public final long f159848b;

    /* renamed from: c */
    public final AbstractC41035f.b f159849c;

    /* compiled from: AutoValue_TokenResult.java */
    /* renamed from: ko3.b$b */
    public static final class b extends AbstractC41035f.a {

        /* renamed from: a */
        public String f159850a;

        /* renamed from: b */
        public Long f159851b;

        /* renamed from: c */
        public AbstractC41035f.b f159852c;

        @Override // ko3.AbstractC41035f.a
        /* renamed from: a */
        public AbstractC41035f mo122916a() {
            String str = "";
            if (this.f159851b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new C41031b(this.f159850a, this.f159851b.longValue(), this.f159852c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ko3.AbstractC41035f.a
        /* renamed from: b */
        public AbstractC41035f.a mo122917b(AbstractC41035f.b bVar) {
            this.f159852c = bVar;
            return this;
        }

        @Override // ko3.AbstractC41035f.a
        /* renamed from: c */
        public AbstractC41035f.a mo122918c(String str) {
            this.f159850a = str;
            return this;
        }

        @Override // ko3.AbstractC41035f.a
        /* renamed from: d */
        public AbstractC41035f.a mo122919d(long j14) {
            this.f159851b = Long.valueOf(j14);
            return this;
        }
    }

    @Override // ko3.AbstractC41035f
    /* renamed from: b */
    public AbstractC41035f.b mo122913b() {
        return this.f159849c;
    }

    @Override // ko3.AbstractC41035f
    /* renamed from: c */
    public String mo122914c() {
        return this.f159847a;
    }

    @Override // ko3.AbstractC41035f
    @NonNull
    /* renamed from: d */
    public long mo122915d() {
        return this.f159848b;
    }

    public boolean equals(Object obj) {
        AbstractC41035f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC41035f) {
            AbstractC41035f abstractC41035f = (AbstractC41035f) obj;
            String str = this.f159847a;
            if (str != null ? str.equals(abstractC41035f.mo122914c()) : abstractC41035f.mo122914c() == null) {
                if (this.f159848b == abstractC41035f.mo122915d() && ((bVar = this.f159849c) != null ? bVar.equals(abstractC41035f.mo122913b()) : abstractC41035f.mo122913b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f159847a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j14 = this.f159848b;
        int i14 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        AbstractC41035f.b bVar = this.f159849c;
        return i14 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f159847a + ", tokenExpirationTimestamp=" + this.f159848b + ", responseCode=" + this.f159849c + "}";
    }

    public C41031b(String str, long j14, AbstractC41035f.b bVar) {
        this.f159847a = str;
        this.f159848b = j14;
        this.f159849c = bVar;
    }
}
