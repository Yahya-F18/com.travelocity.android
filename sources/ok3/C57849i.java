package ok3;

import ok3.AbstractC57859s;

/* compiled from: AutoValue_ExternalPrivacyContext.java */
/* renamed from: ok3.i */
/* loaded from: classes10.dex */
public final class C57849i extends AbstractC57859s {

    /* renamed from: a */
    public final AbstractC57858r f230091a;

    /* compiled from: AutoValue_ExternalPrivacyContext.java */
    /* renamed from: ok3.i$b */
    public static final class b extends AbstractC57859s.a {

        /* renamed from: a */
        public AbstractC57858r f230092a;

        @Override // ok3.AbstractC57859s.a
        /* renamed from: a */
        public AbstractC57859s mo181011a() {
            return new C57849i(this.f230092a);
        }

        @Override // ok3.AbstractC57859s.a
        /* renamed from: b */
        public AbstractC57859s.a mo181012b(AbstractC57858r abstractC57858r) {
            this.f230092a = abstractC57858r;
            return this;
        }
    }

    @Override // ok3.AbstractC57859s
    /* renamed from: b */
    public AbstractC57858r mo181010b() {
        return this.f230091a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC57859s)) {
            return false;
        }
        AbstractC57859s abstractC57859s = (AbstractC57859s) obj;
        AbstractC57858r abstractC57858r = this.f230091a;
        return abstractC57858r == null ? abstractC57859s.mo181010b() == null : abstractC57858r.equals(abstractC57859s.mo181010b());
    }

    public int hashCode() {
        AbstractC57858r abstractC57858r = this.f230091a;
        return (abstractC57858r == null ? 0 : abstractC57858r.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f230091a + "}";
    }

    public C57849i(AbstractC57858r abstractC57858r) {
        this.f230091a = abstractC57858r;
    }
}
