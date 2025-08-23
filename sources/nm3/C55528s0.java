package nm3;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import mm3.C52609q;
import mm3.InterfaceC52610r;

/* compiled from: Iterables.java */
/* renamed from: nm3.s0 */
/* loaded from: classes10.dex */
public final class C55528s0 {
    /* renamed from: a */
    public static <T> boolean m173030a(Iterable<T> iterable, InterfaceC52610r<? super T> interfaceC52610r) {
        return C55531t0.m173044c(iterable.iterator(), interfaceC52610r);
    }

    /* renamed from: b */
    public static <E> Collection<E> m173031b(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C55537v0.m173079i(iterable.iterator());
    }

    /* renamed from: c */
    public static <T> T m173032c(Iterable<T> iterable, int i14) {
        C52609q.m165296q(iterable);
        return iterable instanceof List ? (T) ((List) iterable).get(i14) : (T) C55531t0.m173054m(iterable.iterator(), i14);
    }

    /* renamed from: d */
    public static <T> T m173033d(Iterable<? extends T> iterable, T t14) {
        return (T) C55531t0.m173057p(iterable.iterator(), t14);
    }

    /* renamed from: e */
    public static <T> T m173034e(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) C55531t0.m173055n(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) m173036g(list);
    }

    /* renamed from: f */
    public static <T> T m173035f(Iterable<? extends T> iterable, T t14) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t14;
            }
            if (iterable instanceof List) {
                return (T) m173036g(C55537v0.m173071a(iterable));
            }
        }
        return (T) C55531t0.m173056o(iterable.iterator(), t14);
    }

    /* renamed from: g */
    public static <T> T m173036g(List<T> list) {
        return list.get(list.size() - 1);
    }

    /* renamed from: h */
    public static <T> T m173037h(Iterable<T> iterable) {
        return (T) C55531t0.m173058q(iterable.iterator());
    }

    /* renamed from: i */
    public static <T> boolean m173038i(Iterable<T> iterable, InterfaceC52610r<? super T> interfaceC52610r) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m173039j((List) iterable, (InterfaceC52610r) C52609q.m165296q(interfaceC52610r)) : C55531t0.m173063v(iterable.iterator(), interfaceC52610r);
    }

    /* renamed from: j */
    public static <T> boolean m173039j(List<T> list, InterfaceC52610r<? super T> interfaceC52610r) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < list.size()) {
            T t14 = list.get(i14);
            if (!interfaceC52610r.apply(t14)) {
                if (i14 > i15) {
                    try {
                        list.set(i15, t14);
                    } catch (IllegalArgumentException unused) {
                        m173040k(list, interfaceC52610r, i15, i14);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m173040k(list, interfaceC52610r, i15, i14);
                        return true;
                    }
                }
                i15++;
            }
            i14++;
        }
        list.subList(i15, list.size()).clear();
        return i14 != i15;
    }

    /* renamed from: k */
    public static <T> void m173040k(List<T> list, InterfaceC52610r<? super T> interfaceC52610r, int i14, int i15) {
        for (int size = list.size() - 1; size > i15; size--) {
            if (interfaceC52610r.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i16 = i15 - 1; i16 >= i14; i16--) {
            list.remove(i16);
        }
    }

    /* renamed from: l */
    public static Object[] m173041l(Iterable<?> iterable) {
        return m173031b(iterable).toArray();
    }
}
