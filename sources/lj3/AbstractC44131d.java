package lj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1155o0;
import aj3.InterfaceC1156p;
import ak3.AbstractC1272q;
import ak3.C1263h;
import ak3.C1268m;
import ak3.C1280y;
import ak3.EnumC1254a;
import ak3.InterfaceC1265j;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.exc.IgnoredPropertyException;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mj3.C52347b0;
import mj3.C52348c;
import mj3.C52351d0;
import mj3.C52353e0;
import mj3.C52355g;
import mj3.C52358j;
import mj3.C52361m;
import mj3.C52367s;
import mj3.C52368t;
import mj3.C52369u;
import mj3.C52370v;
import mj3.C52371w;
import mj3.C52374z;
import nj3.AbstractC55315b0;
import nj3.C55313a0;
import pj3.AbstractC60351j;
import pj3.AbstractC60357o;
import pj3.C60338c0;
import sj3.AbstractC68909e;
import zj3.C87915b;
import zj3.EnumC87919f;

/* compiled from: BeanDeserializerBase.java */
/* renamed from: lj3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC44131d extends AbstractC55315b0<Object> implements InterfaceC44136i, InterfaceC44146s, Serializable {

    /* renamed from: B */
    public static final C34834w f176958B = new C34834w("#temporary-name");
    private static final long serialVersionUID = 1;

    /* renamed from: A */
    public final C52367s f176959A;

    /* renamed from: h */
    public final AbstractC34821j f176960h;

    /* renamed from: i */
    public final InterfaceC1146k.c f176961i;

    /* renamed from: j */
    public final AbstractC44150w f176962j;

    /* renamed from: k */
    public AbstractC34822k<Object> f176963k;

    /* renamed from: l */
    public AbstractC34822k<Object> f176964l;

    /* renamed from: m */
    public C52370v f176965m;

    /* renamed from: n */
    public boolean f176966n;

    /* renamed from: o */
    public boolean f176967o;

    /* renamed from: p */
    public final C52348c f176968p;

    /* renamed from: q */
    public final C52353e0[] f176969q;

    /* renamed from: r */
    public C44147t f176970r;

    /* renamed from: s */
    public final Set<String> f176971s;

    /* renamed from: t */
    public final Set<String> f176972t;

    /* renamed from: u */
    public final boolean f176973u;

    /* renamed from: v */
    public final boolean f176974v;

    /* renamed from: w */
    public final Map<String, AbstractC44148u> f176975w;

    /* renamed from: x */
    public transient HashMap<C87915b, AbstractC34822k<Object>> f176976x;

    /* renamed from: y */
    public C52351d0 f176977y;

    /* renamed from: z */
    public C52355g f176978z;

    public AbstractC44131d(C44132e c44132e, AbstractC34814c abstractC34814c, C52348c c52348c, Map<String, AbstractC44148u> map, Set<String> set, boolean z14, Set<String> set2, boolean z15) {
        super(abstractC34814c.m103892z());
        this.f176960h = abstractC34814c.m103892z();
        AbstractC44150w abstractC44150wM138820u = c44132e.m138820u();
        this.f176962j = abstractC44150wM138820u;
        this.f176963k = null;
        this.f176964l = null;
        this.f176965m = null;
        this.f176968p = c52348c;
        this.f176975w = map;
        this.f176971s = set;
        this.f176973u = z14;
        this.f176972t = set2;
        this.f176970r = c44132e.m138816q();
        List<C52353e0> listM138818s = c44132e.m138818s();
        C52353e0[] c52353e0Arr = (listM138818s == null || listM138818s.isEmpty()) ? null : (C52353e0[]) listM138818s.toArray(new C52353e0[listM138818s.size()]);
        this.f176969q = c52353e0Arr;
        C52367s c52367sM138819t = c44132e.m138819t();
        this.f176959A = c52367sM138819t;
        this.f176966n = this.f176977y != null || abstractC44150wM138820u.mo138969l() || abstractC44150wM138820u.mo138965g() || !abstractC44150wM138820u.mo138968j();
        this.f176961i = abstractC34814c.mo103873g(null).m3661i();
        this.f176974v = z15;
        this.f176967o = !this.f176966n && c52353e0Arr == null && !z15 && c52367sM138819t == null;
    }

    /* renamed from: A0 */
    public Object m138764A0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, Object obj2) throws IOException {
        AbstractC34822k<Object> abstractC34822kM164711b = this.f176959A.m164711b();
        if (abstractC34822kM164711b.handledType() != obj2.getClass()) {
            obj2 = m138793t0(abstractC6657h, abstractC34818g, obj2, abstractC34822kM164711b);
        }
        C52367s c52367s = this.f176959A;
        abstractC34818g.mo103958M(obj2, c52367s.f209716f, c52367s.f209717g).m164735b(obj);
        AbstractC44148u abstractC44148u = this.f176959A.f209719i;
        return abstractC44148u != null ? abstractC44148u.mo138863F(obj, obj2) : obj;
    }

    /* renamed from: B0 */
    public void m138765B0(C52348c c52348c, AbstractC44148u[] abstractC44148uArr, AbstractC44148u abstractC44148u, AbstractC44148u abstractC44148u2) {
        c52348c.m164621D(abstractC44148u, abstractC44148u2);
        if (abstractC44148uArr != null) {
            int length = abstractC44148uArr.length;
            for (int i14 = 0; i14 < length; i14++) {
                if (abstractC44148uArr[i14] == abstractC44148u) {
                    abstractC44148uArr[i14] = abstractC44148u2;
                    return;
                }
            }
        }
    }

    /* renamed from: C0 */
    public AbstractC44148u m138766C0(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws SecurityException {
        Class<?> clsM104054r;
        Class<?> clsM3858E;
        AbstractC34822k<Object> abstractC34822kMo138946w = abstractC44148u.mo138946w();
        if ((abstractC34822kMo138946w instanceof AbstractC44131d) && !((AbstractC44131d) abstractC34822kMo138946w).mo138790m0().mo138968j() && (clsM3858E = C1263h.m3858E((clsM104054r = abstractC44148u.getType().m104054r()))) != null && clsM3858E == this.f176960h.m104054r()) {
            for (Constructor<?> constructor : clsM104054r.getConstructors()) {
                if (constructor.getParameterCount() == 1 && clsM3858E.equals(constructor.getParameterTypes()[0])) {
                    if (abstractC34818g.m104013z()) {
                        C1263h.m3892g(constructor, abstractC34818g.m104004u0(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return new C52358j(abstractC44148u, constructor);
                }
            }
        }
        return abstractC44148u;
    }

    /* renamed from: D0 */
    public AbstractC44148u m138767D0(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws JsonMappingException {
        String strMo138943t = abstractC44148u.mo138943t();
        if (strMo138943t == null) {
            return abstractC44148u;
        }
        AbstractC44148u abstractC44148uFindBackReference = abstractC44148u.mo138946w().findBackReference(strMo138943t);
        if (abstractC44148uFindBackReference == null) {
            return (AbstractC44148u) abstractC34818g.mo103769q(this.f176960h, String.format("Cannot handle managed/back reference %s: no back reference property found from type %s", C1263h.m3875V(strMo138943t), C1263h.m3860G(abstractC44148u.getType())));
        }
        AbstractC34821j abstractC34821j = this.f176960h;
        AbstractC34821j type = abstractC44148uFindBackReference.getType();
        boolean zMo104022E = abstractC44148u.getType().mo104022E();
        if (!type.m104054r().isAssignableFrom(abstractC34821j.m104054r())) {
            abstractC34818g.mo103769q(this.f176960h, String.format("Cannot handle managed/back reference %s: back reference type (%s) not compatible with managed type (%s)", C1263h.m3875V(strMo138943t), C1263h.m3860G(type), abstractC34821j.m104054r().getName()));
        }
        return new C52361m(abstractC44148u, strMo138943t, abstractC44148uFindBackReference, zMo104022E);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r0.f132505b != false) goto L14;
     */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public lj3.AbstractC44148u m138768E0(ij3.AbstractC34818g r4, lj3.AbstractC44148u r5, ij3.C34833v r6) throws java.lang.SecurityException, com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r3 = this;
            ij3.v$a r0 = r6.m104176d()
            if (r0 == 0) goto L3a
            ij3.k r1 = r5.mo138946w()
            ij3.f r2 = r4.mo103761l()
            java.lang.Boolean r2 = r1.supportsUpdate(r2)
            if (r2 != 0) goto L19
            boolean r1 = r0.f132505b
            if (r1 == 0) goto L27
            goto L26
        L19:
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L27
            boolean r3 = r0.f132505b
            if (r3 != 0) goto L26
            r4.m103982a0(r1)
        L26:
            return r5
        L27:
            pj3.j r0 = r0.f132504a
            ij3.p r1 = ij3.EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r1 = r4.m104004u0(r1)
            r0.m188478i(r1)
            boolean r1 = r5 instanceof mj3.C52345a0
            if (r1 != 0) goto L3a
            mj3.n r5 = mj3.C52362n.m164702Q(r5, r0)
        L3a:
            lj3.r r3 = r3.m172165l0(r4, r5, r6)
            if (r3 == 0) goto L45
            lj3.u r3 = r5.mo138865L(r3)
            return r3
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: lj3.AbstractC44131d.m138768E0(ij3.g, lj3.u, ij3.v):lj3.u");
    }

    /* renamed from: F0 */
    public AbstractC44148u m138769F0(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws JsonMappingException {
        C60338c0 c60338c0Mo138945v = abstractC44148u.mo138945v();
        AbstractC34822k<Object> abstractC34822kMo138946w = abstractC44148u.mo138946w();
        return (c60338c0Mo138945v == null && (abstractC34822kMo138946w == null ? null : abstractC34822kMo138946w.getObjectIdReader()) == null) ? abstractC44148u : new C52368t(abstractC44148u, c60338c0Mo138945v);
    }

    /* renamed from: G0 */
    public abstract AbstractC44131d mo138738G0();

    /* renamed from: H0 */
    public Object m138770H0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        AbstractC34822k<Object> abstractC34822kM138794u0 = m138794u0();
        if (abstractC34822kM138794u0 == null || this.f176962j.mo138961c()) {
            return this.f176962j.mo138974q(abstractC34818g, abstractC6657h.mo28929g() == EnumC6659j.VALUE_TRUE);
        }
        Object objMo138983z = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138983z);
        }
        return objMo138983z;
    }

    /* renamed from: I0 */
    public Object m138771I0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        AbstractC6657h.b bVarMo4119c0 = abstractC6657h.mo4119c0();
        if (bVarMo4119c0 == AbstractC6657h.b.DOUBLE || bVarMo4119c0 == AbstractC6657h.b.FLOAT) {
            AbstractC34822k<Object> abstractC34822kM138794u0 = m138794u0();
            if (abstractC34822kM138794u0 == null || this.f176962j.mo138962d()) {
                return this.f176962j.mo138975r(abstractC34818g, abstractC6657h.mo4106J());
            }
            Object objMo138983z = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
            if (this.f176969q != null) {
                m138785X0(abstractC34818g, objMo138983z);
            }
            return objMo138983z;
        }
        if (bVarMo4119c0 != AbstractC6657h.b.BIG_DECIMAL) {
            return abstractC34818g.m103984c0(handledType(), mo138790m0(), abstractC6657h, "no suitable creator method found to deserialize from Number value (%s)", abstractC6657h.mo4124i0());
        }
        AbstractC34822k<Object> abstractC34822kM138794u02 = m138794u0();
        if (abstractC34822kM138794u02 == null || this.f176962j.mo138959a()) {
            return this.f176962j.mo138972o(abstractC34818g, abstractC6657h.mo4105I());
        }
        Object objMo138983z2 = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u02.deserialize(abstractC6657h, abstractC34818g));
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138983z2);
        }
        return objMo138983z2;
    }

    /* renamed from: J0 */
    public Object m138772J0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f176959A != null) {
            return m138774M0(abstractC6657h, abstractC34818g);
        }
        AbstractC34822k<Object> abstractC34822kM138794u0 = m138794u0();
        if (abstractC34822kM138794u0 == null || this.f176962j.mo138966h()) {
            Object objMo4107O = abstractC6657h.mo4107O();
            return (objMo4107O == null || this.f176960h.m104033P(objMo4107O.getClass())) ? objMo4107O : abstractC34818g.m103995n0(this.f176960h, objMo4107O, abstractC6657h);
        }
        Object objMo138983z = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138983z);
        }
        return objMo138983z;
    }

    /* renamed from: K0 */
    public Object m138773K0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f176959A != null) {
            return m138774M0(abstractC6657h, abstractC34818g);
        }
        AbstractC34822k<Object> abstractC34822kM138794u0 = m138794u0();
        AbstractC6657h.b bVarMo4119c0 = abstractC6657h.mo4119c0();
        if (bVarMo4119c0 == AbstractC6657h.b.INT) {
            if (abstractC34822kM138794u0 == null || this.f176962j.mo138963e()) {
                return this.f176962j.mo138976s(abstractC34818g, abstractC6657h.mo4111Y());
            }
            Object objMo138983z = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
            if (this.f176969q != null) {
                m138785X0(abstractC34818g, objMo138983z);
            }
            return objMo138983z;
        }
        if (bVarMo4119c0 == AbstractC6657h.b.LONG) {
            if (abstractC34822kM138794u0 == null || this.f176962j.mo138963e()) {
                return this.f176962j.mo138977t(abstractC34818g, abstractC6657h.mo4113Z());
            }
            Object objMo138983z2 = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
            if (this.f176969q != null) {
                m138785X0(abstractC34818g, objMo138983z2);
            }
            return objMo138983z2;
        }
        if (bVarMo4119c0 != AbstractC6657h.b.BIG_INTEGER) {
            return abstractC34818g.m103984c0(handledType(), mo138790m0(), abstractC6657h, "no suitable creator method found to deserialize from Number value (%s)", abstractC6657h.mo4124i0());
        }
        if (abstractC34822kM138794u0 == null || this.f176962j.mo138960b()) {
            return this.f176962j.mo138973p(abstractC34818g, abstractC6657h.mo4126l());
        }
        Object objMo138983z3 = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138983z3);
        }
        return objMo138983z3;
    }

    /* renamed from: L0 */
    public abstract Object mo138739L0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: M0 */
    public Object m138774M0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objM164715f = this.f176959A.m164715f(abstractC6657h, abstractC34818g);
        C52367s c52367s = this.f176959A;
        C52374z c52374zMo103958M = abstractC34818g.mo103958M(objM164715f, c52367s.f209716f, c52367s.f209717g);
        Object objM164739f = c52374zMo103958M.m164739f();
        if (objM164739f != null) {
            return objM164739f;
        }
        throw new UnresolvedForwardReference(abstractC6657h, "Could not resolve Object Id [" + objM164715f + "] (for " + this.f176960h + ").", abstractC6657h.mo4137x(), c52374zMo103958M);
    }

    /* renamed from: N0 */
    public Object m138775N0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        AbstractC34822k<Object> abstractC34822kM138794u0 = m138794u0();
        if (abstractC34822kM138794u0 != null) {
            Object objMo138983z = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
            if (this.f176969q != null) {
                m138785X0(abstractC34818g, objMo138983z);
            }
            return objMo138983z;
        }
        if (this.f176965m != null) {
            return mo138761v0(abstractC6657h, abstractC34818g);
        }
        Class<?> clsM104054r = this.f176960h.m104054r();
        return C1263h.m3870Q(clsM104054r) ? abstractC34818g.m103984c0(clsM104054r, null, abstractC6657h, "non-static inner classes like this can only by instantiated using default, no-argument constructor", new Object[0]) : abstractC34818g.m103984c0(clsM104054r, mo138790m0(), abstractC6657h, "cannot deserialize from Object value (no delegate- or property-based Creator)", new Object[0]);
    }

    /* renamed from: O0 */
    public Object m138776O0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f176959A != null) {
            return m138774M0(abstractC6657h, abstractC34818g);
        }
        AbstractC34822k<Object> abstractC34822kM138794u0 = m138794u0();
        if (abstractC34822kM138794u0 == null || this.f176962j.mo138966h()) {
            return m172171q(abstractC6657h, abstractC34818g);
        }
        Object objMo138983z = this.f176962j.mo138983z(abstractC34818g, abstractC34822kM138794u0.deserialize(abstractC6657h, abstractC34818g));
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138983z);
        }
        return objMo138983z;
    }

    /* renamed from: P0 */
    public Object m138777P0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return mo138739L0(abstractC6657h, abstractC34818g);
    }

    /* renamed from: Q0 */
    public AbstractC34822k<Object> m138778Q0(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws JsonMappingException {
        Object objMo103834m;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null || (objMo103834m = abstractC34813bM103964P.mo103834m(abstractC44148u.mo103893a())) == null) {
            return null;
        }
        InterfaceC1265j<Object, Object> interfaceC1265jM103907j = abstractC34818g.m103907j(abstractC44148u.mo103893a(), objMo103834m);
        AbstractC34821j abstractC34821jMo3937b = interfaceC1265jM103907j.mo3937b(abstractC34818g.mo103763m());
        return new C55313a0(interfaceC1265jM103907j, abstractC34821jMo3937b, abstractC34818g.m103956L(abstractC34821jMo3937b));
    }

    /* renamed from: R0 */
    public AbstractC44148u m138779R0(C34834w c34834w) {
        return m138780S0(c34834w.m104188c());
    }

    /* renamed from: S0 */
    public AbstractC44148u m138780S0(String str) {
        C52370v c52370v;
        C52348c c52348c = this.f176968p;
        AbstractC44148u abstractC44148uM164634t = c52348c == null ? null : c52348c.m164634t(str);
        return (abstractC44148uM164634t != null || (c52370v = this.f176965m) == null) ? abstractC44148uM164634t : c52370v.m164719d(str);
    }

    /* renamed from: T0 */
    public void m138781T0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, String str) throws IOException {
        if (abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_IGNORED_PROPERTIES)) {
            throw IgnoredPropertyException.m49491x(abstractC6657h, obj, str, getKnownPropertyNames());
        }
        abstractC6657h.mo28945u1();
    }

    /* renamed from: U0 */
    public Object m138782U0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, C1280y c1280y) throws IOException {
        AbstractC34822k<Object> abstractC34822kM138797y0 = m138797y0(abstractC34818g, obj, c1280y);
        if (abstractC34822kM138797y0 == null) {
            if (c1280y != null) {
                obj = m138783V0(abstractC34818g, obj, c1280y);
            }
            return abstractC6657h != null ? deserialize(abstractC6657h, abstractC34818g, obj) : obj;
        }
        if (c1280y != null) {
            c1280y.mo4095t0();
            AbstractC6657h abstractC6657hM4054J1 = c1280y.m4054J1();
            abstractC6657hM4054J1.mo4128l1();
            obj = abstractC34822kM138797y0.deserialize(abstractC6657hM4054J1, abstractC34818g, obj);
        }
        return abstractC6657h != null ? abstractC34822kM138797y0.deserialize(abstractC6657h, abstractC34818g, obj) : obj;
    }

    /* renamed from: V0 */
    public Object m138783V0(AbstractC34818g abstractC34818g, Object obj, C1280y c1280y) throws IOException {
        c1280y.mo4095t0();
        AbstractC6657h abstractC6657hM4054J1 = c1280y.m4054J1();
        while (abstractC6657hM4054J1.mo4128l1() != EnumC6659j.END_OBJECT) {
            String strMo4122f = abstractC6657hM4054J1.mo4122f();
            abstractC6657hM4054J1.mo4128l1();
            mo138792q0(abstractC6657hM4054J1, abstractC34818g, obj, strMo4122f);
        }
        return obj;
    }

    /* renamed from: W0 */
    public void m138784W0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, String str) throws IOException {
        if (C1268m.m3962c(str, this.f176971s, this.f176972t)) {
            m138781T0(abstractC6657h, abstractC34818g, obj, str);
            return;
        }
        C44147t c44147t = this.f176970r;
        if (c44147t == null) {
            mo138792q0(abstractC6657h, abstractC34818g, obj, str);
            return;
        }
        try {
            c44147t.m138922c(abstractC6657h, abstractC34818g, obj, str);
        } catch (Exception e14) {
            m138788d1(e14, obj, str, abstractC34818g);
        }
    }

    /* renamed from: X0 */
    public void m138785X0(AbstractC34818g abstractC34818g, Object obj) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        for (C52353e0 c52353e0 : this.f176969q) {
            c52353e0.m164671e(abstractC34818g, obj);
        }
    }

    /* renamed from: Y0 */
    public final Throwable m138786Y0(Throwable th4, AbstractC34818g abstractC34818g) throws IOException {
        while ((th4 instanceof InvocationTargetException) && th4.getCause() != null) {
            th4 = th4.getCause();
        }
        C1263h.m3895h0(th4);
        boolean z14 = abstractC34818g == null || abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS);
        if (th4 instanceof IOException) {
            if (!z14 || !(th4 instanceof JacksonException)) {
                throw ((IOException) th4);
            }
        } else if (!z14) {
            C1263h.m3899j0(th4);
        }
        return th4;
    }

    /* renamed from: Z0 */
    public AbstractC44131d mo138740Z0(C52348c c52348c) {
        throw new UnsupportedOperationException("Class " + getClass().getName() + " does not override `withBeanProperties()`, needs to");
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        C52348c c52348c;
        C52348c c52348cM164622E;
        C60338c0 c60338c0Mo103787C;
        AbstractC44148u abstractC44148u;
        AbstractC34821j abstractC34821j;
        AbstractC1147k0<?> abstractC1147k0M103908o;
        C52367s c52367sM164710a = this.f176959A;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        AbstractC60351j abstractC60351jMo103893a = AbstractC55315b0.m172118F(interfaceC34815d, abstractC34813bM103964P) ? interfaceC34815d.mo103893a() : null;
        if (abstractC60351jMo103893a != null && (c60338c0Mo103787C = abstractC34813bM103964P.mo103787C(abstractC60351jMo103893a)) != null) {
            C60338c0 c60338c0Mo103788D = abstractC34813bM103964P.mo103788D(abstractC60351jMo103893a, c60338c0Mo103787C);
            Class<? extends AbstractC1147k0<?>> clsM188303c = c60338c0Mo103788D.m188303c();
            InterfaceC1155o0 interfaceC1155o0M103909p = abstractC34818g.m103909p(abstractC60351jMo103893a, c60338c0Mo103788D);
            if (clsM188303c == AbstractC1153n0.class) {
                C34834w c34834wM188304d = c60338c0Mo103788D.m188304d();
                AbstractC44148u abstractC44148uM138779R0 = m138779R0(c34834wM188304d);
                if (abstractC44148uM138779R0 == null) {
                    return (AbstractC34822k) abstractC34818g.mo103769q(this.f176960h, String.format("Invalid Object Id definition for %s: cannot find property with name %s", C1263h.m3877X(handledType()), C1263h.m3874U(c34834wM188304d)));
                }
                AbstractC34821j type = abstractC44148uM138779R0.getType();
                abstractC44148u = abstractC44148uM138779R0;
                abstractC1147k0M103908o = new C52371w(c60338c0Mo103788D.m188306f());
                abstractC34821j = type;
            } else {
                abstractC44148u = null;
                abstractC34821j = abstractC34818g.mo103763m().m276595M(abstractC34818g.m103938C(clsM188303c), AbstractC1147k0.class)[0];
                abstractC1147k0M103908o = abstractC34818g.m103908o(abstractC60351jMo103893a, c60338c0Mo103788D);
            }
            c52367sM164710a = C52367s.m164710a(abstractC34821j, c60338c0Mo103788D.m188304d(), abstractC1147k0M103908o, abstractC34818g.m103960N(abstractC34821j), abstractC44148u, interfaceC1155o0M103909p);
        }
        AbstractC44131d abstractC44131dMo138743c1 = (c52367sM164710a == null || c52367sM164710a == this.f176959A) ? this : mo138743c1(c52367sM164710a);
        if (abstractC60351jMo103893a != null) {
            abstractC44131dMo138743c1 = m138798z0(abstractC34818g, abstractC34813bM103964P, abstractC44131dMo138743c1, abstractC60351jMo103893a);
        }
        InterfaceC1146k.d dVarM172163k0 = m172163k0(abstractC34818g, interfaceC34815d, handledType());
        if (dVarM172163k0 != null) {
            cVarM3661i = dVarM172163k0.m3666o() ? dVarM172163k0.m3661i() : null;
            Boolean boolM3657e = dVarM172163k0.m3657e(InterfaceC1146k.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
            if (boolM3657e != null && (c52348cM164622E = (c52348c = this.f176968p).m164622E(boolM3657e.booleanValue())) != c52348c) {
                abstractC44131dMo138743c1 = abstractC44131dMo138743c1.mo138740Z0(c52348cM164622E);
            }
        }
        if (cVarM3661i == null) {
            cVarM3661i = this.f176961i;
        }
        return cVarM3661i == InterfaceC1146k.c.ARRAY ? abstractC44131dMo138743c1.mo138738G0() : abstractC44131dMo138743c1;
    }

    /* renamed from: a1 */
    public abstract AbstractC44131d mo138741a1(Set<String> set, Set<String> set2);

    @Override // lj3.InterfaceC44146s
    /* renamed from: b */
    public void mo138787b(AbstractC34818g abstractC34818g) throws SecurityException, JsonMappingException {
        AbstractC44148u[] abstractC44148uArrMo138957F;
        AbstractC34822k<Object> abstractC34822kMo138946w;
        AbstractC34822k<Object> abstractC34822kUnwrappingDeserializer;
        boolean z14 = false;
        C52355g.a aVarM164672d = null;
        if (this.f176962j.mo138965g()) {
            abstractC44148uArrMo138957F = this.f176962j.mo138957F(abstractC34818g.mo103761l());
            if (this.f176971s != null || this.f176972t != null) {
                int length = abstractC44148uArrMo138957F.length;
                for (int i14 = 0; i14 < length; i14++) {
                    if (C1268m.m3962c(abstractC44148uArrMo138957F[i14].getName(), this.f176971s, this.f176972t)) {
                        abstractC44148uArrMo138957F[i14].mo138861D();
                    }
                }
            }
        } else {
            abstractC44148uArrMo138957F = null;
        }
        Iterator<AbstractC44148u> it = this.f176968p.iterator();
        while (it.hasNext()) {
            AbstractC44148u next = it.next();
            if (!next.mo138948y()) {
                AbstractC34822k<Object> abstractC34822kM138778Q0 = m138778Q0(abstractC34818g, next);
                if (abstractC34822kM138778Q0 == null) {
                    abstractC34822kM138778Q0 = abstractC34818g.m103956L(next.getType());
                }
                m138765B0(this.f176968p, abstractC44148uArrMo138957F, next, next.mo138866N(abstractC34822kM138778Q0));
            }
        }
        Iterator<AbstractC44148u> it4 = this.f176968p.iterator();
        C52351d0 c52351d0 = null;
        while (it4.hasNext()) {
            AbstractC44148u next2 = it4.next();
            AbstractC44148u abstractC44148uM138767D0 = m138767D0(abstractC34818g, next2.mo138866N(abstractC34818g.m103986e0(next2.mo138946w(), next2, next2.getType())));
            if (!(abstractC44148uM138767D0 instanceof C52361m)) {
                abstractC44148uM138767D0 = m138769F0(abstractC34818g, abstractC44148uM138767D0);
            }
            AbstractC1272q abstractC1272qM138796x0 = m138796x0(abstractC34818g, abstractC44148uM138767D0);
            if (abstractC1272qM138796x0 == null || (abstractC34822kUnwrappingDeserializer = (abstractC34822kMo138946w = abstractC44148uM138767D0.mo138946w()).unwrappingDeserializer(abstractC1272qM138796x0)) == abstractC34822kMo138946w || abstractC34822kUnwrappingDeserializer == null) {
                AbstractC44148u abstractC44148uM138766C0 = m138766C0(abstractC34818g, m138768E0(abstractC34818g, abstractC44148uM138767D0, abstractC44148uM138767D0.getMetadata()));
                if (abstractC44148uM138766C0 != next2) {
                    m138765B0(this.f176968p, abstractC44148uArrMo138957F, next2, abstractC44148uM138766C0);
                }
                if (abstractC44148uM138766C0.mo138949z()) {
                    AbstractC68909e abstractC68909eMo138947x = abstractC44148uM138766C0.mo138947x();
                    if (abstractC68909eMo138947x.mo215302l() == InterfaceC1135e0.a.EXTERNAL_PROPERTY) {
                        if (aVarM164672d == null) {
                            aVarM164672d = C52355g.m164672d(this.f176960h);
                        }
                        aVarM164672d.m164682b(abstractC44148uM138766C0, abstractC68909eMo138947x);
                        this.f176968p.m164619B(abstractC44148uM138766C0);
                    }
                }
            } else {
                AbstractC44148u abstractC44148uMo138866N = abstractC44148uM138767D0.mo138866N(abstractC34822kUnwrappingDeserializer);
                if (c52351d0 == null) {
                    c52351d0 = new C52351d0();
                }
                c52351d0.m164648a(abstractC44148uMo138866N);
                this.f176968p.m164619B(abstractC44148uMo138866N);
            }
        }
        C44147t c44147t = this.f176970r;
        if (c44147t != null && !c44147t.m138927h()) {
            C44147t c44147t2 = this.f176970r;
            this.f176970r = c44147t2.m138929j(m172160i0(abstractC34818g, c44147t2.m138926g(), this.f176970r.m138925f()));
        }
        if (this.f176962j.mo138969l()) {
            AbstractC34821j abstractC34821jMo138956E = this.f176962j.mo138956E(abstractC34818g.mo103761l());
            if (abstractC34821jMo138956E == null) {
                AbstractC34821j abstractC34821j = this.f176960h;
                abstractC34818g.mo103769q(abstractC34821j, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", C1263h.m3860G(abstractC34821j), C1263h.m3894h(this.f176962j)));
            }
            this.f176963k = m138795w0(abstractC34818g, abstractC34821jMo138956E, this.f176962j.mo138955D());
        }
        if (this.f176962j.mo138967i()) {
            AbstractC34821j abstractC34821jMo138953B = this.f176962j.mo138953B(abstractC34818g.mo103761l());
            if (abstractC34821jMo138953B == null) {
                AbstractC34821j abstractC34821j2 = this.f176960h;
                abstractC34818g.mo103769q(abstractC34821j2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", C1263h.m3860G(abstractC34821j2), C1263h.m3894h(this.f176962j)));
            }
            this.f176964l = m138795w0(abstractC34818g, abstractC34821jMo138953B, this.f176962j.mo138952A());
        }
        if (abstractC44148uArrMo138957F != null) {
            this.f176965m = C52370v.m164716b(abstractC34818g, this.f176962j, abstractC44148uArrMo138957F, this.f176968p);
        }
        if (aVarM164672d != null) {
            this.f176978z = aVarM164672d.m164683c(this.f176968p);
            this.f176966n = true;
        }
        this.f176977y = c52351d0;
        if (c52351d0 != null) {
            this.f176966n = true;
        }
        if (this.f176967o && !this.f176966n) {
            z14 = true;
        }
        this.f176967o = z14;
    }

    /* renamed from: b1 */
    public abstract AbstractC44131d mo138742b1(boolean z14);

    /* renamed from: c1 */
    public abstract AbstractC44131d mo138743c1(C52367s c52367s);

    /* renamed from: d1 */
    public void m138788d1(Throwable th4, Object obj, String str, AbstractC34818g abstractC34818g) throws IOException {
        throw JsonMappingException.m49481t(m138786Y0(th4, abstractC34818g), obj, str);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        Object objMo4127l0;
        if (this.f176959A != null) {
            if (abstractC6657h.mo4118c() && (objMo4127l0 = abstractC6657h.mo4127l0()) != null) {
                return m138764A0(abstractC6657h, abstractC34818g, abstractC68909e.mo215296e(abstractC6657h, abstractC34818g), objMo4127l0);
            }
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g != null) {
                if (enumC6659jMo28929g.m28961m()) {
                    return m138774M0(abstractC6657h, abstractC34818g);
                }
                if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
                    enumC6659jMo28929g = abstractC6657h.mo4128l1();
                }
                if (enumC6659jMo28929g == EnumC6659j.FIELD_NAME && this.f176959A.m164714e() && this.f176959A.m164713d(abstractC6657h.mo4122f(), abstractC6657h)) {
                    return m138774M0(abstractC6657h, abstractC34818g);
                }
            }
        }
        return abstractC68909e.mo215296e(abstractC6657h, abstractC34818g);
    }

    /* renamed from: e1 */
    public Object m138789e1(Throwable th4, AbstractC34818g abstractC34818g) throws IOException {
        while ((th4 instanceof InvocationTargetException) && th4.getCause() != null) {
            th4 = th4.getCause();
        }
        C1263h.m3895h0(th4);
        if (th4 instanceof IOException) {
            throw ((IOException) th4);
        }
        if (abstractC34818g == null) {
            throw new IllegalArgumentException(th4.getMessage(), th4);
        }
        if (!abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS)) {
            C1263h.m3899j0(th4);
        }
        return abstractC34818g.m103983b0(this.f176960h.m104054r(), null, th4);
    }

    @Override // ij3.AbstractC34822k
    public AbstractC44148u findBackReference(String str) {
        Map<String, AbstractC44148u> map = this.f176975w;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.DYNAMIC;
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        try {
            return this.f176962j.mo138982y(abstractC34818g);
        } catch (IOException e14) {
            return C1263h.m3893g0(abstractC34818g, e14);
        }
    }

    @Override // ij3.AbstractC34822k
    public Collection<Object> getKnownPropertyNames() {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC44148u> it = this.f176968p.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        return arrayList;
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getNullAccessPattern() {
        return EnumC1254a.ALWAYS_NULL;
    }

    @Override // ij3.AbstractC34822k
    public C52367s getObjectIdReader() {
        return this.f176959A;
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Class<?> handledType() {
        return this.f176960h.m104054r();
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.POJO;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f176962j;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: n0 */
    public AbstractC34821j mo138791n0() {
        return this.f176960h;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: q0 */
    public void mo138792q0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, String str) throws IOException {
        if (this.f176973u) {
            abstractC6657h.mo28945u1();
            return;
        }
        if (C1268m.m3962c(str, this.f176971s, this.f176972t)) {
            m138781T0(abstractC6657h, abstractC34818g, obj, str);
        }
        super.mo138792q0(abstractC6657h, abstractC34818g, obj, str);
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.TRUE;
    }

    /* renamed from: t0 */
    public Object m138793t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, AbstractC34822k<Object> abstractC34822k) throws IOException {
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        if (obj instanceof String) {
            c1280yM104011y.mo4094s1((String) obj);
        } else if (obj instanceof Long) {
            c1280yM104011y.mo4057L0(((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            c1280yM104011y.mo4055K0(((Integer) obj).intValue());
        } else {
            c1280yM104011y.writeObject(obj);
        }
        AbstractC6657h abstractC6657hM4054J1 = c1280yM104011y.m4054J1();
        abstractC6657hM4054J1.mo4128l1();
        return abstractC34822k.deserialize(abstractC6657hM4054J1, abstractC34818g);
    }

    /* renamed from: u0 */
    public final AbstractC34822k<Object> m138794u0() {
        AbstractC34822k<Object> abstractC34822k = this.f176963k;
        return abstractC34822k == null ? this.f176964l : abstractC34822k;
    }

    @Override // ij3.AbstractC34822k
    public abstract AbstractC34822k<Object> unwrappingDeserializer(AbstractC1272q abstractC1272q);

    /* renamed from: v0 */
    public abstract Object mo138761v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: w0 */
    public final AbstractC34822k<Object> m138795w0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC60357o abstractC60357o) throws JsonMappingException {
        InterfaceC34815d.b bVar = new InterfaceC34815d.b(f176958B, abstractC34821j, null, abstractC60357o, C34833v.f132495l);
        AbstractC68909e abstractC68909eM103919h0 = (AbstractC68909e) abstractC34821j.m104057u();
        if (abstractC68909eM103919h0 == null) {
            abstractC68909eM103919h0 = abstractC34818g.mo103761l().m103919h0(abstractC34821j);
        }
        AbstractC34822k<?> abstractC34822k = (AbstractC34822k) abstractC34821j.m104058v();
        AbstractC34822k<?> abstractC34822kM172160i0 = abstractC34822k == null ? m172160i0(abstractC34818g, abstractC34821j, bVar) : abstractC34818g.m103987f0(abstractC34822k, bVar, abstractC34821j);
        return abstractC68909eM103919h0 != null ? new C52347b0(abstractC68909eM103919h0.mo215298g(bVar), abstractC34822kM172160i0) : abstractC34822kM172160i0;
    }

    /* renamed from: x0 */
    public AbstractC1272q m138796x0(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws JsonMappingException {
        AbstractC1272q abstractC1272qMo103820e0;
        AbstractC60351j abstractC60351jMo103893a = abstractC44148u.mo103893a();
        if (abstractC60351jMo103893a == null || (abstractC1272qMo103820e0 = abstractC34818g.m103964P().mo103820e0(abstractC60351jMo103893a)) == null) {
            return null;
        }
        if (abstractC44148u instanceof C44138k) {
            abstractC34818g.mo103769q(mo138791n0(), String.format("Cannot define Creator property \"%s\" as `@JsonUnwrapped`: combination not yet supported", abstractC44148u.getName()));
        }
        return abstractC1272qMo103820e0;
    }

    /* renamed from: y0 */
    public AbstractC34822k<Object> m138797y0(AbstractC34818g abstractC34818g, Object obj, C1280y c1280y) throws IOException {
        AbstractC34822k<Object> abstractC34822k;
        synchronized (this) {
            HashMap<C87915b, AbstractC34822k<Object>> map = this.f176976x;
            abstractC34822k = map == null ? null : map.get(new C87915b(obj.getClass()));
        }
        if (abstractC34822k != null) {
            return abstractC34822k;
        }
        AbstractC34822k<Object> abstractC34822kM103960N = abstractC34818g.m103960N(abstractC34818g.m103938C(obj.getClass()));
        if (abstractC34822kM103960N == null) {
            return abstractC34822kM103960N;
        }
        synchronized (this) {
            try {
                if (this.f176976x == null) {
                    this.f176976x = new HashMap<>();
                }
                this.f176976x.put(new C87915b(obj.getClass()), abstractC34822kM103960N);
            } finally {
            }
        }
        return abstractC34822kM103960N;
    }

    /* renamed from: z0 */
    public AbstractC44131d m138798z0(AbstractC34818g abstractC34818g, AbstractC34813b abstractC34813b, AbstractC44131d abstractC44131d, AbstractC60351j abstractC60351j) throws JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        InterfaceC1156p.a aVarMo103796L = abstractC34813b.mo103796L(c34817fMo103761l, abstractC60351j);
        if (aVarMo103796L.m3692j() && !this.f176973u) {
            abstractC44131d = abstractC44131d.mo138742b1(true);
        }
        Set<String> setM3690g = aVarMo103796L.m3690g();
        Set<String> set = abstractC44131d.f176971s;
        if (setM3690g.isEmpty()) {
            setM3690g = set;
        } else if (set != null && !set.isEmpty()) {
            HashSet hashSet = new HashSet(set);
            hashSet.addAll(setM3690g);
            setM3690g = hashSet;
        }
        Set<String> set2 = abstractC44131d.f176972t;
        Set<String> setM3961b = C1268m.m3961b(set2, abstractC34813b.mo103799O(c34817fMo103761l, abstractC60351j).m3714e());
        return (setM3690g == set && setM3961b == set2) ? abstractC44131d : abstractC44131d.mo138741a1(setM3690g, setM3961b);
    }

    public AbstractC44131d(AbstractC44131d abstractC44131d) {
        this(abstractC44131d, abstractC44131d.f176973u);
    }

    public AbstractC44131d(AbstractC44131d abstractC44131d, boolean z14) {
        super(abstractC44131d.f176960h);
        this.f176960h = abstractC44131d.f176960h;
        this.f176962j = abstractC44131d.f176962j;
        this.f176963k = abstractC44131d.f176963k;
        this.f176964l = abstractC44131d.f176964l;
        this.f176965m = abstractC44131d.f176965m;
        this.f176968p = abstractC44131d.f176968p;
        this.f176975w = abstractC44131d.f176975w;
        this.f176971s = abstractC44131d.f176971s;
        this.f176973u = z14;
        this.f176972t = abstractC44131d.f176972t;
        this.f176970r = abstractC44131d.f176970r;
        this.f176969q = abstractC44131d.f176969q;
        this.f176959A = abstractC44131d.f176959A;
        this.f176966n = abstractC44131d.f176966n;
        this.f176977y = abstractC44131d.f176977y;
        this.f176974v = abstractC44131d.f176974v;
        this.f176961i = abstractC44131d.f176961i;
        this.f176967o = abstractC44131d.f176967o;
    }

    public AbstractC44131d(AbstractC44131d abstractC44131d, AbstractC1272q abstractC1272q) {
        super(abstractC44131d.f176960h);
        this.f176960h = abstractC44131d.f176960h;
        this.f176962j = abstractC44131d.f176962j;
        this.f176963k = abstractC44131d.f176963k;
        this.f176964l = abstractC44131d.f176964l;
        this.f176965m = abstractC44131d.f176965m;
        this.f176975w = abstractC44131d.f176975w;
        this.f176971s = abstractC44131d.f176971s;
        this.f176973u = abstractC1272q != null || abstractC44131d.f176973u;
        this.f176972t = abstractC44131d.f176972t;
        this.f176970r = abstractC44131d.f176970r;
        this.f176969q = abstractC44131d.f176969q;
        this.f176959A = abstractC44131d.f176959A;
        this.f176966n = abstractC44131d.f176966n;
        C52351d0 c52351d0M164650c = abstractC44131d.f176977y;
        if (abstractC1272q != null) {
            c52351d0M164650c = c52351d0M164650c != null ? c52351d0M164650c.m164650c(abstractC1272q) : c52351d0M164650c;
            this.f176968p = abstractC44131d.f176968p.m164620C(abstractC1272q);
        } else {
            this.f176968p = abstractC44131d.f176968p;
        }
        this.f176977y = c52351d0M164650c;
        this.f176974v = abstractC44131d.f176974v;
        this.f176961i = abstractC44131d.f176961i;
        this.f176967o = false;
    }

    public AbstractC44131d(AbstractC44131d abstractC44131d, C52367s c52367s) {
        super(abstractC44131d.f176960h);
        this.f176960h = abstractC44131d.f176960h;
        this.f176962j = abstractC44131d.f176962j;
        this.f176963k = abstractC44131d.f176963k;
        this.f176964l = abstractC44131d.f176964l;
        this.f176965m = abstractC44131d.f176965m;
        this.f176975w = abstractC44131d.f176975w;
        this.f176971s = abstractC44131d.f176971s;
        this.f176973u = abstractC44131d.f176973u;
        this.f176972t = abstractC44131d.f176972t;
        this.f176970r = abstractC44131d.f176970r;
        this.f176969q = abstractC44131d.f176969q;
        this.f176966n = abstractC44131d.f176966n;
        this.f176977y = abstractC44131d.f176977y;
        this.f176974v = abstractC44131d.f176974v;
        this.f176961i = abstractC44131d.f176961i;
        this.f176959A = c52367s;
        if (c52367s == null) {
            this.f176968p = abstractC44131d.f176968p;
            this.f176967o = abstractC44131d.f176967o;
        } else {
            this.f176968p = abstractC44131d.f176968p.m164623F(new C52369u(c52367s, C34833v.f132494k));
            this.f176967o = false;
        }
    }

    public AbstractC44131d(AbstractC44131d abstractC44131d, Set<String> set, Set<String> set2) {
        super(abstractC44131d.f176960h);
        this.f176960h = abstractC44131d.f176960h;
        this.f176962j = abstractC44131d.f176962j;
        this.f176963k = abstractC44131d.f176963k;
        this.f176964l = abstractC44131d.f176964l;
        this.f176965m = abstractC44131d.f176965m;
        this.f176975w = abstractC44131d.f176975w;
        this.f176971s = set;
        this.f176973u = abstractC44131d.f176973u;
        this.f176972t = set2;
        this.f176970r = abstractC44131d.f176970r;
        this.f176969q = abstractC44131d.f176969q;
        this.f176966n = abstractC44131d.f176966n;
        this.f176977y = abstractC44131d.f176977y;
        this.f176974v = abstractC44131d.f176974v;
        this.f176961i = abstractC44131d.f176961i;
        this.f176967o = abstractC44131d.f176967o;
        this.f176959A = abstractC44131d.f176959A;
        this.f176968p = abstractC44131d.f176968p.m164624G(set, set2);
    }

    public AbstractC44131d(AbstractC44131d abstractC44131d, C52348c c52348c) {
        super(abstractC44131d.f176960h);
        this.f176960h = abstractC44131d.f176960h;
        this.f176962j = abstractC44131d.f176962j;
        this.f176963k = abstractC44131d.f176963k;
        this.f176964l = abstractC44131d.f176964l;
        this.f176965m = abstractC44131d.f176965m;
        this.f176968p = c52348c;
        this.f176975w = abstractC44131d.f176975w;
        this.f176971s = abstractC44131d.f176971s;
        this.f176973u = abstractC44131d.f176973u;
        this.f176972t = abstractC44131d.f176972t;
        this.f176970r = abstractC44131d.f176970r;
        this.f176969q = abstractC44131d.f176969q;
        this.f176959A = abstractC44131d.f176959A;
        this.f176966n = abstractC44131d.f176966n;
        this.f176977y = abstractC44131d.f176977y;
        this.f176974v = abstractC44131d.f176974v;
        this.f176961i = abstractC44131d.f176961i;
        this.f176967o = abstractC44131d.f176967o;
    }
}
