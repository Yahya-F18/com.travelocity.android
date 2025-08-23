package nm3;

/* compiled from: ObjectArrays.java */
/* renamed from: nm3.g1 */
/* loaded from: classes10.dex */
public final class C55493g1 {
    /* renamed from: a */
    public static Object m172843a(Object obj, int i14) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i14);
    }

    /* renamed from: b */
    public static Object[] m172844b(Object... objArr) {
        m172845c(objArr, objArr.length);
        return objArr;
    }

    /* renamed from: c */
    public static Object[] m172845c(Object[] objArr, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            m172843a(objArr[i15], i15);
        }
        return objArr;
    }

    /* renamed from: d */
    public static <T> T[] m172846d(T[] tArr, int i14) {
        return (T[]) C55502j1.m172871b(tArr, i14);
    }
}
