package nm3;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import mm3.C52605m;
import mm3.C52609q;
import mm3.InterfaceC52610r;

/* compiled from: Iterators.java */
/* renamed from: nm3.t0 */
/* loaded from: classes10.dex */
public final class C55531t0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Iterators.java */
    /* renamed from: nm3.t0$a */
    public class a<T> extends AbstractC55474b<T> {

        /* renamed from: f */
        public final /* synthetic */ Iterator f219809f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC52610r f219810g;

        public a(Iterator it, InterfaceC52610r interfaceC52610r) {
            this.f219809f = it;
            this.f219810g = interfaceC52610r;
        }

        @Override // nm3.AbstractC55474b
        /* renamed from: a */
        public T mo172735a() {
            while (this.f219809f.hasNext()) {
                T t14 = (T) this.f219809f.next();
                if (this.f219810g.apply(t14)) {
                    return t14;
                }
            }
            return m172736c();
        }
    }

    /* compiled from: Iterators.java */
    /* renamed from: nm3.t0$b */
    public static final class b<T> extends AbstractC55470a<T> {

        /* renamed from: g */
        public static final AbstractC55481c2<Object> f219811g = new b(new Object[0], 0);

        /* renamed from: f */
        public final T[] f219812f;

        public b(T[] tArr, int i14) {
            super(tArr.length, i14);
            this.f219812f = tArr;
        }

        @Override // nm3.AbstractC55470a
        /* renamed from: a */
        public T mo172730a(int i14) {
            return this.f219812f[i14];
        }
    }

    /* compiled from: Iterators.java */
    /* renamed from: nm3.t0$c */
    public enum c implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            C55539w.m173098c(false);
        }
    }

    /* compiled from: Iterators.java */
    /* renamed from: nm3.t0$d */
    public static class d<E> implements InterfaceC55499i1<E> {

        /* renamed from: d */
        public final Iterator<? extends E> f219815d;

        /* renamed from: e */
        public boolean f219816e;

        /* renamed from: f */
        public E f219817f;

        public d(Iterator<? extends E> it) {
            this.f219815d = (Iterator) C52609q.m165296q(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f219816e || this.f219815d.hasNext();
        }

        @Override // nm3.InterfaceC55499i1, java.util.Iterator
        public E next() {
            if (!this.f219816e) {
                return this.f219815d.next();
            }
            E e14 = (E) C55490f1.m172838a(this.f219817f);
            this.f219816e = false;
            this.f219817f = null;
            return e14;
        }

        @Override // nm3.InterfaceC55499i1
        public E peek() {
            if (!this.f219816e) {
                this.f219817f = this.f219815d.next();
                this.f219816e = true;
            }
            return (E) C55490f1.m172838a(this.f219817f);
        }

        @Override // java.util.Iterator
        public void remove() {
            C52609q.m165303x(!this.f219816e, "Can't remove after you've peeked at next");
            this.f219815d.remove();
        }
    }

    /* compiled from: Iterators.java */
    /* renamed from: nm3.t0$e */
    public static final class e<T> extends AbstractC55477b2<T> {

        /* renamed from: d */
        public final T f219818d;

        /* renamed from: e */
        public boolean f219819e;

        public e(T t14) {
            this.f219818d = t14;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f219819e;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f219819e) {
                throw new NoSuchElementException();
            }
            this.f219819e = true;
            return this.f219818d;
        }
    }

    /* renamed from: a */
    public static <T> boolean m173042a(Collection<T> collection, Iterator<? extends T> it) {
        C52609q.m165296q(collection);
        C52609q.m165296q(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* renamed from: b */
    public static int m173043b(Iterator<?> it, int i14) {
        C52609q.m165296q(it);
        int i15 = 0;
        C52609q.m165284e(i14 >= 0, "numberToAdvance must be nonnegative");
        while (i15 < i14 && it.hasNext()) {
            it.next();
            i15++;
        }
        return i15;
    }

    /* renamed from: c */
    public static <T> boolean m173044c(Iterator<T> it, InterfaceC52610r<? super T> interfaceC52610r) {
        return m173059r(it, interfaceC52610r) != -1;
    }

    /* renamed from: d */
    public static void m173045d(int i14) {
        if (i14 >= 0) {
            return;
        }
        throw new IndexOutOfBoundsException("position (" + i14 + ") must not be negative");
    }

    /* renamed from: e */
    public static void m173046e(Iterator<?> it) {
        C52609q.m165296q(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* renamed from: f */
    public static boolean m173047f(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m173048g(Iterator<?> it, Iterator<?> it4) {
        while (it.hasNext()) {
            if (!it4.hasNext() || !C52605m.m165271a(it.next(), it4.next())) {
                return false;
            }
        }
        return !it4.hasNext();
    }

    /* renamed from: h */
    public static <T> AbstractC55477b2<T> m173049h() {
        return m173050i();
    }

    /* renamed from: i */
    public static <T> AbstractC55481c2<T> m173050i() {
        return (AbstractC55481c2<T>) b.f219811g;
    }

    /* renamed from: j */
    public static <T> Iterator<T> m173051j() {
        return c.INSTANCE;
    }

    /* renamed from: k */
    public static <T> AbstractC55477b2<T> m173052k(Iterator<T> it, InterfaceC52610r<? super T> interfaceC52610r) {
        C52609q.m165296q(it);
        C52609q.m165296q(interfaceC52610r);
        return new a(it, interfaceC52610r);
    }

    /* renamed from: l */
    public static <T> T m173053l(Iterator<T> it, InterfaceC52610r<? super T> interfaceC52610r) {
        C52609q.m165296q(it);
        C52609q.m165296q(interfaceC52610r);
        while (it.hasNext()) {
            T next = it.next();
            if (interfaceC52610r.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: m */
    public static <T> T m173054m(Iterator<T> it, int i14) {
        m173045d(i14);
        int iM173043b = m173043b(it, i14);
        if (it.hasNext()) {
            return it.next();
        }
        throw new IndexOutOfBoundsException("position (" + i14 + ") must be less than the number of elements that remained (" + iM173043b + ")");
    }

    /* renamed from: n */
    public static <T> T m173055n(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: o */
    public static <T> T m173056o(Iterator<? extends T> it, T t14) {
        return it.hasNext() ? (T) m173055n(it) : t14;
    }

    /* renamed from: p */
    public static <T> T m173057p(Iterator<? extends T> it, T t14) {
        return it.hasNext() ? it.next() : t14;
    }

    /* renamed from: q */
    public static <T> T m173058q(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("expected one element but was: <");
        sb4.append(next);
        for (int i14 = 0; i14 < 4 && it.hasNext(); i14++) {
            sb4.append(", ");
            sb4.append(it.next());
        }
        if (it.hasNext()) {
            sb4.append(", ...");
        }
        sb4.append('>');
        throw new IllegalArgumentException(sb4.toString());
    }

    /* renamed from: r */
    public static <T> int m173059r(Iterator<T> it, InterfaceC52610r<? super T> interfaceC52610r) {
        C52609q.m165297r(interfaceC52610r, "predicate");
        int i14 = 0;
        while (it.hasNext()) {
            if (interfaceC52610r.apply(it.next())) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    /* renamed from: s */
    public static <T> InterfaceC55499i1<T> m173060s(Iterator<? extends T> it) {
        return it instanceof d ? (d) it : new d(it);
    }

    /* renamed from: t */
    public static <T> T m173061t(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    /* renamed from: u */
    public static boolean m173062u(Iterator<?> it, Collection<?> collection) {
        C52609q.m165296q(collection);
        boolean z14 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z14 = true;
            }
        }
        return z14;
    }

    /* renamed from: v */
    public static <T> boolean m173063v(Iterator<T> it, InterfaceC52610r<? super T> interfaceC52610r) {
        C52609q.m165296q(interfaceC52610r);
        boolean z14 = false;
        while (it.hasNext()) {
            if (interfaceC52610r.apply(it.next())) {
                it.remove();
                z14 = true;
            }
        }
        return z14;
    }

    /* renamed from: w */
    public static <T> AbstractC55477b2<T> m173064w(T t14) {
        return new e(t14);
    }
}
