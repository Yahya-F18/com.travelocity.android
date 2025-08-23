package wj3;

import aj3.InterfaceC1146k;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1162s;
import ak3.C1258c;
import ak3.C1260e;
import ak3.C1263h;
import ak3.C1280y;
import ak3.InterfaceC1265j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34827p;
import ij3.EnumC34837z;
import ij3.InterfaceC34824m;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import jj3.InterfaceC37010f;
import kj3.C40610p;
import oj3.C57825g;
import pj3.AbstractC60335b;
import pj3.AbstractC60351j;
import pj3.C60339d;
import pj3.C60360r;
import sj3.AbstractC68912h;
import sj3.C68906b;
import sj3.InterfaceC68911g;
import xj3.C83051e;
import xj3.C83053g;
import xj3.C83054h;
import xj3.C83059m;
import yj3.C85609b0;
import yj3.C85610c;
import yj3.C85613d0;
import yj3.C85614e;
import yj3.C85615e0;
import yj3.C85617f0;
import yj3.C85618g;
import yj3.C85620h;
import yj3.C85624j;
import yj3.C85626k;
import yj3.C85627k0;
import yj3.C85629l0;
import yj3.C85630m;
import yj3.C85631m0;
import yj3.C85632n;
import yj3.C85633n0;
import yj3.C85636p;
import yj3.C85637p0;
import yj3.C85638q;
import yj3.C85640r;
import yj3.C85641s;
import yj3.C85643u;
import yj3.C85645w;
import yj3.C85646x;
import yj3.C85647y;
import zj3.C87914a;
import zj3.C87917d;
import zj3.C87918e;
import zj3.C87920g;
import zj3.C87921h;
import zj3.C87923j;
import zj3.C87928o;

