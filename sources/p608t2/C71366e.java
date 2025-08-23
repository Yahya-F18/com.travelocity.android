package p608t2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p629u2.C74664a;
import p629u2.C74665b;
import p629u2.C74666c;
import p629u2.C74669f;
import p629u2.C74670g;
import p629u2.C74671h;
import p660v2.C77131e;
import p660v2.C77132f;
import p660v2.C77136j;

/* compiled from: State.java */
/* renamed from: t2.e */
/* loaded from: classes.dex */
public class C71366e {

    /* renamed from: f */
    public static final Integer f285957f = 0;

    /* renamed from: a */
    public HashMap<Object, InterfaceC71365d> f285958a = new HashMap<>();

    /* renamed from: b */
    public HashMap<Object, C71364c> f285959b = new HashMap<>();

    /* renamed from: c */
    public HashMap<String, ArrayList<String>> f285960c = new HashMap<>();

    /* renamed from: d */
    public final C71362a f285961d;

    /* renamed from: e */
    public int f285962e;

    /* compiled from: State.java */
    /* renamed from: t2.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f285963a;

        static {
            int[] iArr = new int[e.values().length];
            f285963a = iArr;
            try {
                iArr[e.HORIZONTAL_CHAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f285963a[e.VERTICAL_CHAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f285963a[e.ALIGN_HORIZONTALLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f285963a[e.ALIGN_VERTICALLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f285963a[e.BARRIER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: State.java */
    /* renamed from: t2.e$b */
    public enum b {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    /* compiled from: State.java */
    /* renamed from: t2.e$c */
    public enum c {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    /* compiled from: State.java */
    /* renamed from: t2.e$d */
    public enum d {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* compiled from: State.java */
    /* renamed from: t2.e$e */
    public enum e {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        FLOW
    }

    public C71366e() {
        C71362a c71362a = new C71362a(this);
        this.f285961d = c71362a;
        this.f285962e = 0;
        this.f285958a.put(f285957f, c71362a);
    }

    /* renamed from: a */
    public void m223231a(C77132f c77132f) {
        C71364c c71364c;
        C77136j c77136jMo223230r0;
        C77136j c77136jMo223230r02;
        c77132f.m242191w1();
        this.f285961d.m223143B().m223217h(this, c77132f, 0);
        this.f285961d.m223209z().m223217h(this, c77132f, 1);
        for (Object obj : this.f285959b.keySet()) {
            C77136j c77136jMo223230r03 = this.f285959b.get(obj).mo223230r0();
            if (c77136jMo223230r03 != null) {
                InterfaceC71365d interfaceC71365dM223233c = this.f285958a.get(obj);
                if (interfaceC71365dM223233c == null) {
                    interfaceC71365dM223233c = m223233c(obj);
                }
                interfaceC71365dM223233c.mo223170b(c77136jMo223230r03);
            }
        }
        for (Object obj2 : this.f285958a.keySet()) {
            InterfaceC71365d interfaceC71365d = this.f285958a.get(obj2);
            if (interfaceC71365d != this.f285961d && (interfaceC71365d.mo223174d() instanceof C71364c) && (c77136jMo223230r02 = ((C71364c) interfaceC71365d.mo223174d()).mo223230r0()) != null) {
                InterfaceC71365d interfaceC71365dM223233c2 = this.f285958a.get(obj2);
                if (interfaceC71365dM223233c2 == null) {
                    interfaceC71365dM223233c2 = m223233c(obj2);
                }
                interfaceC71365dM223233c2.mo223170b(c77136jMo223230r02);
            }
        }
        Iterator<Object> it = this.f285958a.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC71365d interfaceC71365d2 = this.f285958a.get(it.next());
            if (interfaceC71365d2 != this.f285961d) {
                C77131e c77131eMo223168a = interfaceC71365d2.mo223168a();
                c77131eMo223168a.m241952E0(interfaceC71365d2.getKey().toString());
                c77131eMo223168a.m242006e1(null);
                if (interfaceC71365d2.mo223174d() instanceof C74669f) {
                    interfaceC71365d2.apply();
                }
                c77132f.m242188b(c77131eMo223168a);
            } else {
                interfaceC71365d2.mo223170b(c77132f);
            }
        }
        Iterator<Object> it4 = this.f285959b.keySet().iterator();
        while (it4.hasNext()) {
            C71364c c71364c2 = this.f285959b.get(it4.next());
            if (c71364c2.mo223230r0() != null) {
                Iterator<Object> it5 = c71364c2.f285955l0.iterator();
                while (it5.hasNext()) {
                    c71364c2.mo223230r0().mo242161b(this.f285958a.get(it5.next()).mo223168a());
                }
                c71364c2.apply();
            } else {
                c71364c2.apply();
            }
        }
        Iterator<Object> it6 = this.f285958a.keySet().iterator();
        while (it6.hasNext()) {
            InterfaceC71365d interfaceC71365d3 = this.f285958a.get(it6.next());
            if (interfaceC71365d3 != this.f285961d && (interfaceC71365d3.mo223174d() instanceof C71364c) && (c77136jMo223230r0 = (c71364c = (C71364c) interfaceC71365d3.mo223174d()).mo223230r0()) != null) {
                Iterator<Object> it7 = c71364c.f285955l0.iterator();
                while (it7.hasNext()) {
                    Object next = it7.next();
                    InterfaceC71365d interfaceC71365d4 = this.f285958a.get(next);
                    if (interfaceC71365d4 != null) {
                        c77136jMo223230r0.mo242161b(interfaceC71365d4.mo223168a());
                    } else if (next instanceof InterfaceC71365d) {
                        c77136jMo223230r0.mo242161b(((InterfaceC71365d) next).mo223168a());
                    } else {
                        System.out.println("couldn't find reference for " + next);
                    }
                }
                interfaceC71365d3.apply();
            }
        }
        for (Object obj3 : this.f285958a.keySet()) {
            InterfaceC71365d interfaceC71365d5 = this.f285958a.get(obj3);
            interfaceC71365d5.apply();
            C77131e c77131eMo223168a2 = interfaceC71365d5.mo223168a();
            if (c77131eMo223168a2 != null && obj3 != null) {
                c77131eMo223168a2.f313349o = obj3.toString();
            }
        }
    }

