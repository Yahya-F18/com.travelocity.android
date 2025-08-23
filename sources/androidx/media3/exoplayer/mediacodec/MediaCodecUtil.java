package androidx.media3.exoplayer.mediacodec;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.mediacodec.C4394d;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52594c;
import nm3.AbstractC55507l0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p200e5.C24013j;
import p200e5.C24025v;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class MediaCodecUtil {

    /* renamed from: a */
    public static final Pattern f24287a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    public static final HashMap<C4386b, List<C4394d>> f24288b = new HashMap<>();

    /* renamed from: c */
    public static int f24289c = -1;

    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th4) {
            super("Failed to query underlying media codecs", th4);
        }
    }

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$b */
    public static final class C4386b {

        /* renamed from: a */
        public final String f24290a;

        /* renamed from: b */
        public final boolean f24291b;

        /* renamed from: c */
        public final boolean f24292c;

        public C4386b(String str, boolean z14, boolean z15) {
            this.f24290a = str;
            this.f24291b = z14;
            this.f24292c = z15;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == C4386b.class) {
                C4386b c4386b = (C4386b) obj;
                if (TextUtils.equals(this.f24290a, c4386b.f24290a) && this.f24291b == c4386b.f24291b && this.f24292c == c4386b.f24292c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f24290a.hashCode() + 31) * 31) + (this.f24291b ? 1231 : 1237)) * 31) + (this.f24292c ? 1231 : 1237);
        }
    }

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$c */
    public interface InterfaceC4387c {
        /* renamed from: a */
        boolean mo20743a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: b */
        MediaCodecInfo mo20744b(int i14);

        /* renamed from: c */
        boolean mo20745c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* renamed from: d */
        int mo20746d();

        /* renamed from: e */
        boolean mo20747e();
    }

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$d */
    public static final class C4388d implements InterfaceC4387c {
        public C4388d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: a */
        public boolean mo20743a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: b */
        public MediaCodecInfo mo20744b(int i14) {
            return MediaCodecList.getCodecInfoAt(i14);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: c */
        public boolean mo20745c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: d */
        public int mo20746d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: e */
        public boolean mo20747e() {
            return false;
        }
    }

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$e */
    public static final class C4389e implements InterfaceC4387c {

        /* renamed from: a */
        public final int f24293a;

        /* renamed from: b */
        public MediaCodecInfo[] f24294b;

        public C4389e(boolean z14, boolean z15) {
            this.f24293a = (z14 || z15) ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: a */
        public boolean mo20743a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: b */
        public MediaCodecInfo mo20744b(int i14) {
            m20748f();
            return this.f24294b[i14];
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: c */
        public boolean mo20745c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: d */
        public int mo20746d() {
            m20748f();
            return this.f24294b.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c
        /* renamed from: e */
        public boolean mo20747e() {
            return true;
        }

        /* renamed from: f */
        public final void m20748f() {
            if (this.f24294b == null) {
                this.f24294b = new MediaCodecList(this.f24293a).getCodecInfos();
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$f */
    public interface InterfaceC4390f<T> {
        /* renamed from: a */
        int mo20749a(T t14);
    }

    /* renamed from: A */
    public static Pair<Integer, Integer> m20701A(String str, String[] strArr) throws NumberFormatException {
        if (strArr.length < 3) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i14 = Integer.parseInt(strArr[1]);
            int i15 = Integer.parseInt(strArr[2]);
            int iM20716P = m20716P(i14);
            if (iM20716P == -1) {
                C4203p.m19342h("MediaCodecUtil", "Unknown VP9 profile: " + i14);
                return null;
            }
            int iM20715O = m20715O(i15);
            if (iM20715O != -1) {
                return new Pair<>(Integer.valueOf(iM20716P), Integer.valueOf(iM20715O));
            }
            C4203p.m19342h("MediaCodecUtil", "Unknown VP9 level: " + i15);
            return null;
        } catch (NumberFormatException unused) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* renamed from: B */
    public static Integer m20702B(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* renamed from: C */
    public static boolean m20703C(MediaCodecInfo mediaCodecInfo) {
        return C4197k0.f23020a >= 29 && m20704D(mediaCodecInfo);
    }

    /* renamed from: D */
    public static boolean m20704D(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* renamed from: E */
    public static boolean m20705E(MediaCodecInfo mediaCodecInfo, String str, boolean z14, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z14 && str.endsWith(".secure"))) {
            return false;
        }
        int i14 = C4197k0.f23020a;
        if (i14 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i14 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = C4197k0.f23021b;
            if ("a70".equals(str3) || ("Xiaomi".equals(C4197k0.f23022c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i14 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = C4197k0.f23021b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i14 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = C4197k0.f23021b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i14 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(C4197k0.f23022c))) {
            String str6 = C4197k0.f23021b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i14 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(C4197k0.f23022c)) {
            String str7 = C4197k0.f23021b;
            if (str7.startsWith(CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2) || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i14 <= 19 && C4197k0.f23021b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i14 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* renamed from: F */
    public static boolean m20706F(MediaCodecInfo mediaCodecInfo, String str) {
        return C4197k0.f23020a >= 29 ? m20707G(mediaCodecInfo) : !m20708H(mediaCodecInfo, str);
    }

    /* renamed from: G */
    public static boolean m20707G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* renamed from: H */
    public static boolean m20708H(MediaCodecInfo mediaCodecInfo, String str) {
        if (C4197k0.f23020a >= 29) {
            return m20709I(mediaCodecInfo);
        }
        if (C24025v.m70763o(str)) {
            return true;
        }
        String strM165221e = C52594c.m165221e(mediaCodecInfo.getName());
        if (strM165221e.startsWith("arc.")) {
            return false;
        }
        return strM165221e.startsWith("omx.google.") || strM165221e.startsWith("omx.ffmpeg.") || (strM165221e.startsWith("omx.sec.") && strM165221e.contains(".sw.")) || strM165221e.equals("omx.qcom.video.decoder.hevcswvdec") || strM165221e.startsWith("c2.android.") || strM165221e.startsWith("c2.google.") || !(strM165221e.startsWith("omx.") || strM165221e.startsWith("c2."));
    }

    /* renamed from: I */
    public static boolean m20709I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* renamed from: J */
    public static boolean m20710J(MediaCodecInfo mediaCodecInfo) {
        if (C4197k0.f23020a >= 29) {
            return m20711K(mediaCodecInfo);
        }
        String strM165221e = C52594c.m165221e(mediaCodecInfo.getName());
        return (strM165221e.startsWith("omx.google.") || strM165221e.startsWith("c2.android.") || strM165221e.startsWith("c2.google.")) ? false : true;
    }

    /* renamed from: K */
    public static boolean m20711K(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* renamed from: L */
    public static int m20712L() throws DecoderQueryException {
        if (f24289c == -1) {
            int iMax = 0;
            C4394d c4394dM20735s = m20735s("video/avc", false, false);
            if (c4394dM20735s != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM20800g = c4394dM20735s.m20800g();
                int length = codecProfileLevelArrM20800g.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m20724h(codecProfileLevelArrM20800g[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, C4197k0.f23020a >= 21 ? 345600 : 172800);
            }
            f24289c = iMax;
        }
        return f24289c;
    }

    /* renamed from: M */
    public static int m20713M(int i14) {
        int i15 = 17;
        if (i14 != 17) {
            i15 = 20;
            if (i14 != 20) {
                i15 = 23;
                if (i14 != 23) {
                    i15 = 29;
                    if (i14 != 29) {
                        i15 = 39;
                        if (i14 != 39) {
                            i15 = 42;
                            if (i14 != 42) {
                                switch (i14) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i15;
    }

    /* renamed from: N */
    public static <T> void m20714N(List<T> list, final InterfaceC4390f<T> interfaceC4390f) {
        Collections.sort(list, new Comparator() { // from class: r5.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.m20718b(interfaceC4390f, obj, obj2);
            }
        });
    }

    /* renamed from: O */
    public static int m20715O(int i14) {
        if (i14 == 10) {
            return 1;
        }
        if (i14 == 11) {
            return 2;
        }
        if (i14 == 20) {
            return 4;
        }
        if (i14 == 21) {
            return 8;
        }
        if (i14 == 30) {
            return 16;
        }
        if (i14 == 31) {
            return 32;
        }
        if (i14 == 40) {
            return 64;
        }
        if (i14 == 41) {
            return 128;
        }
        if (i14 == 50) {
            return 256;
        }
        if (i14 == 51) {
            return 512;
        }
        switch (i14) {
            case 60:
                return 2048;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                return 4096;
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                return Segment.SIZE;
            default:
                return -1;
        }
    }

    /* renamed from: P */
    public static int m20716P(int i14) {
        if (i14 == 0) {
            return 1;
        }
        if (i14 == 1) {
            return 2;
        }
        if (i14 != 2) {
            return i14 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* renamed from: a */
    public static /* synthetic */ int m20717a(C4394d c4394d) {
        return c4394d.f24311a.startsWith("OMX.google") ? 1 : 0;
    }

    /* renamed from: b */
    public static /* synthetic */ int m20718b(InterfaceC4390f interfaceC4390f, Object obj, Object obj2) {
        return interfaceC4390f.mo20749a(obj2) - interfaceC4390f.mo20749a(obj);
    }

    /* renamed from: c */
    public static /* synthetic */ int m20719c(C4165a c4165a, C4394d c4394d) {
        return c4394d.m20804m(c4165a) ? 1 : 0;
    }

    /* renamed from: d */
    public static /* synthetic */ int m20720d(C4394d c4394d) {
        String str = c4394d.f24311a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (C4197k0.f23020a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* renamed from: e */
    public static void m20721e(String str, List<C4394d> list) {
        if ("audio/raw".equals(str)) {
            if (C4197k0.f23020a < 26 && C4197k0.f23021b.equals("R9") && list.size() == 1 && list.get(0).f24311a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C4394d.m20785D("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m20714N(list, new InterfaceC4390f() { // from class: r5.k
                @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4390f
                /* renamed from: a */
                public final int mo20749a(Object obj) {
                    return MediaCodecUtil.m20720d((C4394d) obj);
                }
            });
        }
        int i14 = C4197k0.f23020a;
        if (i14 < 21 && list.size() > 1) {
            String str2 = list.get(0).f24311a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m20714N(list, new InterfaceC4390f() { // from class: r5.l
                    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4390f
                    /* renamed from: a */
                    public final int mo20749a(Object obj) {
                        return MediaCodecUtil.m20717a((C4394d) obj);
                    }
                });
            }
        }
        if (i14 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f24311a)) {
            return;
        }
        list.add(list.remove(0));
    }

    /* renamed from: f */
    public static int m20722f(int i14) {
        switch (i14) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return Segment.SIZE;
            case 14:
                return Http2.INITIAL_MAX_FRAME_SIZE;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return Constants.DEFAULT_MAX_CACHE_SIZE;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case ConnectionResult.API_DISABLED /* 23 */:
                return 8388608;
            default:
                return -1;
        }
    }

    /* renamed from: g */
    public static int m20723g(int i14) {
        switch (i14) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i14) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i14) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i14) {
                                    case 40:
                                        return 2048;
                                    case RequestError.NO_DEV_KEY /* 41 */:
                                        return 4096;
                                    case 42:
                                        return Segment.SIZE;
                                    default:
                                        switch (i14) {
                                            case 50:
                                                return Http2.INITIAL_MAX_FRAME_SIZE;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* renamed from: h */
    public static int m20724h(int i14) {
        if (i14 == 1 || i14 == 2) {
            return 25344;
        }
        switch (i14) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case Segment.SIZE /* 8192 */:
                return 2228224;
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* renamed from: i */
    public static int m20725i(int i14) {
        if (i14 == 66) {
            return 1;
        }
        if (i14 == 77) {
            return 2;
        }
        if (i14 == 88) {
            return 4;
        }
        if (i14 == 100) {
            return 8;
        }
        if (i14 == 110) {
            return 16;
        }
        if (i14 != 122) {
            return i14 != 244 ? -1 : 64;
        }
        return 32;
    }

    /* renamed from: j */
    public static Integer m20726j(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* renamed from: k */
    public static Integer m20727k(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    /* renamed from: l */
    public static Pair<Integer, Integer> m20728l(String str, String[] strArr) {
        int iM20713M;
        if (strArr.length != 3) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(C24025v.m70756h(Integer.parseInt(strArr[1], 16))) && (iM20713M = m20713M(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iM20713M), 0);
            }
        } catch (NumberFormatException unused) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* renamed from: m */
    public static String m20729m(C4165a c4165a) {
        Pair<Integer, Integer> pairM20734r;
        if ("audio/eac3-joc".equals(c4165a.f22776l)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(c4165a.f22776l) || (pairM20734r = m20734r(c4165a)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM20734r.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    /* renamed from: n */
    public static List<C4394d> m20730n(InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14, boolean z15) throws DecoderQueryException {
        String strM20729m = m20729m(c4165a);
        return strM20729m == null ? AbstractC55507l0.m172888A() : interfaceC4395e.mo20814a(strM20729m, z14, z15);
    }

    /* renamed from: o */
    public static Pair<Integer, Integer> m20731o(String str, String[] strArr, C24013j c24013j) throws NumberFormatException {
        int i14;
        if (strArr.length < 4) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        try {
            int i15 = Integer.parseInt(strArr[1]);
            int i16 = Integer.parseInt(strArr[2].substring(0, 2));
            int i17 = Integer.parseInt(strArr[3]);
            if (i15 != 0) {
                C4203p.m19342h("MediaCodecUtil", "Unknown AV1 profile: " + i15);
                return null;
            }
            if (i17 != 8 && i17 != 10) {
                C4203p.m19342h("MediaCodecUtil", "Unknown AV1 bit depth: " + i17);
                return null;
            }
            int i18 = i17 != 8 ? (c24013j == null || !(c24013j.f84518d != null || (i14 = c24013j.f84517c) == 7 || i14 == 6)) ? 2 : 4096 : 1;
            int iM20722f = m20722f(i16);
            if (iM20722f != -1) {
                return new Pair<>(Integer.valueOf(i18), Integer.valueOf(iM20722f));
            }
            C4203p.m19342h("MediaCodecUtil", "Unknown AV1 level: " + i16);
            return null;
        } catch (NumberFormatException unused) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* renamed from: p */
    public static Pair<Integer, Integer> m20732p(String str, String[] strArr) throws NumberFormatException {
        int i14;
        int i15;
        if (strArr.length < 2) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i15 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i14 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    C4203p.m19342h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i16 = Integer.parseInt(strArr[1]);
                i14 = Integer.parseInt(strArr[2]);
                i15 = i16;
            }
            int iM20725i = m20725i(i15);
            if (iM20725i == -1) {
                C4203p.m19342h("MediaCodecUtil", "Unknown AVC profile: " + i15);
                return null;
            }
            int iM20723g = m20723g(i14);
            if (iM20723g != -1) {
                return new Pair<>(Integer.valueOf(iM20725i), Integer.valueOf(iM20723g));
            }
            C4203p.m19342h("MediaCodecUtil", "Unknown AVC level: " + i14);
            return null;
        } catch (NumberFormatException unused) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* renamed from: q */
    public static String m20733q(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m20734r(androidx.media3.common.C4165a r6) {
        /*
            java.lang.String r0 = r6.f22773i
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r2 = "\\."
            java.lang.String[] r0 = r0.split(r2)
            java.lang.String r2 = "video/dolby-vision"
            java.lang.String r3 = r6.f22776l
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1d
            java.lang.String r6 = r6.f22773i
            android.util.Pair r6 = m20741y(r6, r0)
            return r6
        L1d:
            r2 = 0
            r3 = r0[r2]
            r3.getClass()
            int r4 = r3.hashCode()
            r5 = -1
            switch(r4) {
                case 3004662: goto L6f;
                case 3006243: goto L64;
                case 3006244: goto L59;
                case 3199032: goto L4e;
                case 3214780: goto L43;
                case 3356560: goto L38;
                case 3624515: goto L2d;
                default: goto L2b;
            }
        L2b:
            r2 = r5
            goto L78
        L2d:
            java.lang.String r2 = "vp09"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L2b
        L36:
            r2 = 6
            goto L78
        L38:
            java.lang.String r2 = "mp4a"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L41
            goto L2b
        L41:
            r2 = 5
            goto L78
        L43:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L4c
            goto L2b
        L4c:
            r2 = 4
            goto L78
        L4e:
            java.lang.String r2 = "hev1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L57
            goto L2b
        L57:
            r2 = 3
            goto L78
        L59:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L62
            goto L2b
        L62:
            r2 = 2
            goto L78
        L64:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6d
            goto L2b
        L6d:
            r2 = 1
            goto L78
        L6f:
            java.lang.String r4 = "av01"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L78
            goto L2b
        L78:
            switch(r2) {
                case 0: goto L9a;
                case 1: goto L93;
                case 2: goto L93;
                case 3: goto L8a;
                case 4: goto L8a;
                case 5: goto L83;
                case 6: goto L7c;
                default: goto L7b;
            }
        L7b:
            return r1
        L7c:
            java.lang.String r6 = r6.f22773i
            android.util.Pair r6 = m20701A(r6, r0)
            return r6
        L83:
            java.lang.String r6 = r6.f22773i
            android.util.Pair r6 = m20728l(r6, r0)
            return r6
        L8a:
            java.lang.String r1 = r6.f22773i
            e5.j r6 = r6.f22788x
            android.util.Pair r6 = m20742z(r1, r0, r6)
            return r6
        L93:
            java.lang.String r6 = r6.f22773i
            android.util.Pair r6 = m20732p(r6, r0)
            return r6
        L9a:
            java.lang.String r1 = r6.f22773i
            e5.j r6 = r6.f22788x
            android.util.Pair r6 = m20731o(r1, r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.m20734r(androidx.media3.common.a):android.util.Pair");
    }

    /* renamed from: s */
    public static C4394d m20735s(String str, boolean z14, boolean z15) throws DecoderQueryException {
        List<C4394d> listM20736t = m20736t(str, z14, z15);
        if (listM20736t.isEmpty()) {
            return null;
        }
        return listM20736t.get(0);
    }

    /* renamed from: t */
    public static synchronized List<C4394d> m20736t(String str, boolean z14, boolean z15) throws DecoderQueryException {
        try {
            C4386b c4386b = new C4386b(str, z14, z15);
            HashMap<C4386b, List<C4394d>> map = f24288b;
            List<C4394d> list = map.get(c4386b);
            if (list != null) {
                return list;
            }
            int i14 = C4197k0.f23020a;
            ArrayList<C4394d> arrayListM20737u = m20737u(c4386b, i14 >= 21 ? new C4389e(z14, z15) : new C4388d());
            if (z14 && arrayListM20737u.isEmpty() && 21 <= i14 && i14 <= 23) {
                arrayListM20737u = m20737u(c4386b, new C4388d());
                if (!arrayListM20737u.isEmpty()) {
                    C4203p.m19342h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListM20737u.get(0).f24311a);
                }
            }
            m20721e(str, arrayListM20737u);
            AbstractC55507l0 abstractC55507l0M172900u = AbstractC55507l0.m172900u(arrayListM20737u);
            map.put(c4386b, abstractC55507l0M172900u);
            return abstractC55507l0M172900u;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[PHI: r16
  0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009b, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fa A[Catch: Exception -> 0x0144, TRY_ENTER, TryCatch #4 {Exception -> 0x0144, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0119, B:8:0x002b, B:11:0x0036, B:62:0x00f2, B:65:0x00fa, B:67:0x0100, B:69:0x0121, B:70:0x0142), top: B:83:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0121 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<androidx.media3.exoplayer.mediacodec.C4394d> m20737u(androidx.media3.exoplayer.mediacodec.MediaCodecUtil.C4386b r19, androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4387c r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.m20737u(androidx.media3.exoplayer.mediacodec.MediaCodecUtil$b, androidx.media3.exoplayer.mediacodec.MediaCodecUtil$c):java.util.ArrayList");
    }

    /* renamed from: v */
    public static List<C4394d> m20738v(InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14, boolean z15) throws DecoderQueryException {
        List<C4394d> listMo20814a = interfaceC4395e.mo20814a(c4165a.f22776l, z14, z15);
        return AbstractC55507l0.m172898s().m172909j(listMo20814a).m172909j(m20730n(interfaceC4395e, c4165a, z14, z15)).m172910k();
    }

    /* renamed from: w */
    public static List<C4394d> m20739w(List<C4394d> list, final C4165a c4165a) {
        ArrayList arrayList = new ArrayList(list);
        m20714N(arrayList, new InterfaceC4390f() { // from class: r5.m
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.InterfaceC4390f
            /* renamed from: a */
            public final int mo20749a(Object obj) {
                return MediaCodecUtil.m20719c(c4165a, (C4394d) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: x */
    public static C4394d m20740x() throws DecoderQueryException {
        return m20735s("audio/raw", false, false);
    }

    /* renamed from: y */
    public static Pair<Integer, Integer> m20741y(String str, String[] strArr) {
        if (strArr.length < 3) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f24287a.matcher(strArr[1]);
        if (!matcher.matches()) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM20727k = m20727k(strGroup);
        if (numM20727k == null) {
            C4203p.m19342h("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM20726j = m20726j(str2);
        if (numM20726j != null) {
            return new Pair<>(numM20727k, numM20726j);
        }
        C4203p.m19342h("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* renamed from: z */
    public static Pair<Integer, Integer> m20742z(String str, String[] strArr, C24013j c24013j) {
        if (strArr.length < 4) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i14 = 1;
        Matcher matcher = f24287a.matcher(strArr[1]);
        if (!matcher.matches()) {
            C4203p.m19342h("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                C4203p.m19342h("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i14 = (c24013j == null || c24013j.f84517c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numM20702B = m20702B(str2);
        if (numM20702B != null) {
            return new Pair<>(Integer.valueOf(i14), numM20702B);
        }
        C4203p.m19342h("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
