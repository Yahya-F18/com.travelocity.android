package nm3;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import mm3.C52609q;

/* compiled from: RegularImmutableSortedSet.java */
/* renamed from: nm3.q1 */
/* loaded from: classes10.dex */
public final class C55523q1<E> extends AbstractC55525r0<E> {

    /* renamed from: i */
    public static final C55523q1<Comparable> f219800i = new C55523q1<>(AbstractC55507l0.m172888A(), AbstractC55496h1.m172848d());

    /* renamed from: h */
    public final transient AbstractC55507l0<E> f219801h;

    public C55523q1(AbstractC55507l0<E> abstractC55507l0, Comparator<? super E> comparator) {
        super(comparator);
        this.f219801h = abstractC55507l0;
    }

    @Override // nm3.AbstractC55525r0
    /* renamed from: P */
    public AbstractC55525r0<E> mo173001P() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f219802f);
        return isEmpty() ? AbstractC55525r0.m173014S(comparatorReverseOrder) : new C55523q1(this.f219801h.mo172902G(), comparatorReverseOrder);
    }

    @Override // nm3.AbstractC55525r0, java.util.NavigableSet
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public AbstractC55477b2<E> descendingIterator() {
        return this.f219801h.mo172902G().iterator();
    }

    @Override // nm3.AbstractC55525r0
    /* renamed from: V */
    public AbstractC55525r0<E> mo173003V(E e14, boolean z14) {
        return m173006f0(0, m173007g0(e14, z14));
    }

    @Override // nm3.AbstractC55525r0
    /* renamed from: Y */
    public AbstractC55525r0<E> mo173004Y(E e14, boolean z14, E e15, boolean z15) {
        return mo173005b0(e14, z14).mo173003V(e15, z15);
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
    /* renamed from: b */
    public AbstractC55507l0<E> mo172856b() {
        return this.f219801h;
    }

    @Override // nm3.AbstractC55525r0
    /* renamed from: b0 */
    public AbstractC55525r0<E> mo173005b0(E e14, boolean z14) {
        return m173006f0(m173008h0(e14, z14), size());
    }

    @Override // nm3.AbstractC55525r0, java.util.NavigableSet
    public E ceiling(E e14) {
        int iM173008h0 = m173008h0(e14, true);
        if (iM173008h0 == size()) {
            return null;
        }
        return this.f219801h.get(iM173008h0);
    }

    @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (m173009i0(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof InterfaceC55484d1) {
            collection = ((InterfaceC55484d1) collection).m172831z0();
        }
        if (!C55547y1.m173278b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC55477b2<E> it = iterator();
        Iterator<?> it4 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it4.next();
        E next2 = it.next();
        while (true) {
            try {
                int iM173023d0 = m173023d0(next2, next);
                if (iM173023d0 < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iM173023d0 == 0) {
                    if (!it4.hasNext()) {
                        return true;
                    }
                    next = it4.next();
                } else if (iM173023d0 > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // nm3.AbstractC55519p0, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!C55547y1.m173278b(this.f219802f, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            AbstractC55477b2<E> it4 = iterator();
            while (it4.hasNext()) {
                E next = it4.next();
                E next2 = it.next();
                if (next2 == null || m173023d0(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    /* renamed from: f0 */
    public C55523q1<E> m173006f0(int i14, int i15) {
        return (i14 == 0 && i15 == size()) ? this : i14 < i15 ? new C55523q1<>(this.f219801h.subList(i14, i15), this.f219802f) : AbstractC55525r0.m173014S(this.f219802f);
    }

    @Override // nm3.AbstractC55525r0, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f219801h.get(0);
    }

    @Override // nm3.AbstractC55525r0, java.util.NavigableSet
    public E floor(E e14) {
        int iM173007g0 = m173007g0(e14, true) - 1;
        if (iM173007g0 == -1) {
            return null;
        }
        return this.f219801h.get(iM173007g0);
    }

    /* renamed from: g0 */
    public int m173007g0(E e14, boolean z14) {
        int iBinarySearch = Collections.binarySearch(this.f219801h, C52609q.m165296q(e14), comparator());
        return iBinarySearch >= 0 ? z14 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    /* renamed from: h0 */
    public int m173008h0(E e14, boolean z14) {
        int iBinarySearch = Collections.binarySearch(this.f219801h, C52609q.m165296q(e14), comparator());
        return iBinarySearch >= 0 ? z14 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    @Override // nm3.AbstractC55525r0, java.util.NavigableSet
    public E higher(E e14) {
        int iM173008h0 = m173008h0(e14, false);
        if (iM173008h0 == size()) {
            return null;
        }
        return this.f219801h.get(iM173008h0);
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: i */
    public int mo172857i(Object[] objArr, int i14) {
        return this.f219801h.mo172857i(objArr, i14);
    }

    /* renamed from: i0 */
    public final int m173009i0(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.f219801h, obj, m173010j0());
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: j */
    public Object[] mo172858j() {
        return this.f219801h.mo172858j();
    }

    /* renamed from: j0 */
    public Comparator<Object> m173010j0() {
        return this.f219802f;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: l */
    public int mo172859l() {
        return this.f219801h.mo172859l();
    }

    @Override // nm3.AbstractC55525r0, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f219801h.get(size() - 1);
    }

    @Override // nm3.AbstractC55525r0, java.util.NavigableSet
    public E lower(E e14) {
        int iM173007g0 = m173007g0(e14, false) - 1;
        if (iM173007g0 == -1) {
            return null;
        }
        return this.f219801h.get(iM173007g0);
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: m */
    public int mo172860m() {
        return this.f219801h.mo172860m();
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: n */
    public boolean mo172861n() {
        return this.f219801h.mo172861n();
    }

    @Override // nm3.AbstractC55525r0, nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o */
    public AbstractC55477b2<E> iterator() {
        return this.f219801h.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f219801h.size();
    }

    @Override // nm3.AbstractC55525r0, nm3.AbstractC55519p0, nm3.AbstractC55501j0
    public Object writeReplace() {
        return super.writeReplace();
    }
}
