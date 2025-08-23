package zp3;

import aq3.C5091a;
import aq3.C5093c;
import bq3.C6900b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;
import yp3.InterfaceC85887e;

/* compiled from: AztecWriter.java */
/* renamed from: zp3.a */
/* loaded from: classes11.dex */
public final class C88169a implements InterfaceC85887e {
    /* renamed from: b */
    public static C6900b m277443b(String str, EnumC85883a enumC85883a, int i14, int i15, Charset charset, int i16, int i17) {
        if (enumC85883a == EnumC85883a.AZTEC) {
            return m277444c(C5093c.m24055d(str.getBytes(charset), i16, i17), i14, i15);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(enumC85883a)));
    }

    /* renamed from: c */
    public static C6900b m277444c(C5091a c5091a, int i14, int i15) {
        C6900b c6900bM24045a = c5091a.m24045a();
        if (c6900bM24045a == null) {
            throw new IllegalStateException();
        }
        int iM29663g = c6900bM24045a.m29663g();
        int iM29662f = c6900bM24045a.m29662f();
        int iMax = Math.max(i14, iM29663g);
        int iMax2 = Math.max(i15, iM29662f);
        int iMin = Math.min(iMax / iM29663g, iMax2 / iM29662f);
        int i16 = (iMax - (iM29663g * iMin)) / 2;
        int i17 = (iMax2 - (iM29662f * iMin)) / 2;
        C6900b c6900b = new C6900b(iMax, iMax2);
        int i18 = 0;
        while (i18 < iM29662f) {
            int i19 = 0;
            int i24 = i16;
            while (i19 < iM29663g) {
                if (c6900bM24045a.m29661e(i19, i18)) {
                    c6900b.m29665i(i24, i17, iMin, iMin);
                }
                i19++;
                i24 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return c6900b;
    }

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws NumberFormatException {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i16 = 0;
        if (map != null) {
            EnumC85885c enumC85885c = EnumC85885c.CHARACTER_SET;
            if (map.containsKey(enumC85885c)) {
                charsetForName = Charset.forName(map.get(enumC85885c).toString());
            }
            EnumC85885c enumC85885c2 = EnumC85885c.ERROR_CORRECTION;
            i = map.containsKey(enumC85885c2) ? Integer.parseInt(map.get(enumC85885c2).toString()) : 33;
            EnumC85885c enumC85885c3 = EnumC85885c.AZTEC_LAYERS;
            if (map.containsKey(enumC85885c3)) {
                i16 = Integer.parseInt(map.get(enumC85885c3).toString());
            }
        }
        return m277443b(str, enumC85883a, i14, i15, charsetForName, i, i16);
    }
}
