package dq3;

import bq3.C6900b;
import eq3.C25471e;
import eq3.C25475i;
import eq3.C25476j;
import eq3.C25477k;
import eq3.EnumC25478l;
import java.util.Map;
import kq3.C41557b;
import yp3.C85884b;
import yp3.EnumC85883a;
import yp3.EnumC85885c;
import yp3.InterfaceC85887e;

/* compiled from: DataMatrixWriter.java */
/* renamed from: dq3.a */
/* loaded from: classes11.dex */
public final class C22979a implements InterfaceC85887e {
    /* renamed from: b */
    public static C6900b m67325b(C41557b c41557b, int i14, int i15) {
        C6900b c6900b;
        int iM130968e = c41557b.m130968e();
        int iM130967d = c41557b.m130967d();
        int iMax = Math.max(i14, iM130968e);
        int iMax2 = Math.max(i15, iM130967d);
        int iMin = Math.min(iMax / iM130968e, iMax2 / iM130967d);
        int i16 = (iMax - (iM130968e * iMin)) / 2;
        int i17 = (iMax2 - (iM130967d * iMin)) / 2;
        if (i15 < iM130967d || i14 < iM130968e) {
            c6900b = new C6900b(iM130968e, iM130967d);
            i16 = 0;
            i17 = 0;
        } else {
            c6900b = new C6900b(i14, i15);
        }
        c6900b.m29659c();
        int i18 = 0;
        while (i18 < iM130967d) {
            int i19 = i16;
            int i24 = 0;
            while (i24 < iM130968e) {
                if (c41557b.m130965b(i24, i18) == 1) {
                    c6900b.m29665i(i19, i17, iMin, iMin);
                }
                i24++;
                i19 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return c6900b;
    }

    /* renamed from: c */
    public static C6900b m67326c(C25471e c25471e, C25477k c25477k, int i14, int i15) {
        int iM75570h = c25477k.m75570h();
        int iM75569g = c25477k.m75569g();
        C41557b c41557b = new C41557b(c25477k.m75572j(), c25477k.m75571i());
        int i16 = 0;
        for (int i17 = 0; i17 < iM75569g; i17++) {
            if (i17 % c25477k.f91873e == 0) {
                int i18 = 0;
                for (int i19 = 0; i19 < c25477k.m75572j(); i19++) {
                    c41557b.m130970g(i18, i16, i19 % 2 == 0);
                    i18++;
                }
                i16++;
            }
            int i24 = 0;
            for (int i25 = 0; i25 < iM75570h; i25++) {
                if (i25 % c25477k.f91872d == 0) {
                    c41557b.m130970g(i24, i16, true);
                    i24++;
                }
                c41557b.m130970g(i24, i16, c25471e.m75517e(i25, i17));
                int i26 = i24 + 1;
                int i27 = c25477k.f91872d;
                if (i25 % i27 == i27 - 1) {
                    c41557b.m130970g(i26, i16, i17 % 2 == 0);
                    i24 += 2;
                } else {
                    i24 = i26;
                }
            }
            int i28 = i16 + 1;
            int i29 = c25477k.f91873e;
            if (i17 % i29 == i29 - 1) {
                int i34 = 0;
                for (int i35 = 0; i35 < c25477k.m75572j(); i35++) {
                    c41557b.m130970g(i34, i28, true);
                    i34++;
                }
                i16 += 2;
            } else {
                i16 = i28;
            }
        }
        return m67325b(c41557b, i14, i15);
    }

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) {
        C85884b c85884b;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC85883a != EnumC85883a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(enumC85883a)));
        }
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i14 + 'x' + i15);
        }
        EnumC25478l enumC25478l = EnumC25478l.FORCE_NONE;
        C85884b c85884b2 = null;
        if (map != null) {
            EnumC25478l enumC25478l2 = (EnumC25478l) map.get(EnumC85885c.DATA_MATRIX_SHAPE);
            if (enumC25478l2 != null) {
                enumC25478l = enumC25478l2;
            }
            C85884b c85884b3 = (C85884b) map.get(EnumC85885c.MIN_SIZE);
            if (c85884b3 == null) {
                c85884b3 = null;
            }
            c85884b = (C85884b) map.get(EnumC85885c.MAX_SIZE);
            if (c85884b == null) {
                c85884b = null;
            }
            c85884b2 = c85884b3;
        } else {
            c85884b = null;
        }
        String strM75550b = C25476j.m75550b(str, enumC25478l, c85884b2, c85884b);
        C25477k c25477kM75564l = C25477k.m75564l(strM75550b.length(), enumC25478l, c85884b2, c85884b, true);
        C25471e c25471e = new C25471e(C25475i.m75548c(strM75550b, c25477kM75564l), c25477kM75564l.m75570h(), c25477kM75564l.m75569g());
        c25471e.m75520h();
        return m67326c(c25471e, c25477kM75564l, i14, i15);
    }
}
