package fq3;

import bq3.C6900b;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: UPCEWriter.java */
/* renamed from: fq3.s */
/* loaded from: classes11.dex */
public final class C27905s extends AbstractC27903q {
    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.UPC_E) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC27902p.m83095b(C27904r.m83096c(str));
            } catch (FormatException e14) {
                throw new IllegalArgumentException(e14);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!AbstractC27902p.m83094a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i14 = C27904r.f103284g[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM83091b = AbstractC27900n.m83091b(zArr, 0, AbstractC27902p.f103278a, true);
        for (int i15 = 1; i15 <= 6; i15++) {
            int iDigit2 = Character.digit(str.charAt(i15), 10);
            if (((i14 >> (6 - i15)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM83091b += AbstractC27900n.m83091b(zArr, iM83091b, AbstractC27902p.f103282e[iDigit2], false);
        }
        AbstractC27900n.m83091b(zArr, iM83091b, AbstractC27902p.f103280c, false);
        return zArr;
    }
}
