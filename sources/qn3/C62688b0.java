package qn3;

import qn3.AbstractC62698g0;

/* compiled from: AutoValue_StaticSessionData.java */
/* renamed from: qn3.b0 */
/* loaded from: classes10.dex */
public final class C62688b0 extends AbstractC62698g0 {

    /* renamed from: a */
    public final AbstractC62698g0.a f249804a;

    /* renamed from: b */
    public final AbstractC62698g0.c f249805b;

    /* renamed from: c */
    public final AbstractC62698g0.b f249806c;

    public C62688b0(AbstractC62698g0.a aVar, AbstractC62698g0.c cVar, AbstractC62698g0.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f249804a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f249805b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f249806c = bVar;
    }

    @Override // qn3.AbstractC62698g0
    /* renamed from: a */
    public AbstractC62698g0.a mo195110a() {
        return this.f249804a;
    }

    @Override // qn3.AbstractC62698g0
    /* renamed from: c */
    public AbstractC62698g0.b mo195111c() {
        return this.f249806c;
    }

    @Override // qn3.AbstractC62698g0
    /* renamed from: d */
    public AbstractC62698g0.c mo195112d() {
        return this.f249805b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62698g0) {
            AbstractC62698g0 abstractC62698g0 = (AbstractC62698g0) obj;
            if (this.f249804a.equals(abstractC62698g0.mo195110a()) && this.f249805b.equals(abstractC62698g0.mo195112d()) && this.f249806c.equals(abstractC62698g0.mo195111c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f249806c.hashCode() ^ ((((this.f249804a.hashCode() ^ 1000003) * 1000003) ^ this.f249805b.hashCode()) * 1000003);
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f249804a + ", osData=" + this.f249805b + ", deviceData=" + this.f249806c + "}";
    }
}
