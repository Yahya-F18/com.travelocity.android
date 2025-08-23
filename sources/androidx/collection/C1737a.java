package androidx.collection;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p626u.C74594a;

/* compiled from: ArrayMap.java */
/* renamed from: androidx.collection.a */
/* loaded from: classes.dex */
public class C1737a<K, V> extends C1739a1<K, V> implements Map<K, V> {
    C1737a<K, V>.a mEntrySet;
    C1737a<K, V>.c mKeySet;
    C1737a<K, V>.e mValues;

    /* compiled from: ArrayMap.java */
    /* renamed from: androidx.collection.a$a */
    public final class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NonNull
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1737a.this.getSize();
        }
    }

    /* compiled from: ArrayMap.java */
    /* renamed from: androidx.collection.a$b */
    public final class b extends AbstractC1759j<K> {
        public b() {
            super(C1737a.this.getSize());
        }

        @Override // androidx.collection.AbstractC1759j
        /* renamed from: a */
        public K mo5973a(int i14) {
            return C1737a.this.keyAt(i14);
        }

        @Override // androidx.collection.AbstractC1759j
        /* renamed from: d */
        public void mo5974d(int i14) {
            C1737a.this.removeAt(i14);
        }
    }

    /* compiled from: ArrayMap.java */
    /* renamed from: androidx.collection.a$d */
    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* renamed from: d */
        public int f8498d;

        /* renamed from: e */
        public int f8499e = -1;

        /* renamed from: f */
        public boolean f8500f;

        public d() {
            this.f8498d = C1737a.this.getSize() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f8499e++;
            this.f8500f = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f8500f) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C74594a.m234676c(entry.getKey(), C1737a.this.keyAt(this.f8499e)) && C74594a.m234676c(entry.getValue(), C1737a.this.valueAt(this.f8499e));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.f8500f) {
                return C1737a.this.keyAt(this.f8499e);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.f8500f) {
                return C1737a.this.valueAt(this.f8499e);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8499e < this.f8498d;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f8500f) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            K kKeyAt = C1737a.this.keyAt(this.f8499e);
            V vValueAt = C1737a.this.valueAt(this.f8499e);
            return (kKeyAt == null ? 0 : kKeyAt.hashCode()) ^ (vValueAt != null ? vValueAt.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f8500f) {
                throw new IllegalStateException();
            }
            C1737a.this.removeAt(this.f8499e);
            this.f8499e--;
            this.f8498d--;
            this.f8500f = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            if (this.f8500f) {
                return C1737a.this.setValueAt(this.f8499e, v14);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* compiled from: ArrayMap.java */
    /* renamed from: androidx.collection.a$f */
    public final class f extends AbstractC1759j<V> {
        public f() {
            super(C1737a.this.getSize());
        }

        @Override // androidx.collection.AbstractC1759j
        /* renamed from: a */
        public V mo5973a(int i14) {
            return C1737a.this.valueAt(i14);
        }

        @Override // androidx.collection.AbstractC1759j
        /* renamed from: d */
        public void mo5974d(int i14) {
            C1737a.this.removeAt(i14);
        }
    }

    public C1737a() {
    }

    public static <T> boolean equalsSetHelper(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.C1739a1, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.C1739a1, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    @NonNull
    public Set<Map.Entry<K, V>> entrySet() {
        C1737a<K, V>.a aVar = this.mEntrySet;
        if (aVar != null) {
            return aVar;
        }
        C1737a<K, V>.a aVar2 = new a();
        this.mEntrySet = aVar2;
        return aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.C1739a1, java.util.Map
    public V get(Object obj) {
        return (V) super.get(obj);
    }

    @Override // java.util.Map
    @NonNull
    public Set<K> keySet() {
        C1737a<K, V>.c cVar = this.mKeySet;
        if (cVar != null) {
            return cVar;
        }
        C1737a<K, V>.c cVar2 = new c();
        this.mKeySet = cVar2;
        return cVar2;
    }

    @Override // java.util.Map
    public void putAll(@NonNull Map<? extends K, ? extends V> map) {
        ensureCapacity(getSize() + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.C1739a1, java.util.Map
    public V remove(Object obj) {
        return (V) super.remove(obj);
    }

    public boolean removeAll(@NonNull Collection<?> collection) {
        int size = getSize();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != getSize();
    }

    public boolean retainAll(@NonNull Collection<?> collection) {
        int size = getSize();
        for (int size2 = getSize() - 1; size2 >= 0; size2--) {
            if (!collection.contains(keyAt(size2))) {
                removeAt(size2);
            }
        }
        return size != getSize();
    }

    @Override // java.util.Map
    @NonNull
    public Collection<V> values() {
        C1737a<K, V>.e eVar = this.mValues;
        if (eVar != null) {
            return eVar;
        }
        C1737a<K, V>.e eVar2 = new e();
        this.mValues = eVar2;
        return eVar2;
    }

    public C1737a(int i14) {
        super(i14);
    }

    /* compiled from: ArrayMap.java */
    /* renamed from: androidx.collection.a$c */
    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k14) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@NonNull Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C1737a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C1737a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@NonNull Collection<?> collection) {
            return C1737a.this.containsAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C1737a.equalsSetHelper(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C1737a.this.getSize() - 1; size >= 0; size--) {
                K kKeyAt = C1737a.this.keyAt(size);
                iHashCode += kKeyAt == null ? 0 : kKeyAt.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C1737a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @NonNull
        public Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iIndexOfKey = C1737a.this.indexOfKey(obj);
            if (iIndexOfKey < 0) {
                return false;
            }
            C1737a.this.removeAt(iIndexOfKey);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@NonNull Collection<?> collection) {
            return C1737a.this.removeAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@NonNull Collection<?> collection) {
            return C1737a.this.retainAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C1737a.this.getSize();
        }

        @Override // java.util.Set, java.util.Collection
        @NonNull
        public Object[] toArray() {
            int size = C1737a.this.getSize();
            Object[] objArr = new Object[size];
            for (int i14 = 0; i14 < size; i14++) {
                objArr[i14] = C1737a.this.keyAt(i14);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        @NonNull
        public <T> T[] toArray(@NonNull T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i14 = 0; i14 < size; i14++) {
                tArr[i14] = C1737a.this.keyAt(i14);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    /* compiled from: ArrayMap.java */
    /* renamed from: androidx.collection.a$e */
    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public boolean add(V v14) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(@NonNull Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C1737a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C1737a.this.__restricted$indexOfValue(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C1737a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @NonNull
        public Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int i__restricted$indexOfValue = C1737a.this.__restricted$indexOfValue(obj);
            if (i__restricted$indexOfValue < 0) {
                return false;
            }
            C1737a.this.removeAt(i__restricted$indexOfValue);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(@NonNull Collection<?> collection) {
            int size = C1737a.this.getSize();
            int i14 = 0;
            boolean z14 = false;
            while (i14 < size) {
                if (collection.contains(C1737a.this.valueAt(i14))) {
                    C1737a.this.removeAt(i14);
                    i14--;
                    size--;
                    z14 = true;
                }
                i14++;
            }
            return z14;
        }

        @Override // java.util.Collection
        public boolean retainAll(@NonNull Collection<?> collection) {
            int size = C1737a.this.getSize();
            int i14 = 0;
            boolean z14 = false;
            while (i14 < size) {
                if (!collection.contains(C1737a.this.valueAt(i14))) {
                    C1737a.this.removeAt(i14);
                    i14--;
                    size--;
                    z14 = true;
                }
                i14++;
            }
            return z14;
        }

        @Override // java.util.Collection
        public int size() {
            return C1737a.this.getSize();
        }

        @Override // java.util.Collection
        @NonNull
        public Object[] toArray() {
            int size = C1737a.this.getSize();
            Object[] objArr = new Object[size];
            for (int i14 = 0; i14 < size; i14++) {
                objArr[i14] = C1737a.this.valueAt(i14);
            }
            return objArr;
        }

        @Override // java.util.Collection
        @NonNull
        public <T> T[] toArray(@NonNull T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i14 = 0; i14 < size; i14++) {
                tArr[i14] = C1737a.this.valueAt(i14);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    public C1737a(C1739a1 c1739a1) {
        super(c1739a1);
    }
}
