package qk3;

import qk3.AbstractC62595g;

/* compiled from: AutoValue_BackendResponse.java */
/* renamed from: qk3.b */
/* loaded from: classes10.dex */
public final class C62590b extends AbstractC62595g {

    /* renamed from: a */
    public final AbstractC62595g.a f249256a;

    /* renamed from: b */
    public final long f249257b;

    public C62590b(AbstractC62595g.a aVar, long j14) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f249256a = aVar;
        this.f249257b = j14;
    }

    @Override // qk3.AbstractC62595g
    /* renamed from: b */
    public long mo194847b() {
        return this.f249257b;
    }

    @Override // qk3.AbstractC62595g
    /* renamed from: c */
    public AbstractC62595g.a mo194848c() {
        return this.f249256a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62595g) {
            AbstractC62595g abstractC62595g = (AbstractC62595g) obj;
            if (this.f249256a.equals(abstractC62595g.mo194848c()) && this.f249257b == abstractC62595g.mo194847b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f249256a.hashCode() ^ 1000003) * 1000003;
        long j14 = this.f249257b;
        return ((int) (j14 ^ (j14 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "BackendResponse{status=" + this.f249256a + ", nextRequestWaitMillis=" + this.f249257b + "}";
    }
}
