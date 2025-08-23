package nm3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import mm3.C52609q;
import mm3.InterfaceC52610r;

/* compiled from: Collections2.java */
/* renamed from: nm3.x */
/* loaded from: classes10.dex */
public final class C55542x {

    /* compiled from: Collections2.java */
    /* renamed from: nm3.x$a */
    public static class a<E> extends AbstractCollection<E> {

        /* renamed from: d */
        public final Collection<E> f219846d;

        /* renamed from: e */
        public final InterfaceC52610r<? super E> f219847e;

        public a(Collection<E> collection, InterfaceC52610r<? super E> interfaceC52610r) {
            this.f219846d = collection;
            this.f219847e = interfaceC52610r;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e14) {
            C52609q.m165283d(this.f219847e.apply(e14));
            return this.f219846d.add(e14);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                C52609q.m165283d(this.f219847e.apply(it.next()));
            }
            return this.f219846d.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C55528s0.m173038i(this.f219846d, this.f219847e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (C55542x.m173113c(this.f219846d, obj)) {
                return this.f219847e.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return C55542x.m173111a(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !C55528s0.m173030a(this.f219846d, this.f219847e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return C55531t0.m173052k(this.f219846d.iterator(), this.f219847e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f219846d.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<E> it = this.f219846d.iterator();
            boolean z14 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f219847e.apply(next) && collection.contains(next)) {
                    it.remove();
                    z14 = true;
                }
            }
            return z14;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<E> it = this.f219846d.iterator();
            boolean z14 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f219847e.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z14 = true;
                }
            }
            return z14;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator<E> it = this.f219846d.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                if (this.f219847e.apply(it.next())) {
                    i14++;
                }
            }
            return i14;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return C55537v0.m173079i(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) C55537v0.m173079i(iterator()).toArray(tArr);
        }
    }

    /* renamed from: a */
    public static boolean m173111a(Collection<?> collection, Collection<?> collection2) {
        Iterator<?> it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static StringBuilder m173112b(int i14) {
        C55539w.m173097b(i14, "size");
        return new StringBuilder((int) Math.min(i14 * 8, 1073741824L));
    }

    /* renamed from: c */
    public static boolean m173113c(Collection<?> collection, Object obj) {
        C52609q.m165296q(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
