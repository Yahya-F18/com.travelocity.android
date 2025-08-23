package fq3;

import bq3.C6900b;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* compiled from: EAN8Writer.java */
/* renamed from: fq3.k */
/* loaded from: classes11.dex */
public final class C27897k extends AbstractC27903q {
    @Override // fq3.AbstractC27900n, yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a == EnumC85883a.EAN_8) {
            return super.mo67327a(str, enumC85883a, i14, i15, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(enumC85883a)));
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC27902p.m83095b(str);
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
        boolean[] zArr = new boolean[67];
        int iM83091b = AbstractC27900n.m83091b(zArr, 0, AbstractC27902p.f103278a, true);
        for (int i14 = 0; i14 <= 3; i14++) {
            iM83091b += AbstractC27900n.m83091b(zArr, iM83091b, AbstractC27902p.f103281d[Character.digit(str.charAt(i14), 10)], false);
        }
        int iM83091b2 = iM83091b + AbstractC27900n.m83091b(zArr, iM83091b, AbstractC27902p.f103279b, false);
        for (int i15 = 4; i15 <= 7; i15++) {
            iM83091b2 += AbstractC27900n.m83091b(zArr, iM83091b2, AbstractC27902p.f103281d[Character.digit(str.charAt(i15), 10)], true);
        }
        AbstractC27900n.m83091b(zArr, iM83091b2, AbstractC27902p.f103278a, true);
        return zArr;
    }
}
