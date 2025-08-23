package p037b6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4184e;
import androidx.media3.common.util.C4212y;
import java.util.Collections;
import java.util.List;
import p279h5.C31361a;

/* compiled from: HevcConfig.java */
/* renamed from: b6.d0 */
/* loaded from: classes12.dex */
public final class C6066d0 {

    /* renamed from: a */
    public final List<byte[]> f31748a;

    /* renamed from: b */
    public final int f31749b;

    /* renamed from: c */
    public final int f31750c;

    /* renamed from: d */
    public final int f31751d;

    /* renamed from: e */
    public final int f31752e;

    /* renamed from: f */
    public final int f31753f;

    /* renamed from: g */
    public final int f31754g;

    /* renamed from: h */
    public final int f31755h;

    /* renamed from: i */
    public final int f31756i;

    /* renamed from: j */
    public final float f31757j;

    /* renamed from: k */
    public final String f31758k;

    public C6066d0(List<byte[]> list, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, float f14, String str) {
        this.f31748a = list;
        this.f31749b = i14;
        this.f31750c = i15;
        this.f31751d = i16;
        this.f31752e = i17;
        this.f31753f = i18;
        this.f31754g = i19;
        this.f31755h = i24;
        this.f31756i = i25;
        this.f31757j = f14;
        this.f31758k = str;
    }

    /* renamed from: a */
    public static C6066d0 m26913a(C4212y c4212y) throws ParserException {
        boolean z14;
        int i14;
        try {
            c4212y.m19402V(21);
            int iM19388H = c4212y.m19388H() & 3;
            int iM19388H2 = c4212y.m19388H();
            int iM19409f = c4212y.m19409f();
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                z14 = true;
                if (i16 >= iM19388H2) {
                    break;
                }
                c4212y.m19402V(1);
                int iM19394N = c4212y.m19394N();
                for (int i18 = 0; i18 < iM19394N; i18++) {
                    int iM19394N2 = c4212y.m19394N();
                    i17 += iM19394N2 + 4;
                    c4212y.m19402V(iM19394N2);
                }
                i16++;
            }
            c4212y.m19401U(iM19409f);
            byte[] bArr = new byte[i17];
            int i19 = -1;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            int i27 = -1;
            int i28 = -1;
            int i29 = -1;
            float f14 = 1.0f;
            String strM19125c = null;
            int i34 = 0;
            int i35 = 0;
            while (i34 < iM19388H2) {
                int iM19388H3 = c4212y.m19388H() & 63;
                int iM19394N3 = c4212y.m19394N();
                int i36 = i15;
                while (i36 < iM19394N3) {
                    int iM19394N4 = c4212y.m19394N();
                    boolean z15 = z14;
                    byte[] bArr2 = C31361a.f117454a;
                    int i37 = iM19388H;
                    System.arraycopy(bArr2, i15, bArr, i35, bArr2.length);
                    int length = i35 + bArr2.length;
                    System.arraycopy(c4212y.m19408e(), c4212y.m19409f(), bArr, length, iM19394N4);
                    if (iM19388H3 == 33 && i36 == 0) {
                        C31361a.a aVarM93440h = C31361a.m93440h(bArr, length, length + iM19394N4);
                        i19 = aVarM93440h.f117468k;
                        i24 = aVarM93440h.f117469l;
                        i25 = aVarM93440h.f117463f + 8;
                        i26 = aVarM93440h.f117464g + 8;
                        int i38 = aVarM93440h.f117471n;
                        int i39 = aVarM93440h.f117472o;
                        i14 = iM19388H2;
                        int i44 = aVarM93440h.f117473p;
                        float f15 = aVarM93440h.f117470m;
                        strM19125c = C4184e.m19125c(aVarM93440h.f117458a, aVarM93440h.f117459b, aVarM93440h.f117460c, aVarM93440h.f117461d, aVarM93440h.f117465h, aVarM93440h.f117466i);
                        i29 = i44;
                        f14 = f15;
                        i28 = i39;
                        i27 = i38;
                    } else {
                        i14 = iM19388H2;
                    }
                    i35 = length + iM19394N4;
                    c4212y.m19402V(iM19394N4);
                    i36++;
                    z14 = z15;
                    iM19388H = i37;
                    iM19388H2 = i14;
                    i15 = 0;
                }
                i34++;
                i15 = 0;
            }
            return new C6066d0(i17 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM19388H + 1, i19, i24, i25, i26, i27, i28, i29, f14, strM19125c);
        } catch (ArrayIndexOutOfBoundsException e14) {
            throw ParserException.m18851a("Error parsing HEVC config", e14);
        }
    }
}
