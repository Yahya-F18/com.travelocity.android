package nm3;

import java.util.Arrays;
import java.util.Map;

/* compiled from: Platform.java */
/* renamed from: nm3.j1 */
/* loaded from: classes10.dex */
public final class C55502j1 {
    /* renamed from: a */
    public static <T> T[] m172870a(Object[] objArr, int i14, int i15, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i14, i15, tArr.getClass());
    }

    /* renamed from: b */
    public static <T> T[] m172871b(T[] tArr, int i14) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i14);
    }

    /* renamed from: c */
    public static <K, V> Map<K, V> m172872c(int i14) {
        return C55545y.m173235z(i14);
    }
}
