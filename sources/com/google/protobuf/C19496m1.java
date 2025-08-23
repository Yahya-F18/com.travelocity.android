package com.google.protobuf;

import com.google.protobuf.C19515t;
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
/* renamed from: com.google.protobuf.m1 */
/* loaded from: classes11.dex */
public class C19496m1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: d */
    public final int f64514d;

    /* renamed from: e */
    public List<C19496m1<K, V>.e> f64515e;

    /* renamed from: f */
    public Map<K, V> f64516f;

    /* renamed from: g */
    public boolean f64517g;

    /* renamed from: h */
    public volatile C19496m1<K, V>.g f64518h;

    /* renamed from: i */
    public Map<K, V> f64519i;

    /* renamed from: j */
    public volatile C19496m1<K, V>.c f64520j;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$a */
    public class a<FieldDescriptorType> extends C19496m1<FieldDescriptorType, Object> {
        public a(int i14) {
            super(i14, null);
        }

        @Override // com.google.protobuf.C19496m1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((Comparable) obj, obj2);
        }

        @Override // com.google.protobuf.C19496m1
        /* renamed from: s */
        public void mo54658s() {
            if (!m54657r()) {
                for (int i14 = 0; i14 < m54653n(); i14++) {
                    Map.Entry<FieldDescriptorType, Object> entryM54652k = m54652k(i14);
                    if (((C19515t.b) entryM54652k.getKey()).mo54804f()) {
                        entryM54652k.setValue(Collections.unmodifiableList((List) entryM54652k.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m54655p()) {
                    if (((C19515t.b) entry.getKey()).mo54804f()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo54658s();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$c */
    public class c extends C19496m1<K, V>.g {
        public c() {
            super(C19496m1.this, null);
        }

        @Override // com.google.protobuf.C19496m1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C19496m1.this, null);
        }

        public /* synthetic */ c(C19496m1 c19496m1, a aVar) {
            this();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$d */
    public static class d {

        /* renamed from: a */
        public static final Iterator<Object> f64525a = new a();

        /* renamed from: b */
        public static final Iterable<Object> f64526b = new b();

        /* compiled from: SmallSortedMap.java */
        /* renamed from: com.google.protobuf.m1$d$a */
        public class a implements Iterator<Object> {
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
        /* renamed from: com.google.protobuf.m1$d$b */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f64525a;
            }
        }

        /* renamed from: b */
        public static <T> Iterable<T> m54664b() {
            return (Iterable<T>) f64526b;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$e */
    public class e implements Map.Entry<K, V>, Comparable<C19496m1<K, V>.e> {

        /* renamed from: d */
        public final K f64527d;

        /* renamed from: e */
        public V f64528e;

        public e(C19496m1 c19496m1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C19496m1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* renamed from: b */
        public final boolean m54666b(Object obj, Object obj2) {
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
            return m54666b(this.f64527d, entry.getKey()) && m54666b(this.f64528e, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f64528e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k14 = this.f64527d;
            int iHashCode = k14 == null ? 0 : k14.hashCode();
            V v14 = this.f64528e;
            return iHashCode ^ (v14 != null ? v14.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f64527d;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            C19496m1.this.m54649g();
            V v15 = this.f64528e;
            this.f64528e = v14;
            return v15;
        }

        public String toString() {
            return this.f64527d + "=" + this.f64528e;
        }

        public e(K k14, V v14) {
            this.f64527d = k14;
            this.f64528e = v14;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$g */
    public class g extends AbstractSet<Map.Entry<K, V>> {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C19496m1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C19496m1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C19496m1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(C19496m1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C19496m1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C19496m1.this.size();
        }

        public /* synthetic */ g(C19496m1 c19496m1, a aVar) {
            this();
        }
    }

    public /* synthetic */ C19496m1(int i14, a aVar) {
        this(i14);
    }

    /* renamed from: t */
    public static <FieldDescriptorType extends C19515t.b<FieldDescriptorType>> C19496m1<FieldDescriptorType, Object> m54647t(int i14) {
        return new a(i14);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m54649g();
        if (!this.f64515e.isEmpty()) {
            this.f64515e.clear();
        }
        if (this.f64516f.isEmpty()) {
            return;
        }
        this.f64516f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m54648f(comparable) >= 0 || this.f64516f.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f64518h == null) {
            this.f64518h = new g(this, null);
        }
        return this.f64518h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19496m1)) {
            return super.equals(obj);
        }
        C19496m1 c19496m1 = (C19496m1) obj;
        int size = size();
        if (size != c19496m1.size()) {
            return false;
        }
        int iM54653n = m54653n();
        if (iM54653n != c19496m1.m54653n()) {
            return entrySet().equals(c19496m1.entrySet());
        }
        for (int i14 = 0; i14 < iM54653n; i14++) {
            if (!m54652k(i14).equals(c19496m1.m54652k(i14))) {
                return false;
            }
        }
        if (iM54653n != size) {
            return this.f64516f.equals(c19496m1.f64516f);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m54648f(K r5) {
        /*
            r4 = this;
            java.util.List<com.google.protobuf.m1<K, V>$e> r0 = r4.f64515e
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<com.google.protobuf.m1<K, V>$e> r2 = r4.f64515e
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.m1$e r2 = (com.google.protobuf.C19496m1.e) r2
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
            java.util.List<com.google.protobuf.m1<K, V>$e> r3 = r4.f64515e
            java.lang.Object r3 = r3.get(r2)
            com.google.protobuf.m1$e r3 = (com.google.protobuf.C19496m1.e) r3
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19496m1.m54648f(java.lang.Comparable):int");
    }

    /* renamed from: g */
    public final void m54649g() {
        if (this.f64517g) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM54648f = m54648f(comparable);
        return iM54648f >= 0 ? this.f64515e.get(iM54648f).getValue() : this.f64516f.get(comparable);
    }

    /* renamed from: h */
    public Set<Map.Entry<K, V>> m54650h() {
        if (this.f64520j == null) {
            this.f64520j = new c(this, null);
        }
        return this.f64520j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM54653n = m54653n();
        int iHashCode = 0;
        for (int i14 = 0; i14 < iM54653n; i14++) {
            iHashCode += this.f64515e.get(i14).hashCode();
        }
        return m54654o() > 0 ? iHashCode + this.f64516f.hashCode() : iHashCode;
    }

    /* renamed from: j */
    public final void m54651j() {
        m54649g();
        if (!this.f64515e.isEmpty() || (this.f64515e instanceof ArrayList)) {
            return;
        }
        this.f64515e = new ArrayList(this.f64514d);
    }

    /* renamed from: k */
    public Map.Entry<K, V> m54652k(int i14) {
        return this.f64515e.get(i14);
    }

    /* renamed from: n */
    public int m54653n() {
        return this.f64515e.size();
    }

    /* renamed from: o */
    public int m54654o() {
        return this.f64516f.size();
    }

    /* renamed from: p */
    public Iterable<Map.Entry<K, V>> m54655p() {
        return this.f64516f.isEmpty() ? d.m54664b() : this.f64516f.entrySet();
    }

    /* renamed from: q */
    public final SortedMap<K, V> m54656q() {
        m54649g();
        if (this.f64516f.isEmpty() && !(this.f64516f instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f64516f = treeMap;
            this.f64519i = treeMap.descendingMap();
        }
        return (SortedMap) this.f64516f;
    }

    /* renamed from: r */
    public boolean m54657r() {
        return this.f64517g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m54649g();
        Comparable comparable = (Comparable) obj;
        int iM54648f = m54648f(comparable);
        if (iM54648f >= 0) {
            return m54660v(iM54648f);
        }
        if (this.f64516f.isEmpty()) {
            return null;
        }
        return this.f64516f.remove(comparable);
    }

    /* renamed from: s */
    public void mo54658s() {
        if (this.f64517g) {
            return;
        }
        this.f64516f = this.f64516f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f64516f);
        this.f64519i = this.f64519i.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f64519i);
        this.f64517g = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f64515e.size() + this.f64516f.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public V put(K k14, V v14) {
        m54649g();
        int iM54648f = m54648f(k14);
        if (iM54648f >= 0) {
            return this.f64515e.get(iM54648f).setValue(v14);
        }
        m54651j();
        int i14 = -(iM54648f + 1);
        if (i14 >= this.f64514d) {
            return m54656q().put(k14, v14);
        }
        int size = this.f64515e.size();
        int i15 = this.f64514d;
        if (size == i15) {
            C19496m1<K, V>.e eVarRemove = this.f64515e.remove(i15 - 1);
            m54656q().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f64515e.add(i14, new e(k14, v14));
        return null;
    }

    /* renamed from: v */
    public final V m54660v(int i14) {
        m54649g();
        V value = this.f64515e.remove(i14).getValue();
        if (!this.f64516f.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m54656q().entrySet().iterator();
            this.f64515e.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$b */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f64521d;

        /* renamed from: e */
        public Iterator<Map.Entry<K, V>> f64522e;

        public b() {
            this.f64521d = C19496m1.this.f64515e.size();
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m54661a() {
            if (this.f64522e == null) {
                this.f64522e = C19496m1.this.f64519i.entrySet().iterator();
            }
            return this.f64522e;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m54661a().hasNext()) {
                return m54661a().next();
            }
            List list = C19496m1.this.f64515e;
            int i14 = this.f64521d - 1;
            this.f64521d = i14;
            return (Map.Entry) list.get(i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i14 = this.f64521d;
            return (i14 > 0 && i14 <= C19496m1.this.f64515e.size()) || m54661a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(C19496m1 c19496m1, a aVar) {
            this();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.protobuf.m1$f */
    public class f implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f64530d;

        /* renamed from: e */
        public boolean f64531e;

        /* renamed from: f */
        public Iterator<Map.Entry<K, V>> f64532f;

        public f() {
            this.f64530d = -1;
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m54668a() {
            if (this.f64532f == null) {
                this.f64532f = C19496m1.this.f64516f.entrySet().iterator();
            }
            return this.f64532f;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f64531e = true;
            int i14 = this.f64530d + 1;
            this.f64530d = i14;
            return i14 < C19496m1.this.f64515e.size() ? (Map.Entry) C19496m1.this.f64515e.get(this.f64530d) : m54668a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64530d + 1 < C19496m1.this.f64515e.size() || (!C19496m1.this.f64516f.isEmpty() && m54668a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f64531e) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f64531e = false;
            C19496m1.this.m54649g();
            if (this.f64530d >= C19496m1.this.f64515e.size()) {
                m54668a().remove();
                return;
            }
            C19496m1 c19496m1 = C19496m1.this;
            int i14 = this.f64530d;
            this.f64530d = i14 - 1;
            c19496m1.m54660v(i14);
        }

        public /* synthetic */ f(C19496m1 c19496m1, a aVar) {
            this();
        }
    }

    public C19496m1(int i14) {
        this.f64514d = i14;
        this.f64515e = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f64516f = map;
        this.f64519i = map;
    }
}
