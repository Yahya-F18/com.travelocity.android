package fq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;
import yp3.InterfaceC85887e;

/* compiled from: OneDimensionalCodeWriter.java */
/* renamed from: fq3.n */
/* loaded from: classes11.dex */
public abstract class AbstractC27900n implements InterfaceC85887e {
    /* renamed from: b */
    public static int m83091b(boolean[] zArr, int i14, int[] iArr, boolean z14) {
        int i15 = 0;
        for (int i16 : iArr) {
            int i17 = 0;
            while (i17 < i16) {
                zArr[i14] = z14;
                i17++;
                i14++;
            }
            i15 += i16;
            z14 = !z14;
        }
        return i15;
    }

    /* renamed from: e */
    public static C6900b m83092e(boolean[] zArr, int i14, int i15, int i16) {
        int length = zArr.length;
        int i17 = i16 + length;
        int iMax = Math.max(i14, i17);
        int iMax2 = Math.max(1, i15);
        int i18 = iMax / i17;
        int i19 = (iMax - (length * i18)) / 2;
        C6900b c6900b = new C6900b(iMax, iMax2);
        int i24 = 0;
        while (i24 < length) {
            if (zArr[i24]) {
                c6900b.m29665i(i19, 0, i18, iMax2);
            }
            i24++;
            i19 += i18;
        }
        return c6900b;
    }

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws NumberFormatException, WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i14 + 'x' + i15);
        }
        int iMo83093d = mo83093d();
        if (map != null) {
            EnumC85885c enumC85885c = EnumC85885c.MARGIN;
            if (map.containsKey(enumC85885c)) {
                iMo83093d = Integer.parseInt(map.get(enumC85885c).toString());
            }
        }
        return m83092e(mo83083c(str), i14, i15, iMo83093d);
    }

    /* renamed from: c */
    public abstract boolean[] mo83083c(String str);

    /* renamed from: d */
    public int mo83093d() {
        return 10;
    }
}
