package wj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1162s;
import ak3.C1260e;
import ak3.C1263h;
import ak3.C1268m;
import ak3.InterfaceC1265j;
import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.AbstractC6665p;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34816e;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34830s;
import ij3.C34831t;
import ij3.C34832u;
import ij3.C34833v;
import ij3.C34834w;
import ij3.C34836y;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kj3.C40610p;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.C60338c0;
import pj3.C60347h;
import pj3.C60353k;
import sj3.AbstractC68912h;
import sj3.InterfaceC68911g;
import xj3.AbstractC83050d;
import xj3.C83055i;
import xj3.C83056j;
import xj3.C83063q;
import yj3.C85615e0;
import yj3.C85631m0;
import yj3.C85643u;
import zj3.C87923j;

/* compiled from: BeanSerializerFactory.java */
/* renamed from: wj3.f */
/* loaded from: classes10.dex */
public class C79578f extends AbstractC79574b implements Serializable {

    /* renamed from: g */
    public static final C79578f f328421g = new C79578f(null);
    private static final long serialVersionUID = 1;

    public C79578f(C40610p c40610p) {
        super(c40610p);
    }

    @Override // wj3.AbstractC79574b
    /* renamed from: K */
    public AbstractC79589q mo250769K(C40610p c40610p) {
        if (this.f328391d == c40610p) {
            return this;
        }
        if (getClass() == C79578f.class) {
            return new C79578f(c40610p);
        }
        throw new IllegalStateException("Subtype of BeanSerializerFactory (" + getClass().getName() + ") has not properly overridden method 'withAdditionalSerializers': cannot instantiate subtype with additional serializer definitions");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L */
    public C79575c m250837L(AbstractC34812a0 abstractC34812a0, AbstractC60362t abstractC60362t, C79584l c79584l, boolean z14, AbstractC60351j abstractC60351j) throws JsonMappingException {
        C34834w c34834wMo4012l = abstractC60362t.mo4012l();
        AbstractC34821j abstractC34821jMo188297f = abstractC60351j.mo188297f();
        InterfaceC34815d.b bVar = new InterfaceC34815d.b(c34834wMo4012l, abstractC34821jMo188297f, abstractC60362t.mo4005F(), abstractC60351j, abstractC60362t.getMetadata());
        AbstractC34825n<Object> abstractC34825nM250766H = m250766H(abstractC34812a0, abstractC60351j);
        if (abstractC34825nM250766H instanceof InterfaceC79587o) {
            ((InterfaceC79587o) abstractC34825nM250766H).mo250888b(abstractC34812a0);
        }
        return c79584l.m250884c(abstractC34812a0, abstractC60362t, abstractC34821jMo188297f, abstractC34812a0.m103759j0(abstractC34825nM250766H, bVar), m250851Z(abstractC34821jMo188297f, abstractC34812a0.mo103761l(), abstractC60351j), (abstractC34821jMo188297f.mo104022E() || abstractC34821jMo188297f.mo49469b()) ? m250850Y(abstractC34821jMo188297f, abstractC34812a0.mo103761l(), abstractC60351j) : null, abstractC60351j, z14);
    }

    /* renamed from: M */
    public AbstractC34825n<?> m250838M(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        AbstractC34825n<?> abstractC34825nM250763E;
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        AbstractC34825n<?> abstractC34825nMo237496d = null;
        if (abstractC34821j.mo104022E()) {
            if (!z14) {
                z14 = m250768J(c34836yMo103761l, abstractC34814c, null);
            }
            abstractC34825nM250763E = m250783p(abstractC34812a0, abstractC34821j, abstractC34814c, z14);
            if (abstractC34825nM250763E != null) {
                return abstractC34825nM250763E;
            }
        } else {
            if (abstractC34821j.mo49469b()) {
                abstractC34825nM250763E = m250761C(abstractC34812a0, (C87923j) abstractC34821j, abstractC34814c, z14);
            } else {
                Iterator<InterfaceC79590r> it = mo250791x().iterator();
                while (it.hasNext() && (abstractC34825nMo237496d = it.next().mo237496d(c34836yMo103761l, abstractC34821j, abstractC34814c)) == null) {
                }
                abstractC34825nM250763E = abstractC34825nMo237496d;
            }
            if (abstractC34825nM250763E == null) {
                abstractC34825nM250763E = m250763E(abstractC34812a0, abstractC34821j, abstractC34814c);
            }
        }
        if (abstractC34825nM250763E == null && (abstractC34825nM250763E = m250764F(abstractC34821j, c34836yMo103761l, abstractC34814c, z14)) == null && (abstractC34825nM250763E = m250765G(abstractC34812a0, abstractC34821j, abstractC34814c, z14)) == null && (abstractC34825nM250763E = m250848W(abstractC34812a0, abstractC34821j, abstractC34814c, z14)) == null) {
            abstractC34825nM250763E = abstractC34812a0.m103758i0(abstractC34814c.m103883q());
        }
        if (abstractC34825nM250763E != null && this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it4 = this.f328391d.m122037d().iterator();
            while (it4.hasNext()) {
                abstractC34825nM250763E = it4.next().m250866i(c34836yMo103761l, abstractC34814c, abstractC34825nM250763E);
            }
        }
        return abstractC34825nM250763E;
    }

    /* renamed from: N */
    public AbstractC34825n<?> m250839N(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        String strM3850a = C1260e.m3850a(abstractC34821j);
        if (strM3850a == null || abstractC34812a0.mo103761l().mo122030a(abstractC34821j.m104054r()) != null) {
            return null;
        }
        return new C83063q(abstractC34821j, strM3850a);
    }

    /* renamed from: O */
    public boolean m250840O(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j) {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        return C34830s.class.isAssignableFrom(clsM104054r) || C34831t.class.isAssignableFrom(clsM104054r) || C34832u.class.isAssignableFrom(clsM104054r) || AbstractC34816e.class.isAssignableFrom(clsM104054r) || AbstractC6665p.class.isAssignableFrom(clsM104054r) || AbstractC6657h.class.isAssignableFrom(clsM104054r) || AbstractC6655f.class.isAssignableFrom(clsM104054r);
    }

    /* renamed from: P */
    public AbstractC34825n<Object> m250841P(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        if (abstractC34814c.m103883q() == Object.class) {
            return abstractC34812a0.m103758i0(Object.class);
        }
        AbstractC34825n<?> abstractC34825nM250839N = m250839N(abstractC34812a0, abstractC34821j, abstractC34814c);
        if (abstractC34825nM250839N != null) {
            return abstractC34825nM250839N;
        }
        if (m250840O(abstractC34812a0, abstractC34821j)) {
            return new C85631m0(abstractC34821j);
        }
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        C79577e c79577eM250842Q = m250842Q(abstractC34814c);
        c79577eM250842Q.m250831j(c34836yMo103761l);
        List<C79575c> listM250849X = m250849X(abstractC34812a0, abstractC34814c, c79577eM250842Q);
        List<C79575c> arrayList = listM250849X == null ? new ArrayList<>() : m250856d0(abstractC34812a0, abstractC34814c, c79577eM250842Q, listM250849X);
        abstractC34812a0.m103748Y().mo103817d(c34836yMo103761l, abstractC34814c.mo103885s(), arrayList);
        if (this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it = this.f328391d.m122037d().iterator();
            while (it.hasNext()) {
                arrayList = it.next().m250858a(c34836yMo103761l, abstractC34814c, arrayList);
            }
        }
        List<C79575c> listM250846U = m250846U(c34836yMo103761l, abstractC34814c, m250847V(c34836yMo103761l, abstractC34814c, arrayList));
        if (this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it4 = this.f328391d.m122037d().iterator();
            while (it4.hasNext()) {
                listM250846U = it4.next().m250867j(c34836yMo103761l, abstractC34814c, listM250846U);
            }
        }
        c79577eM250842Q.m250834m(m250844S(abstractC34812a0, abstractC34814c, listM250846U));
        c79577eM250842Q.m250835n(listM250846U);
        c79577eM250842Q.m250832k(m250759A(c34836yMo103761l, abstractC34814c));
        AbstractC60351j abstractC60351jMo103867a = abstractC34814c.mo103867a();
        if (abstractC60351jMo103867a != null) {
            AbstractC34821j abstractC34821jMo188297f = abstractC60351jMo103867a.mo188297f();
            AbstractC34821j abstractC34821jMo104048i = abstractC34821jMo188297f.mo104048i();
            AbstractC68912h abstractC68912hMo250771c = mo250771c(c34836yMo103761l, abstractC34821jMo104048i);
            AbstractC34825n<Object> abstractC34825nM250766H = m250766H(abstractC34812a0, abstractC60351jMo103867a);
            if (abstractC34825nM250766H == null) {
                abstractC34825nM250766H = C85643u.m269036G(null, abstractC34821jMo188297f, c34836yMo103761l.m121989F(EnumC34827p.USE_STATIC_TYPING), abstractC68912hMo250771c, null, null, null);
            }
            c79577eM250842Q.m250830i(new C79573a(new InterfaceC34815d.b(C34834w.m104186a(abstractC60351jMo103867a.mo188295d()), abstractC34821jMo104048i, null, abstractC60351jMo103867a, C34833v.f132495l), abstractC60351jMo103867a, abstractC34825nM250766H));
        }
        m250854b0(c34836yMo103761l, c79577eM250842Q);
        if (this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it5 = this.f328391d.m122037d().iterator();
            while (it5.hasNext()) {
                c79577eM250842Q = it5.next().m250868k(c34836yMo103761l, abstractC34814c, c79577eM250842Q);
            }
        }
        try {
            AbstractC34825n<?> abstractC34825nM250822a = c79577eM250842Q.m250822a();
            if (abstractC34825nM250822a != null) {
                return abstractC34825nM250822a;
            }
            if (abstractC34821j.m104030M()) {
                return c79577eM250842Q.m250823b();
            }
            AbstractC34825n<?> abstractC34825nM250762D = m250762D(c34836yMo103761l, abstractC34821j, abstractC34814c, z14);
            return (abstractC34825nM250762D == null && abstractC34814c.mo103864A()) ? c79577eM250842Q.m250823b() : abstractC34825nM250762D;
        } catch (RuntimeException e14) {
            return (AbstractC34825n) abstractC34812a0.m103772s0(abstractC34814c, "Failed to construct BeanSerializer for %s: (%s) %s", abstractC34814c.m103892z(), e14.getClass().getName(), e14.getMessage());
        }
    }

    /* renamed from: Q */
    public C79577e m250842Q(AbstractC34814c abstractC34814c) {
        return new C79577e(abstractC34814c);
    }

    /* renamed from: R */
    public C79575c m250843R(C79575c c79575c, Class<?>[] clsArr) {
        return AbstractC83050d.m262208a(c79575c, clsArr);
    }

    /* renamed from: S */
    public C83055i m250844S(AbstractC34812a0 abstractC34812a0, AbstractC34814c abstractC34814c, List<C79575c> list) throws JsonMappingException {
        C60338c0 c60338c0Mo103891y = abstractC34814c.mo103891y();
        if (c60338c0Mo103891y == null) {
            return null;
        }
        Class<? extends AbstractC1147k0<?>> clsM188303c = c60338c0Mo103891y.m188303c();
        if (clsM188303c != AbstractC1153n0.class) {
            return C83055i.m262238a(abstractC34812a0.mo103763m().m276595M(abstractC34812a0.m103906i(clsM188303c), AbstractC1147k0.class)[0], c60338c0Mo103891y.m188304d(), abstractC34812a0.m103908o(abstractC34814c.mo103885s(), c60338c0Mo103891y), c60338c0Mo103891y.m188302b());
        }
        String strM104188c = c60338c0Mo103891y.m188304d().m104188c();
        int size = list.size();
        for (int i14 = 0; i14 != size; i14++) {
            C79575c c79575c = list.get(i14);
            if (strM104188c.equals(c79575c.getName())) {
                if (i14 > 0) {
                    list.remove(i14);
                    list.add(0, c79575c);
                }
                return C83055i.m262238a(c79575c.getType(), null, new C83056j(c60338c0Mo103891y, c79575c), c60338c0Mo103891y.m188302b());
            }
        }
        throw new IllegalArgumentException(String.format("Invalid Object Id definition for %s: cannot find property with name %s", C1263h.m3860G(abstractC34814c.m103892z()), C1263h.m3875V(strM104188c)));
    }

    /* renamed from: T */
    public C79584l m250845T(C34836y c34836y, AbstractC34814c abstractC34814c) {
        return new C79584l(c34836y, abstractC34814c);
    }

    /* renamed from: U */
    public List<C79575c> m250846U(C34836y c34836y, AbstractC34814c abstractC34814c, List<C79575c> list) {
        InterfaceC1156p.a aVarM122022R = c34836y.m122022R(abstractC34814c.m103883q(), abstractC34814c.mo103885s());
        Set<String> setM3691h = aVarM122022R != null ? aVarM122022R.m3691h() : null;
        InterfaceC1162s.a aVarM122024T = c34836y.m122024T(abstractC34814c.m103883q(), abstractC34814c.mo103885s());
        Set<String> setM3714e = aVarM122024T != null ? aVarM122024T.m3714e() : null;
        if (setM3714e != null || (setM3691h != null && !setM3691h.isEmpty())) {
            Iterator<C79575c> it = list.iterator();
            while (it.hasNext()) {
                if (C1268m.m3962c(it.next().getName(), setM3691h, setM3714e)) {
                    it.remove();
                }
            }
        }
        return list;
    }

    /* renamed from: V */
    public List<C79575c> m250847V(C34836y c34836y, AbstractC34814c abstractC34814c, List<C79575c> list) {
        if (abstractC34814c.m103892z().m104032O(CharSequence.class) && list.size() == 1) {
            AbstractC60351j abstractC60351jMo103893a = list.get(0).mo103893a();
            if ((abstractC60351jMo103893a instanceof C60353k) && "isEmpty".equals(abstractC60351jMo103893a.mo188295d()) && abstractC60351jMo103893a.mo188377l() == CharSequence.class) {
                list.remove(0);
            }
        }
        return list;
    }

    /* renamed from: W */
    public AbstractC34825n<Object> m250848W(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        if (m250852a0(abstractC34821j.m104054r()) || C1263h.m3865L(abstractC34821j.m104054r())) {
            return m250841P(abstractC34812a0, abstractC34821j, abstractC34814c, z14);
        }
        return null;
    }

    /* renamed from: X */
    public List<C79575c> m250849X(AbstractC34812a0 abstractC34812a0, AbstractC34814c abstractC34814c, C79577e c79577e) throws JsonMappingException {
        C79578f c79578f;
        AbstractC34812a0 abstractC34812a02;
        List<AbstractC60362t> listMo103880n = abstractC34814c.mo103880n();
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        m250855c0(c34836yMo103761l, abstractC34814c, listMo103880n);
        if (c34836yMo103761l.m121989F(EnumC34827p.REQUIRE_SETTERS_FOR_GETTERS)) {
            m250857e0(c34836yMo103761l, abstractC34814c, listMo103880n);
        }
        if (listMo103880n.isEmpty()) {
            return null;
        }
        boolean zM250768J = m250768J(c34836yMo103761l, abstractC34814c, null);
        C79584l c79584lM250845T = m250845T(c34836yMo103761l, abstractC34814c);
        ArrayList arrayList = new ArrayList(listMo103880n.size());
        for (AbstractC60362t abstractC60362t : listMo103880n) {
            AbstractC60351j abstractC60351jM188568u = abstractC60362t.m188568u();
            if (!abstractC60362t.mo188395M()) {
                AbstractC34813b.a aVarMo188430s = abstractC60362t.mo188430s();
                if (aVarMo188430s == null || !aVarMo188430s.m103862c()) {
                    if (abstractC60351jM188568u instanceof C60353k) {
                        c79578f = this;
                        abstractC34812a02 = abstractC34812a0;
                        arrayList.add(c79578f.m250837L(abstractC34812a02, abstractC60362t, c79584lM250845T, zM250768J, (C60353k) abstractC60351jM188568u));
                    } else {
                        c79578f = this;
                        abstractC34812a02 = abstractC34812a0;
                        arrayList.add(c79578f.m250837L(abstractC34812a02, abstractC60362t, c79584lM250845T, zM250768J, (C60347h) abstractC60351jM188568u));
                    }
                    this = c79578f;
                    abstractC34812a0 = abstractC34812a02;
                }
            } else if (abstractC60351jM188568u != null) {
                c79577e.m250836o(abstractC60351jM188568u);
            }
        }
        return arrayList;
    }

    /* renamed from: Y */
    public AbstractC68912h m250850Y(AbstractC34821j abstractC34821j, C34836y c34836y, AbstractC60351j abstractC60351j) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        InterfaceC68911g<?> interfaceC68911gMo103793I = c34836y.m121997g().mo103793I(c34836y, abstractC60351j, abstractC34821j);
        return interfaceC68911gMo103793I == null ? mo250771c(c34836y, abstractC34821jMo104048i) : interfaceC68911gMo103793I.mo215315f(c34836y, abstractC34821jMo104048i, c34836y.m122027W().mo215288b(c34836y, abstractC60351j, abstractC34821jMo104048i));
    }

