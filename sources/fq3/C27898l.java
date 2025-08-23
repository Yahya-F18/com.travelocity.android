package fq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: ITFWriter.java */
/* renamed from: fq3.l */
/* loaded from: classes11.dex */
public final class C27898l extends AbstractC27900n {

    /* renamed from: a */
    public static final int[] f103274a = {1, 1, 1, 1};

    /* renamed from: b */
    public static final int[] f103275b = {3, 1, 1};

    /* renamed from: c */
    public static final int[][] f103276c = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.ITF) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iM83091b = AbstractC27900n.m83091b(zArr, 0, f103274a, true);
        for (int i14 = 0; i14 < length; i14 += 2) {
            int iDigit = Character.digit(str.charAt(i14), 10);
            int iDigit2 = Character.digit(str.charAt(i14 + 1), 10);
            int[] iArr = new int[10];
            for (int i15 = 0; i15 < 5; i15++) {
                int i16 = i15 * 2;
                int[][] iArr2 = f103276c;
                iArr[i16] = iArr2[iDigit][i15];
                iArr[i16 + 1] = iArr2[iDigit2][i15];
            }
            iM83091b += AbstractC27900n.m83091b(zArr, iM83091b, iArr, true);
        }
        AbstractC27900n.m83091b(zArr, iM83091b, f103275b, true);
        return zArr;
    }
}
