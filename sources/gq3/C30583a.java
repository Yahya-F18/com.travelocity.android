package gq3;

import bq3.C6900b;
import com.google.zxing.WriterException;
import hq3.C32748d;
import hq3.C32749e;
import hq3.EnumC32747c;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import yp3.EnumC85883a;
import yp3.EnumC85885c;
import yp3.InterfaceC85887e;

/* compiled from: PDF417Writer.java */
/* renamed from: gq3.a */
/* loaded from: classes11.dex */
public final class C30583a implements InterfaceC85887e {
    /* renamed from: b */
    public static C6900b m91296b(byte[][] bArr, int i14) {
        int i15 = i14 * 2;
        C6900b c6900b = new C6900b(bArr[0].length + i15, bArr.length + i15);
        c6900b.m29659c();
        int iM29662f = (c6900b.m29662f() - i14) - 1;
        int i16 = 0;
        while (i16 < bArr.length) {
            byte[] bArr2 = bArr[i16];
            for (int i17 = 0; i17 < bArr[0].length; i17++) {
                if (bArr2[i17] == 1) {
                    c6900b.m29664h(i17 + i14, iM29662f);
                }
            }
            i16++;
            iM29662f--;
        }
        return c6900b;
    }

    /* renamed from: c */
    public static C6900b m91297c(C32749e c32749e, String str, int i14, int i15, int i16, int i17) throws WriterException {
        boolean z14;
        c32749e.m97149e(str, i14);
        byte[][] bArrM97135b = c32749e.m97150f().m97135b(1, 4);
        if ((i16 > i15) != (bArrM97135b[0].length < bArrM97135b.length)) {
            bArrM97135b = m91298d(bArrM97135b);
            z14 = true;
        } else {
            z14 = false;
        }
        int length = i15 / bArrM97135b[0].length;
        int length2 = i16 / bArrM97135b.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return m91296b(bArrM97135b, i17);
        }
        byte[][] bArrM97135b2 = c32749e.m97150f().m97135b(length, length << 2);
        if (z14) {
            bArrM97135b2 = m91298d(bArrM97135b2);
        }
        return m91296b(bArrM97135b2, i17);
    }

    /* renamed from: d */
    public static byte[][] m91298d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i14 = 0; i14 < bArr.length; i14++) {
            int length = (bArr.length - i14) - 1;
            for (int i15 = 0; i15 < bArr[0].length; i15++) {
                bArr2[i15][length] = bArr[i14][i15];
            }
        }
        return bArr2;
    }

    @Override // yp3.InterfaceC85887e
    /* renamed from: a */
    public C6900b mo67327a(String str, EnumC85883a enumC85883a, int i14, int i15, Map<EnumC85885c, ?> map) throws WriterException {
        if (enumC85883a != EnumC85883a.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(enumC85883a)));
        }
        C32749e c32749e = new C32749e();
        if (map != null) {
            EnumC85885c enumC85885c = EnumC85885c.PDF417_COMPACT;
            if (map.containsKey(enumC85885c)) {
                c32749e.m97151h(Boolean.valueOf(map.get(enumC85885c).toString()).booleanValue());
            }
            EnumC85885c enumC85885c2 = EnumC85885c.PDF417_COMPACTION;
            if (map.containsKey(enumC85885c2)) {
                c32749e.m97152i(EnumC32747c.valueOf(map.get(enumC85885c2).toString()));
            }
            EnumC85885c enumC85885c3 = EnumC85885c.PDF417_DIMENSIONS;
            if (map.containsKey(enumC85885c3)) {
                C32748d c32748d = (C32748d) map.get(enumC85885c3);
                c32749e.m97153j(c32748d.m97140a(), c32748d.m97142c(), c32748d.m97141b(), c32748d.m97143d());
            }
            EnumC85885c enumC85885c4 = EnumC85885c.MARGIN;
            i = map.containsKey(enumC85885c4) ? Integer.parseInt(map.get(enumC85885c4).toString()) : 30;
            EnumC85885c enumC85885c5 = EnumC85885c.ERROR_CORRECTION;
            i = map.containsKey(enumC85885c5) ? Integer.parseInt(map.get(enumC85885c5).toString()) : 2;
            EnumC85885c enumC85885c6 = EnumC85885c.CHARACTER_SET;
            if (map.containsKey(enumC85885c6)) {
                c32749e.m97154k(Charset.forName(map.get(enumC85885c6).toString()));
            }
        }
        return m91297c(c32749e, str, i, i14, i15, i);
    }
}