    /* renamed from: Z */
    public AbstractC68912h m250851Z(AbstractC34821j abstractC34821j, C34836y c34836y, AbstractC60351j abstractC60351j) throws JsonMappingException {
        InterfaceC68911g<?> interfaceC68911gMo103801Q = c34836y.m121997g().mo103801Q(c34836y, abstractC60351j, abstractC34821j);
        return interfaceC68911gMo103801Q == null ? mo250771c(c34836y, abstractC34821j) : interfaceC68911gMo103801Q.mo215315f(c34836y, abstractC34821j, c34836y.m122027W().mo215288b(c34836y, abstractC60351j, abstractC34821j));
    }

    /* renamed from: a0 */
    public boolean m250852a0(Class<?> cls) {
        return C1263h.m3890f(cls) == null && !C1263h.m3872S(cls);
    }

    @Override // wj3.AbstractC79589q
    /* renamed from: b */
    public AbstractC34825n<Object> mo250853b(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo103854w0;
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        AbstractC34814c abstractC34814cM104208j0 = c34836yMo103761l.m104208j0(abstractC34821j);
        AbstractC34825n<?> abstractC34825nM250766H = m250766H(abstractC34812a0, abstractC34814cM104208j0.mo103885s());
        if (abstractC34825nM250766H != null) {
            return abstractC34825nM250766H;
        }
        AbstractC34813b abstractC34813bM121997g = c34836yMo103761l.m121997g();
        boolean z14 = false;
        if (abstractC34813bM121997g == null) {
            abstractC34821jMo103854w0 = abstractC34821j;
        } else {
            try {
                abstractC34821jMo103854w0 = abstractC34813bM121997g.mo103854w0(c34836yMo103761l, abstractC34814cM104208j0.mo103885s(), abstractC34821j);
            } catch (JsonMappingException e14) {
                return (AbstractC34825n) abstractC34812a0.m103772s0(abstractC34814cM104208j0, e14.getMessage(), new Object[0]);
            }
        }
        if (abstractC34821jMo103854w0 != abstractC34821j) {
            if (!abstractC34821jMo103854w0.m104062z(abstractC34821j.m104054r())) {
                abstractC34814cM104208j0 = c34836yMo103761l.m104208j0(abstractC34821jMo103854w0);
            }
            z14 = true;
        }
        InterfaceC1265j<Object, Object> interfaceC1265jMo103882p = abstractC34814cM104208j0.mo103882p();
        if (interfaceC1265jMo103882p == null) {
            return m250838M(abstractC34812a0, abstractC34821jMo103854w0, abstractC34814cM104208j0, z14);
        }
        AbstractC34821j abstractC34821jMo3936a = interfaceC1265jMo103882p.mo3936a(abstractC34812a0.mo103763m());
        if (!abstractC34821jMo3936a.m104062z(abstractC34821jMo103854w0.m104054r())) {
            abstractC34814cM104208j0 = c34836yMo103761l.m104208j0(abstractC34821jMo3936a);
            abstractC34825nM250766H = m250766H(abstractC34812a0, abstractC34814cM104208j0.mo103885s());
        }
        if (abstractC34825nM250766H == null && !abstractC34821jMo3936a.m104027J()) {
            abstractC34825nM250766H = m250838M(abstractC34812a0, abstractC34821jMo3936a, abstractC34814cM104208j0, true);
        }
        return new C85615e0(interfaceC1265jMo103882p, abstractC34821jMo3936a, abstractC34825nM250766H);
    }

