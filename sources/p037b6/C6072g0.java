package p037b6;

import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;

/* compiled from: MpegAudioUtil.java */
/* renamed from: b6.g0 */
/* loaded from: classes12.dex */
public final class C6072g0 {

    /* renamed from: a */
    public static final String[] f31793a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: b */
    public static final int[] f31794b = {44100, 48000, 32000};

    /* renamed from: c */
    public static final int[] f31795c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: d */
    public static final int[] f31796d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: e */
    public static final int[] f31797e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: f */
    public static final int[] f31798f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: g */
    public static final int[] f31799g = {SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* compiled from: MpegAudioUtil.java */
    /* renamed from: b6.g0$a */
    public static final class a {

        /* renamed from: a */
        public int f31800a;

        /* renamed from: b */
        public String f31801b;

        /* renamed from: c */
        public int f31802c;

        /* renamed from: d */
        public int f31803d;

        /* renamed from: e */
        public int f31804e;

        /* renamed from: f */
        public int f31805f;

        /* renamed from: g */
        public int f31806g;

        /* renamed from: a */
        public boolean m26972a(int i14) {
            int i15;
            int i16;
            int i17;
            int i18;
            if (!C6072g0.m26970l(i14) || (i15 = (i14 >>> 19) & 3) == 1 || (i16 = (i14 >>> 17) & 3) == 0 || (i17 = (i14 >>> 12) & 15) == 0 || i17 == 15 || (i18 = (i14 >>> 10) & 3) == 3) {
                return false;
            }
            this.f31800a = i15;
            this.f31801b = C6072g0.f31793a[3 - i16];
            int i19 = C6072g0.f31794b[i18];
            this.f31803d = i19;
            if (i15 == 2) {
                this.f31803d = i19 / 2;
            } else if (i15 == 0) {
                this.f31803d = i19 / 4;
            }
            int i24 = (i14 >>> 9) & 1;
            this.f31806g = C6072g0.m26969k(i15, i16);
            if (i16 == 3) {
                int i25 = i15 == 3 ? C6072g0.f31795c[i17 - 1] : C6072g0.f31796d[i17 - 1];
                this.f31805f = i25;
                this.f31802c = (((i25 * 12) / this.f31803d) + i24) * 4;
            } else {
                if (i15 == 3) {
                    int i26 = i16 == 2 ? C6072g0.f31797e[i17 - 1] : C6072g0.f31798f[i17 - 1];
                    this.f31805f = i26;
                    this.f31802c = ((i26 * 144) / this.f31803d) + i24;
                } else {
                    int i27 = C6072g0.f31799g[i17 - 1];
                    this.f31805f = i27;
                    this.f31802c = (((i16 == 1 ? 72 : 144) * i27) / this.f31803d) + i24;
                }
            }
            this.f31804e = ((i14 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* renamed from: j */
    public static int m26968j(int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        if (!m26970l(i14) || (i15 = (i14 >>> 19) & 3) == 1 || (i16 = (i14 >>> 17) & 3) == 0 || (i17 = (i14 >>> 12) & 15) == 0 || i17 == 15 || (i18 = (i14 >>> 10) & 3) == 3) {
            return -1;
        }
        int i19 = f31794b[i18];
        if (i15 == 2) {
            i19 /= 2;
        } else if (i15 == 0) {
            i19 /= 4;
        }
        int i24 = (i14 >>> 9) & 1;
        if (i16 == 3) {
            return ((((i15 == 3 ? f31795c[i17 - 1] : f31796d[i17 - 1]) * 12) / i19) + i24) * 4;
        }
        int i25 = i15 == 3 ? i16 == 2 ? f31797e[i17 - 1] : f31798f[i17 - 1] : f31799g[i17 - 1];
        if (i15 == 3) {
            return ((i25 * 144) / i19) + i24;
        }
        return (((i16 == 1 ? 72 : 144) * i25) / i19) + i24;
    }

    /* renamed from: k */
    public static int m26969k(int i14, int i15) {
        if (i15 == 1) {
            return i14 == 3 ? 1152 : 576;
        }
        if (i15 == 2) {
            return 1152;
        }
        if (i15 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: l */
    public static boolean m26970l(int i14) {
        return (i14 & (-2097152)) == -2097152;
    }

    /* renamed from: m */
    public static int m26971m(int i14) {
        int i15;
        int i16;
        if (!m26970l(i14) || (i15 = (i14 >>> 19) & 3) == 1 || (i16 = (i14 >>> 17) & 3) == 0) {
            return -1;
        }
        int i17 = (i14 >>> 12) & 15;
        int i18 = (i14 >>> 10) & 3;
        if (i17 == 0 || i17 == 15 || i18 == 3) {
            return -1;
        }
        return m26969k(i15, i16);
    }
}
