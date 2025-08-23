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

/* compiled from: AsWrapperTypeDeserializer.java */
/* renamed from: tj3.i */
/* loaded from: classes10.dex */
public class C72728i extends AbstractC72736q implements Serializable {
    private static final long serialVersionUID = 1;

    public C72728i(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, String str, boolean z14, AbstractC34821j abstractC34821j2) {
        super(abstractC34821j, interfaceC68910f, str, z14, abstractC34821j2);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: c */
    public Object mo215294c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229086u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: d */
    public Object mo215295d(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229086u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: e */
    public Object mo215296e(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229086u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: f */
    public Object mo215297f(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m229086u(abstractC6657h, abstractC34818g);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: g */
    public AbstractC68909e mo215298g(InterfaceC34815d interfaceC34815d) {
        return interfaceC34815d == this.f293647f ? this : new C72728i(this, interfaceC34815d);
    }

    @Override // sj3.AbstractC68909e
    /* renamed from: l */
    public InterfaceC1135e0.a mo215302l() {
        return InterfaceC1135e0.a.WRAPPER_OBJECT;
    }

    /* renamed from: u */
    public Object m229086u(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objMo4104C0;
        if (abstractC6657h.mo4121d() && (objMo4104C0 = abstractC6657h.mo4104C0()) != null) {
            return m229110n(abstractC6657h, abstractC34818g, objMo4104C0);
        }
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        EnumC6659j enumC6659j = EnumC6659j.START_OBJECT;
        if (enumC6659jMo28929g == enumC6659j) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j2 = EnumC6659j.FIELD_NAME;
            if (enumC6659jMo4128l1 != enumC6659j2) {
                abstractC34818g.m103959M0(m229115s(), enumC6659j2, "need JSON String that contains type id (for subtype of " + m229116t() + ")", new Object[0]);
            }
        } else if (enumC6659jMo28929g != EnumC6659j.FIELD_NAME) {
            abstractC34818g.m103959M0(m229115s(), enumC6659j, "need JSON Object to contain As.WRAPPER_OBJECT type information for class " + m229116t(), new Object[0]);
        }
        String strMo4132q0 = abstractC6657h.mo4132q0();
        AbstractC34822k<Object> abstractC34822kM229112p = m229112p(abstractC34818g, strMo4132q0);
        abstractC6657h.mo4128l1();
        if (this.f293650i && abstractC6657h.mo28923b1(enumC6659j)) {
            C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
            c1280yM104011y.mo4088o1();
            c1280yM104011y.mo4102z0(this.f293649h);
            c1280yM104011y.mo4094s1(strMo4132q0);
            abstractC6657h.mo28926e();
            abstractC6657h = C32267k.m95559w1(false, c1280yM104011y.m4056K1(abstractC6657h), abstractC6657h);
            abstractC6657h.mo4128l1();
        }
        Object objDeserialize = abstractC34822kM229112p.deserialize(abstractC6657h, abstractC34818g);
        EnumC6659j enumC6659jMo4128l12 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j3 = EnumC6659j.END_OBJECT;
        if (enumC6659jMo4128l12 != enumC6659j3) {
            abstractC34818g.m103959M0(m229115s(), enumC6659j3, "expected closing END_OBJECT after type information and deserialized value", new Object[0]);
        }
        return objDeserialize;
    }

    public C72728i(C72728i c72728i, InterfaceC34815d interfaceC34815d) {
        super(c72728i, interfaceC34815d);
    }
}
