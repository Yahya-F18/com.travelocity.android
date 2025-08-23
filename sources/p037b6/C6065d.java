package p037b6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4184e;
import androidx.media3.common.util.C4212y;
import java.util.ArrayList;
import java.util.List;
import p279h5.C31361a;

/* compiled from: AvcConfig.java */
/* renamed from: b6.d */
/* loaded from: classes12.dex */
public final class C6065d {

    /* renamed from: a */
    public final List<byte[]> f31737a;

    /* renamed from: b */
    public final int f31738b;

    /* renamed from: c */
    public final int f31739c;

    /* renamed from: d */
    public final int f31740d;

    /* renamed from: e */
    public final int f31741e;

    /* renamed from: f */
    public final int f31742f;

    /* renamed from: g */
    public final int f31743g;

    /* renamed from: h */
    public final int f31744h;

    /* renamed from: i */
    public final int f31745i;

    /* renamed from: j */
    public final float f31746j;

    /* renamed from: k */
    public final String f31747k;

    public C6065d(List<byte[]> list, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, float f14, String str) {
        this.f31737a = list;
        this.f31738b = i14;
        this.f31739c = i15;
        this.f31740d = i16;
        this.f31741e = i17;
        this.f31742f = i18;
        this.f31743g = i19;
        this.f31744h = i24;
        this.f31745i = i25;
        this.f31746j = f14;
        this.f31747k = str;
    }

    /* renamed from: a */
    public static byte[] m26911a(C4212y c4212y) {
        int iM19394N = c4212y.m19394N();
        int iM19409f = c4212y.m19409f();
        c4212y.m19402V(iM19394N);
        return C4184e.m19126d(c4212y.m19408e(), iM19409f, iM19394N);
    }

    /* renamed from: b */
    public static C6065d m26912b(C4212y c4212y) throws ParserException {
        String strM19123a;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f14;
        int i24;
        try {
            c4212y.m19402V(4);
            int iM19388H = (c4212y.m19388H() & 3) + 1;
            if (iM19388H == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM19388H2 = c4212y.m19388H() & 31;
            for (int i25 = 0; i25 < iM19388H2; i25++) {
                arrayList.add(m26911a(c4212y));
            }
            int iM19388H3 = c4212y.m19388H();
            for (int i26 = 0; i26 < iM19388H3; i26++) {
                arrayList.add(m26911a(c4212y));
            }
            if (iM19388H2 > 0) {
                C31361a.c cVarM93444l = C31361a.m93444l((byte[]) arrayList.get(0), iM19388H, ((byte[]) arrayList.get(0)).length);
                int i27 = cVarM93444l.f117482f;
                int i28 = cVarM93444l.f117483g;
                int i29 = cVarM93444l.f117485i + 8;
                int i34 = cVarM93444l.f117486j + 8;
                int i35 = cVarM93444l.f117493q;
                int i36 = cVarM93444l.f117494r;
                int i37 = cVarM93444l.f117495s;
                float f15 = cVarM93444l.f117484h;
                strM19123a = C4184e.m19123a(cVarM93444l.f117477a, cVarM93444l.f117478b, cVarM93444l.f117479c);
                i18 = i36;
                i19 = i37;
                f14 = f15;
                i16 = i29;
                i17 = i34;
                i24 = i35;
                i14 = i27;
                i15 = i28;
            } else {
                strM19123a = null;
                i14 = -1;
                i15 = -1;
                i16 = -1;
                i17 = -1;
                i18 = -1;
                i19 = -1;
                f14 = 1.0f;
                i24 = -1;
            }
            return new C6065d(arrayList, iM19388H, i14, i15, i16, i17, i24, i18, i19, f14, strM19123a);
        } catch (ArrayIndexOutOfBoundsException e14) {
            throw ParserException.m18851a("Error parsing AVC config", e14);
        }
    }
}
