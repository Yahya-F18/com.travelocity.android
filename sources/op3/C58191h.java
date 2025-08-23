package op3;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* compiled from: LinkedTreeMap.java */
/* renamed from: op3.h */
/* loaded from: classes10.dex */
public final class C58191h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: l */
    public static final Comparator<Comparable> f231470l = new a();

    /* renamed from: d */
    public final Comparator<? super K> f231471d;

    /* renamed from: e */
    public final boolean f231472e;

    /* renamed from: f */
    public e<K, V> f231473f;

    /* renamed from: g */
    public int f231474g;

    /* renamed from: h */
    public int f231475h;

    /* renamed from: i */
    public final e<K, V> f231476i;

    /* renamed from: j */
    public C58191h<K, V>.b f231477j;

    /* renamed from: k */
    public C58191h<K, V>.c f231478k;

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: op3.h$a */
    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: op3.h$b */
    public class b extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: LinkedTreeMap.java */
        /* renamed from: op3.h$b$a */
        public class a extends C58191h<K, V>.d<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return m182065a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C58191h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C58191h.this.m182055c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarM182055c;
            if (!(obj instanceof Map.Entry) || (eVarM182055c = C58191h.this.m182055c((Map.Entry) obj)) == null) {
                return false;
            }
            C58191h.this.m182058f(eVarM182055c, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C58191h.this.f231474g;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: op3.h$c */
    public final class c extends AbstractSet<K> {

        /* compiled from: LinkedTreeMap.java */
        /* renamed from: op3.h$c$a */
        public class a extends C58191h<K, V>.d<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return m182065a().f231492i;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C58191h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C58191h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C58191h.this.m182059g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C58191h.this.f231474g;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: op3.h$d */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: d */
        public e<K, V> f231483d;

        /* renamed from: e */
        public e<K, V> f231484e = null;

        /* renamed from: f */
        public int f231485f;

        public d() {
            this.f231483d = C58191h.this.f231476i.f231490g;
            this.f231485f = C58191h.this.f231475h;
        }

        /* renamed from: a */
        public final e<K, V> m182065a() {
            e<K, V> eVar = this.f231483d;
            C58191h c58191h = C58191h.this;
            if (eVar == c58191h.f231476i) {
                throw new NoSuchElementException();
            }
            if (c58191h.f231475h != this.f231485f) {
                throw new ConcurrentModificationException();
            }
            this.f231483d = eVar.f231490g;
            this.f231484e = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f231483d != C58191h.this.f231476i;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f231484e;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            C58191h.this.m182058f(eVar, true);
            this.f231484e = null;
            this.f231485f = C58191h.this.f231475h;
        }
    }

    public C58191h() {
        this(f231470l, true);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    /* renamed from: a */
    public final boolean m182053a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* renamed from: b */
    public e<K, V> m182054b(K k14, boolean z14) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f231471d;
        e<K, V> eVar2 = this.f231473f;
        if (eVar2 != null) {
            Comparable comparable = comparator == f231470l ? (Comparable) k14 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f231492i) : comparator.compare(k14, eVar2.f231492i);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f231488e : eVar2.f231489f;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        e<K, V> eVar4 = eVar2;
        if (!z14) {
            return null;
        }
        e<K, V> eVar5 = this.f231476i;
        if (eVar4 != null) {
            eVar = new e<>(this.f231472e, eVar4, k14, eVar5, eVar5.f231491h);
            if (iCompareTo < 0) {
                eVar4.f231488e = eVar;
            } else {
                eVar4.f231489f = eVar;
            }
            m182057e(eVar4, true);
        } else {
            if (comparator == f231470l && !(k14 instanceof Comparable)) {
                throw new ClassCastException(k14.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(this.f231472e, eVar4, k14, eVar5, eVar5.f231491h);
            this.f231473f = eVar;
        }
        this.f231474g++;
        this.f231475h++;
        return eVar;
    }

    /* renamed from: c */
    public e<K, V> m182055c(Map.Entry<?, ?> entry) {
        e<K, V> eVarM182056d = m182056d(entry.getKey());
        if (eVarM182056d == null || !m182053a(eVarM182056d.f231494k, entry.getValue())) {
            return null;
        }
        return eVarM182056d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f231473f = null;
        this.f231474g = 0;
        this.f231475h++;
        e<K, V> eVar = this.f231476i;
        eVar.f231491h = eVar;
        eVar.f231490g = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m182056d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public e<K, V> m182056d(Object obj) {
        if (obj != 0) {
            try {
                return m182054b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m182057e(e<K, V> eVar, boolean z14) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f231488e;
            e<K, V> eVar3 = eVar.f231489f;
            int i14 = eVar2 != null ? eVar2.f231495l : 0;
            int i15 = eVar3 != null ? eVar3.f231495l : 0;
            int i16 = i14 - i15;
            if (i16 == -2) {
                e<K, V> eVar4 = eVar3.f231488e;
                e<K, V> eVar5 = eVar3.f231489f;
                int i17 = (eVar4 != null ? eVar4.f231495l : 0) - (eVar5 != null ? eVar5.f231495l : 0);
                if (i17 == -1 || (i17 == 0 && !z14)) {
                    m182061j(eVar);
                } else {
                    m182062n(eVar3);
                    m182061j(eVar);
                }
                if (z14) {
                    return;
                }
            } else if (i16 == 2) {
                e<K, V> eVar6 = eVar2.f231488e;
                e<K, V> eVar7 = eVar2.f231489f;
                int i18 = (eVar6 != null ? eVar6.f231495l : 0) - (eVar7 != null ? eVar7.f231495l : 0);
                if (i18 == 1 || (i18 == 0 && !z14)) {
                    m182062n(eVar);
                } else {
                    m182061j(eVar2);
                    m182062n(eVar);
                }
                if (z14) {
                    return;
                }
            } else if (i16 == 0) {
                eVar.f231495l = i14 + 1;
                if (z14) {
                    return;
                }
            } else {
                eVar.f231495l = Math.max(i14, i15) + 1;
                if (!z14) {
                    return;
                }
            }
            eVar = eVar.f231487d;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C58191h<K, V>.b bVar = this.f231477j;
        if (bVar != null) {
            return bVar;
        }
        C58191h<K, V>.b bVar2 = new b();
        this.f231477j = bVar2;
        return bVar2;
    }

    /* renamed from: f */
    public void m182058f(e<K, V> eVar, boolean z14) {
        int i14;
        if (z14) {
            e<K, V> eVar2 = eVar.f231491h;
            eVar2.f231490g = eVar.f231490g;
            eVar.f231490g.f231491h = eVar2;
        }
        e<K, V> eVar3 = eVar.f231488e;
        e<K, V> eVar4 = eVar.f231489f;
        e<K, V> eVar5 = eVar.f231487d;
        int i15 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                m182060h(eVar, eVar3);
                eVar.f231488e = null;
            } else if (eVar4 != null) {
                m182060h(eVar, eVar4);
                eVar.f231489f = null;
            } else {
                m182060h(eVar, null);
            }
            m182057e(eVar5, false);
            this.f231474g--;
            this.f231475h++;
            return;
        }
        e<K, V> eVarM182067b = eVar3.f231495l > eVar4.f231495l ? eVar3.m182067b() : eVar4.m182066a();
        m182058f(eVarM182067b, false);
        e<K, V> eVar6 = eVar.f231488e;
        if (eVar6 != null) {
            i14 = eVar6.f231495l;
            eVarM182067b.f231488e = eVar6;
            eVar6.f231487d = eVarM182067b;
            eVar.f231488e = null;
        } else {
            i14 = 0;
        }
        e<K, V> eVar7 = eVar.f231489f;
        if (eVar7 != null) {
            i15 = eVar7.f231495l;
            eVarM182067b.f231489f = eVar7;
            eVar7.f231487d = eVarM182067b;
            eVar.f231489f = null;
        }
        eVarM182067b.f231495l = Math.max(i14, i15) + 1;
        m182060h(eVar, eVarM182067b);
    }

    /* renamed from: g */
    public e<K, V> m182059g(Object obj) {
        e<K, V> eVarM182056d = m182056d(obj);
        if (eVarM182056d != null) {
            m182058f(eVarM182056d, true);
        }
        return eVarM182056d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarM182056d = m182056d(obj);
        if (eVarM182056d != null) {
            return eVarM182056d.f231494k;
        }
        return null;
    }

    /* renamed from: h */
    public final void m182060h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f231487d;
        eVar.f231487d = null;
        if (eVar2 != null) {
            eVar2.f231487d = eVar3;
        }
        if (eVar3 == null) {
            this.f231473f = eVar2;
        } else if (eVar3.f231488e == eVar) {
            eVar3.f231488e = eVar2;
        } else {
            eVar3.f231489f = eVar2;
        }
    }

    /* renamed from: j */
    public final void m182061j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f231488e;
        e<K, V> eVar3 = eVar.f231489f;
        e<K, V> eVar4 = eVar3.f231488e;
        e<K, V> eVar5 = eVar3.f231489f;
        eVar.f231489f = eVar4;
        if (eVar4 != null) {
            eVar4.f231487d = eVar;
        }
        m182060h(eVar, eVar3);
        eVar3.f231488e = eVar;
        eVar.f231487d = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f231495l : 0, eVar4 != null ? eVar4.f231495l : 0) + 1;
        eVar.f231495l = iMax;
        eVar3.f231495l = Math.max(iMax, eVar5 != null ? eVar5.f231495l : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C58191h<K, V>.c cVar = this.f231478k;
        if (cVar != null) {
            return cVar;
        }
        C58191h<K, V>.c cVar2 = new c();
        this.f231478k = cVar2;
        return cVar2;
    }

    /* renamed from: n */
    public final void m182062n(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f231488e;
        e<K, V> eVar3 = eVar.f231489f;
        e<K, V> eVar4 = eVar2.f231488e;
        e<K, V> eVar5 = eVar2.f231489f;
        eVar.f231488e = eVar5;
        if (eVar5 != null) {
            eVar5.f231487d = eVar;
        }
        m182060h(eVar, eVar2);
        eVar2.f231489f = eVar;
        eVar.f231487d = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f231495l : 0, eVar5 != null ? eVar5.f231495l : 0) + 1;
        eVar.f231495l = iMax;
        eVar2.f231495l = Math.max(iMax, eVar4 != null ? eVar4.f231495l : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k14, V v14) {
        if (k14 == null) {
            throw new NullPointerException("key == null");
        }
        if (v14 == null && !this.f231472e) {
            throw new NullPointerException("value == null");
        }
        e<K, V> eVarM182054b = m182054b(k14, true);
        V v15 = eVarM182054b.f231494k;
        eVarM182054b.f231494k = v14;
        return v15;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarM182059g = m182059g(obj);
        if (eVarM182059g != null) {
            return eVarM182059g.f231494k;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f231474g;
    }

    public C58191h(boolean z14) {
        this(f231470l, z14);
    }

    public C58191h(Comparator<? super K> comparator, boolean z14) {
        this.f231474g = 0;
        this.f231475h = 0;
        this.f231471d = comparator == null ? f231470l : comparator;
        this.f231472e = z14;
        this.f231476i = new e<>(z14);
    }

    /* compiled from: LinkedTreeMap.java */
    /* renamed from: op3.h$e */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: d */
        public e<K, V> f231487d;

        /* renamed from: e */
        public e<K, V> f231488e;

        /* renamed from: f */
        public e<K, V> f231489f;

        /* renamed from: g */
        public e<K, V> f231490g;

        /* renamed from: h */
        public e<K, V> f231491h;

        /* renamed from: i */
        public final K f231492i;

        /* renamed from: j */
        public final boolean f231493j;

        /* renamed from: k */
        public V f231494k;

        /* renamed from: l */
        public int f231495l;

        public e(boolean z14) {
            this.f231492i = null;
            this.f231493j = z14;
            this.f231491h = this;
            this.f231490g = this;
        }

        /* renamed from: a */
        public e<K, V> m182066a() {
            e<K, V> eVar = this.f231488e;
            while (true) {
                e<K, V> eVar2 = eVar;
                e<K, V> eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f231488e;
            }
        }

        /* renamed from: b */
        public e<K, V> m182067b() {
            e<K, V> eVar = this.f231489f;
            while (true) {
                e<K, V> eVar2 = eVar;
                e<K, V> eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f231489f;
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k14 = this.f231492i;
                if (k14 != null ? k14.equals(entry.getKey()) : entry.getKey() == null) {
                    V v14 = this.f231494k;
                    if (v14 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v14.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f231492i;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f231494k;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k14 = this.f231492i;
            int iHashCode = k14 == null ? 0 : k14.hashCode();
            V v14 = this.f231494k;
            return iHashCode ^ (v14 != null ? v14.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            if (v14 == null && !this.f231493j) {
                throw new NullPointerException("value == null");
            }
            V v15 = this.f231494k;
            this.f231494k = v14;
            return v15;
        }

        public String toString() {
            return this.f231492i + "=" + this.f231494k;
        }

        public e(boolean z14, e<K, V> eVar, K k14, e<K, V> eVar2, e<K, V> eVar3) {
            this.f231487d = eVar;
            this.f231492i = k14;
            this.f231493j = z14;
            this.f231495l = 1;
            this.f231490g = eVar2;
            this.f231491h = eVar3;
            eVar3.f231490g = this;
            eVar2.f231491h = this;
        }
    }
}
