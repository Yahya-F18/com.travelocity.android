package ok3;

import java.util.Arrays;
import ok3.AbstractC57857q;

/* compiled from: AutoValue_ExperimentIds.java */
/* renamed from: ok3.g */
/* loaded from: classes10.dex */
public final class C57847g extends AbstractC57857q {

    /* renamed from: a */
    public final byte[] f230085a;

    /* renamed from: b */
    public final byte[] f230086b;

    /* compiled from: AutoValue_ExperimentIds.java */
    /* renamed from: ok3.g$b */
    public static final class b extends AbstractC57857q.a {

        /* renamed from: a */
        public byte[] f230087a;

        /* renamed from: b */
        public byte[] f230088b;

        @Override // ok3.AbstractC57857q.a
        /* renamed from: a */
        public AbstractC57857q mo181004a() {
            return new C57847g(this.f230087a, this.f230088b);
        }

        @Override // ok3.AbstractC57857q.a
        /* renamed from: b */
        public AbstractC57857q.a mo181005b(byte[] bArr) {
            this.f230087a = bArr;
            return this;
        }

        @Override // ok3.AbstractC57857q.a
        /* renamed from: c */
        public AbstractC57857q.a mo181006c(byte[] bArr) {
            this.f230088b = bArr;
            return this;
        }
    }

    @Override // ok3.AbstractC57857q
    /* renamed from: b */
    public byte[] mo181002b() {
        return this.f230085a;
    }

    @Override // ok3.AbstractC57857q
    /* renamed from: c */
    public byte[] mo181003c() {
        return this.f230086b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57857q) {
            AbstractC57857q abstractC57857q = (AbstractC57857q) obj;
            boolean z14 = abstractC57857q instanceof C57847g;
            if (Arrays.equals(this.f230085a, z14 ? ((C57847g) abstractC57857q).f230085a : abstractC57857q.mo181002b())) {
                if (Arrays.equals(this.f230086b, z14 ? ((C57847g) abstractC57857q).f230086b : abstractC57857q.mo181003c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f230086b) ^ ((Arrays.hashCode(this.f230085a) ^ 1000003) * 1000003);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f230085a) + ", encryptedBlob=" + Arrays.toString(this.f230086b) + "}";
    }

    public C57847g(byte[] bArr, byte[] bArr2) {
        this.f230085a = bArr;
        this.f230086b = bArr2;
    }
}
