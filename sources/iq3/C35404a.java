package iq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import java.util.Map;
import jq3.EnumC37812a;
import kq3.C41557b;
import kq3.C41558c;
import kq3.C41561f;
import yp3.EnumC85883a;
import yp3.EnumC85885c;
import yp3.InterfaceC85887e;

/* compiled from: QRCodeWriter.java */
/* renamed from: iq3.a */
/* loaded from: classes11.dex */
public final class C35404a implements InterfaceC85887e {
    /* renamed from: b */
    public static C6900b m105778b(C41561f c41561f, int i14, int i15, int i16) {
        C41557b c41557bM131021a = c41561f.m131021a();
        if (c41557bM131021a == null) {
            throw new IllegalStateException();
        }
        int iM130968e = c41557bM131021a.m130968e();
        int iM130967d = c41557bM131021a.m130967d();
        int i17 = i16 << 1;
        int i18 = iM130968e + i17;
        int i19 = i17 + iM130967d;
        int iMax = Math.max(i14, i18);
        int iMax2 = Math.max(i15, i19);
        int iMin = Math.min(iMax / i18, iMax2 / i19);
        int i24 = (iMax - (iM130968e * iMin)) / 2;
        int i25 = (iMax2 - (iM130967d * iMin)) / 2;
        C6900b c6900b = new C6900b(iMax, iMax2);
        int i26 = 0;
        while (i26 < iM130967d) {
            int i27 = 0;
            int i28 = i24;
            while (i27 < iM130968e) {
                if (c41557bM131021a.m130965b(i27, i26) == 1) {
                    c6900b.m29665i(i28, i25, iMin, iMin);
                }
                i27++;
                i28 += iMin;
            }
            i26++;
            i25 += iMin;
        }
        return c6900b;
    }

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws NumberFormatException, WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC85883a != EnumC85883a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC85883a)));
        }
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i14 + 'x' + i15);
        }
        EnumC37812a enumC37812aValueOf = EnumC37812a.L;
        int i16 = 4;
        if (map != null) {
            EnumC85885c enumC85885c = EnumC85885c.ERROR_CORRECTION;
            if (map.containsKey(enumC85885c)) {
                enumC37812aValueOf = EnumC37812a.valueOf(map.get(enumC85885c).toString());
            }
            EnumC85885c enumC85885c2 = EnumC85885c.MARGIN;
            if (map.containsKey(enumC85885c2)) {
                i16 = Integer.parseInt(map.get(enumC85885c2).toString());
            }
        }
        return m105778b(C41558c.m130984n(str, enumC37812aValueOf, map), i14, i15, i16);
    }
}
