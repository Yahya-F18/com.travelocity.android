package zj3;

import ak3.C1263h;
import ak3.C1269n;
import ak3.InterfaceC1271p;
import com.fasterxml.jackson.core.type.AbstractC18755b;
import ij3.AbstractC34821j;
import ij3.AbstractC34823l;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: TypeFactory.java */
/* renamed from: zj3.o */
/* loaded from: classes10.dex */
public class C87928o implements Serializable {

    /* renamed from: A */
    public static final C87925l f363920A;

    /* renamed from: B */
    public static final C87925l f363921B;

    /* renamed from: h */
    public static final AbstractC34821j[] f363922h = new AbstractC34821j[0];

    /* renamed from: i */
    public static final C87928o f363923i = new C87928o();

    /* renamed from: j */
    public static final C87927n f363924j = C87927n.m276570i();

    /* renamed from: k */
    public static final Class<?> f363925k = String.class;

    /* renamed from: l */
    public static final Class<?> f363926l = Object.class;

    /* renamed from: m */
    public static final Class<?> f363927m = Comparable.class;

    /* renamed from: n */
    public static final Class<?> f363928n = Class.class;

    /* renamed from: o */
    public static final Class<?> f363929o = Enum.class;

    /* renamed from: p */
    public static final Class<?> f363930p = AbstractC34823l.class;

    /* renamed from: q */
    public static final Class<?> f363931q;

    /* renamed from: r */
    public static final Class<?> f363932r;

    /* renamed from: s */
    public static final Class<?> f363933s;
    private static final long serialVersionUID = 1;

    /* renamed from: t */
    public static final C87925l f363934t;

    /* renamed from: u */
    public static final C87925l f363935u;

    /* renamed from: v */
    public static final C87925l f363936v;

    /* renamed from: w */
    public static final C87925l f363937w;

    /* renamed from: x */
    public static final C87925l f363938x;

    /* renamed from: y */
    public static final C87925l f363939y;

    /* renamed from: z */
    public static final C87925l f363940z;

    /* renamed from: d */
    public final InterfaceC1271p<Object, AbstractC34821j> f363941d;

    /* renamed from: e */
    public final AbstractC87929p[] f363942e;

    /* renamed from: f */
    public final C87930q f363943f;

    /* renamed from: g */
    public final ClassLoader f363944g;

    static {
        Class<?> cls = Boolean.TYPE;
        f363931q = cls;
        Class<?> cls2 = Integer.TYPE;
        f363932r = cls2;
        Class<?> cls3 = Long.TYPE;
        f363933s = cls3;
        f363934t = new C87925l(cls);
        f363935u = new C87925l(cls2);
        f363936v = new C87925l(cls3);
        f363937w = new C87925l(String.class);
        f363938x = new C87925l(Object.class);
        f363939y = new C87925l(Comparable.class);
        f363940z = new C87925l(Enum.class);
        f363920A = new C87925l(Class.class);
        f363921B = new C87925l(AbstractC34823l.class);
    }

    public C87928o() {
        this(null);
    }

    /* renamed from: K */
    public static C87928o m276582K() {
        return f363923i;
    }

    /* renamed from: Q */
    public static AbstractC34821j m276583Q() {
        return m276582K().m276619v();
    }

    /* renamed from: A */
    public C87918e m276584A(Class<? extends Collection> cls, Class<?> cls2) {
        return m276623z(cls, m276607i(null, cls2, f363924j));
    }

    /* renamed from: B */
    public AbstractC34821j m276585B(String str) throws IllegalArgumentException {
        return this.f363943f.m276626c(str);
    }

    /* renamed from: C */
    public AbstractC34821j m276586C(AbstractC34821j abstractC34821j, Class<?> cls) {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (clsM104054r == cls) {
            return abstractC34821j;
        }
        AbstractC34821j abstractC34821jMo104046g = abstractC34821j.mo104046g(cls);
        if (abstractC34821jMo104046g != null) {
            return abstractC34821jMo104046g;
        }
        if (cls.isAssignableFrom(clsM104054r)) {
            throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", cls.getName(), abstractC34821j));
        }
        throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", cls.getName(), abstractC34821j));
    }

