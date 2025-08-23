package fq3;

import com.google.zxing.FormatException;

/* compiled from: UPCEANReader.java */
/* renamed from: fq3.p */
/* loaded from: classes11.dex */
public abstract class AbstractC27902p extends AbstractC27899m {

    /* renamed from: a */
    public static final int[] f103278a = {1, 1, 1};

    /* renamed from: b */
    public static final int[] f103279b = {1, 1, 1, 1, 1};

    /* renamed from: c */
    public static final int[] f103280c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d */
    public static final int[][] f103281d;

    /* renamed from: e */
    public static final int[][] f103282e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f103281d = iArr;
        int[][] iArr2 = new int[20][];
        f103282e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i14 = 10; i14 < 20; i14++) {
            int[] iArr3 = f103281d[i14 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i15 = 0; i15 < iArr3.length; i15++) {
                iArr4[i15] = iArr3[(iArr3.length - i15) - 1];
            }
            f103282e[i14] = iArr4;
        }
    }

    /* renamed from: a */
    public static boolean m83094a(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i14 = length - 1;
        return m83095b(charSequence.subSequence(0, i14)) == Character.digit(charSequence.charAt(i14), 10);
    }

    /* renamed from: b */
    public static int m83095b(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i14 = 0;
        for (int i15 = length - 1; i15 >= 0; i15 -= 2) {
            int iCharAt = charSequence.charAt(i15) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.m55072a();
            }
            i14 += iCharAt;
        }
        int i16 = i14 * 3;
        for (int i17 = length - 2; i17 >= 0; i17 -= 2) {
            int iCharAt2 = charSequence.charAt(i17) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.m55072a();
            }
            i16 += iCharAt2;
        }
        return (1000 - i16) % 10;
    }
}
