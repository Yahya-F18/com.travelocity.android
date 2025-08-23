package nm3;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import mm3.C52609q;
import nm3.AbstractC55510m0;

/* compiled from: RegularImmutableMap.java */
/* renamed from: nm3.o1 */
/* loaded from: classes10.dex */
public final class C55517o1<K, V> extends AbstractC55510m0<K, V> {

    /* renamed from: k */
    public static final AbstractC55510m0<Object, Object> f219771k = new C55517o1(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* renamed from: h */
    public final transient Object f219772h;

    /* renamed from: i */
    public final transient Object[] f219773i;

    /* renamed from: j */
    public final transient int f219774j;

    /* compiled from: RegularImmutableMap.java */
    /* renamed from: nm3.o1$a */
    public static class a<K, V> extends AbstractC55519p0<Map.Entry<K, V>> {

        /* renamed from: f */
        public final transient AbstractC55510m0<K, V> f219775f;

        /* renamed from: g */
        public final transient Object[] f219776g;

        /* renamed from: h */
        public final transient int f219777h;

        /* renamed from: i */
        public final transient int f219778i;

        /* compiled from: RegularImmutableMap.java */
        /* renamed from: nm3.o1$a$a, reason: collision with other inner class name */
        public class C90001a extends AbstractC55507l0<Map.Entry<K, V>> {
            public C90001a() {
            }

            @Override // java.util.List
            /* renamed from: M, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i14) {
                C52609q.m165294o(i14, a.this.f219778i);
                int i15 = i14 * 2;
                Object obj = a.this.f219776g[a.this.f219777h + i15];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f219776g[i15 + (a.this.f219777h ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // nm3.AbstractC55501j0
            /* renamed from: n */
            public boolean mo172861n() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f219778i;
            }

            @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0
            public Object writeReplace() {
                return super.writeReplace();
            }
        }

        public a(AbstractC55510m0<K, V> abstractC55510m0, Object[] objArr, int i14, int i15) {
            this.f219775f = abstractC55510m0;
            this.f219776g = objArr;
            this.f219777h = i14;
            this.f219778i = i15;
        }

        @Override // nm3.AbstractC55519p0
        /* renamed from: A */
        public AbstractC55507l0<Map.Entry<K, V>> mo172967A() {
            return new C90001a();
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f219775f.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: i */
        public int mo172857i(Object[] objArr, int i14) {
            return mo172856b().mo172857i(objArr, i14);
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: n */
        public boolean mo172861n() {
            return true;
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: o */
        public AbstractC55477b2<Map.Entry<K, V>> iterator() {
            return mo172856b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f219778i;
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* renamed from: nm3.o1$b */
    public static final class b<K> extends AbstractC55519p0<K> {

        /* renamed from: f */
        public final transient AbstractC55510m0<K, ?> f219780f;

        /* renamed from: g */
        public final transient AbstractC55507l0<K> f219781g;

        public b(AbstractC55510m0<K, ?> abstractC55510m0, AbstractC55507l0<K> abstractC55507l0) {
            this.f219780f = abstractC55510m0;
            this.f219781g = abstractC55507l0;
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
        /* renamed from: b */
        public AbstractC55507l0<K> mo172856b() {
            return this.f219781g;
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f219780f.get(obj) != null;
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: i */
        public int mo172857i(Object[] objArr, int i14) {
            return mo172856b().mo172857i(objArr, i14);
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: n */
        public boolean mo172861n() {
            return true;
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: o */
        public AbstractC55477b2<K> iterator() {
            return mo172856b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f219780f.size();
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* renamed from: nm3.o1$c */
    public static final class c extends AbstractC55507l0<Object> {

        /* renamed from: f */
        public final transient Object[] f219782f;

        /* renamed from: g */
        public final transient int f219783g;

        /* renamed from: h */
        public final transient int f219784h;

        public c(Object[] objArr, int i14, int i15) {
            this.f219782f = objArr;
            this.f219783g = i14;
            this.f219784h = i15;
        }

        @Override // java.util.List
        public Object get(int i14) {
            C52609q.m165294o(i14, this.f219784h);
            Object obj = this.f219782f[(i14 * 2) + this.f219783g];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: n */
        public boolean mo172861n() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f219784h;
        }

        @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public C55517o1(Object obj, Object[] objArr, int i14) {
        this.f219772h = obj;
        this.f219773i = objArr;
        this.f219774j = i14;
    }

    /* renamed from: v */
    public static <K, V> C55517o1<K, V> m172960v(int i14, Object[] objArr) {
        return m172961w(i14, objArr, null);
    }

    /* renamed from: w */
    public static <K, V> C55517o1<K, V> m172961w(int i14, Object[] objArr, AbstractC55510m0.a<K, V> aVar) {
        if (i14 == 0) {
            return (C55517o1) f219771k;
        }
        if (i14 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            C55539w.m173096a(obj, obj2);
            return new C55517o1<>(null, objArr, 1);
        }
        C52609q.m165299t(i14, objArr.length >> 1);
        Object objM172962x = m172962x(objArr, i14, AbstractC55519p0.m172981u(i14), 0);
        if (objM172962x instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM172962x;
            AbstractC55510m0.a.C90000a c90000a = (AbstractC55510m0.a.C90000a) objArr2[2];
            if (aVar == null) {
                throw c90000a.m172940a();
            }
            aVar.f219740e = c90000a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM172962x = obj3;
            i14 = iIntValue;
        }
        return new C55517o1<>(objM172962x, objArr, i14);
    }

    /* renamed from: x */
    public static Object m172962x(Object[] objArr, int i14, int i15, int i16) {
        int i17;
        AbstractC55510m0.a.C90000a c90000a = null;
        int i18 = 1;
        if (i14 == 1) {
            Object obj = objArr[i16];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i16 ^ 1];
            Objects.requireNonNull(obj2);
            C55539w.m173096a(obj, obj2);
            return null;
        }
        int i19 = i15 - 1;
        if (i15 <= 128) {
            byte[] bArr = new byte[i15];
            Arrays.fill(bArr, (byte) -1);
            int i24 = 0;
            for (int i25 = 0; i25 < i14; i25++) {
                int i26 = (i25 * 2) + i16;
                int i27 = (i24 * 2) + i16;
                Object obj3 = objArr[i26];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i26 ^ 1];
                Objects.requireNonNull(obj4);
                C55539w.m173096a(obj3, obj4);
                int iM172854b = C55498i0.m172854b(obj3.hashCode());
                while (true) {
                    int i28 = iM172854b & i19;
                    int i29 = bArr[i28] & 255;
                    if (i29 == 255) {
                        bArr[i28] = (byte) i27;
                        if (i24 < i25) {
                            objArr[i27] = obj3;
                            objArr[i27 ^ 1] = obj4;
                        }
                        i24++;
                    } else {
                        if (obj3.equals(objArr[i29])) {
                            int i34 = i29 ^ 1;
                            Object obj5 = objArr[i34];
                            Objects.requireNonNull(obj5);
                            c90000a = new AbstractC55510m0.a.C90000a(obj3, obj4, obj5);
                            objArr[i34] = obj4;
                            break;
                        }
                        iM172854b = i28 + 1;
                    }
                }
            }
            return i24 == i14 ? bArr : new Object[]{bArr, Integer.valueOf(i24), c90000a};
        }
        if (i15 <= 32768) {
            short[] sArr = new short[i15];
            Arrays.fill(sArr, (short) -1);
            int i35 = 0;
            for (int i36 = 0; i36 < i14; i36++) {
                int i37 = (i36 * 2) + i16;
                int i38 = (i35 * 2) + i16;
                Object obj6 = objArr[i37];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i37 ^ 1];
                Objects.requireNonNull(obj7);
                C55539w.m173096a(obj6, obj7);
                int iM172854b2 = C55498i0.m172854b(obj6.hashCode());
                while (true) {
                    int i39 = iM172854b2 & i19;
                    int i44 = sArr[i39] & 65535;
                    if (i44 == 65535) {
                        sArr[i39] = (short) i38;
                        if (i35 < i36) {
                            objArr[i38] = obj6;
                            objArr[i38 ^ 1] = obj7;
                        }
                        i35++;
                    } else {
                        if (obj6.equals(objArr[i44])) {
                            int i45 = i44 ^ 1;
                            Object obj8 = objArr[i45];
                            Objects.requireNonNull(obj8);
                            c90000a = new AbstractC55510m0.a.C90000a(obj6, obj7, obj8);
                            objArr[i45] = obj7;
                            break;
                        }
                        iM172854b2 = i39 + 1;
                    }
                }
            }
            return i35 == i14 ? sArr : new Object[]{sArr, Integer.valueOf(i35), c90000a};
        }
        int[] iArr = new int[i15];
        Arrays.fill(iArr, -1);
        int i46 = 0;
        int i47 = 0;
        while (i46 < i14) {
            int i48 = (i46 * 2) + i16;
            int i49 = (i47 * 2) + i16;
            Object obj9 = objArr[i48];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i48 ^ i18];
            Objects.requireNonNull(obj10);
            C55539w.m173096a(obj9, obj10);
            int iM172854b3 = C55498i0.m172854b(obj9.hashCode());
            while (true) {
                int i54 = iM172854b3 & i19;
                int i55 = iArr[i54];
                if (i55 == -1) {
                    iArr[i54] = i49;
                    if (i47 < i46) {
                        objArr[i49] = obj9;
                        objArr[i49 ^ 1] = obj10;
                    }
                    i47++;
                    i17 = i18;
                } else {
                    i17 = i18;
                    if (obj9.equals(objArr[i55])) {
                        int i56 = i55 ^ 1;
                        Object obj11 = objArr[i56];
                        Objects.requireNonNull(obj11);
                        c90000a = new AbstractC55510m0.a.C90000a(obj9, obj10, obj11);
                        objArr[i56] = obj10;
                        break;
                    }
                    iM172854b3 = i54 + 1;
                    i18 = i17;
                }
            }
            i46++;
            i18 = i17;
        }
        int i57 = i18;
        if (i47 == i14) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i57] = Integer.valueOf(i47);
        objArr2[2] = c90000a;
        return objArr2;
    }

    /* renamed from: y */
    public static Object m172963y(Object obj, Object[] objArr, int i14, int i15, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i14 == 1) {
            Object obj3 = objArr[i15];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i15 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM172854b = C55498i0.m172854b(obj2.hashCode());
            while (true) {
                int i16 = iM172854b & length;
                int i17 = bArr[i16] & 255;
                if (i17 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iM172854b = i16 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM172854b2 = C55498i0.m172854b(obj2.hashCode());
            while (true) {
                int i18 = iM172854b2 & length2;
                int i19 = sArr[i18] & 65535;
                if (i19 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i19])) {
                    return objArr[i19 ^ 1];
                }
                iM172854b2 = i18 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM172854b3 = C55498i0.m172854b(obj2.hashCode());
            while (true) {
                int i24 = iM172854b3 & length3;
                int i25 = iArr[i24];
                if (i25 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i25])) {
                    return objArr[i25 ^ 1];
                }
                iM172854b3 = i24 + 1;
            }
        }
    }

    @Override // nm3.AbstractC55510m0
    /* renamed from: e */
    public AbstractC55519p0<Map.Entry<K, V>> mo172924e() {
        return new a(this, this.f219773i, 0, this.f219774j);
    }

    @Override // nm3.AbstractC55510m0
    /* renamed from: f */
    public AbstractC55519p0<K> mo172925f() {
        return new b(this, new c(this.f219773i, 0, this.f219774j));
    }

    @Override // nm3.AbstractC55510m0
    /* renamed from: g */
    public AbstractC55501j0<V> mo172926g() {
        return new c(this.f219773i, 1, this.f219774j);
    }

    @Override // nm3.AbstractC55510m0, java.util.Map
    public V get(Object obj) {
        V v14 = (V) m172963y(this.f219772h, this.f219773i, this.f219774j, 0, obj);
        if (v14 == null) {
            return null;
        }
        return v14;
    }

    @Override // nm3.AbstractC55510m0
    /* renamed from: j */
    public boolean mo172928j() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f219774j;
    }

    @Override // nm3.AbstractC55510m0
    public Object writeReplace() {
        return super.writeReplace();
    }
}
