package nm3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.stream.Collector;
import mm3.C52609q;
import nm3.AbstractC55501j0;

/* compiled from: ImmutableList.java */
/* renamed from: nm3.l0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55507l0<E> extends AbstractC55501j0<E> implements List<E>, RandomAccess {

    /* renamed from: e */
    public static final AbstractC55481c2<Object> f219725e = new b(C55514n1.f219763h, 0);
    private static final long serialVersionUID = -889275714;

    /* compiled from: ImmutableList.java */
    /* renamed from: nm3.l0$a */
    public static final class a<E> extends AbstractC55501j0.a<E> {
        public a() {
            this(4);
        }

        @Override // nm3.AbstractC55501j0.b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> mo172869a(E e14) {
            super.m172864d(e14);
            return this;
        }

        /* renamed from: i */
        public a<E> m172908i(E... eArr) {
            super.m172865e(eArr);
            return this;
        }

        /* renamed from: j */
        public a<E> m172909j(Iterable<? extends E> iterable) {
            super.mo172863b(iterable);
            return this;
        }

        /* renamed from: k */
        public AbstractC55507l0<E> m172910k() {
            this.f219718c = true;
            return AbstractC55507l0.m172897q(this.f219716a, this.f219717b);
        }

        /* renamed from: l */
        public a<E> m172911l(a<E> aVar) {
            m172866f(aVar.f219716a, aVar.f219717b);
            return this;
        }

        public a(int i14) {
            super(i14);
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: nm3.l0$b */
    public static class b<E> extends AbstractC55470a<E> {

        /* renamed from: f */
        public final AbstractC55507l0<E> f219726f;

        public b(AbstractC55507l0<E> abstractC55507l0, int i14) {
            super(abstractC55507l0.size(), i14);
            this.f219726f = abstractC55507l0;
        }

        @Override // nm3.AbstractC55470a
        /* renamed from: a */
        public E mo172730a(int i14) {
            return this.f219726f.get(i14);
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: nm3.l0$c */
    public static class c<E> extends AbstractC55507l0<E> {

        /* renamed from: f */
        public final transient AbstractC55507l0<E> f219727f;

        public c(AbstractC55507l0<E> abstractC55507l0) {
            this.f219727f = abstractC55507l0;
        }

        @Override // nm3.AbstractC55507l0
        /* renamed from: G */
        public AbstractC55507l0<E> mo172902G() {
            return this.f219727f;
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public AbstractC55507l0<E> subList(int i14, int i15) {
            C52609q.m165301v(i14, i15, size());
            return this.f219727f.subList(m172913N(i15), m172913N(i14)).mo172902G();
        }

        /* renamed from: M */
        public final int m172912M(int i14) {
            return (size() - 1) - i14;
        }

        /* renamed from: N */
        public final int m172913N(int i14) {
            return size() - i14;
        }

        @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f219727f.contains(obj);
        }

        @Override // java.util.List
        public E get(int i14) {
            C52609q.m165294o(i14, size());
            return this.f219727f.get(m172912M(i14));
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f219727f.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return m172912M(iLastIndexOf);
            }
            return -1;
        }

        @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f219727f.indexOf(obj);
            if (iIndexOf >= 0) {
                return m172912M(iIndexOf);
            }
            return -1;
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: n */
        public boolean mo172861n() {
            return this.f219727f.mo172861n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f219727f.size();
        }

        @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i14) {
            return super.listIterator(i14);
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: nm3.l0$d */
    public static class d implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Object[] f219728d;

        public d(Object[] objArr) {
            this.f219728d = objArr;
        }

        public Object readResolve() {
            return AbstractC55507l0.m172901v(this.f219728d);
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: nm3.l0$e */
    public class e extends AbstractC55507l0<E> {

        /* renamed from: f */
        public final transient int f219729f;

        /* renamed from: g */
        public final transient int f219730g;

        public e(int i14, int i15) {
            this.f219729f = i14;
            this.f219730g = i15;
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        /* renamed from: J */
        public AbstractC55507l0<E> subList(int i14, int i15) {
            C52609q.m165301v(i14, i15, this.f219730g);
            AbstractC55507l0 abstractC55507l0 = AbstractC55507l0.this;
            int i16 = this.f219729f;
            return abstractC55507l0.subList(i14 + i16, i15 + i16);
        }

        @Override // java.util.List
        public E get(int i14) {
            C52609q.m165294o(i14, this.f219730g);
            return AbstractC55507l0.this.get(i14 + this.f219729f);
        }

        @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: j */
        public Object[] mo172858j() {
            return AbstractC55507l0.this.mo172858j();
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: l */
        public int mo172859l() {
            return AbstractC55507l0.this.mo172860m() + this.f219729f + this.f219730g;
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: m */
        public int mo172860m() {
            return AbstractC55507l0.this.mo172860m() + this.f219729f;
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: n */
        public boolean mo172861n() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f219730g;
        }

        @Override // nm3.AbstractC55507l0, nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // nm3.AbstractC55507l0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i14) {
            return super.listIterator(i14);
        }
    }

    /* renamed from: A */
    public static <E> AbstractC55507l0<E> m172888A() {
        return (AbstractC55507l0<E>) C55514n1.f219763h;
    }

    /* renamed from: B */
    public static <E> AbstractC55507l0<E> m172889B(E e14) {
        return m172899t(e14);
    }

    /* renamed from: C */
    public static <E> AbstractC55507l0<E> m172890C(E e14, E e15) {
        return m172899t(e14, e15);
    }

    /* renamed from: D */
    public static <E> AbstractC55507l0<E> m172891D(E e14, E e15, E e16) {
        return m172899t(e14, e15, e16);
    }

    /* renamed from: E */
    public static <E> AbstractC55507l0<E> m172892E(E e14, E e15, E e16, E e17, E e18) {
        return m172899t(e14, e15, e16, e17, e18);
    }

    /* renamed from: F */
    public static <E> AbstractC55507l0<E> m172893F(E e14, E e15, E e16, E e17, E e18, E e19, E e24) {
        return m172899t(e14, e15, e16, e17, e18, e19, e24);
    }

    /* renamed from: H */
    public static <E> AbstractC55507l0<E> m172894H(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        C52609q.m165296q(comparator);
        Object[] objArrM173041l = C55528s0.m173041l(iterable);
        C55493g1.m172844b(objArrM173041l);
        Arrays.sort(objArrM173041l, comparator);
        return m172896p(objArrM173041l);
    }

    /* renamed from: L */
    public static <E> Collector<E, ?, AbstractC55507l0<E>> m172895L() {
        return C55536v.m173070a();
    }

    /* renamed from: p */
    public static <E> AbstractC55507l0<E> m172896p(Object[] objArr) {
        return m172897q(objArr, objArr.length);
    }

    /* renamed from: q */
    public static <E> AbstractC55507l0<E> m172897q(Object[] objArr, int i14) {
        return i14 == 0 ? m172888A() : new C55514n1(objArr, i14);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: s */
    public static <E> a<E> m172898s() {
        return new a<>();
    }

    /* renamed from: t */
    public static <E> AbstractC55507l0<E> m172899t(Object... objArr) {
        return m172896p(C55493g1.m172844b(objArr));
    }

    /* renamed from: u */
    public static <E> AbstractC55507l0<E> m172900u(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC55501j0)) {
            return m172899t(collection.toArray());
        }
        AbstractC55507l0<E> abstractC55507l0Mo172856b = ((AbstractC55501j0) collection).mo172856b();
        return abstractC55507l0Mo172856b.mo172861n() ? m172896p(abstractC55507l0Mo172856b.toArray()) : abstractC55507l0Mo172856b;
    }

    /* renamed from: v */
    public static <E> AbstractC55507l0<E> m172901v(E[] eArr) {
        return eArr.length == 0 ? m172888A() : m172899t((Object[]) eArr.clone());
    }

    /* renamed from: G */
    public AbstractC55507l0<E> mo172902G() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* renamed from: J */
    public AbstractC55507l0<E> subList(int i14, int i15) {
        C52609q.m165301v(i14, i15, size());
        int i16 = i15 - i14;
        return i16 == size() ? this : i16 == 0 ? m172888A() : m172904K(i14, i15);
    }

    /* renamed from: K */
    public AbstractC55507l0<E> m172904K(int i14, int i15) {
        return new e(i14, i15 - i14);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i14, E e14) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i14, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C55537v0.m173073c(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i14 = 1;
        for (int i15 = 0; i15 < size; i15++) {
            i14 = ~(~((i14 * 31) + get(i15).hashCode()));
        }
        return i14;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: i */
    public int mo172857i(Object[] objArr, int i14) {
        int size = size();
        for (int i15 = 0; i15 < size; i15++) {
            objArr[i14 + i15] = get(i15);
        }
        return i14 + size;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C55537v0.m173074d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C55537v0.m173076f(this, obj);
    }

    @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC55477b2<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i14, E e14) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC55481c2<E> listIterator() {
        return listIterator(0);
    }

    @Override // nm3.AbstractC55501j0
    public Object writeReplace() {
        return new d(toArray());
    }

    @Override // java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public AbstractC55481c2<E> listIterator(int i14) {
        C52609q.m165299t(i14, size());
        return isEmpty() ? (AbstractC55481c2<E>) f219725e : new b(this, i14);
    }

    @Override // nm3.AbstractC55501j0
    @Deprecated
    /* renamed from: b */
    public final AbstractC55507l0<E> mo172856b() {
        return this;
    }
}
