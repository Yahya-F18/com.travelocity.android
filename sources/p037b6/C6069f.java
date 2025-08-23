package p037b6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;

/* compiled from: CeaUtil.java */
/* renamed from: b6.f */
/* loaded from: classes12.dex */
public final class C6069f {
    /* renamed from: a */
    public static void m26955a(long j14, C4212y c4212y, InterfaceC6086n0[] interfaceC6086n0Arr) {
        while (true) {
            if (c4212y.m19404a() <= 1) {
                return;
            }
            int iM26957c = m26957c(c4212y);
            int iM26957c2 = m26957c(c4212y);
            int iM19409f = c4212y.m19409f() + iM26957c2;
            if (iM26957c2 == -1 || iM26957c2 > c4212y.m19404a()) {
                C4203p.m19342h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM19409f = c4212y.m19410g();
            } else if (iM26957c == 4 && iM26957c2 >= 8) {
                int iM19388H = c4212y.m19388H();
                int iM19394N = c4212y.m19394N();
                int iM19420q = iM19394N == 49 ? c4212y.m19420q() : 0;
                int iM19388H2 = c4212y.m19388H();
                if (iM19394N == 47) {
                    c4212y.m19402V(1);
                }
                boolean z14 = iM19388H == 181 && (iM19394N == 49 || iM19394N == 47) && iM19388H2 == 3;
                if (iM19394N == 49) {
                    z14 &= iM19420q == 1195456820;
                }
                if (z14) {
                    m26956b(j14, c4212y, interfaceC6086n0Arr);
                }
            }
            c4212y.m19401U(iM19409f);
        }
    }

    /* renamed from: b */
    public static void m26956b(long j14, C4212y c4212y, InterfaceC6086n0[] interfaceC6086n0Arr) {
        int iM19388H = c4212y.m19388H();
        if ((iM19388H & 64) != 0) {
            c4212y.m19402V(1);
            int i14 = (iM19388H & 31) * 3;
            int iM19409f = c4212y.m19409f();
            for (InterfaceC6086n0 interfaceC6086n0 : interfaceC6086n0Arr) {
                c4212y.m19401U(iM19409f);
                interfaceC6086n0.m27025b(c4212y, i14);
                C4176a.m19076g(j14 != -9223372036854775807L);
                interfaceC6086n0.mo21329e(j14, 1, i14, 0, null);
            }
        }
    }

    /* renamed from: c */
    public static int m26957c(C4212y c4212y) {
        int i14 = 0;
        while (c4212y.m19404a() != 0) {
            int iM19388H = c4212y.m19388H();
            i14 += iM19388H;
            if (iM19388H != 255) {
                return i14;
            }
        }
        return -1;
    }
}
