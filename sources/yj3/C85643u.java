package yj3;

import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ak3.C1258c;
import ak3.C1260e;
import ak3.C1263h;
import ak3.C1268m;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import jj3.InterfaceC37005a;
import pj3.AbstractC60351j;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import wj3.InterfaceC79581i;
import wj3.InterfaceC79585m;
import xj3.AbstractC83057k;
import zj3.C87928o;

/* compiled from: MapSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.u */
/* loaded from: classes10.dex */
public class C85643u extends AbstractC79580h<Map<?, ?>> implements InterfaceC79581i {
    private static final long serialVersionUID = 1;

    /* renamed from: u */
    public static final AbstractC34821j f353233u = C87928o.m276583Q();

    /* renamed from: v */
    public static final Object f353234v = InterfaceC1160r.a.NON_EMPTY;

    /* renamed from: f */
    public final InterfaceC34815d f353235f;

    /* renamed from: g */
    public final boolean f353236g;

    /* renamed from: h */
    public final AbstractC34821j f353237h;

    /* renamed from: i */
    public final AbstractC34821j f353238i;

    /* renamed from: j */
    public AbstractC34825n<Object> f353239j;

    /* renamed from: k */
    public AbstractC34825n<Object> f353240k;

    /* renamed from: l */
    public final AbstractC68912h f353241l;

    /* renamed from: m */
    public AbstractC83057k f353242m;

    /* renamed from: n */
    public final Set<String> f353243n;

    /* renamed from: o */
    public final Set<String> f353244o;

    /* renamed from: p */
    public final Object f353245p;

    /* renamed from: q */
    public final Object f353246q;

    /* renamed from: r */
    public final boolean f353247r;

    /* renamed from: s */
    public final C1268m.a f353248s;

    /* renamed from: t */
    public final boolean f353249t;

