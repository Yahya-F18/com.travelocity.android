package tj3;

import aj3.InterfaceC1135e0;
import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import hj3.C32267k;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import sj3.AbstractC68909e;
import sj3.InterfaceC68910f;

/* compiled from: AsPropertyTypeDeserializer.java */
/* renamed from: tj3.g */
/* loaded from: classes10.dex */
public class C72726g extends C72720a {
    private static final long serialVersionUID = 1;

    /* renamed from: l */
    public final InterfaceC1135e0.a f293626l;

    /* renamed from: m */
    public final String f293627m;

    public C72726g(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, String str, boolean z14, AbstractC34821j abstractC34821j2, InterfaceC1135e0.a aVar) {
        super(abstractC34821j, interfaceC68910f, str, z14, abstractC34821j2);
        InterfaceC34815d interfaceC34815d = this.f293647f;
        this.f293627m = interfaceC34815d == null ? String.format("missing type id property '%s'", this.f293649h) : String.format("missing type id property '%s' (for POJO property '%s')", this.f293649h, interfaceC34815d.getName());
        this.f293626l = aVar;
    }

    @Override // tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: c */
    public Object mo215294c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC6657h.mo28923b1(EnumC6659j.START_ARRAY) ? super.mo215295d(abstractC6657h, abstractC34818g) : mo215296e(abstractC6657h, abstractC34818g);
    }

    @Override // tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: e */
    public Object mo215296e(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strMo28918N0;
        Object objMo4104C0;
        if (abstractC6657h.mo4121d() && (objMo4104C0 = abstractC6657h.mo4104C0()) != null) {
            return m229110n(abstractC6657h, abstractC34818g, objMo4104C0);
        }
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        C1280y c1280yM104011y = null;
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        } else if (enumC6659jMo28929g != EnumC6659j.FIELD_NAME) {
            return m229085y(abstractC6657h, abstractC34818g, null, this.f293627m);
        }
        boolean zM104004u0 = abstractC34818g.m104004u0(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            if ((strMo4122f.equals(this.f293649h) || (zM104004u0 && strMo4122f.equalsIgnoreCase(this.f293649h))) && (strMo28918N0 = abstractC6657h.mo28918N0()) != null) {
                return m229084x(abstractC6657h, abstractC34818g, c1280yM104011y, strMo28918N0);
            }
            if (c1280yM104011y == null) {
                c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
            }
            c1280yM104011y.mo4102z0(strMo4122f);
            c1280yM104011y.m4061N1(abstractC6657h);
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        return m229085y(abstractC6657h, abstractC34818g, c1280yM104011y, this.f293627m);
    }

    @Override // tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: g */
    public AbstractC68909e mo215298g(InterfaceC34815d interfaceC34815d) {
        return interfaceC34815d == this.f293647f ? this : new C72726g(this, interfaceC34815d);
    }

    @Override // tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: l */
    public InterfaceC1135e0.a mo215302l() {
        return this.f293626l;
    }

    /* renamed from: x */
    public Object m229084x(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C1280y c1280y, String str) throws IOException {
        AbstractC34822k<Object> abstractC34822kM229112p = m229112p(abstractC34818g, str);
        if (this.f293650i) {
            if (c1280y == null) {
                c1280y = abstractC34818g.m104011y(abstractC6657h);
            }
            c1280y.mo4102z0(abstractC6657h.mo4122f());
            c1280y.mo4094s1(str);
        }
        if (c1280y != null) {
            abstractC6657h.mo28926e();
            abstractC6657h = C32267k.m95559w1(false, c1280y.m4056K1(abstractC6657h), abstractC6657h);
        }
        if (abstractC6657h.mo28929g() != EnumC6659j.END_OBJECT) {
            abstractC6657h.mo4128l1();
        }
        return abstractC34822kM229112p.deserialize(abstractC6657h, abstractC34818g);
    }

    /* renamed from: y */
    public Object m229085y(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C1280y c1280y, String str) throws IOException {
        if (!mo215303m()) {
            Object objM215292a = AbstractC68909e.m215292a(abstractC6657h, abstractC34818g, this.f293646e);
            if (objM215292a != null) {
                return objM215292a;
            }
            if (abstractC6657h.mo28928f1()) {
                return super.mo215294c(abstractC6657h, abstractC34818g);
            }
            if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING) && abstractC34818g.m104002t0(EnumC34819h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && abstractC6657h.mo4132q0().trim().isEmpty()) {
                return null;
            }
        }
        AbstractC34822k<Object> abstractC34822kM229111o = m229111o(abstractC34818g);
        if (abstractC34822kM229111o == null) {
            AbstractC34821j abstractC34821jM229113q = m229113q(abstractC34818g, str);
            if (abstractC34821jM229113q == null) {
                return null;
            }
            abstractC34822kM229111o = abstractC34818g.m103950I(abstractC34821jM229113q, this.f293647f);
        }
        if (c1280y != null) {
            c1280y.mo4095t0();
            abstractC6657h = c1280y.m4056K1(abstractC6657h);
            abstractC6657h.mo4128l1();
        }
        return abstractC34822kM229111o.deserialize(abstractC6657h, abstractC34818g);
    }

    public C72726g(C72726g c72726g, InterfaceC34815d interfaceC34815d) {
        String str;
        super(c72726g, interfaceC34815d);
        InterfaceC34815d interfaceC34815d2 = this.f293647f;
        if (interfaceC34815d2 == null) {
            str = String.format("missing type id property '%s'", this.f293649h);
        } else {
            str = String.format("missing type id property '%s' (for POJO property '%s')", this.f293649h, interfaceC34815d2.getName());
        }
        this.f293627m = str;
        this.f293626l = c72726g.f293626l;
    }
}
