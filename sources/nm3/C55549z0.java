package nm3;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import mm3.C52605m;
import mm3.C52609q;
import mm3.InterfaceC52600h;
import nm3.C55538v1;

/* compiled from: Maps.java */
/* renamed from: nm3.z0 */
/* loaded from: classes10.dex */
public final class C55549z0 {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* compiled from: Maps.java */
    /* renamed from: nm3.z0$a */
    public class a<K, V> extends AbstractC55550z1<Map.Entry<K, V>, V> {
        public a(Iterator it) {
            super(it);
        }

        @Override // nm3.AbstractC55550z1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public V mo173083a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Maps.java */
    /* renamed from: nm3.z0$b */
    public static abstract class b implements InterfaceC52600h<Map.Entry<?, ?>, Object> {

        /* renamed from: d */
        public static final b f219933d = new a("KEY", 0);

        /* renamed from: e */
        public static final b f219934e = new C90004b("VALUE", 1);

        /* renamed from: f */
        public static final /* synthetic */ b[] f219935f = m173303a();

        /* compiled from: Maps.java */
        /* renamed from: nm3.z0$b$a */
        public enum a extends b {
            public a(String str, int i14) {
                super(str, i14, null);
            }

            @Override // mm3.InterfaceC52600h
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* compiled from: Maps.java */
        /* renamed from: nm3.z0$b$b, reason: collision with other inner class name */
        public enum C90004b extends b {
            public C90004b(String str, int i14) {
                super(str, i14, null);
            }

            @Override // mm3.InterfaceC52600h
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        public b(String str, int i14) {
        }

        /* renamed from: a */
        public static /* synthetic */ b[] m173303a() {
            return new b[]{f219933d, f219934e};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f219935f.clone();
        }

        public /* synthetic */ b(String str, int i14, C55546y0 c55546y0) {
            this(str, i14);
        }
    }

    /* compiled from: Maps.java */
    /* renamed from: nm3.z0$c */
    public static abstract class c<K, V> extends C55538v1.e<Map.Entry<K, V>> {
        /* renamed from: b */
        public abstract Map<K, V> mo172795b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo172795b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo172795b().isEmpty();
        }

        @Override // nm3.C55538v1.e, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C52609q.m165296q(collection));
            } catch (UnsupportedOperationException unused) {
                return C55538v1.m173093j(this, collection.iterator());
            }
        }

        @Override // nm3.C55538v1.e, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C52609q.m165296q(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM173090g = C55538v1.m173090g(collection.size());
                for (Object obj : collection) {
                    if (this.contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM173090g.add(((Map.Entry) obj).getKey());
                    }
                }
                return this.mo172795b().keySet().retainAll(hashSetM173090g);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo172795b().size();
        }
    }

    /* compiled from: Maps.java */
    /* renamed from: nm3.z0$d */
    public static class d<K, V> extends C55538v1.e<K> {

        /* renamed from: d */
        public final Map<K, V> f219936d;

        public d(Map<K, V> map) {
            this.f219936d = (Map) C52609q.m165296q(map);
        }

        /* renamed from: b */
        public Map<K, V> m173306b() {
            return this.f219936d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m173306b().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m173306b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m173306b().size();
        }
    }

    /* compiled from: Maps.java */
    /* renamed from: nm3.z0$e */
    public static class e<K, V> extends AbstractCollection<V> {

        /* renamed from: d */
        public final Map<K, V> f219937d;

        public e(Map<K, V> map) {
            this.f219937d = (Map) C52609q.m165296q(map);
        }

        /* renamed from: b */
        public final Map<K, V> m173307b() {
            return this.f219937d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m173307b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m173307b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m173307b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C55549z0.m173301m(m173307b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : this.m173307b().entrySet()) {
                    if (C52605m.m165271a(obj, entry.getValue())) {
                        this.m173307b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) C52609q.m165296q(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM173089f = C55538v1.m173089f();
                for (Map.Entry<K, V> entry : this.m173307b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM173089f.add(entry.getKey());
                    }
                }
                return this.m173307b().keySet().removeAll(hashSetM173089f);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) C52609q.m165296q(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM173089f = C55538v1.m173089f();
                for (Map.Entry<K, V> entry : this.m173307b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM173089f.add(entry.getKey());
                    }
                }
                return this.m173307b().keySet().retainAll(hashSetM173089f);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m173307b().size();
        }
    }

    /* compiled from: Maps.java */
    /* renamed from: nm3.z0$f */
    public static abstract class f<K, V> extends AbstractMap<K, V> {

        /* renamed from: d */
        public transient Set<Map.Entry<K, V>> f219938d;

        /* renamed from: e */
        public transient Collection<V> f219939e;

        /* renamed from: a */
        public abstract Set<Map.Entry<K, V>> mo172791a();

        /* renamed from: b */
        public Collection<V> m173308b() {
            return new e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f219938d;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setMo172791a = mo172791a();
            this.f219938d = setMo172791a;
            return setMo172791a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f219939e;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionM173308b = m173308b();
            this.f219939e = collectionM173308b;
            return collectionM173308b;
        }
    }

    /* renamed from: a */
    public static int m173289a(int i14) {
        if (i14 < 3) {
            C55539w.m173097b(i14, "expectedSize");
            return i14 + 1;
        }
        if (i14 < 1073741824) {
            return (int) Math.ceil(i14 / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: b */
    public static boolean m173290b(Map<?, ?> map, Object obj) {
        return C55531t0.m173047f(m173301m(map.entrySet().iterator()), obj);
    }

    /* renamed from: c */
    public static boolean m173291c(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: d */
    public static <K, V> Map.Entry<K, V> m173292d(K k14, V v14) {
        return new C55504k0(k14, v14);
    }

    /* renamed from: e */
    public static <K> InterfaceC52600h<Map.Entry<K, ?>, K> m173293e() {
        return b.f219933d;
    }

    /* renamed from: f */
    public static <K, V> IdentityHashMap<K, V> m173294f() {
        return new IdentityHashMap<>();
    }

    /* renamed from: g */
    public static <K, V> LinkedHashMap<K, V> m173295g(int i14) {
        return new LinkedHashMap<>(m173289a(i14));
    }

    /* renamed from: h */
    public static boolean m173296h(Map<?, ?> map, Object obj) {
        C52609q.m165296q(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: i */
    public static <V> V m173297i(Map<?, V> map, Object obj) {
        C52609q.m165296q(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static <V> V m173298j(Map<?, V> map, Object obj) {
        C52609q.m165296q(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: k */
    public static String m173299k(Map<?, ?> map) {
        StringBuilder sbM173112b = C55542x.m173112b(map.size());
        sbM173112b.append('{');
        boolean z14 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z14) {
                sbM173112b.append(", ");
            }
            sbM173112b.append(entry.getKey());
            sbM173112b.append('=');
            sbM173112b.append(entry.getValue());
            z14 = false;
        }
        sbM173112b.append('}');
        return sbM173112b.toString();
    }

    /* renamed from: l */
    public static <V> InterfaceC52600h<Map.Entry<?, V>, V> m173300l() {
        return b.f219934e;
    }

    /* renamed from: m */
    public static <K, V> Iterator<V> m173301m(Iterator<Map.Entry<K, V>> it) {
        return new a(it);
    }
}