    /* renamed from: D */
    public C87921h m276587D(Class<? extends Map> cls, AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) {
        C87927n c87927nM276569h = C87927n.m276569h(cls, new AbstractC34821j[]{abstractC34821j, abstractC34821j2});
        C87921h c87921h = (C87921h) m276607i(null, cls, c87927nM276569h);
        if (c87927nM276569h.m276576o()) {
            AbstractC34821j abstractC34821jMo104046g = c87921h.mo104046g(Map.class);
            AbstractC34821j abstractC34821jMo104053q = abstractC34821jMo104046g.mo104053q();
            if (!abstractC34821jMo104053q.equals(abstractC34821j)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", C1263h.m3877X(cls), abstractC34821j, abstractC34821jMo104053q));
            }
            AbstractC34821j abstractC34821jMo104048i = abstractC34821jMo104046g.mo104048i();
            if (!abstractC34821jMo104048i.equals(abstractC34821j2)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", C1263h.m3877X(cls), abstractC34821j2, abstractC34821jMo104048i));
            }
        }
        return c87921h;
    }

    /* renamed from: E */
    public C87921h m276588E(Class<? extends Map> cls, Class<?> cls2, Class<?> cls3) {
        AbstractC34821j abstractC34821jM276607i;
        AbstractC34821j abstractC34821jM276607i2;
        if (cls == Properties.class) {
            abstractC34821jM276607i = f363937w;
            abstractC34821jM276607i2 = abstractC34821jM276607i;
        } else {
            C87927n c87927n = f363924j;
            abstractC34821jM276607i = m276607i(null, cls2, c87927n);
            abstractC34821jM276607i2 = m276607i(null, cls3, c87927n);
        }
        return m276587D(cls, abstractC34821jM276607i, abstractC34821jM276607i2);
    }

    /* renamed from: F */
    public AbstractC34821j m276589F(Class<?> cls, C87927n c87927n) {
        return m276599a(cls, m276607i(null, cls, c87927n));
    }

