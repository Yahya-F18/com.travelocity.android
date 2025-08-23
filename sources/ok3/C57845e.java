package ok3;

import ok3.AbstractC57855o;

/* compiled from: AutoValue_ClientInfo.java */
/* renamed from: ok3.e */
/* loaded from: classes10.dex */
public final class C57845e extends AbstractC57855o {

    /* renamed from: a */
    public final AbstractC57855o.b f230077a;

    /* renamed from: b */
    public final AbstractC57841a f230078b;

    /* compiled from: AutoValue_ClientInfo.java */
    /* renamed from: ok3.e$b */
    public static final class b extends AbstractC57855o.a {

        /* renamed from: a */
        public AbstractC57855o.b f230079a;

        /* renamed from: b */
        public AbstractC57841a f230080b;

        @Override // ok3.AbstractC57855o.a
        /* renamed from: a */
        public AbstractC57855o mo180994a() {
            return new C57845e(this.f230079a, this.f230080b);
        }

        @Override // ok3.AbstractC57855o.a
        /* renamed from: b */
        public AbstractC57855o.a mo180995b(AbstractC57841a abstractC57841a) {
            this.f230080b = abstractC57841a;
            return this;
        }

        @Override // ok3.AbstractC57855o.a
        /* renamed from: c */
        public AbstractC57855o.a mo180996c(AbstractC57855o.b bVar) {
            this.f230079a = bVar;
            return this;
        }
    }

    @Override // ok3.AbstractC57855o
    /* renamed from: b */
    public AbstractC57841a mo180992b() {
        return this.f230078b;
    }

    @Override // ok3.AbstractC57855o
    /* renamed from: c */
    public AbstractC57855o.b mo180993c() {
        return this.f230077a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57855o) {
            AbstractC57855o abstractC57855o = (AbstractC57855o) obj;
            AbstractC57855o.b bVar = this.f230077a;
            if (bVar != null ? bVar.equals(abstractC57855o.mo180993c()) : abstractC57855o.mo180993c() == null) {
                AbstractC57841a abstractC57841a = this.f230078b;
                if (abstractC57841a != null ? abstractC57841a.equals(abstractC57855o.mo180992b()) : abstractC57855o.mo180992b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC57855o.b bVar = this.f230077a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC57841a abstractC57841a = this.f230078b;
        return iHashCode ^ (abstractC57841a != null ? abstractC57841a.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f230077a + ", androidClientInfo=" + this.f230078b + "}";
    }

    public C57845e(AbstractC57855o.b bVar, AbstractC57841a abstractC57841a) {
        this.f230077a = bVar;
        this.f230078b = abstractC57841a;
    }
}
