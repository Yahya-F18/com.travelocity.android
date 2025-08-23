package nm3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import mm3.C52609q;
import nm3.AbstractC55519p0;
import p002a0.C0006b;

/* compiled from: ImmutableSortedSet.java */
/* renamed from: nm3.r0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55525r0<E> extends AbstractC55519p0<E> implements NavigableSet<E>, InterfaceC55544x1<E> {
    private static final long serialVersionUID = 912559;

    /* renamed from: f */
    public final transient Comparator<? super E> f219802f;

    /* renamed from: g */
    public transient AbstractC55525r0<E> f219803g;

    /* compiled from: ImmutableSortedSet.java */
    /* renamed from: nm3.r0$a */
    public static final class a<E> extends AbstractC55519p0.a<E> {

        /* renamed from: f */
        public final Comparator<? super E> f219804f;

        public a(Comparator<? super E> comparator) {
            this.f219804f = (Comparator) C52609q.m165296q(comparator);
        }

        @Override // nm3.AbstractC55519p0.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public a<E> mo172869a(E e14) {
            super.mo172869a(e14);
            return this;
        }

        @Override // nm3.AbstractC55519p0.a
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<E> mo172987i(E... eArr) {
            super.mo172987i(eArr);
            return this;
        }

        @Override // nm3.AbstractC55519p0.a
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<E> mo172988j(Iterable<? extends E> iterable) {
            super.mo172988j(iterable);
            return this;
        }

        @Override // nm3.AbstractC55519p0.a
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public AbstractC55525r0<E> mo172990l() {
            AbstractC55525r0<E> abstractC55525r0M173011L = AbstractC55525r0.m173011L(this.f219804f, this.f219717b, this.f219716a);
            this.f219717b = abstractC55525r0M173011L.size();
            this.f219718c = true;
            return abstractC55525r0M173011L;
        }

        @Override // nm3.AbstractC55519p0.a
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<E> mo172991m(AbstractC55519p0.a<E> aVar) {
            super.mo172991m(aVar);
            return this;
        }
    }

    /* compiled from: ImmutableSortedSet.java */
    /* renamed from: nm3.r0$b */
    public static class b<E> implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Comparator<? super E> f219805d;

        /* renamed from: e */
        public final Object[] f219806e;

        public b(Comparator<? super E> comparator, Object[] objArr) {
            this.f219805d = comparator;
            this.f219806e = objArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Object readResolve() {
            return new a(this.f219805d).mo172987i(this.f219806e).mo172990l();
        }
    }

    public AbstractC55525r0(Comparator<? super E> comparator) {
        this.f219802f = comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L */
    public static <E> AbstractC55525r0<E> m173011L(Comparator<? super E> comparator, int i14, E... eArr) {
        if (i14 == 0) {
            return m173014S(comparator);
        }
        C55493g1.m172845c(eArr, i14);
        Arrays.sort(eArr, 0, i14, comparator);
        int i15 = 1;
        for (int i16 = 1; i16 < i14; i16++) {
            C0006b c0006b = (Object) eArr[i16];
            if (comparator.compare(c0006b, (Object) eArr[i15 - 1]) != 0) {
                eArr[i15] = c0006b;
                i15++;
            }
        }
        Arrays.fill(eArr, i15, i14, (Object) null);
        if (i15 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i15);
        }
        return new C55523q1(AbstractC55507l0.m172897q(eArr, i15), comparator);
    }

    /* renamed from: M */
    public static <E> AbstractC55525r0<E> m173012M(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C52609q.m165296q(comparator);
        if (C55547y1.m173278b(comparator, iterable) && (iterable instanceof AbstractC55525r0)) {
            AbstractC55525r0<E> abstractC55525r0 = (AbstractC55525r0) iterable;
            if (!abstractC55525r0.mo172861n()) {
                return abstractC55525r0;
            }
        }
        Object[] objArrM173041l = C55528s0.m173041l(iterable);
        return m173011L(comparator, objArrM173041l.length, objArrM173041l);
    }

    /* renamed from: N */
    public static <E> AbstractC55525r0<E> m173013N(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return m173012M(comparator, collection);
    }

    /* renamed from: S */
    public static <E> C55523q1<E> m173014S(Comparator<? super E> comparator) {
        return AbstractC55496h1.m172848d().equals(comparator) ? (C55523q1<E>) C55523q1.f219800i : new C55523q1<>(AbstractC55507l0.m172888A(), comparator);
    }

    /* renamed from: e0 */
    public static int m173015e0(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: P */
    public abstract AbstractC55525r0<E> mo173001P();

    @Override // java.util.NavigableSet
    /* renamed from: Q */
    public abstract AbstractC55477b2<E> descendingIterator();

    @Override // java.util.NavigableSet
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> descendingSet() {
        AbstractC55525r0<E> abstractC55525r0 = this.f219803g;
        if (abstractC55525r0 != null) {
            return abstractC55525r0;
        }
        AbstractC55525r0<E> abstractC55525r0Mo173001P = mo173001P();
        this.f219803g = abstractC55525r0Mo173001P;
        abstractC55525r0Mo173001P.f219803g = this;
        return abstractC55525r0Mo173001P;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> headSet(E e14) {
        return headSet(e14, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> headSet(E e14, boolean z14) {
        return mo173003V(C52609q.m165296q(e14), z14);
    }

    /* renamed from: V */
    public abstract AbstractC55525r0<E> mo173003V(E e14, boolean z14);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> subSet(E e14, E e15) {
        return subSet(e14, true, e15, false);
    }

    @Override // java.util.NavigableSet
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> subSet(E e14, boolean z14, E e15, boolean z15) {
        C52609q.m165296q(e14);
        C52609q.m165296q(e15);
        C52609q.m165283d(this.f219802f.compare(e14, e15) <= 0);
        return mo173004Y(e14, z14, e15, z15);
    }

    /* renamed from: Y */
    public abstract AbstractC55525r0<E> mo173004Y(E e14, boolean z14, E e15, boolean z15);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> tailSet(E e14) {
        return tailSet(e14, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public AbstractC55525r0<E> tailSet(E e14, boolean z14) {
        return mo173005b0(C52609q.m165296q(e14), z14);
    }

    /* renamed from: b0 */
    public abstract AbstractC55525r0<E> mo173005b0(E e14, boolean z14);

    public E ceiling(E e14) {
        return (E) C55528s0.m173033d(tailSet(e14, true), null);
    }

    @Override // java.util.SortedSet, nm3.InterfaceC55544x1
    public Comparator<? super E> comparator() {
        return this.f219802f;
    }

    /* renamed from: d0 */
    public int m173023d0(Object obj, Object obj2) {
        return m173015e0(this.f219802f, obj, obj2);
    }

    public E first() {
        return iterator().next();
    }

    public E floor(E e14) {
        return (E) C55531t0.m173057p(headSet(e14, true).descendingIterator(), null);
    }

    public E higher(E e14) {
        return (E) C55528s0.m173033d(tailSet(e14, false), null);
    }

    public E last() {
        return descendingIterator().next();
    }

    public E lower(E e14) {
        return (E) C55531t0.m173057p(headSet(e14, false).descendingIterator(), null);
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o */
    public abstract AbstractC55477b2<E> iterator();

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
    public Object writeReplace() {
        return new b(this.f219802f, toArray());
    }
}