    /* renamed from: b */
    public C74666c m223232b(Object obj, d dVar) {
        C71362a c71362aM223233c = m223233c(obj);
        if (c71362aM223233c.mo223174d() == null || !(c71362aM223233c.mo223174d() instanceof C74666c)) {
            C74666c c74666c = new C74666c(this);
            c74666c.m234847s0(dVar);
            c71362aM223233c.m223163V(c74666c);
        }
        return (C74666c) c71362aM223233c.mo223174d();
    }

    /* renamed from: c */
    public C71362a m223233c(Object obj) {
        InterfaceC71365d interfaceC71365dM223234e = this.f285958a.get(obj);
        if (interfaceC71365dM223234e == null) {
            interfaceC71365dM223234e = m223234e(obj);
            this.f285958a.put(obj, interfaceC71365dM223234e);
            interfaceC71365dM223234e.mo223172c(obj);
        }
        if (interfaceC71365dM223234e instanceof C71362a) {
            return (C71362a) interfaceC71365dM223234e;
        }
        return null;
    }

    /* renamed from: d */
    public int mo15737d(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* renamed from: e */
    public C71362a m223234e(Object obj) {
        return new C71362a(this);
    }

    /* renamed from: f */
    public final String m223235f() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("__HELPER_KEY_");
        int i14 = this.f285962e;
        this.f285962e = i14 + 1;
        sb4.append(i14);
        sb4.append("__");
        return sb4.toString();
    }

    /* renamed from: g */
    public ArrayList<String> m223236g(String str) {
        if (this.f285960c.containsKey(str)) {
            return this.f285960c.get(str);
        }
        return null;
    }

    /* renamed from: h */
    public C74669f m223237h(Object obj, int i14) {
        C71362a c71362aM223233c = m223233c(obj);
        if (c71362aM223233c.mo223174d() == null || !(c71362aM223233c.mo223174d() instanceof C74669f)) {
            C74669f c74669f = new C74669f(this);
            c74669f.m234852g(i14);
            c74669f.mo223172c(obj);
            c71362aM223233c.m223163V(c74669f);
        }
        return (C74669f) c71362aM223233c.mo223174d();
    }

    /* renamed from: i */
    public C71366e m223238i(C71363b c71363b) {
        return m223244p(c71363b);
    }

    /* renamed from: j */
    public C71364c m223239j(Object obj, e eVar) {
        if (obj == null) {
            obj = m223235f();
        }
        C71364c c71364c = this.f285959b.get(obj);
        if (c71364c == null) {
            int i14 = a.f285963a[eVar.ordinal()];
            c71364c = i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? new C71364c(this, eVar) : new C74666c(this) : new C74665b(this) : new C74664a(this) : new C74671h(this) : new C74670g(this);
            c71364c.mo223172c(obj);
            this.f285959b.put(obj, c71364c);
        }
        return c71364c;
    }

    /* renamed from: k */
    public C74670g m223240k() {
        return (C74670g) m223239j(null, e.HORIZONTAL_CHAIN);
    }

    /* renamed from: l */
    public C74669f m223241l(Object obj) {
        return m223237h(obj, 0);
    }

    /* renamed from: m */
    public void m223242m(Object obj, Object obj2) {
        C71362a c71362aM223233c = m223233c(obj);
        if (c71362aM223233c != null) {
            c71362aM223233c.m223173c0(obj2);
        }
    }

    /* renamed from: n */
    public InterfaceC71365d m223243n(Object obj) {
        return this.f285958a.get(obj);
    }

    /* renamed from: o */
    public void mo15738o() {
        this.f285959b.clear();
        this.f285960c.clear();
    }

    /* renamed from: p */
    public C71366e m223244p(C71363b c71363b) {
        this.f285961d.m223164W(c71363b);
        return this;
    }

    /* renamed from: q */
    public void m223245q(String str, String str2) {
        ArrayList<String> arrayList;
        C71362a c71362aM223233c = m223233c(str);
        if (c71362aM223233c != null) {
            c71362aM223233c.m223167Z(str2);
            if (this.f285960c.containsKey(str2)) {
                arrayList = this.f285960c.get(str2);
            } else {
                arrayList = new ArrayList<>();
                this.f285960c.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    /* renamed from: r */
    public C71366e m223246r(C71363b c71363b) {
        this.f285961d.m223175d0(c71363b);
        return this;
    }

    /* renamed from: s */
    public C74671h m223247s() {
        return (C74671h) m223239j(null, e.VERTICAL_CHAIN);
    }

    /* renamed from: t */
    public C74669f m223248t(Object obj) {
        return m223237h(obj, 1);
    }

    /* renamed from: u */
    public C71366e m223249u(C71363b c71363b) {
        return m223246r(c71363b);
    }
}
