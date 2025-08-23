package pj3;

import aj3.AbstractC1151m0;
import aj3.InterfaceC1126a;
import aj3.InterfaceC1127a0;
import aj3.InterfaceC1128b;
import aj3.InterfaceC1129b0;
import aj3.InterfaceC1130c;
import aj3.InterfaceC1131c0;
import aj3.InterfaceC1132d;
import aj3.InterfaceC1133d0;
import aj3.InterfaceC1134e;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1136f;
import aj3.InterfaceC1137f0;
import aj3.InterfaceC1138g;
import aj3.InterfaceC1139g0;
import aj3.InterfaceC1140h;
import aj3.InterfaceC1141h0;
import aj3.InterfaceC1142i;
import aj3.InterfaceC1143i0;
import aj3.InterfaceC1144j;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1148l;
import aj3.InterfaceC1150m;
import aj3.InterfaceC1152n;
import aj3.InterfaceC1154o;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1158q;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1162s;
import aj3.InterfaceC1163t;
import aj3.InterfaceC1164u;
import aj3.InterfaceC1165v;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1167x;
import aj3.InterfaceC1168y;
import aj3.InterfaceC1169z;
import ak3.AbstractC1272q;
import ak3.C1263h;
import ak3.C1269n;
import ak3.C1278w;
import ak3.InterfaceC1265j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34825n;
import ij3.AbstractC34826o;
import ij3.C34833v;
import ij3.C34834w;
import ij3.EnumC34827p;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import jj3.InterfaceC37006b;
import jj3.InterfaceC37007c;
import jj3.InterfaceC37008d;
import jj3.InterfaceC37009e;
import jj3.InterfaceC37010f;
import jj3.InterfaceC37011g;
import jj3.InterfaceC37012h;
import jj3.InterfaceC37013i;
import kj3.AbstractC40607m;
import oj3.AbstractC57821c;
import sj3.C68906b;
import sj3.InterfaceC68910f;
import sj3.InterfaceC68911g;
import tj3.C72734o;
import wj3.AbstractC79591s;
import wj3.C79575c;
import xj3.C83047a;
import yj3.C85648z;
import zj3.C87920g;
import zj3.C87928o;

/* compiled from: JacksonAnnotationIntrospector.java */
/* renamed from: pj3.y */
/* loaded from: classes10.dex */
public class C60367y extends AbstractC34813b implements Serializable {

    /* renamed from: f */
    public static final Class<? extends Annotation>[] f240085f = {InterfaceC37010f.class, InterfaceC1143i0.class, InterfaceC1146k.class, InterfaceC1135e0.class, InterfaceC1169z.class, InterfaceC1139g0.class, InterfaceC1138g.class, InterfaceC1164u.class};

    /* renamed from: g */
    public static final Class<? extends Annotation>[] f240086g = {InterfaceC37007c.class, InterfaceC1143i0.class, InterfaceC1146k.class, InterfaceC1135e0.class, InterfaceC1139g0.class, InterfaceC1138g.class, InterfaceC1164u.class, InterfaceC1165v.class};

    /* renamed from: h */
    public static final AbstractC57821c f240087h;
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public transient C1269n<Class<?>, Boolean> f240088d = new C1269n<>(48, 48);

    /* renamed from: e */
    public boolean f240089e = true;

    /* compiled from: JacksonAnnotationIntrospector.java */
    /* renamed from: pj3.y$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f240090a;

        static {
            int[] iArr = new int[InterfaceC37010f.a.values().length];
            f240090a = iArr;
            try {
                iArr[InterfaceC37010f.a.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f240090a[InterfaceC37010f.a.NON_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f240090a[InterfaceC37010f.a.NON_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f240090a[InterfaceC37010f.a.NON_EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f240090a[InterfaceC37010f.a.DEFAULT_INCLUSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        AbstractC57821c abstractC57821cM180900d;
        try {
            abstractC57821cM180900d = AbstractC57821c.m180900d();
        } catch (Throwable unused) {
            abstractC57821cM180900d = null;
        }
        f240087h = abstractC57821cM180900d;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: A */
    public Object mo103785A(C60339d c60339d) {
        InterfaceC37008d interfaceC37008d = (InterfaceC37008d) m103811a(c60339d, InterfaceC37008d.class);
        if (interfaceC37008d == null) {
            return null;
        }
        return interfaceC37008d.value();
    }

    /* renamed from: A0 */
    public C72734o m188584A0() {
        return C72734o.m229095p();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: B */
    public Object mo103786B(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34825n> clsNullsUsing;
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f == null || (clsNullsUsing = interfaceC37010f.nullsUsing()) == AbstractC34825n.a.class) {
            return null;
        }
        return clsNullsUsing;
    }

