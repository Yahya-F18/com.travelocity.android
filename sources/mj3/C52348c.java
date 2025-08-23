package mj3;

import ak3.AbstractC1272q;
import ak3.C1268m;
import ij3.AbstractC34822k;
import ij3.C34834w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kj3.AbstractC40607m;
import lj3.AbstractC44148u;

/* compiled from: BeanPropertyMap.java */
/* renamed from: mj3.c */
/* loaded from: classes10.dex */
public class C52348c implements Iterable<AbstractC44148u>, Serializable {
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final boolean f209645d;

    /* renamed from: e */
    public int f209646e;

    /* renamed from: f */
    public int f209647f;

    /* renamed from: g */
    public int f209648g;

    /* renamed from: h */
    public Object[] f209649h;

    /* renamed from: i */
    public final AbstractC44148u[] f209650i;

    /* renamed from: j */
    public final Map<String, List<C34834w>> f209651j;

    /* renamed from: k */
    public final Map<String, String> f209652k;

    /* renamed from: l */
    public final Locale f209653l;

    public C52348c(boolean z14, Collection<AbstractC44148u> collection, Map<String, List<C34834w>> map, Locale locale) {
        this.f209645d = z14;
        this.f209650i = (AbstractC44148u[]) collection.toArray(new AbstractC44148u[collection.size()]);
        this.f209651j = map;
        this.f209653l = locale;
        this.f209652k = m164625b(map, z14, locale);
        m164637y(collection);
    }

    /* renamed from: s */
    public static C52348c m164616s(AbstractC40607m<?> abstractC40607m, Collection<AbstractC44148u> collection, Map<String, List<C34834w>> map, boolean z14) {
        return new C52348c(z14, collection, map, abstractC40607m.m122012w());
    }

    /* renamed from: u */
    public static final int m164617u(int i14) {
        if (i14 <= 5) {
            return 8;
        }
        if (i14 <= 12) {
            return 16;
        }
        int i15 = 32;
        while (i15 < i14 + (i14 >> 2)) {
            i15 += i15;
        }
        return i15;
    }

    /* renamed from: A */
    public boolean m164618A() {
        return this.f209645d;
    }

    /* renamed from: B */
    public void m164619B(AbstractC44148u abstractC44148u) {
        ArrayList arrayList = new ArrayList(this.f209647f);
        String strM164636w = m164636w(abstractC44148u);
        int length = this.f209649h.length;
        boolean zEquals = false;
        for (int i14 = 1; i14 < length; i14 += 2) {
            Object[] objArr = this.f209649h;
            AbstractC44148u abstractC44148u2 = (AbstractC44148u) objArr[i14];
            if (abstractC44148u2 != null) {
                if (zEquals || !(zEquals = strM164636w.equals(objArr[i14 - 1]))) {
                    arrayList.add(abstractC44148u2);
                } else {
                    this.f209650i[m164628l(abstractC44148u2)] = null;
                }
            }
        }
        if (zEquals) {
            m164637y(arrayList);
            return;
        }
        throw new NoSuchElementException("No entry '" + abstractC44148u.getName() + "' found, can't remove");
    }

