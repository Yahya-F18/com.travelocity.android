package qk3;

import java.util.Arrays;
import pk3.AbstractC60505i;
import qk3.AbstractC62594f;

/* compiled from: AutoValue_BackendRequest.java */
/* renamed from: qk3.a */
/* loaded from: classes10.dex */
public final class C62589a extends AbstractC62594f {

    /* renamed from: a */
    public final Iterable<AbstractC60505i> f249252a;

    /* renamed from: b */
    public final byte[] f249253b;

    /* compiled from: AutoValue_BackendRequest.java */
    /* renamed from: qk3.a$b */
    public static final class b extends AbstractC62594f.a {

        /* renamed from: a */
        public Iterable<AbstractC60505i> f249254a;

        /* renamed from: b */
        public byte[] f249255b;

        @Override // qk3.AbstractC62594f.a
        /* renamed from: a */
        public AbstractC62594f mo194844a() {
            String str = "";
            if (this.f249254a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new C62589a(this.f249254a, this.f249255b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // qk3.AbstractC62594f.a
        /* renamed from: b */
        public AbstractC62594f.a mo194845b(Iterable<AbstractC60505i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f249254a = iterable;
            return this;
        }

        @Override // qk3.AbstractC62594f.a
        /* renamed from: c */
        public AbstractC62594f.a mo194846c(byte[] bArr) {
            this.f249255b = bArr;
            return this;
        }
    }

    @Override // qk3.AbstractC62594f
    /* renamed from: b */
    public Iterable<AbstractC60505i> mo194842b() {
        return this.f249252a;
    }

    @Override // qk3.AbstractC62594f
    /* renamed from: c */
    public byte[] mo194843c() {
        return this.f249253b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62594f) {
            AbstractC62594f abstractC62594f = (AbstractC62594f) obj;
            if (this.f249252a.equals(abstractC62594f.mo194842b())) {
                if (Arrays.equals(this.f249253b, abstractC62594f instanceof C62589a ? ((C62589a) abstractC62594f).f249253b : abstractC62594f.mo194843c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f249253b) ^ ((this.f249252a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f249252a + ", extras=" + Arrays.toString(this.f249253b) + "}";
    }

    public C62589a(Iterable<AbstractC60505i> iterable, byte[] bArr) {
        this.f249252a = iterable;
        this.f249253b = bArr;
    }
}
