package fq3;

import bq3.C6900b;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: EAN13Writer.java */
/* renamed from: fq3.j */
/* loaded from: classes11.dex */
public final class C27896j extends AbstractC27903q {
    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.EAN_13) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + AbstractC27902p.m83095b(str);
            } catch (FormatException e14) {
                throw new IllegalArgumentException(e14);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!AbstractC27902p.m83094a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        int i14 = C27895i.f103273f[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iM83091b = AbstractC27900n.m83091b(zArr, 0, AbstractC27902p.f103278a, true);
        for (int i15 = 1; i15 <= 6; i15++) {
            int iDigit = Character.digit(str.charAt(i15), 10);
            if (((i14 >> (6 - i15)) & 1) == 1) {
                iDigit += 10;
            }
            iM83091b += AbstractC27900n.m83091b(zArr, iM83091b, AbstractC27902p.f103282e[iDigit], false);
        }
        int iM83091b2 = iM83091b + AbstractC27900n.m83091b(zArr, iM83091b, AbstractC27902p.f103279b, false);
        for (int i16 = 7; i16 <= 12; i16++) {
            iM83091b2 += AbstractC27900n.m83091b(zArr, iM83091b2, AbstractC27902p.f103281d[Character.digit(str.charAt(i16), 10)], true);
        }
        AbstractC27900n.m83091b(zArr, iM83091b2, AbstractC27902p.f103278a, true);
        return zArr;
    }
}
