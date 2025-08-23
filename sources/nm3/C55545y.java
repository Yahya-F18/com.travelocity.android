package nm3;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import mm3.C52605m;
import mm3.C52609q;
import qm3.C62655e;

/* compiled from: CompactHashMap.java */
/* renamed from: nm3.y */
/* loaded from: classes10.dex */
public class C55545y<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: m */
    public static final Object f219910m = new Object();

    /* renamed from: d */
    public transient Object f219911d;

    /* renamed from: e */
    public transient int[] f219912e;

    /* renamed from: f */
    public transient Object[] f219913f;

    /* renamed from: g */
    public transient Object[] f219914g;

    /* renamed from: h */
    public transient int f219915h;

    /* renamed from: i */
    public transient int f219916i;

    /* renamed from: j */
    public transient Set<K> f219917j;

    /* renamed from: k */
    public transient Set<Map.Entry<K, V>> f219918k;

    /* renamed from: l */
    public transient Collection<V> f219919l;

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$a */
    public class a extends C55545y<K, V>.e<K> {
        public a() {
            super(C55545y.this, null);
        }

        @Override // nm3.C55545y.e
        /* renamed from: c */
        public K mo173272c(int i14) {
            return (K) C55545y.this.m173246K(i14);
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$b */
    public class b extends C55545y<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super(C55545y.this, null);
        }

        @Override // nm3.C55545y.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> mo173272c(int i14) {
            return new g(i14);
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$c */
    public class c extends C55545y<K, V>.e<V> {
        public c() {
            super(C55545y.this, null);
        }

        @Override // nm3.C55545y.e
        /* renamed from: c */
        public V mo173272c(int i14) {
            return (V) C55545y.this.m173262a0(i14);
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$d */
    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C55545y.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map<K, V> mapM173236A = C55545y.this.m173236A();
            if (mapM173236A != null) {
                return mapM173236A.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM173243H = C55545y.this.m173243H(entry.getKey());
                if (iM173243H != -1 && C52605m.m165271a(C55545y.this.m173262a0(iM173243H), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C55545y.this.m173238C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM173241F;
            int iM173284f;
            Map<K, V> mapM173236A = C55545y.this.m173236A();
            if (mapM173236A != null) {
                return mapM173236A.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C55545y.this.m173249N() || (iM173284f = C55548z.m173284f(entry.getKey(), entry.getValue(), (iM173241F = C55545y.this.m173241F()), C55545y.this.m173253R(), C55545y.this.m173251P(), C55545y.this.m173252Q(), C55545y.this.m173254S())) == -1) {
                return false;
            }
            C55545y.this.m173248M(iM173284f, iM173241F);
            C55545y.m173226e(C55545y.this);
            C55545y.this.m173242G();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C55545y.this.size();
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$f */
    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C55545y.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C55545y.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C55545y.this.m173247L();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map<K, V> mapM173236A = C55545y.this.m173236A();
            return mapM173236A != null ? mapM173236A.keySet().remove(obj) : C55545y.this.m173250O(obj) != C55545y.f219910m;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C55545y.this.size();
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$g */
    public final class g extends AbstractC55485e<K, V> {

        /* renamed from: d */
        public final K f219929d;

        /* renamed from: e */
        public int f219930e;

        public g(int i14) {
            this.f219929d = (K) C55545y.this.m173246K(i14);
            this.f219930e = i14;
        }

        /* renamed from: a */
        public final void m173276a() {
            int i14 = this.f219930e;
            if (i14 == -1 || i14 >= C55545y.this.size() || !C52605m.m165271a(this.f219929d, C55545y.this.m173246K(this.f219930e))) {
                this.f219930e = C55545y.this.m173243H(this.f219929d);
            }
        }

        @Override // nm3.AbstractC55485e, java.util.Map.Entry
        public K getKey() {
            return this.f219929d;
        }

        @Override // nm3.AbstractC55485e, java.util.Map.Entry
        public V getValue() {
            Map<K, V> mapM173236A = C55545y.this.m173236A();
            if (mapM173236A != null) {
                return (V) C55490f1.m172838a(mapM173236A.get(this.f219929d));
            }
            m173276a();
            int i14 = this.f219930e;
            return i14 == -1 ? (V) C55490f1.m172839b() : (V) C55545y.this.m173262a0(i14);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            Map<K, V> mapM173236A = C55545y.this.m173236A();
            if (mapM173236A != null) {
                return (V) C55490f1.m172838a(mapM173236A.put(this.f219929d, v14));
            }
            m173276a();
            int i14 = this.f219930e;
            if (i14 == -1) {
                C55545y.this.put(this.f219929d, v14);
                return (V) C55490f1.m172839b();
            }
            V v15 = (V) C55545y.this.m173262a0(i14);
            C55545y.this.m173261Z(this.f219930e, v14);
            return v15;
        }
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$h */
    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C55545y.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C55545y.this.m173263b0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C55545y.this.size();
        }
    }

    public C55545y(int i14) {
        m173244I(i14);
    }

    /* renamed from: e */
    public static /* synthetic */ int m173226e(C55545y c55545y) {
        int i14 = c55545y.f219916i;
        c55545y.f219916i = i14 - 1;
        return i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i14 = objectInputStream.readInt();
        if (i14 < 0) {
            throw new InvalidObjectException("Invalid size: " + i14);
        }
        m173244I(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itM173238C = m173238C();
        while (itM173238C.hasNext()) {
            Map.Entry<K, V> next = itM173238C.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    /* renamed from: z */
    public static <K, V> C55545y<K, V> m173235z(int i14) {
        return new C55545y<>(i14);
    }

    /* renamed from: A */
    public Map<K, V> m173236A() {
        Object obj = this.f219911d;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* renamed from: B */
    public final int m173237B(int i14) {
        return m173251P()[i14];
    }

    /* renamed from: C */
    public Iterator<Map.Entry<K, V>> m173238C() {
        Map<K, V> mapM173236A = m173236A();
        return mapM173236A != null ? mapM173236A.entrySet().iterator() : new b();
    }

    /* renamed from: D */
    public int m173239D() {
        return isEmpty() ? -1 : 0;
    }

    /* renamed from: E */
    public int m173240E(int i14) {
        int i15 = i14 + 1;
        if (i15 < this.f219916i) {
            return i15;
        }
        return -1;
    }

    /* renamed from: F */
    public final int m173241F() {
        return (1 << (this.f219915h & 31)) - 1;
    }

    /* renamed from: G */
    public void m173242G() {
        this.f219915h += 32;
    }

    /* renamed from: H */
    public final int m173243H(Object obj) {
        if (m173249N()) {
            return -1;
        }
        int iM172855c = C55498i0.m172855c(obj);
        int iM173241F = m173241F();
        int iM173286h = C55548z.m173286h(m173253R(), iM172855c & iM173241F);
        if (iM173286h == 0) {
            return -1;
        }
        int iM173280b = C55548z.m173280b(iM172855c, iM173241F);
        do {
            int i14 = iM173286h - 1;
            int iM173237B = m173237B(i14);
            if (C55548z.m173280b(iM173237B, iM173241F) == iM173280b && C52605m.m165271a(obj, m173246K(i14))) {
                return i14;
            }
            iM173286h = C55548z.m173281c(iM173237B, iM173241F);
        } while (iM173286h != 0);
        return -1;
    }

    /* renamed from: I */
    public void m173244I(int i14) {
        C52609q.m165284e(i14 >= 0, "Expected size must be >= 0");
        this.f219915h = C62655e.m194981e(i14, 1, 1073741823);
    }

    /* renamed from: J */
    public void m173245J(int i14, K k14, V v14, int i15, int i16) {
        m173258W(i14, C55548z.m173282d(i15, 0, i16));
        m173260Y(i14, k14);
        m173261Z(i14, v14);
    }

    /* renamed from: K */
    public final K m173246K(int i14) {
        return (K) m173252Q()[i14];
    }

    /* renamed from: L */
    public Iterator<K> m173247L() {
        Map<K, V> mapM173236A = m173236A();
        return mapM173236A != null ? mapM173236A.keySet().iterator() : new a();
    }

    /* renamed from: M */
    public void m173248M(int i14, int i15) {
        Object objM173253R = m173253R();
        int[] iArrM173251P = m173251P();
        Object[] objArrM173252Q = m173252Q();
        Object[] objArrM173254S = m173254S();
        int size = size();
        int i16 = size - 1;
        if (i14 >= i16) {
            objArrM173252Q[i14] = null;
            objArrM173254S[i14] = null;
            iArrM173251P[i14] = 0;
            return;
        }
        Object obj = objArrM173252Q[i16];
        objArrM173252Q[i14] = obj;
        objArrM173254S[i14] = objArrM173254S[i16];
        objArrM173252Q[i16] = null;
        objArrM173254S[i16] = null;
        iArrM173251P[i14] = iArrM173251P[i16];
        iArrM173251P[i16] = 0;
        int iM172855c = C55498i0.m172855c(obj) & i15;
        int iM173286h = C55548z.m173286h(objM173253R, iM172855c);
        if (iM173286h == size) {
            C55548z.m173287i(objM173253R, iM172855c, i14 + 1);
            return;
        }
        while (true) {
            int i17 = iM173286h - 1;
            int i18 = iArrM173251P[i17];
            int iM173281c = C55548z.m173281c(i18, i15);
            if (iM173281c == size) {
                iArrM173251P[i17] = C55548z.m173282d(i18, i14 + 1, i15);
                return;
            }
            iM173286h = iM173281c;
        }
    }

    /* renamed from: N */
    public boolean m173249N() {
        return this.f219911d == null;
    }

    /* renamed from: O */
    public final Object m173250O(Object obj) {
        if (m173249N()) {
            return f219910m;
        }
        int iM173241F = m173241F();
        int iM173284f = C55548z.m173284f(obj, null, iM173241F, m173253R(), m173251P(), m173252Q(), null);
        if (iM173284f == -1) {
            return f219910m;
        }
        V vM173262a0 = m173262a0(iM173284f);
        m173248M(iM173284f, iM173241F);
        this.f219916i--;
        m173242G();
        return vM173262a0;
    }

    /* renamed from: P */
    public final int[] m173251P() {
        int[] iArr = this.f219912e;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* renamed from: Q */
    public final Object[] m173252Q() {
        Object[] objArr = this.f219913f;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* renamed from: R */
    public final Object m173253R() {
        Object obj = this.f219911d;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* renamed from: S */
    public final Object[] m173254S() {
        Object[] objArr = this.f219914g;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* renamed from: T */
    public void m173255T(int i14) {
        this.f219912e = Arrays.copyOf(m173251P(), i14);
        this.f219913f = Arrays.copyOf(m173252Q(), i14);
        this.f219914g = Arrays.copyOf(m173254S(), i14);
    }

    /* renamed from: U */
    public final void m173256U(int i14) {
        int iMin;
        int length = m173251P().length;
        if (i14 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        m173255T(iMin);
    }

    /* renamed from: V */
    public final int m173257V(int i14, int i15, int i16, int i17) {
        Object objM173279a = C55548z.m173279a(i15);
        int i18 = i15 - 1;
        if (i17 != 0) {
            C55548z.m173287i(objM173279a, i16 & i18, i17 + 1);
        }
        Object objM173253R = m173253R();
        int[] iArrM173251P = m173251P();
        for (int i19 = 0; i19 <= i14; i19++) {
            int iM173286h = C55548z.m173286h(objM173253R, i19);
            while (iM173286h != 0) {
                int i24 = iM173286h - 1;
                int i25 = iArrM173251P[i24];
                int iM173280b = C55548z.m173280b(i25, i14) | i19;
                int i26 = iM173280b & i18;
                int iM173286h2 = C55548z.m173286h(objM173279a, i26);
                C55548z.m173287i(objM173279a, i26, iM173286h);
                iArrM173251P[i24] = C55548z.m173282d(iM173280b, iM173286h2, i18);
                iM173286h = C55548z.m173281c(i25, i14);
            }
        }
        this.f219911d = objM173279a;
        m173259X(i18);
        return i18;
    }

    /* renamed from: W */
    public final void m173258W(int i14, int i15) {
        m173251P()[i14] = i15;
    }

    /* renamed from: X */
    public final void m173259X(int i14) {
        this.f219915h = C55548z.m173282d(this.f219915h, 32 - Integer.numberOfLeadingZeros(i14), 31);
    }

    /* renamed from: Y */
    public final void m173260Y(int i14, K k14) {
        m173252Q()[i14] = k14;
    }

    /* renamed from: Z */
    public final void m173261Z(int i14, V v14) {
        m173254S()[i14] = v14;
    }

    /* renamed from: a0 */
    public final V m173262a0(int i14) {
        return (V) m173254S()[i14];
    }

    /* renamed from: b0 */
    public Iterator<V> m173263b0() {
        Map<K, V> mapM173236A = m173236A();
        return mapM173236A != null ? mapM173236A.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m173249N()) {
            return;
        }
        m173242G();
        Map<K, V> mapM173236A = m173236A();
        if (mapM173236A != null) {
            this.f219915h = C62655e.m194981e(size(), 3, 1073741823);
            mapM173236A.clear();
            this.f219911d = null;
            this.f219916i = 0;
            return;
        }
        Arrays.fill(m173252Q(), 0, this.f219916i, (Object) null);
        Arrays.fill(m173254S(), 0, this.f219916i, (Object) null);
        C55548z.m173285g(m173253R());
        Arrays.fill(m173251P(), 0, this.f219916i, 0);
        this.f219916i = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapM173236A = m173236A();
        return mapM173236A != null ? mapM173236A.containsKey(obj) : m173243H(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapM173236A = m173236A();
        if (mapM173236A != null) {
            return mapM173236A.containsValue(obj);
        }
        for (int i14 = 0; i14 < this.f219916i; i14++) {
            if (C52605m.m165271a(obj, m173262a0(i14))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f219918k;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setM173268v = m173268v();
        this.f219918k = setM173268v;
        return setM173268v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapM173236A = m173236A();
        if (mapM173236A != null) {
            return mapM173236A.get(obj);
        }
        int iM173243H = m173243H(obj);
        if (iM173243H == -1) {
            return null;
        }
        m173264r(iM173243H);
        return m173262a0(iM173243H);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f219917j;
        if (set != null) {
            return set;
        }
        Set<K> setM173270x = m173270x();
        this.f219917j = setM173270x;
        return setM173270x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k14, V v14) {
        if (m173249N()) {
            m173266t();
        }
        Map<K, V> mapM173236A = m173236A();
        if (mapM173236A != null) {
            return mapM173236A.put(k14, v14);
        }
        int[] iArrM173251P = m173251P();
        Object[] objArrM173252Q = m173252Q();
        Object[] objArrM173254S = m173254S();
        int i14 = this.f219916i;
        int i15 = i14 + 1;
        int iM172855c = C55498i0.m172855c(k14);
        int iM173241F = m173241F();
        int i16 = iM172855c & iM173241F;
        int iM173286h = C55548z.m173286h(m173253R(), i16);
        if (iM173286h != 0) {
            int iM173280b = C55548z.m173280b(iM172855c, iM173241F);
            int i17 = 0;
            while (true) {
                int i18 = iM173286h - 1;
                int i19 = iArrM173251P[i18];
                if (C55548z.m173280b(i19, iM173241F) == iM173280b && C52605m.m165271a(k14, objArrM173252Q[i18])) {
                    V v15 = (V) objArrM173254S[i18];
                    objArrM173254S[i18] = v14;
                    m173264r(i18);
                    return v15;
                }
                int iM173281c = C55548z.m173281c(i19, iM173241F);
                i17++;
                if (iM173281c != 0) {
                    iM173286h = iM173281c;
                } else {
                    if (i17 >= 9) {
                        return m173267u().put(k14, v14);
                    }
                    if (i15 > iM173241F) {
                        iM173241F = m173257V(iM173241F, C55548z.m173283e(iM173241F), iM172855c, i14);
                    } else {
                        iArrM173251P[i18] = C55548z.m173282d(i19, i15, iM173241F);
                    }
                }
            }
        } else if (i15 > iM173241F) {
            iM173241F = m173257V(iM173241F, C55548z.m173283e(iM173241F), iM172855c, i14);
        } else {
            C55548z.m173287i(m173253R(), i16, i15);
        }
        int i24 = iM173241F;
        m173256U(i15);
        m173245J(i14, k14, v14, iM172855c, i24);
        this.f219916i = i15;
        m173242G();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapM173236A = m173236A();
        if (mapM173236A != null) {
            return mapM173236A.remove(obj);
        }
        V v14 = (V) m173250O(obj);
        if (v14 == f219910m) {
            return null;
        }
        return v14;
    }

    /* renamed from: s */
    public int m173265s(int i14, int i15) {
        return i14 - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapM173236A = m173236A();
        return mapM173236A != null ? mapM173236A.size() : this.f219916i;
    }

    /* renamed from: t */
    public int m173266t() {
        C52609q.m165303x(m173249N(), "Arrays already allocated");
        int i14 = this.f219915h;
        int iM173288j = C55548z.m173288j(i14);
        this.f219911d = C55548z.m173279a(iM173288j);
        m173259X(iM173288j - 1);
        this.f219912e = new int[i14];
        this.f219913f = new Object[i14];
        this.f219914g = new Object[i14];
        return i14;
    }

    /* renamed from: u */
    public Map<K, V> m173267u() {
        Map<K, V> mapM173269w = m173269w(m173241F() + 1);
        int iM173239D = m173239D();
        while (iM173239D >= 0) {
            mapM173269w.put(m173246K(iM173239D), m173262a0(iM173239D));
            iM173239D = m173240E(iM173239D);
        }
        this.f219911d = mapM173269w;
        this.f219912e = null;
        this.f219913f = null;
        this.f219914g = null;
        m173242G();
        return mapM173269w;
    }

    /* renamed from: v */
    public Set<Map.Entry<K, V>> m173268v() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f219919l;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionM173271y = m173271y();
        this.f219919l = collectionM173271y;
        return collectionM173271y;
    }

    /* renamed from: w */
    public Map<K, V> m173269w(int i14) {
        return new LinkedHashMap(i14, 1.0f);
    }

    /* renamed from: x */
    public Set<K> m173270x() {
        return new f();
    }

    /* renamed from: y */
    public Collection<V> m173271y() {
        return new h();
    }

    /* compiled from: CompactHashMap.java */
    /* renamed from: nm3.y$e */
    public abstract class e<T> implements Iterator<T> {

        /* renamed from: d */
        public int f219924d;

        /* renamed from: e */
        public int f219925e;

        /* renamed from: f */
        public int f219926f;

        public e() {
            this.f219924d = C55545y.this.f219915h;
            this.f219925e = C55545y.this.m173239D();
            this.f219926f = -1;
        }

        /* renamed from: a */
        public final void m173274a() {
            if (C55545y.this.f219915h != this.f219924d) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: c */
        public abstract T mo173272c(int i14);

        /* renamed from: d */
        public void m173275d() {
            this.f219924d += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f219925e >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m173274a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i14 = this.f219925e;
            this.f219926f = i14;
            T tMo173272c = mo173272c(i14);
            this.f219925e = C55545y.this.m173240E(this.f219925e);
            return tMo173272c;
        }

        @Override // java.util.Iterator
        public void remove() {
            m173274a();
            C55539w.m173098c(this.f219926f >= 0);
            m173275d();
            C55545y c55545y = C55545y.this;
            c55545y.remove(c55545y.m173246K(this.f219926f));
            this.f219925e = C55545y.this.m173265s(this.f219925e, this.f219926f);
            this.f219926f = -1;
        }

        public /* synthetic */ e(C55545y c55545y, a aVar) {
            this();
        }
    }

    /* renamed from: r */
    public void m173264r(int i14) {
    }
}
