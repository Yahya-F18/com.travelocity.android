package fq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: Code39Writer.java */
/* renamed from: fq3.f */
/* loaded from: classes11.dex */
public final class C27892f extends AbstractC27900n {
    /* renamed from: f */
    public static void m83086f(int i14, int[] iArr) {
        for (int i15 = 0; i15 < 9; i15++) {
            int i16 = 1;
            if (((1 << (8 - i15)) & i14) != 0) {
                i16 = 2;
            }
            iArr[i15] = i16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m83087g(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fq3.C27892f.m83087g(java.lang.String):java.lang.String");
    }

    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.CODE_39) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                break;
            }
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i14)) < 0) {
                str = m83087g(str);
                length = str.length();
                if (length > 80) {
                    throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
                }
            } else {
                i14++;
            }
        }
        int[] iArr = new int[9];
        int i15 = length + 25;
        for (int i16 = 0; i16 < length; i16++) {
            m83086f(C27891e.f103269a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i16))], iArr);
            for (int i17 = 0; i17 < 9; i17++) {
                i15 += iArr[i17];
            }
        }
        boolean[] zArr = new boolean[i15];
        m83086f(148, iArr);
        int iM83091b = AbstractC27900n.m83091b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iM83091b2 = iM83091b + AbstractC27900n.m83091b(zArr, iM83091b, iArr2, false);
        for (int i18 = 0; i18 < length; i18++) {
            m83086f(C27891e.f103269a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i18))], iArr);
            int iM83091b3 = iM83091b2 + AbstractC27900n.m83091b(zArr, iM83091b2, iArr, true);
            iM83091b2 = iM83091b3 + AbstractC27900n.m83091b(zArr, iM83091b3, iArr2, false);
        }
        m83086f(148, iArr);
        AbstractC27900n.m83091b(zArr, iM83091b2, iArr, true);
        return zArr;
    }
}
