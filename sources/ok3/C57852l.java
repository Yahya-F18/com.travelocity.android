package ok3;

/* compiled from: AutoValue_LogResponse.java */
/* renamed from: ok3.l */
/* loaded from: classes10.dex */
public final class C57852l extends AbstractC57862v {

    /* renamed from: a */
    public final long f230125a;

    public C57852l(long j14) {
        this.f230125a = j14;
    }

    @Override // ok3.AbstractC57862v
    /* renamed from: c */
    public long mo181047c() {
        return this.f230125a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC57862v) && this.f230125a == ((AbstractC57862v) obj).mo181047c();
    }

    public int hashCode() {
        long j14 = this.f230125a;
        return ((int) (j14 ^ (j14 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f230125a + "}";
    }
}
