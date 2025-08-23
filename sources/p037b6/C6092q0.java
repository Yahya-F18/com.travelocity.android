package p037b6;

import android.util.Base64;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.vorbis.VorbisComment;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: VorbisUtil.java */
/* renamed from: b6.q0 */
/* loaded from: classes12.dex */
public final class C6092q0 {

    /* compiled from: VorbisUtil.java */
    /* renamed from: b6.q0$a */
    public static final class a {

        /* renamed from: a */
        public final String f31894a;

        /* renamed from: b */
        public final String[] f31895b;

        /* renamed from: c */
        public final int f31896c;

        public a(String str, String[] strArr, int i14) {
            this.f31894a = str;
            this.f31895b = strArr;
            this.f31896c = i14;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: b6.q0$b */
    public static final class b {

        /* renamed from: a */
        public final boolean f31897a;

        /* renamed from: b */
        public final int f31898b;

        /* renamed from: c */
        public final int f31899c;

        /* renamed from: d */
        public final int f31900d;

        public b(boolean z14, int i14, int i15, int i16) {
            this.f31897a = z14;
            this.f31898b = i14;
            this.f31899c = i15;
            this.f31900d = i16;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* renamed from: b6.q0$c */
    public static final class c {

        /* renamed from: a */
        public final int f31901a;

        /* renamed from: b */
        public final int f31902b;

        /* renamed from: c */
        public final int f31903c;

        /* renamed from: d */
        public final int f31904d;

        /* renamed from: e */
        public final int f31905e;

        /* renamed from: f */
        public final int f31906f;

        /* renamed from: g */
        public final int f31907g;

        /* renamed from: h */
        public final int f31908h;

        /* renamed from: i */
        public final boolean f31909i;

        /* renamed from: j */
        public final byte[] f31910j;

        public c(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, boolean z14, byte[] bArr) {
            this.f31901a = i14;
            this.f31902b = i15;
            this.f31903c = i16;
            this.f31904d = i17;
            this.f31905e = i18;
            this.f31906f = i19;
            this.f31907g = i24;
            this.f31908h = i25;
            this.f31909i = z14;
            this.f31910j = bArr;
        }
    }

    /* renamed from: a */
    public static int[] m27037a(int i14) {
        if (i14 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i14 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i14 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i14 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i14 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    /* renamed from: b */
    public static int m27038b(int i14) {
        int i15 = 0;
        while (i14 > 0) {
            i15++;
            i14 >>>= 1;
        }
        return i15;
    }

    /* renamed from: c */
    public static long m27039c(long j14, long j15) {
        return (long) Math.floor(Math.pow(j14, 1.0d / j15));
    }

    /* renamed from: d */
    public static Metadata m27040d(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < list.size(); i14++) {
            String str = list.get(i14);
            String[] strArrM19274m1 = C4197k0.m19274m1(str, "=");
            if (strArrM19274m1.length != 2) {
                C4203p.m19342h("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM19274m1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.m21597a(new C4212y(Base64.decode(strArrM19274m1[1], 0))));
                } catch (RuntimeException e14) {
                    C4203p.m19343i("VorbisUtil", "Failed to parse vorbis picture", e14);
                }
            } else {
                arrayList.add(new VorbisComment(strArrM19274m1[0], strArrM19274m1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: e */
    public static AbstractC55507l0<byte[]> m27041e(byte[] bArr) {
        C4212y c4212y = new C4212y(bArr);
        c4212y.m19402V(1);
        int i14 = 0;
        while (c4212y.m19404a() > 0 && c4212y.m19413j() == 255) {
            i14 += SuggestionResultType.REGION;
            c4212y.m19402V(1);
        }
        int iM19388H = i14 + c4212y.m19388H();
        int i15 = 0;
        while (c4212y.m19404a() > 0 && c4212y.m19413j() == 255) {
            i15 += SuggestionResultType.REGION;
            c4212y.m19402V(1);
        }
        int iM19388H2 = i15 + c4212y.m19388H();
        byte[] bArr2 = new byte[iM19388H];
        int iM19409f = c4212y.m19409f();
        System.arraycopy(bArr, iM19409f, bArr2, 0, iM19388H);
        int i16 = iM19409f + iM19388H + iM19388H2;
        int length = bArr.length - i16;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i16, bArr3, 0, length);
        return AbstractC55507l0.m172890C(bArr2, bArr3);
    }

    /* renamed from: f */
    public static void m27042f(C6090p0 c6090p0) throws ParserException {
        int iM27034d = c6090p0.m27034d(6) + 1;
        for (int i14 = 0; i14 < iM27034d; i14++) {
            int iM27034d2 = c6090p0.m27034d(16);
            if (iM27034d2 == 0) {
                c6090p0.m27035e(8);
                c6090p0.m27035e(16);
                c6090p0.m27035e(16);
                c6090p0.m27035e(6);
                c6090p0.m27035e(8);
                int iM27034d3 = c6090p0.m27034d(4) + 1;
                for (int i15 = 0; i15 < iM27034d3; i15++) {
                    c6090p0.m27035e(8);
                }
            } else {
                if (iM27034d2 != 1) {
                    throw ParserException.m18851a("floor type greater than 1 not decodable: " + iM27034d2, null);
                }
                int iM27034d4 = c6090p0.m27034d(5);
                int[] iArr = new int[iM27034d4];
                int i16 = -1;
                for (int i17 = 0; i17 < iM27034d4; i17++) {
                    int iM27034d5 = c6090p0.m27034d(4);
                    iArr[i17] = iM27034d5;
                    if (iM27034d5 > i16) {
                        i16 = iM27034d5;
                    }
                }
                int i18 = i16 + 1;
                int[] iArr2 = new int[i18];
                for (int i19 = 0; i19 < i18; i19++) {
                    iArr2[i19] = c6090p0.m27034d(3) + 1;
                    int iM27034d6 = c6090p0.m27034d(2);
                    if (iM27034d6 > 0) {
                        c6090p0.m27035e(8);
                    }
                    for (int i24 = 0; i24 < (1 << iM27034d6); i24++) {
                        c6090p0.m27035e(8);
                    }
                }
                c6090p0.m27035e(2);
                int iM27034d7 = c6090p0.m27034d(4);
                int i25 = 0;
                int i26 = 0;
                for (int i27 = 0; i27 < iM27034d4; i27++) {
                    i25 += iArr2[iArr[i27]];
                    while (i26 < i25) {
                        c6090p0.m27035e(iM27034d7);
                        i26++;
                    }
                }
            }
        }
    }

    /* renamed from: g */
    public static void m27043g(int i14, C6090p0 c6090p0) throws ParserException {
        int iM27034d = c6090p0.m27034d(6) + 1;
        for (int i15 = 0; i15 < iM27034d; i15++) {
            int iM27034d2 = c6090p0.m27034d(16);
            if (iM27034d2 != 0) {
                C4203p.m19337c("VorbisUtil", "mapping type other than 0 not supported: " + iM27034d2);
            } else {
                int iM27034d3 = c6090p0.m27033c() ? c6090p0.m27034d(4) + 1 : 1;
                if (c6090p0.m27033c()) {
                    int iM27034d4 = c6090p0.m27034d(8) + 1;
                    for (int i16 = 0; i16 < iM27034d4; i16++) {
                        int i17 = i14 - 1;
                        c6090p0.m27035e(m27038b(i17));
                        c6090p0.m27035e(m27038b(i17));
                    }
                }
                if (c6090p0.m27034d(2) != 0) {
                    throw ParserException.m18851a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM27034d3 > 1) {
                    for (int i18 = 0; i18 < i14; i18++) {
                        c6090p0.m27035e(4);
                    }
                }
                for (int i19 = 0; i19 < iM27034d3; i19++) {
                    c6090p0.m27035e(8);
                    c6090p0.m27035e(8);
                    c6090p0.m27035e(8);
                }
            }
        }
    }

    /* renamed from: h */
    public static b[] m27044h(C6090p0 c6090p0) {
        int iM27034d = c6090p0.m27034d(6) + 1;
        b[] bVarArr = new b[iM27034d];
        for (int i14 = 0; i14 < iM27034d; i14++) {
            bVarArr[i14] = new b(c6090p0.m27033c(), c6090p0.m27034d(16), c6090p0.m27034d(16), c6090p0.m27034d(8));
        }
        return bVarArr;
    }

    /* renamed from: i */
    public static void m27045i(C6090p0 c6090p0) throws ParserException {
        int iM27034d = c6090p0.m27034d(6) + 1;
        for (int i14 = 0; i14 < iM27034d; i14++) {
            if (c6090p0.m27034d(16) > 2) {
                throw ParserException.m18851a("residueType greater than 2 is not decodable", null);
            }
            c6090p0.m27035e(24);
            c6090p0.m27035e(24);
            c6090p0.m27035e(24);
            int iM27034d2 = c6090p0.m27034d(6) + 1;
            c6090p0.m27035e(8);
            int[] iArr = new int[iM27034d2];
            for (int i15 = 0; i15 < iM27034d2; i15++) {
                iArr[i15] = ((c6090p0.m27033c() ? c6090p0.m27034d(5) : 0) * 8) + c6090p0.m27034d(3);
            }
            for (int i16 = 0; i16 < iM27034d2; i16++) {
                for (int i17 = 0; i17 < 8; i17++) {
                    if ((iArr[i16] & (1 << i17)) != 0) {
                        c6090p0.m27035e(8);
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public static a m27046j(C4212y c4212y) throws ParserException {
        return m27047k(c4212y, true, true);
    }

    /* renamed from: k */
    public static a m27047k(C4212y c4212y, boolean z14, boolean z15) throws ParserException {
        if (z14) {
            m27051o(3, c4212y, false);
        }
        String strM19385E = c4212y.m19385E((int) c4212y.m19427x());
        int length = strM19385E.length();
        long jM19427x = c4212y.m19427x();
        String[] strArr = new String[(int) jM19427x];
        int length2 = length + 15;
        for (int i14 = 0; i14 < jM19427x; i14++) {
            String strM19385E2 = c4212y.m19385E((int) c4212y.m19427x());
            strArr[i14] = strM19385E2;
            length2 = length2 + 4 + strM19385E2.length();
        }
        if (z15 && (c4212y.m19388H() & 1) == 0) {
            throw ParserException.m18851a("framing bit expected to be set", null);
        }
        return new a(strM19385E, strArr, length2 + 1);
    }

    /* renamed from: l */
    public static c m27048l(C4212y c4212y) throws ParserException {
        m27051o(1, c4212y, false);
        int iM19428y = c4212y.m19428y();
        int iM19388H = c4212y.m19388H();
        int iM19428y2 = c4212y.m19428y();
        int iM19424u = c4212y.m19424u();
        if (iM19424u <= 0) {
            iM19424u = -1;
        }
        int iM19424u2 = c4212y.m19424u();
        if (iM19424u2 <= 0) {
            iM19424u2 = -1;
        }
        int iM19424u3 = c4212y.m19424u();
        if (iM19424u3 <= 0) {
            iM19424u3 = -1;
        }
        int iM19388H2 = c4212y.m19388H();
        return new c(iM19428y, iM19388H, iM19428y2, iM19424u, iM19424u2, iM19424u3, (int) Math.pow(2.0d, iM19388H2 & 15), (int) Math.pow(2.0d, (iM19388H2 & 240) >> 4), (c4212y.m19388H() & 1) > 0, Arrays.copyOf(c4212y.m19408e(), c4212y.m19410g()));
    }

    /* renamed from: m */
    public static b[] m27049m(C4212y c4212y, int i14) throws ParserException {
        m27051o(5, c4212y, false);
        int iM19388H = c4212y.m19388H() + 1;
        C6090p0 c6090p0 = new C6090p0(c4212y.m19408e());
        c6090p0.m27035e(c4212y.m19409f() * 8);
        for (int i15 = 0; i15 < iM19388H; i15++) {
            m27050n(c6090p0);
        }
        int iM27034d = c6090p0.m27034d(6) + 1;
        for (int i16 = 0; i16 < iM27034d; i16++) {
            if (c6090p0.m27034d(16) != 0) {
                throw ParserException.m18851a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m27042f(c6090p0);
        m27045i(c6090p0);
        m27043g(i14, c6090p0);
        b[] bVarArrM27044h = m27044h(c6090p0);
        if (c6090p0.m27033c()) {
            return bVarArrM27044h;
        }
        throw ParserException.m18851a("framing bit after modes not set as expected", null);
    }

    /* renamed from: n */
    public static void m27050n(C6090p0 c6090p0) throws ParserException {
        if (c6090p0.m27034d(24) != 5653314) {
            throw ParserException.m18851a("expected code book to start with [0x56, 0x43, 0x42] at " + c6090p0.m27032b(), null);
        }
        int iM27034d = c6090p0.m27034d(16);
        int iM27034d2 = c6090p0.m27034d(24);
        int iM27034d3 = 0;
        if (c6090p0.m27033c()) {
            c6090p0.m27035e(5);
            while (iM27034d3 < iM27034d2) {
                iM27034d3 += c6090p0.m27034d(m27038b(iM27034d2 - iM27034d3));
            }
        } else {
            boolean zM27033c = c6090p0.m27033c();
            while (iM27034d3 < iM27034d2) {
                if (!zM27033c) {
                    c6090p0.m27035e(5);
                } else if (c6090p0.m27033c()) {
                    c6090p0.m27035e(5);
                }
                iM27034d3++;
            }
        }
        int iM27034d4 = c6090p0.m27034d(4);
        if (iM27034d4 > 2) {
            throw ParserException.m18851a("lookup type greater than 2 not decodable: " + iM27034d4, null);
        }
        if (iM27034d4 == 1 || iM27034d4 == 2) {
            c6090p0.m27035e(32);
            c6090p0.m27035e(32);
            int iM27034d5 = c6090p0.m27034d(4) + 1;
            c6090p0.m27035e(1);
            c6090p0.m27035e((int) ((iM27034d4 == 1 ? iM27034d != 0 ? m27039c(iM27034d2, iM27034d) : 0L : iM27034d * iM27034d2) * iM27034d5));
        }
    }

    /* renamed from: o */
    public static boolean m27051o(int i14, C4212y c4212y, boolean z14) throws ParserException {
        if (c4212y.m19404a() < 7) {
            if (z14) {
                return false;
            }
            throw ParserException.m18851a("too short header: " + c4212y.m19404a(), null);
        }
        if (c4212y.m19388H() != i14) {
            if (z14) {
                return false;
            }
            throw ParserException.m18851a("expected header type " + Integer.toHexString(i14), null);
        }
        if (c4212y.m19388H() == 118 && c4212y.m19388H() == 111 && c4212y.m19388H() == 114 && c4212y.m19388H() == 98 && c4212y.m19388H() == 105 && c4212y.m19388H() == 115) {
            return true;
        }
        if (z14) {
            return false;
        }
        throw ParserException.m18851a("expected characters 'vorbis'", null);
    }
}
