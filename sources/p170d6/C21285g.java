package p170d6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import nm3.AbstractC55507l0;

/* compiled from: StreamFormatChunk.java */
/* renamed from: d6.g */
/* loaded from: classes12.dex */
public final class C21285g implements InterfaceC21279a {

    /* renamed from: a */
    public final C4165a f73386a;

    public C21285g(C4165a c4165a) {
        this.f73386a = c4165a;
    }

    /* renamed from: a */
    public static String m62515a(int i14) {
        switch (i14) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    /* renamed from: b */
    public static String m62516b(int i14) {
        if (i14 == 1) {
            return "audio/raw";
        }
        if (i14 == 85) {
            return "audio/mpeg";
        }
        if (i14 == 255) {
            return "audio/mp4a-latm";
        }
        if (i14 == 8192) {
            return "audio/ac3";
        }
        if (i14 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    /* renamed from: c */
    public static InterfaceC21279a m62517c(C4212y c4212y) {
        c4212y.m19402V(4);
        int iM19424u = c4212y.m19424u();
        int iM19424u2 = c4212y.m19424u();
        c4212y.m19402V(4);
        int iM19424u3 = c4212y.m19424u();
        String strM62515a = m62515a(iM19424u3);
        if (strM62515a != null) {
            C4165a.b bVar = new C4165a.b();
            bVar.m18938p0(iM19424u).m18917U(iM19424u2).m18931i0(strM62515a);
            return new C21285g(bVar.m18904H());
        }
        C4203p.m19342h("StreamFormatChunk", "Ignoring track with unsupported compression " + iM19424u3);
        return null;
    }

    /* renamed from: d */
    public static InterfaceC21279a m62518d(int i14, C4212y c4212y) {
        if (i14 == 2) {
            return m62517c(c4212y);
        }
        if (i14 == 1) {
            return m62519e(c4212y);
        }
        C4203p.m19342h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + C4197k0.m19300v0(i14));
        return null;
    }

    /* renamed from: e */
    public static InterfaceC21279a m62519e(C4212y c4212y) {
        int iM19429z = c4212y.m19429z();
        String strM62516b = m62516b(iM19429z);
        if (strM62516b == null) {
            C4203p.m19342h("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM19429z);
            return null;
        }
        int iM19429z2 = c4212y.m19429z();
        int iM19424u = c4212y.m19424u();
        c4212y.m19402V(6);
        int iM19264j0 = C4197k0.m19264j0(c4212y.m19394N());
        int iM19429z3 = c4212y.m19429z();
        byte[] bArr = new byte[iM19429z3];
        c4212y.m19415l(bArr, 0, iM19429z3);
        C4165a.b bVar = new C4165a.b();
        bVar.m18931i0(strM62516b).m18907K(iM19429z2).m18932j0(iM19424u);
        if ("audio/raw".equals(strM62516b) && iM19264j0 != 0) {
            bVar.m18925c0(iM19264j0);
        }
        if ("audio/mp4a-latm".equals(strM62516b) && iM19429z3 > 0) {
            bVar.m18920X(AbstractC55507l0.m172889B(bArr));
        }
        return new C21285g(bVar.m18904H());
    }

    @Override // p170d6.InterfaceC21279a
    public int getType() {
        return 1718776947;
    }
}