    /* renamed from: C */
    public C52348c m164620C(AbstractC1272q abstractC1272q) {
        if (abstractC1272q == null || abstractC1272q == AbstractC1272q.f6443d) {
            return this;
        }
        int length = this.f209650i.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i14 = 0; i14 < length; i14++) {
            AbstractC44148u abstractC44148u = this.f209650i[i14];
            if (abstractC44148u == null) {
                arrayList.add(abstractC44148u);
            } else {
                arrayList.add(m164632p(abstractC44148u, abstractC1272q));
            }
        }
        return new C52348c(this.f209645d, arrayList, this.f209651j, this.f209653l);
    }

    /* renamed from: D */
    public void m164621D(AbstractC44148u abstractC44148u, AbstractC44148u abstractC44148u2) {
        int length = this.f209649h.length;
        for (int i14 = 1; i14 < length; i14 += 2) {
            Object[] objArr = this.f209649h;
            if (objArr[i14] == abstractC44148u) {
                objArr[i14] = abstractC44148u2;
                this.f209650i[m164628l(abstractC44148u)] = abstractC44148u2;
                return;
            }
        }
        throw new NoSuchElementException("No entry '" + abstractC44148u.getName() + "' found, can't replace");
    }

    /* renamed from: E */
    public C52348c m164622E(boolean z14) {
        return this.f209645d == z14 ? this : new C52348c(this, z14);
    }

    /* renamed from: F */
    public C52348c m164623F(AbstractC44148u abstractC44148u) {
        String strM164636w = m164636w(abstractC44148u);
        int length = this.f209649h.length;
        for (int i14 = 1; i14 < length; i14 += 2) {
            AbstractC44148u abstractC44148u2 = (AbstractC44148u) this.f209649h[i14];
            if (abstractC44148u2 != null && abstractC44148u2.getName().equals(strM164636w)) {
                return new C52348c(this, abstractC44148u, i14, m164628l(abstractC44148u2));
            }
        }
        return new C52348c(this, abstractC44148u, strM164636w, m164630n(strM164636w));
    }

    /* renamed from: G */
    public C52348c m164624G(Collection<String> collection, Collection<String> collection2) {
        if ((collection == null || collection.isEmpty()) && collection2 == null) {
            return this;
        }
        int length = this.f209650i.length;
        ArrayList arrayList = new ArrayList(length);
        for (int i14 = 0; i14 < length; i14++) {
            AbstractC44148u abstractC44148u = this.f209650i[i14];
            if (abstractC44148u != null && !C1268m.m3962c(abstractC44148u.getName(), collection, collection2)) {
                arrayList.add(abstractC44148u);
            }
        }
        return new C52348c(this.f209645d, arrayList, this.f209651j, this.f209653l);
    }

    /* renamed from: b */
    public final Map<String, String> m164625b(Map<String, List<C34834w>> map, boolean z14, Locale locale) {
        if (map == null || map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<C34834w>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (z14) {
                key = key.toLowerCase(locale);
            }
            Iterator<C34834w> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String strM104188c = it.next().m104188c();
                if (z14) {
                    strM104188c = strM104188c.toLowerCase(locale);
                }
                map2.put(strM104188c, key);
            }
        }
        return map2;
    }

    /* renamed from: i */
    public final AbstractC44148u m164626i(String str, int i14, Object obj) {
        if (obj == null) {
            return m164629m(this.f209652k.get(str));
        }
        int i15 = this.f209646e + 1;
        int i16 = ((i14 >> 1) + i15) << 1;
        Object obj2 = this.f209649h[i16];
        if (str.equals(obj2)) {
            return (AbstractC44148u) this.f209649h[i16 + 1];
        }
        if (obj2 != null) {
            int i17 = (i15 + (i15 >> 1)) << 1;
            int i18 = this.f209648g + i17;
            while (i17 < i18) {
                Object obj3 = this.f209649h[i17];
                if (obj3 == str || str.equals(obj3)) {
                    return (AbstractC44148u) this.f209649h[i17 + 1];
                }
                i17 += 2;
            }
        }
        return m164629m(this.f209652k.get(str));
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC44148u> iterator() {
        return m164631o().iterator();
    }

    /* renamed from: j */
    public final AbstractC44148u m164627j(String str, int i14, Object obj) {
        int i15 = this.f209646e + 1;
        int i16 = ((i14 >> 1) + i15) << 1;
        Object obj2 = this.f209649h[i16];
        if (str.equals(obj2)) {
            return (AbstractC44148u) this.f209649h[i16 + 1];
        }
        if (obj2 == null) {
            return null;
        }
        int i17 = (i15 + (i15 >> 1)) << 1;
        int i18 = this.f209648g + i17;
        while (i17 < i18) {
            Object obj3 = this.f209649h[i17];
            if (obj3 == str || str.equals(obj3)) {
                return (AbstractC44148u) this.f209649h[i17 + 1];
            }
            i17 += 2;
        }
        return null;
    }

    /* renamed from: l */
    public final int m164628l(AbstractC44148u abstractC44148u) {
        int length = this.f209650i.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (this.f209650i[i14] == abstractC44148u) {
                return i14;
            }
        }
        throw new IllegalStateException("Illegal state: property '" + abstractC44148u.getName() + "' missing from _propsInOrder");
    }

    /* renamed from: m */
    public final AbstractC44148u m164629m(String str) {
        if (str == null) {
            return null;
        }
        int iM164630n = m164630n(str);
        int i14 = iM164630n << 1;
        Object obj = this.f209649h[i14];
        if (str.equals(obj)) {
            return (AbstractC44148u) this.f209649h[i14 + 1];
        }
        if (obj == null) {
            return null;
        }
        return m164627j(str, iM164630n, obj);
    }

    /* renamed from: n */
    public final int m164630n(String str) {
        return this.f209646e & str.hashCode();
    }

    /* renamed from: o */
    public final List<AbstractC44148u> m164631o() {
        ArrayList arrayList = new ArrayList(this.f209647f);
        int length = this.f209649h.length;
        for (int i14 = 1; i14 < length; i14 += 2) {
            AbstractC44148u abstractC44148u = (AbstractC44148u) this.f209649h[i14];
            if (abstractC44148u != null) {
                arrayList.add(abstractC44148u);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public AbstractC44148u m164632p(AbstractC44148u abstractC44148u, AbstractC1272q abstractC1272q) {
        AbstractC34822k<Object> abstractC34822kUnwrappingDeserializer;
        if (abstractC44148u == null) {
            return abstractC44148u;
        }
        AbstractC44148u abstractC44148uM138935M = abstractC44148u.m138935M(abstractC1272q.mo3972c(abstractC44148u.getName()));
        AbstractC34822k<Object> abstractC34822kMo138946w = abstractC44148uM138935M.mo138946w();
        return (abstractC34822kMo138946w == null || (abstractC34822kUnwrappingDeserializer = abstractC34822kMo138946w.unwrappingDeserializer(abstractC1272q)) == abstractC34822kMo138946w) ? abstractC44148uM138935M : abstractC44148uM138935M.mo138866N(abstractC34822kUnwrappingDeserializer);
    }

    /* renamed from: q */
    public C52348c m164633q() {
        int length = this.f209649h.length;
        int i14 = 0;
        for (int i15 = 1; i15 < length; i15 += 2) {
            AbstractC44148u abstractC44148u = (AbstractC44148u) this.f209649h[i15];
            if (abstractC44148u != null) {
                abstractC44148u.mo138939h(i14);
                i14++;
            }
        }
        return this;
    }

    public int size() {
        return this.f209647f;
    }

    /* renamed from: t */
    public AbstractC44148u m164634t(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot pass null property name");
        }
        if (this.f209645d) {
            str = str.toLowerCase(this.f209653l);
        }
        int iHashCode = str.hashCode() & this.f209646e;
        int i14 = iHashCode << 1;
        Object obj = this.f209649h[i14];
        return (obj == str || str.equals(obj)) ? (AbstractC44148u) this.f209649h[i14 + 1] : m164626i(str, iHashCode, obj);
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Properties=[");
        Iterator<AbstractC44148u> it = iterator();
        int i14 = 0;
        while (it.hasNext()) {
            AbstractC44148u next = it.next();
            int i15 = i14 + 1;
            if (i14 > 0) {
                sb4.append(", ");
            }
            sb4.append(next.getName());
            sb4.append('(');
            sb4.append(next.getType());
            sb4.append(')');
            i14 = i15;
        }
        sb4.append(']');
        if (!this.f209651j.isEmpty()) {
            sb4.append("(aliases: ");
            sb4.append(this.f209651j);
            sb4.append(")");
        }
        return sb4.toString();
    }

    /* renamed from: v */
    public AbstractC44148u[] m164635v() {
        return this.f209650i;
    }

    /* renamed from: w */
    public final String m164636w(AbstractC44148u abstractC44148u) {
        return this.f209645d ? abstractC44148u.getName().toLowerCase(this.f209653l) : abstractC44148u.getName();
    }

    /* renamed from: y */
    public void m164637y(Collection<AbstractC44148u> collection) {
        int size = collection.size();
        this.f209647f = size;
        int iM164617u = m164617u(size);
        this.f209646e = iM164617u - 1;
        int i14 = (iM164617u >> 1) + iM164617u;
        Object[] objArrCopyOf = new Object[i14 * 2];
        int i15 = 0;
        for (AbstractC44148u abstractC44148u : collection) {
            if (abstractC44148u != null) {
                String strM164636w = m164636w(abstractC44148u);
                int iM164630n = m164630n(strM164636w);
                int i16 = iM164630n << 1;
                if (objArrCopyOf[i16] != null) {
                    i16 = ((iM164630n >> 1) + iM164617u) << 1;
                    if (objArrCopyOf[i16] != null) {
                        i16 = (i14 << 1) + i15;
                        i15 += 2;
                        if (i16 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i16] = strM164636w;
                objArrCopyOf[i16 + 1] = abstractC44148u;
            }
        }
        this.f209649h = objArrCopyOf;
        this.f209648g = i15;
    }

    public C52348c(C52348c c52348c, AbstractC44148u abstractC44148u, int i14, int i15) {
        this.f209645d = c52348c.f209645d;
        this.f209653l = c52348c.f209653l;
        this.f209646e = c52348c.f209646e;
        this.f209647f = c52348c.f209647f;
        this.f209648g = c52348c.f209648g;
        this.f209651j = c52348c.f209651j;
        this.f209652k = c52348c.f209652k;
        Object[] objArr = c52348c.f209649h;
        this.f209649h = Arrays.copyOf(objArr, objArr.length);
        AbstractC44148u[] abstractC44148uArr = c52348c.f209650i;
        AbstractC44148u[] abstractC44148uArr2 = (AbstractC44148u[]) Arrays.copyOf(abstractC44148uArr, abstractC44148uArr.length);
        this.f209650i = abstractC44148uArr2;
        this.f209649h[i14] = abstractC44148u;
        abstractC44148uArr2[i15] = abstractC44148u;
    }

    public C52348c(C52348c c52348c, AbstractC44148u abstractC44148u, String str, int i14) {
        this.f209645d = c52348c.f209645d;
        this.f209653l = c52348c.f209653l;
        this.f209646e = c52348c.f209646e;
        this.f209647f = c52348c.f209647f;
        this.f209648g = c52348c.f209648g;
        this.f209651j = c52348c.f209651j;
        this.f209652k = c52348c.f209652k;
        Object[] objArr = c52348c.f209649h;
        this.f209649h = Arrays.copyOf(objArr, objArr.length);
        AbstractC44148u[] abstractC44148uArr = c52348c.f209650i;
        int length = abstractC44148uArr.length;
        AbstractC44148u[] abstractC44148uArr2 = (AbstractC44148u[]) Arrays.copyOf(abstractC44148uArr, length + 1);
        this.f209650i = abstractC44148uArr2;
        abstractC44148uArr2[length] = abstractC44148u;
        int i15 = this.f209646e + 1;
        int i16 = i14 << 1;
        Object[] objArr2 = this.f209649h;
        if (objArr2[i16] != null) {
            i16 = ((i14 >> 1) + i15) << 1;
            if (objArr2[i16] != null) {
                int i17 = this.f209648g;
                i16 = ((i15 + (i15 >> 1)) << 1) + i17;
                this.f209648g = i17 + 2;
                if (i16 >= objArr2.length) {
                    this.f209649h = Arrays.copyOf(objArr2, objArr2.length + 4);
                }
            }
        }
        Object[] objArr3 = this.f209649h;
        objArr3[i16] = str;
        objArr3[i16 + 1] = abstractC44148u;
    }

    public C52348c(C52348c c52348c, boolean z14) {
        this.f209645d = z14;
        this.f209653l = c52348c.f209653l;
        this.f209651j = c52348c.f209651j;
        this.f209652k = c52348c.f209652k;
        AbstractC44148u[] abstractC44148uArr = c52348c.f209650i;
        AbstractC44148u[] abstractC44148uArr2 = (AbstractC44148u[]) Arrays.copyOf(abstractC44148uArr, abstractC44148uArr.length);
        this.f209650i = abstractC44148uArr2;
        m164637y(Arrays.asList(abstractC44148uArr2));
    }
}
