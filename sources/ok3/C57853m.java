package ok3;

import ok3.AbstractC57863w;

/* compiled from: AutoValue_NetworkConnectionInfo.java */
/* renamed from: ok3.m */
/* loaded from: classes10.dex */
public final class C57853m extends AbstractC57863w {

    /* renamed from: a */
    public final AbstractC57863w.c f230126a;

    /* renamed from: b */
    public final AbstractC57863w.b f230127b;

    /* compiled from: AutoValue_NetworkConnectionInfo.java */
    /* renamed from: ok3.m$b */
    public static final class b extends AbstractC57863w.a {

        /* renamed from: a */
        public AbstractC57863w.c f230128a;

        /* renamed from: b */
        public AbstractC57863w.b f230129b;

        @Override // ok3.AbstractC57863w.a
        /* renamed from: a */
        public AbstractC57863w mo181050a() {
            return new C57853m(this.f230128a, this.f230129b);
        }

        @Override // ok3.AbstractC57863w.a
        /* renamed from: b */
        public AbstractC57863w.a mo181051b(AbstractC57863w.b bVar) {
            this.f230129b = bVar;
            return this;
        }

        @Override // ok3.AbstractC57863w.a
        /* renamed from: c */
        public AbstractC57863w.a mo181052c(AbstractC57863w.c cVar) {
            this.f230128a = cVar;
            return this;
        }
    }

    @Override // ok3.AbstractC57863w
    /* renamed from: b */
    public AbstractC57863w.b mo181048b() {
        return this.f230127b;
    }

    @Override // ok3.AbstractC57863w
    /* renamed from: c */
    public AbstractC57863w.c mo181049c() {
        return this.f230126a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57863w) {
            AbstractC57863w abstractC57863w = (AbstractC57863w) obj;
            AbstractC57863w.c cVar = this.f230126a;
            if (cVar != null ? cVar.equals(abstractC57863w.mo181049c()) : abstractC57863w.mo181049c() == null) {
                AbstractC57863w.b bVar = this.f230127b;
                if (bVar != null ? bVar.equals(abstractC57863w.mo181048b()) : abstractC57863w.mo181048b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC57863w.c cVar = this.f230126a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC57863w.b bVar = this.f230127b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f230126a + ", mobileSubtype=" + this.f230127b + "}";
    }

    public C57853m(AbstractC57863w.c cVar, AbstractC57863w.b bVar) {
        this.f230126a = cVar;
        this.f230127b = bVar;
    }
}
