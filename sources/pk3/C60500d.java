package pk3;

import java.util.Arrays;
import mk3.EnumC52413f;
import pk3.AbstractC60512p;

/* compiled from: AutoValue_TransportContext.java */
/* renamed from: pk3.d */
/* loaded from: classes10.dex */
public final class C60500d extends AbstractC60512p {

    /* renamed from: a */
    public final String f240590a;

    /* renamed from: b */
    public final byte[] f240591b;

    /* renamed from: c */
    public final EnumC52413f f240592c;

    /* compiled from: AutoValue_TransportContext.java */
    /* renamed from: pk3.d$b */
    public static final class b extends AbstractC60512p.a {

        /* renamed from: a */
        public String f240593a;

        /* renamed from: b */
        public byte[] f240594b;

        /* renamed from: c */
        public EnumC52413f f240595c;

        @Override // pk3.AbstractC60512p.a
        /* renamed from: a */
        public AbstractC60512p mo189023a() {
            String str = "";
            if (this.f240593a == null) {
                str = " backendName";
            }
            if (this.f240595c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new C60500d(this.f240593a, this.f240594b, this.f240595c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pk3.AbstractC60512p.a
        /* renamed from: b */
        public AbstractC60512p.a mo189024b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f240593a = str;
            return this;
        }

        @Override // pk3.AbstractC60512p.a
        /* renamed from: c */
        public AbstractC60512p.a mo189025c(byte[] bArr) {
            this.f240594b = bArr;
            return this;
        }

        @Override // pk3.AbstractC60512p.a
        /* renamed from: d */
        public AbstractC60512p.a mo189026d(EnumC52413f enumC52413f) {
            if (enumC52413f == null) {
                throw new NullPointerException("Null priority");
            }
            this.f240595c = enumC52413f;
            return this;
        }
    }

    @Override // pk3.AbstractC60512p
    /* renamed from: b */
    public String mo189020b() {
        return this.f240590a;
    }

    @Override // pk3.AbstractC60512p
    /* renamed from: c */
    public byte[] mo189021c() {
        return this.f240591b;
    }

    @Override // pk3.AbstractC60512p
    /* renamed from: d */
    public EnumC52413f mo189022d() {
        return this.f240592c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC60512p) {
            AbstractC60512p abstractC60512p = (AbstractC60512p) obj;
            if (this.f240590a.equals(abstractC60512p.mo189020b())) {
                if (Arrays.equals(this.f240591b, abstractC60512p instanceof C60500d ? ((C60500d) abstractC60512p).f240591b : abstractC60512p.mo189021c()) && this.f240592c.equals(abstractC60512p.mo189022d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f240592c.hashCode() ^ ((((this.f240590a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f240591b)) * 1000003);
    }

    public C60500d(String str, byte[] bArr, EnumC52413f enumC52413f) {
        this.f240590a = str;
        this.f240591b = bArr;
        this.f240592c = enumC52413f;
    }
}
