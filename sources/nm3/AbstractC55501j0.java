package nm3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import mm3.C52609q;
import nm3.AbstractC55507l0;

/* compiled from: ImmutableCollection.java */
/* renamed from: nm3.j0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55501j0<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: d */
    public static final Object[] f219715d = new Object[0];
    private static final long serialVersionUID = 912559;

    /* compiled from: ImmutableCollection.java */
    /* renamed from: nm3.j0$a */
    public static abstract class a<E> extends b<E> {

        /* renamed from: a */
        public Object[] f219716a;

        /* renamed from: b */
        public int f219717b;

        /* renamed from: c */
        public boolean f219718c;

        public a(int i14) {
            C55539w.m173097b(i14, "initialCapacity");
            this.f219716a = new Object[i14];
            this.f219717b = 0;
        }

        @Override // nm3.AbstractC55501j0.b
        /* renamed from: b */
        public b<E> mo172863b(Iterable<? extends E> iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m172867g(collection.size());
                if (collection instanceof AbstractC55501j0) {
                    this.f219717b = ((AbstractC55501j0) collection).mo172857i(this.f219716a, this.f219717b);
                    return this;
                }
            }
            super.mo172863b(iterable);
            return this;
        }

        /* renamed from: d */
        public a<E> m172864d(E e14) {
            C52609q.m165296q(e14);
            m172867g(1);
            Object[] objArr = this.f219716a;
            int i14 = this.f219717b;
            this.f219717b = i14 + 1;
            objArr[i14] = e14;
            return this;
        }

        /* renamed from: e */
        public b<E> m172865e(E... eArr) {
            m172866f(eArr, eArr.length);
            return this;
        }

        /* renamed from: f */
        public final void m172866f(Object[] objArr, int i14) {
            C55493g1.m172845c(objArr, i14);
            m172867g(i14);
            System.arraycopy(objArr, 0, this.f219716a, this.f219717b, i14);
            this.f219717b += i14;
        }

        /* renamed from: g */
        public final void m172867g(int i14) {
            Object[] objArr = this.f219716a;
            int iM172868c = b.m172868c(objArr.length, this.f219717b + i14);
            if (iM172868c > objArr.length || this.f219718c) {
                this.f219716a = Arrays.copyOf(this.f219716a, iM172868c);
                this.f219718c = false;
            }
        }
    }

    /* compiled from: ImmutableCollection.java */
    /* renamed from: nm3.j0$b */
    public static abstract class b<E> {
        /* renamed from: c */
        public static int m172868c(int i14, int i15) {
            if (i15 < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (i15 <= i14) {
                return i14;
            }
            int iHighestOneBit = i14 + (i14 >> 1) + 1;
            if (iHighestOneBit < i15) {
                iHighestOneBit = Integer.highestOneBit(i15 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* renamed from: a */
        public abstract b<E> mo172869a(E e14);

        /* renamed from: b */
        public b<E> mo172863b(Iterable<? extends E> iterable) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                mo172869a(it.next());
            }
            return this;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e14) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public AbstractC55507l0<E> mo172856b() {
        return isEmpty() ? AbstractC55507l0.m172888A() : AbstractC55507l0.m172896p(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    /* renamed from: i */
    public int mo172857i(Object[] objArr, int i14) {
        AbstractC55477b2<E> it = iterator();
        while (it.hasNext()) {
            objArr[i14] = it.next();
            i14++;
        }
        return i14;
    }

    /* renamed from: j */
    public Object[] mo172858j() {
        return null;
    }

    /* renamed from: l */
    public int mo172859l() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: m */
    public int mo172860m() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: n */
    public abstract boolean mo172861n();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o */
    public abstract AbstractC55477b2<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f219715d);
    }

    public Object writeReplace() {
        return new AbstractC55507l0.d(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        C52609q.m165296q(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrMo172858j = mo172858j();
            if (objArrMo172858j != null) {
                return (T[]) C55502j1.m172870a(objArrMo172858j, mo172860m(), mo172859l(), tArr);
            }
            tArr = (T[]) C55493g1.m172846d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo172857i(tArr, 0);
        return tArr;
    }
}