/* compiled from: BasicSerializerFactory.java */
/* renamed from: wj3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC79574b extends AbstractC79589q implements Serializable {

    /* renamed from: e */
    public static final HashMap<String, AbstractC34825n<?>> f328389e;

    /* renamed from: f */
    public static final HashMap<String, Class<? extends AbstractC34825n<?>>> f328390f;

    /* renamed from: d */
    public final C40610p f328391d;

    /* compiled from: BasicSerializerFactory.java */
    /* renamed from: wj3.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f328392a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f328393b;

        static {
            int[] iArr = new int[InterfaceC1160r.a.values().length];
            f328393b = iArr;
            try {
                iArr[InterfaceC1160r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f328393b[InterfaceC1160r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f328393b[InterfaceC1160r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f328393b[InterfaceC1160r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f328393b[InterfaceC1160r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f328393b[InterfaceC1160r.a.USE_DEFAULTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[InterfaceC1146k.c.values().length];
            f328392a = iArr2;
            try {
                iArr2[InterfaceC1146k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f328392a[InterfaceC1146k.c.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f328392a[InterfaceC1146k.c.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        HashMap<String, Class<? extends AbstractC34825n<?>>> map = new HashMap<>();
        HashMap<String, AbstractC34825n<?>> map2 = new HashMap<>();
        map2.put(String.class.getName(), new C85627k0());
        C85633n0 c85633n0 = C85633n0.f353213f;
        map2.put(StringBuffer.class.getName(), c85633n0);
        map2.put(StringBuilder.class.getName(), c85633n0);
        map2.put(Character.class.getName(), c85633n0);
        map2.put(Character.TYPE.getName(), c85633n0);
        C85646x.m269063a(map2);
        map2.put(Boolean.TYPE.getName(), new C85614e(true));
        map2.put(Boolean.class.getName(), new C85614e(false));
        map2.put(BigInteger.class.getName(), new C85645w(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new C85645w(BigDecimal.class));
        map2.put(Calendar.class.getName(), C85620h.f353199i);
        map2.put(Date.class.getName(), C85626k.f353207i);
        for (Map.Entry<Class<?>, Object> entry : C85617f0.m268965a()) {
            Object value = entry.getValue();
            if (value instanceof AbstractC34825n) {
                map2.put(entry.getKey().getName(), (AbstractC34825n) value);
            } else {
                map.put(entry.getKey().getName(), (Class) value);
            }
        }
        map.put(C1280y.class.getName(), C85637p0.class);
        f328389e = map2;
        f328390f = map;
    }

    public AbstractC79574b(C40610p c40610p) {
        this.f328391d = c40610p == null ? new C40610p() : c40610p;
    }

    /* renamed from: A */
    public Object m250759A(C34836y c34836y, AbstractC34814c abstractC34814c) {
        return c34836y.m121997g().mo103842q(abstractC34814c.mo103885s());
    }

    /* renamed from: B */
    public AbstractC34825n<?> m250760B(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        return C57825g.f229962i.m180909c(abstractC34812a0.mo103761l(), abstractC34821j, abstractC34814c);
    }

    /* renamed from: C */
    public AbstractC34825n<?> m250761C(AbstractC34812a0 abstractC34812a0, C87923j c87923j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104048i = c87923j.mo104048i();
        AbstractC68912h abstractC68912hMo250771c = (AbstractC68912h) abstractC34821jMo104048i.m104057u();
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        if (abstractC68912hMo250771c == null) {
            abstractC68912hMo250771c = mo250771c(c34836yMo103761l, abstractC34821jMo104048i);
        }
        AbstractC68912h abstractC68912h = abstractC68912hMo250771c;
        AbstractC34825n<Object> abstractC34825n = (AbstractC34825n) abstractC34821jMo104048i.m104058v();
        Iterator<InterfaceC79590r> it = mo250791x().iterator();
        while (it.hasNext()) {
            C87923j c87923j2 = c87923j;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC34825n<?> abstractC34825nMo250899a = it.next().mo250899a(c34836yMo103761l, c87923j2, abstractC34814c2, abstractC68912h, abstractC34825n);
            if (abstractC34825nMo250899a != null) {
                return abstractC34825nMo250899a;
            }
            c87923j = c87923j2;
            abstractC34814c = abstractC34814c2;
        }
        C87923j c87923j3 = c87923j;
        AbstractC34814c abstractC34814c3 = abstractC34814c;
        if (c87923j3.m104032O(AtomicReference.class)) {
            return m250780m(abstractC34812a0, c87923j3, abstractC34814c3, z14, abstractC68912h, abstractC34825n);
        }
        return null;
    }

    /* renamed from: D */
    public final AbstractC34825n<?> m250762D(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (Iterator.class.isAssignableFrom(clsM104054r)) {
            AbstractC34821j[] abstractC34821jArrM276595M = c34836y.m121984A().m276595M(abstractC34821j, Iterator.class);
            return m250788u(c34836y, abstractC34821j, abstractC34814c, z14, (abstractC34821jArrM276595M == null || abstractC34821jArrM276595M.length != 1) ? C87928o.m276583Q() : abstractC34821jArrM276595M[0]);
        }
        if (Iterable.class.isAssignableFrom(clsM104054r)) {
            AbstractC34821j[] abstractC34821jArrM276595M2 = c34836y.m121984A().m276595M(abstractC34821j, Iterable.class);
            return m250787t(c34836y, abstractC34821j, abstractC34814c, z14, (abstractC34821jArrM276595M2 == null || abstractC34821jArrM276595M2.length != 1) ? C87928o.m276583Q() : abstractC34821jArrM276595M2[0]);
        }
        if (CharSequence.class.isAssignableFrom(clsM104054r)) {
            return C85633n0.f353213f;
        }
        return null;
    }

    /* renamed from: E */
    public final AbstractC34825n<?> m250763E(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        if (InterfaceC34824m.class.isAssignableFrom(abstractC34821j.m104054r())) {
            return C85609b0.f353174f;
        }
        AbstractC60351j abstractC60351jMo103876j = abstractC34814c.mo103876j();
        if (abstractC60351jMo103876j == null) {
            return null;
        }
        if (abstractC34812a0.m103725B()) {
            C1263h.m3892g(abstractC60351jMo103876j.mo188378n(), abstractC34812a0.m103766n0(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        AbstractC34821j abstractC34821jMo188297f = abstractC60351jMo103876j.mo188297f();
        AbstractC34825n<Object> abstractC34825nM250766H = m250766H(abstractC34812a0, abstractC60351jMo103876j);
        if (abstractC34825nM250766H == null) {
            abstractC34825nM250766H = (AbstractC34825n) abstractC34821jMo188297f.m104058v();
        }
        AbstractC68912h abstractC68912hMo250771c = (AbstractC68912h) abstractC34821jMo188297f.m104057u();
        if (abstractC68912hMo250771c == null) {
            abstractC68912hMo250771c = mo250771c(abstractC34812a0.mo103761l(), abstractC34821jMo188297f);
        }
        return new C85641s(abstractC60351jMo103876j, abstractC68912hMo250771c, abstractC34825nM250766H);
    }

    /* renamed from: F */
    public final AbstractC34825n<?> m250764F(AbstractC34821j abstractC34821j, C34836y c34836y, AbstractC34814c abstractC34814c, boolean z14) {
        Class<? extends AbstractC34825n<?>> cls;
        String name = abstractC34821j.m104054r().getName();
        AbstractC34825n<?> abstractC34825n = f328389e.get(name);
        return (abstractC34825n != null || (cls = f328390f.get(name)) == null) ? abstractC34825n : (AbstractC34825n) C1263h.m3902l(cls, false);
    }

    /* renamed from: G */
    public final AbstractC34825n<?> m250765G(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        if (abstractC34821j.m104024G()) {
            return m250784q(abstractC34812a0.mo103761l(), abstractC34821j, abstractC34814c);
        }
        Class<?> clsM104054r = abstractC34821j.m104054r();
        AbstractC34825n<?> abstractC34825nM250760B = m250760B(abstractC34812a0, abstractC34821j, abstractC34814c, z14);
        if (abstractC34825nM250760B != null) {
            return abstractC34825nM250760B;
        }
        if (Calendar.class.isAssignableFrom(clsM104054r)) {
            return C85620h.f353199i;
        }
        if (Date.class.isAssignableFrom(clsM104054r)) {
            return C85626k.f353207i;
        }
        if (Map.Entry.class.isAssignableFrom(clsM104054r)) {
            AbstractC34821j abstractC34821jMo104046g = abstractC34821j.mo104046g(Map.Entry.class);
            return m250789v(abstractC34812a0, abstractC34821j, abstractC34814c, z14, abstractC34821jMo104046g.m104045f(0), abstractC34821jMo104046g.m104045f(1));
        }
        if (ByteBuffer.class.isAssignableFrom(clsM104054r)) {
            return new C85618g();
        }
        if (InetAddress.class.isAssignableFrom(clsM104054r)) {
            return new C85636p();
        }
        if (InetSocketAddress.class.isAssignableFrom(clsM104054r)) {
            return new C85638q();
        }
        if (TimeZone.class.isAssignableFrom(clsM104054r)) {
            return new C85629l0();
        }
        if (Charset.class.isAssignableFrom(clsM104054r)) {
            return C85633n0.f353213f;
        }
        if (!Number.class.isAssignableFrom(clsM104054r)) {
            if (ClassLoader.class.isAssignableFrom(clsM104054r)) {
                return new C85631m0(abstractC34821j);
            }
            return null;
        }
        int i14 = a.f328392a[abstractC34814c.mo103873g(null).m3661i().ordinal()];
        if (i14 == 1) {
            return C85633n0.f353213f;
        }
        if (i14 == 2 || i14 == 3) {
            return null;
        }
        return C85645w.f353252g;
    }

    /* renamed from: H */
    public AbstractC34825n<Object> m250766H(AbstractC34812a0 abstractC34812a0, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103810Z = abstractC34812a0.m103748Y().mo103810Z(abstractC60335b);
        if (objMo103810Z == null) {
            return null;
        }
        return m250793z(abstractC34812a0, abstractC60335b, abstractC34812a0.mo103778v0(abstractC60335b, objMo103810Z));
    }

    /* renamed from: I */
    public boolean m250767I(Class<?> cls) {
        return RandomAccess.class.isAssignableFrom(cls);
    }

    /* renamed from: J */
    public boolean m250768J(C34836y c34836y, AbstractC34814c abstractC34814c, AbstractC68912h abstractC68912h) {
        if (abstractC68912h != null) {
            return false;
        }
        InterfaceC37010f.b bVarMo103809Y = c34836y.m121997g().mo103809Y(abstractC34814c.mo103885s());
        return (bVarMo103809Y == null || bVarMo103809Y == InterfaceC37010f.b.DEFAULT_TYPING) ? c34836y.m121989F(EnumC34827p.USE_STATIC_TYPING) : bVarMo103809Y == InterfaceC37010f.b.STATIC;
    }

    /* renamed from: K */
    public abstract AbstractC79589q mo250769K(C40610p c40610p);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f A[PHI: r2
  0x007f: PHI (r2v4 ij3.n<java.lang.Object>) = (r2v3 ij3.n<java.lang.Object>), (r2v6 ij3.n<java.lang.Object>) binds: [B:13:0x003a, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // wj3.AbstractC79589q
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<java.lang.Object> mo250770a(ij3.AbstractC34812a0 r7, ij3.AbstractC34821j r8, ij3.AbstractC34825n<java.lang.Object> r9) throws java.lang.SecurityException, com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r6 = this;
            ij3.y r0 = r7.mo103761l()
            ij3.c r1 = r0.m104208j0(r8)
            kj3.p r2 = r6.f328391d
            boolean r2 = r2.m122034a()
            r3 = 0
            if (r2 == 0) goto L2f
            kj3.p r2 = r6.f328391d
            java.lang.Iterable r2 = r2.m122036c()
            java.util.Iterator r2 = r2.iterator()
            r4 = r3
        L1c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L30
            java.lang.Object r4 = r2.next()
            wj3.r r4 = (wj3.InterfaceC79590r) r4
            ij3.n r4 = r4.mo237496d(r0, r8, r1)
            if (r4 == 0) goto L1c
            goto L30
        L2f:
            r4 = r3
        L30:
            if (r4 != 0) goto L81
            pj3.d r2 = r1.mo103885s()
            ij3.n r2 = r6.m250778j(r7, r2)
            if (r2 != 0) goto L7f
            if (r9 != 0) goto L82
            java.lang.Class r2 = r8.m104054r()
            r4 = 0
            ij3.n r2 = yj3.AbstractC85621h0.m268975b(r0, r2, r4)
            if (r2 != 0) goto L7f
            pj3.j r2 = r1.mo103875i()
            if (r2 != 0) goto L53
            pj3.j r2 = r1.mo103876j()
        L53:
            if (r2 == 0) goto L76
            ij3.j r4 = r2.mo188297f()
            ij3.n r7 = r6.mo250770a(r7, r4, r9)
            boolean r9 = r0.m121993b()
            if (r9 == 0) goto L70
            java.lang.reflect.Member r9 = r2.mo188378n()
            ij3.p r4 = ij3.EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r4 = r0.m121989F(r4)
            ak3.C1263h.m3892g(r9, r4)
        L70:
            yj3.s r9 = new yj3.s
            r9.<init>(r2, r3, r7)
            goto L82
        L76:
            java.lang.Class r7 = r8.m104054r()
            ij3.n r9 = yj3.AbstractC85621h0.m268974a(r0, r7)
            goto L82
        L7f:
            r9 = r2
            goto L82
        L81:
            r9 = r4
        L82:
            kj3.p r7 = r6.f328391d
            boolean r7 = r7.m122035b()
            if (r7 == 0) goto La5
            kj3.p r6 = r6.f328391d
            java.lang.Iterable r6 = r6.m122037d()
            java.util.Iterator r6 = r6.iterator()
        L94:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto La5
            java.lang.Object r7 = r6.next()
            wj3.g r7 = (wj3.AbstractC79579g) r7
            ij3.n r9 = r7.m250863f(r0, r8, r1, r9)
            goto L94
        La5:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wj3.AbstractC79574b.mo250770a(ij3.a0, ij3.j, ij3.n):ij3.n");
    }

    @Override // wj3.AbstractC79589q
    /* renamed from: c */
    public AbstractC68912h mo250771c(C34836y c34836y, AbstractC34821j abstractC34821j) {
        Collection<C68906b> collectionMo215287a;
        C60339d c60339dMo103885s = c34836y.m121987D(abstractC34821j.m104054r()).mo103885s();
        InterfaceC68911g<?> interfaceC68911gMo103818d0 = c34836y.m121997g().mo103818d0(c34836y, c60339dMo103885s, abstractC34821j);
        if (interfaceC68911gMo103818d0 == null) {
            interfaceC68911gMo103818d0 = c34836y.m122009t(abstractC34821j);
            collectionMo215287a = null;
        } else {
            collectionMo215287a = c34836y.m122027W().mo215287a(c34836y, c60339dMo103885s);
        }
        if (interfaceC68911gMo103818d0 == null) {
            return null;
        }
        return interfaceC68911gMo103818d0.mo215315f(c34836y, abstractC34821j, collectionMo215287a);
    }

    @Override // wj3.AbstractC79589q
    /* renamed from: d */
    public final AbstractC79589q mo250772d(InterfaceC79590r interfaceC79590r) {
        return mo250769K(this.f328391d.m122039f(interfaceC79590r));
    }

    @Override // wj3.AbstractC79589q
    /* renamed from: e */
    public final AbstractC79589q mo250773e(InterfaceC79590r interfaceC79590r) {
        return mo250769K(this.f328391d.m122040g(interfaceC79590r));
    }

    @Override // wj3.AbstractC79589q
    /* renamed from: f */
    public final AbstractC79589q mo250774f(AbstractC79579g abstractC79579g) {
        return mo250769K(this.f328391d.m122041h(abstractC79579g));
    }

    /* renamed from: g */
    public C85643u m250775g(AbstractC34812a0 abstractC34812a0, AbstractC34814c abstractC34814c, C85643u c85643u) throws JsonMappingException {
        AbstractC34821j abstractC34821jM269044I = c85643u.m269044I();
        InterfaceC1160r.b bVarM250777i = m250777i(abstractC34812a0, abstractC34814c, abstractC34821jM269044I, Map.class);
        InterfaceC1160r.a aVarM3703f = bVarM250777i == null ? InterfaceC1160r.a.USE_DEFAULTS : bVarM250777i.m3703f();
        Object objM3851b = null;
        boolean zMo103764m0 = true;
        if (aVarM3703f == InterfaceC1160r.a.USE_DEFAULTS || aVarM3703f == InterfaceC1160r.a.ALWAYS) {
            return !abstractC34812a0.m103767o0(EnumC34837z.WRITE_NULL_MAP_VALUES) ? c85643u.m269055T(null, true) : c85643u;
        }
        int i14 = a.f328393b[aVarM3703f.ordinal()];
        if (i14 == 1) {
            objM3851b = C1260e.m3851b(abstractC34821jM269044I);
            if (objM3851b != null && objM3851b.getClass().isArray()) {
                objM3851b = C1258c.m3833a(objM3851b);
            }
        } else if (i14 != 2) {
            if (i14 == 3) {
                objM3851b = C85643u.f353234v;
            } else if (i14 == 4 && (objM3851b = abstractC34812a0.mo103762l0(null, bVarM250777i.m3702e())) != null) {
                zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
            }
        } else if (abstractC34821jM269044I.mo49469b()) {
            objM3851b = C85643u.f353234v;
        }
        return c85643u.m269055T(objM3851b, zMo103764m0);
    }

    /* renamed from: h */
    public AbstractC34825n<Object> m250776h(AbstractC34812a0 abstractC34812a0, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103823g = abstractC34812a0.m103748Y().mo103823g(abstractC60335b);
        if (objMo103823g != null) {
            return abstractC34812a0.mo103778v0(abstractC60335b, objMo103823g);
        }
        return null;
    }

    /* renamed from: i */
    public InterfaceC1160r.b m250777i(AbstractC34812a0 abstractC34812a0, AbstractC34814c abstractC34814c, AbstractC34821j abstractC34821j, Class<?> cls) throws JsonMappingException {
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        InterfaceC1160r.b bVarM122007r = c34836yMo103761l.m122007r(cls, abstractC34814c.mo103881o(c34836yMo103761l.m122023S()));
        InterfaceC1160r.b bVarM122007r2 = c34836yMo103761l.m122007r(abstractC34821j.m104054r(), null);
        if (bVarM122007r2 != null) {
            int i14 = a.f328393b[bVarM122007r2.m3705h().ordinal()];
            if (i14 == 4) {
                return bVarM122007r.m3706l(bVarM122007r2.m3702e());
            }
            if (i14 != 6) {
                return bVarM122007r.m3707m(bVarM122007r2.m3705h());
            }
        }
        return bVarM122007r;
    }

    /* renamed from: j */
    public AbstractC34825n<Object> m250778j(AbstractC34812a0 abstractC34812a0, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103853w = abstractC34812a0.m103748Y().mo103853w(abstractC60335b);
        if (objMo103853w != null) {
            return abstractC34812a0.mo103778v0(abstractC60335b, objMo103853w);
        }
        return null;
    }

    /* renamed from: l */
    public AbstractC34825n<?> m250779l(AbstractC34812a0 abstractC34812a0, C87914a c87914a, AbstractC34814c abstractC34814c, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) throws JsonMappingException {
        C87914a c87914a2;
        AbstractC34814c abstractC34814c2;
        AbstractC68912h abstractC68912h2;
        AbstractC34825n<Object> abstractC34825n2;
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        Iterator<InterfaceC79590r> it = mo250791x().iterator();
        AbstractC34825n<?> abstractC34825nM250859b = null;
        while (true) {
            if (!it.hasNext()) {
                c87914a2 = c87914a;
                abstractC34814c2 = abstractC34814c;
                abstractC68912h2 = abstractC68912h;
                abstractC34825n2 = abstractC34825n;
                break;
            }
            c87914a2 = c87914a;
            abstractC34814c2 = abstractC34814c;
            abstractC68912h2 = abstractC68912h;
            abstractC34825n2 = abstractC34825n;
            abstractC34825nM250859b = it.next().mo237497e(c34836yMo103761l, c87914a2, abstractC34814c2, abstractC68912h2, abstractC34825n2);
            if (abstractC34825nM250859b != null) {
                break;
            }
            c87914a = c87914a2;
            abstractC34814c = abstractC34814c2;
            abstractC68912h = abstractC68912h2;
            abstractC34825n = abstractC34825n2;
        }
        if (abstractC34825nM250859b == null) {
            Class<?> clsM104054r = c87914a2.m104054r();
            if (abstractC34825n2 == null || C1263h.m3868O(abstractC34825n2)) {
                abstractC34825nM250859b = String[].class == clsM104054r ? C83059m.f342771j : C85613d0.m268936a(clsM104054r);
            }
            if (abstractC34825nM250859b == null) {
                abstractC34825nM250859b = new C85647y(c87914a2.mo104048i(), z14, abstractC68912h2, abstractC34825n2);
            }
        }
        if (this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it4 = this.f328391d.m122037d().iterator();
            while (it4.hasNext()) {
                abstractC34825nM250859b = it4.next().m250859b(c34836yMo103761l, c87914a2, abstractC34814c2, abstractC34825nM250859b);
            }
        }
        return abstractC34825nM250859b;
    }

    /* renamed from: m */
    public AbstractC34825n<?> m250780m(AbstractC34812a0 abstractC34812a0, C87923j c87923j, AbstractC34814c abstractC34814c, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) throws JsonMappingException {
        boolean zMo103764m0;
        AbstractC34821j abstractC34821jMo49468a = c87923j.mo49468a();
        InterfaceC1160r.b bVarM250777i = m250777i(abstractC34812a0, abstractC34814c, abstractC34821jMo49468a, AtomicReference.class);
        InterfaceC1160r.a aVarM3703f = bVarM250777i == null ? InterfaceC1160r.a.USE_DEFAULTS : bVarM250777i.m3703f();
        Object objM3851b = null;
        if (aVarM3703f == InterfaceC1160r.a.USE_DEFAULTS || aVarM3703f == InterfaceC1160r.a.ALWAYS) {
            zMo103764m0 = false;
        } else {
            int i14 = a.f328393b[aVarM3703f.ordinal()];
            zMo103764m0 = true;
            if (i14 == 1) {
                objM3851b = C1260e.m3851b(abstractC34821jMo49468a);
                if (objM3851b != null && objM3851b.getClass().isArray()) {
                    objM3851b = C1258c.m3833a(objM3851b);
                }
            } else if (i14 != 2) {
                if (i14 == 3) {
                    objM3851b = C85643u.f353234v;
                } else if (i14 == 4 && (objM3851b = abstractC34812a0.mo103762l0(null, bVarM250777i.m3702e())) != null) {
                    zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
                }
            } else if (abstractC34821jMo49468a.mo49469b()) {
                objM3851b = C85643u.f353234v;
            }
        }
        return new C85610c(c87923j, z14, abstractC68912h, abstractC34825n).mo268913C(objM3851b, zMo103764m0);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> m250781n(ij3.AbstractC34812a0 r9, zj3.C87918e r10, ij3.AbstractC34814c r11, boolean r12, sj3.AbstractC68912h r13, ij3.AbstractC34825n<java.lang.Object> r14) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r8 = this;
            ij3.y r1 = r9.mo103761l()
            java.lang.Iterable r0 = r8.mo250791x()
            java.util.Iterator r6 = r0.iterator()
            r7 = 0
            r0 = r7
        Le:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r0 = r6.next()
            wj3.r r0 = (wj3.InterfaceC79590r) r0
            r2 = r10
            r3 = r11
            r4 = r13
            r5 = r14
            ij3.n r0 = r0.mo237499g(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L25
            goto L2e
        L25:
            r10 = r2
            r11 = r3
            r13 = r4
            r14 = r5
            goto Le
        L2a:
            r2 = r10
            r3 = r11
            r4 = r13
            r5 = r14
        L2e:
            if (r0 != 0) goto L9a
            ij3.n r0 = r8.m250763E(r9, r2, r3)
            if (r0 != 0) goto L9a
            aj3.k$d r9 = r3.mo103873g(r7)
            aj3.k$c r9 = r9.m3661i()
            aj3.k$c r10 = aj3.InterfaceC1146k.c.OBJECT
            if (r9 != r10) goto L43
            return r7
        L43:
            java.lang.Class r9 = r2.m104054r()
            java.lang.Class<java.util.EnumSet> r10 = java.util.EnumSet.class
            boolean r10 = r10.isAssignableFrom(r9)
            if (r10 == 0) goto L60
            ij3.j r9 = r2.mo104048i()
            boolean r10 = r9.m104023F()
            if (r10 != 0) goto L5a
            goto L5b
        L5a:
            r7 = r9
        L5b:
            ij3.n r0 = r8.m250785r(r7)
            goto L9a
        L60:
            ij3.j r10 = r2.mo104048i()
            java.lang.Class r10 = r10.m104054r()
            boolean r9 = r8.m250767I(r9)
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            if (r9 == 0) goto L85
            if (r10 != r11) goto L7c
            boolean r9 = ak3.C1263h.m3868O(r5)
            if (r9 == 0) goto L90
            xj3.f r9 = xj3.C83052f.f342728g
        L7a:
            r0 = r9
            goto L90
        L7c:
            ij3.j r9 = r2.mo104048i()
            wj3.h r9 = r8.m250786s(r9, r12, r4, r5)
            goto L7a
        L85:
            if (r10 != r11) goto L90
            boolean r9 = ak3.C1263h.m3868O(r5)
            if (r9 == 0) goto L90
            xj3.n r9 = xj3.C83060n.f342773g
            goto L7a
        L90:
            if (r0 != 0) goto L9a
            ij3.j r9 = r2.mo104048i()
            wj3.h r0 = r8.m250782o(r9, r12, r4, r5)
        L9a:
            kj3.p r9 = r8.f328391d
            boolean r9 = r9.m122035b()
            if (r9 == 0) goto Lbd
            kj3.p r8 = r8.f328391d
            java.lang.Iterable r8 = r8.m122037d()
            java.util.Iterator r8 = r8.iterator()
        Lac:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lbd
            java.lang.Object r9 = r8.next()
            wj3.g r9 = (wj3.AbstractC79579g) r9
            ij3.n r0 = r9.m250861d(r1, r2, r3, r0)
            goto Lac
        Lbd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wj3.AbstractC79574b.m250781n(ij3.a0, zj3.e, ij3.c, boolean, sj3.h, ij3.n):ij3.n");
    }

    /* renamed from: o */
    public AbstractC79580h<?> m250782o(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        return new C85624j(abstractC34821j, z14, abstractC68912h, abstractC34825n);
    }

    /* renamed from: p */
    public AbstractC34825n<?> m250783p(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14) throws JsonMappingException {
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        if (!z14 && abstractC34821j.m104035R() && (!abstractC34821j.mo104022E() || !abstractC34821j.mo104048i().m104027J())) {
            z14 = true;
        }
        AbstractC68912h abstractC68912hMo250771c = mo250771c(c34836yMo103761l, abstractC34821j.mo104048i());
        if (abstractC68912hMo250771c != null) {
            z14 = false;
        }
        boolean z15 = z14;
        AbstractC34825n<Object> abstractC34825nM250776h = m250776h(abstractC34812a0, abstractC34814c.mo103885s());
        AbstractC34825n<?> abstractC34825nM250860c = null;
        if (abstractC34821j.mo104028K()) {
            C87920g c87920g = (C87920g) abstractC34821j;
            AbstractC34825n<Object> abstractC34825nM250778j = m250778j(abstractC34812a0, abstractC34814c.mo103885s());
            if (c87920g instanceof C87921h) {
                return m250790w(abstractC34812a0, (C87921h) c87920g, abstractC34814c, z15, abstractC34825nM250778j, abstractC68912hMo250771c, abstractC34825nM250776h);
            }
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            Iterator<InterfaceC79590r> it = mo250791x().iterator();
            while (it.hasNext()) {
                AbstractC34814c abstractC34814c3 = abstractC34814c2;
                abstractC34825nM250860c = it.next().mo237495c(c34836yMo103761l, c87920g, abstractC34814c3, abstractC34825nM250778j, abstractC68912hMo250771c, abstractC34825nM250776h);
                abstractC34814c2 = abstractC34814c3;
                if (abstractC34825nM250860c != null) {
                    break;
                }
            }
            if (abstractC34825nM250860c == null) {
                abstractC34825nM250860c = m250763E(abstractC34812a0, abstractC34821j, abstractC34814c2);
            }
            if (abstractC34825nM250860c != null && this.f328391d.m122035b()) {
                Iterator<AbstractC79579g> it4 = this.f328391d.m122037d().iterator();
                while (it4.hasNext()) {
                    abstractC34825nM250860c = it4.next().m250864g(c34836yMo103761l, c87920g, abstractC34814c2, abstractC34825nM250860c);
                }
            }
            return abstractC34825nM250860c;
        }
        AbstractC34814c abstractC34814c4 = abstractC34814c;
        if (!abstractC34821j.mo104020C()) {
            if (abstractC34821j.mo104019B()) {
                return m250779l(abstractC34812a0, (C87914a) abstractC34821j, abstractC34814c4, z15, abstractC68912hMo250771c, abstractC34825nM250776h);
            }
            return null;
        }
        C87917d c87917d = (C87917d) abstractC34821j;
        if (c87917d instanceof C87918e) {
            return m250781n(abstractC34812a0, (C87918e) c87917d, abstractC34814c4, z15, abstractC68912hMo250771c, abstractC34825nM250776h);
        }
        Iterator<InterfaceC79590r> it5 = mo250791x().iterator();
        while (it5.hasNext()) {
            AbstractC34814c abstractC34814c5 = abstractC34814c4;
            abstractC34825nM250860c = it5.next().mo237498f(c34836yMo103761l, c87917d, abstractC34814c5, abstractC68912hMo250771c, abstractC34825nM250776h);
            abstractC34814c4 = abstractC34814c5;
            if (abstractC34825nM250860c != null) {
                break;
            }
        }
        if (abstractC34825nM250860c == null) {
            abstractC34825nM250860c = m250763E(abstractC34812a0, abstractC34821j, abstractC34814c4);
        }
        if (abstractC34825nM250860c != null && this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it6 = this.f328391d.m122037d().iterator();
            while (it6.hasNext()) {
                abstractC34825nM250860c = it6.next().m250860c(c34836yMo103761l, c87917d, abstractC34814c4, abstractC34825nM250860c);
            }
        }
        return abstractC34825nM250860c;
    }

    /* renamed from: q */
    public AbstractC34825n<?> m250784q(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        InterfaceC1146k.d dVarMo103873g = abstractC34814c.mo103873g(null);
        if (dVarMo103873g.m3661i() == InterfaceC1146k.c.OBJECT) {
            ((C60360r) abstractC34814c).m188548N("declaringClass");
            return null;
        }
        AbstractC34825n<?> abstractC34825nM269004y = C85630m.m269004y(abstractC34821j.m104054r(), c34836y, abstractC34814c, dVarMo103873g);
        if (this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it = this.f328391d.m122037d().iterator();
            while (it.hasNext()) {
                abstractC34825nM269004y = it.next().m250862e(c34836y, abstractC34821j, abstractC34814c, abstractC34825nM269004y);
            }
        }
        return abstractC34825nM269004y;
    }

    /* renamed from: r */
    public AbstractC34825n<?> m250785r(AbstractC34821j abstractC34821j) {
        return new C85632n(abstractC34821j);
    }

    /* renamed from: s */
    public AbstractC79580h<?> m250786s(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        return new C83051e(abstractC34821j, z14, abstractC68912h, abstractC34825n);
    }

    /* renamed from: t */
    public AbstractC34825n<?> m250787t(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14, AbstractC34821j abstractC34821j2) throws JsonMappingException {
        return new C85640r(abstractC34821j2, z14, mo250771c(c34836y, abstractC34821j2));
    }

    /* renamed from: u */
    public AbstractC34825n<?> m250788u(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14, AbstractC34821j abstractC34821j2) throws JsonMappingException {
        return new C83053g(abstractC34821j2, z14, mo250771c(c34836y, abstractC34821j2));
    }

    /* renamed from: v */
    public AbstractC34825n<?> m250789v(AbstractC34812a0 abstractC34812a0, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c, boolean z14, AbstractC34821j abstractC34821j2, AbstractC34821j abstractC34821j3) throws JsonMappingException {
        Object objM3851b = null;
        if (InterfaceC1146k.d.m3656q(abstractC34814c.mo103873g(null), abstractC34812a0.m103752c0(Map.Entry.class)).m3661i() == InterfaceC1146k.c.OBJECT) {
            return null;
        }
        C83054h c83054h = new C83054h(abstractC34821j3, abstractC34821j2, abstractC34821j3, z14, mo250771c(abstractC34812a0.mo103761l(), abstractC34821j3), null);
        AbstractC34821j abstractC34821jM262229A = c83054h.m262229A();
        InterfaceC1160r.b bVarM250777i = m250777i(abstractC34812a0, abstractC34814c, abstractC34821jM262229A, Map.Entry.class);
        InterfaceC1160r.a aVarM3703f = bVarM250777i == null ? InterfaceC1160r.a.USE_DEFAULTS : bVarM250777i.m3703f();
        if (aVarM3703f == InterfaceC1160r.a.USE_DEFAULTS || aVarM3703f == InterfaceC1160r.a.ALWAYS) {
            return c83054h;
        }
        int i14 = a.f328393b[aVarM3703f.ordinal()];
        boolean zMo103764m0 = true;
        if (i14 == 1) {
            objM3851b = C1260e.m3851b(abstractC34821jM262229A);
            if (objM3851b != null && objM3851b.getClass().isArray()) {
                objM3851b = C1258c.m3833a(objM3851b);
            }
        } else if (i14 != 2) {
            if (i14 == 3) {
                objM3851b = C85643u.f353234v;
            } else if (i14 == 4 && (objM3851b = abstractC34812a0.mo103762l0(null, bVarM250777i.m3702e())) != null) {
                zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
            }
        } else if (abstractC34821jM262229A.mo49469b()) {
            objM3851b = C85643u.f353234v;
        }
        return c83054h.m262234F(objM3851b, zMo103764m0);
    }

    /* renamed from: w */
    public AbstractC34825n<?> m250790w(AbstractC34812a0 abstractC34812a0, C87921h c87921h, AbstractC34814c abstractC34814c, boolean z14, AbstractC34825n<Object> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n2) throws JsonMappingException {
        if (abstractC34814c.mo103873g(null).m3661i() == InterfaceC1146k.c.OBJECT) {
            return null;
        }
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        Iterator<InterfaceC79590r> it = mo250791x().iterator();
        AbstractC34825n<?> abstractC34825nM250865h = null;
        while (it.hasNext() && (abstractC34825nM250865h = it.next().mo237494b(c34836yMo103761l, c87921h, abstractC34814c, abstractC34825n, abstractC68912h, abstractC34825n2)) == null) {
        }
        if (abstractC34825nM250865h == null && (abstractC34825nM250865h = m250763E(abstractC34812a0, c87921h, abstractC34814c)) == null) {
            Object objM250759A = m250759A(c34836yMo103761l, abstractC34814c);
            InterfaceC1156p.a aVarM122022R = c34836yMo103761l.m122022R(Map.class, abstractC34814c.mo103885s());
            Set<String> setM3691h = aVarM122022R == null ? null : aVarM122022R.m3691h();
            InterfaceC1162s.a aVarM122024T = c34836yMo103761l.m122024T(Map.class, abstractC34814c.mo103885s());
            abstractC34825nM250865h = m250775g(abstractC34812a0, abstractC34814c, C85643u.m269037H(setM3691h, aVarM122024T != null ? aVarM122024T.m3714e() : null, c87921h, z14, abstractC68912h, abstractC34825n, abstractC34825n2, objM250759A));
        }
        if (this.f328391d.m122035b()) {
            Iterator<AbstractC79579g> it4 = this.f328391d.m122037d().iterator();
            while (it4.hasNext()) {
                abstractC34825nM250865h = it4.next().m250865h(c34836yMo103761l, c87921h, abstractC34814c, abstractC34825nM250865h);
            }
        }
        return abstractC34825nM250865h;
    }

    /* renamed from: x */
    public abstract Iterable<InterfaceC79590r> mo250791x();

    /* renamed from: y */
    public InterfaceC1265j<Object, Object> m250792y(AbstractC34812a0 abstractC34812a0, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103806V = abstractC34812a0.m103748Y().mo103806V(abstractC60335b);
        if (objMo103806V == null) {
            return null;
        }
        return abstractC34812a0.m103907j(abstractC60335b, objMo103806V);
    }

    /* renamed from: z */
    public AbstractC34825n<?> m250793z(AbstractC34812a0 abstractC34812a0, AbstractC60335b abstractC60335b, AbstractC34825n<?> abstractC34825n) throws JsonMappingException {
        InterfaceC1265j<Object, Object> interfaceC1265jM250792y = m250792y(abstractC34812a0, abstractC60335b);
        return interfaceC1265jM250792y == null ? abstractC34825n : new C85615e0(interfaceC1265jM250792y, interfaceC1265jM250792y.mo3936a(abstractC34812a0.mo103763m()), abstractC34825n);
    }
}
