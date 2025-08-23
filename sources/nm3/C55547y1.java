package nm3;

import java.util.Comparator;
import java.util.SortedSet;
import mm3.C52609q;

/* compiled from: SortedIterables.java */
/* renamed from: nm3.y1 */
/* loaded from: classes10.dex */
public final class C55547y1 {
    /* renamed from: a */
    public static <E> Comparator<? super E> m173277a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? AbstractC55496h1.m172848d() : comparator;
    }

    /* renamed from: b */
    public static boolean m173278b(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        C52609q.m165296q(comparator);
        C52609q.m165296q(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m173277a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof InterfaceC55544x1)) {
                return false;
            }
            comparator2 = ((InterfaceC55544x1) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
