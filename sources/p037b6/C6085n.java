package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4211x;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.http2.Settings;

/* compiled from: DtsUtil.java */
/* renamed from: b6.n */
/* loaded from: classes12.dex */
public final class C6085n {

    /* renamed from: a */
    public static final int[] f31863a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: b */
    public static final int[] f31864b = {-1, SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, -1, -1};

    /* renamed from: c */
    public static final int[] f31865c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: d */
    public static final int[] f31866d = {SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: e */
    public static final int[] f31867e = {5, 8, 10, 12};

    /* renamed from: f */
    public static final int[] f31868f = {6, 9, 12, 15};

    /* renamed from: g */
    public static final int[] f31869g = {2, 4, 6, 8};

    /* renamed from: h */
    public static final int[] f31870h = {9, 11, 13, 16};

    /* renamed from: i */
    public static final int[] f31871i = {5, 8, 10, 12};

    /* compiled from: DtsUtil.java */
    /* renamed from: b6.n$b */
    public static final class b {

        /* renamed from: a */
        public final String f31872a;

        /* renamed from: b */
        public final int f31873b;

        /* renamed from: c */
        public final int f31874c;

        /* renamed from: d */
        public final int f31875d;

        /* renamed from: e */
        public final long f31876e;

        /* renamed from: f */
        public final int f31877f;

        public b(String str, int i14, int i15, int i16, long j14, int i17) {
            this.f31872a = str;
            this.f31874c = i14;
            this.f31873b = i15;
            this.f31875d = i16;
            this.f31876e = j14;
            this.f31877f = i17;
        }
    }

    /* renamed from: a */
    public static void m27012a(byte[] bArr, int i14) throws ParserException {
        int i15 = i14 - 2;
        if (((bArr[i14 - 1] & 255) | ((bArr[i15] << 8) & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) != C4197k0.m19299v(bArr, 0, i15, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
            throw ParserException.m18851a("CRC check failed", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m27013b(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p037b6.C6085n.m27013b(byte[]):int");
    }

    /* renamed from: c */
    public static int m27014c(int i14) {
        if (i14 == 2147385345 || i14 == -25230976 || i14 == 536864768 || i14 == -14745368) {
            return 1;
        }
        if (i14 == 1683496997 || i14 == 622876772) {
            return 2;
        }
        if (i14 == 1078008818 || i14 == -233094848) {
            return 3;
        }
        return (i14 == 1908687592 || i14 == -398277519) ? 4 : 0;
    }

    /* renamed from: d */
    public static C4211x m27015d(byte[] bArr) {
        byte b14 = bArr[0];
        if (b14 == Byte.MAX_VALUE || b14 == 100 || b14 == 64 || b14 == 113) {
            return new C4211x(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m27016e(bArrCopyOf)) {
            for (int i14 = 0; i14 < bArrCopyOf.length - 1; i14 += 2) {
                byte b15 = bArrCopyOf[i14];
                int i15 = i14 + 1;
                bArrCopyOf[i14] = bArrCopyOf[i15];
                bArrCopyOf[i15] = b15;
            }
        }
        C4211x c4211x = new C4211x(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C4211x c4211x2 = new C4211x(bArrCopyOf);
            while (c4211x2.m19363b() >= 16) {
                c4211x2.m19379r(2);
                c4211x.m19367f(c4211x2.m19369h(14), 14);
            }
        }
        c4211x.m19375n(bArrCopyOf);
        return c4211x;
    }

    /* renamed from: e */
    public static boolean m27016e(byte[] bArr) {
        byte b14 = bArr[0];
        return b14 == -2 || b14 == -1 || b14 == 37 || b14 == -14 || b14 == -24;
    }

    /* renamed from: f */
    public static int m27017f(ByteBuffer byteBuffer) {
        int i14;
        byte b14;
        int i15;
        byte b15;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b16 = byteBuffer.get(iPosition);
        if (b16 != -2) {
            if (b16 == -1) {
                i14 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b15 = byteBuffer.get(iPosition + 7);
            } else if (b16 != 31) {
                i14 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b14 = byteBuffer.get(iPosition + 5);
            } else {
                i14 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b15 = byteBuffer.get(iPosition + 6);
            }
            i15 = b15 & 60;
            return (((i15 >> 2) | i14) + 1) * 32;
        }
        i14 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b14 = byteBuffer.get(iPosition + 4);
        i15 = b14 & 252;
        return (((i15 >> 2) | i14) + 1) * 32;
    }

    /* renamed from: g */
    public static int m27018g(byte[] bArr) {
        int i14;
        byte b14;
        int i15;
        byte b15;
        byte b16 = bArr[0];
        if (b16 != -2) {
            if (b16 == -1) {
                i14 = (bArr[4] & 7) << 4;
                b15 = bArr[7];
            } else if (b16 != 31) {
                i14 = (bArr[4] & 1) << 6;
                b14 = bArr[5];
            } else {
                i14 = (bArr[5] & 7) << 4;
                b15 = bArr[6];
            }
            i15 = b15 & 60;
            return (((i15 >> 2) | i14) + 1) * 32;
        }
        i14 = (bArr[5] & 1) << 6;
        b14 = bArr[4];
        i15 = b14 & 252;
        return (((i15 >> 2) | i14) + 1) * 32;
    }

    /* renamed from: h */
    public static C4165a m27019h(byte[] bArr, String str, String str2, int i14, DrmInitData drmInitData) {
        C4211x c4211xM27015d = m27015d(bArr);
        c4211xM27015d.m19379r(60);
        int i15 = f31863a[c4211xM27015d.m19369h(6)];
        int i16 = f31864b[c4211xM27015d.m19369h(4)];
        int iM19369h = c4211xM27015d.m19369h(5);
        int[] iArr = f31865c;
        int i17 = iM19369h >= iArr.length ? -1 : (iArr[iM19369h] * 1000) / 2;
        c4211xM27015d.m19379r(10);
        return new C4165a.b().m18919W(str).m18931i0("audio/vnd.dts").m18906J(i17).m18907K(i15 + (c4211xM27015d.m19369h(2) > 0 ? 1 : 0)).m18932j0(i16).m18913Q(drmInitData).m18922Z(str2).m18929g0(i14).m18904H();
    }

    /* renamed from: i */
    public static b m27020i(byte[] bArr) throws ParserException {
        int i14;
        int i15;
        int iM19369h;
        int i16;
        long jM19247d1;
        int i17;
        C4211x c4211xM27015d = m27015d(bArr);
        c4211xM27015d.m19379r(40);
        int iM19369h2 = c4211xM27015d.m19369h(2);
        if (c4211xM27015d.m19368g()) {
            i14 = 20;
            i15 = 12;
        } else {
            i14 = 16;
            i15 = 8;
        }
        c4211xM27015d.m19379r(i15);
        int iM19369h3 = c4211xM27015d.m19369h(i14) + 1;
        boolean zM19368g = c4211xM27015d.m19368g();
        int iM19369h4 = -1;
        int i18 = 0;
        if (zM19368g) {
            iM19369h = c4211xM27015d.m19369h(2);
            int iM19369h5 = (c4211xM27015d.m19369h(3) + 1) * 512;
            if (c4211xM27015d.m19368g()) {
                c4211xM27015d.m19379r(36);
            }
            int iM19369h6 = c4211xM27015d.m19369h(3) + 1;
            int iM19369h7 = c4211xM27015d.m19369h(3) + 1;
            if (iM19369h6 != 1 || iM19369h7 != 1) {
                throw ParserException.m18854d("Multiple audio presentations or assets not supported");
            }
            int i19 = iM19369h2 + 1;
            int iM19369h8 = c4211xM27015d.m19369h(i19);
            for (int i24 = 0; i24 < i19; i24++) {
                if (((iM19369h8 >> i24) & 1) == 1) {
                    c4211xM27015d.m19379r(8);
                }
            }
            if (c4211xM27015d.m19368g()) {
                c4211xM27015d.m19379r(2);
                int iM19369h9 = (c4211xM27015d.m19369h(2) + 1) << 2;
                int iM19369h10 = c4211xM27015d.m19369h(2) + 1;
                while (i18 < iM19369h10) {
                    c4211xM27015d.m19379r(iM19369h9);
                    i18++;
                }
            }
            i18 = iM19369h5;
        } else {
            iM19369h = -1;
        }
        c4211xM27015d.m19379r(i14);
        c4211xM27015d.m19379r(12);
        if (zM19368g) {
            if (c4211xM27015d.m19368g()) {
                c4211xM27015d.m19379r(4);
            }
            if (c4211xM27015d.m19368g()) {
                c4211xM27015d.m19379r(24);
            }
            if (c4211xM27015d.m19368g()) {
                c4211xM27015d.m19380s(c4211xM27015d.m19369h(10) + 1);
            }
            c4211xM27015d.m19379r(5);
            i16 = f31866d[c4211xM27015d.m19369h(4)];
            iM19369h4 = c4211xM27015d.m19369h(8) + 1;
        } else {
            i16 = -2147483647;
        }
        int i25 = i16;
        if (zM19368g) {
            if (iM19369h == 0) {
                i17 = 32000;
            } else if (iM19369h == 1) {
                i17 = 44100;
            } else {
                if (iM19369h != 2) {
                    throw ParserException.m18851a("Unsupported reference clock code in DTS HD header: " + iM19369h, null);
                }
                i17 = 48000;
            }
            jM19247d1 = C4197k0.m19247d1(i18, 1000000L, i17);
        } else {
            jM19247d1 = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", iM19369h4, i25, iM19369h3, jM19247d1, 0);
    }

    /* renamed from: j */
    public static int m27021j(byte[] bArr) {
        C4211x c4211xM27015d = m27015d(bArr);
        c4211xM27015d.m19379r(42);
        return c4211xM27015d.m19369h(c4211xM27015d.m19368g() ? 12 : 8) + 1;
    }

    /* renamed from: k */
    public static b m27022k(byte[] bArr, AtomicInteger atomicInteger) throws ParserException {
        int iM19369h;
        long jM19247d1;
        AtomicInteger atomicInteger2;
        int i14;
        int i15;
        C4211x c4211xM27015d = m27015d(bArr);
        int i16 = c4211xM27015d.m19369h(32) == 1078008818 ? 1 : 0;
        int iM27024m = m27024m(c4211xM27015d, f31867e, true) + 1;
        if (i16 == 0) {
            iM19369h = -2147483647;
            jM19247d1 = -9223372036854775807L;
        } else {
            if (!c4211xM27015d.m19368g()) {
                throw ParserException.m18854d("Only supports full channel mask-based audio presentation");
            }
            m27012a(bArr, iM27024m);
            int iM19369h2 = c4211xM27015d.m19369h(2);
            if (iM19369h2 == 0) {
                i14 = 512;
            } else if (iM19369h2 == 1) {
                i14 = 480;
            } else {
                if (iM19369h2 != 2) {
                    throw ParserException.m18851a("Unsupported base duration index in DTS UHD header: " + iM19369h2, null);
                }
                i14 = 384;
            }
            int iM19369h3 = i14 * (c4211xM27015d.m19369h(3) + 1);
            int iM19369h4 = c4211xM27015d.m19369h(2);
            if (iM19369h4 == 0) {
                i15 = 32000;
            } else if (iM19369h4 == 1) {
                i15 = 44100;
            } else {
                if (iM19369h4 != 2) {
                    throw ParserException.m18851a("Unsupported clock rate index in DTS UHD header: " + iM19369h4, null);
                }
                i15 = 48000;
            }
            if (c4211xM27015d.m19368g()) {
                c4211xM27015d.m19379r(36);
            }
            iM19369h = (1 << c4211xM27015d.m19369h(2)) * i15;
            jM19247d1 = C4197k0.m19247d1(iM19369h3, 1000000L, i15);
        }
        int i17 = iM19369h;
        long j14 = jM19247d1;
        int iM27024m2 = 0;
        for (int i18 = 0; i18 < i16; i18++) {
            iM27024m2 += m27024m(c4211xM27015d, f31868f, true);
        }
        if (i16 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(m27024m(c4211xM27015d, f31869g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i17, iM27024m + iM27024m2 + (atomicInteger2.get() != 0 ? m27024m(c4211xM27015d, f31870h, true) : 0), j14, 0);
    }

    /* renamed from: l */
    public static int m27023l(byte[] bArr) {
        C4211x c4211xM27015d = m27015d(bArr);
        c4211xM27015d.m19379r(32);
        return m27024m(c4211xM27015d, f31871i, true) + 1;
    }

    /* renamed from: m */
    public static int m27024m(C4211x c4211x, int[] iArr, boolean z14) {
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < 3 && c4211x.m19368g(); i16++) {
            i15++;
        }
        if (z14) {
            int i17 = 0;
            while (i14 < i15) {
                i17 += 1 << iArr[i14];
                i14++;
            }
            i14 = i17;
        }
        return i14 + c4211x.m19369h(iArr[i15]);
    }
}
