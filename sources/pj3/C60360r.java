package pj3;

import aj3.InterfaceC1140h;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ak3.C1263h;
import ak3.InterfaceC1256b;
import ak3.InterfaceC1265j;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.C34834w;
import ij3.EnumC34827p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jj3.InterfaceC37009e;
import kj3.AbstractC40607m;

/* compiled from: BasicBeanDescription.java */
/* renamed from: pj3.r */
/* loaded from: classes10.dex */
public class C60360r extends AbstractC34814c {

    /* renamed from: j */
    public static final Class<?>[] f240051j = new Class[0];

    /* renamed from: b */
    public final C60340d0 f240052b;

    /* renamed from: c */
    public final AbstractC40607m<?> f240053c;

    /* renamed from: d */
    public final AbstractC34813b f240054d;

    /* renamed from: e */
    public final C60339d f240055e;

    /* renamed from: f */
    public Class<?>[] f240056f;

    /* renamed from: g */
    public boolean f240057g;

    /* renamed from: h */
    public List<AbstractC60362t> f240058h;

    /* renamed from: i */
    public C60338c0 f240059i;

    public C60360r(C60340d0 c60340d0, AbstractC34821j abstractC34821j, C60339d c60339d) {
        super(abstractC34821j);
        this.f240052b = c60340d0;
        AbstractC40607m<?> abstractC40607mM188324C = c60340d0.m188324C();
        this.f240053c = abstractC40607mM188324C;
        if (abstractC40607mM188324C == null) {
            this.f240054d = null;
        } else {
            this.f240054d = abstractC40607mM188324C.m121997g();
        }
        this.f240055e = c60339d;
    }

    /* renamed from: I */
    public static C60360r m188538I(C60340d0 c60340d0) {
        return new C60360r(c60340d0);
    }

    /* renamed from: J */
    public static C60360r m188539J(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, C60339d c60339d) {
        return new C60360r(abstractC40607m, abstractC34821j, c60339d, Collections.EMPTY_LIST);
    }

