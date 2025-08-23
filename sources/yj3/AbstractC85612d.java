package yj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;
import aj3.InterfaceC1146k;
import ak3.AbstractC1272q;
import ak3.C1263h;
import ak3.C1268m;
import ak3.InterfaceC1265j;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34834w;
import ij3.C34836y;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import pj3.AbstractC60351j;
import pj3.C60338c0;
import sj3.AbstractC68912h;
import wj3.C79573a;
import wj3.C79575c;
import wj3.C79577e;
import wj3.InterfaceC79581i;
import wj3.InterfaceC79585m;
import wj3.InterfaceC79587o;
import xj3.C83054h;
import xj3.C83055i;
import xj3.C83056j;
import xj3.C83066t;

/* compiled from: BeanSerializerBase.java */
/* renamed from: yj3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC85612d extends AbstractC85625j0<Object> implements InterfaceC79581i, InterfaceC79587o {

    /* renamed from: n */
    public static final C34834w f353176n = new C34834w("#object-ref");

    /* renamed from: o */
    public static final C79575c[] f353177o = new C79575c[0];

    /* renamed from: f */
    public final AbstractC34821j f353178f;

    /* renamed from: g */
    public final C79575c[] f353179g;

    /* renamed from: h */
    public final C79575c[] f353180h;

    /* renamed from: i */
    public final C79573a f353181i;

    /* renamed from: j */
    public final Object f353182j;

    /* renamed from: k */
    public final AbstractC60351j f353183k;

    /* renamed from: l */
    public final C83055i f353184l;

    /* renamed from: m */
    public final InterfaceC1146k.c f353185m;

    /* compiled from: BeanSerializerBase.java */
    /* renamed from: yj3.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353186a;

        static {
            int[] iArr = new int[InterfaceC1146k.c.values().length];
            f353186a = iArr;
            try {
                iArr[InterfaceC1146k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f353186a[InterfaceC1146k.c.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f353186a[InterfaceC1146k.c.NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AbstractC85612d(AbstractC34821j abstractC34821j, C79577e c79577e, C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        super(abstractC34821j);
        this.f353178f = abstractC34821j;
        this.f353179g = c79575cArr;
        this.f353180h = c79575cArr2;
        if (c79577e == null) {
            this.f353183k = null;
            this.f353181i = null;
            this.f353182j = null;
            this.f353184l = null;
            this.f353185m = null;
            return;
        }
        this.f353183k = c79577e.m250829h();
        this.f353181i = c79577e.m250824c();
        this.f353182j = c79577e.m250826e();
        this.f353184l = c79577e.m250827f();
        this.f353185m = c79577e.m250825d().mo103873g(null).m3661i();
    }

    /* renamed from: C */
    public static final C79575c[] m268928C(C79575c[] c79575cArr, AbstractC1272q abstractC1272q) {
        if (c79575cArr == null || c79575cArr.length == 0 || abstractC1272q == null || abstractC1272q == AbstractC1272q.f6443d) {
            return c79575cArr;
        }
        int length = c79575cArr.length;
        C79575c[] c79575cArr2 = new C79575c[length];
        for (int i14 = 0; i14 < length; i14++) {
            C79575c c79575c = c79575cArr[i14];
            if (c79575c != null) {
                c79575cArr2[i14] = c79575c.mo250810u(abstractC1272q);
            }
        }
        return c79575cArr2;
    }

    /* renamed from: A */
    public abstract AbstractC85612d mo250817A();

    /* renamed from: B */
    public AbstractC34825n<Object> m268929B(AbstractC34812a0 abstractC34812a0, C79575c c79575c) throws JsonMappingException {
        AbstractC60351j abstractC60351jMo103893a;
        Object objMo103806V;
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        if (abstractC34813bM103748Y == null || (abstractC60351jMo103893a = c79575c.mo103893a()) == null || (objMo103806V = abstractC34813bM103748Y.mo103806V(abstractC60351jMo103893a)) == null) {
            return null;
        }
        InterfaceC1265j<Object, Object> interfaceC1265jM103907j = abstractC34812a0.m103907j(c79575c.mo103893a(), objMo103806V);
        AbstractC34821j abstractC34821jMo3936a = interfaceC1265jM103907j.mo3936a(abstractC34812a0.mo103763m());
        return new C85615e0(interfaceC1265jM103907j, abstractC34821jMo3936a, abstractC34821jMo3936a.m104027J() ? null : abstractC34812a0.m103744U(abstractC34821jMo3936a, c79575c));
    }

    /* renamed from: D */
    public void m268930D(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        C79575c[] c79575cArr = (this.f353180h == null || abstractC34812a0.m103747X() == null) ? this.f353179g : this.f353180h;
        int i14 = 0;
        try {
            int length = c79575cArr.length;
            while (i14 < length) {
                C79575c c79575c = c79575cArr[i14];
                if (c79575c != null) {
                    c79575c.mo250812w(obj, abstractC6655f, abstractC34812a0);
                }
                i14++;
            }
            C79573a c79573a = this.f353181i;
            if (c79573a != null) {
                c79573a.m250757c(obj, abstractC6655f, abstractC34812a0);
            }
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, obj, i14 != c79575cArr.length ? c79575cArr[i14].getName() : "[anySetter]");
        } catch (StackOverflowError e15) {
            JsonMappingException jsonMappingException = new JsonMappingException(abstractC6655f, "Infinite recursion (StackOverflowError)", e15);
            jsonMappingException.mo49472e(obj, i14 != c79575cArr.length ? c79575cArr[i14].getName() : "[anySetter]");
            throw jsonMappingException;
        }
    }

    /* renamed from: E */
    public void m268931E(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        C79575c[] c79575cArr = (this.f353180h == null || abstractC34812a0.m103747X() == null) ? this.f353179g : this.f353180h;
        InterfaceC79585m interfaceC79585mM268992s = m268992s(abstractC34812a0, this.f353182j, obj);
        if (interfaceC79585mM268992s == null) {
            m268930D(obj, abstractC6655f, abstractC34812a0);
            return;
        }
        int i14 = 0;
        try {
            int length = c79575cArr.length;
            while (i14 < length) {
                C79575c c79575c = c79575cArr[i14];
                if (c79575c != null) {
                    interfaceC79585mM268992s.m250887a(obj, abstractC6655f, abstractC34812a0, c79575c);
                }
                i14++;
            }
            C79573a c79573a = this.f353181i;
            if (c79573a != null) {
                c79573a.m250756b(obj, abstractC6655f, abstractC34812a0, interfaceC79585mM268992s);
            }
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, obj, i14 != c79575cArr.length ? c79575cArr[i14].getName() : "[anySetter]");
        } catch (StackOverflowError e15) {
            JsonMappingException jsonMappingException = new JsonMappingException(abstractC6655f, "Infinite recursion (StackOverflowError)", e15);
            jsonMappingException.mo49472e(obj, i14 != c79575cArr.length ? c79575cArr[i14].getName() : "[anySetter]");
            throw jsonMappingException;
        }
    }

    /* renamed from: F */
    public abstract AbstractC85612d mo250818F(Set<String> set, Set<String> set2);

    /* renamed from: G */
    public abstract AbstractC85612d mo250819G(Object obj);

    /* renamed from: H */
    public abstract AbstractC85612d mo250820H(C83055i c83055i);

    /* renamed from: I */
    public abstract AbstractC85612d mo250821I(C79575c[] c79575cArr, C79575c[] c79575cArr2);

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.c cVarM3661i;
        Object objMo103842q;
        Set<String> setM3714e;
        Set<String> setM3691h;
        int i14;
        AbstractC85612d abstractC85612dMo250819G;
        C83055i c83055iM262240c;
        C79575c c79575c;
        Object obj;
        C60338c0 c60338c0Mo103788D;
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        C79575c[] c79575cArr = null;
        AbstractC60351j abstractC60351jMo103893a = (interfaceC34815d == null || abstractC34813bM103748Y == null) ? null : interfaceC34815d.mo103893a();
        C34836y c34836yMo103761l = abstractC34812a0.mo103761l();
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, this.f353206d);
        if (dVarM268990q == null || !dVarM268990q.m3666o()) {
            cVarM3661i = null;
        } else {
            cVarM3661i = dVarM268990q.m3661i();
            if (cVarM3661i != InterfaceC1146k.c.ANY && cVarM3661i != this.f353185m) {
                if (this.f353178f.m104024G()) {
                    int i15 = a.f353186a[cVarM3661i.ordinal()];
                    if (i15 == 1 || i15 == 2 || i15 == 3) {
                        return abstractC34812a0.m103759j0(C85630m.m269004y(this.f353178f.m104054r(), abstractC34812a0.mo103761l(), c34836yMo103761l.m121986C(this.f353178f), dVarM268990q), interfaceC34815d);
                    }
                } else if (cVarM3661i == InterfaceC1146k.c.NATURAL && ((!this.f353178f.mo104028K() || !Map.class.isAssignableFrom(this.f353206d)) && Map.Entry.class.isAssignableFrom(this.f353206d))) {
                    AbstractC34821j abstractC34821jMo104046g = this.f353178f.mo104046g(Map.Entry.class);
                    return abstractC34812a0.m103759j0(new C83054h(this.f353178f, abstractC34821jMo104046g.m104045f(0), abstractC34821jMo104046g.m104045f(1), false, null, interfaceC34815d), interfaceC34815d);
                }
            }
        }
        C83055i c83055iM262238a = this.f353184l;
        if (abstractC60351jMo103893a != null) {
            setM3691h = abstractC34813bM103748Y.mo103796L(c34836yMo103761l, abstractC60351jMo103893a).m3691h();
            setM3714e = abstractC34813bM103748Y.mo103799O(c34836yMo103761l, abstractC60351jMo103893a).m3714e();
            C60338c0 c60338c0Mo103787C = abstractC34813bM103748Y.mo103787C(abstractC60351jMo103893a);
            if (c60338c0Mo103787C == null) {
                if (c83055iM262238a != null && (c60338c0Mo103788D = abstractC34813bM103748Y.mo103788D(abstractC60351jMo103893a, null)) != null) {
                    c83055iM262238a = this.f353184l.m262239b(c60338c0Mo103788D.m188302b());
                }
                i14 = 0;
            } else {
                C60338c0 c60338c0Mo103788D2 = abstractC34813bM103748Y.mo103788D(abstractC60351jMo103893a, c60338c0Mo103787C);
                Class<? extends AbstractC1147k0<?>> clsM188303c = c60338c0Mo103788D2.m188303c();
                AbstractC34821j abstractC34821j = abstractC34812a0.mo103763m().m276595M(abstractC34812a0.m103906i(clsM188303c), AbstractC1147k0.class)[0];
                if (clsM188303c == AbstractC1153n0.class) {
                    String strM104188c = c60338c0Mo103788D2.m188304d().m104188c();
                    int length = this.f353179g.length;
                    i14 = 0;
                    while (true) {
                        if (i14 == length) {
                            abstractC34812a0.mo103769q(this.f353178f, String.format("Invalid Object Id definition for %s: cannot find property with name %s", C1263h.m3877X(mo104078c()), C1263h.m3875V(strM104188c)));
                        }
                        c79575c = this.f353179g[i14];
                        if (strM104188c.equals(c79575c.getName())) {
                            break;
                        }
                        i14++;
                    }
                    c83055iM262238a = C83055i.m262238a(c79575c.getType(), null, new C83056j(c60338c0Mo103788D2, c79575c), c60338c0Mo103788D2.m188302b());
                } else {
                    c83055iM262238a = C83055i.m262238a(abstractC34821j, c60338c0Mo103788D2.m188304d(), abstractC34812a0.m103908o(abstractC60351jMo103893a, c60338c0Mo103788D2), c60338c0Mo103788D2.m188302b());
                    i14 = 0;
                }
            }
            objMo103842q = abstractC34813bM103748Y.mo103842q(abstractC60351jMo103893a);
            if (objMo103842q == null || ((obj = this.f353182j) != null && objMo103842q.equals(obj))) {
                objMo103842q = null;
            }
        } else {
            objMo103842q = null;
            setM3714e = null;
            setM3691h = null;
            i14 = 0;
        }
        if (i14 > 0) {
            C79575c[] c79575cArr2 = this.f353179g;
            C79575c[] c79575cArr3 = (C79575c[]) Arrays.copyOf(c79575cArr2, c79575cArr2.length);
            C79575c c79575c2 = c79575cArr3[i14];
            System.arraycopy(c79575cArr3, 0, c79575cArr3, 1, i14);
            c79575cArr3[0] = c79575c2;
            C79575c[] c79575cArr4 = this.f353180h;
            if (c79575cArr4 != null) {
                c79575cArr = (C79575c[]) Arrays.copyOf(c79575cArr4, c79575cArr4.length);
                C79575c c79575c3 = c79575cArr[i14];
                System.arraycopy(c79575cArr, 0, c79575cArr, 1, i14);
                c79575cArr[0] = c79575c3;
            }
            abstractC85612dMo250819G = mo250821I(c79575cArr3, c79575cArr);
        } else {
            abstractC85612dMo250819G = this;
        }
        if (c83055iM262238a != null && (c83055iM262240c = c83055iM262238a.m262240c(abstractC34812a0.m103744U(c83055iM262238a.f342742a, interfaceC34815d))) != this.f353184l) {
            abstractC85612dMo250819G = abstractC85612dMo250819G.mo250820H(c83055iM262240c);
        }
        if ((setM3691h != null && !setM3691h.isEmpty()) || setM3714e != null) {
            abstractC85612dMo250819G = abstractC85612dMo250819G.mo250818F(setM3691h, setM3714e);
        }
        if (objMo103842q != null) {
            abstractC85612dMo250819G = abstractC85612dMo250819G.mo250819G(objMo103842q);
        }
        if (cVarM3661i == null) {
            cVarM3661i = this.f353185m;
        }
        return cVarM3661i == InterfaceC1146k.c.ARRAY ? abstractC85612dMo250819G.mo250817A() : abstractC85612dMo250819G;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    @Override // wj3.InterfaceC79587o
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo250888b(ij3.AbstractC34812a0 r8) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            wj3.c[] r0 = r7.f353180h
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            int r0 = r0.length
        L8:
            wj3.c[] r2 = r7.f353179g
            int r2 = r2.length
        Lb:
            if (r1 >= r2) goto L93
            wj3.c[] r3 = r7.f353179g
            r3 = r3[r1]
            boolean r4 = r3.m250795B()
            if (r4 != 0) goto L31
            boolean r4 = r3.m250808s()
            if (r4 != 0) goto L31
            ij3.n r4 = r8.m103737N(r3)
            if (r4 == 0) goto L31
            r3.mo250800h(r4)
            if (r1 >= r0) goto L31
            wj3.c[] r5 = r7.f353180h
            r5 = r5[r1]
            if (r5 == 0) goto L31
            r5.mo250800h(r4)
        L31:
            boolean r4 = r3.m250809t()
            if (r4 == 0) goto L38
            goto L8f
        L38:
            ij3.n r4 = r7.m268929B(r8, r3)
            if (r4 != 0) goto L80
            ij3.j r4 = r3.m250805p()
            if (r4 != 0) goto L5e
            ij3.j r4 = r3.getType()
            boolean r5 = r4.m104025H()
            if (r5 != 0) goto L5e
            boolean r5 = r4.mo104022E()
            if (r5 != 0) goto L5a
            int r5 = r4.mo104044e()
            if (r5 <= 0) goto L8f
        L5a:
            r3.m250815z(r4)
            goto L8f
        L5e:
            ij3.n r5 = r8.m103744U(r4, r3)
            boolean r6 = r4.mo104022E()
            if (r6 == 0) goto L7f
            ij3.j r4 = r4.mo104048i()
            java.lang.Object r4 = r4.m104057u()
            sj3.h r4 = (sj3.AbstractC68912h) r4
            if (r4 == 0) goto L7f
            boolean r6 = r5 instanceof wj3.AbstractC79580h
            if (r6 == 0) goto L7f
            wj3.h r5 = (wj3.AbstractC79580h) r5
            wj3.h r4 = r5.m250870x(r4)
            goto L80
        L7f:
            r4 = r5
        L80:
            if (r1 >= r0) goto L8c
            wj3.c[] r5 = r7.f353180h
            r5 = r5[r1]
            if (r5 == 0) goto L8c
            r5.mo250801j(r4)
            goto L8f
        L8c:
            r3.mo250801j(r4)
        L8f:
            int r1 = r1 + 1
            goto Lb
        L93:
            wj3.a r7 = r7.f353181i
            if (r7 == 0) goto L9a
            r7.m250758d(r8)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.AbstractC85612d.mo250888b(ij3.a0):void");
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f353184l != null) {
            m268933x(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
            return;
        }
        C18756c c18756cM268935z = m268935z(abstractC68912h, obj, EnumC6659j.START_OBJECT);
        abstractC68912h.mo215325g(abstractC6655f, c18756cM268935z);
        abstractC6655f.mo28906z(obj);
        if (this.f353182j != null) {
            m268931E(obj, abstractC6655f, abstractC34812a0);
        } else {
            m268930D(obj, abstractC6655f, abstractC34812a0);
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cM268935z);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: i */
    public boolean mo104082i() {
        return this.f353184l != null;
    }

    /* renamed from: w */
    public void m268932w(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h, C83066t c83066t) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        C83055i c83055i = this.f353184l;
        C18756c c18756cM268935z = m268935z(abstractC68912h, obj, EnumC6659j.START_OBJECT);
        abstractC68912h.mo215325g(abstractC6655f, c18756cM268935z);
        abstractC6655f.mo28906z(obj);
        c83066t.m262274b(abstractC6655f, abstractC34812a0, c83055i);
        if (this.f353182j != null) {
            m268931E(obj, abstractC6655f, abstractC34812a0);
        } else {
            m268930D(obj, abstractC6655f, abstractC34812a0);
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cM268935z);
    }

    /* renamed from: x */
    public final void m268933x(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        C83055i c83055i = this.f353184l;
        C83066t c83066tMo103738O = abstractC34812a0.mo103738O(obj, c83055i.f342744c);
        if (c83066tMo103738O.m262275c(abstractC6655f, abstractC34812a0, c83055i)) {
            return;
        }
        Object objM262273a = c83066tMo103738O.m262273a(obj);
        if (c83055i.f342746e) {
            c83055i.f342745d.mo74322f(objM262273a, abstractC6655f, abstractC34812a0);
        } else {
            m268932w(obj, abstractC6655f, abstractC34812a0, abstractC68912h, c83066tMo103738O);
        }
    }

    /* renamed from: y */
    public final void m268934y(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, boolean z14) throws IOException {
        C83055i c83055i = this.f353184l;
        C83066t c83066tMo103738O = abstractC34812a0.mo103738O(obj, c83055i.f342744c);
        if (c83066tMo103738O.m262275c(abstractC6655f, abstractC34812a0, c83055i)) {
            return;
        }
        Object objM262273a = c83066tMo103738O.m262273a(obj);
        if (c83055i.f342746e) {
            c83055i.f342745d.mo74322f(objM262273a, abstractC6655f, abstractC34812a0);
            return;
        }
        if (z14) {
            abstractC6655f.mo4089p1(obj);
        }
        c83066tMo103738O.m262274b(abstractC6655f, abstractC34812a0, c83055i);
        if (this.f353182j != null) {
            m268931E(obj, abstractC6655f, abstractC34812a0);
        } else {
            m268930D(obj, abstractC6655f, abstractC34812a0);
        }
        if (z14) {
            abstractC6655f.mo4095t0();
        }
    }

    /* renamed from: z */
    public final C18756c m268935z(AbstractC68912h abstractC68912h, Object obj, EnumC6659j enumC6659j) throws UnsupportedOperationException, IllegalArgumentException {
        AbstractC60351j abstractC60351j = this.f353183k;
        if (abstractC60351j == null) {
            return abstractC68912h.m215322d(obj, enumC6659j);
        }
        Object objMo188379o = abstractC60351j.mo188379o(obj);
        if (objMo188379o == null) {
            objMo188379o = "";
        }
        return abstractC68912h.m215323e(obj, enumC6659j, objMo188379o);
    }

    public AbstractC85612d(AbstractC85612d abstractC85612d, C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        super(abstractC85612d.f353206d);
        this.f353178f = abstractC85612d.f353178f;
        this.f353179g = c79575cArr;
        this.f353180h = c79575cArr2;
        this.f353183k = abstractC85612d.f353183k;
        this.f353181i = abstractC85612d.f353181i;
        this.f353184l = abstractC85612d.f353184l;
        this.f353182j = abstractC85612d.f353182j;
        this.f353185m = abstractC85612d.f353185m;
    }

    public AbstractC85612d(AbstractC85612d abstractC85612d, C83055i c83055i) {
        this(abstractC85612d, c83055i, abstractC85612d.f353182j);
    }

    public AbstractC85612d(AbstractC85612d abstractC85612d, C83055i c83055i, Object obj) {
        super(abstractC85612d.f353206d);
        this.f353178f = abstractC85612d.f353178f;
        this.f353179g = abstractC85612d.f353179g;
        this.f353180h = abstractC85612d.f353180h;
        this.f353183k = abstractC85612d.f353183k;
        this.f353181i = abstractC85612d.f353181i;
        this.f353184l = c83055i;
        this.f353182j = obj;
        this.f353185m = abstractC85612d.f353185m;
    }

    public AbstractC85612d(AbstractC85612d abstractC85612d, Set<String> set, Set<String> set2) {
        super(abstractC85612d.f353206d);
        this.f353178f = abstractC85612d.f353178f;
        C79575c[] c79575cArr = abstractC85612d.f353179g;
        C79575c[] c79575cArr2 = abstractC85612d.f353180h;
        int length = c79575cArr.length;
        ArrayList arrayList = new ArrayList(length);
        ArrayList arrayList2 = c79575cArr2 == null ? null : new ArrayList(length);
        for (int i14 = 0; i14 < length; i14++) {
            C79575c c79575c = c79575cArr[i14];
            if (!C1268m.m3962c(c79575c.getName(), set, set2)) {
                arrayList.add(c79575c);
                if (c79575cArr2 != null) {
                    arrayList2.add(c79575cArr2[i14]);
                }
            }
        }
        this.f353179g = (C79575c[]) arrayList.toArray(new C79575c[arrayList.size()]);
        this.f353180h = arrayList2 != null ? (C79575c[]) arrayList2.toArray(new C79575c[arrayList2.size()]) : null;
        this.f353183k = abstractC85612d.f353183k;
        this.f353181i = abstractC85612d.f353181i;
        this.f353184l = abstractC85612d.f353184l;
        this.f353182j = abstractC85612d.f353182j;
        this.f353185m = abstractC85612d.f353185m;
    }

    public AbstractC85612d(AbstractC85612d abstractC85612d, AbstractC1272q abstractC1272q) {
        this(abstractC85612d, m268928C(abstractC85612d.f353179g, abstractC1272q), m268928C(abstractC85612d.f353180h, abstractC1272q));
    }
}
