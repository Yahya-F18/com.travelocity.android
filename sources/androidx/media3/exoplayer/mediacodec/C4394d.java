package androidx.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p200e5.C24025v;

/* compiled from: MediaCodecInfo.java */
/* renamed from: androidx.media3.exoplayer.mediacodec.d */
/* loaded from: classes.dex */
public final class C4394d {

    /* renamed from: a */
    public final String f24311a;

    /* renamed from: b */
    public final String f24312b;

    /* renamed from: c */
    public final String f24313c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f24314d;

    /* renamed from: e */
    public final boolean f24315e;

    /* renamed from: f */
    public final boolean f24316f;

    /* renamed from: g */
    public final boolean f24317g;

    /* renamed from: h */
    public final boolean f24318h;

    /* renamed from: i */
    public final boolean f24319i;

    /* renamed from: j */
    public final boolean f24320j;

    /* renamed from: k */
    public final boolean f24321k;

    /* compiled from: MediaCodecInfo.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.d$a */
    public static final class a {
        /* renamed from: a */
        public static int m20812a(MediaCodecInfo.VideoCapabilities videoCapabilities, String str, int i14, int i15, double d14) {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            int iM20813b = m20813b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i14, i15, (int) d14));
            if (iM20813b == 1 && str.equals("video/avc") && m20813b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60)) != 2) {
                return 0;
            }
            return iM20813b;
        }

        /* renamed from: b */
        public static int m20813b(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i14 = 0; i14 < list.size(); i14++) {
                if (list.get(i14).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }
    }

    public C4394d(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f24311a = (String) C4176a.m19074e(str);
        this.f24312b = str2;
        this.f24313c = str3;
        this.f24314d = codecCapabilities;
        this.f24318h = z14;
        this.f24319i = z15;
        this.f24320j = z16;
        this.f24315e = z17;
        this.f24316f = z18;
        this.f24317g = z19;
        this.f24321k = C24025v.m70766r(str2);
    }

    /* renamed from: A */
    public static boolean m20782A(String str) {
        if (C4197k0.f23020a > 22) {
            return false;
        }
        String str2 = C4197k0.f23023d;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    /* renamed from: B */
    public static boolean m20783B(String str, int i14) {
        if (!"video/hevc".equals(str) || 2 != i14) {
            return false;
        }
        String str2 = C4197k0.f23021b;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    /* renamed from: C */
    public static boolean m20784C(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(C4197k0.f23021b)) ? false : true;
    }

    /* renamed from: D */
    public static C4394d m20785D(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z24;
        boolean z25;
        boolean z26;
        String str6;
        boolean z27 = (z17 || codecCapabilities == null || !m20790h(codecCapabilities) || m20782A(str)) ? false : true;
        boolean z28 = codecCapabilities != null && m20794t(codecCapabilities);
        if (z18 || (codecCapabilities != null && m20792r(codecCapabilities))) {
            z19 = true;
            str4 = str;
            str5 = str3;
            codecCapabilities2 = codecCapabilities;
            z24 = z14;
            z25 = z15;
            z26 = z16;
            str6 = str2;
        } else {
            z19 = false;
            str6 = str2;
            str5 = str3;
            codecCapabilities2 = codecCapabilities;
            z24 = z14;
            z25 = z15;
            z26 = z16;
            str4 = str;
        }
        return new C4394d(str4, str6, str5, codecCapabilities2, z24, z25, z26, z27, z28, z19);
    }

    /* renamed from: a */
    public static int m20786a(String str, String str2, int i14) {
        if (i14 > 1 || ((C4197k0.f23020a >= 26 && i14 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i14;
        }
        int i15 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        C4203p.m19342h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i14 + " to " + i15 + "]");
        return i15;
    }

    /* renamed from: c */
    public static Point m20787c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i14, int i15) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(C4197k0.m19266k(i14, widthAlignment) * widthAlignment, C4197k0.m19266k(i15, heightAlignment) * heightAlignment);
    }

    /* renamed from: d */
    public static boolean m20788d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i14, int i15, double d14) {
        Point pointM20787c = m20787c(videoCapabilities, i14, i15);
        int i16 = pointM20787c.x;
        int i17 = pointM20787c.y;
        return (d14 == -1.0d || d14 < 1.0d) ? videoCapabilities.isSizeSupported(i16, i17) : videoCapabilities.areSizeAndRateSupported(i16, i17, Math.floor(d14));
    }

    /* renamed from: f */
    public static MediaCodecInfo.CodecProfileLevel[] m20789f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i14 = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i14;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* renamed from: h */
    public static boolean m20790h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C4197k0.f23020a >= 19 && m20791i(codecCapabilities);
    }

    /* renamed from: i */
    public static boolean m20791i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* renamed from: r */
    public static boolean m20792r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C4197k0.f23020a >= 21 && m20793s(codecCapabilities);
    }

    /* renamed from: s */
    public static boolean m20793s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* renamed from: t */
    public static boolean m20794t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C4197k0.f23020a >= 21 && m20795u(codecCapabilities);
    }

    /* renamed from: u */
    public static boolean m20795u(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* renamed from: y */
    public static boolean m20796y(String str) {
        return "audio/opus".equals(str);
    }

    /* renamed from: z */
    public static boolean m20797z(String str) {
        return C4197k0.f23023d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: b */
    public Point m20798b(int i14, int i15) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f24314d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m20787c(videoCapabilities, i14, i15);
    }

    /* renamed from: e */
    public C4340f m20799e(C4165a c4165a, C4165a c4165a2) {
        C4165a c4165a3;
        C4165a c4165a4;
        int i14 = !C4197k0.m19242c(c4165a.f22776l, c4165a2.f22776l) ? 8 : 0;
        if (this.f24321k) {
            if (c4165a.f22784t != c4165a2.f22784t) {
                i14 |= 1024;
            }
            if (!this.f24315e && (c4165a.f22781q != c4165a2.f22781q || c4165a.f22782r != c4165a2.f22782r)) {
                i14 |= 512;
            }
            if (!C4197k0.m19242c(c4165a.f22788x, c4165a2.f22788x)) {
                i14 |= 2048;
            }
            if (m20797z(this.f24311a) && !c4165a.m18869d(c4165a2)) {
                i14 |= 2;
            }
            if (i14 == 0) {
                return new C4340f(this.f24311a, c4165a, c4165a2, c4165a.m18869d(c4165a2) ? 3 : 2, 0);
            }
            c4165a3 = c4165a;
            c4165a4 = c4165a2;
        } else {
            c4165a3 = c4165a;
            c4165a4 = c4165a2;
            if (c4165a3.f22789y != c4165a4.f22789y) {
                i14 |= 4096;
            }
            if (c4165a3.f22790z != c4165a4.f22790z) {
                i14 |= Segment.SIZE;
            }
            if (c4165a3.f22756A != c4165a4.f22756A) {
                i14 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i14 == 0 && "audio/mp4a-latm".equals(this.f24312b)) {
                Pair<Integer, Integer> pairM20734r = MediaCodecUtil.m20734r(c4165a3);
                Pair<Integer, Integer> pairM20734r2 = MediaCodecUtil.m20734r(c4165a4);
                if (pairM20734r != null && pairM20734r2 != null) {
                    int iIntValue = ((Integer) pairM20734r.first).intValue();
                    int iIntValue2 = ((Integer) pairM20734r2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C4340f(this.f24311a, c4165a3, c4165a4, 3, 0);
                    }
                }
            }
            if (!c4165a3.m18869d(c4165a4)) {
                i14 |= 32;
            }
            if (m20796y(this.f24312b)) {
                i14 |= 2;
            }
            if (i14 == 0) {
                return new C4340f(this.f24311a, c4165a3, c4165a4, 1, 0);
            }
        }
        return new C4340f(this.f24311a, c4165a3, c4165a4, 0, i14);
    }

    /* renamed from: g */
    public MediaCodecInfo.CodecProfileLevel[] m20800g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f24314d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* renamed from: j */
    public boolean m20801j(int i14) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f24314d;
        if (codecCapabilities == null) {
            m20811x("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m20811x("channelCount.aCaps");
            return false;
        }
        if (m20786a(this.f24311a, this.f24312b, audioCapabilities.getMaxInputChannelCount()) >= i14) {
            return true;
        }
        m20811x("channelCount.support, " + i14);
        return false;
    }

    /* renamed from: k */
    public boolean m20802k(int i14) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f24314d;
        if (codecCapabilities == null) {
            m20811x("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m20811x("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i14)) {
            return true;
        }
        m20811x("sampleRate.support, " + i14);
        return false;
    }

    /* renamed from: l */
    public final boolean m20803l(C4165a c4165a, boolean z14) {
        Pair<Integer, Integer> pairM20734r = MediaCodecUtil.m20734r(c4165a);
        if (pairM20734r == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM20734r.first).intValue();
        int iIntValue2 = ((Integer) pairM20734r.second).intValue();
        if ("video/dolby-vision".equals(c4165a.f22776l)) {
            if (!"video/avc".equals(this.f24312b)) {
                iIntValue = "video/hevc".equals(this.f24312b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f24321k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM20800g = m20800g();
        if (C4197k0.f23020a <= 23 && "video/x-vnd.on2.vp9".equals(this.f24312b) && codecProfileLevelArrM20800g.length == 0) {
            codecProfileLevelArrM20800g = m20789f(this.f24314d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM20800g) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z14) && !m20783B(this.f24312b, iIntValue))) {
                return true;
            }
        }
        m20811x("codec.profileLevel, " + c4165a.f22773i + ", " + this.f24313c);
        return false;
    }

    /* renamed from: m */
    public boolean m20804m(C4165a c4165a) {
        return m20807p(c4165a) && m20803l(c4165a, false);
    }

    /* renamed from: n */
    public boolean m20805n(C4165a c4165a) throws MediaCodecUtil.DecoderQueryException {
        int i14;
        int i15;
        int i16;
        if (!m20807p(c4165a) || !m20803l(c4165a, true)) {
            return false;
        }
        if (!this.f24321k) {
            return C4197k0.f23020a < 21 || (((i14 = c4165a.f22790z) == -1 || m20802k(i14)) && ((i15 = c4165a.f22789y) == -1 || m20801j(i15)));
        }
        int i17 = c4165a.f22781q;
        if (i17 <= 0 || (i16 = c4165a.f22782r) <= 0) {
            return true;
        }
        if (C4197k0.f23020a >= 21) {
            return m20809v(i17, i16, c4165a.f22783s);
        }
        boolean z14 = i17 * i16 <= MediaCodecUtil.m20712L();
        if (!z14) {
            m20811x("legacyFrameSize, " + c4165a.f22781q + "x" + c4165a.f22782r);
        }
        return z14;
    }

    /* renamed from: o */
    public boolean m20806o() {
        if (C4197k0.f23020a >= 29 && "video/x-vnd.on2.vp9".equals(this.f24312b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m20800g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m20807p(C4165a c4165a) {
        return this.f24312b.equals(c4165a.f22776l) || this.f24312b.equals(MediaCodecUtil.m20729m(c4165a));
    }

    /* renamed from: q */
    public boolean m20808q(C4165a c4165a) {
        if (this.f24321k) {
            return this.f24315e;
        }
        Pair<Integer, Integer> pairM20734r = MediaCodecUtil.m20734r(c4165a);
        return pairM20734r != null && ((Integer) pairM20734r.first).intValue() == 42;
    }

    public String toString() {
        return this.f24311a;
    }

    /* renamed from: v */
    public boolean m20809v(int i14, int i15, double d14) {
        int i16;
        int i17;
        double d15;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f24314d;
        if (codecCapabilities == null) {
            m20811x("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m20811x("sizeAndRate.vCaps");
            return false;
        }
        if (C4197k0.f23020a >= 29) {
            i16 = i14;
            i17 = i15;
            d15 = d14;
            int iM20812a = a.m20812a(videoCapabilities, this.f24312b, i16, i17, d15);
            if (iM20812a == 2) {
                return true;
            }
            if (iM20812a == 1) {
                m20811x("sizeAndRate.cover, " + i16 + "x" + i17 + "@" + d15);
                return false;
            }
        } else {
            i16 = i14;
            i17 = i15;
            d15 = d14;
        }
        if (!m20788d(videoCapabilities, i16, i17, d15)) {
            if (i16 >= i17 || !m20784C(this.f24311a) || !m20788d(videoCapabilities, i17, i16, d15)) {
                m20811x("sizeAndRate.support, " + i16 + "x" + i17 + "@" + d15);
                return false;
            }
            m20810w("sizeAndRate.rotated, " + i16 + "x" + i17 + "@" + d15);
        }
        return true;
    }

    /* renamed from: w */
    public final void m20810w(String str) {
        C4203p.m19336b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f24311a + ", " + this.f24312b + "] [" + C4197k0.f23024e + "]");
    }

    /* renamed from: x */
    public final void m20811x(String str) {
        C4203p.m19336b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f24311a + ", " + this.f24312b + "] [" + C4197k0.f23024e + "]");
    }
}
