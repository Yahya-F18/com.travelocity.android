package lj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;
import aj3.InterfaceC1155o0;
import ak3.C1260e;
import ak3.C1263h;
import ak3.C1268m;
import ak3.C1278w;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import ij3.AbstractC34811a;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jj3.InterfaceC37009e;
import kj3.C40605k;
import mj3.C52345a0;
import mj3.C52349c0;
import mj3.C52354f;
import mj3.C52357i;
import mj3.C52363o;
import mj3.C52367s;
import mj3.C52371w;
import nj3.C55333k0;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.C60338c0;
import pj3.C60347h;
import pj3.C60353k;
import sj3.AbstractC68909e;
import tj3.C72735p;

/* compiled from: BeanDeserializerFactory.java */
/* renamed from: lj3.f */
/* loaded from: classes10.dex */
public class C44133f extends AbstractC44129b implements Serializable {

    /* renamed from: m */
    public static final Class<?>[] f176993m = {Throwable.class};

    /* renamed from: n */
    public static final C44133f f176994n = new C44133f(new C40605k());
    private static final long serialVersionUID = 1;

    public C44133f(C40605k c40605k) {
        super(c40605k);
    }

    /* renamed from: A0 */
    public AbstractC34822k<?> m138826A0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        AbstractC34822k<?> abstractC34822kM138694c0 = m138694c0(abstractC34818g, abstractC34821j, abstractC34814c);
        if (abstractC34822kM138694c0 != null && this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
            while (it.hasNext()) {
                abstractC34822kM138694c0 = it.next().modifyDeserializer(abstractC34818g.mo103761l(), abstractC34814c, abstractC34822kM138694c0);
            }
        }
        return abstractC34822kM138694c0;
    }

    /* renamed from: B0 */
    public boolean m138827B0(C34817f c34817f, AbstractC60362t abstractC60362t, Class<?> cls, Map<Class<?>, Boolean> map) {
        Boolean boolM121948f;
        Boolean bool = map.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        if (cls == String.class || cls.isPrimitive()) {
            boolM121948f = Boolean.FALSE;
        } else {
            boolM121948f = c34817f.mo122000j(cls).m121948f();
            if (boolM121948f == null) {
                boolM121948f = c34817f.m121997g().mo103847s0(c34817f.m121987D(cls).mo103885s());
                if (boolM121948f == null) {
                    boolM121948f = Boolean.FALSE;
                }
            }
        }
        map.put(cls, boolM121948f);
        return boolM121948f.booleanValue();
    }

    /* renamed from: C0 */
    public boolean m138828C0(Class<?> cls) {
        String strM3890f = C1263h.m3890f(cls);
        if (strM3890f != null) {
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + strM3890f + ") as a Bean");
        }
        if (C1263h.m3872S(cls)) {
            throw new IllegalArgumentException("Cannot deserialize Proxy class " + cls.getName() + " as a Bean");
        }
        String strM3869P = C1263h.m3869P(cls, true);
        if (strM3869P == null) {
            return true;
        }
        throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + strM3869P + ") as a Bean");
    }

    /* renamed from: D0 */
    public AbstractC34821j m138829D0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Iterator<AbstractC34811a> it = this.f176937e.m121970a().iterator();
        while (it.hasNext()) {
            AbstractC34821j abstractC34821jM103723b = it.next().m103723b(abstractC34818g.mo103761l(), abstractC34814c);
            if (abstractC34821jM103723b != null) {
                return abstractC34821jM103723b;
            }
        }
        return null;
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: b */
    public AbstractC34822k<Object> mo138830b(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        AbstractC34821j abstractC34821jM138829D0;
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34822k<?> abstractC34822kM138671G = m138671G(abstractC34821j, c34817fMo103761l, abstractC34814c);
        if (abstractC34822kM138671G != null) {
            if (this.f176937e.m121974e()) {
                Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
                while (it.hasNext()) {
                    abstractC34822kM138671G = it.next().modifyDeserializer(abstractC34818g.mo103761l(), abstractC34814c, abstractC34822kM138671G);
                }
            }
            return abstractC34822kM138671G;
        }
        if (abstractC34821j.m104031N()) {
            return m138841u0(abstractC34818g, abstractC34821j, abstractC34814c);
        }
        if (abstractC34821j.mo104018A() && !abstractC34821j.m104029L() && !abstractC34821j.m104024G() && (abstractC34821jM138829D0 = m138829D0(abstractC34818g, abstractC34821j, abstractC34814c)) != null) {
            return m138839s0(abstractC34818g, abstractC34821jM138829D0, c34817fMo103761l.m103926o0(abstractC34821jM138829D0));
        }
        AbstractC34822k<?> abstractC34822kM138826A0 = m138826A0(abstractC34818g, abstractC34821j, abstractC34814c);
        if (abstractC34822kM138826A0 != null) {
            return abstractC34822kM138826A0;
        }
        if (!m138828C0(abstractC34821j.m104054r())) {
            return null;
        }
        m138834n0(abstractC34818g, abstractC34821j, abstractC34814c);
        AbstractC34822k<Object> abstractC34822kM138832l0 = m138832l0(abstractC34818g, abstractC34821j, abstractC34814c);
        return abstractC34822kM138832l0 != null ? abstractC34822kM138832l0 : m138839s0(abstractC34818g, abstractC34821j, abstractC34814c);
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: c */
    public AbstractC34822k<Object> mo138831c(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, Class<?> cls) throws JsonMappingException {
        return m138840t0(abstractC34818g, abstractC34821j, abstractC34818g.mo103761l().m103927p0(abstractC34818g.m104004u0(EnumC34827p.INFER_BUILDER_TYPE_BINDINGS) ? abstractC34818g.mo103763m().m276589F(cls, abstractC34821j.mo104047h()) : abstractC34818g.m103938C(cls), abstractC34814c));
    }

    @Override // lj3.AbstractC44129b
    /* renamed from: k0 */
    public AbstractC44142o mo138709k0(C40605k c40605k) {
        if (this.f176937e == c40605k) {
            return this;
        }
        C1263h.m3907n0(C44133f.class, this, "withConfig");
        return new C44133f(c40605k);
    }

    /* renamed from: l0 */
    public AbstractC34822k<Object> m138832l0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        String strM3850a = C1260e.m3850a(abstractC34821j);
        if (strM3850a == null || abstractC34818g.mo103761l().mo122030a(abstractC34821j.m104054r()) != null) {
            return null;
        }
        return new C52349c0(abstractC34821j, strM3850a);
    }

    /* renamed from: m0 */
    public final boolean m138833m0(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    /* renamed from: n0 */
    public void m138834n0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        C72735p.m229108a().m229109b(abstractC34818g, abstractC34821j, abstractC34814c);
    }

    /* renamed from: o0 */
    public void m138835o0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C44132e c44132e) throws DatabindException {
        List<AbstractC60362t> listMo103869c = abstractC34814c.mo103869c();
        if (listMo103869c != null) {
            for (AbstractC60362t abstractC60362t : listMo103869c) {
                c44132e.m138804e(abstractC60362t.m188567r(), m138844x0(abstractC34818g, abstractC34814c, abstractC60362t, abstractC60362t.mo4002C()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Type inference failed for: r19v0, types: [lj3.e] */
    /* JADX WARN: Type inference failed for: r4v10, types: [lj3.u[]] */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m138836p0(ij3.AbstractC34818g r17, ij3.AbstractC34814c r18, lj3.C44132e r19) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj3.C44133f.m138836p0(ij3.g, ij3.c, lj3.e):void");
    }

    /* renamed from: q0 */
    public void m138837q0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C44132e c44132e) throws SecurityException, DatabindException {
        Map<Object, AbstractC60351j> mapMo103874h = abstractC34814c.mo103874h();
        if (mapMo103874h != null) {
            for (Map.Entry<Object, AbstractC60351j> entry : mapMo103874h.entrySet()) {
                AbstractC60351j value = entry.getValue();
                c44132e.m138808i(C34834w.m104186a(value.mo188295d()), value.mo188297f(), abstractC34814c.mo103884r(), value, entry.getKey());
            }
        }
    }

    /* renamed from: r0 */
    public void m138838r0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C44132e c44132e) throws JsonMappingException {
        AbstractC44148u abstractC44148uM138815p;
        AbstractC1147k0<?> abstractC1147k0M103908o;
        AbstractC34821j abstractC34821j;
        C60338c0 c60338c0Mo103891y = abstractC34814c.mo103891y();
        if (c60338c0Mo103891y == null) {
            return;
        }
        Class<? extends AbstractC1147k0<?>> clsM188303c = c60338c0Mo103891y.m188303c();
        InterfaceC1155o0 interfaceC1155o0M103909p = abstractC34818g.m103909p(abstractC34814c.mo103885s(), c60338c0Mo103891y);
        if (clsM188303c == AbstractC1153n0.class) {
            C34834w c34834wM188304d = c60338c0Mo103891y.m188304d();
            abstractC44148uM138815p = c44132e.m138815p(c34834wM188304d);
            if (abstractC44148uM138815p == null) {
                throw new IllegalArgumentException(String.format("Invalid Object Id definition for %s: cannot find property with name %s", C1263h.m3860G(abstractC34814c.m103892z()), C1263h.m3874U(c34834wM188304d)));
            }
            AbstractC34821j type = abstractC44148uM138815p.getType();
            abstractC34821j = type;
            abstractC1147k0M103908o = new C52371w(c60338c0Mo103891y.m188306f());
        } else {
            AbstractC34821j abstractC34821j2 = abstractC34818g.mo103763m().m276595M(abstractC34818g.m103938C(clsM188303c), AbstractC1147k0.class)[0];
            abstractC44148uM138815p = null;
            abstractC1147k0M103908o = abstractC34818g.m103908o(abstractC34814c.mo103885s(), c60338c0Mo103891y);
            abstractC34821j = abstractC34821j2;
        }
        AbstractC44148u abstractC44148u = abstractC44148uM138815p;
        c44132e.m138824y(C52367s.m164710a(abstractC34821j, c60338c0Mo103891y.m188304d(), abstractC1147k0M103908o, abstractC34818g.m103960N(abstractC34821j), abstractC44148u, interfaceC1155o0M103909p));
    }

    /* renamed from: s0 */
    public AbstractC34822k<Object> m138839s0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws SecurityException, DatabindException {
        try {
            AbstractC44150w abstractC44150wM138706i0 = m138706i0(abstractC34818g, abstractC34814c);
            C44132e c44132eM138843w0 = m138843w0(abstractC34818g, abstractC34814c);
            c44132eM138843w0.m138799A(abstractC44150wM138706i0);
            m138836p0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            m138838r0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            m138835o0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            m138837q0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            C34817f c34817fMo103761l = abstractC34818g.mo103761l();
            if (this.f176937e.m121974e()) {
                Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
                while (it.hasNext()) {
                    c44132eM138843w0 = it.next().updateBuilder(c34817fMo103761l, abstractC34814c, c44132eM138843w0);
                }
            }
            AbstractC34822k<?> abstractC34822kM138811l = (!abstractC34821j.mo104018A() || abstractC44150wM138706i0.mo138970m()) ? c44132eM138843w0.m138811l() : c44132eM138843w0.m138812m();
            if (this.f176937e.m121974e()) {
                Iterator<AbstractC44134g> it4 = this.f176937e.m121971b().iterator();
                while (it4.hasNext()) {
                    abstractC34822kM138811l = it4.next().modifyDeserializer(c34817fMo103761l, abstractC34814c, abstractC34822kM138811l);
                }
            }
            return abstractC34822kM138811l;
        } catch (IllegalArgumentException e14) {
            throw InvalidDefinitionException.m49494w(abstractC34818g.m103980Y(), C1263h.m3908o(e14), abstractC34814c, null).m49486q(e14);
        } catch (NoClassDefFoundError e15) {
            return new C52354f(e15);
        }
    }

    /* renamed from: t0 */
    public AbstractC34822k<Object> m138840t0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws SecurityException, DatabindException {
        try {
            AbstractC44150w abstractC44150wM138706i0 = m138706i0(abstractC34818g, abstractC34814c);
            C34817f c34817fMo103761l = abstractC34818g.mo103761l();
            C44132e c44132eM138843w0 = m138843w0(abstractC34818g, abstractC34814c);
            c44132eM138843w0.m138799A(abstractC44150wM138706i0);
            m138836p0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            m138838r0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            m138835o0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            m138837q0(abstractC34818g, abstractC34814c, c44132eM138843w0);
            InterfaceC37009e.a aVarMo103879m = abstractC34814c.mo103879m();
            String str = aVarMo103879m == null ? "build" : aVarMo103879m.f142001a;
            C60353k c60353kMo103877k = abstractC34814c.mo103877k(str, null);
            if (c60353kMo103877k != null && c34817fMo103761l.m121993b()) {
                C1263h.m3892g(c60353kMo103877k.mo188378n(), c34817fMo103761l.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            c44132eM138843w0.m138825z(c60353kMo103877k, aVarMo103879m);
            if (this.f176937e.m121974e()) {
                Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
                while (it.hasNext()) {
                    c44132eM138843w0 = it.next().updateBuilder(c34817fMo103761l, abstractC34814c, c44132eM138843w0);
                }
            }
            AbstractC34822k<?> abstractC34822kM138813n = c44132eM138843w0.m138813n(abstractC34821j, str);
            if (this.f176937e.m121974e()) {
                Iterator<AbstractC44134g> it4 = this.f176937e.m121971b().iterator();
                while (it4.hasNext()) {
                    abstractC34822kM138813n = it4.next().modifyDeserializer(c34817fMo103761l, abstractC34814c, abstractC34822kM138813n);
                }
            }
            return abstractC34822kM138813n;
        } catch (IllegalArgumentException e14) {
            throw InvalidDefinitionException.m49494w(abstractC34818g.m103980Y(), C1263h.m3908o(e14), abstractC34814c, null);
        } catch (NoClassDefFoundError e15) {
            return new C52354f(e15);
        }
    }

    /* renamed from: u0 */
    public AbstractC34822k<Object> m138841u0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws SecurityException, DatabindException {
        AbstractC44148u abstractC44148uM138844x0;
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        C44132e c44132eM138843w0 = m138843w0(abstractC34818g, abstractC34814c);
        c44132eM138843w0.m138799A(m138706i0(abstractC34818g, abstractC34814c));
        m138836p0(abstractC34818g, abstractC34814c, c44132eM138843w0);
        C60353k c60353kMo103877k = abstractC34814c.mo103877k("initCause", f176993m);
        if (c60353kMo103877k != null && (abstractC44148uM138844x0 = m138844x0(abstractC34818g, abstractC34814c, C1278w.m3998N(abstractC34818g.mo103761l(), c60353kMo103877k, new C34834w("cause")), c60353kMo103877k.mo188386x(0))) != null) {
            c44132eM138843w0.m138809j(abstractC44148uM138844x0, true);
        }
        c44132eM138843w0.m138806g("localizedMessage");
        c44132eM138843w0.m138806g("suppressed");
        if (this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
            while (it.hasNext()) {
                c44132eM138843w0 = it.next().updateBuilder(c34817fMo103761l, abstractC34814c, c44132eM138843w0);
            }
        }
        AbstractC34822k<?> abstractC34822kM138811l = c44132eM138843w0.m138811l();
        if (abstractC34822kM138811l instanceof C44130c) {
            abstractC34822kM138811l = new C55333k0((C44130c) abstractC34822kM138811l);
        }
        if (this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it4 = this.f176937e.m121971b().iterator();
            while (it4.hasNext()) {
                abstractC34822kM138811l = it4.next().modifyDeserializer(c34817fMo103761l, abstractC34814c, abstractC34822kM138811l);
            }
        }
        return abstractC34822kM138811l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [lj3.b, lj3.f] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* renamed from: v0 */
    public C44147t m138842v0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, AbstractC60351j abstractC60351j) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104053q;
        AbstractC34821j abstractC34821jMo104048i;
        AbstractC60351j abstractC60351j2;
        InterfaceC34815d.b bVar;
        AbstractC34826o abstractC34826oM138857a;
        if (abstractC60351j instanceof C60353k) {
            C60353k c60353k = (C60353k) abstractC60351j;
            abstractC34821jMo104053q = c60353k.mo188386x(0);
            abstractC34821jMo104048i = m138708j0(abstractC34818g, abstractC60351j, c60353k.mo188386x(1));
            abstractC60351j2 = abstractC60351j;
            bVar = new InterfaceC34815d.b(C34834w.m104186a(abstractC60351j.mo188295d()), abstractC34821jMo104048i, null, abstractC60351j2, C34833v.f132495l);
        } else {
            if (!(abstractC60351j instanceof C60347h)) {
                return (C44147t) abstractC34818g.mo103769q(abstractC34814c.m103892z(), String.format("Unrecognized mutator type for any setter: %s", abstractC60351j.getClass()));
            }
            AbstractC34821j abstractC34821jM138708j0 = m138708j0(abstractC34818g, abstractC60351j, ((C60347h) abstractC60351j).mo188297f());
            abstractC34821jMo104053q = abstractC34821jM138708j0.mo104053q();
            abstractC34821jMo104048i = abstractC34821jM138708j0.mo104048i();
            abstractC60351j2 = abstractC60351j;
            bVar = new InterfaceC34815d.b(C34834w.m104186a(abstractC60351j.mo188295d()), abstractC34821jM138708j0, null, abstractC60351j, C34833v.f132495l);
        }
        AbstractC34821j abstractC34821j = abstractC34821jMo104048i;
        AbstractC34826o abstractC34826oM138698e0 = m138698e0(abstractC34818g, abstractC60351j2);
        ?? r132 = abstractC34826oM138698e0;
        if (abstractC34826oM138698e0 == null) {
            r132 = (AbstractC34826o) abstractC34821jMo104053q.m104058v();
        }
        if (r132 == 0) {
            abstractC34826oM138857a = abstractC34818g.m103954K(abstractC34821jMo104053q, bVar);
        } else {
            boolean z14 = r132 instanceof InterfaceC44137j;
            abstractC34826oM138857a = r132;
            if (z14) {
                abstractC34826oM138857a = ((InterfaceC44137j) r132).m138857a(abstractC34818g, bVar);
            }
        }
        AbstractC34826o abstractC34826o = abstractC34826oM138857a;
        AbstractC34822k<?> abstractC34822kM138693b0 = m138693b0(abstractC34818g, abstractC60351j2);
        if (abstractC34822kM138693b0 == null) {
            abstractC34822kM138693b0 = (AbstractC34822k) abstractC34821j.m104058v();
        }
        if (abstractC34822kM138693b0 != null) {
            abstractC34822kM138693b0 = abstractC34818g.m103986e0(abstractC34822kM138693b0, bVar, abstractC34821j);
        }
        AbstractC60351j abstractC60351j3 = abstractC60351j2;
        return new C44147t(bVar, abstractC60351j3, abstractC34821j, abstractC34826o, abstractC34822kM138693b0, (AbstractC68909e) abstractC34821j.m104057u());
    }

    /* renamed from: w0 */
    public C44132e m138843w0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c) {
        return new C44132e(abstractC34814c, abstractC34818g);
    }

    /* renamed from: x0 */
    public AbstractC44148u m138844x0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC60362t abstractC60362t2;
        AbstractC44148u c52357i;
        AbstractC60351j abstractC60351jM188566A = abstractC60362t.m188566A();
        if (abstractC60351jM188566A == null) {
            abstractC34818g.m103939C0(abstractC34814c, abstractC60362t, "No non-constructor mutator available", new Object[0]);
        }
        AbstractC34821j abstractC34821jM138708j0 = m138708j0(abstractC34818g, abstractC60351jM188566A, abstractC34821j);
        AbstractC68909e abstractC68909e = (AbstractC68909e) abstractC34821jM138708j0.m104057u();
        if (abstractC60351jM188566A instanceof C60353k) {
            abstractC60362t2 = abstractC60362t;
            c52357i = new C52363o(abstractC60362t2, abstractC34821jM138708j0, abstractC68909e, abstractC34814c.mo103884r(), (C60353k) abstractC60351jM188566A);
        } else {
            abstractC60362t2 = abstractC60362t;
            c52357i = new C52357i(abstractC60362t2, abstractC34821jM138708j0, abstractC68909e, abstractC34814c.mo103884r(), (C60347h) abstractC60351jM188566A);
        }
        AbstractC34822k<?> abstractC34822kM138696d0 = m138696d0(abstractC34818g, abstractC60351jM188566A);
        if (abstractC34822kM138696d0 == null) {
            abstractC34822kM138696d0 = (AbstractC34822k) abstractC34821jM138708j0.m104058v();
        }
        if (abstractC34822kM138696d0 != null) {
            c52357i = c52357i.mo138866N(abstractC34818g.m103986e0(abstractC34822kM138696d0, c52357i, abstractC34821jM138708j0));
        }
        AbstractC34813b.a aVarMo188430s = abstractC60362t2.mo188430s();
        if (aVarMo188430s != null && aVarMo188430s.m103863d()) {
            c52357i.m138931G(aVarMo188430s.m103861b());
        }
        C60338c0 c60338c0Mo188427q = abstractC60362t2.mo188427q();
        if (c60338c0Mo188427q != null) {
            c52357i.m138932H(c60338c0Mo188427q);
        }
        return c52357i;
    }

    /* renamed from: y0 */
    public AbstractC44148u m138845y0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t) throws JsonMappingException {
        C60353k c60353kMo4017y = abstractC60362t.mo4017y();
        AbstractC34821j abstractC34821jM138708j0 = m138708j0(abstractC34818g, c60353kMo4017y, c60353kMo4017y.mo188297f());
        C52345a0 c52345a0 = new C52345a0(abstractC60362t, abstractC34821jM138708j0, (AbstractC68909e) abstractC34821jM138708j0.m104057u(), abstractC34814c.mo103884r(), c60353kMo4017y);
        AbstractC34822k<?> abstractC34822kM138696d0 = m138696d0(abstractC34818g, c60353kMo4017y);
        if (abstractC34822kM138696d0 == null) {
            abstractC34822kM138696d0 = (AbstractC34822k) abstractC34821jM138708j0.m104058v();
        }
        return abstractC34822kM138696d0 != null ? c52345a0.mo138866N(abstractC34818g.m103986e0(abstractC34822kM138696d0, c52345a0, abstractC34821jM138708j0)) : c52345a0;
    }

    /* renamed from: z0 */
    public List<AbstractC60362t> m138846z0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C44132e c44132e, List<AbstractC60362t> list, Set<String> set, Set<String> set2) {
        Class<?> clsMo4003D;
        ArrayList arrayList = new ArrayList(Math.max(4, list.size()));
        HashMap map = new HashMap();
        for (AbstractC60362t abstractC60362t : list) {
            String name = abstractC60362t.getName();
            if (!C1268m.m3962c(name, set, set2)) {
                if (abstractC60362t.mo4006G() || (clsMo4003D = abstractC60362t.mo4003D()) == null || !m138827B0(abstractC34818g.mo103761l(), abstractC60362t, clsMo4003D, map)) {
                    arrayList.add(abstractC60362t);
                } else {
                    c44132e.m138806g(name);
                }
            }
        }
        return arrayList;
    }
}