    /* renamed from: G */
    public AbstractC34821j m276590G(AbstractC34821j abstractC34821j, Class<?> cls) throws IllegalArgumentException {
        return m276591H(abstractC34821j, cls, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0060, code lost:
    
        if (r0 == java.util.EnumSet.class) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34821j m276591H(ij3.AbstractC34821j r4, java.lang.Class<?> r5, boolean r6) throws java.lang.IllegalArgumentException {
        /*
            r3 = this;
            java.lang.Class r0 = r4.m104054r()
            if (r0 != r5) goto L7
            goto L62
        L7:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r2 = 0
            if (r0 != r1) goto L14
            zj3.n r6 = zj3.C87928o.f363924j
            ij3.j r3 = r3.m276607i(r2, r5, r6)
            goto L97
        L14:
            boolean r1 = r0.isAssignableFrom(r5)
            if (r1 == 0) goto L9c
            boolean r1 = r4.mo104022E()
            if (r1 == 0) goto L70
            boolean r1 = r4.mo104028K()
            if (r1 == 0) goto L47
            java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
            if (r5 == r0) goto L36
            java.lang.Class<java.util.LinkedHashMap> r0 = java.util.LinkedHashMap.class
            if (r5 == r0) goto L36
            java.lang.Class<java.util.EnumMap> r0 = java.util.EnumMap.class
            if (r5 == r0) goto L36
            java.lang.Class<java.util.TreeMap> r0 = java.util.TreeMap.class
            if (r5 != r0) goto L70
        L36:
            ij3.j r6 = r4.mo104053q()
            ij3.j r0 = r4.mo104048i()
            zj3.n r6 = zj3.C87927n.m276564c(r5, r6, r0)
            ij3.j r3 = r3.m276607i(r2, r5, r6)
            goto L97
        L47:
            boolean r1 = r4.mo104020C()
            if (r1 == 0) goto L70
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            if (r5 == r1) goto L63
            java.lang.Class<java.util.LinkedList> r1 = java.util.LinkedList.class
            if (r5 == r1) goto L63
            java.lang.Class<java.util.HashSet> r1 = java.util.HashSet.class
            if (r5 == r1) goto L63
            java.lang.Class<java.util.TreeSet> r1 = java.util.TreeSet.class
            if (r5 != r1) goto L5e
            goto L63
        L5e:
            java.lang.Class<java.util.EnumSet> r1 = java.util.EnumSet.class
            if (r0 != r1) goto L70
        L62:
            return r4
        L63:
            ij3.j r6 = r4.mo104048i()
            zj3.n r6 = zj3.C87927n.m276563b(r5, r6)
            ij3.j r3 = r3.m276607i(r2, r5, r6)
            goto L97
        L70:
            zj3.n r0 = r4.mo104047h()
            boolean r0 = r0.m276576o()
            if (r0 == 0) goto L81
            zj3.n r6 = zj3.C87928o.f363924j
            ij3.j r3 = r3.m276607i(r2, r5, r6)
            goto L97
        L81:
            java.lang.reflect.TypeVariable[] r0 = r5.getTypeParameters()
            int r0 = r0.length
            if (r0 != 0) goto L8f
            zj3.n r6 = zj3.C87928o.f363924j
            ij3.j r3 = r3.m276607i(r2, r5, r6)
            goto L97
        L8f:
            zj3.n r6 = r3.m276600b(r4, r0, r5, r6)
            ij3.j r3 = r3.m276607i(r2, r5, r6)
        L97:
            ij3.j r3 = r3.mo104039V(r4)
            return r3
        L9c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = ak3.C1263h.m3877X(r5)
            java.lang.String r4 = ak3.C1263h.m3860G(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "Class %s not subtype of %s"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: zj3.C87928o.m276591H(ij3.j, java.lang.Class, boolean):ij3.j");
    }

    /* renamed from: I */
    public AbstractC34821j m276592I(AbstractC18755b<?> abstractC18755b) {
        return m276605g(null, abstractC18755b.getType(), f363924j);
    }

    /* renamed from: J */
    public AbstractC34821j m276593J(Type type) {
        return m276605g(null, type, f363924j);
    }

    /* renamed from: L */
    public Class<?> m276594L(String str) throws ClassNotFoundException {
        Throwable thM3859F;
        Class<?> clsM276603e;
        if (str.indexOf(46) < 0 && (clsM276603e = m276603e(str)) != null) {
            return clsM276603e;
        }
        ClassLoader classLoaderM276596N = m276596N();
        if (classLoaderM276596N == null) {
            classLoaderM276596N = Thread.currentThread().getContextClassLoader();
        }
        if (classLoaderM276596N != null) {
            try {
                return m276622y(str, true, classLoaderM276596N);
            } catch (Exception e14) {
                thM3859F = C1263h.m3859F(e14);
            }
        } else {
            thM3859F = null;
        }
        try {
            return this.m276621x(str);
        } catch (Exception e15) {
            if (thM3859F == null) {
                thM3859F = C1263h.m3859F(e15);
            }
            C1263h.m3899j0(thM3859F);
            throw new ClassNotFoundException(thM3859F.getMessage(), thM3859F);
        }
    }

    /* renamed from: M */
    public AbstractC34821j[] m276595M(AbstractC34821j abstractC34821j, Class<?> cls) {
        AbstractC34821j abstractC34821jMo104046g = abstractC34821j.mo104046g(cls);
        return abstractC34821jMo104046g == null ? f363922h : abstractC34821jMo104046g.mo104047h().m276578q();
    }

    /* renamed from: N */
    public ClassLoader m276596N() {
        return this.f363944g;
    }

    /* renamed from: O */
    public AbstractC34821j m276597O(Type type, C87927n c87927n) {
        return m276605g(null, type, c87927n);
    }

    @Deprecated
    /* renamed from: P */
    public AbstractC34821j m276598P(Class<?> cls) {
        return m276602d(cls, f363924j, null, null);
    }

    /* renamed from: a */
    public AbstractC34821j m276599a(Type type, AbstractC34821j abstractC34821j) {
        if (this.f363942e == null) {
            return abstractC34821j;
        }
        abstractC34821j.mo104047h();
        AbstractC87929p[] abstractC87929pArr = this.f363942e;
        if (abstractC87929pArr.length <= 0) {
            return abstractC34821j;
        }
        AbstractC87929p abstractC87929p = abstractC87929pArr[0];
        throw null;
    }

    /* renamed from: b */
    public final C87927n m276600b(AbstractC34821j abstractC34821j, int i14, Class<?> cls, boolean z14) throws IllegalArgumentException {
        C87922i[] c87922iArr = new C87922i[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            c87922iArr[i15] = new C87922i(i15);
        }
        AbstractC34821j abstractC34821jMo104046g = m276607i(null, cls, C87927n.m276566e(cls, c87922iArr)).mo104046g(abstractC34821j.m104054r());
        if (abstractC34821jMo104046g == null) {
            throw new IllegalArgumentException(String.format("Internal error: unable to locate supertype (%s) from resolved subtype %s", abstractC34821j.m104054r().getName(), cls.getName()));
        }
        String strM276618u = m276618u(abstractC34821j, abstractC34821jMo104046g);
        if (strM276618u == null || z14) {
            AbstractC34821j[] abstractC34821jArr = new AbstractC34821j[i14];
            for (int i16 = 0; i16 < i14; i16++) {
                AbstractC34821j abstractC34821jM276546d0 = c87922iArr[i16].m276546d0();
                if (abstractC34821jM276546d0 == null) {
                    abstractC34821jM276546d0 = m276583Q();
                }
                abstractC34821jArr[i16] = abstractC34821jM276546d0;
            }
            return C87927n.m276566e(cls, abstractC34821jArr);
        }
        throw new IllegalArgumentException("Failed to specialize base type " + abstractC34821j.mo49470c() + " as " + cls.getName() + ", problem: " + strM276618u);
    }

    /* renamed from: c */
    public final AbstractC34821j m276601c(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        AbstractC34821j abstractC34821jM276619v;
        List<AbstractC34821j> listM276574m = c87927n.m276574m();
        if (listM276574m.isEmpty()) {
            abstractC34821jM276619v = m276619v();
        } else {
            if (listM276574m.size() != 1) {
                throw new IllegalArgumentException("Strange Collection type " + cls.getName() + ": cannot determine type parameters");
            }
            abstractC34821jM276619v = listM276574m.get(0);
        }
        return C87918e.m276524h0(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821jM276619v);
    }

    /* renamed from: d */
    public AbstractC34821j m276602d(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        AbstractC34821j abstractC34821jM276604f;
        return (!c87927n.m276576o() || (abstractC34821jM276604f = m276604f(cls)) == null) ? m276614q(cls, c87927n, abstractC34821j, abstractC34821jArr) : abstractC34821jM276604f;
    }

    /* renamed from: e */
    public Class<?> m276603e(String str) {
        if ("int".equals(str)) {
            return Integer.TYPE;
        }
        if ("long".equals(str)) {
            return Long.TYPE;
        }
        if ("float".equals(str)) {
            return Float.TYPE;
        }
        if ("double".equals(str)) {
            return Double.TYPE;
        }
        if ("boolean".equals(str)) {
            return Boolean.TYPE;
        }
        if ("byte".equals(str)) {
            return Byte.TYPE;
        }
        if ("char".equals(str)) {
            return Character.TYPE;
        }
        if ("short".equals(str)) {
            return Short.TYPE;
        }
        if ("void".equals(str)) {
            return Void.TYPE;
        }
        return null;
    }

    /* renamed from: f */
    public AbstractC34821j m276604f(Class<?> cls) {
        if (cls.isPrimitive()) {
            if (cls == f363931q) {
                return f363934t;
            }
            if (cls == f363932r) {
                return f363935u;
            }
            if (cls == f363933s) {
                return f363936v;
            }
            return null;
        }
        if (cls == f363925k) {
            return f363937w;
        }
        if (cls == f363926l) {
            return f363938x;
        }
        if (cls == f363930p) {
            return f363921B;
        }
        return null;
    }

    /* renamed from: g */
    public AbstractC34821j m276605g(C87916c c87916c, Type type, C87927n c87927n) {
        AbstractC34821j abstractC34821jM276612o;
        if (type instanceof Class) {
            abstractC34821jM276612o = m276607i(c87916c, (Class) type, f363924j);
        } else if (type instanceof ParameterizedType) {
            abstractC34821jM276612o = m276608j(c87916c, (ParameterizedType) type, c87927n);
        } else {
            if (type instanceof AbstractC34821j) {
                return (AbstractC34821j) type;
            }
            if (type instanceof GenericArrayType) {
                abstractC34821jM276612o = m276606h(c87916c, (GenericArrayType) type, c87927n);
            } else if (type instanceof TypeVariable) {
                abstractC34821jM276612o = m276609l(c87916c, (TypeVariable) type, c87927n);
            } else {
                if (!(type instanceof WildcardType)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Unrecognized Type: ");
                    sb4.append(type == null ? "[null]" : type.toString());
                    throw new IllegalArgumentException(sb4.toString());
                }
                abstractC34821jM276612o = m276612o(c87916c, (WildcardType) type, c87927n);
            }
        }
        return m276599a(type, abstractC34821jM276612o);
    }

    /* renamed from: h */
    public AbstractC34821j m276606h(C87916c c87916c, GenericArrayType genericArrayType, C87927n c87927n) {
        return C87914a.m276504c0(m276605g(c87916c, genericArrayType.getGenericComponentType(), c87927n), c87927n);
    }

    /* renamed from: i */
    public AbstractC34821j m276607i(C87916c c87916c, Class<?> cls, C87927n c87927n) {
        C87916c c87916cM276515b;
        AbstractC34821j abstractC34821jM276616s;
        AbstractC34821j[] abstractC34821jArrM276617t;
        Class<?> cls2;
        C87927n c87927n2;
        C87928o c87928o;
        AbstractC34821j abstractC34821jM276610m;
        AbstractC34821j abstractC34821jM276604f = m276604f(cls);
        if (abstractC34821jM276604f != null) {
            return abstractC34821jM276604f;
        }
        Object objM276571a = (c87927n == null || c87927n.m276576o()) ? cls : c87927n.m276571a(cls);
        AbstractC34821j abstractC34821jMo104034Q = this.f363941d.get(objM276571a);
        if (abstractC34821jMo104034Q != null) {
            return abstractC34821jMo104034Q;
        }
        if (c87916c == null) {
            c87916cM276515b = new C87916c(cls);
        } else {
            C87916c c87916cM276516c = c87916c.m276516c(cls);
            if (c87916cM276516c != null) {
                C87924k c87924k = new C87924k(cls, f363924j);
                c87916cM276516c.m276514a(c87924k);
                return c87924k;
            }
            c87916cM276515b = c87916c.m276515b(cls);
        }
        C87916c c87916c2 = c87916cM276515b;
        if (cls.isArray()) {
            abstractC34821jM276610m = C87914a.m276504c0(m276605g(c87916c2, cls.getComponentType(), c87927n), c87927n);
            c87928o = this;
        } else {
            if (cls.isInterface()) {
                abstractC34821jArrM276617t = m276617t(c87916c2, cls, c87927n);
                abstractC34821jM276616s = null;
            } else {
                abstractC34821jM276616s = m276616s(c87916c2, cls, c87927n);
                abstractC34821jArrM276617t = m276617t(c87916c2, cls, c87927n);
            }
            AbstractC34821j[] abstractC34821jArr = abstractC34821jArrM276617t;
            AbstractC34821j abstractC34821j = abstractC34821jM276616s;
            if (cls == Properties.class) {
                C87925l c87925l = f363937w;
                cls2 = cls;
                c87927n2 = c87927n;
                abstractC34821jMo104034Q = C87921h.m276537j0(cls2, c87927n2, abstractC34821j, abstractC34821jArr, c87925l, c87925l);
            } else {
                cls2 = cls;
                c87927n2 = c87927n;
                if (abstractC34821j != null) {
                    abstractC34821jMo104034Q = abstractC34821j.mo104034Q(cls2, c87927n2, abstractC34821j, abstractC34821jArr);
                }
            }
            c87928o = this;
            if (abstractC34821jMo104034Q == null) {
                abstractC34821jM276610m = c87928o.m276610m(c87916c2, cls2, c87927n2, abstractC34821j, abstractC34821jArr);
                if (abstractC34821jM276610m == null && (abstractC34821jM276610m = c87928o.m276611n(c87916c2, cls2, c87927n2, abstractC34821j, abstractC34821jArr)) == null) {
                    abstractC34821jM276610m = c87928o.m276614q(cls2, c87927n2, abstractC34821j, abstractC34821jArr);
                }
            } else {
                abstractC34821jM276610m = abstractC34821jMo104034Q;
            }
        }
        c87916c2.m276517d(abstractC34821jM276610m);
        if (!abstractC34821jM276610m.mo104061y()) {
            c87928o.f363941d.putIfAbsent(objM276571a, abstractC34821jM276610m);
        }
        return abstractC34821jM276610m;
    }

    /* renamed from: j */
    public AbstractC34821j m276608j(C87916c c87916c, ParameterizedType parameterizedType, C87927n c87927n) {
        C87927n c87927nM276566e;
        Class<?> cls = (Class) parameterizedType.getRawType();
        if (cls == f363929o) {
            return f363940z;
        }
        if (cls == f363927m) {
            return f363939y;
        }
        if (cls == f363928n) {
            return f363920A;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int length = actualTypeArguments == null ? 0 : actualTypeArguments.length;
        if (length == 0) {
            c87927nM276566e = f363924j;
        } else {
            AbstractC34821j[] abstractC34821jArr = new AbstractC34821j[length];
            for (int i14 = 0; i14 < length; i14++) {
                abstractC34821jArr[i14] = m276605g(c87916c, actualTypeArguments[i14], c87927n);
            }
            c87927nM276566e = C87927n.m276566e(cls, abstractC34821jArr);
        }
        return m276607i(c87916c, cls, c87927nM276566e);
    }

    /* renamed from: l */
    public AbstractC34821j m276609l(C87916c c87916c, TypeVariable<?> typeVariable, C87927n c87927n) {
        Type[] bounds;
        String name = typeVariable.getName();
        if (c87927n == null) {
            throw new IllegalArgumentException("Null `bindings` passed (type variable \"" + name + "\")");
        }
        AbstractC34821j abstractC34821jM276572j = c87927n.m276572j(name);
        if (abstractC34821jM276572j != null) {
            return abstractC34821jM276572j;
        }
        if (c87927n.m276575n(name)) {
            return f363938x;
        }
        C87927n c87927nM276579r = c87927n.m276579r(name);
        synchronized (typeVariable) {
            bounds = typeVariable.getBounds();
        }
        return m276605g(c87916c, bounds[0], c87927nM276579r);
    }

    /* renamed from: m */
    public AbstractC34821j m276610m(C87916c c87916c, Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        if (c87927n == null) {
            c87927n = f363924j;
        }
        if (cls == Map.class) {
            return m276613p(cls, c87927n, abstractC34821j, abstractC34821jArr);
        }
        if (cls == Collection.class) {
            return m276601c(cls, c87927n, abstractC34821j, abstractC34821jArr);
        }
        if (cls == AtomicReference.class) {
            return m276615r(cls, c87927n, abstractC34821j, abstractC34821jArr);
        }
        return null;
    }

    /* renamed from: n */
    public AbstractC34821j m276611n(C87916c c87916c, Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        for (AbstractC34821j abstractC34821j2 : abstractC34821jArr) {
            AbstractC34821j abstractC34821jMo104034Q = abstractC34821j2.mo104034Q(cls, c87927n, abstractC34821j, abstractC34821jArr);
            if (abstractC34821jMo104034Q != null) {
                return abstractC34821jMo104034Q;
            }
        }
        return null;
    }

    /* renamed from: o */
    public AbstractC34821j m276612o(C87916c c87916c, WildcardType wildcardType, C87927n c87927n) {
        return m276605g(c87916c, wildcardType.getUpperBounds()[0], c87927n);
    }

    /* renamed from: p */
    public final AbstractC34821j m276613p(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        AbstractC34821j abstractC34821jM276619v;
        AbstractC34821j abstractC34821j2;
        C87927n c87927n2;
        AbstractC34821j abstractC34821j3;
        AbstractC34821j[] abstractC34821jArr2;
        AbstractC34821j abstractC34821j4;
        Class<?> cls2;
        if (cls == Properties.class) {
            abstractC34821jM276619v = f363937w;
        } else {
            List<AbstractC34821j> listM276574m = c87927n.m276574m();
            int size = listM276574m.size();
            if (size != 0) {
                if (size != 2) {
                    throw new IllegalArgumentException(String.format("Strange Map type %s with %d type parameter%s (%s), can not resolve", C1263h.m3877X(cls), Integer.valueOf(size), size == 1 ? "" : "s", c87927n));
                }
                abstractC34821j2 = listM276574m.get(0);
                c87927n2 = c87927n;
                abstractC34821j3 = abstractC34821j;
                abstractC34821jArr2 = abstractC34821jArr;
                abstractC34821j4 = listM276574m.get(1);
                cls2 = cls;
                return C87921h.m276537j0(cls2, c87927n2, abstractC34821j3, abstractC34821jArr2, abstractC34821j2, abstractC34821j4);
            }
            abstractC34821jM276619v = m276619v();
        }
        abstractC34821j2 = abstractC34821jM276619v;
        abstractC34821j4 = abstractC34821j2;
        cls2 = cls;
        c87927n2 = c87927n;
        abstractC34821j3 = abstractC34821j;
        abstractC34821jArr2 = abstractC34821jArr;
        return C87921h.m276537j0(cls2, c87927n2, abstractC34821j3, abstractC34821jArr2, abstractC34821j2, abstractC34821j4);
    }

    /* renamed from: q */
    public AbstractC34821j m276614q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return new C87925l(cls, c87927n, abstractC34821j, abstractC34821jArr);
    }

    /* renamed from: r */
    public final AbstractC34821j m276615r(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        AbstractC34821j abstractC34821jM276619v;
        List<AbstractC34821j> listM276574m = c87927n.m276574m();
        if (listM276574m.isEmpty()) {
            abstractC34821jM276619v = m276619v();
        } else {
            if (listM276574m.size() != 1) {
                throw new IllegalArgumentException("Strange Reference type " + cls.getName() + ": cannot determine type parameters");
            }
            abstractC34821jM276619v = listM276574m.get(0);
        }
        return C87923j.m276548h0(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821jM276619v);
    }

    /* renamed from: s */
    public AbstractC34821j m276616s(C87916c c87916c, Class<?> cls, C87927n c87927n) {
        Type typeM3857D = C1263h.m3857D(cls);
        if (typeM3857D == null) {
            return null;
        }
        return m276605g(c87916c, typeM3857D, c87927n);
    }

    /* renamed from: t */
    public AbstractC34821j[] m276617t(C87916c c87916c, Class<?> cls, C87927n c87927n) {
        Type[] typeArrM3856C = C1263h.m3856C(cls);
        if (typeArrM3856C == null || typeArrM3856C.length == 0) {
            return f363922h;
        }
        int length = typeArrM3856C.length;
        AbstractC34821j[] abstractC34821jArr = new AbstractC34821j[length];
        for (int i14 = 0; i14 < length; i14++) {
            abstractC34821jArr[i14] = m276605g(c87916c, typeArrM3856C[i14], c87927n);
        }
        return abstractC34821jArr;
    }

    /* renamed from: u */
    public final String m276618u(AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) throws IllegalArgumentException {
        List<AbstractC34821j> listM276574m = abstractC34821j.mo104047h().m276574m();
        List<AbstractC34821j> listM276574m2 = abstractC34821j2.mo104047h().m276574m();
        int size = listM276574m2.size();
        int size2 = listM276574m.size();
        int i14 = 0;
        while (i14 < size2) {
            AbstractC34821j abstractC34821j3 = listM276574m.get(i14);
            AbstractC34821j abstractC34821jM276583Q = i14 < size ? listM276574m2.get(i14) : m276583Q();
            if (!m276620w(abstractC34821j3, abstractC34821jM276583Q) && !abstractC34821j3.m104062z(Object.class) && ((i14 != 0 || !abstractC34821j.mo104028K() || !abstractC34821jM276583Q.m104062z(Object.class)) && (!abstractC34821j3.m104026I() || !abstractC34821j3.m104033P(abstractC34821jM276583Q.m104054r())))) {
                return String.format("Type parameter #%d/%d differs; can not specialize %s with %s", Integer.valueOf(i14 + 1), Integer.valueOf(size2), abstractC34821j3.mo49470c(), abstractC34821jM276583Q.mo49470c());
            }
            i14++;
        }
        return null;
    }

    /* renamed from: v */
    public AbstractC34821j m276619v() {
        return f363938x;
    }

    /* renamed from: w */
    public final boolean m276620w(AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) {
        if (abstractC34821j2 instanceof C87922i) {
            ((C87922i) abstractC34821j2).m276547e0(abstractC34821j);
            return true;
        }
        if (abstractC34821j.m104054r() != abstractC34821j2.m104054r()) {
            return false;
        }
        List<AbstractC34821j> listM276574m = abstractC34821j.mo104047h().m276574m();
        List<AbstractC34821j> listM276574m2 = abstractC34821j2.mo104047h().m276574m();
        int size = listM276574m.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!m276620w(listM276574m.get(i14), listM276574m2.get(i14))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: x */
    public Class<?> m276621x(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    /* renamed from: y */
    public Class<?> m276622y(String str, boolean z14, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(str, true, classLoader);
    }

    /* renamed from: z */
    public C87918e m276623z(Class<? extends Collection> cls, AbstractC34821j abstractC34821j) {
        C87927n c87927nM276568g = C87927n.m276568g(cls, abstractC34821j);
        C87918e c87918e = (C87918e) m276607i(null, cls, c87927nM276568g);
        if (c87927nM276568g.m276576o() && abstractC34821j != null) {
            AbstractC34821j abstractC34821jMo104048i = c87918e.mo104046g(Collection.class).mo104048i();
            if (!abstractC34821jMo104048i.equals(abstractC34821j)) {
                throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", C1263h.m3877X(cls), abstractC34821j, abstractC34821jMo104048i));
            }
        }
        return c87918e;
    }

    public C87928o(InterfaceC1271p<Object, AbstractC34821j> interfaceC1271p) {
        this.f363941d = interfaceC1271p == null ? new C1269n<>(16, 200) : interfaceC1271p;
        this.f363943f = new C87930q(this);
        this.f363942e = null;
        this.f363944g = null;
    }
}