    /* renamed from: b0 */
    public void m250854b0(C34836y c34836y, C79577e c79577e) {
        List<C79575c> listM250828g = c79577e.m250828g();
        boolean zM121989F = c34836y.m121989F(EnumC34827p.DEFAULT_VIEW_INCLUSION);
        int size = listM250828g.size();
        C79575c[] c79575cArr = new C79575c[size];
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            C79575c c79575c = listM250828g.get(i15);
            Class<?>[] clsArrM250807r = c79575c.m250807r();
            if (clsArrM250807r != null && clsArrM250807r.length != 0) {
                i14++;
                c79575cArr[i15] = m250843R(c79575c, clsArrM250807r);
            } else if (zM121989F) {
                c79575cArr[i15] = c79575c;
            }
        }
        if (zM121989F && i14 == 0) {
            return;
        }
        c79577e.m250833l(c79575cArr);
    }

    /* renamed from: c0 */
    public void m250855c0(C34836y c34836y, AbstractC34814c abstractC34814c, List<AbstractC60362t> list) {
        AbstractC34813b abstractC34813bM121997g = c34836y.m121997g();
        HashMap map = new HashMap();
        Iterator<AbstractC60362t> it = list.iterator();
        while (it.hasNext()) {
            AbstractC60362t next = it.next();
            if (next.m188568u() == null) {
                it.remove();
            } else {
                Class<?> clsMo4003D = next.mo4003D();
                Boolean boolM121948f = (Boolean) map.get(clsMo4003D);
                if (boolM121948f == null) {
                    boolM121948f = c34836y.mo122000j(clsMo4003D).m121948f();
                    if (boolM121948f == null && (boolM121948f = abstractC34813bM121997g.mo103847s0(c34836y.m121987D(clsMo4003D).mo103885s())) == null) {
                        boolM121948f = Boolean.FALSE;
                    }
                    map.put(clsMo4003D, boolM121948f);
                }
                if (boolM121948f.booleanValue()) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: d0 */
    public List<C79575c> m250856d0(AbstractC34812a0 abstractC34812a0, AbstractC34814c abstractC34814c, C79577e c79577e, List<C79575c> list) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            C79575c c79575c = list.get(i14);
            AbstractC68912h abstractC68912hM250806q = c79575c.m250806q();
            if (abstractC68912hM250806q != null && abstractC68912hM250806q.mo215321c() == InterfaceC1135e0.a.EXTERNAL_PROPERTY) {
                C34834w c34834wM104186a = C34834w.m104186a(abstractC68912hM250806q.mo215320b());
                Iterator<C79575c> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C79575c next = it.next();
                    if (next != c79575c && next.m250796C(c34834wM104186a)) {
                        c79575c.m250802m(null);
                        break;
                    }
                }
            }
        }
        return list;
    }

    /* renamed from: e0 */
    public void m250857e0(C34836y c34836y, AbstractC34814c abstractC34814c, List<AbstractC60362t> list) {
        Iterator<AbstractC60362t> it = list.iterator();
        while (it.hasNext()) {
            AbstractC60362t next = it.next();
            if (!next.mo188419k() && !next.mo4010K()) {
                it.remove();
            }
        }
    }

    @Override // wj3.AbstractC79574b
    /* renamed from: x */
    public Iterable<InterfaceC79590r> mo250791x() {
        return this.f328391d.m122038e();
    }
}
