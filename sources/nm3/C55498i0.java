package nm3;

/* compiled from: Hashing.java */
/* renamed from: nm3.i0 */
/* loaded from: classes10.dex */
public final class C55498i0 {
    /* renamed from: a */
    public static int m172853a(int i14, double d14) {
        int iMax = Math.max(i14, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d14 * iHighestOneBit))) {
            return iHighestOneBit;
        }
        int i15 = iHighestOneBit << 1;
        if (i15 > 0) {
            return i15;
        }
        return 1073741824;
    }

    /* renamed from: b */
    public static int m172854b(int i14) {
        return (int) (Integer.rotateLeft((int) (i14 * (-862048943)), 15) * 461845907);
    }

    /* renamed from: c */
    public static int m172855c(Object obj) {
        return m172854b(obj == null ? 0 : obj.hashCode());
    }
}
