package pj3;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import ak3.C1263h;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.C34833v;
import ij3.C34834w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import kj3.AbstractC40607m;
import zj3.C87928o;

/* compiled from: POJOPropertyBuilder.java */
/* renamed from: pj3.f0 */
/* loaded from: classes10.dex */
public class C60344f0 extends AbstractC60362t implements Comparable<C60344f0> {

    /* renamed from: p */
    public static final AbstractC34813b.a f239968p = AbstractC34813b.a.m103860e("");

    /* renamed from: e */
    public final boolean f239969e;

    /* renamed from: f */
    public final AbstractC40607m<?> f239970f;

    /* renamed from: g */
    public final AbstractC34813b f239971g;

    /* renamed from: h */
    public final C34834w f239972h;

    /* renamed from: i */
    public final C34834w f239973i;

    /* renamed from: j */
    public g<C60347h> f239974j;

    /* renamed from: k */
    public g<C60356n> f239975k;

    /* renamed from: l */
    public g<C60353k> f239976l;

    /* renamed from: m */
    public g<C60353k> f239977m;

    /* renamed from: n */
    public transient C34833v f239978n;

    /* renamed from: o */
    public transient AbstractC34813b.a f239979o;

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$a */
    public class a implements i<Class<?>[]> {
        public a() {
        }

        @Override // pj3.C60344f0.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Class<?>[] mo188439a(AbstractC60351j abstractC60351j) {
            return C60344f0.this.f239971g.mo103824g0(abstractC60351j);
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$b */
    public class b implements i<AbstractC34813b.a> {
        public b() {
        }

        @Override // pj3.C60344f0.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC34813b.a mo188439a(AbstractC60351j abstractC60351j) {
            return C60344f0.this.f239971g.mo103802R(abstractC60351j);
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$c */
    public class c implements i<Boolean> {
        public c() {
        }

        @Override // pj3.C60344f0.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean mo188439a(AbstractC60351j abstractC60351j) {
            return C60344f0.this.f239971g.mo103849t0(abstractC60351j);
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$d */
    public class d implements i<C60338c0> {
        public d() {
        }

        @Override // pj3.C60344f0.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C60338c0 mo188439a(AbstractC60351j abstractC60351j) {
            C60338c0 c60338c0Mo103787C = C60344f0.this.f239971g.mo103787C(abstractC60351j);
            return c60338c0Mo103787C != null ? C60344f0.this.f239971g.mo103788D(abstractC60351j, c60338c0Mo103787C) : c60338c0Mo103787C;
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$e */
    public class e implements i<InterfaceC1166w.a> {
        public e() {
        }

        @Override // pj3.C60344f0.i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC1166w.a mo188439a(AbstractC60351j abstractC60351j) {
            return C60344f0.this.f239971g.mo103791G(abstractC60351j);
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$f */
    public static /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f239985a;

