package nm3;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import mm3.C52609q;
import mm3.C52611s;
import mm3.InterfaceC52610r;
import nm3.C55542x;

/* compiled from: Sets.java */
/* renamed from: nm3.v1 */
/* loaded from: classes10.dex */
public final class C55538v1 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* compiled from: Sets.java */
    /* renamed from: nm3.v1$a */
    public class a<E> extends f<E> {

        /* renamed from: d */
        public final /* synthetic */ Set f219830d;

        /* renamed from: e */
        public final /* synthetic */ Set f219831e;

        /* compiled from: Sets.java */
        /* renamed from: nm3.v1$a$a, reason: collision with other inner class name */
        public class C90003a extends AbstractC55474b<E> {

            /* renamed from: f */
            public final Iterator<? extends E> f219832f;

            /* renamed from: g */
            public final Iterator<? extends E> f219833g;

            public C90003a() {
                this.f219832f = a.this.f219830d.iterator();
                this.f219833g = a.this.f219831e.iterator();
            }

            @Override // nm3.AbstractC55474b
            /* renamed from: a */
            public E mo172735a() {
                if (this.f219832f.hasNext()) {
                    return this.f219832f.next();
                }
                while (this.f219833g.hasNext()) {
                    E next = this.f219833g.next();
                    if (!a.this.f219830d.contains(next)) {
                        return next;
                    }
                }
                return m172736c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set set, Set set2) {
            super(null);
            this.f219830d = set;
            this.f219831e = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC55477b2<E> iterator() {
            return new C90003a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f219830d.contains(obj) || this.f219831e.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f219830d.isEmpty() && this.f219831e.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f219830d.size();
            Iterator<E> it = this.f219831e.iterator();
            while (it.hasNext()) {
                if (!this.f219830d.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* compiled from: Sets.java */
    /* renamed from: nm3.v1$b */
    public class b<E> extends f<E> {

        /* renamed from: d */
        public final /* synthetic */ Set f219835d;

        /* renamed from: e */
        public final /* synthetic */ Set f219836e;

        /* compiled from: Sets.java */
        /* renamed from: nm3.v1$b$a */
        public class a extends AbstractC55474b<E> {

            /* renamed from: f */
            public final Iterator<E> f219837f;

            public a() {
                this.f219837f = b.this.f219835d.iterator();
            }

            @Override // nm3.AbstractC55474b
            /* renamed from: a */
            public E mo172735a() {
                while (this.f219837f.hasNext()) {
                    E next = this.f219837f.next();
                    if (b.this.f219836e.contains(next)) {
                        return next;
                    }
                }
                return m172736c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Set set, Set set2) {
            super(null);
            this.f219835d = set;
            this.f219836e = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: b */
        public AbstractC55477b2<E> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f219835d.contains(obj) && this.f219836e.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f219835d.containsAll(collection) && this.f219836e.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f219836e, this.f219835d);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f219835d.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                if (this.f219836e.contains(it.next())) {
                    i14++;
                }
            }
            return i14;
        }
    }

    /* compiled from: Sets.java */
    /* renamed from: nm3.v1$c */
    public static class c<E> extends C55542x.a<E> implements Set<E> {
        public c(Set<E> set, InterfaceC52610r<? super E> interfaceC52610r) {
            super(set, interfaceC52610r);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return C55538v1.m173084a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return C55538v1.m173087d(this);
        }
    }

    /* compiled from: Sets.java */
    /* renamed from: nm3.v1$d */
    public static class d<E> extends c<E> implements SortedSet<E> {
        public d(SortedSet<E> sortedSet, InterfaceC52610r<? super E> interfaceC52610r) {
            super(sortedSet, interfaceC52610r);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.f219846d).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) C55531t0.m173053l(this.f219846d.iterator(), this.f219847e);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e14) {
            return new d(((SortedSet) this.f219846d).headSet(e14), this.f219847e);
        }

        @Override // java.util.SortedSet
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f219846d;
            while (true) {
                E e14 = (Object) sortedSetHeadSet.last();
                if (this.f219847e.apply(e14)) {
                    return e14;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e14);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e14, E e15) {
            return new d(((SortedSet) this.f219846d).subSet(e14, e15), this.f219847e);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e14) {
            return new d(((SortedSet) this.f219846d).tailSet(e14), this.f219847e);
        }
    }

    /* compiled from: Sets.java */
    /* renamed from: nm3.v1$e */
    public static abstract class e<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C55538v1.m173092i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) C52609q.m165296q(collection));
        }
    }

    /* compiled from: Sets.java */
    /* renamed from: nm3.v1$f */
    public static abstract class f<E> extends AbstractSet<E> {
        public /* synthetic */ f(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e14) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public abstract AbstractC55477b2<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public f() {
        }
    }

    /* renamed from: a */
    public static boolean m173084a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public static <E> Set<E> m173085b(Set<E> set, InterfaceC52610r<? super E> interfaceC52610r) {
        if (set instanceof SortedSet) {
            return m173086c((SortedSet) set, interfaceC52610r);
        }
        if (!(set instanceof c)) {
            return new c((Set) C52609q.m165296q(set), (InterfaceC52610r) C52609q.m165296q(interfaceC52610r));
        }
        c cVar = (c) set;
        return new c((Set) cVar.f219846d, C52611s.m165307b(cVar.f219847e, interfaceC52610r));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <E> SortedSet<E> m173086c(SortedSet<E> sortedSet, InterfaceC52610r<? super E> interfaceC52610r) {
        if (!(sortedSet instanceof c)) {
            return new d((SortedSet) C52609q.m165296q(sortedSet), (InterfaceC52610r) C52609q.m165296q(interfaceC52610r));
        }
        c cVar = (c) sortedSet;
        return new d((SortedSet) cVar.f219846d, C52611s.m165307b(cVar.f219847e, interfaceC52610r));
    }

    /* renamed from: d */
    public static int m173087d(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i14 = ~(~(i14 + (next != null ? next.hashCode() : 0)));
        }
        return i14;
    }

    /* renamed from: e */
    public static <E> f<E> m173088e(Set<E> set, Set<?> set2) {
        C52609q.m165297r(set, "set1");
        C52609q.m165297r(set2, "set2");
        return new b(set, set2);
    }

    /* renamed from: f */
    public static <E> HashSet<E> m173089f() {
        return new HashSet<>();
    }

    /* renamed from: g */
    public static <E> HashSet<E> m173090g(int i14) {
        return new HashSet<>(C55549z0.m173289a(i14));
    }

    /* renamed from: h */
    public static <E> Set<E> m173091h() {
        return Collections.newSetFromMap(C55549z0.m173294f());
    }

    /* renamed from: i */
    public static boolean m173092i(Set<?> set, Collection<?> collection) {
        C52609q.m165296q(collection);
        if (collection instanceof InterfaceC55484d1) {
            collection = ((InterfaceC55484d1) collection).m172831z0();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m173093j(set, collection.iterator()) : C55531t0.m173062u(set.iterator(), collection);
    }

    /* renamed from: j */
    public static boolean m173093j(Set<?> set, Iterator<?> it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* renamed from: k */
    public static <E> f<E> m173094k(Set<? extends E> set, Set<? extends E> set2) {
        C52609q.m165297r(set, "set1");
        C52609q.m165297r(set2, "set2");
        return new a(set, set2);
    }
}
