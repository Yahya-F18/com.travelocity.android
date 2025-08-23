package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19276u;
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
/* renamed from: com.google.crypto.tink.shaded.protobuf.i1 */
/* loaded from: classes10.dex */
public class C19243i1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: d */
    public final int f63522d;

    /* renamed from: e */
    public List<C19243i1<K, V>.e> f63523e;

    /* renamed from: f */
    public Map<K, V> f63524f;

    /* renamed from: g */
    public boolean f63525g;

    /* renamed from: h */
    public volatile C19243i1<K, V>.g f63526h;

    /* renamed from: i */
    public Map<K, V> f63527i;

    /* renamed from: j */
    public volatile C19243i1<K, V>.c f63528j;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$a */
    public class a<FieldDescriptorType> extends C19243i1<FieldDescriptorType, Object> {
        public a(int i14) {
            super(i14, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19243i1
        /* renamed from: s */
        public void mo52727s() {
            if (!m52726r()) {
                for (int i14 = 0; i14 < m52722n(); i14++) {
                    Map.Entry<FieldDescriptorType, Object> entryM52721k = m52721k(i14);
                    if (((C19276u.b) entryM52721k.getKey()).mo53163f()) {
                        entryM52721k.setValue(Collections.unmodifiableList((List) entryM52721k.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m52724p()) {
                    if (((C19276u.b) entry.getKey()).mo53163f()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo52727s();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$c */
    public class c extends C19243i1<K, V>.g {
        public c() {
            super(C19243i1.this, null);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19243i1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C19243i1.this, null);
        }

        public /* synthetic */ c(C19243i1 c19243i1, a aVar) {
            this();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$d */
    public static class d {

        /* renamed from: a */
        public static final Iterator<Object> f63533a = new a();

        /* renamed from: b */
        public static final Iterable<Object> f63534b = new b();

        /* compiled from: SmallSortedMap.java */
        /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$d$a */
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
        /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$d$b */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f63533a;
            }
        }

        /* renamed from: b */
        public static <T> Iterable<T> m52733b() {
            return (Iterable<T>) f63534b;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$e */
    public class e implements Map.Entry<K, V>, Comparable<C19243i1<K, V>.e> {

        /* renamed from: d */
        public final K f63535d;

        /* renamed from: e */
        public V f63536e;

        public e(C19243i1 c19243i1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C19243i1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        /* renamed from: b */
        public final boolean m52735b(Object obj, Object obj2) {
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
            return m52735b(this.f63535d, entry.getKey()) && m52735b(this.f63536e, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f63536e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k14 = this.f63535d;
            int iHashCode = k14 == null ? 0 : k14.hashCode();
            V v14 = this.f63536e;
            return iHashCode ^ (v14 != null ? v14.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f63535d;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            C19243i1.this.m52718g();
            V v15 = this.f63536e;
            this.f63536e = v14;
            return v15;
        }

        public String toString() {
            return this.f63535d + "=" + this.f63536e;
        }

        public e(K k14, V v14) {
            this.f63535d = k14;
            this.f63536e = v14;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$g */
    public class g extends AbstractSet<Map.Entry<K, V>> {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C19243i1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C19243i1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C19243i1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(C19243i1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C19243i1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C19243i1.this.size();
        }

        public /* synthetic */ g(C19243i1 c19243i1, a aVar) {
            this();
        }
    }

    public /* synthetic */ C19243i1(int i14, a aVar) {
        this(i14);
    }

    /* renamed from: t */
    public static <FieldDescriptorType extends C19276u.b<FieldDescriptorType>> C19243i1<FieldDescriptorType, Object> m52716t(int i14) {
        return new a(i14);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m52718g();
        if (!this.f63523e.isEmpty()) {
            this.f63523e.clear();
        }
        if (this.f63524f.isEmpty()) {
            return;
        }
        this.f63524f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m52717f(comparable) >= 0 || this.f63524f.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f63526h == null) {
            this.f63526h = new g(this, null);
        }
        return this.f63526h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19243i1)) {
            return super.equals(obj);
        }
        C19243i1 c19243i1 = (C19243i1) obj;
        int size = size();
        if (size != c19243i1.size()) {
            return false;
        }
        int iM52722n = m52722n();
        if (iM52722n != c19243i1.m52722n()) {
            return entrySet().equals(c19243i1.entrySet());
        }
        for (int i14 = 0; i14 < iM52722n; i14++) {
            if (!m52721k(i14).equals(c19243i1.m52721k(i14))) {
                return false;
            }
        }
        if (iM52722n != size) {
            return this.f63524f.equals(c19243i1.f63524f);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m52717f(K r5) {
        /*
            r4 = this;
            java.util.List<com.google.crypto.tink.shaded.protobuf.i1<K, V>$e> r0 = r4.f63523e
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<com.google.crypto.tink.shaded.protobuf.i1<K, V>$e> r2 = r4.f63523e
            java.lang.Object r2 = r2.get(r1)
            com.google.crypto.tink.shaded.protobuf.i1$e r2 = (com.google.crypto.tink.shaded.protobuf.C19243i1.e) r2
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
            java.util.List<com.google.crypto.tink.shaded.protobuf.i1<K, V>$e> r3 = r4.f63523e
            java.lang.Object r3 = r3.get(r2)
            com.google.crypto.tink.shaded.protobuf.i1$e r3 = (com.google.crypto.tink.shaded.protobuf.C19243i1.e) r3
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19243i1.m52717f(java.lang.Comparable):int");
    }

    /* renamed from: g */
    public final void m52718g() {
        if (this.f63525g) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM52717f = m52717f(comparable);
        return iM52717f >= 0 ? this.f63523e.get(iM52717f).getValue() : this.f63524f.get(comparable);
    }

    /* renamed from: h */
    public Set<Map.Entry<K, V>> m52719h() {
        if (this.f63528j == null) {
            this.f63528j = new c(this, null);
        }
        return this.f63528j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM52722n = m52722n();
        int iHashCode = 0;
        for (int i14 = 0; i14 < iM52722n; i14++) {
            iHashCode += this.f63523e.get(i14).hashCode();
        }
        return m52723o() > 0 ? iHashCode + this.f63524f.hashCode() : iHashCode;
    }

    /* renamed from: j */
    public final void m52720j() {
        m52718g();
        if (!this.f63523e.isEmpty() || (this.f63523e instanceof ArrayList)) {
            return;
        }
        this.f63523e = new ArrayList(this.f63522d);
    }

    /* renamed from: k */
    public Map.Entry<K, V> m52721k(int i14) {
        return this.f63523e.get(i14);
    }

    /* renamed from: n */
    public int m52722n() {
        return this.f63523e.size();
    }

    /* renamed from: o */
    public int m52723o() {
        return this.f63524f.size();
    }

    /* renamed from: p */
    public Iterable<Map.Entry<K, V>> m52724p() {
        return this.f63524f.isEmpty() ? d.m52733b() : this.f63524f.entrySet();
    }

    /* renamed from: q */
    public final SortedMap<K, V> m52725q() {
        m52718g();
        if (this.f63524f.isEmpty() && !(this.f63524f instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f63524f = treeMap;
            this.f63527i = treeMap.descendingMap();
        }
        return (SortedMap) this.f63524f;
    }

    /* renamed from: r */
    public boolean m52726r() {
        return this.f63525g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m52718g();
        Comparable comparable = (Comparable) obj;
        int iM52717f = m52717f(comparable);
        if (iM52717f >= 0) {
            return m52729v(iM52717f);
        }
        if (this.f63524f.isEmpty()) {
            return null;
        }
        return this.f63524f.remove(comparable);
    }

    /* renamed from: s */
    public void mo52727s() {
        if (this.f63525g) {
            return;
        }
        this.f63524f = this.f63524f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f63524f);
        this.f63527i = this.f63527i.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f63527i);
        this.f63525g = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f63523e.size() + this.f63524f.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public V put(K k14, V v14) {
        m52718g();
        int iM52717f = m52717f(k14);
        if (iM52717f >= 0) {
            return this.f63523e.get(iM52717f).setValue(v14);
        }
        m52720j();
        int i14 = -(iM52717f + 1);
        if (i14 >= this.f63522d) {
            return m52725q().put(k14, v14);
        }
        int size = this.f63523e.size();
        int i15 = this.f63522d;
        if (size == i15) {
            C19243i1<K, V>.e eVarRemove = this.f63523e.remove(i15 - 1);
            m52725q().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f63523e.add(i14, new e(k14, v14));
        return null;
    }

    /* renamed from: v */
    public final V m52729v(int i14) {
        m52718g();
        V value = this.f63523e.remove(i14).getValue();
        if (!this.f63524f.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m52725q().entrySet().iterator();
            this.f63523e.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$b */
    public class b implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f63529d;

        /* renamed from: e */
        public Iterator<Map.Entry<K, V>> f63530e;

        public b() {
            this.f63529d = C19243i1.this.f63523e.size();
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m52730a() {
            if (this.f63530e == null) {
                this.f63530e = C19243i1.this.f63527i.entrySet().iterator();
            }
            return this.f63530e;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (m52730a().hasNext()) {
                return m52730a().next();
            }
            List list = C19243i1.this.f63523e;
            int i14 = this.f63529d - 1;
            this.f63529d = i14;
            return (Map.Entry) list.get(i14);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i14 = this.f63529d;
            return (i14 > 0 && i14 <= C19243i1.this.f63523e.size()) || m52730a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public /* synthetic */ b(C19243i1 c19243i1, a aVar) {
            this();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i1$f */
    public class f implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f63538d;

        /* renamed from: e */
        public boolean f63539e;

        /* renamed from: f */
        public Iterator<Map.Entry<K, V>> f63540f;

        public f() {
            this.f63538d = -1;
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m52737a() {
            if (this.f63540f == null) {
                this.f63540f = C19243i1.this.f63524f.entrySet().iterator();
            }
            return this.f63540f;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f63539e = true;
            int i14 = this.f63538d + 1;
            this.f63538d = i14;
            return i14 < C19243i1.this.f63523e.size() ? (Map.Entry) C19243i1.this.f63523e.get(this.f63538d) : m52737a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f63538d + 1 < C19243i1.this.f63523e.size() || (!C19243i1.this.f63524f.isEmpty() && m52737a().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f63539e) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f63539e = false;
            C19243i1.this.m52718g();
            if (this.f63538d >= C19243i1.this.f63523e.size()) {
                m52737a().remove();
                return;
            }
            C19243i1 c19243i1 = C19243i1.this;
            int i14 = this.f63538d;
            this.f63538d = i14 - 1;
            c19243i1.m52729v(i14);
        }

        public /* synthetic */ f(C19243i1 c19243i1, a aVar) {
            this();
        }
    }

    public C19243i1(int i14) {
        this.f63522d = i14;
        this.f63523e = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f63524f = map;
        this.f63527i = map;
    }
}
