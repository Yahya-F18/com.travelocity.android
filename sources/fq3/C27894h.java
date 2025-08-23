package fq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: Code93Writer.java */
/* renamed from: fq3.h */
/* loaded from: classes11.dex */
public class C27894h extends AbstractC27900n {
    /* renamed from: f */
    public static int m83088f(boolean[] zArr, int i14, int[] iArr) {
        int length = iArr.length;
        int i15 = 0;
        while (i15 < length) {
            int i16 = i14 + 1;
            zArr[i14] = iArr[i15] != 0;
            i15++;
            i14 = i16;
        }
        return 9;
    }

    /* renamed from: g */
    public static int m83089g(String str, int i14) {
        int iIndexOf = 0;
        int i15 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i15;
            i15++;
            if (i15 > i14) {
                i15 = 1;
            }
        }
        return iIndexOf % 47;
    }

    /* renamed from: h */
    private static void m83090h(int i14, int[] iArr) {
        for (int i15 = 0; i15 < 9; i15++) {
            int i16 = 1;
            if (((1 << (8 - i15)) & i14) == 0) {
                i16 = 0;
            }
            iArr[i15] = i16;
        }
    }

    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.CODE_93) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        int[] iArr = new int[9];
        int length2 = ((str.length() + 4) * 9) + 1;
        m83090h(C27893g.f103271b[47], iArr);
        boolean[] zArr = new boolean[length2];
        int iM83088f = m83088f(zArr, 0, iArr);
        for (int i14 = 0; i14 < length; i14++) {
            m83090h(C27893g.f103271b["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i14))], iArr);
            iM83088f += m83088f(zArr, iM83088f, iArr);
        }
        int iM83089g = m83089g(str, 20);
        int[] iArr2 = C27893g.f103271b;
        m83090h(iArr2[iM83089g], iArr);
        int iM83088f2 = iM83088f + m83088f(zArr, iM83088f, iArr);
        m83090h(iArr2[m83089g(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iM83089g), 15)], iArr);
        int iM83088f3 = iM83088f2 + m83088f(zArr, iM83088f2, iArr);
        m83090h(iArr2[47], iArr);
        zArr[iM83088f3 + m83088f(zArr, iM83088f3, iArr)] = true;
        return zArr;
    }
}
