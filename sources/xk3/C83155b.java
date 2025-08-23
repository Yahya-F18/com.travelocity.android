package xk3;

import pk3.AbstractC60505i;
import pk3.AbstractC60512p;

/* compiled from: AutoValue_PersistedEvent.java */
/* renamed from: xk3.b */
/* loaded from: classes10.dex */
public final class C83155b extends AbstractC83173k {

    /* renamed from: a */
    public final long f343288a;

    /* renamed from: b */
    public final AbstractC60512p f343289b;

    /* renamed from: c */
    public final AbstractC60505i f343290c;

    public C83155b(long j14, AbstractC60512p abstractC60512p, AbstractC60505i abstractC60505i) {
        this.f343288a = j14;
        if (abstractC60512p == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f343289b = abstractC60512p;
        if (abstractC60505i == null) {
            throw new NullPointerException("Null event");
        }
        this.f343290c = abstractC60505i;
    }

    @Override // xk3.AbstractC83173k
    /* renamed from: b */
    public AbstractC60505i mo262436b() {
        return this.f343290c;
    }

    @Override // xk3.AbstractC83173k
    /* renamed from: c */
    public long mo262437c() {
        return this.f343288a;
    }

    @Override // xk3.AbstractC83173k
    /* renamed from: d */
    public AbstractC60512p mo262438d() {
        return this.f343289b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC83173k) {
            AbstractC83173k abstractC83173k = (AbstractC83173k) obj;
            if (this.f343288a == abstractC83173k.mo262437c() && this.f343289b.equals(abstractC83173k.mo262438d()) && this.f343290c.equals(abstractC83173k.mo262436b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j14 = this.f343288a;
        return this.f343290c.hashCode() ^ ((((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ this.f343289b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f343288a + ", transportContext=" + this.f343289b + ", event=" + this.f343290c + "}";
    }
}
