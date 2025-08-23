package tj3;

import aj3.InterfaceC1135e0;
import ak3.C1263h;
import ij3.AbstractC34821j;
import ij3.C34817f;
import ij3.C34836y;
import java.util.Collection;
import kj3.AbstractC40607m;
import sj3.AbstractC68907c;
import sj3.AbstractC68909e;
import sj3.AbstractC68912h;
import sj3.C68906b;
import sj3.InterfaceC68910f;
import sj3.InterfaceC68911g;

/* compiled from: StdTypeResolverBuilder.java */
/* renamed from: tj3.o */
/* loaded from: classes10.dex */
public class C72734o implements InterfaceC68911g<C72734o> {

    /* renamed from: a */
    public InterfaceC1135e0.b f293634a;

    /* renamed from: b */
    public InterfaceC1135e0.a f293635b;

    /* renamed from: c */
    public String f293636c;

    /* renamed from: d */
    public boolean f293637d;

    /* renamed from: e */
    public Class<?> f293638e;

    /* renamed from: f */
    public InterfaceC68910f f293639f;

    /* compiled from: StdTypeResolverBuilder.java */
    /* renamed from: tj3.o$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f293640a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f293641b;

        static {
            int[] iArr = new int[InterfaceC1135e0.b.values().length];
            f293641b = iArr;
            try {
                iArr[InterfaceC1135e0.b.DEDUCTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f293641b[InterfaceC1135e0.b.CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f293641b[InterfaceC1135e0.b.MINIMAL_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f293641b[InterfaceC1135e0.b.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f293641b[InterfaceC1135e0.b.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f293641b[InterfaceC1135e0.b.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[InterfaceC1135e0.a.values().length];
            f293640a = iArr2;
            try {
                iArr2[InterfaceC1135e0.a.WRAPPER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f293640a[InterfaceC1135e0.a.PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f293640a[InterfaceC1135e0.a.WRAPPER_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f293640a[InterfaceC1135e0.a.EXTERNAL_PROPERTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f293640a[InterfaceC1135e0.a.EXISTING_PROPERTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public C72734o() {
        this.f293637d = false;
    }

    /* renamed from: p */
    public static C72734o m229095p() {
        return new C72734o().mo215314e(InterfaceC1135e0.b.NONE, null);
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: f */
    public AbstractC68912h mo215315f(C34836y c34836y, AbstractC34821j abstractC34821j, Collection<C68906b> collection) {
        if (this.f293634a == InterfaceC1135e0.b.NONE) {
            return null;
        }
        if (abstractC34821j.m104029L() && !m229096j(c34836y, abstractC34821j)) {
            return null;
        }
        InterfaceC68910f interfaceC68910fM229099m = m229099m(c34836y, abstractC34821j, m229103r(c34836y), collection, true, false);
        if (this.f293634a == InterfaceC1135e0.b.DEDUCTION) {
            return new C72723d(interfaceC68910fM229099m, null, this.f293636c);
        }
        int i14 = a.f293640a[this.f293635b.ordinal()];
        if (i14 == 1) {
            return new C72721b(interfaceC68910fM229099m, null);
        }
        if (i14 == 2) {
            return new C72727h(interfaceC68910fM229099m, null, this.f293636c);
        }
        if (i14 == 3) {
            return new C72729j(interfaceC68910fM229099m, null);
        }
        if (i14 == 4) {
            return new C72725f(interfaceC68910fM229099m, null, this.f293636c);
        }
        if (i14 == 5) {
            return new C72723d(interfaceC68910fM229099m, null, this.f293636c);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f293635b);
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: h */
    public AbstractC68909e mo215317h(C34817f c34817f, AbstractC34821j abstractC34821j, Collection<C68906b> collection) {
        if (this.f293634a == InterfaceC1135e0.b.NONE) {
            return null;
        }
        if (abstractC34821j.m104029L() && !m229096j(c34817f, abstractC34821j)) {
            return null;
        }
        InterfaceC68910f interfaceC68910fM229099m = m229099m(c34817f, abstractC34821j, m229106u(c34817f, abstractC34821j), collection, false, true);
        AbstractC34821j abstractC34821jM229098l = m229098l(c34817f, abstractC34821j);
        if (this.f293634a == InterfaceC1135e0.b.DEDUCTION) {
            return new C72722c(abstractC34821j, interfaceC68910fM229099m, abstractC34821jM229098l, c34817f, collection);
        }
        int i14 = a.f293640a[this.f293635b.ordinal()];
        if (i14 == 1) {
            return new C72720a(abstractC34821j, interfaceC68910fM229099m, this.f293636c, this.f293637d, abstractC34821jM229098l);
        }
        if (i14 != 2) {
            if (i14 == 3) {
                return new C72728i(abstractC34821j, interfaceC68910fM229099m, this.f293636c, this.f293637d, abstractC34821jM229098l);
            }
            if (i14 == 4) {
                return new C72724e(abstractC34821j, interfaceC68910fM229099m, this.f293636c, this.f293637d, abstractC34821jM229098l);
            }
            if (i14 != 5) {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f293635b);
            }
        }
        return new C72726g(abstractC34821j, interfaceC68910fM229099m, this.f293636c, this.f293637d, abstractC34821jM229098l, this.f293635b);
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: i */
    public Class<?> mo215318i() {
        return this.f293638e;
    }

    /* renamed from: j */
    public boolean m229096j(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j) {
        return false;
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C72734o mo215312c(Class<?> cls) {
        this.f293638e = cls;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if (r4.m104062z(r2.f293638e) != false) goto L18;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34821j m229098l(ij3.C34817f r3, ij3.AbstractC34821j r4) {
        /*
            r2 = this;
            java.lang.Class<?> r0 = r2.f293638e
            if (r0 == 0) goto L3b
            java.lang.Class<java.lang.Void> r1 = java.lang.Void.class
            if (r0 == r1) goto L30
            java.lang.Class<jj3.j> r1 = jj3.C37014j.class
            if (r0 != r1) goto Ld
            goto L30
        Ld:
            boolean r0 = r4.m104062z(r0)
            if (r0 == 0) goto L14
            goto L2f
        L14:
            java.lang.Class<?> r0 = r2.f293638e
            boolean r0 = r4.m104033P(r0)
            if (r0 == 0) goto L27
            zj3.o r3 = r3.m121984A()
            java.lang.Class<?> r2 = r2.f293638e
            ij3.j r2 = r3.m276590G(r4, r2)
            return r2
        L27:
            java.lang.Class<?> r2 = r2.f293638e
            boolean r2 = r4.m104062z(r2)
            if (r2 == 0) goto L3b
        L2f:
            return r4
        L30:
            zj3.o r3 = r3.m121984A()
            java.lang.Class<?> r2 = r2.f293638e
            ij3.j r2 = r3.m276593J(r2)
            return r2
        L3b:
            ij3.p r2 = ij3.EnumC34827p.USE_BASE_TYPE_AS_DEFAULT_IMPL
            boolean r2 = r3.m121989F(r2)
            if (r2 == 0) goto L4a
            boolean r2 = r4.mo104018A()
            if (r2 != 0) goto L4a
            return r4
        L4a:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tj3.C72734o.m229098l(ij3.f, ij3.j):ij3.j");
    }

    /* renamed from: m */
    public InterfaceC68910f m229099m(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC68907c abstractC68907c, Collection<C68906b> collection, boolean z14, boolean z15) {
        InterfaceC68910f interfaceC68910f = this.f293639f;
        if (interfaceC68910f != null) {
            return interfaceC68910f;
        }
        InterfaceC1135e0.b bVar = this.f293634a;
        if (bVar == null) {
            throw new IllegalStateException("Cannot build, 'init()' not yet called");
        }
        int i14 = a.f293641b[bVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return C72730k.m229088i(abstractC34821j, abstractC40607m, abstractC68907c);
        }
        if (i14 == 3) {
            return C72732m.m229091j(abstractC34821j, abstractC40607m, abstractC68907c);
        }
        if (i14 == 4) {
            return C72738s.m229118i(abstractC40607m, abstractC34821j, collection, z14, z15);
        }
        if (i14 == 5) {
            return null;
        }
        throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f293634a);
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C72734o mo215316g(InterfaceC1135e0.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("includeAs cannot be null");
        }
        this.f293635b = aVar;
        return this;
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C72734o mo215314e(InterfaceC1135e0.b bVar, InterfaceC68910f interfaceC68910f) {
        if (bVar == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this.f293634a = bVar;
        this.f293639f = interfaceC68910f;
        this.f293636c = bVar.m3637a();
        return this;
    }

    /* renamed from: q */
    public AbstractC68907c m229102q(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC68907c abstractC68907c) {
        throw new IllegalArgumentException(String.format("Configured `PolymorphicTypeValidator` (of type %s) denied resolution of all subtypes of base type %s", C1263h.m3894h(abstractC68907c), C1263h.m3894h(abstractC34821j.m104054r())));
    }

    /* renamed from: r */
    public AbstractC68907c m229103r(AbstractC40607m<?> abstractC40607m) {
        return abstractC40607m.m122013x();
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C72734o mo215310a(boolean z14) {
        this.f293637d = z14;
        return this;
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C72734o mo215311b(String str) {
        if (str == null || str.isEmpty()) {
            str = this.f293634a.m3637a();
        }
        this.f293636c = str;
        return this;
    }

    /* renamed from: u */
    public AbstractC68907c m229106u(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j) {
        AbstractC68907c abstractC68907cM229103r = m229103r(abstractC40607m);
        InterfaceC1135e0.b bVar = this.f293634a;
        if (bVar == InterfaceC1135e0.b.CLASS || bVar == InterfaceC1135e0.b.MINIMAL_CLASS) {
            AbstractC68907c.b bVarMo215277a = abstractC68907cM229103r.mo215277a(abstractC40607m, abstractC34821j);
            if (bVarMo215277a == AbstractC68907c.b.DENIED) {
                return m229102q(abstractC40607m, abstractC34821j, abstractC68907cM229103r);
            }
            if (bVarMo215277a == AbstractC68907c.b.ALLOWED) {
                return C72731l.f293630d;
            }
        }
        return abstractC68907cM229103r;
    }

    @Override // sj3.InterfaceC68911g
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public C72734o mo215313d(Class<?> cls) {
        if (this.f293638e == cls) {
            return this;
        }
        C1263h.m3907n0(C72734o.class, this, "withDefaultImpl");
        return new C72734o(this, cls);
    }

    public C72734o(C72734o c72734o, Class<?> cls) {
        this.f293637d = false;
        this.f293634a = c72734o.f293634a;
        this.f293635b = c72734o.f293635b;
        this.f293636c = c72734o.f293636c;
        this.f293637d = c72734o.f293637d;
        this.f293639f = c72734o.f293639f;
        this.f293638e = cls;
    }
}
