package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3921t;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: SmallSortedMap.java */
/* renamed from: androidx.datastore.preferences.protobuf.h1 */
/* loaded from: classes.dex */
public class C3888h1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: d */
    public final int f21546d;

    /* renamed from: e */
    public List<C3888h1<K, V>.e> f21547e;

    /* renamed from: f */
    public Map<K, V> f21548f;

    /* renamed from: g */
    public boolean f21549g;

    /* renamed from: h */
    public volatile C3888h1<K, V>.g f21550h;

    /* renamed from: i */
    public Map<K, V> f21551i;

    /* renamed from: j */
    public volatile C3888h1<K, V>.c f21552j;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$a */
    public static class a<FieldDescriptorType> extends C3888h1<FieldDescriptorType, Object> {
        public a(int i14) {
            super(i14, null);
        }

        @Override // androidx.datastore.preferences.protobuf.C3888h1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((C3921t.b) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.C3888h1
        /* renamed from: s */
        public void mo17344s() {
            if (!m17343r()) {
                for (int i14 = 0; i14 < m17339n(); i14++) {
                    Map.Entry<FieldDescriptorType, Object> entryM17338k = m17338k(i14);
                    if (((C3921t.b) entryM17338k.getKey()).mo17804f()) {
                        entryM17338k.setValue(Collections.unmodifiableList((List) entryM17338k.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m17341p()) {
                    if (((C3921t.b) entry.getKey()).mo17804f()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo17344s();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$c */
    public class c extends C3888h1<K, V>.g {
        public c() {
            super(C3888h1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.C3888h1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C3888h1.this, null);
        }

        public /* synthetic */ c(C3888h1 c3888h1, a aVar) {
            this();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$d */
    public static class d {

        /* renamed from: a */
        public static final Iterator<Object> f21557a = new a();

        /* renamed from: b */
        public static final Iterable<Object> f21558b = new b();

        /* compiled from: SmallSortedMap.java */
        /* renamed from: androidx.datastore.preferences.protobuf.h1$d$a */
        public static class a implements Iterator<Object> {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* compiled from: SmallSortedMap.java */
        /* renamed from: androidx.datastore.preferences.protobuf.h1$d$b */
        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f21557a;
            }
        }

        /* renamed from: b */
        public static <T> Iterable<T> m17350b() {
            return (Iterable<T>) f21558b;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$e */
    public class e implements Map.Entry<K, V>, Comparable<C3888h1<K, V>.e> {

        /* renamed from: d */
        public final K f21559d;

        /* renamed from: e */
        public V f21560e;

        public e(C3888h1 c3888h1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C3888h1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* renamed from: b */
        public final boolean m17352b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m17352b(this.f21559d, entry.getKey()) && m17352b(this.f21560e, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f21560e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k14 = this.f21559d;
            int iHashCode = k14 == null ? 0 : k14.hashCode();
            V v14 = this.f21560e;
            return iHashCode ^ (v14 != null ? v14.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f21559d;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            C3888h1.this.m17335g();
            V v15 = this.f21560e;
            this.f21560e = v14;
            return v15;
        }

        public String toString() {
            return this.f21559d + "=" + this.f21560e;
        }

        public e(K k14, V v14) {
            this.f21559d = k14;
            this.f21560e = v14;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$g */
    public class g extends AbstractSet<Map.Entry<K, V>> {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C3888h1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C3888h1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C3888h1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(C3888h1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C3888h1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C3888h1.this.size();
        }

        public /* synthetic */ g(C3888h1 c3888h1, a aVar) {
            this();
        }
    }

    public /* synthetic */ C3888h1(int i14, a aVar) {
        this(i14);
    }

    /* renamed from: t */
    public static <FieldDescriptorType extends C3921t.b<FieldDescriptorType>> C3888h1<FieldDescriptorType, Object> m17333t(int i14) {
        return new a(i14);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m17335g();
        if (!this.f21547e.isEmpty()) {
            this.f21547e.clear();
        }
        if (this.f21548f.isEmpty()) {
            return;
        }
        this.f21548f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m17334f(comparable) >= 0 || this.f21548f.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f21550h == null) {
            this.f21550h = new g(this, null);
        }
        return this.f21550h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3888h1)) {
            return super.equals(obj);
        }
        C3888h1 c3888h1 = (C3888h1) obj;
        int size = size();
        if (size != c3888h1.size()) {
            return false;
        }
        int iM17339n = m17339n();
        if (iM17339n != c3888h1.m17339n()) {
            return entrySet().equals(c3888h1.entrySet());
        }
        for (int i14 = 0; i14 < iM17339n; i14++) {
            if (!m17338k(i14).equals(c3888h1.m17338k(i14))) {
                return false;
            }
        }
        if (iM17339n != size) {
            return this.f21548f.equals(c3888h1.f21548f);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m17334f(K r5) {
        /*
            r4 = this;
            java.util.List<androidx.datastore.preferences.protobuf.h1<K, V>$e> r0 = r4.f21547e
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<androidx.datastore.preferences.protobuf.h1<K, V>$e> r2 = r4.f21547e
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.h1$e r2 = (androidx.datastore.preferences.protobuf.C3888h1.e) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r4 = -r0
            return r4
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List<androidx.datastore.preferences.protobuf.h1<K, V>$e> r3 = r4.f21547e
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.h1$e r3 = (androidx.datastore.preferences.protobuf.C3888h1.e) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3888h1.m17334f(java.lang.Comparable):int");
    }

    /* renamed from: g */
    public final void m17335g() {
        if (this.f21549g) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM17334f = m17334f(comparable);
        return iM17334f >= 0 ? this.f21547e.get(iM17334f).getValue() : this.f21548f.get(comparable);
    }

    /* renamed from: h */
    public Set<Map.Entry<K, V>> m17336h() {
        if (this.f21552j == null) {
            this.f21552j = new c(this, null);
        }
        return this.f21552j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM17339n = m17339n();
        int iHashCode = 0;
        for (int i14 = 0; i14 < iM17339n; i14++) {
            iHashCode += this.f21547e.get(i14).hashCode();
        }
        return m17340o() > 0 ? iHashCode + this.f21548f.hashCode() : iHashCode;
    }

    /* renamed from: j */
    public final void m17337j() {
        m17335g();
        if (!this.f21547e.isEmpty() || (this.f21547e instanceof ArrayList)) {
            return;
        }
        this.f21547e = new ArrayList(this.f21546d);
    }

    /* renamed from: k */
    public Map.Entry<K, V> m17338k(int i14) {
        return this.f21547e.get(i14);
    }

    /* renamed from: n */
    public int m17339n() {
        return this.f21547e.size();
    }

    /* renamed from: o */
    public int m17340o() {
        return this.f21548f.size();
    }

    /* renamed from: p */
    public Iterable<Map.Entry<K, V>> m17341p() {
        return this.f21548f.isEmpty() ? d.m17350b() : this.f21548f.entrySet();
    }

    /* renamed from: q */
    public final SortedMap<K, V> m17342q() {
        m17335g();
        if (this.f21548f.isEmpty() && !(this.f21548f instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f21548f = treeMap;
            this.f21551i = treeMap.descendingMap();
        }
        return (SortedMap) this.f21548f;
    }

    /* renamed from: r */
    public boolean m17343r() {
        return this.f21549g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m17335g();
        Comparable comparable = (Comparable) obj;
        int iM17334f = m17334f(comparable);
        if (iM17334f >= 0) {
            return m17346v(iM17334f);
        }
        if (this.f21548f.isEmpty()) {
            return null;
        }
        return this.f21548f.remove(comparable);
    }

    /* renamed from: s */
    public void mo17344s() {
        if (this.f21549g) {
            return;
        }
        this.f21548f = this.f21548f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f21548f);
        this.f21551i = this.f21551i.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f21551i);
        this.f21549g = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f21547e.size() + this.f21548f.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public V put(K k14, V v14) {
        m17335g();
        int iM17334f = m17334f(k14);
        if (iM17334f >= 0) {
            return this.f21547e.get(iM17334f).setValue(v14);
        }
        m17337j();
        int i14 = -(iM17334f + 1);
        if (i14 >= this.f21546d) {
            return m17342q().put(k14, v14);
        }
        int size = this.f21547e.size();
        int i15 = this.f21546d;
        if (size == i15) {
            C3888h1<K, V>.e eVarRemove = this.f21547e.remove(i15 - 1);
            m17342q().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f21547e.add(i14, new e(k14, v14));
        return null;
    }

    /* renamed from: v */
    public final V m17346v(int i14) {
        m17335g();
        V value = this.f21547e.remove(i14).getValue();
        if (!this.f21548f.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m17342q().entrySet().iterator();
            this.f21547e.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$b */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f21553d;

        /* renamed from: e */
        public Iterator<Map.Entry<K, V>> f21554e;

        public b() {
            this.f21553d = C3888h1.this.f21547e.size();
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m17347a() {
            if (this.f21554e == null) {
                this.f21554e = C3888h1.this.f21551i.entrySet().iterator();
            }
            return this.f21554e;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m17347a().hasNext()) {
                return m17347a().next();
            }
            List list = C3888h1.this.f21547e;
            int i14 = this.f21553d - 1;
            this.f21553d = i14;
            return (Map.Entry) list.get(i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i14 = this.f21553d;
            return (i14 > 0 && i14 <= C3888h1.this.f21547e.size()) || m17347a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(C3888h1 c3888h1, a aVar) {
            this();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h1$f */
    public class f implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f21562d;

        /* renamed from: e */
        public boolean f21563e;

        /* renamed from: f */
        public Iterator<Map.Entry<K, V>> f21564f;

        public f() {
            this.f21562d = -1;
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m17354a() {
            if (this.f21564f == null) {
                this.f21564f = C3888h1.this.f21548f.entrySet().iterator();
            }
            return this.f21564f;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f21563e = true;
            int i14 = this.f21562d + 1;
            this.f21562d = i14;
            return i14 < C3888h1.this.f21547e.size() ? (Map.Entry) C3888h1.this.f21547e.get(this.f21562d) : m17354a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21562d + 1 < C3888h1.this.f21547e.size() || (!C3888h1.this.f21548f.isEmpty() && m17354a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f21563e) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f21563e = false;
            C3888h1.this.m17335g();
            if (this.f21562d >= C3888h1.this.f21547e.size()) {
                m17354a().remove();
                return;
            }
            C3888h1 c3888h1 = C3888h1.this;
            int i14 = this.f21562d;
            this.f21562d = i14 - 1;
            c3888h1.m17346v(i14);
        }

        public /* synthetic */ f(C3888h1 c3888h1, a aVar) {
            this();
        }
    }

    public C3888h1(int i14) {
        this.f21546d = i14;
        this.f21547e = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f21548f = map;
        this.f21551i = map;
    }
}
