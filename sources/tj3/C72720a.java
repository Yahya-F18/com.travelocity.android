package tj3;

import aj3.InterfaceC1135e0;
import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import hj3.C32267k;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.io.Serializable;
import sj3.AbstractC68909e;
import sj3.InterfaceC68910f;

/* compiled from: AsArrayTypeDeserializer.java */
/* renamed from: tj3.a */
/* loaded from: classes10.dex */
public class C72720a extends AbstractC72736q implements Serializable {
    private static final long serialVersionUID = 1;

    public C72720a(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, String str, boolean z14, AbstractC34821j abstractC34821j2) {
        super(abstractC34821j, interfaceC68910f, str, z14, abstractC34821j2);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: c */
    public Object mo215294c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229075u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: d */
    public Object mo215295d(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229075u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: e */
    public Object mo215296e(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229075u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: f */
    public Object mo215297f(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229075u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: g */
    public AbstractC68909e mo215298g(InterfaceC34815d interfaceC34815d) {
        return interfaceC34815d == this.f293647f ? this : new C72720a(this, interfaceC34815d);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: l */
    public InterfaceC1135e0.a mo215302l() {
        return InterfaceC1135e0.a.WRAPPER_ARRAY;
    }

    /* renamed from: u */
    public Object m229075u(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objMo4104C0;
        if (abstractC6657h.mo4121d() && (objMo4104C0 = abstractC6657h.mo4104C0()) != null) {
            return m229110n(abstractC6657h, abstractC34818g, objMo4104C0);
        }
        boolean zMo28928f1 = abstractC6657h.mo28928f1();
        String strM229076v = m229076v(abstractC6657h, abstractC34818g);
        AbstractC34822k<Object> abstractC34822kM229112p = m229112p(abstractC34818g, strM229076v);
        if (this.f293650i && !mo229077w() && abstractC6657h.mo28923b1(EnumC6659j.START_OBJECT)) {
            C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
            c1280yM104011y.mo4088o1();
            c1280yM104011y.mo4102z0(this.f293649h);
            c1280yM104011y.mo4094s1(strM229076v);
            abstractC6657h.mo28926e();
            abstractC6657h = C32267k.m95559w1(false, c1280yM104011y.m4056K1(abstractC6657h), abstractC6657h);
            abstractC6657h.mo4128l1();
        }
        if (zMo28928f1 && abstractC6657h.mo28929g() == EnumC6659j.END_ARRAY) {
            return abstractC34822kM229112p.getNullValue(abstractC34818g);
        }
        Object objDeserialize = abstractC34822kM229112p.deserialize(abstractC6657h, abstractC34818g);
        if (zMo28928f1) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 != enumC6659j) {
                abstractC34818g.m103959M0(m229115s(), enumC6659j, "expected closing END_ARRAY after type information and deserialized value", new Object[0]);
            }
        }
        return objDeserialize;
    }

    /* renamed from: v */
    public String m229076v(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28928f1()) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
            if (enumC6659jMo4128l1 != enumC6659j) {
                abstractC34818g.m103959M0(m229115s(), enumC6659j, "need JSON String that contains type id (for subtype of %s)", m229116t());
                return null;
            }
            String strMo4132q0 = abstractC6657h.mo4132q0();
            abstractC6657h.mo4128l1();
            return strMo4132q0;
        }
        if (this.f293648g != null) {
            return this.f293645d.mo215309f();
        }
        abstractC34818g.m103959M0(m229115s(), EnumC6659j.START_ARRAY, "need JSON Array to contain As.WRAPPER_ARRAY type information for class " + m229116t(), new Object[0]);
        return null;
    }

    /* renamed from: w */
    public boolean mo229077w() {
        return false;
    }

    public C72720a(C72720a c72720a, InterfaceC34815d interfaceC34815d) {
        super(c72720a, interfaceC34815d);
    }
}