    /* renamed from: B0 */
    public C72734o m188585B0() {
        return new C72734o();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: C */
    public C60338c0 mo103787C(AbstractC60335b abstractC60335b) {
        InterfaceC1150m interfaceC1150m = (InterfaceC1150m) m103811a(abstractC60335b, InterfaceC1150m.class);
        if (interfaceC1150m == null || interfaceC1150m.generator() == AbstractC1151m0.class) {
            return null;
        }
        return new C60338c0(C34834w.m104186a(interfaceC1150m.property()), interfaceC1150m.scope(), interfaceC1150m.generator(), interfaceC1150m.resolver());
    }

    /* renamed from: C0 */
    public C79575c m188586C0(InterfaceC37006b.a aVar, AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC34821j abstractC34821j) {
        C34833v c34833v = aVar.required() ? C34833v.f132494k : C34833v.f132495l;
        String strValue = aVar.value();
        C34834w c34834wM188596M0 = m188596M0(aVar.propName(), aVar.propNamespace());
        if (!c34834wM188596M0.m104190e()) {
            c34834wM188596M0 = C34834w.m104186a(strValue);
        }
        return C83047a.m262204H(strValue, C1278w.m3999O(abstractC40607m, new C60350i0(c60339d, c60339d.mo188296e(), strValue, abstractC34821j), c34834wM188596M0, c34833v, aVar.include()), c60339d.m188315p(), abstractC34821j);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: D */
    public C60338c0 mo103788D(AbstractC60335b abstractC60335b, C60338c0 c60338c0) {
        InterfaceC1152n interfaceC1152n = (InterfaceC1152n) m103811a(abstractC60335b, InterfaceC1152n.class);
        if (interfaceC1152n == null) {
            return c60338c0;
        }
        if (c60338c0 == null) {
            c60338c0 = C60338c0.m188301a();
        }
        return c60338c0.m188307g(interfaceC1152n.alwaysAsId());
    }

    /* renamed from: D0 */
    public C79575c m188587D0(InterfaceC37006b.b bVar, AbstractC40607m<?> abstractC40607m, C60339d c60339d) {
        C34833v c34833v = bVar.required() ? C34833v.f132494k : C34833v.f132495l;
        C34834w c34834wM188596M0 = m188596M0(bVar.name(), bVar.namespace());
        AbstractC34821j abstractC34821jM121995e = abstractC40607m.m121995e(bVar.type());
        C1278w c1278wM3999O = C1278w.m3999O(abstractC40607m, new C60350i0(c60339d, c60339d.mo188296e(), c34834wM188596M0.m104188c(), abstractC34821jM121995e), c34834wM188596M0, c34833v, bVar.include());
        Class<? extends AbstractC79591s> clsValue = bVar.value();
        abstractC40607m.m122011v();
        return ((AbstractC79591s) C1263h.m3902l(clsValue, abstractC40607m.m121993b())).mo250903G(abstractC40607m, c60339d, c1278wM3999O, abstractC34821jM121995e);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: E */
    public Class<?> mo103789E(C60339d c60339d) {
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(c60339d, InterfaceC37007c.class);
        if (interfaceC37007c == null) {
            return null;
        }
        return m188598y0(interfaceC37007c.builder());
    }

    /* renamed from: E0 */
    public final JsonMappingException m188588E0(String str) {
        return new JsonMappingException(null, str);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: F */
    public InterfaceC37009e.a mo103790F(C60339d c60339d) {
        InterfaceC37009e interfaceC37009e = (InterfaceC37009e) m103811a(c60339d, InterfaceC37009e.class);
        if (interfaceC37009e == null) {
            return null;
        }
        return new InterfaceC37009e.a(interfaceC37009e);
    }

    /* renamed from: F0 */
    public final JsonMappingException m188589F0(Throwable th4, String str) {
        return new JsonMappingException((Closeable) null, str, th4);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: G */
    public InterfaceC1166w.a mo103791G(AbstractC60335b abstractC60335b) {
        InterfaceC1166w interfaceC1166w = (InterfaceC1166w) m103811a(abstractC60335b, InterfaceC1166w.class);
        if (interfaceC1166w != null) {
            return interfaceC1166w.access();
        }
        return null;
    }

    /* renamed from: G0 */
    public C34834w m188590G0(AbstractC60335b abstractC60335b) {
        AbstractC57821c abstractC57821c;
        C34834w c34834wMo180901a;
        if (!(abstractC60335b instanceof C60356n)) {
            return null;
        }
        C60356n c60356n = (C60356n) abstractC60335b;
        if (c60356n.m188523s() == null || (abstractC57821c = f240087h) == null || (c34834wMo180901a = abstractC57821c.mo180901a(c60356n)) == null) {
            return null;
        }
        return c34834wMo180901a;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: H */
    public List<C34834w> mo103792H(AbstractC60335b abstractC60335b) {
        InterfaceC1130c interfaceC1130c = (InterfaceC1130c) m103811a(abstractC60335b, InterfaceC1130c.class);
        if (interfaceC1130c == null) {
            return null;
        }
        String[] strArrValue = interfaceC1130c.value();
        int length = strArrValue.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(length);
        for (String str : strArrValue) {
            arrayList.add(C34834w.m104186a(str));
        }
        return arrayList;
    }

    /* renamed from: H0 */
    public final Boolean m188591H0(AbstractC60335b abstractC60335b) {
        InterfaceC1168y interfaceC1168y = (InterfaceC1168y) m103811a(abstractC60335b, InterfaceC1168y.class);
        if (interfaceC1168y == null || !interfaceC1168y.alphabetic()) {
            return null;
        }
        return Boolean.TRUE;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: I */
    public InterfaceC68911g<?> mo103793I(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) {
        if (abstractC34821j.mo104048i() != null) {
            return m188592I0(abstractC40607m, abstractC60351j, abstractC34821j);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + abstractC34821j + ")");
    }

    /* renamed from: I0 */
    public InterfaceC68911g<?> m188592I0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b, AbstractC34821j abstractC34821j) {
        InterfaceC68911g<?> interfaceC68911gM188585B0;
        InterfaceC1135e0 interfaceC1135e0 = (InterfaceC1135e0) m103811a(abstractC60335b, InterfaceC1135e0.class);
        InterfaceC37012h interfaceC37012h = (InterfaceC37012h) m103811a(abstractC60335b, InterfaceC37012h.class);
        if (interfaceC37012h != null) {
            if (interfaceC1135e0 == null) {
                return null;
            }
            interfaceC68911gM188585B0 = abstractC40607m.m121992I(abstractC60335b, interfaceC37012h.value());
        } else {
            if (interfaceC1135e0 == null) {
                return null;
            }
            if (interfaceC1135e0.use() == InterfaceC1135e0.b.NONE) {
                return m188584A0();
            }
            interfaceC68911gM188585B0 = m188585B0();
        }
        InterfaceC37011g interfaceC37011g = (InterfaceC37011g) m103811a(abstractC60335b, InterfaceC37011g.class);
        InterfaceC68910f interfaceC68910fM121991H = interfaceC37011g != null ? abstractC40607m.m121991H(abstractC60335b, interfaceC37011g.value()) : null;
        if (interfaceC68910fM121991H != null) {
            interfaceC68910fM121991H.mo215307d(abstractC34821j);
        }
        InterfaceC68911g interfaceC68911gMo215314e = interfaceC68911gM188585B0.mo215314e(interfaceC1135e0.use(), interfaceC68910fM121991H);
        InterfaceC1135e0.a aVarInclude = interfaceC1135e0.include();
        if (aVarInclude == InterfaceC1135e0.a.EXTERNAL_PROPERTY && (abstractC60335b instanceof C60339d)) {
            aVarInclude = InterfaceC1135e0.a.PROPERTY;
        }
        InterfaceC68911g interfaceC68911gMo215311b = interfaceC68911gMo215314e.mo215316g(aVarInclude).mo215311b(interfaceC1135e0.property());
        Class<?> clsDefaultImpl = interfaceC1135e0.defaultImpl();
        if (clsDefaultImpl != InterfaceC1135e0.c.class && !clsDefaultImpl.isAnnotation()) {
            interfaceC68911gMo215311b = interfaceC68911gMo215311b.mo215312c(clsDefaultImpl);
        }
        return interfaceC68911gMo215311b.mo215310a(interfaceC1135e0.visible());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: J */
    public String mo103794J(AbstractC60335b abstractC60335b) {
        InterfaceC1166w interfaceC1166w = (InterfaceC1166w) m103811a(abstractC60335b, InterfaceC1166w.class);
        if (interfaceC1166w == null) {
            return null;
        }
        String strDefaultValue = interfaceC1166w.defaultValue();
        if (strDefaultValue.isEmpty()) {
            return null;
        }
        return strDefaultValue;
    }

    /* renamed from: J0 */
    public boolean m188593J0(AbstractC60335b abstractC60335b) {
        Boolean boolMo180902b;
        InterfaceC1154o interfaceC1154o = (InterfaceC1154o) m103811a(abstractC60335b, InterfaceC1154o.class);
        if (interfaceC1154o != null) {
            return interfaceC1154o.value();
        }
        AbstractC57821c abstractC57821c = f240087h;
        if (abstractC57821c == null || (boolMo180902b = abstractC57821c.mo180902b(abstractC60335b)) == null) {
            return false;
        }
        return boolMo180902b.booleanValue();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: K */
    public String mo103795K(AbstractC60335b abstractC60335b) {
        InterfaceC1167x interfaceC1167x = (InterfaceC1167x) m103811a(abstractC60335b, InterfaceC1167x.class);
        if (interfaceC1167x == null) {
            return null;
        }
        return interfaceC1167x.value();
    }

    /* renamed from: K0 */
    public final boolean m188594K0(AbstractC34821j abstractC34821j, Class<?> cls) {
        return abstractC34821j.m104029L() ? abstractC34821j.m104062z(C1263h.m3883b0(cls)) : cls.isPrimitive() && cls == C1263h.m3883b0(abstractC34821j.m104054r());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: L */
    public InterfaceC1156p.a mo103796L(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        InterfaceC1156p interfaceC1156p = (InterfaceC1156p) m103811a(abstractC60335b, InterfaceC1156p.class);
        return interfaceC1156p == null ? InterfaceC1156p.a.m3687f() : InterfaceC1156p.a.m3688i(interfaceC1156p);
    }

    /* renamed from: L0 */
    public final boolean m188595L0(Class<?> cls, Class<?> cls2) {
        return cls.isPrimitive() ? cls == C1263h.m3883b0(cls2) : cls2.isPrimitive() && cls2 == C1263h.m3883b0(cls);
    }

    @Override // ij3.AbstractC34813b
    @Deprecated
    /* renamed from: M */
    public InterfaceC1156p.a mo103797M(AbstractC60335b abstractC60335b) {
        return mo103796L(null, abstractC60335b);
    }

    /* renamed from: M0 */
    public C34834w m188596M0(String str, String str2) {
        return str.isEmpty() ? C34834w.f132506g : (str2 == null || str2.isEmpty()) ? C34834w.m104186a(str) : C34834w.m104187b(str, str2);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: N */
    public InterfaceC1160r.b mo103798N(AbstractC60335b abstractC60335b) {
        InterfaceC1160r interfaceC1160r = (InterfaceC1160r) m103811a(abstractC60335b, InterfaceC1160r.class);
        InterfaceC1160r.b bVarM3698c = interfaceC1160r == null ? InterfaceC1160r.b.m3698c() : InterfaceC1160r.b.m3699d(interfaceC1160r);
        return bVarM3698c.m3705h() == InterfaceC1160r.a.USE_DEFAULTS ? m188597N0(abstractC60335b, bVarM3698c) : bVarM3698c;
    }

    /* renamed from: N0 */
    public final InterfaceC1160r.b m188597N0(AbstractC60335b abstractC60335b, InterfaceC1160r.b bVar) {
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f != null) {
            int i14 = a.f240090a[interfaceC37010f.include().ordinal()];
            if (i14 == 1) {
                return bVar.m3709o(InterfaceC1160r.a.ALWAYS);
            }
            if (i14 == 2) {
                return bVar.m3709o(InterfaceC1160r.a.NON_NULL);
            }
            if (i14 == 3) {
                return bVar.m3709o(InterfaceC1160r.a.NON_DEFAULT);
            }
            if (i14 == 4) {
                return bVar.m3709o(InterfaceC1160r.a.NON_EMPTY);
            }
        }
        return bVar;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: O */
    public InterfaceC1162s.a mo103799O(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        InterfaceC1162s interfaceC1162s = (InterfaceC1162s) m103811a(abstractC60335b, InterfaceC1162s.class);
        return interfaceC1162s == null ? InterfaceC1162s.a.m3712c() : InterfaceC1162s.a.m3713d(interfaceC1162s);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: P */
    public Integer mo103800P(AbstractC60335b abstractC60335b) {
        int iIndex;
        InterfaceC1166w interfaceC1166w = (InterfaceC1166w) m103811a(abstractC60335b, InterfaceC1166w.class);
        if (interfaceC1166w == null || (iIndex = interfaceC1166w.index()) == -1) {
            return null;
        }
        return Integer.valueOf(iIndex);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: Q */
    public InterfaceC68911g<?> mo103801Q(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) {
        if (abstractC34821j.mo104022E() || abstractC34821j.mo49469b()) {
            return null;
        }
        return m188592I0(abstractC40607m, abstractC60351j, abstractC34821j);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: R */
    public AbstractC34813b.a mo103802R(AbstractC60351j abstractC60351j) {
        InterfaceC1164u interfaceC1164u = (InterfaceC1164u) m103811a(abstractC60351j, InterfaceC1164u.class);
        if (interfaceC1164u != null) {
            return AbstractC34813b.a.m103860e(interfaceC1164u.value());
        }
        InterfaceC1138g interfaceC1138g = (InterfaceC1138g) m103811a(abstractC60351j, InterfaceC1138g.class);
        if (interfaceC1138g != null) {
            return AbstractC34813b.a.m103859a(interfaceC1138g.value());
        }
        return null;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: S */
    public C34834w mo103803S(AbstractC40607m<?> abstractC40607m, C60347h c60347h, C34834w c34834w) {
        return null;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: T */
    public C34834w mo103804T(C60339d c60339d) {
        InterfaceC1127a0 interfaceC1127a0 = (InterfaceC1127a0) m103811a(c60339d, InterfaceC1127a0.class);
        if (interfaceC1127a0 == null) {
            return null;
        }
        String strNamespace = interfaceC1127a0.namespace();
        return C34834w.m104187b(interfaceC1127a0.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: U */
    public Object mo103805U(AbstractC60351j abstractC60351j) {
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60351j, InterfaceC37010f.class);
        if (interfaceC37010f == null) {
            return null;
        }
        return m188599z0(interfaceC37010f.contentConverter(), InterfaceC1265j.a.class);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: V */
    public Object mo103806V(AbstractC60335b abstractC60335b) {
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f == null) {
            return null;
        }
        return m188599z0(interfaceC37010f.converter(), InterfaceC1265j.a.class);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: W */
    public String[] mo103807W(C60339d c60339d) {
        InterfaceC1168y interfaceC1168y = (InterfaceC1168y) m103811a(c60339d, InterfaceC1168y.class);
        if (interfaceC1168y == null) {
            return null;
        }
        return interfaceC1168y.value();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: X */
    public Boolean mo103808X(AbstractC60335b abstractC60335b) {
        return m188591H0(abstractC60335b);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: Y */
    public InterfaceC37010f.b mo103809Y(AbstractC60335b abstractC60335b) {
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f == null) {
            return null;
        }
        return interfaceC37010f.typing();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: Z */
    public Object mo103810Z(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34825n> clsUsing;
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f != null && (clsUsing = interfaceC37010f.using()) != AbstractC34825n.a.class) {
            return clsUsing;
        }
        InterfaceC1169z interfaceC1169z = (InterfaceC1169z) m103811a(abstractC60335b, InterfaceC1169z.class);
        if (interfaceC1169z == null || !interfaceC1169z.value()) {
            return null;
        }
        return new C85648z(abstractC60335b.mo188296e());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: a0 */
    public InterfaceC1129b0.a mo103812a0(AbstractC60335b abstractC60335b) {
        return InterfaceC1129b0.a.m3633d((InterfaceC1129b0) m103811a(abstractC60335b, InterfaceC1129b0.class));
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: b0 */
    public List<C68906b> mo103814b0(AbstractC60335b abstractC60335b) {
        InterfaceC1131c0 interfaceC1131c0 = (InterfaceC1131c0) m103811a(abstractC60335b, InterfaceC1131c0.class);
        if (interfaceC1131c0 == null) {
            return null;
        }
        InterfaceC1131c0.a[] aVarArrValue = interfaceC1131c0.value();
        ArrayList arrayList = new ArrayList(aVarArrValue.length);
        for (InterfaceC1131c0.a aVar : aVarArrValue) {
            arrayList.add(new C68906b(aVar.value(), aVar.name()));
            for (String str : aVar.names()) {
                arrayList.add(new C68906b(aVar.value(), str));
            }
        }
        return arrayList;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: c0 */
    public String mo103816c0(C60339d c60339d) {
        InterfaceC1137f0 interfaceC1137f0 = (InterfaceC1137f0) m103811a(c60339d, InterfaceC1137f0.class);
        if (interfaceC1137f0 == null) {
            return null;
        }
        return interfaceC1137f0.value();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: d */
    public void mo103817d(AbstractC40607m<?> abstractC40607m, C60339d c60339d, List<C79575c> list) {
        InterfaceC37006b interfaceC37006b = (InterfaceC37006b) m103811a(c60339d, InterfaceC37006b.class);
        if (interfaceC37006b == null) {
            return;
        }
        boolean zPrepend = interfaceC37006b.prepend();
        InterfaceC37006b.a[] aVarArrAttrs = interfaceC37006b.attrs();
        int length = aVarArrAttrs.length;
        AbstractC34821j abstractC34821jM121995e = null;
        for (int i14 = 0; i14 < length; i14++) {
            if (abstractC34821jM121995e == null) {
                abstractC34821jM121995e = abstractC40607m.m121995e(Object.class);
            }
            C79575c c79575cM188586C0 = m188586C0(aVarArrAttrs[i14], abstractC40607m, c60339d, abstractC34821jM121995e);
            if (zPrepend) {
                list.add(i14, c79575cM188586C0);
            } else {
                list.add(c79575cM188586C0);
            }
        }
        InterfaceC37006b.b[] bVarArrProps = interfaceC37006b.props();
        int length2 = bVarArrProps.length;
        for (int i15 = 0; i15 < length2; i15++) {
            C79575c c79575cM188587D0 = m188587D0(bVarArrProps[i15], abstractC40607m, c60339d);
            if (zPrepend) {
                list.add(i15, c79575cM188587D0);
            } else {
                list.add(c79575cM188587D0);
            }
        }
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: d0 */
    public InterfaceC68911g<?> mo103818d0(AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC34821j abstractC34821j) {
        return m188592I0(abstractC40607m, c60339d, abstractC34821j);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: e */
    public InterfaceC60352j0<?> mo103819e(C60339d c60339d, InterfaceC60352j0<?> interfaceC60352j0) {
        InterfaceC1136f interfaceC1136f = (InterfaceC1136f) m103811a(c60339d, InterfaceC1136f.class);
        return interfaceC1136f == null ? interfaceC60352j0 : interfaceC60352j0.mo188492m(interfaceC1136f);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: e0 */
    public AbstractC1272q mo103820e0(AbstractC60351j abstractC60351j) {
        InterfaceC1139g0 interfaceC1139g0 = (InterfaceC1139g0) m103811a(abstractC60351j, InterfaceC1139g0.class);
        if (interfaceC1139g0 == null || !interfaceC1139g0.enabled()) {
            return null;
        }
        return AbstractC1272q.m3971b(interfaceC1139g0.prefix(), interfaceC1139g0.suffix());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: f */
    public Object mo103821f(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34822k> clsContentUsing;
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(abstractC60335b, InterfaceC37007c.class);
        if (interfaceC37007c == null || (clsContentUsing = interfaceC37007c.contentUsing()) == AbstractC34822k.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: f0 */
    public Object mo103822f0(C60339d c60339d) {
        InterfaceC37013i interfaceC37013i = (InterfaceC37013i) m103811a(c60339d, InterfaceC37013i.class);
        if (interfaceC37013i == null) {
            return null;
        }
        return interfaceC37013i.value();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: g */
    public Object mo103823g(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34825n> clsContentUsing;
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f == null || (clsContentUsing = interfaceC37010f.contentUsing()) == AbstractC34825n.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: g0 */
    public Class<?>[] mo103824g0(AbstractC60335b abstractC60335b) {
        InterfaceC1143i0 interfaceC1143i0 = (InterfaceC1143i0) m103811a(abstractC60335b, InterfaceC1143i0.class);
        if (interfaceC1143i0 == null) {
            return null;
        }
        return interfaceC1143i0.value();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: h */
    public InterfaceC1140h.a mo103825h(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        AbstractC57821c abstractC57821c;
        Boolean boolMo180903c;
        InterfaceC1140h interfaceC1140h = (InterfaceC1140h) m103811a(abstractC60335b, InterfaceC1140h.class);
        if (interfaceC1140h != null) {
            return interfaceC1140h.mode();
        }
        if (this.f240089e && abstractC40607m.m121989F(EnumC34827p.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) && (abstractC60335b instanceof C60343f) && (abstractC57821c = f240087h) != null && (boolMo180903c = abstractC57821c.mo180903c(abstractC60335b)) != null && boolMo180903c.booleanValue()) {
            return InterfaceC1140h.a.PROPERTIES;
        }
        return null;
    }

    @Override // ij3.AbstractC34813b
    @Deprecated
    /* renamed from: i */
    public InterfaceC1140h.a mo103827i(AbstractC60335b abstractC60335b) {
        InterfaceC1140h interfaceC1140h = (InterfaceC1140h) m103811a(abstractC60335b, InterfaceC1140h.class);
        if (interfaceC1140h == null) {
            return null;
        }
        return interfaceC1140h.mode();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: i0 */
    public Boolean mo103828i0(AbstractC60335b abstractC60335b) {
        InterfaceC1132d interfaceC1132d = (InterfaceC1132d) m103811a(abstractC60335b, InterfaceC1132d.class);
        if (interfaceC1132d == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC1132d.enabled());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: j */
    public Enum<?> mo103829j(Class<Enum<?>> cls) {
        return C1263h.m3916v(cls, InterfaceC1142i.class);
    }

    @Override // ij3.AbstractC34813b
    @Deprecated
    /* renamed from: j0 */
    public boolean mo103830j0(C60353k c60353k) {
        return m103813b(c60353k, InterfaceC1132d.class);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: k0 */
    public Boolean mo103831k0(AbstractC60335b abstractC60335b) {
        InterfaceC1134e interfaceC1134e = (InterfaceC1134e) m103811a(abstractC60335b, InterfaceC1134e.class);
        if (interfaceC1134e == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC1134e.enabled());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: l */
    public Object mo103832l(AbstractC60351j abstractC60351j) {
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(abstractC60351j, InterfaceC37007c.class);
        if (interfaceC37007c == null) {
            return null;
        }
        return m188599z0(interfaceC37007c.contentConverter(), InterfaceC1265j.a.class);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: l0 */
    public Boolean mo103833l0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        InterfaceC1163t interfaceC1163t = (InterfaceC1163t) m103811a(abstractC60335b, InterfaceC1163t.class);
        if (interfaceC1163t == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC1163t.value());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: m */
    public Object mo103834m(AbstractC60335b abstractC60335b) {
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(abstractC60335b, InterfaceC37007c.class);
        if (interfaceC37007c == null) {
            return null;
        }
        return m188599z0(interfaceC37007c.converter(), InterfaceC1265j.a.class);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: m0 */
    public Boolean mo103835m0(AbstractC60335b abstractC60335b) {
        InterfaceC1141h0 interfaceC1141h0 = (InterfaceC1141h0) m103811a(abstractC60335b, InterfaceC1141h0.class);
        if (interfaceC1141h0 == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC1141h0.value());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: n */
    public Object mo103836n(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34822k> clsUsing;
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(abstractC60335b, InterfaceC37007c.class);
        if (interfaceC37007c == null || (clsUsing = interfaceC37007c.using()) == AbstractC34822k.a.class) {
            return null;
        }
        return clsUsing;
    }

    @Override // ij3.AbstractC34813b
    @Deprecated
    /* renamed from: n0 */
    public boolean mo103837n0(C60353k c60353k) {
        InterfaceC1141h0 interfaceC1141h0 = (InterfaceC1141h0) m103811a(c60353k, InterfaceC1141h0.class);
        return interfaceC1141h0 != null && interfaceC1141h0.value();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: o */
    public void mo103838o(Class<?> cls, Enum<?>[] enumArr, String[][] strArr) {
        InterfaceC1130c interfaceC1130c;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (interfaceC1130c = (InterfaceC1130c) field.getAnnotation(InterfaceC1130c.class)) != null) {
                String[] strArrValue = interfaceC1130c.value();
                if (strArrValue.length != 0) {
                    String name = field.getName();
                    int length = enumArr.length;
                    for (int i14 = 0; i14 < length; i14++) {
                        if (name.equals(enumArr[i14].name())) {
                            strArr[i14] = strArrValue;
                        }
                    }
                }
            }
        }
    }

    @Override // ij3.AbstractC34813b
    @Deprecated
    /* renamed from: o0 */
    public boolean mo103839o0(AbstractC60335b abstractC60335b) {
        AbstractC57821c abstractC57821c;
        Boolean boolMo180903c;
        InterfaceC1140h interfaceC1140h = (InterfaceC1140h) m103811a(abstractC60335b, InterfaceC1140h.class);
        if (interfaceC1140h != null) {
            return interfaceC1140h.mode() != InterfaceC1140h.a.DISABLED;
        }
        if (!this.f240089e || !(abstractC60335b instanceof C60343f) || (abstractC57821c = f240087h) == null || (boolMo180903c = abstractC57821c.mo180903c(abstractC60335b)) == null) {
            return false;
        }
        return boolMo180903c.booleanValue();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: p */
    public String[] mo103840p(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        InterfaceC1166w interfaceC1166w;
        HashMap map = null;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (interfaceC1166w = (InterfaceC1166w) field.getAnnotation(InterfaceC1166w.class)) != null) {
                String strValue = interfaceC1166w.value();
                if (!strValue.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(field.getName(), strValue);
                }
            }
        }
        if (map != null) {
            int length = enumArr.length;
            for (int i14 = 0; i14 < length; i14++) {
                String str = (String) map.get(enumArr[i14].name());
                if (str != null) {
                    strArr[i14] = str;
                }
            }
        }
        return strArr;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: p0 */
    public boolean mo103841p0(AbstractC60351j abstractC60351j) {
        return m188593J0(abstractC60351j);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: q */
    public Object mo103842q(AbstractC60335b abstractC60335b) {
        InterfaceC1144j interfaceC1144j = (InterfaceC1144j) m103811a(abstractC60335b, InterfaceC1144j.class);
        if (interfaceC1144j == null) {
            return null;
        }
        String strValue = interfaceC1144j.value();
        if (strValue.isEmpty()) {
            return null;
        }
        return strValue;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: q0 */
    public Boolean mo103843q0(AbstractC60351j abstractC60351j) {
        InterfaceC1166w interfaceC1166w = (InterfaceC1166w) m103811a(abstractC60351j, InterfaceC1166w.class);
        if (interfaceC1166w != null) {
            return Boolean.valueOf(interfaceC1166w.required());
        }
        return null;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: r */
    public InterfaceC1146k.d mo103844r(AbstractC60335b abstractC60335b) {
        InterfaceC1146k interfaceC1146k = (InterfaceC1146k) m103811a(abstractC60335b, InterfaceC1146k.class);
        if (interfaceC1146k == null) {
            return null;
        }
        return InterfaceC1146k.d.m3655d(interfaceC1146k);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: r0 */
    public boolean mo103845r0(Annotation annotation) {
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        Boolean boolValueOf = this.f240088d.get(clsAnnotationType);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(clsAnnotationType.getAnnotation(InterfaceC1126a.class) != null);
            this.f240088d.putIfAbsent(clsAnnotationType, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    public Object readResolve() {
        if (this.f240088d == null) {
            this.f240088d = new C1269n<>(48, 48);
        }
        return this;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: s */
    public String mo103846s(AbstractC60351j abstractC60351j) {
        C34834w c34834wM188590G0 = m188590G0(abstractC60351j);
        if (c34834wM188590G0 == null) {
            return null;
        }
        return c34834wM188590G0.m104188c();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: s0 */
    public Boolean mo103847s0(C60339d c60339d) {
        InterfaceC1158q interfaceC1158q = (InterfaceC1158q) m103811a(c60339d, InterfaceC1158q.class);
        if (interfaceC1158q == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC1158q.value());
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: t */
    public InterfaceC1128b.a mo103848t(AbstractC60351j abstractC60351j) {
        String name;
        InterfaceC1128b interfaceC1128b = (InterfaceC1128b) m103811a(abstractC60351j, InterfaceC1128b.class);
        if (interfaceC1128b == null) {
            return null;
        }
        InterfaceC1128b.a aVarM3625d = InterfaceC1128b.a.m3625d(interfaceC1128b);
        if (aVarM3625d.m3627f()) {
            return aVarM3625d;
        }
        if (abstractC60351j instanceof C60353k) {
            C60353k c60353k = (C60353k) abstractC60351j;
            name = c60353k.mo188385w() == 0 ? abstractC60351j.mo188296e().getName() : c60353k.mo188387y(0).getName();
        } else {
            name = abstractC60351j.mo188296e().getName();
        }
        return aVarM3625d.m3629h(name);
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: t0 */
    public Boolean mo103849t0(AbstractC60351j abstractC60351j) {
        return Boolean.valueOf(m103813b(abstractC60351j, InterfaceC1133d0.class));
    }

    @Override // ij3.AbstractC34813b
    @Deprecated
    /* renamed from: u */
    public Object mo103850u(AbstractC60351j abstractC60351j) {
        InterfaceC1128b.a aVarMo103848t = mo103848t(abstractC60351j);
        if (aVarMo103848t == null) {
            return null;
        }
        return aVarMo103848t.m3626e();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: v */
    public Object mo103851v(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34826o> clsKeyUsing;
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(abstractC60335b, InterfaceC37007c.class);
        if (interfaceC37007c == null || (clsKeyUsing = interfaceC37007c.keyUsing()) == AbstractC34826o.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: v0 */
    public AbstractC34821j mo103852v0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b, AbstractC34821j abstractC34821j) throws JsonMappingException {
        C87928o c87928oM121984A = abstractC40607m.m121984A();
        InterfaceC37007c interfaceC37007c = (InterfaceC37007c) m103811a(abstractC60335b, InterfaceC37007c.class);
        Class<?> clsM188598y0 = interfaceC37007c == null ? null : m188598y0(interfaceC37007c.m110570as());
        if (clsM188598y0 != null && !abstractC34821j.m104062z(clsM188598y0) && !m188594K0(abstractC34821j, clsM188598y0)) {
            try {
                abstractC34821j = c87928oM121984A.m276590G(abstractC34821j, clsM188598y0);
            } catch (IllegalArgumentException e14) {
                throw m188589F0(e14, String.format("Failed to narrow type %s with annotation (value %s), from '%s': %s", abstractC34821j, clsM188598y0.getName(), abstractC60335b.mo188295d(), e14.getMessage()));
            }
        }
        if (abstractC34821j.mo104028K()) {
            AbstractC34821j abstractC34821jMo104053q = abstractC34821j.mo104053q();
            Class<?> clsM188598y02 = interfaceC37007c == null ? null : m188598y0(interfaceC37007c.keyAs());
            if (clsM188598y02 != null && !m188594K0(abstractC34821jMo104053q, clsM188598y02)) {
                try {
                    abstractC34821j = ((C87920g) abstractC34821j).mo276532e0(c87928oM121984A.m276590G(abstractC34821jMo104053q, clsM188598y02));
                } catch (IllegalArgumentException e15) {
                    throw m188589F0(e15, String.format("Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s", abstractC34821j, clsM188598y02.getName(), abstractC60335b.mo188295d(), e15.getMessage()));
                }
            }
        }
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        if (abstractC34821jMo104048i != null) {
            Class<?> clsM188598y03 = interfaceC37007c != null ? m188598y0(interfaceC37007c.contentAs()) : null;
            if (clsM188598y03 != null && !m188594K0(abstractC34821jMo104048i, clsM188598y03)) {
                try {
                    return abstractC34821j.mo104036S(c87928oM121984A.m276590G(abstractC34821jMo104048i, clsM188598y03));
                } catch (IllegalArgumentException e16) {
                    throw this.m188589F0(e16, String.format("Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s", abstractC34821j, clsM188598y03.getName(), abstractC60335b.mo188295d(), e16.getMessage()));
                }
            }
        }
        return abstractC34821j;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: w */
    public Object mo103853w(AbstractC60335b abstractC60335b) {
        Class<? extends AbstractC34825n> clsKeyUsing;
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        if (interfaceC37010f == null || (clsKeyUsing = interfaceC37010f.keyUsing()) == AbstractC34825n.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: w0 */
    public AbstractC34821j mo103854w0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104040W;
        AbstractC34821j abstractC34821jMo104040W2;
        C87928o c87928oM121984A = abstractC40607m.m121984A();
        InterfaceC37010f interfaceC37010f = (InterfaceC37010f) m103811a(abstractC60335b, InterfaceC37010f.class);
        Class<?> clsM188598y0 = interfaceC37010f == null ? null : m188598y0(interfaceC37010f.m110571as());
        if (clsM188598y0 != null) {
            if (abstractC34821j.m104062z(clsM188598y0)) {
                abstractC34821j = abstractC34821j.mo104040W();
            } else {
                Class<?> clsM104054r = abstractC34821j.m104054r();
                try {
                    if (clsM188598y0.isAssignableFrom(clsM104054r)) {
                        abstractC34821j = c87928oM121984A.m276586C(abstractC34821j, clsM188598y0);
                    } else if (clsM104054r.isAssignableFrom(clsM188598y0)) {
                        abstractC34821j = c87928oM121984A.m276590G(abstractC34821j, clsM188598y0);
                    } else {
                        if (!m188595L0(clsM104054r, clsM188598y0)) {
                            throw m188588E0(String.format("Cannot refine serialization type %s into %s; types not related", abstractC34821j, clsM188598y0.getName()));
                        }
                        abstractC34821j = abstractC34821j.mo104040W();
                    }
                } catch (IllegalArgumentException e14) {
                    throw m188589F0(e14, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", abstractC34821j, clsM188598y0.getName(), abstractC60335b.mo188295d(), e14.getMessage()));
                }
            }
        }
        if (abstractC34821j.mo104028K()) {
            AbstractC34821j abstractC34821jMo104053q = abstractC34821j.mo104053q();
            Class<?> clsM188598y02 = interfaceC37010f == null ? null : m188598y0(interfaceC37010f.keyAs());
            if (clsM188598y02 != null) {
                if (abstractC34821jMo104053q.m104062z(clsM188598y02)) {
                    abstractC34821jMo104040W2 = abstractC34821jMo104053q.mo104040W();
                } else {
                    Class<?> clsM104054r2 = abstractC34821jMo104053q.m104054r();
                    try {
                        if (clsM188598y02.isAssignableFrom(clsM104054r2)) {
                            abstractC34821jMo104040W2 = c87928oM121984A.m276586C(abstractC34821jMo104053q, clsM188598y02);
                        } else if (clsM104054r2.isAssignableFrom(clsM188598y02)) {
                            abstractC34821jMo104040W2 = c87928oM121984A.m276590G(abstractC34821jMo104053q, clsM188598y02);
                        } else {
                            if (!m188595L0(clsM104054r2, clsM188598y02)) {
                                throw m188588E0(String.format("Cannot refine serialization key type %s into %s; types not related", abstractC34821jMo104053q, clsM188598y02.getName()));
                            }
                            abstractC34821jMo104040W2 = abstractC34821jMo104053q.mo104040W();
                        }
                    } catch (IllegalArgumentException e15) {
                        throw m188589F0(e15, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", abstractC34821j, clsM188598y02.getName(), abstractC60335b.mo188295d(), e15.getMessage()));
                    }
                }
                abstractC34821j = ((C87920g) abstractC34821j).mo276532e0(abstractC34821jMo104040W2);
            }
        }
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        if (abstractC34821jMo104048i != null) {
            Class<?> clsM188598y03 = interfaceC37010f != null ? m188598y0(interfaceC37010f.contentAs()) : null;
            if (clsM188598y03 != null) {
                if (abstractC34821jMo104048i.m104062z(clsM188598y03)) {
                    abstractC34821jMo104040W = abstractC34821jMo104048i.mo104040W();
                } else {
                    Class<?> clsM104054r3 = abstractC34821jMo104048i.m104054r();
                    try {
                        if (clsM188598y03.isAssignableFrom(clsM104054r3)) {
                            abstractC34821jMo104040W = c87928oM121984A.m276586C(abstractC34821jMo104048i, clsM188598y03);
                        } else if (clsM104054r3.isAssignableFrom(clsM188598y03)) {
                            abstractC34821jMo104040W = c87928oM121984A.m276590G(abstractC34821jMo104048i, clsM188598y03);
                        } else {
                            if (!m188595L0(clsM104054r3, clsM188598y03)) {
                                throw m188588E0(String.format("Cannot refine serialization content type %s into %s; types not related", abstractC34821jMo104048i, clsM188598y03.getName()));
                            }
                            abstractC34821jMo104040W = abstractC34821jMo104048i.mo104040W();
                        }
                    } catch (IllegalArgumentException e16) {
                        throw m188589F0(e16, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", abstractC34821j, clsM188598y03.getName(), abstractC60335b.mo188295d(), e16.getMessage()));
                    }
                }
                return abstractC34821j.mo104036S(abstractC34821jMo104040W);
            }
        }
        return abstractC34821j;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: x */
    public Boolean mo103855x(AbstractC60335b abstractC60335b) {
        InterfaceC1165v interfaceC1165v = (InterfaceC1165v) m103811a(abstractC60335b, InterfaceC1165v.class);
        if (interfaceC1165v == null) {
            return null;
        }
        return interfaceC1165v.value().m3695a();
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: x0 */
    public C60353k mo103856x0(AbstractC40607m<?> abstractC40607m, C60353k c60353k, C60353k c60353k2) {
        Class<?> clsMo188387y = c60353k.mo188387y(0);
        Class<?> clsMo188387y2 = c60353k2.mo188387y(0);
        if (!clsMo188387y.isPrimitive()) {
            if (!clsMo188387y2.isPrimitive()) {
                if (clsMo188387y == String.class) {
                    if (clsMo188387y2 != String.class) {
                    }
                } else if (clsMo188387y2 == String.class) {
                }
                return null;
            }
            return c60353k2;
        }
        if (clsMo188387y2.isPrimitive()) {
            return null;
        }
        return c60353k;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: y */
    public C34834w mo103857y(AbstractC60335b abstractC60335b) {
        boolean z14;
        InterfaceC1129b0 interfaceC1129b0 = (InterfaceC1129b0) m103811a(abstractC60335b, InterfaceC1129b0.class);
        if (interfaceC1129b0 != null) {
            String strValue = interfaceC1129b0.value();
            if (!strValue.isEmpty()) {
                return C34834w.m104186a(strValue);
            }
            z14 = true;
        } else {
            z14 = false;
        }
        InterfaceC1166w interfaceC1166w = (InterfaceC1166w) m103811a(abstractC60335b, InterfaceC1166w.class);
        if (interfaceC1166w != null) {
            String strNamespace = interfaceC1166w.namespace();
            return C34834w.m104187b(interfaceC1166w.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z14 || m103815c(abstractC60335b, f240086g)) {
            return C34834w.f132506g;
        }
        return null;
    }

    /* renamed from: y0 */
    public Class<?> m188598y0(Class<?> cls) {
        if (cls == null || C1263h.m3863J(cls)) {
            return null;
        }
        return cls;
    }

    @Override // ij3.AbstractC34813b
    /* renamed from: z */
    public C34834w mo103858z(AbstractC60335b abstractC60335b) {
        boolean z14;
        InterfaceC1148l interfaceC1148l = (InterfaceC1148l) m103811a(abstractC60335b, InterfaceC1148l.class);
        if (interfaceC1148l != null) {
            String strValue = interfaceC1148l.value();
            if (!strValue.isEmpty()) {
                return C34834w.m104186a(strValue);
            }
            z14 = true;
        } else {
            z14 = false;
        }
        InterfaceC1166w interfaceC1166w = (InterfaceC1166w) m103811a(abstractC60335b, InterfaceC1166w.class);
        if (interfaceC1166w != null) {
            String strNamespace = interfaceC1166w.namespace();
            return C34834w.m104187b(interfaceC1166w.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z14 || m103815c(abstractC60335b, f240085f)) {
            return C34834w.f132506g;
        }
        return null;
    }

    /* renamed from: z0 */
    public Class<?> m188599z0(Class<?> cls, Class<?> cls2) {
        Class<?> clsM188598y0 = m188598y0(cls);
        if (clsM188598y0 == null || clsM188598y0 == cls2) {
            return null;
        }
        return clsM188598y0;
    }
}