    /* compiled from: MapSerializer.java */
    /* renamed from: yj3.u$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353250a;

        static {
            int[] iArr = new int[InterfaceC1160r.a.values().length];
            f353250a = iArr;
            try {
                iArr[InterfaceC1160r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f353250a[InterfaceC1160r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f353250a[InterfaceC1160r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f353250a[InterfaceC1160r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f353250a[InterfaceC1160r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f353250a[InterfaceC1160r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C85643u(Set<String> set, Set<String> set2, AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, AbstractC34825n<?> abstractC34825n2) {
        super(Map.class, false);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f353243n = set;
        this.f353244o = set2;
        this.f353237h = abstractC34821j;
        this.f353238i = abstractC34821j2;
        this.f353236g = z14;
        this.f353241l = abstractC68912h;
        this.f353239j = abstractC34825n;
        this.f353240k = abstractC34825n2;
        this.f353242m = AbstractC83057k.m262241c();
        this.f353235f = null;
        this.f353245p = null;
        this.f353249t = false;
        this.f353246q = null;
        this.f353247r = false;
        this.f353248s = C1268m.m3960a(set, set2);
    }

    /* renamed from: G */
    public static C85643u m269036G(Set<String> set, AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n, AbstractC34825n<Object> abstractC34825n2, Object obj) {
        return m269037H(set, null, abstractC34821j, z14, abstractC68912h, abstractC34825n, abstractC34825n2, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c A[RETURN] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static yj3.C85643u m269037H(java.util.Set<java.lang.String> r11, java.util.Set<java.lang.String> r12, ij3.AbstractC34821j r13, boolean r14, sj3.AbstractC68912h r15, ij3.AbstractC34825n<java.lang.Object> r16, ij3.AbstractC34825n<java.lang.Object> r17, java.lang.Object r18) {
        /*
            r0 = r18
            if (r13 != 0) goto L9
            ij3.j r13 = yj3.C85643u.f353233u
            r5 = r13
            r6 = r5
            goto L21
        L9:
            ij3.j r1 = r13.mo104053q()
            java.lang.Class<java.util.Properties> r2 = java.util.Properties.class
            boolean r2 = r13.m104062z(r2)
            if (r2 == 0) goto L1c
            ij3.j r13 = zj3.C87928o.m276583Q()
        L19:
            r6 = r13
            r5 = r1
            goto L21
        L1c:
            ij3.j r13 = r13.mo104048i()
            goto L19
        L21:
            r13 = 0
            if (r14 != 0) goto L30
            if (r6 == 0) goto L2d
            boolean r14 = r6.m104025H()
            if (r14 == 0) goto L2d
            r13 = 1
        L2d:
            r14 = r13
        L2e:
            r7 = r14
            goto L39
        L30:
            java.lang.Class r1 = r6.m104054r()
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r1 != r2) goto L2e
            r7 = r13
        L39:
            yj3.u r2 = new yj3.u
            r3 = r11
            r4 = r12
            r8 = r15
            r9 = r16
            r10 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto L4c
            yj3.u r11 = r2.m269056U(r0)
            return r11
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.C85643u.m269037H(java.util.Set, java.util.Set, ij3.j, boolean, sj3.h, ij3.n, ij3.n, java.lang.Object):yj3.u");
    }

    /* renamed from: A */
    public final AbstractC34825n<Object> m269038A(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262248h = abstractC83057k.m262248h(cls, abstractC34812a0, this.f353235f);
        AbstractC83057k abstractC83057k2 = dVarM262248h.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f353242m = abstractC83057k2;
        }
        return dVarM262248h.f342756a;
    }

    /* renamed from: B */
    public final AbstractC34825n<Object> m269039B(AbstractC34812a0 abstractC34812a0, Object obj) throws JsonMappingException {
        Class<?> cls = obj.getClass();
        AbstractC34825n<Object> abstractC34825nMo262250j = this.f353242m.mo262250j(cls);
        return abstractC34825nMo262250j != null ? abstractC34825nMo262250j : this.f353238i.mo104060x() ? m269059z(this.f353242m, abstractC34812a0.m103726C(this.f353238i, cls), abstractC34812a0) : m269038A(this.f353242m, cls, abstractC34812a0);
    }

    /* renamed from: C */
    public boolean m269040C(Map<?, ?> map) {
        return (map instanceof HashMap) && map.containsKey(null);
    }

    /* renamed from: D */
    public Map<?, ?> m269041D(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (map instanceof SortedMap) {
            return map;
        }
        if (!m269040C(map)) {
            return new TreeMap(map);
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                m269043F(abstractC6655f, abstractC34812a0, entry.getValue());
            } else {
                treeMap.put(key, entry.getValue());
            }
        }
        return treeMap;
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C85643u mo250869w(AbstractC68912h abstractC68912h) {
        if (this.f353241l == abstractC68912h) {
            return this;
        }
        m269058y("_withValueTypeSerializer");
        return new C85643u(this, abstractC68912h, this.f353246q, this.f353247r);
    }

    /* renamed from: F */
    public void m269043F(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, Object obj) throws IOException {
        AbstractC34825n<Object> abstractC34825nM269039B;
        AbstractC34825n<Object> abstractC34825nM103736M = abstractC34812a0.m103736M(this.f353237h, this.f353235f);
        if (obj != null) {
            abstractC34825nM269039B = this.f353240k;
            if (abstractC34825nM269039B == null) {
                abstractC34825nM269039B = m269039B(abstractC34812a0, obj);
            }
            Object obj2 = this.f353246q;
            if (obj2 == f353234v) {
                if (abstractC34825nM269039B.mo104079d(abstractC34812a0, obj)) {
                    return;
                }
            } else if (obj2 != null && obj2.equals(obj)) {
                return;
            }
        } else if (this.f353247r) {
            return;
        } else {
            abstractC34825nM269039B = abstractC34812a0.m103751b0();
        }
        try {
            abstractC34825nM103736M.mo74322f(null, abstractC6655f, abstractC34812a0);
            abstractC34825nM269039B.mo74322f(obj, abstractC6655f, abstractC34812a0);
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, obj, "");
        }
    }

    /* renamed from: I */
    public AbstractC34821j m269044I() {
        return this.f353238i;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Map<?, ?> map) {
        AbstractC34825n<Object> abstractC34825nM269039B;
        if (map.isEmpty()) {
            return true;
        }
        Object obj = this.f353246q;
        if (obj == null && !this.f353247r) {
            return false;
        }
        AbstractC34825n<Object> abstractC34825n = this.f353240k;
        boolean z14 = f353234v == obj;
        if (abstractC34825n != null) {
            for (Object obj2 : map.values()) {
                if (obj2 == null) {
                    if (!this.f353247r) {
                        return false;
                    }
                } else if (z14) {
                    if (!abstractC34825n.mo104079d(abstractC34812a0, obj2)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            }
            return true;
        }
        for (Object obj3 : map.values()) {
            if (obj3 != null) {
                try {
                    abstractC34825nM269039B = m269039B(abstractC34812a0, obj3);
                } catch (DatabindException unused) {
                }
                if (z14) {
                    if (!abstractC34825nM269039B.mo104079d(abstractC34812a0, obj3)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            } else if (!this.f353247r) {
                return false;
            }
        }
        return true;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4089p1(map);
        m269054S(map, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4095t0();
    }

    /* renamed from: L */
    public void m269047L(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        Object obj = null;
        if (this.f353241l != null) {
            m269052Q(map, abstractC6655f, abstractC34812a0, null);
            return;
        }
        AbstractC34825n<Object> abstractC34825n = this.f353239j;
        try {
            Object key = null;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                try {
                    Object value = entry.getValue();
                    key = entry.getKey();
                    if (key == null) {
                        abstractC34812a0.m103736M(this.f353237h, this.f353235f).mo74322f(null, abstractC6655f, abstractC34812a0);
                    } else {
                        C1268m.a aVar = this.f353248s;
                        if (aVar == null || !aVar.m3964b(key)) {
                            abstractC34825n.mo74322f(key, abstractC6655f, abstractC34812a0);
                        }
                    }
                    if (value == null) {
                        abstractC34812a0.m103730G(abstractC6655f);
                    } else {
                        AbstractC34825n<Object> abstractC34825nM269039B = this.f353240k;
                        if (abstractC34825nM269039B == null) {
                            abstractC34825nM269039B = m269039B(abstractC34812a0, value);
                        }
                        abstractC34825nM269039B.mo74322f(value, abstractC6655f, abstractC34812a0);
                    }
                } catch (Exception e14) {
                    e = e14;
                    obj = key;
                    m268995v(abstractC34812a0, e, map, String.valueOf(obj));
                    return;
                }
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* renamed from: M */
    public void m269048M(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC34825n<Object> abstractC34825n) throws IOException {
        AbstractC34825n<Object> abstractC34825n2 = this.f353239j;
        AbstractC68912h abstractC68912h = this.f353241l;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            C1268m.a aVar = this.f353248s;
            if (aVar == null || !aVar.m3964b(key)) {
                if (key == null) {
                    abstractC34812a0.m103736M(this.f353237h, this.f353235f).mo74322f(null, abstractC6655f, abstractC34812a0);
                } else {
                    abstractC34825n2.mo74322f(key, abstractC6655f, abstractC34812a0);
                }
                Object value = entry.getValue();
                if (value == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else if (abstractC68912h == null) {
                    try {
                        abstractC34825n.mo74322f(value, abstractC6655f, abstractC34812a0);
                    } catch (Exception e14) {
                        m268995v(abstractC34812a0, e14, map, String.valueOf(key));
                    }
                } else {
                    abstractC34825n.mo74331g(value, abstractC6655f, abstractC34812a0, abstractC68912h);
                }
            }
        }
    }

    /* renamed from: N */
    public void m269049N(AbstractC34812a0 abstractC34812a0, AbstractC6655f abstractC6655f, Object obj, Map<?, ?> map, InterfaceC79585m interfaceC79585m, Object obj2) throws IOException {
        AbstractC34825n<Object> abstractC34825nM103751b0;
        C85642t c85642t = new C85642t(this.f353241l, this.f353235f);
        boolean z14 = f353234v == obj2;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            C1268m.a aVar = this.f353248s;
            if (aVar == null || !aVar.m3964b(key)) {
                AbstractC34825n<Object> abstractC34825nM103736M = key == null ? abstractC34812a0.m103736M(this.f353237h, this.f353235f) : this.f353239j;
                Object value = entry.getValue();
                if (value != null) {
                    abstractC34825nM103751b0 = this.f353240k;
                    if (abstractC34825nM103751b0 == null) {
                        abstractC34825nM103751b0 = m269039B(abstractC34812a0, value);
                    }
                    if (z14) {
                        if (!abstractC34825nM103751b0.mo104079d(abstractC34812a0, value)) {
                            c85642t.m269035e(key, value, abstractC34825nM103736M, abstractC34825nM103751b0);
                            interfaceC79585m.m250887a(obj, abstractC6655f, abstractC34812a0, c85642t);
                        }
                    } else if (obj2 == null || !obj2.equals(value)) {
                        c85642t.m269035e(key, value, abstractC34825nM103736M, abstractC34825nM103751b0);
                        interfaceC79585m.m250887a(obj, abstractC6655f, abstractC34812a0, c85642t);
                    }
                } else if (!this.f353247r) {
                    abstractC34825nM103751b0 = abstractC34812a0.m103751b0();
                    c85642t.m269035e(key, value, abstractC34825nM103736M, abstractC34825nM103751b0);
                    try {
                        interfaceC79585m.m250887a(obj, abstractC6655f, abstractC34812a0, c85642t);
                    } catch (Exception e14) {
                        m268995v(abstractC34812a0, e14, map, String.valueOf(key));
                    }
                }
            }
        }
    }

    /* renamed from: O */
    public void m269050O(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, InterfaceC79585m interfaceC79585m, Object obj) throws IOException {
        AbstractC34825n<Object> abstractC34825nM103751b0;
        C85642t c85642t = new C85642t(this.f353241l, this.f353235f);
        boolean z14 = f353234v == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            C1268m.a aVar = this.f353248s;
            if (aVar == null || !aVar.m3964b(key)) {
                AbstractC34825n<Object> abstractC34825nM103736M = key == null ? abstractC34812a0.m103736M(this.f353237h, this.f353235f) : this.f353239j;
                Object value = entry.getValue();
                if (value != null) {
                    abstractC34825nM103751b0 = this.f353240k;
                    if (abstractC34825nM103751b0 == null) {
                        abstractC34825nM103751b0 = m269039B(abstractC34812a0, value);
                    }
                    if (z14) {
                        if (!abstractC34825nM103751b0.mo104079d(abstractC34812a0, value)) {
                            c85642t.m269035e(key, value, abstractC34825nM103736M, abstractC34825nM103751b0);
                            interfaceC79585m.m250887a(map, abstractC6655f, abstractC34812a0, c85642t);
                        }
                    } else if (obj == null || !obj.equals(value)) {
                        c85642t.m269035e(key, value, abstractC34825nM103736M, abstractC34825nM103751b0);
                        interfaceC79585m.m250887a(map, abstractC6655f, abstractC34812a0, c85642t);
                    }
                } else if (!this.f353247r) {
                    abstractC34825nM103751b0 = abstractC34812a0.m103751b0();
                    c85642t.m269035e(key, value, abstractC34825nM103736M, abstractC34825nM103751b0);
                    try {
                        interfaceC79585m.m250887a(map, abstractC6655f, abstractC34812a0, c85642t);
                    } catch (Exception e14) {
                        m268995v(abstractC34812a0, e14, map, String.valueOf(key));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0069 A[EXC_TOP_SPLITTER, PHI: r5
  0x0069: PHI (r5v3 ij3.n<java.lang.Object>) = 
  (r5v2 ij3.n<java.lang.Object>)
  (r5v5 ij3.n<java.lang.Object>)
  (r5v5 ij3.n<java.lang.Object>)
  (r5v5 ij3.n<java.lang.Object>)
 binds: [B:27:0x004a, B:33:0x005d, B:35:0x0060, B:37:0x0066] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m269051P(java.util.Map<?, ?> r8, bj3.AbstractC6655f r9, ij3.AbstractC34812a0 r10, java.lang.Object r11) throws java.io.IOException {
        /*
            r7 = this;
            sj3.h r0 = r7.f353241l
            if (r0 == 0) goto L8
            r7.m269052Q(r8, r9, r10, r11)
            return
        L8:
            java.lang.Object r0 = yj3.C85643u.f353234v
            if (r0 != r11) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            java.util.Set r1 = r8.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            if (r3 != 0) goto L32
            ij3.j r4 = r7.f353237h
            ij3.d r5 = r7.f353235f
            ij3.n r4 = r10.m103736M(r4, r5)
            goto L3f
        L32:
            ak3.m$a r4 = r7.f353248s
            if (r4 == 0) goto L3d
            boolean r4 = r4.m3964b(r3)
            if (r4 == 0) goto L3d
            goto L17
        L3d:
            ij3.n<java.lang.Object> r4 = r7.f353239j
        L3f:
            java.lang.Object r2 = r2.getValue()
            if (r2 != 0) goto L4f
            boolean r5 = r7.f353247r
            if (r5 == 0) goto L4a
            goto L17
        L4a:
            ij3.n r5 = r10.m103751b0()
            goto L69
        L4f:
            ij3.n<java.lang.Object> r5 = r7.f353240k
            if (r5 != 0) goto L57
            ij3.n r5 = r7.m269039B(r10, r2)
        L57:
            if (r0 == 0) goto L60
            boolean r6 = r5.mo104079d(r10, r2)
            if (r6 == 0) goto L69
            goto L17
        L60:
            if (r11 == 0) goto L69
            boolean r6 = r11.equals(r2)
            if (r6 == 0) goto L69
            goto L17
        L69:
            r4.mo74322f(r3, r9, r10)     // Catch: java.lang.Exception -> L70
            r5.mo74322f(r2, r9, r10)     // Catch: java.lang.Exception -> L70
            goto L17
        L70:
            r2 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r7.m268995v(r10, r2, r8, r3)
            goto L17
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.C85643u.m269051P(java.util.Map, bj3.f, ij3.a0, java.lang.Object):void");
    }

    /* renamed from: Q */
    public void m269052Q(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, Object obj) throws IOException {
        AbstractC34825n<Object> abstractC34825nM103736M;
        AbstractC34825n<Object> abstractC34825nM103751b0;
        boolean z14 = f353234v == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                abstractC34825nM103736M = abstractC34812a0.m103736M(this.f353237h, this.f353235f);
            } else {
                C1268m.a aVar = this.f353248s;
                if (aVar == null || !aVar.m3964b(key)) {
                    abstractC34825nM103736M = this.f353239j;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                abstractC34825nM103751b0 = this.f353240k;
                if (abstractC34825nM103751b0 == null) {
                    abstractC34825nM103751b0 = m269039B(abstractC34812a0, value);
                }
                if (z14) {
                    if (!abstractC34825nM103751b0.mo104079d(abstractC34812a0, value)) {
                        abstractC34825nM103736M.mo74322f(key, abstractC6655f, abstractC34812a0);
                        abstractC34825nM103751b0.mo74331g(value, abstractC6655f, abstractC34812a0, this.f353241l);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    abstractC34825nM103736M.mo74322f(key, abstractC6655f, abstractC34812a0);
                    abstractC34825nM103751b0.mo74331g(value, abstractC6655f, abstractC34812a0, this.f353241l);
                }
            } else if (!this.f353247r) {
                abstractC34825nM103751b0 = abstractC34812a0.m103751b0();
                abstractC34825nM103736M.mo74322f(key, abstractC6655f, abstractC34812a0);
                try {
                    abstractC34825nM103751b0.mo74331g(value, abstractC6655f, abstractC34812a0, this.f353241l);
                } catch (Exception e14) {
                    m268995v(abstractC34812a0, e14, map, String.valueOf(key));
                }
            }
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo74331g(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        abstractC6655f.mo28906z(map);
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(map, EnumC6659j.START_OBJECT));
        m269054S(map, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    /* renamed from: S */
    public void m269054S(Map<?, ?> map, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        InterfaceC79585m interfaceC79585mM268992s;
        if (map.isEmpty()) {
            return;
        }
        if (this.f353249t || abstractC34812a0.m103767o0(EnumC34837z.ORDER_MAP_ENTRIES_BY_KEYS)) {
            map = m269041D(map, abstractC6655f, abstractC34812a0);
        }
        Map<?, ?> map2 = map;
        Object obj = this.f353245p;
        if (obj != null && (interfaceC79585mM268992s = m268992s(abstractC34812a0, obj, map2)) != null) {
            m269050O(map2, abstractC6655f, abstractC34812a0, interfaceC79585mM268992s, this.f353246q);
            return;
        }
        Object obj2 = this.f353246q;
        if (obj2 != null || this.f353247r) {
            m269051P(map2, abstractC6655f, abstractC34812a0, obj2);
            return;
        }
        AbstractC34825n<Object> abstractC34825n = this.f353240k;
        if (abstractC34825n != null) {
            m269048M(map2, abstractC6655f, abstractC34812a0, abstractC34825n);
        } else {
            m269047L(map2, abstractC6655f, abstractC34812a0);
        }
    }

    /* renamed from: T */
    public C85643u m269055T(Object obj, boolean z14) {
        if (obj == this.f353246q && z14 == this.f353247r) {
            return this;
        }
        m269058y("withContentInclusion");
        return new C85643u(this, this.f353241l, obj, z14);
    }

    /* renamed from: U */
    public C85643u m269056U(Object obj) {
        if (this.f353245p == obj) {
            return this;
        }
        m269058y("withFilterId");
        return new C85643u(this, obj, this.f353249t);
    }

    /* renamed from: V */
    public C85643u m269057V(InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n, AbstractC34825n<?> abstractC34825n2, Set<String> set, Set<String> set2, boolean z14) {
        m269058y("withResolved");
        C85643u c85643u = new C85643u(this, interfaceC34815d, abstractC34825n, abstractC34825n2, set, set2);
        return z14 != c85643u.f353249t ? new C85643u(c85643u, this.f353245p, z14) : c85643u;
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<?> abstractC34825nMo103778v0;
        AbstractC34825n<Object> abstractC34825nMo103778v02;
        boolean zBooleanValue;
        InterfaceC1160r.a aVarM3703f;
        Object objMo103842q;
        Boolean boolM3657e;
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        Object objM3851b = null;
        AbstractC60351j abstractC60351jMo103893a = interfaceC34815d == null ? null : interfaceC34815d.mo103893a();
        if (AbstractC85625j0.m268984j(abstractC60351jMo103893a, abstractC34813bM103748Y)) {
            Object objMo103853w = abstractC34813bM103748Y.mo103853w(abstractC60351jMo103893a);
            abstractC34825nMo103778v0 = objMo103853w != null ? abstractC34812a0.mo103778v0(abstractC60351jMo103893a, objMo103853w) : null;
            Object objMo103823g = abstractC34813bM103748Y.mo103823g(abstractC60351jMo103893a);
            abstractC34825nMo103778v02 = objMo103823g != null ? abstractC34812a0.mo103778v0(abstractC60351jMo103893a, objMo103823g) : null;
        } else {
            abstractC34825nMo103778v0 = null;
            abstractC34825nMo103778v02 = null;
        }
        if (abstractC34825nMo103778v02 == null) {
            abstractC34825nMo103778v02 = this.f353240k;
        }
        AbstractC34825n<?> abstractC34825nM268987n = m268987n(abstractC34812a0, interfaceC34815d, abstractC34825nMo103778v02);
        if (abstractC34825nM268987n == null && this.f353236g && !this.f353238i.m104027J()) {
            abstractC34825nM268987n = abstractC34812a0.m103732I(this.f353238i, interfaceC34815d);
        }
        AbstractC34825n<?> abstractC34825n = abstractC34825nM268987n;
        if (abstractC34825nMo103778v0 == null) {
            abstractC34825nMo103778v0 = this.f353239j;
        }
        AbstractC34825n<?> abstractC34825nM103734K = abstractC34825nMo103778v0 == null ? abstractC34812a0.m103734K(this.f353237h, interfaceC34815d) : abstractC34812a0.m103760k0(abstractC34825nMo103778v0, interfaceC34815d);
        Set<String> hashSet = this.f353243n;
        Set<String> hashSet2 = this.f353244o;
        boolean zMo103764m0 = false;
        if (AbstractC85625j0.m268984j(abstractC60351jMo103893a, abstractC34813bM103748Y)) {
            C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
            Set<String> setM3691h = abstractC34813bM103748Y.mo103796L(c34836yMo103761l, abstractC60351jMo103893a).m3691h();
            if (AbstractC85625j0.m268985l(setM3691h)) {
                hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                Iterator<String> it = setM3691h.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next());
                }
            }
            Set<String> setM3714e = abstractC34813bM103748Y.mo103799O(c34836yMo103761l, abstractC60351jMo103893a).m3714e();
            if (setM3714e != null) {
                hashSet2 = hashSet2 == null ? new HashSet<>() : new HashSet(hashSet2);
                Iterator<String> it4 = setM3714e.iterator();
                while (it4.hasNext()) {
                    hashSet2.add(it4.next());
                }
            }
            zBooleanValue = Boolean.TRUE.equals(abstractC34813bM103748Y.mo103808X(abstractC60351jMo103893a));
        } else {
            zBooleanValue = false;
        }
        Set<String> set = hashSet;
        Set<String> set2 = hashSet2;
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, Map.class);
        if (dVarM268990q != null && (boolM3657e = dVarM268990q.m3657e(InterfaceC1146k.a.WRITE_SORTED_MAP_ENTRIES)) != null) {
            zBooleanValue = boolM3657e.booleanValue();
        }
        C85643u c85643uM269057V = m269057V(interfaceC34815d, abstractC34825nM103734K, abstractC34825n, set, set2, zBooleanValue);
        if (abstractC60351jMo103893a != null && (objMo103842q = abstractC34813bM103748Y.mo103842q(abstractC60351jMo103893a)) != null) {
            c85643uM269057V = c85643uM269057V.m269056U(objMo103842q);
        }
        InterfaceC1160r.b bVarM268991r = m268991r(abstractC34812a0, interfaceC34815d, Map.class);
        if (bVarM268991r == null || (aVarM3703f = bVarM268991r.m3703f()) == InterfaceC1160r.a.USE_DEFAULTS) {
            return c85643uM269057V;
        }
        int i14 = a.f353250a[aVarM3703f.ordinal()];
        if (i14 == 1) {
            objM3851b = C1260e.m3851b(this.f353238i);
            if (objM3851b != null && objM3851b.getClass().isArray()) {
                objM3851b = C1258c.m3833a(objM3851b);
            }
        } else if (i14 != 2) {
            if (i14 != 3) {
                if (i14 == 4) {
                    objM3851b = abstractC34812a0.mo103762l0(null, bVarM268991r.m3702e());
                    if (objM3851b != null) {
                        zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
                    }
                } else if (i14 == 5) {
                }
                return c85643uM269057V.m269055T(objM3851b, zMo103764m0);
            }
            objM3851b = f353234v;
        } else if (this.f353238i.mo49469b()) {
            objM3851b = f353234v;
        }
        zMo103764m0 = true;
        return c85643uM269057V.m269055T(objM3851b, zMo103764m0);
    }

    /* renamed from: y */
    public void m269058y(String str) {
        C1263h.m3907n0(C85643u.class, this, str);
    }

    /* renamed from: z */
    public final AbstractC34825n<Object> m269059z(AbstractC83057k abstractC83057k, AbstractC34821j abstractC34821j, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262247g = abstractC83057k.m262247g(abstractC34821j, abstractC34812a0, this.f353235f);
        AbstractC83057k abstractC83057k2 = dVarM262247g.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f353242m = abstractC83057k2;
        }
        return dVarM262247g.f342756a;
    }

    public C85643u(C85643u c85643u, InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n, AbstractC34825n<?> abstractC34825n2, Set<String> set, Set<String> set2) {
        super(Map.class, false);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f353243n = set;
        this.f353244o = set2;
        this.f353237h = c85643u.f353237h;
        this.f353238i = c85643u.f353238i;
        this.f353236g = c85643u.f353236g;
        this.f353241l = c85643u.f353241l;
        this.f353239j = abstractC34825n;
        this.f353240k = abstractC34825n2;
        this.f353242m = AbstractC83057k.m262241c();
        this.f353235f = interfaceC34815d;
        this.f353245p = c85643u.f353245p;
        this.f353249t = c85643u.f353249t;
        this.f353246q = c85643u.f353246q;
        this.f353247r = c85643u.f353247r;
        this.f353248s = C1268m.m3960a(set, set2);
    }

    public C85643u(C85643u c85643u, AbstractC68912h abstractC68912h, Object obj, boolean z14) {
        super(Map.class, false);
        this.f353243n = c85643u.f353243n;
        this.f353244o = c85643u.f353244o;
        this.f353237h = c85643u.f353237h;
        this.f353238i = c85643u.f353238i;
        this.f353236g = c85643u.f353236g;
        this.f353241l = abstractC68912h;
        this.f353239j = c85643u.f353239j;
        this.f353240k = c85643u.f353240k;
        this.f353242m = c85643u.f353242m;
        this.f353235f = c85643u.f353235f;
        this.f353245p = c85643u.f353245p;
        this.f353249t = c85643u.f353249t;
        this.f353246q = obj;
        this.f353247r = z14;
        this.f353248s = c85643u.f353248s;
    }

    public C85643u(C85643u c85643u, Object obj, boolean z14) {
        super(Map.class, false);
        this.f353243n = c85643u.f353243n;
        this.f353244o = c85643u.f353244o;
        this.f353237h = c85643u.f353237h;
        this.f353238i = c85643u.f353238i;
        this.f353236g = c85643u.f353236g;
        this.f353241l = c85643u.f353241l;
        this.f353239j = c85643u.f353239j;
        this.f353240k = c85643u.f353240k;
        this.f353242m = AbstractC83057k.m262241c();
        this.f353235f = c85643u.f353235f;
        this.f353245p = obj;
        this.f353249t = z14;
        this.f353246q = c85643u.f353246q;
        this.f353247r = c85643u.f353247r;
        this.f353248s = c85643u.f353248s;
    }
}
