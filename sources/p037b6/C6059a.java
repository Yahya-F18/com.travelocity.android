package p037b6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;

/* compiled from: AacUtil.java */
/* renamed from: b6.a */
/* loaded from: classes12.dex */
public final class C6059a {

    /* renamed from: a */
    public static final int[] f31708a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG, 7350};

    /* renamed from: b */
    public static final int[] f31709b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* compiled from: AacUtil.java */
    /* renamed from: b6.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f31710a;

        /* renamed from: b */
        public final int f31711b;

        /* renamed from: c */
        public final String f31712c;

        public b(int i14, int i15, String str) {
            this.f31710a = i14;
            this.f31711b = i15;
            this.f31712c = str;
        }
    }

    /* renamed from: a */
    public static byte[] m26874a(int i14, int i15, int i16) {
        return new byte[]{(byte) (((i14 << 3) & 248) | ((i15 >> 1) & 7)), (byte) (((i15 << 7) & 128) | ((i16 << 3) & Constants.SWIPE_MIN_DISTANCE))};
    }

    /* renamed from: b */
    public static int m26875b(C4211x c4211x) {
        int iM19369h = c4211x.m19369h(5);
        return iM19369h == 31 ? c4211x.m19369h(6) + 32 : iM19369h;
    }

    /* renamed from: c */
    public static int m26876c(C4211x c4211x) throws ParserException {
        int iM19369h = c4211x.m19369h(4);
        if (iM19369h == 15) {
            if (c4211x.m19363b() >= 24) {
                return c4211x.m19369h(24);
            }
            throw ParserException.m18851a("AAC header insufficient data", null);
        }
        if (iM19369h < 13) {
            return f31708a[iM19369h];
        }
        throw ParserException.m18851a("AAC header wrong Sampling Frequency Index", null);
    }

    /* renamed from: d */
    public static b m26877d(C4211x c4211x, boolean z14) throws ParserException {
        int iM26875b = m26875b(c4211x);
        int iM26876c = m26876c(c4211x);
        int iM19369h = c4211x.m19369h(4);
        String str = "mp4a.40." + iM26875b;
        if (iM26875b == 5 || iM26875b == 29) {
            iM26876c = m26876c(c4211x);
            iM26875b = m26875b(c4211x);
            if (iM26875b == 22) {
                iM19369h = c4211x.m19369h(4);
            }
        }
        if (z14) {
            if (iM26875b != 1 && iM26875b != 2 && iM26875b != 3 && iM26875b != 4 && iM26875b != 6 && iM26875b != 7 && iM26875b != 17) {
                switch (iM26875b) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case ConnectionResult.API_DISABLED /* 23 */:
                        break;
                    default:
                        throw ParserException.m18854d("Unsupported audio object type: " + iM26875b);
                }
            }
            m26879f(c4211x, iM26875b, iM19369h);
            switch (iM26875b) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                    int iM19369h2 = c4211x.m19369h(2);
                    if (iM19369h2 == 2 || iM19369h2 == 3) {
                        throw ParserException.m18854d("Unsupported epConfig: " + iM19369h2);
                    }
            }
        }
        int i14 = f31709b[iM19369h];
        if (i14 != -1) {
            return new b(iM26876c, i14, str);
        }
        throw ParserException.m18851a(null, null);
    }

    /* renamed from: e */
    public static b m26878e(byte[] bArr) throws ParserException {
        return m26877d(new C4211x(bArr), false);
    }

    /* renamed from: f */
    public static void m26879f(C4211x c4211x, int i14, int i15) {
        if (c4211x.m19368g()) {
            C4203p.m19342h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c4211x.m19368g()) {
            c4211x.m19379r(14);
        }
        boolean zM19368g = c4211x.m19368g();
        if (i15 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i14 == 6 || i14 == 20) {
            c4211x.m19379r(3);
        }
        if (zM19368g) {
            if (i14 == 22) {
                c4211x.m19379r(16);
            }
            if (i14 == 17 || i14 == 19 || i14 == 20 || i14 == 23) {
                c4211x.m19379r(3);
            }
            c4211x.m19379r(1);
        }
    }
}
