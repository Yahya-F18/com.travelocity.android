package eq3;

import java.util.Arrays;
import yp3.C85884b;

/* compiled from: HighLevelEncoder.java */
/* renamed from: eq3.j */
/* loaded from: classes11.dex */
public final class C25476j {
    /* renamed from: a */
    public static int m75549a(CharSequence charSequence, int i14) {
        int length = charSequence.length();
        int i15 = 0;
        if (i14 < length) {
            char cCharAt = charSequence.charAt(i14);
            while (m75554f(cCharAt) && i14 < length) {
                i15++;
                i14++;
                if (i14 < length) {
                    cCharAt = charSequence.charAt(i14);
                }
            }
        }
        return i15;
    }

    /* renamed from: b */
    public static String m75550b(String str, EnumC25478l enumC25478l, C85884b c85884b, C85884b c85884b2) {
        int iM75531e = 0;
        InterfaceC25473g[] interfaceC25473gArr = {new C25467a(), new C25469c(), new C25479m(), new C25480n(), new C25472f(), new C25468b()};
        C25474h c25474h = new C25474h(str);
        c25474h.m75540n(enumC25478l);
        c25474h.m75538l(c85884b, c85884b2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            c25474h.m75544r((char) 236);
            c25474h.m75539m(2);
            c25474h.f91859f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            c25474h.m75544r((char) 237);
            c25474h.m75539m(2);
            c25474h.f91859f += 7;
        }
        while (c25474h.m75535i()) {
            interfaceC25473gArr[iM75531e].mo75501a(c25474h);
            if (c25474h.m75531e() >= 0) {
                iM75531e = c25474h.m75531e();
                c25474h.m75536j();
            }
        }
        int iM75527a = c25474h.m75527a();
        c25474h.m75542p();
        int iM75565a = c25474h.m75533g().m75565a();
        if (iM75527a < iM75565a && iM75531e != 0 && iM75531e != 5 && iM75531e != 4) {
            c25474h.m75544r((char) 254);
        }
        StringBuilder sbM75528b = c25474h.m75528b();
        if (sbM75528b.length() < iM75565a) {
            sbM75528b.append((char) 129);
        }
        while (sbM75528b.length() < iM75565a) {
            sbM75528b.append(m75563o((char) 129, sbM75528b.length() + 1));
        }
        return c25474h.m75528b().toString();
    }

    /* renamed from: c */
    public static int m75551c(float[] fArr, int[] iArr, int i14, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i15 = 0; i15 < 6; i15++) {
            int iCeil = (int) Math.ceil(fArr[i15]);
            iArr[i15] = iCeil;
            if (i14 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i14 = iCeil;
            }
            if (i14 == iCeil) {
                bArr[i15] = (byte) (bArr[i15] + 1);
            }
        }
        return i14;
    }

    /* renamed from: d */
    public static int m75552d(byte[] bArr) {
        int i14 = 0;
        for (int i15 = 0; i15 < 6; i15++) {
            i14 += bArr[i15];
        }
        return i14;
    }

    /* renamed from: e */
    public static void m75553e(char c14) {
        String hexString = Integer.toHexString(c14);
        throw new IllegalArgumentException("Illegal character: " + c14 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    /* renamed from: f */
    public static boolean m75554f(char c14) {
        return c14 >= '0' && c14 <= '9';
    }

    /* renamed from: g */
    public static boolean m75555g(char c14) {
        return c14 >= 128 && c14 <= 255;
    }

    /* renamed from: h */
    public static boolean m75556h(char c14) {
        if (c14 == ' ') {
            return true;
        }
        if (c14 < '0' || c14 > '9') {
            return c14 >= 'A' && c14 <= 'Z';
        }
        return true;
    }

    /* renamed from: i */
    public static boolean m75557i(char c14) {
        return c14 >= ' ' && c14 <= '^';
    }

    /* renamed from: j */
    public static boolean m75558j(char c14) {
        if (c14 == ' ') {
            return true;
        }
        if (c14 < '0' || c14 > '9') {
            return c14 >= 'a' && c14 <= 'z';
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m75559k(char c14) {
        if (m75561m(c14) || c14 == ' ') {
            return true;
        }
        if (c14 < '0' || c14 > '9') {
            return c14 >= 'A' && c14 <= 'Z';
        }
        return true;
    }

    /* renamed from: l */
    public static boolean m75560l(char c14) {
        return false;
    }

    /* renamed from: m */
    public static boolean m75561m(char c14) {
        return c14 == '\r' || c14 == '*' || c14 == '>';
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x01d8, code lost:
    
        return r17;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m75562n(java.lang.CharSequence r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eq3.C25476j.m75562n(java.lang.CharSequence, int, int):int");
    }

    /* renamed from: o */
    public static char m75563o(char c14, int i14) {
        int i15 = c14 + ((i14 * 149) % 253) + 1;
        if (i15 > 254) {
            i15 -= 254;
        }
        return (char) i15;
    }
}
