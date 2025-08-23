package pj3;

import aj3.InterfaceC1128b;
import aj3.InterfaceC1140h;
import ak3.C1263h;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.C34834w;
import ij3.C34835x;
import ij3.EnumC34827p;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kj3.AbstractC40607m;

/* compiled from: POJOPropertiesCollector.java */
/* renamed from: pj3.d0 */
/* loaded from: classes10.dex */
public class C60340d0 {

    /* renamed from: a */
    public final AbstractC40607m<?> f239929a;

    /* renamed from: b */
    public final AbstractC60333a f239930b;

    /* renamed from: c */
    public final boolean f239931c;

    /* renamed from: d */
    public final AbstractC34821j f239932d;

    /* renamed from: e */
    public final C60339d f239933e;

    /* renamed from: f */
    public final InterfaceC60352j0<?> f239934f;

    /* renamed from: g */
    public final AbstractC34813b f239935g;

    /* renamed from: h */
    public final boolean f239936h;

    /* renamed from: i */
    public boolean f239937i;

    /* renamed from: j */
    public LinkedHashMap<String, C60344f0> f239938j;

    /* renamed from: k */
    public LinkedList<C60344f0> f239939k;

    /* renamed from: l */
    public Map<C34834w, C34834w> f239940l;

    /* renamed from: m */
    public LinkedList<AbstractC60351j> f239941m;

    /* renamed from: n */
    public LinkedList<AbstractC60351j> f239942n;

    /* renamed from: o */
    public LinkedList<C60353k> f239943o;

    /* renamed from: p */
    public LinkedList<AbstractC60351j> f239944p;

    /* renamed from: q */
    public LinkedList<AbstractC60351j> f239945q;

    /* renamed from: r */
    public LinkedList<AbstractC60351j> f239946r;

    /* renamed from: s */
    public HashSet<String> f239947s;

    /* renamed from: t */
    public LinkedHashMap<Object, AbstractC60351j> f239948t;

    /* renamed from: u */
    @Deprecated
    public final boolean f239949u;

    /* renamed from: v */
    @Deprecated
    public String f239950v = "set";

    public C60340d0(AbstractC40607m<?> abstractC40607m, boolean z14, AbstractC34821j abstractC34821j, C60339d c60339d, AbstractC60333a abstractC60333a) {
        this.f239929a = abstractC40607m;
        this.f239931c = z14;
        this.f239932d = abstractC34821j;
        this.f239933e = c60339d;
        if (abstractC40607m.m121988E()) {
            this.f239936h = true;
            this.f239935g = abstractC40607m.m121997g();
        } else {
            this.f239936h = false;
            this.f239935g = AbstractC34813b.m103784u0();
        }
        this.f239934f = abstractC40607m.mo122010u(abstractC34821j.m104054r(), c60339d);
        this.f239930b = abstractC60333a;
        this.f239949u = abstractC40607m.m121989F(EnumC34827p.USE_STD_BEAN_NAMING);
    }

