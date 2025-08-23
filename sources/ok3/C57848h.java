package ok3;

import ok3.AbstractC57858r;

/* compiled from: AutoValue_ExternalPRequestContext.java */
/* renamed from: ok3.h */
/* loaded from: classes10.dex */
public final class C57848h extends AbstractC57858r {

    /* renamed from: a */
    public final Integer f230089a;

    /* compiled from: AutoValue_ExternalPRequestContext.java */
    /* renamed from: ok3.h$b */
    public static final class b extends AbstractC57858r.a {

        /* renamed from: a */
        public Integer f230090a;

        @Override // ok3.AbstractC57858r.a
        /* renamed from: a */
        public AbstractC57858r mo181008a() {
            return new C57848h(this.f230090a);
        }

        @Override // ok3.AbstractC57858r.a
        /* renamed from: b */
        public AbstractC57858r.a mo181009b(Integer num) {
            this.f230090a = num;
            return this;
        }
    }

    @Override // ok3.AbstractC57858r
    /* renamed from: b */
    public Integer mo181007b() {
        return this.f230089a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC57858r)) {
            return false;
        }
        AbstractC57858r abstractC57858r = (AbstractC57858r) obj;
        Integer num = this.f230089a;
        return num == null ? abstractC57858r.mo181007b() == null : num.equals(abstractC57858r.mo181007b());
    }

    public int hashCode() {
        Integer num = this.f230089a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f230089a + "}";
    }

    public C57848h(Integer num) {
        this.f230089a = num;
    }
}
