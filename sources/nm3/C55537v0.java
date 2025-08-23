package nm3;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import mm3.C52605m;
import mm3.C52609q;
import mm3.InterfaceC52600h;
import qm3.C62655e;

/* compiled from: Lists.java */
/* renamed from: nm3.v0 */
/* loaded from: classes10.dex */
public final class C55537v0 {

    /* compiled from: Lists.java */
    /* renamed from: nm3.v0$a */
    public static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final List<F> f219824d;

        /* renamed from: e */
        public final InterfaceC52600h<? super F, ? extends T> f219825e;

        /* compiled from: Lists.java */
        /* renamed from: nm3.v0$a$a, reason: collision with other inner class name */
        public class C90002a extends AbstractC55473a2<F, T> {
            public C90002a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // nm3.AbstractC55550z1
            /* renamed from: a */
            public T mo173083a(F f14) {
                return a.this.f219825e.apply(f14);
            }
        }

        public a(List<F> list, InterfaceC52600h<? super F, ? extends T> interfaceC52600h) {
            this.f219824d = (List) C52609q.m165296q(list);
            this.f219825e = (InterfaceC52600h) C52609q.m165296q(interfaceC52600h);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i14) {
            return this.f219825e.apply(this.f219824d.get(i14));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f219824d.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i14) {
            return new C90002a(this.f219824d.listIterator(i14));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i14) {
            return this.f219825e.apply(this.f219824d.remove(i14));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i14, int i15) {
            this.f219824d.subList(i14, i15).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f219824d.size();
        }
    }

    /* compiled from: Lists.java */
    /* renamed from: nm3.v0$b */
    public static class b<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final List<F> f219827d;

        /* renamed from: e */
        public final InterfaceC52600h<? super F, ? extends T> f219828e;

        /* compiled from: Lists.java */
        /* renamed from: nm3.v0$b$a */
        public class a extends AbstractC55473a2<F, T> {
            public a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // nm3.AbstractC55550z1
            /* renamed from: a */
            public T mo173083a(F f14) {
                return b.this.f219828e.apply(f14);
            }
        }

        public b(List<F> list, InterfaceC52600h<? super F, ? extends T> interfaceC52600h) {
            this.f219827d = (List) C52609q.m165296q(list);
            this.f219828e = (InterfaceC52600h) C52609q.m165296q(interfaceC52600h);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f219827d.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i14) {
            return new a(this.f219827d.listIterator(i14));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i14, int i15) {
            this.f219827d.subList(i14, i15).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f219827d.size();
        }
    }

    /* renamed from: a */
    public static <T> List<T> m173071a(Iterable<T> iterable) {
        return (List) iterable;
    }

    /* renamed from: b */
    public static int m173072b(int i14) {
        C55539w.m173097b(i14, "arraySize");
        return C62655e.m194986j(i14 + 5 + (i14 / 10));
    }

    /* renamed from: c */
    public static boolean m173073c(List<?> list, Object obj) {
        if (obj == C52609q.m165296q(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return C55531t0.m173048g(list.iterator(), list2.iterator());
        }
        for (int i14 = 0; i14 < size; i14++) {
            if (!C52605m.m165271a(list.get(i14), list2.get(i14))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static int m173074d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m173075e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (C52605m.m165271a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* renamed from: e */
    public static int m173075e(List<?> list, Object obj) {
        int size = list.size();
        int i14 = 0;
        if (obj == null) {
            while (i14 < size) {
                if (list.get(i14) == null) {
                    return i14;
                }
                i14++;
            }
            return -1;
        }
        while (i14 < size) {
            if (obj.equals(list.get(i14))) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    /* renamed from: f */
    public static int m173076f(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m173077g(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (C52605m.m165271a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* renamed from: g */
    public static int m173077g(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static <E> ArrayList<E> m173078h() {
        return new ArrayList<>();
    }

    /* renamed from: i */
    public static <E> ArrayList<E> m173079i(Iterator<? extends E> it) {
        ArrayList<E> arrayListM173078h = m173078h();
        C55531t0.m173042a(arrayListM173078h, it);
        return arrayListM173078h;
    }

    @SafeVarargs
    /* renamed from: j */
    public static <E> ArrayList<E> m173080j(E... eArr) {
        C52609q.m165296q(eArr);
        ArrayList<E> arrayList = new ArrayList<>(m173072b(eArr.length));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    /* renamed from: k */
    public static <E> ArrayList<E> m173081k(int i14) {
        C55539w.m173097b(i14, "initialArraySize");
        return new ArrayList<>(i14);
    }

    /* renamed from: l */
    public static <F, T> List<T> m173082l(List<F> list, InterfaceC52600h<? super F, ? extends T> interfaceC52600h) {
        return list instanceof RandomAccess ? new a(list, interfaceC52600h) : new b(list, interfaceC52600h);
    }
}