    /* renamed from: K */
    public static C60360r m188540K(C60340d0 c60340d0) {
        return new C60360r(c60340d0);
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: A */
    public boolean mo103864A() {
        return this.f240055e.m188319t();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: B */
    public Object mo103865B(boolean z14) throws SecurityException {
        C60343f c60343fM188317r = this.f240055e.m188317r();
        if (c60343fM188317r == null) {
            return null;
        }
        if (z14) {
            c60343fM188317r.m188478i(this.f240053c.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        try {
            return c60343fM188317r.mo188382r();
        } catch (Exception e14) {
            e = e14;
            while (e.getCause() != null) {
                e = e.getCause();
            }
            C1263h.m3895h0(e);
            C1263h.m3899j0(e);
            throw new IllegalArgumentException("Failed to instantiate bean of type " + this.f240055e.m188314o().getName() + ": (" + e.getClass().getName() + ") " + C1263h.m3908o(e), e);
        }
    }

    /* renamed from: D */
    public InterfaceC1265j<Object, Object> m188541D(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof InterfaceC1265j) {
            return (InterfaceC1265j) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == InterfaceC1265j.a.class || C1263h.m3863J(cls)) {
            return null;
        }
        if (InterfaceC1265j.class.isAssignableFrom(cls)) {
            this.f240053c.m122011v();
            return (InterfaceC1265j) C1263h.m3902l(cls, this.f240053c.m121993b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    /* renamed from: E */
    public List<AbstractC60362t> m188542E() {
        if (this.f240058h == null) {
            this.f240058h = this.f240052b.m188330I();
        }
        return this.f240058h;
    }

    /* renamed from: F */
    public boolean m188543F(AbstractC60362t abstractC60362t) {
        if (m188546L(abstractC60362t.mo4012l())) {
            return false;
        }
        m188542E().add(abstractC60362t);
        return true;
    }

    /* renamed from: G */
    public C60337c<C60353k, InterfaceC1140h.a> m188544G(C60353k c60353k) {
        Class<?> clsMo188387y;
        if (!m103883q().isAssignableFrom(c60353k.m188513E())) {
            return null;
        }
        InterfaceC1140h.a aVarMo103825h = this.f240054d.mo103825h(this.f240053c, c60353k);
        if (aVarMo103825h != null) {
            if (aVarMo103825h == InterfaceC1140h.a.DISABLED) {
                return null;
            }
            return C60337c.m188300a(c60353k, aVarMo103825h);
        }
        String strMo188295d = c60353k.mo188295d();
        if ("valueOf".equals(strMo188295d) && c60353k.mo188385w() == 1) {
            return C60337c.m188300a(c60353k, aVarMo103825h);
        }
        if ("fromString".equals(strMo188295d) && c60353k.mo188385w() == 1 && ((clsMo188387y = c60353k.mo188387y(0)) == String.class || CharSequence.class.isAssignableFrom(clsMo188387y))) {
            return C60337c.m188300a(c60353k, aVarMo103825h);
        }
        return null;
    }

    /* renamed from: H */
    public AbstractC60362t m188545H(C34834w c34834w) {
        for (AbstractC60362t abstractC60362t : m188542E()) {
            if (abstractC60362t.mo4008I(c34834w)) {
                return abstractC60362t;
            }
        }
        return null;
    }

    /* renamed from: L */
    public boolean m188546L(C34834w c34834w) {
        return m188545H(c34834w) != null;
    }

    /* renamed from: M */
    public boolean m188547M(C60353k c60353k) {
        Class<?> clsMo188387y;
        if (!m103883q().isAssignableFrom(c60353k.m188513E())) {
            return false;
        }
        InterfaceC1140h.a aVarMo103825h = this.f240054d.mo103825h(this.f240053c, c60353k);
        if (aVarMo103825h != null && aVarMo103825h != InterfaceC1140h.a.DISABLED) {
            return true;
        }
        String strMo188295d = c60353k.mo188295d();
        if ("valueOf".equals(strMo188295d) && c60353k.mo188385w() == 1) {
            return true;
        }
        return "fromString".equals(strMo188295d) && c60353k.mo188385w() == 1 && ((clsMo188387y = c60353k.mo188387y(0)) == String.class || CharSequence.class.isAssignableFrom(clsMo188387y));
    }

    /* renamed from: N */
    public boolean m188548N(String str) {
        Iterator<AbstractC60362t> it = m188542E().iterator();
        while (it.hasNext()) {
            if (it.next().getName().equals(str)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: a */
    public AbstractC60351j mo103867a() throws IllegalArgumentException {
        C60340d0 c60340d0 = this.f240052b;
        if (c60340d0 == null) {
            return null;
        }
        AbstractC60351j abstractC60351jM188358y = c60340d0.m188358y();
        if (abstractC60351jM188358y != null) {
            if (Map.class.isAssignableFrom(abstractC60351jM188358y.mo188296e())) {
                return abstractC60351jM188358y;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on method %s(): return type is not instance of java.util.Map", abstractC60351jM188358y.mo188295d()));
        }
        AbstractC60351j abstractC60351jM188357x = this.f240052b.m188357x();
        if (abstractC60351jM188357x == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(abstractC60351jM188357x.mo188296e())) {
            return abstractC60351jM188357x;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on field '%s': type is not instance of java.util.Map", abstractC60351jM188357x.mo188295d()));
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: b */
    public AbstractC60351j mo103868b() throws IllegalArgumentException {
        C60340d0 c60340d0 = this.f240052b;
        if (c60340d0 == null) {
            return null;
        }
        C60353k c60353kM188322A = c60340d0.m188322A();
        if (c60353kM188322A != null) {
            Class<?> clsMo188387y = c60353kM188322A.mo188387y(0);
            if (clsMo188387y == String.class || clsMo188387y == Object.class) {
                return c60353kM188322A;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", c60353kM188322A.mo188295d(), clsMo188387y.getName()));
        }
        AbstractC60351j abstractC60351jM188359z = this.f240052b.m188359z();
        if (abstractC60351jM188359z == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(abstractC60351jM188359z.mo188296e())) {
            return abstractC60351jM188359z;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on field '%s': type is not instance of java.util.Map", abstractC60351jM188359z.mo188295d()));
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: c */
    public List<AbstractC60362t> mo103869c() {
        ArrayList arrayList = null;
        HashSet hashSet = null;
        for (AbstractC60362t abstractC60362t : m188542E()) {
            AbstractC34813b.a aVarMo188430s = abstractC60362t.mo188430s();
            if (aVarMo188430s != null && aVarMo188430s.m103862c()) {
                String strM103861b = aVarMo188430s.m103861b();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashSet = new HashSet();
                    hashSet.add(strM103861b);
                } else if (!hashSet.add(strM103861b)) {
                    throw new IllegalArgumentException("Multiple back-reference properties with name " + C1263h.m3875V(strM103861b));
                }
                arrayList.add(abstractC60362t);
            }
        }
        return arrayList;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: d */
    public C60343f mo103870d() {
        return this.f240055e.m188317r();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: e */
    public Class<?>[] mo103871e() {
        if (!this.f240057g) {
            this.f240057g = true;
            AbstractC34813b abstractC34813b = this.f240054d;
            Class<?>[] clsArrMo103824g0 = abstractC34813b == null ? null : abstractC34813b.mo103824g0(this.f240055e);
            if (clsArrMo103824g0 == null && !this.f240053c.m121989F(EnumC34827p.DEFAULT_VIEW_INCLUSION)) {
                clsArrMo103824g0 = f240051j;
            }
            this.f240056f = clsArrMo103824g0;
        }
        return this.f240056f;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: f */
    public InterfaceC1265j<Object, Object> mo103872f() {
        AbstractC34813b abstractC34813b = this.f240054d;
        if (abstractC34813b == null) {
            return null;
        }
        return m188541D(abstractC34813b.mo103834m(this.f240055e));
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: g */
    public InterfaceC1146k.d mo103873g(InterfaceC1146k.d dVar) {
        InterfaceC1146k.d dVarMo103844r;
        AbstractC34813b abstractC34813b = this.f240054d;
        if (abstractC34813b != null && (dVarMo103844r = abstractC34813b.mo103844r(this.f240055e)) != null) {
            dVar = dVar == null ? dVarMo103844r : dVar.m3669s(dVarMo103844r);
        }
        InterfaceC1146k.d dVarMo122005p = this.f240053c.mo122005p(this.f240055e.mo188296e());
        return dVarMo122005p != null ? dVar == null ? dVarMo122005p : dVar.m3669s(dVarMo122005p) : dVar;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: h */
    public Map<Object, AbstractC60351j> mo103874h() {
        C60340d0 c60340d0 = this.f240052b;
        return c60340d0 != null ? c60340d0.m188326E() : Collections.EMPTY_MAP;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: i */
    public AbstractC60351j mo103875i() {
        C60340d0 c60340d0 = this.f240052b;
        if (c60340d0 == null) {
            return null;
        }
        return c60340d0.m188327F();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: j */
    public AbstractC60351j mo103876j() {
        C60340d0 c60340d0 = this.f240052b;
        if (c60340d0 == null) {
            return null;
        }
        return c60340d0.m188328G();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: k */
    public C60353k mo103877k(String str, Class<?>[] clsArr) {
        return this.f240055e.m188313n(str, clsArr);
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: l */
    public Class<?> mo103878l() {
        AbstractC34813b abstractC34813b = this.f240054d;
        if (abstractC34813b == null) {
            return null;
        }
        return abstractC34813b.mo103789E(this.f240055e);
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: m */
    public InterfaceC37009e.a mo103879m() {
        AbstractC34813b abstractC34813b = this.f240054d;
        if (abstractC34813b == null) {
            return null;
        }
        return abstractC34813b.mo103790F(this.f240055e);
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: n */
    public List<AbstractC60362t> mo103880n() {
        return m188542E();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: o */
    public InterfaceC1160r.b mo103881o(InterfaceC1160r.b bVar) {
        InterfaceC1160r.b bVarMo103798N;
        AbstractC34813b abstractC34813b = this.f240054d;
        return (abstractC34813b == null || (bVarMo103798N = abstractC34813b.mo103798N(this.f240055e)) == null) ? bVar : bVar == null ? bVarMo103798N : bVar.m3708n(bVarMo103798N);
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: p */
    public InterfaceC1265j<Object, Object> mo103882p() {
        AbstractC34813b abstractC34813b = this.f240054d;
        if (abstractC34813b == null) {
            return null;
        }
        return m188541D(abstractC34813b.mo103806V(this.f240055e));
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: r */
    public InterfaceC1256b mo103884r() {
        return this.f240055e.m188315p();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: s */
    public C60339d mo103885s() {
        return this.f240055e;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: t */
    public List<C60343f> mo103886t() {
        return this.f240055e.m188316q();
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: u */
    public List<C60337c<C60343f, InterfaceC1140h.a>> mo103887u() {
        List<C60343f> listM188316q = this.f240055e.m188316q();
        if (listM188316q.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (C60343f c60343f : listM188316q) {
            InterfaceC1140h.a aVarMo103825h = this.f240054d.mo103825h(this.f240053c, c60343f);
            if (aVarMo103825h != InterfaceC1140h.a.DISABLED) {
                arrayList.add(C60337c.m188300a(c60343f, aVarMo103825h));
            }
        }
        return arrayList;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: v */
    public List<C60353k> mo103888v() {
        List<C60353k> listM188318s = this.f240055e.m188318s();
        if (listM188318s.isEmpty()) {
            return listM188318s;
        }
        ArrayList arrayList = null;
        for (C60353k c60353k : listM188318s) {
            if (m188547M(c60353k)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c60353k);
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: w */
    public List<C60337c<C60353k, InterfaceC1140h.a>> mo103889w() {
        List<C60353k> listM188318s = this.f240055e.m188318s();
        if (listM188318s.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        Iterator<C60353k> it = listM188318s.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            C60337c<C60353k, InterfaceC1140h.a> c60337cM188544G = m188544G(it.next());
            if (c60337cM188544G != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c60337cM188544G);
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: x */
    public Set<String> mo103890x() {
        C60340d0 c60340d0 = this.f240052b;
        Set<String> setM188325D = c60340d0 == null ? null : c60340d0.m188325D();
        return setM188325D == null ? Collections.EMPTY_SET : setM188325D;
    }

    @Override // ij3.AbstractC34814c
    /* renamed from: y */
    public C60338c0 mo103891y() {
        return this.f240059i;
    }

    public C60360r(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, C60339d c60339d, List<AbstractC60362t> list) {
        super(abstractC34821j);
        this.f240052b = null;
        this.f240053c = abstractC40607m;
        if (abstractC40607m == null) {
            this.f240054d = null;
        } else {
            this.f240054d = abstractC40607m.m121997g();
        }
        this.f240055e = c60339d;
        this.f240058h = list;
    }

    public C60360r(C60340d0 c60340d0) {
        this(c60340d0, c60340d0.m188332K(), c60340d0.m188323B());
        this.f240059i = c60340d0.m188329H();
    }
}
