package wj3;

import aj3.InterfaceC1160r;
import ak3.AbstractC1272q;
import ak3.C1258c;
import ak3.C1260e;
import ak3.C1263h;
import ak3.InterfaceC1256b;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34827p;
import ij3.EnumC34837z;
import jj3.InterfaceC37010f;
import pj3.AbstractC60335b;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import sj3.AbstractC68912h;

/* compiled from: PropertyBuilder.java */
/* renamed from: wj3.l */
/* loaded from: classes10.dex */
public class C79584l {

    /* renamed from: g */
    public static final Object f328425g = Boolean.FALSE;

    /* renamed from: a */
    public final C34836y f328426a;

    /* renamed from: b */
    public final AbstractC34814c f328427b;

    /* renamed from: c */
    public final AbstractC34813b f328428c;

    /* renamed from: d */
    public Object f328429d;

    /* renamed from: e */
    public final InterfaceC1160r.b f328430e;

    /* renamed from: f */
    public final boolean f328431f;

    /* compiled from: PropertyBuilder.java */
    /* renamed from: wj3.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f328432a;

        static {
            int[] iArr = new int[InterfaceC1160r.a.values().length];
            f328432a = iArr;
            try {
                iArr[InterfaceC1160r.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f328432a[InterfaceC1160r.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f328432a[InterfaceC1160r.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f328432a[InterfaceC1160r.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f328432a[InterfaceC1160r.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f328432a[InterfaceC1160r.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C79584l(C34836y c34836y, AbstractC34814c abstractC34814c) {
        this.f328426a = c34836y;
        this.f328427b = abstractC34814c;
        InterfaceC1160r.b bVarM3700i = InterfaceC1160r.b.m3700i(abstractC34814c.mo103881o(InterfaceC1160r.b.m3698c()), c34836y.m122007r(abstractC34814c.m103883q(), InterfaceC1160r.b.m3698c()));
        this.f328430e = InterfaceC1160r.b.m3700i(c34836y.m122023S(), bVarM3700i);
        this.f328431f = bVarM3700i.m3705h() == InterfaceC1160r.a.NON_DEFAULT;
        this.f328428c = c34836y.m121997g();
    }

    /* renamed from: a */
    public C79575c m250882a(AbstractC60362t abstractC60362t, AbstractC60351j abstractC60351j, InterfaceC1256b interfaceC1256b, AbstractC34821j abstractC34821j, AbstractC34825n<?> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC34821j abstractC34821j2, boolean z14, Object obj, Class<?>[] clsArr) throws JsonMappingException {
        return new C79575c(abstractC60362t, abstractC60351j, interfaceC1256b, abstractC34821j, abstractC34825n, abstractC68912h, abstractC34821j2, z14, obj, clsArr);
    }

    /* renamed from: b */
    public Object m250883b(Exception exc, String str, Object obj) {
        Exception cause = exc;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        C1263h.m3895h0(cause);
        C1263h.m3899j0(cause);
        throw new IllegalArgumentException("Failed to get property '" + str + "' of default " + obj.getClass().getName() + " instance");
    }

