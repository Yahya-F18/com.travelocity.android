package hn3;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Component.java */
/* renamed from: hn3.c */
/* loaded from: classes10.dex */
public final class C32502c<T> {

    /* renamed from: a */
    public final String f122192a;

    /* renamed from: b */
    public final Set<C32499a0<? super T>> f122193b;

    /* renamed from: c */
    public final Set<C32516q> f122194c;

    /* renamed from: d */
    public final int f122195d;

    /* renamed from: e */
    public final int f122196e;

    /* renamed from: f */
    public final InterfaceC32506g<T> f122197f;

    /* renamed from: g */
    public final Set<Class<?>> f122198g;

    /* renamed from: c */
    public static <T> b<T> m96207c(C32499a0<T> c32499a0) {
        return new b<>(c32499a0, new C32499a0[0]);
    }

    @SafeVarargs
    /* renamed from: d */
    public static <T> b<T> m96208d(C32499a0<T> c32499a0, C32499a0<? super T>... c32499a0Arr) {
        return new b<>(c32499a0, c32499a0Arr);
    }

    /* renamed from: e */
    public static <T> b<T> m96209e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    /* renamed from: f */
    public static <T> b<T> m96210f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    /* renamed from: l */
    public static <T> C32502c<T> m96211l(final T t14, Class<T> cls) {
        return m96212m(cls).m96228f(new InterfaceC32506g() { // from class: hn3.a
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return C32502c.m96206b(t14, interfaceC32503d);
            }
        }).m96226d();
    }

    /* renamed from: m */
    public static <T> b<T> m96212m(Class<T> cls) {
        return m96209e(cls).m96229g();
    }

    @SafeVarargs
    /* renamed from: q */
    public static <T> C32502c<T> m96213q(final T t14, Class<T> cls, Class<? super T>... clsArr) {
        return m96210f(cls, clsArr).m96228f(new InterfaceC32506g() { // from class: hn3.b
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return C32502c.m96205a(t14, interfaceC32503d);
            }
        }).m96226d();
    }

    /* renamed from: g */
    public Set<C32516q> m96214g() {
        return this.f122194c;
    }

    /* renamed from: h */
    public InterfaceC32506g<T> m96215h() {
        return this.f122197f;
    }

    /* renamed from: i */
    public String m96216i() {
        return this.f122192a;
    }

    /* renamed from: j */
    public Set<C32499a0<? super T>> m96217j() {
        return this.f122193b;
    }

    /* renamed from: k */
    public Set<Class<?>> m96218k() {
        return this.f122198g;
    }

    /* renamed from: n */
    public boolean m96219n() {
        return this.f122195d == 1;
    }

    /* renamed from: o */
    public boolean m96220o() {
        return this.f122195d == 2;
    }

    /* renamed from: p */
    public boolean m96221p() {
        return this.f122196e == 0;
    }

    /* renamed from: r */
    public C32502c<T> m96222r(InterfaceC32506g<T> interfaceC32506g) {
        return new C32502c<>(this.f122192a, this.f122193b, this.f122194c, this.f122195d, this.f122196e, interfaceC32506g, this.f122198g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f122193b.toArray()) + ">{" + this.f122195d + ", type=" + this.f122196e + ", deps=" + Arrays.toString(this.f122194c.toArray()) + "}";
    }

    /* compiled from: Component.java */
    /* renamed from: hn3.c$b */
    public static class b<T> {

        /* renamed from: a */
        public String f122199a;

        /* renamed from: b */
        public final Set<C32499a0<? super T>> f122200b;

        /* renamed from: c */
        public final Set<C32516q> f122201c;

        /* renamed from: d */
        public int f122202d;

        /* renamed from: e */
        public int f122203e;

        /* renamed from: f */
        public InterfaceC32506g<T> f122204f;

        /* renamed from: g */
        public final Set<Class<?>> f122205g;

        /* renamed from: b */
        public b<T> m96224b(C32516q c32516q) {
            C32525z.m96302c(c32516q, "Null dependency");
            m96232j(c32516q.m96281c());
            this.f122201c.add(c32516q);
            return this;
        }

        /* renamed from: c */
        public b<T> m96225c() {
            return m96231i(1);
        }

        /* renamed from: d */
        public C32502c<T> m96226d() {
            C32525z.m96303d(this.f122204f != null, "Missing required property: factory.");
            return new C32502c<>(this.f122199a, new HashSet(this.f122200b), new HashSet(this.f122201c), this.f122202d, this.f122203e, this.f122204f, this.f122205g);
        }

        /* renamed from: e */
        public b<T> m96227e() {
            return m96231i(2);
        }

        /* renamed from: f */
        public b<T> m96228f(InterfaceC32506g<T> interfaceC32506g) {
            this.f122204f = (InterfaceC32506g) C32525z.m96302c(interfaceC32506g, "Null factory");
            return this;
        }

        /* renamed from: g */
        public final b<T> m96229g() {
            this.f122203e = 1;
            return this;
        }

        /* renamed from: h */
        public b<T> m96230h(@NonNull String str) {
            this.f122199a = str;
            return this;
        }

        /* renamed from: i */
        public final b<T> m96231i(int i14) {
            C32525z.m96303d(this.f122202d == 0, "Instantiation type has already been set.");
            this.f122202d = i14;
            return this;
        }

        /* renamed from: j */
        public final void m96232j(C32499a0<?> c32499a0) {
            C32525z.m96300a(!this.f122200b.contains(c32499a0), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @SafeVarargs
        public b(Class<T> cls, Class<? super T>... clsArr) {
            this.f122199a = null;
            HashSet hashSet = new HashSet();
            this.f122200b = hashSet;
            this.f122201c = new HashSet();
            this.f122202d = 0;
            this.f122203e = 0;
            this.f122205g = new HashSet();
            C32525z.m96302c(cls, "Null interface");
            hashSet.add(C32499a0.m96196b(cls));
            for (Class<? super T> cls2 : clsArr) {
                C32525z.m96302c(cls2, "Null interface");
                this.f122200b.add(C32499a0.m96196b(cls2));
            }
        }

        @SafeVarargs
        public b(C32499a0<T> c32499a0, C32499a0<? super T>... c32499a0Arr) {
            this.f122199a = null;
            HashSet hashSet = new HashSet();
            this.f122200b = hashSet;
            this.f122201c = new HashSet();
            this.f122202d = 0;
            this.f122203e = 0;
            this.f122205g = new HashSet();
            C32525z.m96302c(c32499a0, "Null interface");
            hashSet.add(c32499a0);
            for (C32499a0<? super T> c32499a02 : c32499a0Arr) {
                C32525z.m96302c(c32499a02, "Null interface");
            }
            Collections.addAll(this.f122200b, c32499a0Arr);
        }
    }

    public C32502c(String str, Set<C32499a0<? super T>> set, Set<C32516q> set2, int i14, int i15, InterfaceC32506g<T> interfaceC32506g, Set<Class<?>> set3) {
        this.f122192a = str;
        this.f122193b = Collections.unmodifiableSet(set);
        this.f122194c = Collections.unmodifiableSet(set2);
        this.f122195d = i14;
        this.f122196e = i15;
        this.f122197f = interfaceC32506g;
        this.f122198g = Collections.unmodifiableSet(set3);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m96205a(Object obj, InterfaceC32503d interfaceC32503d) {
        return obj;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m96206b(Object obj, InterfaceC32503d interfaceC32503d) {
        return obj;
    }
}
