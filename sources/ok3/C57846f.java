package ok3;

import ok3.AbstractC57856p;

/* compiled from: AutoValue_ComplianceData.java */
/* renamed from: ok3.f */
/* loaded from: classes10.dex */
public final class C57846f extends AbstractC57856p {

    /* renamed from: a */
    public final AbstractC57859s f230081a;

    /* renamed from: b */
    public final AbstractC57856p.b f230082b;

    /* compiled from: AutoValue_ComplianceData.java */
    /* renamed from: ok3.f$b */
    public static final class b extends AbstractC57856p.a {

        /* renamed from: a */
        public AbstractC57859s f230083a;

        /* renamed from: b */
        public AbstractC57856p.b f230084b;

        @Override // ok3.AbstractC57856p.a
        /* renamed from: a */
        public AbstractC57856p mo180999a() {
            return new C57846f(this.f230083a, this.f230084b);
        }

        @Override // ok3.AbstractC57856p.a
        /* renamed from: b */
        public AbstractC57856p.a mo181000b(AbstractC57859s abstractC57859s) {
            this.f230083a = abstractC57859s;
            return this;
        }

        @Override // ok3.AbstractC57856p.a
        /* renamed from: c */
        public AbstractC57856p.a mo181001c(AbstractC57856p.b bVar) {
            this.f230084b = bVar;
            return this;
        }
    }

    @Override // ok3.AbstractC57856p
    /* renamed from: b */
    public AbstractC57859s mo180997b() {
        return this.f230081a;
    }

    @Override // ok3.AbstractC57856p
    /* renamed from: c */
    public AbstractC57856p.b mo180998c() {
        return this.f230082b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57856p) {
            AbstractC57856p abstractC57856p = (AbstractC57856p) obj;
            AbstractC57859s abstractC57859s = this.f230081a;
            if (abstractC57859s != null ? abstractC57859s.equals(abstractC57856p.mo180997b()) : abstractC57856p.mo180997b() == null) {
                AbstractC57856p.b bVar = this.f230082b;
                if (bVar != null ? bVar.equals(abstractC57856p.mo180998c()) : abstractC57856p.mo180998c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC57859s abstractC57859s = this.f230081a;
        int iHashCode = ((abstractC57859s == null ? 0 : abstractC57859s.hashCode()) ^ 1000003) * 1000003;
        AbstractC57856p.b bVar = this.f230082b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f230081a + ", productIdOrigin=" + this.f230082b + "}";
    }

    public C57846f(AbstractC57859s abstractC57859s, AbstractC57856p.b bVar) {
        this.f230081a = abstractC57859s;
        this.f230082b = bVar;
    }
}