    /* renamed from: c */
    public C79575c m250884c(AbstractC34812a0 abstractC34812a0, AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j, AbstractC34825n<?> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC68912h abstractC68912h2, AbstractC60351j abstractC60351j, boolean z14) throws SecurityException, JsonMappingException {
        Object objM250886e;
        boolean z15;
        try {
            AbstractC34821j abstractC34821jM250885d = m250885d(abstractC60351j, z14, abstractC34821j);
            if (abstractC68912h2 != null) {
                if (abstractC34821jM250885d == null) {
                    abstractC34821jM250885d = abstractC34821j;
                }
                if (abstractC34821jM250885d.mo104048i() == null) {
                    abstractC34812a0.m103771r0(this.f328427b, abstractC60362t, "serialization type " + abstractC34821jM250885d + " has no content", new Object[0]);
                }
                abstractC34821jM250885d = abstractC34821jM250885d.mo104037T(abstractC68912h2);
                abstractC34821jM250885d.mo104048i();
            }
            AbstractC34821j abstractC34821j2 = abstractC34821jM250885d;
            AbstractC34821j abstractC34821j3 = abstractC34821j2 == null ? abstractC34821j : abstractC34821j2;
            AbstractC60351j abstractC60351jM188568u = abstractC60362t.m188568u();
            if (abstractC60351jM188568u == null) {
                return (C79575c) abstractC34812a0.m103771r0(this.f328427b, abstractC60362t, "could not determine property type", new Object[0]);
            }
            InterfaceC1160r.b bVarM3708n = this.f328426a.m122003n(abstractC34821j3.m104054r(), abstractC60351jM188568u.mo188296e(), this.f328430e).m3708n(abstractC60362t.mo4013p());
            InterfaceC1160r.a aVarM3705h = bVarM3708n.m3705h();
            if (aVarM3705h == InterfaceC1160r.a.USE_DEFAULTS) {
                aVarM3705h = InterfaceC1160r.a.ALWAYS;
            }
            int i14 = a.f328432a[aVarM3705h.ordinal()];
            boolean zMo103764m0 = true;
            Object objM3851b = null;
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 == 3) {
                        objM3851b = C79575c.f328394w;
                    } else if (i14 != 4) {
                        z = i14 == 5;
                        EnumC34837z enumC34837z = EnumC34837z.WRITE_EMPTY_JSON_ARRAYS;
                        if (abstractC34821j3.mo104022E() && !this.f328426a.m104209k0(enumC34837z)) {
                            objM3851b = C79575c.f328394w;
                        }
                        z15 = z;
                    } else {
                        objM3851b = abstractC34812a0.mo103762l0(abstractC60362t, bVarM3708n.m3704g());
                        if (objM3851b != null) {
                            zMo103764m0 = abstractC34812a0.mo103764m0(objM3851b);
                        }
                    }
                } else if (abstractC34821j3.mo49469b()) {
                    objM3851b = C79575c.f328394w;
                }
                z15 = zMo103764m0;
            } else {
                if (!this.f328431f || (objM250886e = m250886e()) == null) {
                    objM3851b = C1260e.m3851b(abstractC34821j3);
                    z = true;
                } else {
                    if (abstractC34812a0.m103766n0(EnumC34827p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                        abstractC60351j.m188478i(this.f328426a.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    try {
                        objM3851b = abstractC60351j.mo188379o(objM250886e);
                    } catch (Exception e14) {
                        m250883b(e14, abstractC60362t.getName(), objM250886e);
                    }
                }
                if (objM3851b != null) {
                    if (objM3851b.getClass().isArray()) {
                        objM3851b = C1258c.m3833a(objM3851b);
                    }
                    z15 = z;
                }
                z15 = zMo103764m0;
            }
            Object obj = objM3851b;
            Class<?>[] clsArrMo188432t = abstractC60362t.mo188432t();
            if (clsArrMo188432t == null) {
                clsArrMo188432t = this.f328427b.mo103871e();
            }
            C79575c c79575cM250882a = m250882a(abstractC60362t, abstractC60351j, this.f328427b.mo103884r(), abstractC34821j, abstractC34825n, abstractC68912h, abstractC34821j2, z15, obj, clsArrMo188432t);
            Object objMo103786B = this.f328428c.mo103786B(abstractC60351j);
            if (objMo103786B != null) {
                c79575cM250882a.mo250800h(abstractC34812a0.mo103778v0(abstractC60351j, objMo103786B));
            }
            AbstractC1272q abstractC1272qMo103820e0 = this.f328428c.mo103820e0(abstractC60351j);
            return abstractC1272qMo103820e0 != null ? c79575cM250882a.m250794A(abstractC1272qMo103820e0) : c79575cM250882a;
        } catch (JsonMappingException e15) {
            return abstractC60362t == null ? (C79575c) abstractC34812a0.mo103769q(abstractC34821j, C1263h.m3908o(e15)) : (C79575c) abstractC34812a0.m103771r0(this.f328427b, abstractC60362t, C1263h.m3908o(e15), new Object[0]);
        }
    }

    /* renamed from: d */
    public AbstractC34821j m250885d(AbstractC60335b abstractC60335b, boolean z14, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo103854w0 = this.f328428c.mo103854w0(this.f328426a, abstractC60335b, abstractC34821j);
        if (abstractC34821jMo103854w0 != abstractC34821j) {
            Class<?> clsM104054r = abstractC34821jMo103854w0.m104054r();
            Class<?> clsM104054r2 = abstractC34821j.m104054r();
            if (!clsM104054r.isAssignableFrom(clsM104054r2) && !clsM104054r2.isAssignableFrom(clsM104054r)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + abstractC60335b.mo188295d() + "': class " + clsM104054r.getName() + " not a super-type of (declared) class " + clsM104054r2.getName());
            }
            abstractC34821j = abstractC34821jMo103854w0;
            z14 = true;
        }
        InterfaceC37010f.b bVarMo103809Y = this.f328428c.mo103809Y(abstractC60335b);
        if (bVarMo103809Y != null && bVarMo103809Y != InterfaceC37010f.b.DEFAULT_TYPING) {
            z14 = bVarMo103809Y == InterfaceC37010f.b.STATIC;
        }
        if (z14) {
            return abstractC34821j.mo104040W();
        }
        return null;
    }

    /* renamed from: e */
    public Object m250886e() {
        Object objMo103865B = this.f328429d;
        if (objMo103865B == null) {
            objMo103865B = this.f328427b.mo103865B(this.f328426a.m121993b());
            if (objMo103865B == null) {
                objMo103865B = f328425g;
            }
            this.f328429d = objMo103865B;
        }
        if (objMo103865B == f328425g) {
            return null;
        }
        return this.f328429d;
    }
}
