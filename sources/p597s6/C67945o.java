package p597s6;

import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.InterfaceC6093r;

/* compiled from: Sniffer.java */
/* renamed from: s6.o */
/* loaded from: classes12.dex */
public final class C67945o {

    /* renamed from: a */
    public static final int[] f271704a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: a */
    public static boolean m213360a(int i14, boolean z14) {
        if ((i14 >>> 8) == 3368816) {
            return true;
        }
        if (i14 == 1751476579 && z14) {
            return true;
        }
        for (int i15 : f271704a) {
            if (i15 == i14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m213361b(InterfaceC6093r interfaceC6093r) throws IOException {
        return m213362c(interfaceC6093r, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static boolean m213362c(InterfaceC6093r interfaceC6093r, boolean z14, boolean z15) throws IOException {
        boolean z16;
        boolean z17;
        int i14;
        int i15;
        boolean z18;
        long length = interfaceC6093r.getLength();
        long j14 = -1;
        int i16 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j15 = 4096;
        if (i16 != 0 && length <= 4096) {
            j15 = length;
        }
        int i17 = (int) j15;
        C4212y c4212y = new C4212y(64);
        int i18 = 0;
        int i19 = 0;
        boolean z19 = false;
        while (i19 < i17) {
            c4212y.m19397Q(8);
            if (!interfaceC6093r.mo26884i(c4212y.m19408e(), i18, 8, true)) {
                break;
            }
            long jM19390J = c4212y.m19390J();
            int iM19420q = c4212y.m19420q();
            if (jM19390J == 1) {
                interfaceC6093r.mo26883h(c4212y.m19408e(), 8, 8);
                c4212y.m19400T(16);
                z17 = i18;
                i14 = i19;
                i15 = 16;
                jM19390J = c4212y.m19381A();
            } else {
                if (jM19390J == 0) {
                    long length2 = interfaceC6093r.getLength();
                    if (length2 != j14) {
                        jM19390J = (length2 - interfaceC6093r.mo26886k()) + 8;
                    }
                }
                z17 = i18;
                i14 = i19;
                i15 = 8;
            }
            long j16 = i15;
            if (jM19390J < j16) {
                return z17;
            }
            int i24 = i14 + i15;
            boolean z24 = z17;
            if (iM19420q == 1836019574) {
                i17 += (int) jM19390J;
                if (i16 != 0 && i17 > length) {
                    i17 = (int) length;
                }
                i19 = i24;
                i18 = z24 ? 1 : 0;
                j14 = -1;
            } else {
                if (iM19420q == 1836019558 || iM19420q == 1836475768) {
                    z16 = true;
                    break;
                }
                if (iM19420q == 1835295092) {
                    z19 = true;
                }
                int i25 = i16;
                if ((i24 + jM19390J) - j16 >= i17) {
                    z16 = z24 ? 1 : 0;
                    break;
                }
                int i26 = (int) (jM19390J - j16);
                i19 = i24 + i26;
                if (iM19420q == 1718909296) {
                    if (i26 < 8) {
                        return z24;
                    }
                    c4212y.m19397Q(i26);
                    interfaceC6093r.mo26883h(c4212y.m19408e(), z24 ? 1 : 0, i26);
                    int i27 = i26 / 4;
                    int i28 = 0;
                    while (true) {
                        if (i28 >= i27) {
                            z18 = z19;
                            break;
                        }
                        if (i28 == 1) {
                            c4212y.m19402V(4);
                        } else if (m213360a(c4212y.m19420q(), z15)) {
                            z18 = true;
                            break;
                        }
                        i28++;
                    }
                    if (!z18) {
                        return false;
                    }
                    z19 = z18;
                } else if (i26 != 0) {
                    interfaceC6093r.mo26887l(i26);
                }
                i16 = i25;
                j14 = -1;
                i18 = 0;
            }
        }
        z16 = false;
        return z19 && z14 == z16;
    }

    /* renamed from: d */
    public static boolean m213363d(InterfaceC6093r interfaceC6093r, boolean z14) throws IOException {
        return m213362c(interfaceC6093r, false, z14);
    }
}
