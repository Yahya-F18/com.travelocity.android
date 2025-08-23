package nm3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import nm3.AbstractC55501j0;

/* compiled from: ImmutableMap.java */
/* renamed from: nm3.m0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55510m0<K, V> implements Map<K, V>, Serializable {

    /* renamed from: g */
    public static final Map.Entry<?, ?>[] f219732g = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    /* renamed from: d */
    public transient AbstractC55519p0<Map.Entry<K, V>> f219733d;

    /* renamed from: e */
    public transient AbstractC55519p0<K> f219734e;

    /* renamed from: f */
    public transient AbstractC55501j0<V> f219735f;

    /* compiled from: ImmutableMap.java */
    /* renamed from: nm3.m0$a */
    public static class a<K, V> {

        /* renamed from: a */
        public Comparator<? super V> f219736a;

        /* renamed from: b */
        public Object[] f219737b;

        /* renamed from: c */
        public int f219738c;

        /* renamed from: d */
        public boolean f219739d;

        /* renamed from: e */
        public C90000a f219740e;

        /* compiled from: ImmutableMap.java */
        /* renamed from: nm3.m0$a$a, reason: collision with other inner class name */
        public static final class C90000a {

            /* renamed from: a */
            public final Object f219741a;

            /* renamed from: b */
            public final Object f219742b;

            /* renamed from: c */
            public final Object f219743c;

            public C90000a(Object obj, Object obj2, Object obj3) {
                this.f219741a = obj;
                this.f219742b = obj2;
                this.f219743c = obj3;
            }

            /* renamed from: a */
            public IllegalArgumentException m172940a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f219741a + "=" + this.f219742b + " and " + this.f219741a + "=" + this.f219743c);
            }
        }

        public a() {
            this(4);
        }

        /* renamed from: i */
        public static <V> void m172931i(Object[] objArr, int i14, Comparator<? super V> comparator) {
            Map.Entry[] entryArr = new Map.Entry[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                int i16 = i15 * 2;
                Object obj = objArr[i16];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i16 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i15] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i14, AbstractC55496h1.m172847b(comparator).m172852f(C55549z0.m173300l()));
            for (int i17 = 0; i17 < i14; i17++) {
                int i18 = i17 * 2;
                objArr[i18] = entryArr[i17].getKey();
                objArr[i18 + 1] = entryArr[i17].getValue();
            }
        }

        /* renamed from: a */
        public AbstractC55510m0<K, V> m172932a() {
            return m172934c();
        }

        /* renamed from: b */
        public final AbstractC55510m0<K, V> m172933b(boolean z14) {
            Object[] objArrM172936e;
            C90000a c90000a;
            C90000a c90000a2;
            if (z14 && (c90000a2 = this.f219740e) != null) {
                throw c90000a2.m172940a();
            }
            int length = this.f219738c;
            if (this.f219736a == null) {
                objArrM172936e = this.f219737b;
            } else {
                if (this.f219739d) {
                    this.f219737b = Arrays.copyOf(this.f219737b, length * 2);
                }
                objArrM172936e = this.f219737b;
                if (!z14) {
                    objArrM172936e = m172936e(objArrM172936e, this.f219738c);
                    if (objArrM172936e.length < this.f219737b.length) {
                        length = objArrM172936e.length >>> 1;
                    }
                }
                m172931i(objArrM172936e, length, this.f219736a);
            }
            this.f219739d = true;
            C55517o1 c55517o1M172961w = C55517o1.m172961w(length, objArrM172936e, this);
            if (!z14 || (c90000a = this.f219740e) == null) {
                return c55517o1M172961w;
            }
            throw c90000a.m172940a();
        }

        /* renamed from: c */
        public AbstractC55510m0<K, V> m172934c() {
            return m172933b(true);
        }

        /* renamed from: d */
        public final void m172935d(int i14) {
            int i15 = i14 * 2;
            Object[] objArr = this.f219737b;
            if (i15 > objArr.length) {
                this.f219737b = Arrays.copyOf(objArr, AbstractC55501j0.b.m172868c(objArr.length, i15));
                this.f219739d = false;
            }
        }

        /* renamed from: e */
        public final Object[] m172936e(Object[] objArr, int i14) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i15 = i14 - 1; i15 >= 0; i15--) {
                Object obj = objArr[i15 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i15);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i14 - bitSet.cardinality()) * 2];
            int i16 = 0;
            int i17 = 0;
            while (i16 < i14 * 2) {
                if (bitSet.get(i16 >>> 1)) {
                    i16 += 2;
                } else {
                    int i18 = i17 + 1;
                    int i19 = i16 + 1;
                    Object obj2 = objArr[i16];
                    Objects.requireNonNull(obj2);
                    objArr2[i17] = obj2;
                    i17 += 2;
                    i16 += 2;
                    Object obj3 = objArr[i19];
                    Objects.requireNonNull(obj3);
                    objArr2[i18] = obj3;
                }
            }
            return objArr2;
        }

        /* renamed from: f */
        public a<K, V> m172937f(K k14, V v14) {
            m172935d(this.f219738c + 1);
            C55539w.m173096a(k14, v14);
            Object[] objArr = this.f219737b;
            int i14 = this.f219738c;
            objArr[i14 * 2] = k14;
            objArr[(i14 * 2) + 1] = v14;
            this.f219738c = i14 + 1;
            return this;
        }

        /* renamed from: g */
        public a<K, V> m172938g(Map.Entry<? extends K, ? extends V> entry) {
            return m172937f(entry.getKey(), entry.getValue());
        }

        /* renamed from: h */
        public a<K, V> m172939h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m172935d(this.f219738c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                m172938g(it.next());
            }
            return this;
        }

        public a(int i14) {
            this.f219737b = new Object[i14 * 2];
            this.f219738c = 0;
            this.f219739d = false;
        }
    }

    /* compiled from: ImmutableMap.java */
    /* renamed from: nm3.m0$b */
    public static class b<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Object f219744d;

        /* renamed from: e */
        public final Object f219745e;

        public b(AbstractC55510m0<K, V> abstractC55510m0) {
            Object[] objArr = new Object[abstractC55510m0.size()];
            Object[] objArr2 = new Object[abstractC55510m0.size()];
            AbstractC55477b2<Map.Entry<K, V>> it = abstractC55510m0.entrySet().iterator();
            int i14 = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i14] = next.getKey();
                objArr2[i14] = next.getValue();
                i14++;
            }
            this.f219744d = objArr;
            this.f219745e = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final Object m172941a() {
            Object[] objArr = (Object[]) this.f219744d;
            Object[] objArr2 = (Object[]) this.f219745e;
            a<K, V> aVarM172942b = m172942b(objArr.length);
            for (int i14 = 0; i14 < objArr.length; i14++) {
                aVarM172942b.m172937f(objArr[i14], objArr2[i14]);
            }
            return aVarM172942b.m172934c();
        }

        /* renamed from: b */
        public a<K, V> m172942b(int i14) {
            return new a<>(i14);
        }

        public final Object readResolve() {
            Object obj = this.f219744d;
            if (!(obj instanceof AbstractC55519p0)) {
                return m172941a();
            }
            AbstractC55519p0 abstractC55519p0 = (AbstractC55519p0) obj;
            AbstractC55501j0 abstractC55501j0 = (AbstractC55501j0) this.f219745e;
            a aVar = (a<K, V>) m172942b(abstractC55519p0.size());
            AbstractC55477b2 it = abstractC55519p0.iterator();
            AbstractC55477b2 it4 = abstractC55501j0.iterator();
            while (it.hasNext()) {
                aVar.m172937f(it.next(), it4.next());
            }
            return aVar.m172934c();
        }
    }

    /* renamed from: a */
    public static <K, V> a<K, V> m172914a() {
        return new a<>();
    }

    /* renamed from: b */
    public static <K, V> a<K, V> m172915b(int i14) {
        C55539w.m173097b(i14, "expectedSize");
        return new a<>(i14);
    }

    /* renamed from: c */
    public static <K, V> AbstractC55510m0<K, V> m172916c(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.m172939h(iterable);
        return aVar.m172932a();
    }

    /* renamed from: d */
    public static <K, V> AbstractC55510m0<K, V> m172917d(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC55510m0) && !(map instanceof SortedMap)) {
            AbstractC55510m0<K, V> abstractC55510m0 = (AbstractC55510m0) map;
            if (!abstractC55510m0.mo172928j()) {
                return abstractC55510m0;
            }
        }
        return m172916c(map.entrySet());
    }

    /* renamed from: o */
    public static <K, V> AbstractC55510m0<K, V> m172918o() {
        return (AbstractC55510m0<K, V>) C55517o1.f219771k;
    }

    /* renamed from: p */
    public static <K, V> AbstractC55510m0<K, V> m172919p(K k14, V v14) {
        C55539w.m173096a(k14, v14);
        return C55517o1.m172960v(1, new Object[]{k14, v14});
    }

    /* renamed from: q */
    public static <K, V> AbstractC55510m0<K, V> m172920q(K k14, V v14, K k15, V v15) {
        C55539w.m173096a(k14, v14);
        C55539w.m173096a(k15, v15);
        return C55517o1.m172960v(2, new Object[]{k14, v14, k15, v15});
    }

    /* renamed from: r */
    public static <K, V> AbstractC55510m0<K, V> m172921r(K k14, V v14, K k15, V v15, K k16, V v16) {
        C55539w.m173096a(k14, v14);
        C55539w.m173096a(k15, v15);
        C55539w.m173096a(k16, v16);
        return C55517o1.m172960v(3, new Object[]{k14, v14, k15, v15, k16, v16});
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: s */
    public static <K, V> AbstractC55510m0<K, V> m172922s(K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        C55539w.m173096a(k14, v14);
        C55539w.m173096a(k15, v15);
        C55539w.m173096a(k16, v16);
        C55539w.m173096a(k17, v17);
        return C55517o1.m172960v(4, new Object[]{k14, v14, k15, v15, k16, v16, k17, v17});
    }

    /* renamed from: t */
    public static <K, V> AbstractC55510m0<K, V> m172923t(K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        C55539w.m173096a(k14, v14);
        C55539w.m173096a(k15, v15);
        C55539w.m173096a(k16, v16);
        C55539w.m173096a(k17, v17);
        C55539w.m173096a(k18, v18);
        return C55517o1.m172960v(5, new Object[]{k14, v14, k15, v15, k16, v16, k17, v17, k18, v18});
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* renamed from: e */
    public abstract AbstractC55519p0<Map.Entry<K, V>> mo172924e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C55549z0.m173291c(this, obj);
    }

    /* renamed from: f */
    public abstract AbstractC55519p0<K> mo172925f();

    /* renamed from: g */
    public abstract AbstractC55501j0<V> mo172926g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v14) {
        V v15 = get(obj);
        return v15 != null ? v15 : v14;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC55519p0<Map.Entry<K, V>> entrySet() {
        AbstractC55519p0<Map.Entry<K, V>> abstractC55519p0 = this.f219733d;
        if (abstractC55519p0 != null) {
            return abstractC55519p0;
        }
        AbstractC55519p0<Map.Entry<K, V>> abstractC55519p0Mo172924e = mo172924e();
        this.f219733d = abstractC55519p0Mo172924e;
        return abstractC55519p0Mo172924e;
    }

    @Override // java.util.Map
    public int hashCode() {
        return C55538v1.m173087d(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: j */
    public abstract boolean mo172928j();

    @Override // java.util.Map
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC55519p0<K> keySet() {
        AbstractC55519p0<K> abstractC55519p0 = this.f219734e;
        if (abstractC55519p0 != null) {
            return abstractC55519p0;
        }
        AbstractC55519p0<K> abstractC55519p0Mo172925f = mo172925f();
        this.f219734e = abstractC55519p0Mo172925f;
        return abstractC55519p0Mo172925f;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k14, V v14) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C55549z0.m173299k(this);
    }

    @Override // java.util.Map
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public AbstractC55501j0<V> values() {
        AbstractC55501j0<V> abstractC55501j0 = this.f219735f;
        if (abstractC55501j0 != null) {
            return abstractC55501j0;
        }
        AbstractC55501j0<V> abstractC55501j0Mo172926g = mo172926g();
        this.f219735f = abstractC55501j0Mo172926g;
        return abstractC55501j0Mo172926g;
    }

    public Object writeReplace() {
        return new b(this);
    }
}
