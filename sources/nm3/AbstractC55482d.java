package nm3;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import mm3.C52609q;
import nm3.AbstractC55488f;
import nm3.C55549z0;

/* compiled from: AbstractMapBasedMultimap.java */
/* renamed from: nm3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC55482d<K, V> extends AbstractC55488f<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* renamed from: h */
    public transient Map<K, Collection<V>> f219666h;

    /* renamed from: i */
    public transient int f219667i;

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$b */
    public class b extends AbstractC55482d<K, V>.d<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // nm3.AbstractC55482d.d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> mo172789a(K k14, V v14) {
            return C55549z0.m173292d(k14, v14);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$c */
    public class c extends C55549z0.f<K, Collection<V>> {

        /* renamed from: f */
        public final transient Map<K, Collection<V>> f219670f;

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: nm3.d$c$a */
        public class a extends C55549z0.c<K, Collection<V>> {
            public a() {
            }

            @Override // nm3.C55549z0.c
            /* renamed from: b */
            public Map<K, Collection<V>> mo172795b() {
                return c.this;
            }

            @Override // nm3.C55549z0.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C55542x.m173113c(c.this.f219670f.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC55482d.this.m172788z(entry.getKey());
                return true;
            }
        }

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: nm3.d$c$b */
        public class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: d */
            public final Iterator<Map.Entry<K, Collection<V>>> f219673d;

            /* renamed from: e */
            public Collection<V> f219674e;

            public b() {
                this.f219673d = c.this.f219670f.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f219673d.next();
                this.f219674e = next.getValue();
                return c.this.m172794e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f219673d.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                C52609q.m165303x(this.f219674e != null, "no calls to next() since the last call to remove()");
                this.f219673d.remove();
                AbstractC55482d.m172775r(AbstractC55482d.this, this.f219674e.size());
                this.f219674e.clear();
                this.f219674e = null;
            }
        }

        public c(Map<K, Collection<V>> map) {
            this.f219670f = map;
        }

        @Override // nm3.C55549z0.f
        /* renamed from: a */
        public Set<Map.Entry<K, Collection<V>>> mo172791a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) C55549z0.m173297i(this.f219670f, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC55482d.this.mo172761C(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f219670f == AbstractC55482d.this.f219666h) {
                AbstractC55482d.this.clear();
            } else {
                C55531t0.m173046e(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C55549z0.m173296h(this.f219670f, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f219670f.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionMo172768u = AbstractC55482d.this.mo172768u();
            collectionMo172768u.addAll(collectionRemove);
            AbstractC55482d.m172775r(AbstractC55482d.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionMo172768u;
        }

        /* renamed from: e */
        public Map.Entry<K, Collection<V>> m172794e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return C55549z0.m173292d(key, AbstractC55482d.this.mo172761C(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f219670f.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f219670f.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: keySet */
        public Set<K> mo172798g() {
            return AbstractC55482d.this.m172836j();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f219670f.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f219670f.toString();
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$d */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: d */
        public final Iterator<Map.Entry<K, Collection<V>>> f219676d;

        /* renamed from: e */
        public K f219677e = null;

        /* renamed from: f */
        public Collection<V> f219678f = null;

        /* renamed from: g */
        public Iterator<V> f219679g = C55531t0.m173051j();

        public d() {
            this.f219676d = AbstractC55482d.this.f219666h.entrySet().iterator();
        }

        /* renamed from: a */
        public abstract T mo172789a(K k14, V v14);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f219676d.hasNext() || this.f219679g.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f219679g.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f219676d.next();
                this.f219677e = next.getKey();
                Collection<V> value = next.getValue();
                this.f219678f = value;
                this.f219679g = value.iterator();
            }
            return mo172789a(C55490f1.m172838a(this.f219677e), this.f219679g.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f219679g.remove();
            Collection<V> collection = this.f219678f;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f219676d.remove();
            }
            AbstractC55482d.m172773p(AbstractC55482d.this);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$e */
    public class e extends C55549z0.d<K, Collection<V>> {

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: nm3.d$e$a */
        public class a implements Iterator<K> {

            /* renamed from: d */
            public Map.Entry<K, Collection<V>> f219682d;

            /* renamed from: e */
            public final /* synthetic */ Iterator f219683e;

            /* renamed from: f */
            public final /* synthetic */ e f219684f;

            public a(e eVar, Iterator it) {
                this.f219683e = it;
                this.f219684f = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f219683e.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f219683e.next();
                this.f219682d = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                C52609q.m165303x(this.f219682d != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f219682d.getValue();
                this.f219683e.remove();
                AbstractC55482d.m172775r(AbstractC55482d.this, value.size());
                value.clear();
                this.f219682d = null;
            }
        }

        public e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C55531t0.m173046e(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return m173306b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || m173306b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m173306b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, m173306b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = m173306b().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                AbstractC55482d.m172775r(AbstractC55482d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$f */
    public final class f extends AbstractC55482d<K, V>.i implements NavigableMap<K, Collection<V>> {
        public f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k14) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = mo172799h().ceilingEntry(k14);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m172794e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k14) {
            return mo172799h().ceilingKey(k14);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(mo172799h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = mo172799h().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m172794e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k14) {
            Map.Entry<K, Collection<V>> entryFloorEntry = mo172799h().floorEntry(k14);
            if (entryFloorEntry == null) {
                return null;
            }
            return m172794e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k14) {
            return mo172799h().floorKey(k14);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k14) {
            Map.Entry<K, Collection<V>> entryHigherEntry = mo172799h().higherEntry(k14);
            if (entryHigherEntry == null) {
                return null;
            }
            return m172794e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k14) {
            return mo172799h().higherKey(k14);
        }

        @Override // nm3.AbstractC55482d.i
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> mo172797f() {
            return new g(mo172799h());
        }

        @Override // nm3.AbstractC55482d.i, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k14) {
            return headMap(k14, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = mo172799h().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m172794e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k14) {
            Map.Entry<K, Collection<V>> entryLowerEntry = mo172799h().lowerEntry(k14);
            if (entryLowerEntry == null) {
                return null;
            }
            return m172794e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k14) {
            return mo172799h().lowerKey(k14);
        }

        /* renamed from: n */
        public Map.Entry<K, Collection<V>> m172802n(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionMo172768u = AbstractC55482d.this.mo172768u();
            collectionMo172768u.addAll(next.getValue());
            it.remove();
            return C55549z0.m173292d(next.getKey(), AbstractC55482d.this.mo172760B(collectionMo172768u));
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return mo172798g();
        }

        @Override // nm3.AbstractC55482d.i
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> mo172799h() {
            return (NavigableMap) super.mo172799h();
        }

        @Override // nm3.AbstractC55482d.i, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k14, K k15) {
            return subMap(k14, true, k15, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m172802n(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m172802n(descendingMap().entrySet().iterator());
        }

        @Override // nm3.AbstractC55482d.i, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k14) {
            return tailMap(k14, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k14, boolean z14) {
            return new f(mo172799h().headMap(k14, z14));
        }

        @Override // nm3.AbstractC55482d.i, nm3.AbstractC55482d.c, java.util.AbstractMap, java.util.Map
        /* renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> mo172798g() {
            return (NavigableSet) super.mo172798g();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k14, boolean z14, K k15, boolean z15) {
            return new f(mo172799h().subMap(k14, z14, k15, z15));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k14, boolean z14) {
            return new f(mo172799h().tailMap(k14, z14));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$g */
    public final class g extends AbstractC55482d<K, V>.j implements NavigableSet<K> {
        public g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k14) {
            return mo172806i().ceilingKey(k14);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(mo172806i().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k14) {
            return mo172806i().floorKey(k14);
        }

        @Override // java.util.NavigableSet
        public K higher(K k14) {
            return mo172806i().higherKey(k14);
        }

        @Override // nm3.AbstractC55482d.j, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k14) {
            return headSet(k14, false);
        }

        @Override // nm3.AbstractC55482d.j
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> mo172806i() {
            return (NavigableMap) super.mo172806i();
        }

        @Override // nm3.AbstractC55482d.j, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k14, K k15) {
            return subSet(k14, true, k15, false);
        }

        @Override // java.util.NavigableSet
        public K lower(K k14) {
            return mo172806i().lowerKey(k14);
        }

        @Override // nm3.AbstractC55482d.j, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k14) {
            return tailSet(k14, true);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C55531t0.m173061t(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C55531t0.m173061t(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k14, boolean z14) {
            return new g(mo172806i().headMap(k14, z14));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k14, boolean z14, K k15, boolean z15) {
            return new g(mo172806i().subMap(k14, z14, k15, z15));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k14, boolean z14) {
            return new g(mo172806i().tailMap(k14, z14));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$h */
    public class h extends AbstractC55482d<K, V>.l implements RandomAccess {
        public h(K k14, List<V> list, AbstractC55482d<K, V>.k kVar) {
            super(k14, list, kVar);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$i */
    public class i extends AbstractC55482d<K, V>.c implements SortedMap<K, Collection<V>> {

        /* renamed from: h */
        public SortedSet<K> f219688h;

        public i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo172799h().comparator();
        }

        /* renamed from: f */
        public SortedSet<K> mo172797f() {
            return new j(mo172799h());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo172799h().firstKey();
        }

        @Override // nm3.AbstractC55482d.c, java.util.AbstractMap, java.util.Map
        /* renamed from: g */
        public SortedSet<K> mo172798g() {
            SortedSet<K> sortedSet = this.f219688h;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetMo172797f = mo172797f();
            this.f219688h = sortedSetMo172797f;
            return sortedSetMo172797f;
        }

        /* renamed from: h */
        public SortedMap<K, Collection<V>> mo172799h() {
            return (SortedMap) this.f219670f;
        }

        public SortedMap<K, Collection<V>> headMap(K k14) {
            return new i(mo172799h().headMap(k14));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo172799h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k14, K k15) {
            return new i(mo172799h().subMap(k14, k15));
        }

        public SortedMap<K, Collection<V>> tailMap(K k14) {
            return new i(mo172799h().tailMap(k14));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$j */
    public class j extends AbstractC55482d<K, V>.e implements SortedSet<K> {
        public j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo172806i().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo172806i().firstKey();
        }

        public SortedSet<K> headSet(K k14) {
            return new j(mo172806i().headMap(k14));
        }

        /* renamed from: i */
        public SortedMap<K, Collection<V>> mo172806i() {
            return (SortedMap) super.m173306b();
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo172806i().lastKey();
        }

        public SortedSet<K> subSet(K k14, K k15) {
            return new j(mo172806i().subMap(k14, k15));
        }

        public SortedSet<K> tailSet(K k14) {
            return new j(mo172806i().tailMap(k14));
        }
    }

    public AbstractC55482d(Map<K, Collection<V>> map) {
        C52609q.m165283d(map.isEmpty());
        this.f219666h = map;
    }

    /* renamed from: o */
    public static /* synthetic */ int m172772o(AbstractC55482d abstractC55482d) {
        int i14 = abstractC55482d.f219667i;
        abstractC55482d.f219667i = i14 + 1;
        return i14;
    }

    /* renamed from: p */
    public static /* synthetic */ int m172773p(AbstractC55482d abstractC55482d) {
        int i14 = abstractC55482d.f219667i;
        abstractC55482d.f219667i = i14 - 1;
        return i14;
    }

    /* renamed from: q */
    public static /* synthetic */ int m172774q(AbstractC55482d abstractC55482d, int i14) {
        int i15 = abstractC55482d.f219667i + i14;
        abstractC55482d.f219667i = i15;
        return i15;
    }

    /* renamed from: r */
    public static /* synthetic */ int m172775r(AbstractC55482d abstractC55482d, int i14) {
        int i15 = abstractC55482d.f219667i - i14;
        abstractC55482d.f219667i = i15;
        return i15;
    }

    /* renamed from: y */
    public static <E> Iterator<E> m172777y(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* renamed from: A */
    public final void m172778A(Map<K, Collection<V>> map) {
        this.f219666h = map;
        this.f219667i = 0;
        for (Collection<V> collection : map.values()) {
            C52609q.m165283d(!collection.isEmpty());
            this.f219667i += collection.size();
        }
    }

    /* renamed from: B */
    public abstract <E> Collection<E> mo172760B(Collection<E> collection);

    /* renamed from: C */
    public abstract Collection<V> mo172761C(K k14, Collection<V> collection);

    /* renamed from: D */
    public final List<V> m172779D(K k14, List<V> list, AbstractC55482d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(k14, list, kVar) : new l(k14, list, kVar);
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    /* renamed from: a */
    public Collection<Map.Entry<K, V>> mo172731a() {
        return super.mo172731a();
    }

    @Override // nm3.InterfaceC55472a1
    public void clear() {
        Iterator<Collection<V>> it = this.f219666h.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f219666h.clear();
        this.f219667i = 0;
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: f */
    public Collection<Map.Entry<K, V>> mo172780f() {
        return this instanceof InterfaceC55535u1 ? new AbstractC55488f.b() : new AbstractC55488f.a();
    }

    @Override // nm3.InterfaceC55472a1
    public Collection<V> get(K k14) {
        Collection<V> collectionM172785v = this.f219666h.get(k14);
        if (collectionM172785v == null) {
            collectionM172785v = m172785v(k14);
        }
        return mo172761C(k14, collectionM172785v);
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: h */
    public Collection<V> mo172781h() {
        return new AbstractC55488f.c();
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: i */
    public Iterator<Map.Entry<K, V>> mo172782i() {
        return new b();
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: l */
    public Iterator<V> mo172783l() {
        return new a();
    }

    @Override // nm3.InterfaceC55472a1
    public boolean put(K k14, V v14) {
        Collection<V> collection = this.f219666h.get(k14);
        if (collection != null) {
            if (!collection.add(v14)) {
                return false;
            }
            this.f219667i++;
            return true;
        }
        Collection<V> collectionM172785v = m172785v(k14);
        if (!collectionM172785v.add(v14)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f219667i++;
        this.f219666h.put(k14, collectionM172785v);
        return true;
    }

    @Override // nm3.InterfaceC55472a1
    public int size() {
        return this.f219667i;
    }

    /* renamed from: t */
    public Map<K, Collection<V>> m172784t() {
        return this.f219666h;
    }

    /* renamed from: u */
    public abstract Collection<V> mo172768u();

    /* renamed from: v */
    public Collection<V> m172785v(K k14) {
        return mo172768u();
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    public Collection<V> values() {
        return super.values();
    }

    /* renamed from: w */
    public final Map<K, Collection<V>> m172786w() {
        Map<K, Collection<V>> map = this.f219666h;
        return map instanceof NavigableMap ? new f((NavigableMap) this.f219666h) : map instanceof SortedMap ? new i((SortedMap) this.f219666h) : new c(this.f219666h);
    }

    /* renamed from: x */
    public final Set<K> m172787x() {
        Map<K, Collection<V>> map = this.f219666h;
        return map instanceof NavigableMap ? new g((NavigableMap) this.f219666h) : map instanceof SortedMap ? new j((SortedMap) this.f219666h) : new e(this.f219666h);
    }

    /* renamed from: z */
    public final void m172788z(Object obj) {
        Collection collection = (Collection) C55549z0.m173298j(this.f219666h, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f219667i -= size;
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$k */
    public class k extends AbstractCollection<V> {

        /* renamed from: d */
        public final K f219691d;

        /* renamed from: e */
        public Collection<V> f219692e;

        /* renamed from: f */
        public final AbstractC55482d<K, V>.k f219693f;

        /* renamed from: g */
        public final Collection<V> f219694g;

        public k(K k14, Collection<V> collection, AbstractC55482d<K, V>.k kVar) {
            this.f219691d = k14;
            this.f219692e = collection;
            this.f219693f = kVar;
            this.f219694g = kVar == null ? null : kVar.m172813j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v14) {
            m172815l();
            boolean zIsEmpty = this.f219692e.isEmpty();
            boolean zAdd = this.f219692e.add(v14);
            if (zAdd) {
                AbstractC55482d.m172772o(AbstractC55482d.this);
                if (zIsEmpty) {
                    m172811b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f219692e.addAll(collection);
            if (zAddAll) {
                AbstractC55482d.m172774q(AbstractC55482d.this, this.f219692e.size() - size);
                if (size == 0) {
                    m172811b();
                }
            }
            return zAddAll;
        }

        /* renamed from: b */
        public void m172811b() {
            AbstractC55482d<K, V>.k kVar = this.f219693f;
            if (kVar != null) {
                kVar.m172811b();
            } else {
                AbstractC55482d.this.f219666h.put(this.f219691d, this.f219692e);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f219692e.clear();
            AbstractC55482d.m172775r(AbstractC55482d.this, size);
            m172816m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m172815l();
            return this.f219692e.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m172815l();
            return this.f219692e.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m172815l();
            return this.f219692e.equals(obj);
        }

        @Override // java.util.Collection
        public int hashCode() {
            m172815l();
            return this.f219692e.hashCode();
        }

        /* renamed from: i */
        public AbstractC55482d<K, V>.k m172812i() {
            return this.f219693f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m172815l();
            return new a();
        }

        /* renamed from: j */
        public Collection<V> m172813j() {
            return this.f219692e;
        }

        /* renamed from: k */
        public K m172814k() {
            return this.f219691d;
        }

        /* renamed from: l */
        public void m172815l() {
            Collection<V> collection;
            AbstractC55482d<K, V>.k kVar = this.f219693f;
            if (kVar != null) {
                kVar.m172815l();
                if (this.f219693f.m172813j() != this.f219694g) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f219692e.isEmpty() || (collection = (Collection) AbstractC55482d.this.f219666h.get(this.f219691d)) == null) {
                    return;
                }
                this.f219692e = collection;
            }
        }

        /* renamed from: m */
        public void m172816m() {
            AbstractC55482d<K, V>.k kVar = this.f219693f;
            if (kVar != null) {
                kVar.m172816m();
            } else if (this.f219692e.isEmpty()) {
                AbstractC55482d.this.f219666h.remove(this.f219691d);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m172815l();
            boolean zRemove = this.f219692e.remove(obj);
            if (zRemove) {
                AbstractC55482d.m172773p(AbstractC55482d.this);
                m172816m();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f219692e.removeAll(collection);
            if (zRemoveAll) {
                AbstractC55482d.m172774q(AbstractC55482d.this, this.f219692e.size() - size);
                m172816m();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            C52609q.m165296q(collection);
            int size = size();
            boolean zRetainAll = this.f219692e.retainAll(collection);
            if (zRetainAll) {
                AbstractC55482d.m172774q(AbstractC55482d.this, this.f219692e.size() - size);
                m172816m();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m172815l();
            return this.f219692e.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m172815l();
            return this.f219692e.toString();
        }

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: nm3.d$k$a */
        public class a implements Iterator<V> {

            /* renamed from: d */
            public final Iterator<V> f219696d;

            /* renamed from: e */
            public final Collection<V> f219697e;

            public a() {
                Collection<V> collection = k.this.f219692e;
                this.f219697e = collection;
                this.f219696d = AbstractC55482d.m172777y(collection);
            }

            /* renamed from: a */
            public Iterator<V> m172817a() {
                m172818c();
                return this.f219696d;
            }

            /* renamed from: c */
            public void m172818c() {
                k.this.m172815l();
                if (k.this.f219692e != this.f219697e) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m172818c();
                return this.f219696d.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m172818c();
                return this.f219696d.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f219696d.remove();
                AbstractC55482d.m172773p(AbstractC55482d.this);
                k.this.m172816m();
            }

            public a(Iterator<V> it) {
                this.f219697e = k.this.f219692e;
                this.f219696d = it;
            }
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$l */
    public class l extends AbstractC55482d<K, V>.k implements List<V> {

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: nm3.d$l$a */
        public class a extends AbstractC55482d<K, V>.k.a implements ListIterator<V> {
            public a() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(V v14) {
                boolean zIsEmpty = l.this.isEmpty();
                m172820d().add(v14);
                AbstractC55482d.m172772o(AbstractC55482d.this);
                if (zIsEmpty) {
                    l.this.m172811b();
                }
            }

            /* renamed from: d */
            public final ListIterator<V> m172820d() {
                return (ListIterator) m172817a();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m172820d().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m172820d().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m172820d().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m172820d().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v14) {
                m172820d().set(v14);
            }

            public a(int i14) {
                super(l.this.m172819n().listIterator(i14));
            }
        }

        public l(K k14, List<V> list, AbstractC55482d<K, V>.k kVar) {
            super(k14, list, kVar);
        }

        @Override // java.util.List
        public void add(int i14, V v14) {
            m172815l();
            boolean zIsEmpty = m172813j().isEmpty();
            m172819n().add(i14, v14);
            AbstractC55482d.m172772o(AbstractC55482d.this);
            if (zIsEmpty) {
                m172811b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i14, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m172819n().addAll(i14, collection);
            if (zAddAll) {
                AbstractC55482d.m172774q(AbstractC55482d.this, m172813j().size() - size);
                if (size == 0) {
                    m172811b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i14) {
            m172815l();
            return m172819n().get(i14);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m172815l();
            return m172819n().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m172815l();
            return m172819n().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m172815l();
            return new a();
        }

        /* renamed from: n */
        public List<V> m172819n() {
            return (List) m172813j();
        }

        @Override // java.util.List
        public V remove(int i14) {
            m172815l();
            V vRemove = m172819n().remove(i14);
            AbstractC55482d.m172773p(AbstractC55482d.this);
            m172816m();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i14, V v14) {
            m172815l();
            return m172819n().set(i14, v14);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [nm3.d] */
        /* JADX WARN: Type inference failed for: r3v1, types: [nm3.d$k] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5 */
        @Override // java.util.List
        public List<V> subList(int i14, int i15) {
            m172815l();
            ?? r04 = AbstractC55482d.this;
            Object objM172814k = m172814k();
            List<V> listSubList = m172819n().subList(i14, i15);
            AbstractC55482d<K, V>.k kVarM172812i = m172812i();
            ?? M172812i = this;
            if (kVarM172812i != null) {
                M172812i = m172812i();
            }
            return r04.m172779D(objM172814k, listSubList, M172812i);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i14) {
            m172815l();
            return new a(i14);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: nm3.d$a */
    public class a extends AbstractC55482d<K, V>.d<V> {
        public a() {
            super();
        }

        @Override // nm3.AbstractC55482d.d
        /* renamed from: a */
        public V mo172789a(K k14, V v14) {
            return v14;
        }
    }
}
