package fe0;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import xe0.C82587k;

/* compiled from: LruArrayPool.java */
/* renamed from: fe0.i */
/* loaded from: classes17.dex */
public final class C27046i implements InterfaceC27039b {

    /* renamed from: a */
    public final C27044g<a, Object> f99146a = new C27044g<>();

    /* renamed from: b */
    public final b f99147b = new b();

    /* renamed from: c */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f99148c = new HashMap();

    /* renamed from: d */
    public final Map<Class<?>, InterfaceC27038a<?>> f99149d = new HashMap();

    /* renamed from: e */
    public final int f99150e;

    /* renamed from: f */
    public int f99151f;

    /* compiled from: LruArrayPool.java */
    /* renamed from: fe0.i$a */
    public static final class a implements InterfaceC27049l {

        /* renamed from: a */
        public final b f99152a;

        /* renamed from: b */
        public int f99153b;

        /* renamed from: c */
        public Class<?> f99154c;

        public a(b bVar) {
            this.f99152a = bVar;
        }

        @Override // fe0.InterfaceC27049l
        /* renamed from: a */
        public void mo80271a() {
            this.f99152a.m80240c(this);
        }

        /* renamed from: b */
        public void m80272b(int i14, Class<?> cls) {
            this.f99153b = i14;
            this.f99154c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f99153b == aVar.f99153b && this.f99154c == aVar.f99154c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i14 = this.f99153b * 31;
            Class<?> cls = this.f99154c;
            return i14 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f99153b + "array=" + this.f99154c + '}';
        }
    }

    /* compiled from: LruArrayPool.java */
    /* renamed from: fe0.i$b */
    public static final class b extends AbstractC27040c<a> {
        @Override // fe0.AbstractC27040c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo80238a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m80274e(int i14, Class<?> cls) {
            a aVarM80239b = m80239b();
            aVarM80239b.m80272b(i14, cls);
            return aVarM80239b;
        }
    }

    public C27046i(int i14) {
        this.f99150e = i14;
    }

    @Override // fe0.InterfaceC27039b
    /* renamed from: a */
    public synchronized void mo80234a(int i14) {
        try {
            if (i14 >= 40) {
                mo80235b();
            } else if (i14 >= 20 || i14 == 15) {
                m80262g(this.f99150e / 2);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // fe0.InterfaceC27039b
    /* renamed from: b */
    public synchronized void mo80235b() {
        m80262g(0);
    }

    @Override // fe0.InterfaceC27039b
    /* renamed from: c */
    public synchronized <T> T mo80236c(int i14, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = m80267l(cls).ceilingKey(Integer.valueOf(i14));
        } catch (Throwable th4) {
            throw th4;
        }
        return (T) m80266k(m80270o(i14, numCeilingKey) ? this.f99147b.m80274e(numCeilingKey.intValue(), cls) : this.f99147b.m80274e(i14, cls), cls);
    }

    @Override // fe0.InterfaceC27039b
    /* renamed from: d */
    public synchronized <T> T mo80237d(int i14, Class<T> cls) {
        return (T) m80266k(this.f99147b.m80274e(i14, cls), cls);
    }

    /* renamed from: e */
    public final void m80260e(int i14, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM80267l = m80267l(cls);
        Integer num = navigableMapM80267l.get(Integer.valueOf(i14));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM80267l.remove(Integer.valueOf(i14));
                return;
            } else {
                navigableMapM80267l.put(Integer.valueOf(i14), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i14 + ", this: " + this);
    }

    /* renamed from: f */
    public final void m80261f() {
        m80262g(this.f99150e);
    }

    /* renamed from: g */
    public final void m80262g(int i14) {
        while (this.f99151f > i14) {
            Object objM80254f = this.f99146a.m80254f();
            C82587k.m260876d(objM80254f);
            InterfaceC27038a interfaceC27038aM80263h = m80263h(objM80254f);
            this.f99151f -= interfaceC27038aM80263h.mo80232a(objM80254f) * interfaceC27038aM80263h.mo80233b();
            m80260e(interfaceC27038aM80263h.mo80232a(objM80254f), objM80254f.getClass());
            if (Log.isLoggable(interfaceC27038aM80263h.getTag(), 2)) {
                Log.v(interfaceC27038aM80263h.getTag(), "evicted: " + interfaceC27038aM80263h.mo80232a(objM80254f));
            }
        }
    }

    /* renamed from: h */
    public final <T> InterfaceC27038a<T> m80263h(T t14) {
        return m80264i(t14.getClass());
    }

    /* renamed from: i */
    public final <T> InterfaceC27038a<T> m80264i(Class<T> cls) {
        InterfaceC27038a<T> c27043f;
        InterfaceC27038a<T> interfaceC27038a = (InterfaceC27038a) this.f99149d.get(cls);
        if (interfaceC27038a != null) {
            return interfaceC27038a;
        }
        if (cls.equals(int[].class)) {
            c27043f = new C27045h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            c27043f = new C27043f();
        }
        this.f99149d.put(cls, c27043f);
        return c27043f;
    }

    /* renamed from: j */
    public final <T> T m80265j(a aVar) {
        return (T) this.f99146a.m80250a(aVar);
    }

    /* renamed from: k */
    public final <T> T m80266k(a aVar, Class<T> cls) {
        InterfaceC27038a<T> interfaceC27038aM80264i = m80264i(cls);
        T t14 = (T) m80265j(aVar);
        if (t14 != null) {
            this.f99151f -= interfaceC27038aM80264i.mo80232a(t14) * interfaceC27038aM80264i.mo80233b();
            m80260e(interfaceC27038aM80264i.mo80232a(t14), cls);
        }
        if (t14 != null) {
            return t14;
        }
        if (Log.isLoggable(interfaceC27038aM80264i.getTag(), 2)) {
            Log.v(interfaceC27038aM80264i.getTag(), "Allocated " + aVar.f99153b + " bytes");
        }
        return interfaceC27038aM80264i.newArray(aVar.f99153b);
    }

    /* renamed from: l */
    public final NavigableMap<Integer, Integer> m80267l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f99148c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f99148c.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: m */
    public final boolean m80268m() {
        int i14 = this.f99151f;
        return i14 == 0 || this.f99150e / i14 >= 2;
    }

    /* renamed from: n */
    public final boolean m80269n(int i14) {
        return i14 <= this.f99150e / 2;
    }

    /* renamed from: o */
    public final boolean m80270o(int i14, Integer num) {
        if (num != null) {
            return m80268m() || num.intValue() <= i14 * 8;
        }
        return false;
    }

    @Override // fe0.InterfaceC27039b
    public synchronized <T> void put(T t14) {
        Class<?> cls = t14.getClass();
        InterfaceC27038a<T> interfaceC27038aM80264i = m80264i(cls);
        int iMo80232a = interfaceC27038aM80264i.mo80232a(t14);
        int iMo80233b = interfaceC27038aM80264i.mo80233b() * iMo80232a;
        if (m80269n(iMo80233b)) {
            a aVarM80274e = this.f99147b.m80274e(iMo80232a, cls);
            this.f99146a.m80253d(aVarM80274e, t14);
            NavigableMap<Integer, Integer> navigableMapM80267l = m80267l(cls);
            Integer num = navigableMapM80267l.get(Integer.valueOf(aVarM80274e.f99153b));
            Integer numValueOf = Integer.valueOf(aVarM80274e.f99153b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM80267l.put(numValueOf, Integer.valueOf(iIntValue));
            this.f99151f += iMo80233b;
            m80261f();
        }
    }
}
