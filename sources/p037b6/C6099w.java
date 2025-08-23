package p037b6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;

/* compiled from: FlacFrameReader.java */
/* renamed from: b6.w */
/* loaded from: classes12.dex */
public final class C6099w {

    /* compiled from: FlacFrameReader.java */
    /* renamed from: b6.w$a */
    public static final class a {

        /* renamed from: a */
        public long f31913a;
    }

    /* renamed from: a */
    public static boolean m27059a(C4212y c4212y, C6102z c6102z, int i14) {
        int iM27068j = m27068j(c4212y, i14);
        return iM27068j != -1 && iM27068j <= c6102z.f31918b;
    }

    /* renamed from: b */
    public static boolean m27060b(C4212y c4212y, int i14) {
        return c4212y.m19388H() == C4197k0.m19308y(c4212y.m19408e(), i14, c4212y.m19409f() - 1, 0);
    }

    /* renamed from: c */
    public static boolean m27061c(C4212y c4212y, C6102z c6102z, boolean z14, a aVar) {
        try {
            long jM19395O = c4212y.m19395O();
            if (!z14) {
                jM19395O *= c6102z.f31918b;
            }
            aVar.f31913a = jM19395O;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m27062d(C4212y c4212y, C6102z c6102z, int i14, a aVar) {
        int iM19409f = c4212y.m19409f();
        long jM19390J = c4212y.m19390J();
        long j14 = jM19390J >>> 16;
        if (j14 != i14) {
            return false;
        }
        return m27065g((int) ((jM19390J >> 4) & 15), c6102z) && m27064f((int) ((jM19390J >> 1) & 7), c6102z) && !(((jM19390J & 1) > 1L ? 1 : ((jM19390J & 1) == 1L ? 0 : -1)) == 0) && m27061c(c4212y, c6102z, ((j14 & 1) > 1L ? 1 : ((j14 & 1) == 1L ? 0 : -1)) == 0, aVar) && m27059a(c4212y, c6102z, (int) ((jM19390J >> 12) & 15)) && m27063e(c4212y, c6102z, (int) ((jM19390J >> 8) & 15)) && m27060b(c4212y, iM19409f);
    }

    /* renamed from: e */
    public static boolean m27063e(C4212y c4212y, C6102z c6102z, int i14) {
        int i15 = c6102z.f31921e;
        if (i14 == 0) {
            return true;
        }
        if (i14 <= 11) {
            return i14 == c6102z.f31922f;
        }
        if (i14 == 12) {
            return c4212y.m19388H() * 1000 == i15;
        }
        if (i14 <= 14) {
            int iM19394N = c4212y.m19394N();
            if (i14 == 14) {
                iM19394N *= 10;
            }
            if (iM19394N == i15) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m27064f(int i14, C6102z c6102z) {
        return i14 == 0 || i14 == c6102z.f31925i;
    }

    /* renamed from: g */
    public static boolean m27065g(int i14, C6102z c6102z) {
        return i14 <= 7 ? i14 == c6102z.f31923g - 1 : i14 <= 10 && c6102z.f31923g == 2;
    }

    /* renamed from: h */
    public static boolean m27066h(InterfaceC6093r interfaceC6093r, C6102z c6102z, int i14, a aVar) throws IOException {
        long jMo26886k = interfaceC6093r.mo26886k();
        byte[] bArr = new byte[2];
        interfaceC6093r.mo26883h(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i14) {
            interfaceC6093r.mo26885j();
            interfaceC6093r.mo26887l((int) (jMo26886k - interfaceC6093r.getPosition()));
            return false;
        }
        C4212y c4212y = new C4212y(16);
        System.arraycopy(bArr, 0, c4212y.m19408e(), 0, 2);
        c4212y.m19400T(C6096t.m27055c(interfaceC6093r, c4212y.m19408e(), 2, 14));
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26887l((int) (jMo26886k - interfaceC6093r.getPosition()));
        return m27062d(c4212y, c6102z, i14, aVar);
    }

    /* renamed from: i */
    public static long m27067i(InterfaceC6093r interfaceC6093r, C6102z c6102z) throws IOException {
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26887l(1);
        byte[] bArr = new byte[1];
        interfaceC6093r.mo26883h(bArr, 0, 1);
        boolean z14 = (bArr[0] & 1) == 1;
        interfaceC6093r.mo26887l(2);
        int i14 = z14 ? 7 : 6;
        C4212y c4212y = new C4212y(i14);
        c4212y.m19400T(C6096t.m27055c(interfaceC6093r, c4212y.m19408e(), 0, i14));
        interfaceC6093r.mo26885j();
        a aVar = new a();
        if (m27061c(c4212y, c6102z, z14, aVar)) {
            return aVar.f31913a;
        }
        throw ParserException.m18851a(null, null);
    }

    /* renamed from: j */
    public static int m27068j(C4212y c4212y, int i14) {
        switch (i14) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i14 - 2);
            case 6:
                return c4212y.m19388H() + 1;
            case 7:
                return c4212y.m19394N() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i14 - 8);
            default:
                return -1;
        }
    }
}
