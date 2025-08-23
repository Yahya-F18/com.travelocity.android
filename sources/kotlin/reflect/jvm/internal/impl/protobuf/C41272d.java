package kotlin.reflect.jvm.internal.impl.protobuf;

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
import kotlin.reflect.jvm.internal.impl.protobuf.FieldSet;

/* compiled from: SmallSortedMap.java */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d */
/* loaded from: classes11.dex */
public class C41272d<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: d */
    public final int f163127d;

    /* renamed from: e */
    public List<C41272d<K, V>.c> f163128e;

    /* renamed from: f */
    public Map<K, V> f163129f;

    /* renamed from: g */
    public boolean f163130g;

    /* renamed from: h */
    public volatile C41272d<K, V>.e f163131h;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* compiled from: SmallSortedMap.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$a */
    public static class a<FieldDescriptorType> extends C41272d<FieldDescriptorType, Object> {
        public a(int i14) {
            super(i14, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.C41272d
        /* renamed from: p */
        public void mo128249p() {
            if (!m128248o()) {
                for (int i14 = 0; i14 < m128245j(); i14++) {
                    Map.Entry<FieldDescriptorType, Object> entryM128244h = m128244h(i14);
                    if (((FieldSet.FieldDescriptorLite) entryM128244h.getKey()).mo128134f()) {
                        entryM128244h.setValue(Collections.unmodifiableList((List) entryM128244h.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m128246k()) {
                    if (((FieldSet.FieldDescriptorLite) entry.getKey()).mo128134f()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo128249p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m128250r((FieldSet.FieldDescriptorLite) obj, obj2);
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$b */
    public static class b {

        /* renamed from: a */
        public static final Iterator<Object> f163132a = new a();

        /* renamed from: b */
        public static final Iterable<Object> f163133b = new C89887b();

        /* compiled from: SmallSortedMap.java */
        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$b$a */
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
        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$b$b, reason: collision with other inner class name */
        public static class C89887b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return b.f163132a;
            }
        }

        /* renamed from: b */
        public static <T> Iterable<T> m128253b() {
            return (Iterable<T>) f163133b;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$c */
    public class c implements Comparable<C41272d<K, V>.c>, Map.Entry<K, V> {

        /* renamed from: d */
        public final K f163134d;

        /* renamed from: e */
        public V f163135e;

        public c(C41272d c41272d, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C41272d<K, V>.c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        /* renamed from: b */
        public final boolean m128255b(Object obj, Object obj2) {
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
            return m128255b(this.f163134d, entry.getKey()) && m128255b(this.f163135e, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f163135e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k14 = this.f163134d;
            int iHashCode = k14 == null ? 0 : k14.hashCode();
            V v14 = this.f163135e;
            return iHashCode ^ (v14 != null ? v14.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f163134d;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            C41272d.this.m128242f();
            V v15 = this.f163135e;
            this.f163135e = v14;
            return v15;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f163134d);
            String strValueOf2 = String.valueOf(this.f163135e);
            StringBuilder sb4 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb4.append(strValueOf);
            sb4.append("=");
            sb4.append(strValueOf2);
            return sb4.toString();
        }

        public c(K k14, V v14) {
            this.f163134d = k14;
            this.f163135e = v14;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$e */
    public class e extends AbstractSet<Map.Entry<K, V>> {
        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C41272d.this.m128250r(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C41272d.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C41272d.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(C41272d.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C41272d.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C41272d.this.size();
        }

        public /* synthetic */ e(C41272d c41272d, a aVar) {
            this();
        }
    }

    public /* synthetic */ C41272d(int i14, a aVar) {
        this(i14);
    }

    /* renamed from: q */
    public static <FieldDescriptorType extends FieldSet.FieldDescriptorLite<FieldDescriptorType>> C41272d<FieldDescriptorType, Object> m128240q(int i14) {
        return new a(i14);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m128242f();
        if (!this.f163128e.isEmpty()) {
            this.f163128e.clear();
        }
        if (this.f163129f.isEmpty()) {
            return;
        }
        this.f163129f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m128241e(comparable) >= 0 || this.f163129f.containsKey(comparable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m128241e(K r5) {
        /*
            r4 = this;
            java.util.List<kotlin.reflect.jvm.internal.impl.protobuf.d<K, V>$c> r0 = r4.f163128e
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<kotlin.reflect.jvm.internal.impl.protobuf.d<K, V>$c> r2 = r4.f163128e
            java.lang.Object r2 = r2.get(r1)
            kotlin.reflect.jvm.internal.impl.protobuf.d$c r2 = (kotlin.reflect.jvm.internal.impl.protobuf.C41272d.c) r2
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
            java.util.List<kotlin.reflect.jvm.internal.impl.protobuf.d<K, V>$c> r3 = r4.f163128e
            java.lang.Object r3 = r3.get(r2)
            kotlin.reflect.jvm.internal.impl.protobuf.d$c r3 = (kotlin.reflect.jvm.internal.impl.protobuf.C41272d.c) r3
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.C41272d.m128241e(java.lang.Comparable):int");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f163131h == null) {
            this.f163131h = new e(this, null);
        }
        return this.f163131h;
    }

    /* renamed from: f */
    public final void m128242f() {
        if (this.f163130g) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: g */
    public final void m128243g() {
        m128242f();
        if (!this.f163128e.isEmpty() || (this.f163128e instanceof ArrayList)) {
            return;
        }
        this.f163128e = new ArrayList(this.f163127d);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM128241e = m128241e(comparable);
        return iM128241e >= 0 ? this.f163128e.get(iM128241e).getValue() : this.f163129f.get(comparable);
    }

    /* renamed from: h */
    public Map.Entry<K, V> m128244h(int i14) {
        return this.f163128e.get(i14);
    }

    /* renamed from: j */
    public int m128245j() {
        return this.f163128e.size();
    }

    /* renamed from: k */
    public Iterable<Map.Entry<K, V>> m128246k() {
        return this.f163129f.isEmpty() ? b.m128253b() : this.f163129f.entrySet();
    }

    /* renamed from: n */
    public final SortedMap<K, V> m128247n() {
        m128242f();
        if (this.f163129f.isEmpty() && !(this.f163129f instanceof TreeMap)) {
            this.f163129f = new TreeMap();
        }
        return (SortedMap) this.f163129f;
    }

    /* renamed from: o */
    public boolean m128248o() {
        return this.f163130g;
    }

    /* renamed from: p */
    public void mo128249p() {
        if (this.f163130g) {
            return;
        }
        this.f163129f = this.f163129f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f163129f);
        this.f163130g = true;
    }

    /* renamed from: r */
    public V m128250r(K k14, V v14) {
        m128242f();
        int iM128241e = m128241e(k14);
        if (iM128241e >= 0) {
            return this.f163128e.get(iM128241e).setValue(v14);
        }
        m128243g();
        int i14 = -(iM128241e + 1);
        if (i14 >= this.f163127d) {
            return m128247n().put(k14, v14);
        }
        int size = this.f163128e.size();
        int i15 = this.f163127d;
        if (size == i15) {
            C41272d<K, V>.c cVarRemove = this.f163128e.remove(i15 - 1);
            m128247n().put(cVarRemove.getKey(), cVarRemove.getValue());
        }
        this.f163128e.add(i14, new c(k14, v14));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m128242f();
        Comparable comparable = (Comparable) obj;
        int iM128241e = m128241e(comparable);
        if (iM128241e >= 0) {
            return m128251s(iM128241e);
        }
        if (this.f163129f.isEmpty()) {
            return null;
        }
        return this.f163129f.remove(comparable);
    }

    /* renamed from: s */
    public final V m128251s(int i14) {
        m128242f();
        V value = this.f163128e.remove(i14).getValue();
        if (!this.f163129f.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m128247n().entrySet().iterator();
            this.f163128e.add(new c(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f163128e.size() + this.f163129f.size();
    }

    /* compiled from: SmallSortedMap.java */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.d$d */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public int f163137d;

        /* renamed from: e */
        public boolean f163138e;

        /* renamed from: f */
        public Iterator<Map.Entry<K, V>> f163139f;

        public d() {
            this.f163137d = -1;
        }

        /* renamed from: a */
        public final Iterator<Map.Entry<K, V>> m128257a() {
            if (this.f163139f == null) {
                this.f163139f = C41272d.this.f163129f.entrySet().iterator();
            }
            return this.f163139f;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f163138e = true;
            int i14 = this.f163137d + 1;
            this.f163137d = i14;
            return i14 < C41272d.this.f163128e.size() ? (Map.Entry) C41272d.this.f163128e.get(this.f163137d) : m128257a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163137d + 1 < C41272d.this.f163128e.size() || m128257a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f163138e) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f163138e = false;
            C41272d.this.m128242f();
            if (this.f163137d >= C41272d.this.f163128e.size()) {
                m128257a().remove();
                return;
            }
            C41272d c41272d = C41272d.this;
            int i14 = this.f163137d;
            this.f163137d = i14 - 1;
            c41272d.m128251s(i14);
        }

        public /* synthetic */ d(C41272d c41272d, a aVar) {
            this();
        }
    }

    public C41272d(int i14) {
        this.f163127d = i14;
        this.f163128e = Collections.EMPTY_LIST;
        this.f163129f = Collections.EMPTY_MAP;
    }
}
