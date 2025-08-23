package p200e5;

import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.packages.psr.common.MapConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52594c;

/* compiled from: MimeTypes.java */
/* renamed from: e5.v */
/* loaded from: classes.dex */
public final class C24025v {

    /* renamed from: a */
    public static final ArrayList<a> f84705a = new ArrayList<>();

    /* renamed from: b */
    public static final Pattern f84706b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* compiled from: MimeTypes.java */
    /* renamed from: e5.v$a */
    public static final class a {

        /* renamed from: a */
        public final String f84707a;

        /* renamed from: b */
        public final String f84708b;

        /* renamed from: c */
        public final int f84709c;
    }

    /* compiled from: MimeTypes.java */
    /* renamed from: e5.v$b */
    public static final class b {

        /* renamed from: a */
        public final int f84710a;

        /* renamed from: b */
        public final int f84711b;

        public b(int i14, int i15) {
            this.f84710a = i14;
            this.f84711b = i15;
        }

        /* renamed from: a */
        public int m70768a() {
            int i14 = this.f84711b;
            if (i14 == 2) {
                return 10;
            }
            if (i14 == 5) {
                return 11;
            }
            if (i14 == 29) {
                return 12;
            }
            if (i14 == 42) {
                return 16;
            }
            if (i14 != 22) {
                return i14 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    /* renamed from: a */
    public static boolean m70749a(String str, String str2) {
        b bVarM70757i;
        int iM70768a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (bVarM70757i = m70757i(str2)) != null && (iM70768a = bVarM70757i.m70768a()) != 0 && iM70768a != 16) {
                }
                break;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m70750b(String str, String str2) {
        return m70752d(str, str2) != null;
    }

    /* renamed from: c */
    public static String m70751c(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C4197k0.m19277n1(str)) {
            String strM70755g = m70755g(str2);
            if (strM70755g != null && m70763o(strM70755g)) {
                return strM70755g;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static String m70752d(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrM19277n1 = C4197k0.m19277n1(str);
            StringBuilder sb4 = new StringBuilder();
            for (String str3 : strArrM19277n1) {
                if (str2.equals(m70755g(str3))) {
                    if (sb4.length() > 0) {
                        sb4.append(",");
                    }
                    sb4.append(str3);
                }
            }
            if (sb4.length() > 0) {
                return sb4.toString();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m70753e(String str) {
        int size = f84705a.size();
        for (int i14 = 0; i14 < size; i14++) {
            a aVar = f84705a.get(i14);
            if (str.startsWith(aVar.f84708b)) {
                return aVar.f84707a;
            }
        }
        return null;
    }

    /* renamed from: f */
    public static int m70754f(String str, String str2) {
        b bVarM70757i;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarM70757i = m70757i(str2)) == null) {
                    return 0;
                }
                return bVarM70757i.m70768a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* renamed from: g */
    public static String m70755g(String str) {
        b bVarM70757i;
        String strM70756h = null;
        if (str == null) {
            return null;
        }
        String strM165221e = C52594c.m165221e(str.trim());
        if (strM165221e.startsWith("avc1") || strM165221e.startsWith("avc3")) {
            return "video/avc";
        }
        if (strM165221e.startsWith("hev1") || strM165221e.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strM165221e.startsWith("dvav") || strM165221e.startsWith("dva1") || strM165221e.startsWith("dvhe") || strM165221e.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strM165221e.startsWith("av01")) {
            return "video/av01";
        }
        if (strM165221e.startsWith("vp9") || strM165221e.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strM165221e.startsWith("vp8") || strM165221e.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!strM165221e.startsWith("mp4a")) {
            return strM165221e.startsWith("mha1") ? "audio/mha1" : strM165221e.startsWith("mhm1") ? "audio/mhm1" : (strM165221e.startsWith("ac-3") || strM165221e.startsWith("dac3")) ? "audio/ac3" : (strM165221e.startsWith("ec-3") || strM165221e.startsWith("dec3")) ? "audio/eac3" : strM165221e.startsWith("ec+3") ? "audio/eac3-joc" : (strM165221e.startsWith("ac-4") || strM165221e.startsWith("dac4")) ? "audio/ac4" : strM165221e.startsWith("dtsc") ? "audio/vnd.dts" : strM165221e.startsWith("dtse") ? "audio/vnd.dts.hd;profile=lbr" : (strM165221e.startsWith("dtsh") || strM165221e.startsWith("dtsl")) ? "audio/vnd.dts.hd" : strM165221e.startsWith("dtsx") ? "audio/vnd.dts.uhd;profile=p2" : strM165221e.startsWith("opus") ? "audio/opus" : strM165221e.startsWith("vorbis") ? "audio/vorbis" : strM165221e.startsWith("flac") ? "audio/flac" : strM165221e.startsWith("stpp") ? "application/ttml+xml" : strM165221e.startsWith("wvtt") ? "text/vtt" : strM165221e.contains("cea708") ? "application/cea-708" : (strM165221e.contains("eia608") || strM165221e.contains("cea608")) ? "application/cea-608" : m70753e(strM165221e);
        }
        if (strM165221e.startsWith("mp4a.") && (bVarM70757i = m70757i(strM165221e)) != null) {
            strM70756h = m70756h(bVarM70757i.f84710a);
        }
        return strM70756h == null ? "audio/mp4a-latm" : strM70756h;
    }

    /* renamed from: h */
    public static String m70756h(int i14) {
        if (i14 == 32) {
            return "video/mp4v-es";
        }
        if (i14 == 33) {
            return "video/avc";
        }
        if (i14 == 35) {
            return "video/hevc";
        }
        if (i14 == 64) {
            return "audio/mp4a-latm";
        }
        if (i14 == 163) {
            return "video/wvc1";
        }
        if (i14 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i14 == 221) {
            return "audio/vorbis";
        }
        if (i14 == 165) {
            return "audio/ac3";
        }
        if (i14 == 166) {
            return "audio/eac3";
        }
        switch (i14) {
            case SuggestionResultType.FLIGHT /* 96 */:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            default:
                switch (i14) {
                    case 169:
                    case MapConstants.MAP_PADDING /* 172 */:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* renamed from: i */
    public static b m70757i(String str) {
        Matcher matcher = f84706b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) C4176a.m19074e(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new b(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static String m70758j(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* renamed from: k */
    public static int m70759k(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m70763o(str)) {
            return 1;
        }
        if (m70766r(str)) {
            return 2;
        }
        if (m70765q(str)) {
            return 3;
        }
        if (m70764p(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return m70760l(str);
    }

    /* renamed from: l */
    public static int m70760l(String str) {
        int size = f84705a.size();
        for (int i14 = 0; i14 < size; i14++) {
            a aVar = f84705a.get(i14);
            if (str.equals(aVar.f84707a)) {
                return aVar.f84709c;
            }
        }
        return -1;
    }

    /* renamed from: m */
    public static int m70761m(String str) {
        return m70759k(m70755g(str));
    }

    /* renamed from: n */
    public static String m70762n(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : C4197k0.m19277n1(str)) {
            String strM70755g = m70755g(str2);
            if (strM70755g != null && m70766r(strM70755g)) {
                return strM70755g;
            }
        }
        return null;
    }

    /* renamed from: o */
    public static boolean m70763o(String str) {
        return "audio".equals(m70758j(str));
    }

    /* renamed from: p */
    public static boolean m70764p(String str) {
        return ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG.equals(m70758j(str)) || "application/x-image-uri".equals(str);
    }

    /* renamed from: q */
    public static boolean m70765q(String str) {
        return TextNodeElement.JSON_PROPERTY_TEXT.equals(m70758j(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: r */
    public static boolean m70766r(String str) {
        return "video".equals(m70758j(str));
    }

    /* renamed from: s */
    public static String m70767s(String str) {
        String strM165221e;
        if (str == null) {
            return null;
        }
        strM165221e = C52594c.m165221e(str);
        strM165221e.getClass();
        switch (strM165221e) {
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strM165221e;
        }
    }
}