        static {
            int[] iArr = new int[InterfaceC1166w.a.values().length];
            f239985a = iArr;
            try {
                iArr[InterfaceC1166w.a.READ_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f239985a[InterfaceC1166w.a.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f239985a[InterfaceC1166w.a.WRITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f239985a[InterfaceC1166w.a.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$g */
    public static final class g<T> {

        /* renamed from: a */
        public final T f239986a;

        /* renamed from: b */
        public final g<T> f239987b;

        /* renamed from: c */
        public final C34834w f239988c;

        /* renamed from: d */
        public final boolean f239989d;

        /* renamed from: e */
        public final boolean f239990e;

        /* renamed from: f */
        public final boolean f239991f;

        public g(T t14, g<T> gVar, C34834w c34834w, boolean z14, boolean z15, boolean z16) {
            this.f239986a = t14;
            this.f239987b = gVar;
            C34834w c34834w2 = (c34834w == null || c34834w.m104193h()) ? null : c34834w;
            this.f239988c = c34834w2;
            if (z14) {
                if (c34834w2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                }
                if (!c34834w.m104190e()) {
                    z14 = false;
                }
            }
            this.f239989d = z14;
            this.f239990e = z15;
            this.f239991f = z16;
        }

        /* renamed from: a */
        public g<T> m188445a(g<T> gVar) {
            g<T> gVar2 = this.f239987b;
            return gVar2 == null ? m188447c(gVar) : m188447c(gVar2.m188445a(gVar));
        }

        /* renamed from: b */
        public g<T> m188446b() {
            g<T> gVar = this.f239987b;
            if (gVar == null) {
                return this;
            }
            g<T> gVarM188446b = gVar.m188446b();
            if (this.f239988c != null) {
                return gVarM188446b.f239988c == null ? m188447c(null) : m188447c(gVarM188446b);
            }
            if (gVarM188446b.f239988c == null) {
                boolean z14 = this.f239990e;
                if (z14 == gVarM188446b.f239990e) {
                    return m188447c(gVarM188446b);
                }
                if (z14) {
                    return m188447c(null);
                }
            }
            return gVarM188446b;
        }

        /* renamed from: c */
        public g<T> m188447c(g<T> gVar) {
            return gVar == this.f239987b ? this : new g<>(this.f239986a, gVar, this.f239988c, this.f239989d, this.f239990e, this.f239991f);
        }

        /* renamed from: d */
        public g<T> m188448d(T t14) {
            return t14 == this.f239986a ? this : new g<>(t14, this.f239987b, this.f239988c, this.f239989d, this.f239990e, this.f239991f);
        }

        /* renamed from: e */
        public g<T> m188449e() {
            g<T> gVarM188449e;
            if (!this.f239991f) {
                g<T> gVar = this.f239987b;
                return (gVar == null || (gVarM188449e = gVar.m188449e()) == this.f239987b) ? this : m188447c(gVarM188449e);
            }
            g<T> gVar2 = this.f239987b;
            if (gVar2 == null) {
                return null;
            }
            return gVar2.m188449e();
        }

        /* renamed from: f */
        public g<T> m188450f() {
            return this.f239987b == null ? this : new g<>(this.f239986a, null, this.f239988c, this.f239989d, this.f239990e, this.f239991f);
        }

        /* renamed from: g */
        public g<T> m188451g() {
            g<T> gVar = this.f239987b;
            g<T> gVarM188451g = gVar == null ? null : gVar.m188451g();
            return this.f239990e ? m188447c(gVarM188451g) : gVarM188451g;
        }

        public String toString() {
            String str = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", this.f239986a.toString(), Boolean.valueOf(this.f239990e), Boolean.valueOf(this.f239991f), Boolean.valueOf(this.f239989d));
            if (this.f239987b == null) {
                return str;
            }
            return str + ", " + this.f239987b.toString();
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$h */
    public static class h<T extends AbstractC60351j> implements Iterator<T> {

        /* renamed from: d */
        public g<T> f239992d;

        public h(g<T> gVar) {
            this.f239992d = gVar;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public T next() {
            g<T> gVar = this.f239992d;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            T t14 = gVar.f239986a;
            this.f239992d = gVar.f239987b;
            return t14;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f239992d != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: POJOPropertyBuilder.java */
    /* renamed from: pj3.f0$i */
    public interface i<T> {
        /* renamed from: a */
        T mo188439a(AbstractC60351j abstractC60351j);
    }

    public C60344f0(AbstractC40607m<?> abstractC40607m, AbstractC34813b abstractC34813b, boolean z14, C34834w c34834w) {
        this(abstractC40607m, abstractC34813b, z14, c34834w, c34834w);
    }

    /* renamed from: y0 */
    public static <T> g<T> m188388y0(g<T> gVar, g<T> gVar2) {
        return gVar == null ? gVar2 : gVar2 == null ? gVar : gVar.m188445a(gVar2);
    }

    /* renamed from: A0 */
    public void m188389A0() {
        this.f239975k = null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: B */
    public AbstractC60351j mo4001B() {
        if (this.f239969e) {
            return m188568u();
        }
        AbstractC60351j abstractC60351jM188569z = m188569z();
        return abstractC60351jM188569z == null ? m188568u() : abstractC60351jM188569z;
    }

    /* renamed from: B0 */
    public void m188390B0() {
        this.f239974j = m188408Z(this.f239974j);
        this.f239976l = m188408Z(this.f239976l);
        this.f239977m = m188408Z(this.f239977m);
        this.f239975k = m188408Z(this.f239975k);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: C */
    public AbstractC34821j mo4002C() {
        if (this.f239969e) {
            AbstractC60335b abstractC60335bMo4017y = mo4017y();
            return (abstractC60335bMo4017y == null && (abstractC60335bMo4017y = mo4016x()) == null) ? C87928o.m276583Q() : abstractC60335bMo4017y.mo188297f();
        }
        AbstractC60335b abstractC60335bMo4014v = mo4014v();
        if (abstractC60335bMo4014v == null) {
            C60353k c60353kMo4004E = mo4004E();
            if (c60353kMo4004E != null) {
                return c60353kMo4004E.mo188386x(0);
            }
            abstractC60335bMo4014v = mo4016x();
        }
        return (abstractC60335bMo4014v == null && (abstractC60335bMo4014v = mo4017y()) == null) ? C87928o.m276583Q() : abstractC60335bMo4014v.mo188297f();
    }

    /* renamed from: C0 */
    public InterfaceC1166w.a m188391C0(boolean z14, C60340d0 c60340d0) {
        InterfaceC1166w.a aVarM188425o0 = m188425o0();
        if (aVarM188425o0 == null) {
            aVarM188425o0 = InterfaceC1166w.a.AUTO;
        }
        int i14 = f.f239985a[aVarM188425o0.ordinal()];
        if (i14 == 1) {
            if (c60340d0 != null) {
                c60340d0.m188343j(getName());
                Iterator<C34834w> it = m188426p0().iterator();
                while (it.hasNext()) {
                    c60340d0.m188343j(it.next().m104188c());
                }
            }
            this.f239977m = null;
            this.f239975k = null;
            if (!this.f239969e) {
                this.f239974j = null;
            }
        } else if (i14 != 2) {
            if (i14 != 3) {
                this.f239976l = m188409a0(this.f239976l);
                this.f239975k = m188409a0(this.f239975k);
                if (!z14 || this.f239976l == null) {
                    this.f239974j = m188409a0(this.f239974j);
                    this.f239977m = m188409a0(this.f239977m);
                    return aVarM188425o0;
                }
            } else {
                this.f239976l = null;
                if (this.f239969e) {
                    this.f239974j = null;
                    return aVarM188425o0;
                }
            }
        }
        return aVarM188425o0;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: D */
    public Class<?> mo4003D() {
        return mo4002C().m104054r();
    }

    /* renamed from: D0 */
    public void m188392D0() {
        this.f239974j = m188413e0(this.f239974j);
        this.f239976l = m188413e0(this.f239976l);
        this.f239977m = m188413e0(this.f239977m);
        this.f239975k = m188413e0(this.f239975k);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: E */
    public C60353k mo4004E() {
        g<C60353k> gVar = this.f239977m;
        if (gVar == null) {
            return null;
        }
        g<C60353k> gVar2 = gVar.f239987b;
        if (gVar2 == null) {
            return gVar.f239986a;
        }
        for (g<C60353k> gVar3 = gVar2; gVar3 != null; gVar3 = gVar3.f239987b) {
            C60353k c60353kM188410b0 = m188410b0(gVar.f239986a, gVar3.f239986a);
            if (c60353kM188410b0 != gVar.f239986a) {
                if (c60353kM188410b0 != gVar3.f239986a) {
                    return m188411c0(gVar, gVar3);
                }
                gVar = gVar3;
            }
        }
        this.f239977m = gVar.m188450f();
        return gVar.f239986a;
    }

    /* renamed from: E0 */
    public C60344f0 m188393E0(C34834w c34834w) {
        return new C60344f0(this, c34834w);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: F */
    public C34834w mo4005F() {
        AbstractC34813b abstractC34813b;
        AbstractC60351j abstractC60351jMo4001B = mo4001B();
        if (abstractC60351jMo4001B == null || (abstractC34813b = this.f239971g) == null) {
            return null;
        }
        return abstractC34813b.m103826h0(abstractC60351jMo4001B);
    }

    /* renamed from: F0 */
    public C60344f0 m188394F0(String str) {
        C34834w c34834wM104195j = this.f239972h.m104195j(str);
        return c34834wM104195j == this.f239972h ? this : new C60344f0(this, c34834wM104195j);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: G */
    public boolean mo4006G() {
        return this.f239975k != null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: H */
    public boolean mo4007H() {
        return this.f239974j != null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: I */
    public boolean mo4008I(C34834w c34834w) {
        return this.f239972h.equals(c34834w);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: J */
    public boolean mo4009J() {
        return this.f239977m != null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: K */
    public boolean mo4010K() {
        return m188397O(this.f239974j) || m188397O(this.f239976l) || m188397O(this.f239977m) || m188396N(this.f239975k);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: L */
    public boolean mo4011L() {
        return m188396N(this.f239974j) || m188396N(this.f239976l) || m188396N(this.f239977m) || m188396N(this.f239975k);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: M */
    public boolean mo188395M() {
        Boolean bool = (Boolean) m188428q0(new c());
        return bool != null && bool.booleanValue();
    }

    /* renamed from: N */
    public final <T> boolean m188396N(g<T> gVar) {
        while (gVar != null) {
            if (gVar.f239988c != null && gVar.f239989d) {
                return true;
            }
            gVar = gVar.f239987b;
        }
        return false;
    }

    /* renamed from: O */
    public final <T> boolean m188397O(g<T> gVar) {
        while (gVar != null) {
            C34834w c34834w = gVar.f239988c;
            if (c34834w != null && c34834w.m104190e()) {
                return true;
            }
            gVar = gVar.f239987b;
        }
        return false;
    }

    /* renamed from: P */
    public final <T> boolean m188398P(g<T> gVar) {
        while (gVar != null) {
            if (gVar.f239991f) {
                return true;
            }
            gVar = gVar.f239987b;
        }
        return false;
    }

    /* renamed from: Q */
    public final <T> boolean m188399Q(g<T> gVar) {
        while (gVar != null) {
            if (gVar.f239990e) {
                return true;
            }
            gVar = gVar.f239987b;
        }
        return false;
    }

    /* renamed from: R */
    public final <T extends AbstractC60351j> g<T> m188400R(g<T> gVar, C60359q c60359q) {
        AbstractC60351j abstractC60351j = (AbstractC60351j) gVar.f239986a.mo188381q(c60359q);
        g<T> gVar2 = gVar.f239987b;
        g gVarM188447c = gVar;
        if (gVar2 != null) {
            gVarM188447c = gVar.m188447c(m188400R(gVar2, c60359q));
        }
        return gVarM188447c.m188448d(abstractC60351j);
    }

    /* renamed from: S */
    public final void m188401S(Collection<C34834w> collection, Map<C34834w, C60344f0> map, g<?> gVar) {
        for (g gVar2 = gVar; gVar2 != null; gVar2 = gVar2.f239987b) {
            C34834w c34834w = gVar2.f239988c;
            if (gVar2.f239989d && c34834w != null) {
                C60344f0 c60344f0 = map.get(c34834w);
                if (c60344f0 == null) {
                    c60344f0 = new C60344f0(this.f239970f, this.f239971g, this.f239969e, this.f239973i, c34834w);
                    map.put(c34834w, c60344f0);
                }
                if (gVar == this.f239974j) {
                    c60344f0.f239974j = gVar2.m188447c(c60344f0.f239974j);
                } else if (gVar == this.f239976l) {
                    c60344f0.f239976l = gVar2.m188447c(c60344f0.f239976l);
                } else if (gVar == this.f239977m) {
                    c60344f0.f239977m = gVar2.m188447c(c60344f0.f239977m);
                } else {
                    if (gVar != this.f239975k) {
                        throw new IllegalStateException("Internal error: mismatched accessors, property: " + this);
                    }
                    c60344f0.f239975k = gVar2.m188447c(c60344f0.f239975k);
                }
            } else if (gVar2.f239990e) {
                throw new IllegalStateException("Conflicting/ambiguous property name definitions (implicit name " + C1263h.m3874U(this.f239972h) + "): found multiple explicit names: " + collection + ", but also implicit accessor: " + gVar2);
            }
        }
    }

    /* renamed from: T */
    public final Set<C34834w> m188402T(g<? extends AbstractC60351j> gVar, Set<C34834w> set) {
        for (g<? extends AbstractC60351j> gVar2 = gVar; gVar2 != null; gVar2 = gVar2.f239987b) {
            if (gVar2.f239989d && gVar2.f239988c != null) {
                if (set == null) {
                    set = new HashSet<>();
                }
                set.add(gVar2.f239988c);
            }
        }
        return set;
    }

    /* renamed from: U */
    public final <T extends AbstractC60351j> C60359q m188403U(g<T> gVar) {
        C60359q c60359qM188479j = gVar.f239986a.m188479j();
        g<T> gVar2 = gVar.f239987b;
        return gVar2 != null ? C60359q.m188534f(c60359qM188479j, m188403U(gVar2)) : c60359qM188479j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[PHI: r1 r7
  0x0035: PHI (r1v2 boolean) = (r1v0 boolean), (r1v5 boolean) binds: [B:5:0x000b, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r7v4 ij3.v) = (r7v0 ij3.v), (r7v8 ij3.v) binds: [B:5:0x000b, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.C34833v m188404V(ij3.C34833v r7, pj3.AbstractC60351j r8) {
        /*
            r6 = this;
            pj3.j r0 = r6.m188568u()
            r1 = 1
            r2 = 0
            if (r8 == 0) goto L72
            ij3.b r3 = r6.f239971g
            r4 = 0
            if (r3 == 0) goto L35
            if (r0 == 0) goto L24
            java.lang.Boolean r3 = r3.mo103855x(r8)
            if (r3 == 0) goto L24
            boolean r1 = r3.booleanValue()
            if (r1 == 0) goto L23
            ij3.v$a r1 = ij3.C34833v.a.m104184b(r0)
            ij3.v r7 = r7.m104181i(r1)
        L23:
            r1 = r4
        L24:
            ij3.b r3 = r6.f239971g
            aj3.b0$a r3 = r3.mo103812a0(r8)
            if (r3 == 0) goto L35
            aj3.j0 r2 = r3.m3636g()
            aj3.j0 r3 = r3.m3635f()
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 != 0) goto L3c
            if (r2 == 0) goto L3c
            if (r3 != 0) goto L73
        L3c:
            java.lang.Class r8 = r6.m188407Y(r8)
            kj3.m<?> r5 = r6.f239970f
            kj3.g r8 = r5.mo122000j(r8)
            aj3.b0$a r5 = r8.m121950h()
            if (r5 == 0) goto L58
            if (r2 != 0) goto L52
            aj3.j0 r2 = r5.m3636g()
        L52:
            if (r3 != 0) goto L58
            aj3.j0 r3 = r5.m3635f()
        L58:
            if (r1 == 0) goto L73
            if (r0 == 0) goto L73
            java.lang.Boolean r8 = r8.m121949g()
            if (r8 == 0) goto L73
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L70
            ij3.v$a r8 = ij3.C34833v.a.m104185c(r0)
            ij3.v r7 = r7.m104181i(r8)
        L70:
            r1 = r4
            goto L73
        L72:
            r3 = r2
        L73:
            if (r1 != 0) goto L79
            if (r2 == 0) goto L79
            if (r3 != 0) goto La5
        L79:
            kj3.m<?> r8 = r6.f239970f
            aj3.b0$a r8 = r8.mo122008s()
            if (r2 != 0) goto L85
            aj3.j0 r2 = r8.m3636g()
        L85:
            if (r3 != 0) goto L8b
            aj3.j0 r3 = r8.m3635f()
        L8b:
            if (r1 == 0) goto La5
            kj3.m<?> r6 = r6.f239970f
            java.lang.Boolean r6 = r6.mo122004o()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto La5
            if (r0 == 0) goto La5
            ij3.v$a r6 = ij3.C34833v.a.m104183a(r0)
            ij3.v r7 = r7.m104181i(r6)
        La5:
            if (r2 != 0) goto Lab
            if (r3 == 0) goto Laa
            goto Lab
        Laa:
            return r7
        Lab:
            ij3.v r6 = r7.m104182j(r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: pj3.C60344f0.m188404V(ij3.v, pj3.j):ij3.v");
    }

    /* renamed from: W */
    public int m188405W(C60353k c60353k) {
        String strMo188295d = c60353k.mo188295d();
        if (!strMo188295d.startsWith("get") || strMo188295d.length() <= 3) {
            return (!strMo188295d.startsWith("is") || strMo188295d.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    /* renamed from: X */
    public final C60359q m188406X(int i14, g<? extends AbstractC60351j>... gVarArr) {
        C60359q c60359qM188403U = m188403U(gVarArr[i14]);
        do {
            i14++;
            if (i14 >= gVarArr.length) {
                return c60359qM188403U;
            }
        } while (gVarArr[i14] == null);
        return C60359q.m188534f(c60359qM188403U, m188406X(i14, gVarArr));
    }

    /* renamed from: Y */
    public Class<?> m188407Y(AbstractC60351j abstractC60351j) {
        if (abstractC60351j instanceof C60353k) {
            C60353k c60353k = (C60353k) abstractC60351j;
            if (c60353k.mo188385w() > 0) {
                return c60353k.mo188386x(0).m104054r();
            }
        }
        return abstractC60351j.mo188297f().m104054r();
    }

    /* renamed from: Z */
    public final <T> g<T> m188408Z(g<T> gVar) {
        return gVar == null ? gVar : gVar.m188449e();
    }

    /* renamed from: a0 */
    public final <T> g<T> m188409a0(g<T> gVar) {
        return gVar == null ? gVar : gVar.m188451g();
    }

    /* renamed from: b0 */
    public C60353k m188410b0(C60353k c60353k, C60353k c60353k2) {
        Class<?> clsMo188377l = c60353k.mo188377l();
        Class<?> clsMo188377l2 = c60353k2.mo188377l();
        if (clsMo188377l != clsMo188377l2) {
            if (!clsMo188377l.isAssignableFrom(clsMo188377l2)) {
                if (!clsMo188377l2.isAssignableFrom(clsMo188377l)) {
                }
            }
        }
        int iM188412d0 = m188412d0(c60353k2);
        int iM188412d02 = m188412d0(c60353k);
        if (iM188412d0 != iM188412d02) {
            return iM188412d0 < iM188412d02 ? c60353k2 : c60353k;
        }
        AbstractC34813b abstractC34813b = this.f239971g;
        if (abstractC34813b == null) {
            return null;
        }
        return abstractC34813b.mo103856x0(this.f239970f, c60353k, c60353k2);
    }

    /* renamed from: c0 */
    public C60353k m188411c0(g<C60353k> gVar, g<C60353k> gVar2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar.f239986a);
        arrayList.add(gVar2.f239986a);
        for (g<C60353k> gVar3 = gVar2.f239987b; gVar3 != null; gVar3 = gVar3.f239987b) {
            C60353k c60353kM188410b0 = m188410b0(gVar.f239986a, gVar3.f239986a);
            if (c60353kM188410b0 != gVar.f239986a) {
                C60353k c60353k = gVar3.f239986a;
                if (c60353kM188410b0 == c60353k) {
                    arrayList.clear();
                    gVar = gVar3;
                } else {
                    arrayList.add(c60353k);
                }
            }
        }
        if (arrayList.isEmpty()) {
            this.f239977m = gVar.m188450f();
            return gVar.f239986a;
        }
        throw new IllegalArgumentException(String.format("Conflicting setter definitions for property \"%s\": %s", getName(), (String) arrayList.stream().map(new Function() { // from class: pj3.e0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C60353k) obj).mo188480m();
            }
        }).collect(Collectors.joining(" vs "))));
    }

    /* renamed from: d0 */
    public int m188412d0(C60353k c60353k) {
        String strMo188295d = c60353k.mo188295d();
        return (!strMo188295d.startsWith("set") || strMo188295d.length() <= 3) ? 2 : 1;
    }

    /* renamed from: e0 */
    public final <T> g<T> m188413e0(g<T> gVar) {
        return gVar == null ? gVar : gVar.m188446b();
    }

    /* renamed from: f0 */
    public void m188414f0(C60344f0 c60344f0) {
        this.f239974j = m188388y0(this.f239974j, c60344f0.f239974j);
        this.f239975k = m188388y0(this.f239975k, c60344f0.f239975k);
        this.f239976l = m188388y0(this.f239976l, c60344f0.f239976l);
        this.f239977m = m188388y0(this.f239977m, c60344f0.f239977m);
    }

    /* renamed from: g0 */
    public void m188415g0(C60356n c60356n, C34834w c34834w, boolean z14, boolean z15, boolean z16) {
        this.f239975k = new g<>(c60356n, this.f239975k, c34834w, z14, z15, z16);
    }

    @Override // pj3.AbstractC60362t
    public C34833v getMetadata() {
        if (this.f239978n == null) {
            AbstractC60351j abstractC60351jM188435v0 = m188435v0();
            if (abstractC60351jM188435v0 == null) {
                this.f239978n = C34833v.f132496m;
            } else {
                Boolean boolMo103843q0 = this.f239971g.mo103843q0(abstractC60351jM188435v0);
                String strMo103795K = this.f239971g.mo103795K(abstractC60351jM188435v0);
                Integer numMo103800P = this.f239971g.mo103800P(abstractC60351jM188435v0);
                String strMo103794J = this.f239971g.mo103794J(abstractC60351jM188435v0);
                if (boolMo103843q0 == null && numMo103800P == null && strMo103794J == null) {
                    C34833v c34833vM104180h = C34833v.f132496m;
                    if (strMo103795K != null) {
                        c34833vM104180h = c34833vM104180h.m104180h(strMo103795K);
                    }
                    this.f239978n = c34833vM104180h;
                } else {
                    this.f239978n = C34833v.m104173a(boolMo103843q0, strMo103795K, numMo103800P, strMo103794J);
                }
                if (!this.f239969e) {
                    this.f239978n = m188404V(this.f239978n, abstractC60351jM188435v0);
                }
            }
        }
        return this.f239978n;
    }

    @Override // pj3.AbstractC60362t, ak3.InterfaceC1273r
    public String getName() {
        C34834w c34834w = this.f239972h;
        if (c34834w == null) {
            return null;
        }
        return c34834w.m104188c();
    }

    /* renamed from: h0 */
    public void m188416h0(C60347h c60347h, C34834w c34834w, boolean z14, boolean z15, boolean z16) {
        this.f239974j = new g<>(c60347h, this.f239974j, c34834w, z14, z15, z16);
    }

    /* renamed from: i0 */
    public void m188417i0(C60353k c60353k, C34834w c34834w, boolean z14, boolean z15, boolean z16) {
        this.f239976l = new g<>(c60353k, this.f239976l, c34834w, z14, z15, z16);
    }

    /* renamed from: j0 */
    public void m188418j0(C60353k c60353k, C34834w c34834w, boolean z14, boolean z15, boolean z16) {
        this.f239977m = new g<>(c60353k, this.f239977m, c34834w, z14, z15, z16);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: k */
    public boolean mo188419k() {
        return (this.f239975k == null && this.f239977m == null && this.f239974j == null) ? false : true;
    }

    /* renamed from: k0 */
    public boolean m188420k0() {
        return m188398P(this.f239974j) || m188398P(this.f239976l) || m188398P(this.f239977m) || m188398P(this.f239975k);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: l */
    public C34834w mo4012l() {
        return this.f239972h;
    }

    /* renamed from: l0 */
    public boolean m188421l0() {
        return m188399Q(this.f239974j) || m188399Q(this.f239976l) || m188399Q(this.f239977m) || m188399Q(this.f239975k);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: m */
    public boolean mo188422m() {
        return (this.f239976l == null && this.f239974j == null) ? false : true;
    }

    @Override // java.lang.Comparable
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public int compareTo(C60344f0 c60344f0) {
        if (this.f239975k != null) {
            if (c60344f0.f239975k == null) {
                return -1;
            }
        } else if (c60344f0.f239975k != null) {
            return 1;
        }
        return getName().compareTo(c60344f0.getName());
    }

    /* renamed from: n0 */
    public Collection<C60344f0> m188424n0(Collection<C34834w> collection) {
        HashMap map = new HashMap();
        m188401S(collection, map, this.f239974j);
        m188401S(collection, map, this.f239976l);
        m188401S(collection, map, this.f239977m);
        m188401S(collection, map, this.f239975k);
        return map.values();
    }

    /* renamed from: o0 */
    public InterfaceC1166w.a m188425o0() {
        return (InterfaceC1166w.a) m188429r0(new e(), InterfaceC1166w.a.AUTO);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: p */
    public InterfaceC1160r.b mo4013p() {
        AbstractC60351j abstractC60351jM188568u = m188568u();
        AbstractC34813b abstractC34813b = this.f239971g;
        InterfaceC1160r.b bVarMo103798N = abstractC34813b == null ? null : abstractC34813b.mo103798N(abstractC60351jM188568u);
        return bVarMo103798N == null ? InterfaceC1160r.b.m3698c() : bVarMo103798N;
    }

    /* renamed from: p0 */
    public Set<C34834w> m188426p0() {
        Set<C34834w> setM188402T = m188402T(this.f239975k, m188402T(this.f239977m, m188402T(this.f239976l, m188402T(this.f239974j, null))));
        return setM188402T == null ? Collections.EMPTY_SET : setM188402T;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: q */
    public C60338c0 mo188427q() {
        return (C60338c0) m188428q0(new d());
    }

    /* renamed from: q0 */
    public <T> T m188428q0(i<T> iVar) {
        g<C60353k> gVar;
        g<C60347h> gVar2;
        if (this.f239971g != null) {
            if (this.f239969e) {
                g<C60353k> gVar3 = this.f239976l;
                if (gVar3 != null) {
                    tMo188439a = iVar.mo188439a(gVar3.f239986a);
                }
            } else {
                g<C60356n> gVar4 = this.f239975k;
                tMo188439a = gVar4 != null ? iVar.mo188439a(gVar4.f239986a) : null;
                if (tMo188439a == null && (gVar = this.f239977m) != null) {
                    tMo188439a = iVar.mo188439a(gVar.f239986a);
                }
            }
            if (tMo188439a == null && (gVar2 = this.f239974j) != null) {
                return iVar.mo188439a(gVar2.f239986a);
            }
        }
        return tMo188439a;
    }

    /* renamed from: r0 */
    public <T> T m188429r0(i<T> iVar, T t14) {
        T tMo188439a;
        T tMo188439a2;
        T tMo188439a3;
        T tMo188439a4;
        T tMo188439a5;
        T tMo188439a6;
        T tMo188439a7;
        T tMo188439a8;
        if (this.f239971g == null) {
            return null;
        }
        if (this.f239969e) {
            g<C60353k> gVar = this.f239976l;
            if (gVar != null && (tMo188439a8 = iVar.mo188439a(gVar.f239986a)) != null && tMo188439a8 != t14) {
                return tMo188439a8;
            }
            g<C60347h> gVar2 = this.f239974j;
            if (gVar2 != null && (tMo188439a7 = iVar.mo188439a(gVar2.f239986a)) != null && tMo188439a7 != t14) {
                return tMo188439a7;
            }
            g<C60356n> gVar3 = this.f239975k;
            if (gVar3 != null && (tMo188439a6 = iVar.mo188439a(gVar3.f239986a)) != null && tMo188439a6 != t14) {
                return tMo188439a6;
            }
            g<C60353k> gVar4 = this.f239977m;
            if (gVar4 == null || (tMo188439a5 = iVar.mo188439a(gVar4.f239986a)) == null || tMo188439a5 == t14) {
                return null;
            }
            return tMo188439a5;
        }
        g<C60356n> gVar5 = this.f239975k;
        if (gVar5 != null && (tMo188439a4 = iVar.mo188439a(gVar5.f239986a)) != null && tMo188439a4 != t14) {
            return tMo188439a4;
        }
        g<C60353k> gVar6 = this.f239977m;
        if (gVar6 != null && (tMo188439a3 = iVar.mo188439a(gVar6.f239986a)) != null && tMo188439a3 != t14) {
            return tMo188439a3;
        }
        g<C60347h> gVar7 = this.f239974j;
        if (gVar7 != null && (tMo188439a2 = iVar.mo188439a(gVar7.f239986a)) != null && tMo188439a2 != t14) {
            return tMo188439a2;
        }
        g<C60353k> gVar8 = this.f239976l;
        if (gVar8 == null || (tMo188439a = iVar.mo188439a(gVar8.f239986a)) == null || tMo188439a == t14) {
            return null;
        }
        return tMo188439a;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: s */
    public AbstractC34813b.a mo188430s() {
        AbstractC34813b.a aVar = this.f239979o;
        if (aVar != null) {
            if (aVar == f239968p) {
                return null;
            }
            return aVar;
        }
        AbstractC34813b.a aVar2 = (AbstractC34813b.a) m188428q0(new b());
        this.f239979o = aVar2 == null ? f239968p : aVar2;
        return aVar2;
    }

    /* renamed from: s0 */
    public C60347h m188431s0() {
        g<C60347h> gVar = this.f239974j;
        if (gVar == null) {
            return null;
        }
        return gVar.f239986a;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: t */
    public Class<?>[] mo188432t() {
        return (Class[]) m188428q0(new a());
    }

    /* renamed from: t0 */
    public C60353k m188433t0() {
        g<C60353k> gVar = this.f239976l;
        if (gVar == null) {
            return null;
        }
        return gVar.f239986a;
    }

    public String toString() {
        return "[Property '" + this.f239972h + "'; ctors: " + this.f239975k + ", field(s): " + this.f239974j + ", getter(s): " + this.f239976l + ", setter(s): " + this.f239977m + "]";
    }

    /* renamed from: u0 */
    public String m188434u0() {
        return this.f239973i.m104188c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pj3.AbstractC60362t
    /* renamed from: v */
    public C60356n mo4014v() {
        g gVar = this.f239975k;
        if (gVar == null) {
            return null;
        }
        while (!(((C60356n) gVar.f239986a).m188523s() instanceof C60343f)) {
            gVar = gVar.f239987b;
            if (gVar == null) {
                return this.f239975k.f239986a;
            }
        }
        return (C60356n) gVar.f239986a;
    }

    /* renamed from: v0 */
    public AbstractC60351j m188435v0() {
        if (this.f239969e) {
            g<C60353k> gVar = this.f239976l;
            if (gVar != null) {
                return gVar.f239986a;
            }
            g<C60347h> gVar2 = this.f239974j;
            if (gVar2 != null) {
                return gVar2.f239986a;
            }
            return null;
        }
        g<C60356n> gVar3 = this.f239975k;
        if (gVar3 != null) {
            return gVar3.f239986a;
        }
        g<C60353k> gVar4 = this.f239977m;
        if (gVar4 != null) {
            return gVar4.f239986a;
        }
        g<C60347h> gVar5 = this.f239974j;
        if (gVar5 != null) {
            return gVar5.f239986a;
        }
        g<C60353k> gVar6 = this.f239976l;
        if (gVar6 != null) {
            return gVar6.f239986a;
        }
        return null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: w */
    public Iterator<C60356n> mo4015w() {
        g<C60356n> gVar = this.f239975k;
        return gVar == null ? C1263h.m3906n() : new h(gVar);
    }

    /* renamed from: w0 */
    public C60353k m188436w0() {
        g<C60353k> gVar = this.f239977m;
        if (gVar == null) {
            return null;
        }
        return gVar.f239986a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pj3.AbstractC60362t
    /* renamed from: x */
    public C60347h mo4016x() {
        g<C60347h> gVar = this.f239974j;
        if (gVar == null) {
            return null;
        }
        C60347h c60347h = gVar.f239986a;
        for (g gVar2 = gVar.f239987b; gVar2 != null; gVar2 = gVar2.f239987b) {
            C60347h c60347h2 = (C60347h) gVar2.f239986a;
            Class<?> clsMo188377l = c60347h.mo188377l();
            Class<?> clsMo188377l2 = c60347h2.mo188377l();
            if (clsMo188377l != clsMo188377l2) {
                if (clsMo188377l.isAssignableFrom(clsMo188377l2)) {
                    c60347h = c60347h2;
                } else if (clsMo188377l2.isAssignableFrom(clsMo188377l)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + getName() + "\": " + c60347h.mo188480m() + " vs " + c60347h2.mo188480m());
        }
        return c60347h;
    }

    /* renamed from: x0 */
    public boolean m188437x0() {
        return this.f239976l != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // pj3.AbstractC60362t
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public pj3.C60353k mo4017y() {
        /*
            r5 = this;
            pj3.f0$g<pj3.k> r0 = r5.f239976l
            if (r0 != 0) goto L6
            r5 = 0
            return r5
        L6:
            pj3.f0$g<T> r1 = r0.f239987b
            if (r1 != 0) goto Lf
            T r5 = r0.f239986a
            pj3.k r5 = (pj3.C60353k) r5
            return r5
        Lf:
            if (r1 == 0) goto L84
            T r2 = r0.f239986a
            pj3.k r2 = (pj3.C60353k) r2
            java.lang.Class r2 = r2.mo188377l()
            T r3 = r1.f239986a
            pj3.k r3 = (pj3.C60353k) r3
            java.lang.Class r3 = r3.mo188377l()
            if (r2 == r3) goto L31
            boolean r4 = r2.isAssignableFrom(r3)
            if (r4 == 0) goto L2a
            goto L45
        L2a:
            boolean r2 = r3.isAssignableFrom(r2)
            if (r2 == 0) goto L31
            goto L46
        L31:
            T r2 = r1.f239986a
            pj3.k r2 = (pj3.C60353k) r2
            int r2 = r5.m188405W(r2)
            T r3 = r0.f239986a
            pj3.k r3 = (pj3.C60353k) r3
            int r3 = r5.m188405W(r3)
            if (r2 == r3) goto L49
            if (r2 >= r3) goto L46
        L45:
            r0 = r1
        L46:
            pj3.f0$g<T> r1 = r1.f239987b
            goto Lf
        L49:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Conflicting getter definitions for property \""
            r3.append(r4)
            java.lang.String r5 = r5.getName()
            r3.append(r5)
            java.lang.String r5 = "\": "
            r3.append(r5)
            T r5 = r0.f239986a
            pj3.k r5 = (pj3.C60353k) r5
            java.lang.String r5 = r5.mo188480m()
            r3.append(r5)
            java.lang.String r5 = " vs "
            r3.append(r5)
            T r5 = r1.f239986a
            pj3.k r5 = (pj3.C60353k) r5
            java.lang.String r5 = r5.mo188480m()
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            r2.<init>(r5)
            throw r2
        L84:
            pj3.f0$g r1 = r0.m188450f()
            r5.f239976l = r1
            T r5 = r0.f239986a
            pj3.k r5 = (pj3.C60353k) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: pj3.C60344f0.mo4017y():pj3.k");
    }

    /* renamed from: z0 */
    public void m188438z0(boolean z14) {
        if (z14) {
            g<C60353k> gVar = this.f239976l;
            if (gVar != null) {
                this.f239976l = m188400R(this.f239976l, m188406X(0, gVar, this.f239974j, this.f239975k, this.f239977m));
                return;
            }
            g<C60347h> gVar2 = this.f239974j;
            if (gVar2 != null) {
                this.f239974j = m188400R(this.f239974j, m188406X(0, gVar2, this.f239975k, this.f239977m));
                return;
            }
            return;
        }
        g<C60356n> gVar3 = this.f239975k;
        if (gVar3 != null) {
            this.f239975k = m188400R(this.f239975k, m188406X(0, gVar3, this.f239977m, this.f239974j, this.f239976l));
            return;
        }
        g<C60353k> gVar4 = this.f239977m;
        if (gVar4 != null) {
            this.f239977m = m188400R(this.f239977m, m188406X(0, gVar4, this.f239974j, this.f239976l));
            return;
        }
        g<C60347h> gVar5 = this.f239974j;
        if (gVar5 != null) {
            this.f239974j = m188400R(this.f239974j, m188406X(0, gVar5, this.f239976l));
        }
    }

    public C60344f0(AbstractC40607m<?> abstractC40607m, AbstractC34813b abstractC34813b, boolean z14, C34834w c34834w, C34834w c34834w2) {
        this.f239970f = abstractC40607m;
        this.f239971g = abstractC34813b;
        this.f239973i = c34834w;
        this.f239972h = c34834w2;
        this.f239969e = z14;
    }

    public C60344f0(C60344f0 c60344f0, C34834w c34834w) {
        this.f239970f = c60344f0.f239970f;
        this.f239971g = c60344f0.f239971g;
        this.f239973i = c60344f0.f239973i;
        this.f239972h = c34834w;
        this.f239974j = c60344f0.f239974j;
        this.f239975k = c60344f0.f239975k;
        this.f239976l = c60344f0.f239976l;
        this.f239977m = c60344f0.f239977m;
        this.f239969e = c60344f0.f239969e;
    }
}
