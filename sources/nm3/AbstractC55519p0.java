package nm3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import mm3.C52609q;
import nm3.AbstractC55501j0;

/* compiled from: ImmutableSet.java */
/* renamed from: nm3.p0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55519p0<E> extends AbstractC55501j0<E> implements Set<E> {
    private static final long serialVersionUID = 912559;

    /* renamed from: e */
    public transient AbstractC55507l0<E> f219785e;

    /* compiled from: ImmutableSet.java */
    /* renamed from: nm3.p0$a */
    public static class a<E> extends AbstractC55501j0.a<E> {

        /* renamed from: d */
        public Object[] f219786d;

        /* renamed from: e */
        public int f219787e;

        public a() {
            super(4);
        }

        @Override // nm3.AbstractC55501j0.b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> mo172869a(E e14) {
            C52609q.m165296q(e14);
            if (this.f219786d != null && AbstractC55519p0.m172981u(this.f219717b) <= this.f219786d.length) {
                m172989k(e14);
                return this;
            }
            this.f219786d = null;
            super.m172864d(e14);
            return this;
        }

        /* renamed from: i */
        public a<E> mo172987i(E... eArr) {
            if (this.f219786d == null) {
                super.m172865e(eArr);
                return this;
            }
            for (E e14 : eArr) {
                mo172869a(e14);
            }
            return this;
        }

        /* renamed from: j */
        public a<E> mo172988j(Iterable<? extends E> iterable) {
            C52609q.m165296q(iterable);
            if (this.f219786d == null) {
                super.mo172863b(iterable);
                return this;
            }
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                mo172869a(it.next());
            }
            return this;
        }

        /* renamed from: k */
        public final void m172989k(E e14) {
            Objects.requireNonNull(this.f219786d);
            int length = this.f219786d.length - 1;
            int iHashCode = e14.hashCode();
            int iM172854b = C55498i0.m172854b(iHashCode);
            while (true) {
                int i14 = iM172854b & length;
                Object[] objArr = this.f219786d;
                Object obj = objArr[i14];
                if (obj == null) {
                    objArr[i14] = e14;
                    this.f219787e += iHashCode;
                    super.m172864d(e14);
                    return;
                } else if (obj.equals(e14)) {
                    return;
                } else {
                    iM172854b = i14 + 1;
                }
            }
        }

        /* renamed from: l */
        public AbstractC55519p0<E> mo172990l() {
            AbstractC55519p0<E> abstractC55519p0M172982v;
            int i14 = this.f219717b;
            if (i14 == 0) {
                return AbstractC55519p0.m172969C();
            }
            if (i14 == 1) {
                Object obj = this.f219716a[0];
                Objects.requireNonNull(obj);
                return AbstractC55519p0.m172970D(obj);
            }
            if (this.f219786d == null || AbstractC55519p0.m172981u(i14) != this.f219786d.length) {
                abstractC55519p0M172982v = AbstractC55519p0.m172982v(this.f219717b, this.f219716a);
                this.f219717b = abstractC55519p0M172982v.size();
            } else {
                Object[] objArrCopyOf = AbstractC55519p0.m172976K(this.f219717b, this.f219716a.length) ? Arrays.copyOf(this.f219716a, this.f219717b) : this.f219716a;
                abstractC55519p0M172982v = new C55520p1<>(objArrCopyOf, this.f219787e, this.f219786d, r5.length - 1, this.f219717b);
            }
            this.f219718c = true;
            this.f219786d = null;
            return abstractC55519p0M172982v;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: m */
        public a<E> mo172991m(a<E> aVar) {
            if (this.f219786d == null) {
                m172866f(aVar.f219716a, aVar.f219717b);
                return this;
            }
            for (int i14 = 0; i14 < aVar.f219717b; i14++) {
                Object obj = aVar.f219716a[i14];
                Objects.requireNonNull(obj);
                mo172869a(obj);
            }
            return this;
        }

        public a(int i14, boolean z14) {
            super(i14);
            if (z14) {
                this.f219786d = new Object[AbstractC55519p0.m172981u(i14)];
            }
        }
    }

    /* compiled from: ImmutableSet.java */
    /* renamed from: nm3.p0$b */
    public static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Object[] f219788d;

        public b(Object[] objArr) {
            this.f219788d = objArr;
        }

        public Object readResolve() {
            return AbstractC55519p0.m172984y(this.f219788d);
        }
    }

    /* renamed from: C */
    public static <E> AbstractC55519p0<E> m172969C() {
        return C55520p1.f219790l;
    }

    /* renamed from: D */
    public static <E> AbstractC55519p0<E> m172970D(E e14) {
        return new C55541w1(e14);
    }

    /* renamed from: E */
    public static <E> AbstractC55519p0<E> m172971E(E e14, E e15) {
        return m172982v(2, e14, e15);
    }

    /* renamed from: F */
    public static <E> AbstractC55519p0<E> m172972F(E e14, E e15, E e16) {
        return m172982v(3, e14, e15, e16);
    }

    /* renamed from: G */
    public static <E> AbstractC55519p0<E> m172973G(E e14, E e15, E e16, E e17) {
        return m172982v(4, e14, e15, e16, e17);
    }

    /* renamed from: H */
    public static <E> AbstractC55519p0<E> m172974H(E e14, E e15, E e16, E e17, E e18) {
        return m172982v(5, e14, e15, e16, e17, e18);
    }

    @SafeVarargs
    /* renamed from: J */
    public static <E> AbstractC55519p0<E> m172975J(E e14, E e15, E e16, E e17, E e18, E e19, E... eArr) {
        C52609q.m165284e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e14;
        objArr[1] = e15;
        objArr[2] = e16;
        objArr[3] = e17;
        objArr[4] = e18;
        objArr[5] = e19;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return m172982v(length, objArr);
    }

    /* renamed from: K */
    public static boolean m172976K(int i14, int i15) {
        return i14 < (i15 >> 1) + (i15 >> 2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: s */
    public static <E> a<E> m172979s() {
        return new a<>();
    }

    /* renamed from: t */
    public static <E> a<E> m172980t(int i14) {
        C55539w.m173097b(i14, "expectedSize");
        return new a<>(i14, true);
    }

    /* renamed from: u */
    public static int m172981u(int i14) {
        int iMax = Math.max(i14, 2);
        if (iMax >= 751619276) {
            C52609q.m165284e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* renamed from: v */
    public static <E> AbstractC55519p0<E> m172982v(int i14, Object... objArr) {
        if (i14 == 0) {
            return m172969C();
        }
        if (i14 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m172970D(obj);
        }
        int iM172981u = m172981u(i14);
        Object[] objArr2 = new Object[iM172981u];
        int i15 = iM172981u - 1;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < i14; i18++) {
            Object objM172843a = C55493g1.m172843a(objArr[i18], i18);
            int iHashCode = objM172843a.hashCode();
            int iM172854b = C55498i0.m172854b(iHashCode);
            while (true) {
                int i19 = iM172854b & i15;
                Object obj2 = objArr2[i19];
                if (obj2 == null) {
                    objArr[i17] = objM172843a;
                    objArr2[i19] = objM172843a;
                    i16 += iHashCode;
                    i17++;
                    break;
                }
                if (obj2.equals(objM172843a)) {
                    break;
                }
                iM172854b++;
            }
        }
        Arrays.fill(objArr, i17, i14, (Object) null);
        if (i17 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C55541w1(obj3);
        }
        if (m172981u(i17) < iM172981u / 2) {
            return m172982v(i17, objArr);
        }
        if (m172976K(i17, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i17);
        }
        return new C55520p1(objArr, i16, objArr2, i15, i17);
    }

    /* renamed from: w */
    public static <E> AbstractC55519p0<E> m172983w(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC55519p0) && !(collection instanceof SortedSet)) {
            AbstractC55519p0<E> abstractC55519p0 = (AbstractC55519p0) collection;
            if (!abstractC55519p0.mo172861n()) {
                return abstractC55519p0;
            }
        }
        Object[] array = collection.toArray();
        return m172982v(array.length, array);
    }

    /* renamed from: y */
    public static <E> AbstractC55519p0<E> m172984y(E[] eArr) {
        int length = eArr.length;
        return length != 0 ? length != 1 ? m172982v(eArr.length, (Object[]) eArr.clone()) : m172970D(eArr[0]) : m172969C();
    }

    /* renamed from: A */
    public AbstractC55507l0<E> mo172967A() {
        return AbstractC55507l0.m172896p(toArray());
    }

    /* renamed from: B */
    public boolean mo172985B() {
        return false;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: b */
    public AbstractC55507l0<E> mo172856b() {
        AbstractC55507l0<E> abstractC55507l0 = this.f219785e;
        if (abstractC55507l0 != null) {
            return abstractC55507l0;
        }
        AbstractC55507l0<E> abstractC55507l0Mo172967A = mo172967A();
        this.f219785e = abstractC55507l0Mo172967A;
        return abstractC55507l0Mo172967A;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC55519p0) && mo172985B() && ((AbstractC55519p0) obj).mo172985B() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C55538v1.m173084a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C55538v1.m173087d(this);
    }

    @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o */
    public abstract AbstractC55477b2<E> iterator();

    @Override // nm3.AbstractC55501j0
    public Object writeReplace() {
        return new b(toArray());
    }
}