    /* renamed from: A */
    public C60353k m188322A() {
        if (!this.f239937i) {
            m188356w();
        }
        LinkedList<C60353k> linkedList = this.f239943o;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m188333L("Multiple 'any-setter' methods defined (%s vs %s)", this.f239943o.get(0), this.f239943o.get(1));
        }
        return this.f239943o.getFirst();
    }

    /* renamed from: B */
    public C60339d m188323B() {
        return this.f239933e;
    }

    /* renamed from: C */
    public AbstractC40607m<?> m188324C() {
        return this.f239929a;
    }

    /* renamed from: D */
    public Set<String> m188325D() {
        return this.f239947s;
    }

    /* renamed from: E */
    public Map<Object, AbstractC60351j> m188326E() {
        if (!this.f239937i) {
            m188356w();
        }
        return this.f239948t;
    }

    /* renamed from: F */
    public AbstractC60351j m188327F() {
        if (!this.f239937i) {
            m188356w();
        }
        LinkedList<AbstractC60351j> linkedList = this.f239945q;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m188333L("Multiple 'as-key' properties defined (%s vs %s)", this.f239945q.get(0), this.f239945q.get(1));
        }
        return this.f239945q.get(0);
    }

    /* renamed from: G */
    public AbstractC60351j m188328G() {
        if (!this.f239937i) {
            m188356w();
        }
        LinkedList<AbstractC60351j> linkedList = this.f239946r;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m188333L("Multiple 'as-value' properties defined (%s vs %s)", this.f239946r.get(0), this.f239946r.get(1));
        }
        return this.f239946r.get(0);
    }

    /* renamed from: H */
    public C60338c0 m188329H() {
        C60338c0 c60338c0Mo103787C = this.f239935g.mo103787C(this.f239933e);
        return c60338c0Mo103787C != null ? this.f239935g.mo103788D(this.f239933e, c60338c0Mo103787C) : c60338c0Mo103787C;
    }

    /* renamed from: I */
    public List<AbstractC60362t> m188330I() {
        return new ArrayList(m188331J().values());
    }

    /* renamed from: J */
    public Map<String, C60344f0> m188331J() {
        if (!this.f239937i) {
            m188356w();
        }
        return this.f239938j;
    }

    /* renamed from: K */
    public AbstractC34821j m188332K() {
        return this.f239932d;
    }

    /* renamed from: L */
    public void m188333L(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f239933e + ": " + str);
    }

    /* renamed from: a */
    public void m188334a(Map<String, C60344f0> map, C60356n c60356n) {
        InterfaceC1140h.a aVarMo103825h;
        String strMo103846s = this.f239935g.mo103846s(c60356n);
        if (strMo103846s == null) {
            strMo103846s = "";
        }
        C34834w c34834wMo103857y = this.f239935g.mo103857y(c60356n);
        boolean z14 = (c34834wMo103857y == null || c34834wMo103857y.m104193h()) ? false : true;
        if (!z14) {
            if (strMo103846s.isEmpty() || (aVarMo103825h = this.f239935g.mo103825h(this.f239929a, c60356n.m188523s())) == null || aVarMo103825h == InterfaceC1140h.a.DISABLED) {
                return;
            } else {
                c34834wMo103857y = C34834w.m104186a(strMo103846s);
            }
        }
        C34834w c34834w = c34834wMo103857y;
        String strM188342i = m188342i(strMo103846s);
        C60344f0 c60344f0M188347n = (z14 && strM188342i.isEmpty()) ? m188347n(map, c34834w) : m188348o(map, strM188342i);
        c60344f0M188347n.m188415g0(c60356n, c34834w, z14, true, false);
        this.f239939k.add(c60344f0M188347n);
    }

    /* renamed from: b */
    public void m188335b(Map<String, C60344f0> map) {
        if (this.f239936h) {
            Iterator<C60343f> it = this.f239933e.m188316q().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C60343f next = it.next();
                if (this.f239939k == null) {
                    this.f239939k = new LinkedList<>();
                }
                int iMo188385w = next.mo188385w();
                for (int i14 = 0; i14 < iMo188385w; i14++) {
                    m188334a(map, next.m188525u(i14));
                }
            }
            for (C60353k c60353k : this.f239933e.m188318s()) {
                if (this.f239939k == null) {
                    this.f239939k = new LinkedList<>();
                }
                int iMo188385w2 = c60353k.mo188385w();
                for (int i15 = 0; i15 < iMo188385w2; i15++) {
                    m188334a(map, c60353k.m188525u(i15));
                }
            }
        }
    }

    /* renamed from: c */
    public void m188336c(Map<String, C60344f0> map) {
        boolean z14;
        AbstractC34813b abstractC34813b = this.f239935g;
        boolean z15 = (this.f239931c || this.f239929a.m121989F(EnumC34827p.ALLOW_FINAL_FIELDS_AS_MUTATORS)) ? false : true;
        boolean zM121989F = this.f239929a.m121989F(EnumC34827p.PROPAGATE_TRANSIENT_MARKER);
        for (C60347h c60347h : this.f239933e.m188312m()) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(abstractC34813b.mo103833l0(this.f239929a, c60347h))) {
                if (this.f239945q == null) {
                    this.f239945q = new LinkedList<>();
                }
                this.f239945q.add(c60347h);
            }
            if (bool.equals(abstractC34813b.mo103835m0(c60347h))) {
                if (this.f239946r == null) {
                    this.f239946r = new LinkedList<>();
                }
                this.f239946r.add(c60347h);
            } else {
                boolean zEquals = bool.equals(abstractC34813b.mo103828i0(c60347h));
                boolean zEquals2 = bool.equals(abstractC34813b.mo103831k0(c60347h));
                if (zEquals || zEquals2) {
                    if (zEquals) {
                        if (this.f239942n == null) {
                            this.f239942n = new LinkedList<>();
                        }
                        this.f239942n.add(c60347h);
                    }
                    if (zEquals2) {
                        if (this.f239944p == null) {
                            this.f239944p = new LinkedList<>();
                        }
                        this.f239944p.add(c60347h);
                    }
                } else {
                    String strMo103846s = abstractC34813b.mo103846s(c60347h);
                    if (strMo103846s == null) {
                        strMo103846s = c60347h.mo188295d();
                    }
                    String strMo188282d = this.f239930b.mo188282d(c60347h, strMo103846s);
                    if (strMo188282d != null) {
                        C34834w c34834wM188346m = m188346m(strMo188282d);
                        C34834w c34834wMo103803S = abstractC34813b.mo103803S(this.f239929a, c60347h, c34834wM188346m);
                        if (c34834wMo103803S != null && !c34834wMo103803S.equals(c34834wM188346m)) {
                            if (this.f239940l == null) {
                                this.f239940l = new HashMap();
                            }
                            this.f239940l.put(c34834wMo103803S, c34834wM188346m);
                        }
                        C34834w c34834wMo103858z = this.f239931c ? abstractC34813b.mo103858z(c60347h) : abstractC34813b.mo103857y(c60347h);
                        boolean z16 = c34834wMo103858z != null;
                        if (z16 && c34834wMo103858z.m104193h()) {
                            c34834wMo103858z = m188346m(strMo188282d);
                            z14 = false;
                        } else {
                            z14 = z16;
                        }
                        boolean zMo188487g = c34834wMo103858z != null;
                        if (!zMo188487g) {
                            zMo188487g = this.f239934f.mo188487g(c60347h);
                        }
                        boolean zMo103841p0 = abstractC34813b.mo103841p0(c60347h);
                        if (c60347h.m188469t() && !z16) {
                            if (zM121989F) {
                                zMo103841p0 = true;
                            }
                            zMo188487g = false;
                        }
                        if (!z15 || c34834wMo103858z != null || zMo103841p0 || !Modifier.isFinal(c60347h.m188468s())) {
                            m188348o(map, strMo188282d).m188416h0(c60347h, c34834wMo103858z, z14, zMo188487g, zMo103841p0);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public void m188337d(Map<String, C60344f0> map, C60353k c60353k, AbstractC34813b abstractC34813b) {
        C34834w c34834w;
        boolean z14;
        boolean z15;
        String strMo103846s;
        boolean zMo188489i;
        Class<?> clsM188513E = c60353k.m188513E();
        if (clsM188513E != Void.TYPE) {
            if (clsM188513E != Void.class || this.f239929a.m121989F(EnumC34827p.ALLOW_VOID_VALUED_PROPERTIES)) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(abstractC34813b.mo103828i0(c60353k))) {
                    if (this.f239941m == null) {
                        this.f239941m = new LinkedList<>();
                    }
                    this.f239941m.add(c60353k);
                    return;
                }
                if (bool.equals(abstractC34813b.mo103833l0(this.f239929a, c60353k))) {
                    if (this.f239945q == null) {
                        this.f239945q = new LinkedList<>();
                    }
                    this.f239945q.add(c60353k);
                    return;
                }
                if (bool.equals(abstractC34813b.mo103835m0(c60353k))) {
                    if (this.f239946r == null) {
                        this.f239946r = new LinkedList<>();
                    }
                    this.f239946r.add(c60353k);
                    return;
                }
                C34834w c34834wMo103858z = abstractC34813b.mo103858z(c60353k);
                boolean z16 = false;
                boolean z17 = c34834wMo103858z != null;
                if (z17) {
                    String strMo103846s2 = abstractC34813b.mo103846s(c60353k);
                    if (strMo103846s2 == null && (strMo103846s2 = this.f239930b.mo188281c(c60353k, c60353k.mo188295d())) == null) {
                        strMo103846s2 = this.f239930b.mo188279a(c60353k, c60353k.mo188295d());
                    }
                    if (strMo103846s2 == null) {
                        strMo103846s2 = c60353k.mo188295d();
                    }
                    if (c34834wMo103858z.m104193h()) {
                        c34834wMo103858z = m188346m(strMo103846s2);
                    } else {
                        z16 = z17;
                    }
                    c34834w = c34834wMo103858z;
                    z14 = z16;
                    z15 = true;
                    strMo103846s = strMo103846s2;
                } else {
                    strMo103846s = abstractC34813b.mo103846s(c60353k);
                    if (strMo103846s == null) {
                        strMo103846s = this.f239930b.mo188281c(c60353k, c60353k.mo188295d());
                    }
                    if (strMo103846s == null) {
                        strMo103846s = this.f239930b.mo188279a(c60353k, c60353k.mo188295d());
                        if (strMo103846s == null) {
                            return;
                        } else {
                            zMo188489i = this.f239934f.mo188485e(c60353k);
                        }
                    } else {
                        zMo188489i = this.f239934f.mo188489i(c60353k);
                    }
                    c34834w = c34834wMo103858z;
                    z15 = zMo188489i;
                    z14 = z17;
                }
                m188348o(map, m188342i(strMo103846s)).m188417i0(c60353k, c34834w, z14, z15, abstractC34813b.mo103841p0(c60353k));
            }
        }
    }

    /* renamed from: e */
    public void m188338e(Map<String, C60344f0> map) {
        for (AbstractC60351j abstractC60351j : this.f239933e.m188312m()) {
            m188344k(this.f239935g.mo103848t(abstractC60351j), abstractC60351j);
        }
        for (C60353k c60353k : this.f239933e.m188321v()) {
            if (c60353k.mo188385w() == 1) {
                m188344k(this.f239935g.mo103848t(c60353k), c60353k);
            }
        }
    }

    /* renamed from: f */
    public void m188339f(Map<String, C60344f0> map) {
        for (C60353k c60353k : this.f239933e.m188321v()) {
            int iMo188385w = c60353k.mo188385w();
            if (iMo188385w == 0) {
                m188337d(map, c60353k, this.f239935g);
            } else if (iMo188385w == 1) {
                m188340g(map, c60353k, this.f239935g);
            } else if (iMo188385w == 2 && Boolean.TRUE.equals(this.f239935g.mo103831k0(c60353k))) {
                if (this.f239943o == null) {
                    this.f239943o = new LinkedList<>();
                }
                this.f239943o.add(c60353k);
            }
        }
    }

    /* renamed from: g */
    public void m188340g(Map<String, C60344f0> map, C60353k c60353k, AbstractC34813b abstractC34813b) {
        boolean z14;
        String strMo103846s;
        C34834w c34834wMo103857y = abstractC34813b.mo103857y(c60353k);
        boolean z15 = false;
        boolean zMo188481a = true;
        boolean z16 = c34834wMo103857y != null;
        if (z16) {
            String strMo103846s2 = abstractC34813b.mo103846s(c60353k);
            if (strMo103846s2 == null) {
                strMo103846s2 = this.f239930b.mo188280b(c60353k, c60353k.mo188295d());
            }
            if (strMo103846s2 == null) {
                strMo103846s2 = c60353k.mo188295d();
            }
            if (c34834wMo103857y.m104193h()) {
                c34834wMo103857y = m188346m(strMo103846s2);
            } else {
                z15 = z16;
            }
            z14 = z15;
            strMo103846s = strMo103846s2;
        } else {
            strMo103846s = abstractC34813b.mo103846s(c60353k);
            if (strMo103846s == null) {
                strMo103846s = this.f239930b.mo188280b(c60353k, c60353k.mo188295d());
            }
            if (strMo103846s == null) {
                return;
            }
            zMo188481a = this.f239934f.mo188481a(c60353k);
            z14 = z16;
        }
        C34834w c34834w = c34834wMo103857y;
        boolean z17 = zMo188481a;
        m188348o(map, m188342i(strMo103846s)).m188418j0(c60353k, c34834w, z14, z17, abstractC34813b.mo103841p0(c60353k));
    }

    /* renamed from: h */
    public final boolean m188341h(Collection<C60344f0> collection) {
        Iterator<C60344f0> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next().getMetadata().m104178f()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final String m188342i(String str) {
        C34834w c34834w;
        Map<C34834w, C34834w> map = this.f239940l;
        return (map == null || (c34834w = map.get(m188346m(str))) == null) ? str : c34834w.m104188c();
    }

    /* renamed from: j */
    public void m188343j(String str) {
        if (this.f239931c || str == null) {
            return;
        }
        if (this.f239947s == null) {
            this.f239947s = new HashSet<>();
        }
        this.f239947s.add(str);
    }

    /* renamed from: k */
    public void m188344k(InterfaceC1128b.a aVar, AbstractC60351j abstractC60351j) {
        if (aVar == null) {
            return;
        }
        Object objM3626e = aVar.m3626e();
        if (this.f239948t == null) {
            this.f239948t = new LinkedHashMap<>();
        }
        AbstractC60351j abstractC60351jPut = this.f239948t.put(objM3626e, abstractC60351j);
        if (abstractC60351jPut == null || abstractC60351jPut.getClass() != abstractC60351j.getClass()) {
            return;
        }
        throw new IllegalArgumentException("Duplicate injectable value with id '" + objM3626e + "' (of type " + objM3626e.getClass().getName() + ")");
    }

    /* renamed from: l */
    public final C34835x m188345l() {
        Object objMo103785A = this.f239935g.mo103785A(this.f239933e);
        if (objMo103785A == null) {
            return this.f239929a.m122014y();
        }
        if (objMo103785A instanceof C34835x) {
            return (C34835x) objMo103785A;
        }
        if (!(objMo103785A instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned PropertyNamingStrategy definition of type " + objMo103785A.getClass().getName() + "; expected type PropertyNamingStrategy or Class<PropertyNamingStrategy> instead");
        }
        Class cls = (Class) objMo103785A;
        if (cls == C34835x.class) {
            return null;
        }
        if (C34835x.class.isAssignableFrom(cls)) {
            this.f239929a.m122011v();
            return (C34835x) C1263h.m3902l(cls, this.f239929a.m121993b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<PropertyNamingStrategy>");
    }

    /* renamed from: m */
    public final C34834w m188346m(String str) {
        return C34834w.m104187b(str, null);
    }

    /* renamed from: n */
    public C60344f0 m188347n(Map<String, C60344f0> map, C34834w c34834w) {
        String strM104188c = c34834w.m104188c();
        C60344f0 c60344f0 = map.get(strM104188c);
        if (c60344f0 != null) {
            return c60344f0;
        }
        C60344f0 c60344f02 = new C60344f0(this.f239929a, this.f239935g, this.f239931c, c34834w);
        map.put(strM104188c, c60344f02);
        return c60344f02;
    }

    /* renamed from: o */
    public C60344f0 m188348o(Map<String, C60344f0> map, String str) {
        C60344f0 c60344f0 = map.get(str);
        if (c60344f0 != null) {
            return c60344f0;
        }
        C60344f0 c60344f02 = new C60344f0(this.f239929a, this.f239935g, this.f239931c, C34834w.m104186a(str));
        map.put(str, c60344f02);
        return c60344f02;
    }

    /* renamed from: p */
    public void m188349p(Map<String, C60344f0> map) {
        boolean zM121989F = this.f239929a.m121989F(EnumC34827p.INFER_PROPERTY_MUTATORS);
        Iterator<C60344f0> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().m188391C0(zM121989F, this.f239931c ? null : this);
        }
    }

    /* renamed from: q */
    public void m188350q(Map<String, C60344f0> map) {
        Iterator<C60344f0> it = map.values().iterator();
        while (it.hasNext()) {
            C60344f0 next = it.next();
            if (!next.m188421l0()) {
                it.remove();
            } else if (next.m188420k0()) {
                if (next.mo4010K()) {
                    next.m188390B0();
                    if (!next.mo188419k()) {
                        m188343j(next.getName());
                    }
                } else {
                    it.remove();
                    m188343j(next.getName());
                }
            }
        }
    }

    /* renamed from: r */
    public void m188351r(Map<String, C60344f0> map) {
        HashSet<String> hashSet;
        Iterator<Map.Entry<String, C60344f0>> it = map.entrySet().iterator();
        LinkedList linkedList = null;
        while (it.hasNext()) {
            C60344f0 value = it.next().getValue();
            Set<C34834w> setM188426p0 = value.m188426p0();
            if (!setM188426p0.isEmpty()) {
                it.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (setM188426p0.size() == 1) {
                    linkedList.add(value.m188393E0(setM188426p0.iterator().next()));
                } else {
                    linkedList.addAll(value.m188424n0(setM188426p0));
                }
            }
        }
        if (linkedList != null) {
            Iterator it4 = linkedList.iterator();
            while (it4.hasNext()) {
                C60344f0 c60344f0 = (C60344f0) it4.next();
                String name = c60344f0.getName();
                C60344f0 c60344f02 = map.get(name);
                if (c60344f02 == null) {
                    map.put(name, c60344f0);
                } else {
                    c60344f02.m188414f0(c60344f0);
                }
                if (m188354u(c60344f0, this.f239939k) && (hashSet = this.f239947s) != null) {
                    hashSet.remove(name);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m188352s(java.util.Map<java.lang.String, pj3.C60344f0> r9, ij3.C34835x r10) {
        /*
            r8 = this;
            java.util.Collection r0 = r9.values()
            int r1 = r9.size()
            pj3.f0[] r1 = new pj3.C60344f0[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            pj3.f0[] r0 = (pj3.C60344f0[]) r0
            r9.clear()
            int r1 = r0.length
            r2 = 0
        L15:
            if (r2 >= r1) goto Ld9
            r3 = r0[r2]
            ij3.w r4 = r3.mo4012l()
            boolean r5 = r3.mo4011L()
            if (r5 == 0) goto L2d
            kj3.m<?> r5 = r8.f239929a
            ij3.p r6 = ij3.EnumC34827p.ALLOW_EXPLICIT_PROPERTY_RENAMING
            boolean r5 = r5.m121989F(r6)
            if (r5 == 0) goto Laf
        L2d:
            boolean r5 = r8.f239931c
            if (r5 == 0) goto L5b
            boolean r5 = r3.m188437x0()
            if (r5 == 0) goto L46
            kj3.m<?> r5 = r8.f239929a
            pj3.k r6 = r3.mo4017y()
            java.lang.String r7 = r4.m104188c()
            java.lang.String r5 = r10.mo104198c(r5, r6, r7)
            goto Lb0
        L46:
            boolean r5 = r3.mo4007H()
            if (r5 == 0) goto Laf
            kj3.m<?> r5 = r8.f239929a
            pj3.h r6 = r3.mo4016x()
            java.lang.String r7 = r4.m104188c()
            java.lang.String r5 = r10.mo104197b(r5, r6, r7)
            goto Lb0
        L5b:
            boolean r5 = r3.mo4009J()
            if (r5 == 0) goto L70
            kj3.m<?> r5 = r8.f239929a
            pj3.k r6 = r3.m188436w0()
            java.lang.String r7 = r4.m104188c()
            java.lang.String r5 = r10.mo104199d(r5, r6, r7)
            goto Lb0
        L70:
            boolean r5 = r3.mo4006G()
            if (r5 == 0) goto L85
            kj3.m<?> r5 = r8.f239929a
            pj3.n r6 = r3.mo4014v()
            java.lang.String r7 = r4.m104188c()
            java.lang.String r5 = r10.mo104196a(r5, r6, r7)
            goto Lb0
        L85:
            boolean r5 = r3.mo4007H()
            if (r5 == 0) goto L9a
            kj3.m<?> r5 = r8.f239929a
            pj3.h r6 = r3.m188431s0()
            java.lang.String r7 = r4.m104188c()
            java.lang.String r5 = r10.mo104197b(r5, r6, r7)
            goto Lb0
        L9a:
            boolean r5 = r3.m188437x0()
            if (r5 == 0) goto Laf
            kj3.m<?> r5 = r8.f239929a
            pj3.k r6 = r3.m188433t0()
            java.lang.String r7 = r4.m104188c()
            java.lang.String r5 = r10.mo104198c(r5, r6, r7)
            goto Lb0
        Laf:
            r5 = 0
        Lb0:
            if (r5 == 0) goto Lbd
            boolean r6 = r4.m104191f(r5)
            if (r6 != 0) goto Lbd
            pj3.f0 r3 = r3.m188394F0(r5)
            goto Lc1
        Lbd:
            java.lang.String r5 = r4.m104188c()
        Lc1:
            java.lang.Object r4 = r9.get(r5)
            pj3.f0 r4 = (pj3.C60344f0) r4
            if (r4 != 0) goto Lcd
            r9.put(r5, r3)
            goto Ld0
        Lcd:
            r4.m188414f0(r3)
        Ld0:
            java.util.LinkedList<pj3.f0> r4 = r8.f239939k
            r8.m188354u(r3, r4)
            int r2 = r2 + 1
            goto L15
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pj3.C60340d0.m188352s(java.util.Map, ij3.x):void");
    }

    /* renamed from: t */
    public void m188353t(Map<String, C60344f0> map) {
        C34834w c34834wM103826h0;
        Iterator<Map.Entry<String, C60344f0>> it = map.entrySet().iterator();
        LinkedList linkedList = null;
        while (it.hasNext()) {
            C60344f0 value = it.next().getValue();
            AbstractC60351j abstractC60351jMo4001B = value.mo4001B();
            if (abstractC60351jMo4001B != null && (c34834wM103826h0 = this.f239935g.m103826h0(abstractC60351jMo4001B)) != null && c34834wM103826h0.m104190e() && !c34834wM103826h0.equals(value.mo4012l())) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(value.m188393E0(c34834wM103826h0));
                it.remove();
            }
        }
        if (linkedList != null) {
            Iterator it4 = linkedList.iterator();
            while (it4.hasNext()) {
                C60344f0 c60344f0 = (C60344f0) it4.next();
                String name = c60344f0.getName();
                C60344f0 c60344f02 = map.get(name);
                if (c60344f02 == null) {
                    map.put(name, c60344f0);
                } else {
                    c60344f02.m188414f0(c60344f0);
                }
            }
        }
    }

    /* renamed from: u */
    public boolean m188354u(C60344f0 c60344f0, List<C60344f0> list) {
        if (list != null) {
            String strM188434u0 = c60344f0.m188434u0();
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (list.get(i14).m188434u0().equals(strM188434u0)) {
                    list.set(i14, c60344f0);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: v */
    public void m188355v(Map<String, C60344f0> map) {
        Collection<C60344f0> collectionValues;
        AbstractC34813b abstractC34813b = this.f239935g;
        Boolean boolMo103808X = abstractC34813b.mo103808X(this.f239933e);
        boolean zM121990G = boolMo103808X == null ? this.f239929a.m121990G() : boolMo103808X.booleanValue();
        boolean zM188341h = m188341h(map.values());
        String[] strArrMo103807W = abstractC34813b.mo103807W(this.f239933e);
        if (zM121990G || zM188341h || this.f239939k != null || strArrMo103807W != null) {
            int size = map.size();
            Map<? extends Object, ? extends Object> treeMap = zM121990G ? new TreeMap<>() : new LinkedHashMap<>(size + size);
            for (C60344f0 c60344f0 : map.values()) {
                treeMap.put(c60344f0.getName(), c60344f0);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(size + size);
            if (strArrMo103807W != null) {
                for (String name : strArrMo103807W) {
                    C60344f0 c60344f02 = (C60344f0) treeMap.remove(name);
                    if (c60344f02 == null) {
                        Iterator<C60344f0> it = map.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C60344f0 next = it.next();
                            if (name.equals(next.m188434u0())) {
                                name = next.getName();
                                c60344f02 = next;
                                break;
                            }
                        }
                    }
                    if (c60344f02 != null) {
                        linkedHashMap.put(name, c60344f02);
                    }
                }
            }
            if (zM188341h) {
                TreeMap treeMap2 = new TreeMap();
                Iterator<Map.Entry<? extends Object, ? extends Object>> it4 = treeMap.entrySet().iterator();
                while (it4.hasNext()) {
                    C60344f0 c60344f03 = (C60344f0) it4.next().getValue();
                    Integer numM104175c = c60344f03.getMetadata().m104175c();
                    if (numM104175c != null) {
                        treeMap2.put(numM104175c, c60344f03);
                        it4.remove();
                    }
                }
                for (C60344f0 c60344f04 : treeMap2.values()) {
                    linkedHashMap.put(c60344f04.getName(), c60344f04);
                }
            }
            if (this.f239939k != null && (!zM121990G || this.f239929a.m121989F(EnumC34827p.SORT_CREATOR_PROPERTIES_FIRST))) {
                if (zM121990G) {
                    TreeMap treeMap3 = new TreeMap();
                    Iterator<C60344f0> it5 = this.f239939k.iterator();
                    while (it5.hasNext()) {
                        C60344f0 next2 = it5.next();
                        treeMap3.put(next2.getName(), next2);
                    }
                    collectionValues = treeMap3.values();
                } else {
                    collectionValues = this.f239939k;
                }
                for (C60344f0 c60344f05 : collectionValues) {
                    String name2 = c60344f05.getName();
                    if (treeMap.containsKey(name2)) {
                        linkedHashMap.put(name2, c60344f05);
                    }
                }
            }
            linkedHashMap.putAll(treeMap);
            map.clear();
            map.putAll(linkedHashMap);
        }
    }

    /* renamed from: w */
    public void m188356w() {
        LinkedHashMap<String, C60344f0> linkedHashMap = new LinkedHashMap<>();
        m188336c(linkedHashMap);
        m188339f(linkedHashMap);
        if (!this.f239933e.m188320u()) {
            m188335b(linkedHashMap);
        }
        m188350q(linkedHashMap);
        m188349p(linkedHashMap);
        m188351r(linkedHashMap);
        m188338e(linkedHashMap);
        Iterator<C60344f0> it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            it.next().m188438z0(this.f239931c);
        }
        C34835x c34835xM188345l = m188345l();
        if (c34835xM188345l != null) {
            m188352s(linkedHashMap, c34835xM188345l);
        }
        Iterator<C60344f0> it4 = linkedHashMap.values().iterator();
        while (it4.hasNext()) {
            it4.next().m188392D0();
        }
        if (this.f239929a.m121989F(EnumC34827p.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            m188353t(linkedHashMap);
        }
        m188355v(linkedHashMap);
        this.f239938j = linkedHashMap;
        this.f239937i = true;
    }

    /* renamed from: x */
    public AbstractC60351j m188357x() {
        if (!this.f239937i) {
            m188356w();
        }
        LinkedList<AbstractC60351j> linkedList = this.f239942n;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m188333L("Multiple 'any-getter' fields defined (%s vs %s)", this.f239942n.get(0), this.f239942n.get(1));
        }
        return this.f239942n.getFirst();
    }

    /* renamed from: y */
    public AbstractC60351j m188358y() {
        if (!this.f239937i) {
            m188356w();
        }
        LinkedList<AbstractC60351j> linkedList = this.f239941m;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m188333L("Multiple 'any-getter' methods defined (%s vs %s)", this.f239941m.get(0), this.f239941m.get(1));
        }
        return this.f239941m.getFirst();
    }

    /* renamed from: z */
    public AbstractC60351j m188359z() {
        if (!this.f239937i) {
            m188356w();
        }
        LinkedList<AbstractC60351j> linkedList = this.f239944p;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m188333L("Multiple 'any-setter' fields defined (%s vs %s)", this.f239944p.get(0), this.f239944p.get(1));
        }
        return this.f239944p.getFirst();
    }
}
