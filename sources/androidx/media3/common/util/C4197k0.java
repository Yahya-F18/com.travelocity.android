package androidx.media3.common.util;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.packages.psr.common.MapConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.maps.model.PinConfig;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.serde.Key;
import com.quantummetric.instrument.BuildConfig;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import mm3.C52594c;
import mm3.C52597e;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.joda.time.DateTimeConstants;
import p200e5.C24025v;
import p200e5.InterfaceC24027x;
import pm3.C60598a;
import pm3.C60601d;
import qm3.C62658h;

/* compiled from: Util.java */
/* renamed from: androidx.media3.common.util.k0 */
/* loaded from: classes.dex */
public final class C4197k0 {

    /* renamed from: a */
    public static final int f23020a;

    /* renamed from: b */
    public static final String f23021b;

    /* renamed from: c */
    public static final String f23022c;

    /* renamed from: d */
    public static final String f23023d;

    /* renamed from: e */
    public static final String f23024e;

    /* renamed from: f */
    public static final byte[] f23025f;

    /* renamed from: g */
    public static final long[] f23026g;

    /* renamed from: h */
    public static final Pattern f23027h;

    /* renamed from: i */
    public static final Pattern f23028i;

    /* renamed from: j */
    public static final Pattern f23029j;

    /* renamed from: k */
    public static final Pattern f23030k;

    /* renamed from: l */
    public static HashMap<String, String> f23031l;

    /* renamed from: m */
    public static final String[] f23032m;

    /* renamed from: n */
    public static final String[] f23033n;

    /* renamed from: o */
    public static final int[] f23034o;

    /* renamed from: p */
    public static final int[] f23035p;

    /* renamed from: q */
    public static final int[] f23036q;

    /* compiled from: Util.java */
    /* renamed from: androidx.media3.common.util.k0$a */
    public static final class a {
        /* renamed from: a */
        public static Drawable m19313a(Context context, Resources resources, int i14) {
            return resources.getDrawable(i14, context.getTheme());
        }
    }

    static {
        int i14 = Build.VERSION.SDK_INT;
        f23020a = i14;
        String str = Build.DEVICE;
        f23021b = str;
        String str2 = Build.MANUFACTURER;
        f23022c = str2;
        String str3 = Build.MODEL;
        f23023d = str3;
        f23024e = str + ", " + str3 + ", " + str2 + ", " + i14;
        f23025f = new byte[0];
        f23026g = new long[0];
        f23027h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f23028i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f23029j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f23030k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f23032m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f23033n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f23034o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f23035p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f23036q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, WebSocketProtocol.PAYLOAD_SHORT, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, MFADialogViewModel.CHALLENGE, 238, 233, 252, 251, 242, 245, 216, 223, 214, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 196, 195, 202, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 144, 151, 158, 153, 140, 139, 130, 133, DateTimeConstants.HOURS_PER_WEEK, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 213, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, SuggestionResultType.REGION, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, MapConstants.MAP_PADDING, 165, 162, 143, ModuleDescriptor.MODULE_VERSION, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 104, 97, 102, 115, 116, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 122, 137, 142, BuildConfig.VERSION_CODE, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, 200, 221, 218, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, Constants.SWIPE_MIN_DISTANCE, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, 215, 194, 197, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 230, 225, 232, 239, Constants.SWIPE_THRESHOLD_VELOCITY, 253, 244, 243};
    }

    /* renamed from: A */
    public static Handler m19184A() {
        return m19186B(null);
    }

    /* renamed from: A0 */
    public static int m19185A0(Uri uri) {
        int iM19187B0;
        String scheme = uri.getScheme();
        if (scheme != null && C52594c.m165217a("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iM19187B0 = m19187B0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iM19187B0;
        }
        Matcher matcher = f23030k.matcher((CharSequence) C4176a.m19074e(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    /* renamed from: B */
    public static Handler m19186B(Handler.Callback callback) {
        return m19311z((Looper) C4176a.m19078i(Looper.myLooper()), callback);
    }

    /* renamed from: B0 */
    public static int m19187B0(String str) {
        String strM165221e = C52594c.m165221e(str);
        strM165221e.getClass();
        switch (strM165221e) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    /* renamed from: C */
    public static Handler m19188C() {
        return m19190D(null);
    }

    /* renamed from: C0 */
    public static int m19189C0(Uri uri, String str) {
        if (str == null) {
            return m19185A0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    /* renamed from: D */
    public static Handler m19190D(Handler.Callback callback) {
        return m19311z(m19226V(), callback);
    }

    /* renamed from: D0 */
    public static boolean m19191D0(C4212y c4212y, C4212y c4212y2, Inflater inflater) {
        if (c4212y.m19404a() <= 0) {
            return false;
        }
        if (c4212y2.m19405b() < c4212y.m19404a()) {
            c4212y2.m19406c(c4212y.m19404a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c4212y.m19408e(), c4212y.m19409f(), c4212y.m19404a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c4212y2.m19408e(), iInflate, c4212y2.m19405b() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    }
                    if (iInflate == c4212y2.m19405b()) {
                        c4212y2.m19406c(c4212y2.m19405b() * 2);
                    }
                } else {
                    c4212y2.m19400T(iInflate);
                    inflater.reset();
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    /* renamed from: E */
    public static HashMap<String, String> m19192E() throws MissingResourceException {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f23032m.length);
        int i14 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f23032m;
            if (i14 >= strArr.length) {
                return map;
            }
            map.put(strArr[i14], strArr[i14 + 1]);
            i14 += 2;
        }
    }

    /* renamed from: E0 */
    public static String m19193E0(int i14) {
        return Integer.toString(i14, 36);
    }

    /* renamed from: F */
    public static long m19194F(long j14, int i14) {
        return m19253f1(j14, i14, 1000000L, RoundingMode.CEILING);
    }

    /* renamed from: F0 */
    public static boolean m19195F0(Context context) {
        return f23020a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* renamed from: G */
    public static String m19196G(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: G0 */
    public static boolean m19197G0(String str) {
        str.getClass();
        switch (str) {
            case "image/heif":
                return f23020a >= 26;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    /* renamed from: H */
    public static String m19198H(byte[] bArr) {
        return new String(bArr, C52597e.f210590c);
    }

    /* renamed from: H0 */
    public static boolean m19199H0(int i14) {
        return i14 == 21 || i14 == 1342177280 || i14 == 22 || i14 == 1610612736 || i14 == 4;
    }

    /* renamed from: I */
    public static String m19200I(byte[] bArr, int i14, int i15) {
        return new String(bArr, i14, i15, C52597e.f210590c);
    }

    /* renamed from: I0 */
    public static boolean m19201I0(int i14) {
        return i14 == 3 || i14 == 2 || i14 == 268435456 || i14 == 21 || i14 == 1342177280 || i14 == 22 || i14 == 1610612736 || i14 == 4;
    }

    /* renamed from: J */
    public static int m19202J(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* renamed from: J0 */
    public static boolean m19203J0(Context context) {
        int i14 = f23020a;
        if (i14 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i14 != 30) {
            return false;
        }
        String str = f23023d;
        return C52594c.m165217a(str, "moto g(20)") || C52594c.m165217a(str, "rmx3231");
    }

    /* renamed from: K */
    public static int m19204K(int i14) {
        if (i14 == 20) {
            return 30;
        }
        if (i14 == 22) {
            return 31;
        }
        if (i14 == 30) {
            return 34;
        }
        switch (i14) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i14) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    /* renamed from: K0 */
    public static boolean m19205K0(int i14) {
        return i14 == 10 || i14 == 13;
    }

    /* renamed from: L */
    public static AudioFormat m19206L(int i14, int i15, int i16) {
        return new AudioFormat.Builder().setSampleRate(i14).setChannelMask(i15).setEncoding(i16).build();
    }

    /* renamed from: L0 */
    public static boolean m19207L0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    @android.annotation.SuppressLint({"InlinedApi"})
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m19208M(int r2) {
        /*
            r0 = 6396(0x18fc, float:8.963E-42)
            switch(r2) {
                case 1: goto L28;
                case 2: goto L25;
                case 3: goto L22;
                case 4: goto L1f;
                case 5: goto L1c;
                case 6: goto L19;
                case 7: goto L16;
                case 8: goto L15;
                case 9: goto L5;
                case 10: goto Lb;
                case 11: goto L5;
                case 12: goto L7;
                default: goto L5;
            }
        L5:
            r2 = 0
            return r2
        L7:
            r2 = 743676(0xb58fc, float:1.042112E-39)
            return r2
        Lb:
            int r2 = androidx.media3.common.util.C4197k0.f23020a
            r1 = 32
            if (r2 < r1) goto L15
            r2 = 737532(0xb40fc, float:1.033502E-39)
            return r2
        L15:
            return r0
        L16:
            r2 = 1276(0x4fc, float:1.788E-42)
            return r2
        L19:
            r2 = 252(0xfc, float:3.53E-43)
            return r2
        L1c:
            r2 = 220(0xdc, float:3.08E-43)
            return r2
        L1f:
            r2 = 204(0xcc, float:2.86E-43)
            return r2
        L22:
            r2 = 28
            return r2
        L25:
            r2 = 12
            return r2
        L28:
            r2 = 4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.util.C4197k0.m19208M(int):int");
    }

    /* renamed from: M0 */
    public static boolean m19209M0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* renamed from: N */
    public static InterfaceC24027x.b m19210N(InterfaceC24027x interfaceC24027x, InterfaceC24027x.b bVar) {
        boolean zMo20973g = interfaceC24027x.mo20973g();
        boolean zMo70614E = interfaceC24027x.mo70614E();
        boolean zMo70625c0 = interfaceC24027x.mo70625c0();
        boolean zMo70631q = interfaceC24027x.mo70631q();
        boolean zMo70617K = interfaceC24027x.mo70617K();
        boolean zMo70621S = interfaceC24027x.mo70621S();
        boolean zM70501q = interfaceC24027x.mo20952U().m70501q();
        boolean z14 = false;
        InterfaceC24027x.b.a aVarM70776d = new InterfaceC24027x.b.a().m70774b(bVar).m70776d(4, !zMo20973g).m70776d(5, zMo70614E && !zMo20973g).m70776d(6, zMo70625c0 && !zMo20973g).m70776d(7, !zM70501q && (zMo70625c0 || !zMo70617K || zMo70614E) && !zMo20973g).m70776d(8, zMo70631q && !zMo20973g).m70776d(9, !zM70501q && (zMo70631q || (zMo70617K && zMo70621S)) && !zMo20973g).m70776d(10, !zMo20973g).m70776d(11, zMo70614E && !zMo20973g);
        if (zMo70614E && !zMo20973g) {
            z14 = true;
        }
        return aVarM70776d.m70776d(12, z14).m70777e();
    }

    /* renamed from: N0 */
    public static boolean m19211N0(Context context) {
        return f23020a >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    /* renamed from: O */
    public static int m19212O(ByteBuffer byteBuffer, int i14) {
        int i15 = byteBuffer.getInt(i14);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i15 : Integer.reverseBytes(i15);
    }

    /* renamed from: O0 */
    public static int m19213O0(int[] iArr, int i14) {
        for (int i15 = 0; i15 < iArr.length; i15++) {
            if (iArr[i15] == i14) {
                return i15;
            }
        }
        return -1;
    }

    /* renamed from: P */
    public static int m19214P(String str, int i14) {
        int i15 = 0;
        for (String str2 : m19277n1(str)) {
            if (i14 == C24025v.m70761m(str2)) {
                i15++;
            }
        }
        return i15;
    }

    /* renamed from: P0 */
    public static String m19215P0(String str) {
        int i14 = 0;
        while (true) {
            String[] strArr = f23033n;
            if (i14 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i14])) {
                return strArr[i14 + 1] + str.substring(strArr[i14].length());
            }
            i14 += 2;
        }
    }

    /* renamed from: Q */
    public static String m19216Q(String str, int i14) {
        String[] strArrM19277n1 = m19277n1(str);
        if (strArrM19277n1.length == 0) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        for (String str2 : strArrM19277n1) {
            if (i14 == C24025v.m70761m(str2)) {
                if (sb4.length() > 0) {
                    sb4.append(",");
                }
                sb4.append(str2);
            }
        }
        if (sb4.length() > 0) {
            return sb4.toString();
        }
        return null;
    }

    /* renamed from: Q0 */
    public static <T> void m19217Q0(List<T> list, int i14, int i15, int i16) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i17 = (i15 - i14) - 1; i17 >= 0; i17--) {
            arrayDeque.addFirst(list.remove(i14 + i17));
        }
        list.addAll(Math.min(i16, list.size()), arrayDeque);
    }

    /* renamed from: R */
    public static String m19218R(Object[] objArr) {
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < objArr.length; i14++) {
            sb4.append(objArr[i14].getClass().getSimpleName());
            if (i14 < objArr.length - 1) {
                sb4.append(", ");
            }
        }
        return sb4.toString();
    }

    /* renamed from: R0 */
    public static long m19219R0(long j14) {
        return (j14 == -9223372036854775807L || j14 == Long.MIN_VALUE) ? j14 : j14 * 1000;
    }

    /* renamed from: S */
    public static String m19220S(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService(ULScreensKt.PHONE)) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return C52594c.m165222f(networkCountryIso);
            }
        }
        return C52594c.m165222f(Locale.getDefault().getCountry());
    }

    /* renamed from: S0 */
    public static ExecutorService m19221S0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: androidx.media3.common.util.j0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C4197k0.m19236a(str, runnable);
            }
        });
    }

    /* renamed from: T */
    public static Point m19222T(Context context) {
        DisplayManager displayManager;
        Display display = (f23020a < 17 || (displayManager = (DisplayManager) context.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY)) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) C4176a.m19074e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m19224U(context, display);
    }

    /* renamed from: T0 */
    public static String m19223T0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM165221e = C52594c.m165221e(str);
        String str2 = m19274m1(strM165221e, FlightsConstants.MINUS_OPERATOR)[0];
        if (f23031l == null) {
            f23031l = m19192E();
        }
        String str3 = f23031l.get(str2);
        if (str3 != null) {
            strM165221e = str3 + strM165221e.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? m19215P0(strM165221e) : strM165221e;
    }

    /* renamed from: U */
    public static Point m19224U(Context context, Display display) throws NumberFormatException {
        if (display.getDisplayId() == 0 && m19209M0(context)) {
            String strM19297u0 = f23020a < 28 ? m19297u0("sys.display-size") : m19297u0("vendor.display-size");
            if (!TextUtils.isEmpty(strM19297u0)) {
                try {
                    String[] strArrM19271l1 = m19271l1(strM19297u0.trim(), "x");
                    if (strArrM19271l1.length == 2) {
                        int i14 = Integer.parseInt(strArrM19271l1[0]);
                        int i15 = Integer.parseInt(strArrM19271l1[1]);
                        if (i14 > 0 && i15 > 0) {
                            return new Point(i14, i15);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                C4203p.m19337c("Util", "Invalid display size: " + strM19297u0);
            }
            if ("Sony".equals(f23022c) && f23023d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i16 = f23020a;
        if (i16 >= 23) {
            m19234Z(display, point);
        } else if (i16 >= 17) {
            m19232Y(display, point);
        } else {
            m19230X(display, point);
        }
        return point;
    }

    /* renamed from: U0 */
    public static <T> T[] m19225U0(T[] tArr, T t14) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t14;
        return (T[]) m19263j(objArrCopyOf);
    }

    /* renamed from: V */
    public static Looper m19226V() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* renamed from: V0 */
    public static <T> T[] m19227V0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: W */
    public static Locale m19228W() {
        return f23020a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    /* renamed from: W0 */
    public static <T> T[] m19229W0(T[] tArr, int i14) {
        C4176a.m19070a(i14 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i14);
    }

    /* renamed from: X */
    public static void m19230X(Display display, Point point) {
        display.getSize(point);
    }

    /* renamed from: X0 */
    public static <T> T[] m19231X0(T[] tArr, int i14, int i15) {
        C4176a.m19070a(i14 >= 0);
        C4176a.m19070a(i15 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i14, i15);
    }

    /* renamed from: Y */
    public static void m19232Y(Display display, Point point) {
        display.getRealSize(point);
    }

    /* renamed from: Y0 */
    public static long m19233Y0(String str) throws ParserException {
        Matcher matcher = f23027h.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.m18851a("Invalid date/time format: " + str, null);
        }
        int i14 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i14 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if (FlightsConstants.MINUS_OPERATOR.equals(matcher.group(11))) {
                i14 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i14 != 0 ? timeInMillis - (i14 * 60000) : timeInMillis;
    }

    /* renamed from: Z */
    public static void m19234Z(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* renamed from: Z0 */
    public static boolean m19235Z0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* renamed from: a */
    public static /* synthetic */ Thread m19236a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* renamed from: a0 */
    public static Drawable m19237a0(Context context, Resources resources, int i14) {
        return f23020a >= 21 ? a.m19313a(context, resources, i14) : resources.getDrawable(i14);
    }

    /* renamed from: a1 */
    public static boolean m19238a1(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: b */
    public static long m19239b(long j14, long j15, long j16) {
        long j17 = j14 + j15;
        return ((j14 ^ j17) & (j15 ^ j17)) < 0 ? j16 : j17;
    }

    /* renamed from: b0 */
    public static int m19240b0(int i14) {
        if (i14 == 2 || i14 == 4) {
            return 6005;
        }
        if (i14 == 10) {
            return 6004;
        }
        if (i14 == 7) {
            return 6005;
        }
        if (i14 == 8) {
            return 6003;
        }
        switch (i14) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i14) {
                    case 24:
                    case 25:
                    case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    case 27:
                    case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    /* renamed from: b1 */
    public static <T> void m19241b1(List<T> list, int i14, int i15) {
        if (i14 < 0 || i15 > list.size() || i14 > i15) {
            throw new IllegalArgumentException();
        }
        if (i14 != i15) {
            list.subList(i14, i15).clear();
        }
    }

    /* renamed from: c */
    public static boolean m19242c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: c0 */
    public static int m19243c0(String str) throws NumberFormatException {
        String[] strArrM19271l1;
        int length;
        int i14 = 0;
        if (str == null || (length = (strArrM19271l1 = m19271l1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrM19271l1[length - 1];
        boolean z14 = length >= 3 && "neg".equals(strArrM19271l1[length - 2]);
        try {
            i14 = Integer.parseInt((String) C4176a.m19074e(str2));
            if (z14) {
                return -i14;
            }
        } catch (NumberFormatException unused) {
        }
        return i14;
    }

    /* renamed from: c1 */
    public static long m19244c1(long j14, int i14) {
        return m19253f1(j14, 1000000L, i14, RoundingMode.FLOOR);
    }

    /* renamed from: d */
    public static int m19245d(long[] jArr, long j14, boolean z14, boolean z15) {
        int i14;
        int i15;
        int iBinarySearch = Arrays.binarySearch(jArr, j14);
        if (iBinarySearch < 0) {
            i15 = ~iBinarySearch;
        } else {
            while (true) {
                i14 = iBinarySearch + 1;
                if (i14 >= jArr.length || jArr[i14] != j14) {
                    break;
                }
                iBinarySearch = i14;
            }
            i15 = z14 ? iBinarySearch : i14;
        }
        return z15 ? Math.min(jArr.length - 1, i15) : i15;
    }

    /* renamed from: d0 */
    public static String m19246d0(int i14) {
        if (i14 == 0) {
            return "NO";
        }
        if (i14 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i14 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i14 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i14 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* renamed from: d1 */
    public static long m19247d1(long j14, long j15, long j16) {
        return m19253f1(j14, j15, j16, RoundingMode.FLOOR);
    }

    /* renamed from: e */
    public static int m19248e(C4204q c4204q, long j14, boolean z14, boolean z15) {
        int i14;
        int iM19350c = c4204q.m19350c() - 1;
        int i15 = 0;
        while (i15 <= iM19350c) {
            int i16 = (i15 + iM19350c) >>> 1;
            if (c4204q.m19349b(i16) < j14) {
                i15 = i16 + 1;
            } else {
                iM19350c = i16 - 1;
            }
        }
        if (z14 && (i14 = iM19350c + 1) < c4204q.m19350c() && c4204q.m19349b(i14) == j14) {
            return i14;
        }
        if (z15 && iM19350c == -1) {
            return 0;
        }
        return iM19350c;
    }

    /* renamed from: e0 */
    public static String m19249e0(Locale locale) {
        return f23020a >= 21 ? m19252f0(locale) : locale.toString();
    }

    /* renamed from: e1 */
    public static void m19250e1(long[] jArr, long j14, long j15) {
        m19259h1(jArr, j14, j15, RoundingMode.FLOOR);
    }

    /* renamed from: f */
    public static <T extends Comparable<? super T>> int m19251f(List<? extends Comparable<? super T>> list, T t14, boolean z14, boolean z15) {
        int i14;
        int i15;
        int iBinarySearch = Collections.binarySearch(list, t14);
        if (iBinarySearch < 0) {
            i15 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i14 = iBinarySearch - 1;
                if (i14 < 0 || list.get(i14).compareTo(t14) != 0) {
                    break;
                }
                iBinarySearch = i14;
            }
            i15 = z14 ? iBinarySearch : i14;
        }
        return z15 ? Math.max(0, i15) : i15;
    }

    /* renamed from: f0 */
    public static String m19252f0(Locale locale) {
        return locale.toLanguageTag();
    }

    /* renamed from: f1 */
    public static long m19253f1(long j14, long j15, long j16, RoundingMode roundingMode) {
        if (j14 == 0 || j15 == 0) {
            return 0L;
        }
        return (j16 < j15 || j16 % j15 != 0) ? (j16 >= j15 || j15 % j16 != 0) ? (j16 < j14 || j16 % j14 != 0) ? (j16 >= j14 || j14 % j16 != 0) ? m19256g1(j14, j15, j16, roundingMode) : C60601d.m189244d(j15, C60601d.m189242b(j14, j16, RoundingMode.UNNECESSARY)) : C60601d.m189242b(j15, C60601d.m189242b(j16, j14, RoundingMode.UNNECESSARY), roundingMode) : C60601d.m189244d(j14, C60601d.m189242b(j15, j16, RoundingMode.UNNECESSARY)) : C60601d.m189242b(j14, C60601d.m189242b(j16, j15, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* renamed from: g */
    public static int m19254g(int[] iArr, int i14, boolean z14, boolean z15) {
        int i15;
        int i16;
        int iBinarySearch = Arrays.binarySearch(iArr, i14);
        if (iBinarySearch < 0) {
            i16 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i15 = iBinarySearch - 1;
                if (i15 < 0 || iArr[i15] != i14) {
                    break;
                }
                iBinarySearch = i15;
            }
            i16 = z14 ? iBinarySearch : i15;
        }
        return z15 ? Math.max(0, i16) : i16;
    }

    /* renamed from: g0 */
    public static int m19255g0(Context context) {
        return m19203J0(context) ? 1 : 5;
    }

    /* renamed from: g1 */
    public static long m19256g1(long j14, long j15, long j16, RoundingMode roundingMode) {
        long jM189244d = C60601d.m189244d(j14, j15);
        if (jM189244d != Long.MAX_VALUE && jM189244d != Long.MIN_VALUE) {
            return C60601d.m189242b(jM189244d, j16, roundingMode);
        }
        long jM189243c = C60601d.m189243c(Math.abs(j15), Math.abs(j16));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jM189242b = C60601d.m189242b(j15, jM189243c, roundingMode2);
        long jM189242b2 = C60601d.m189242b(j16, jM189243c, roundingMode2);
        long jM189243c2 = C60601d.m189243c(Math.abs(j14), Math.abs(jM189242b2));
        long jM189242b3 = C60601d.m189242b(j14, jM189243c2, roundingMode2);
        long jM189242b4 = C60601d.m189242b(jM189242b2, jM189243c2, roundingMode2);
        long jM189244d2 = C60601d.m189244d(jM189242b3, jM189242b);
        if (jM189244d2 != Long.MAX_VALUE && jM189244d2 != Long.MIN_VALUE) {
            return C60601d.m189242b(jM189244d2, jM189242b4, roundingMode);
        }
        double d14 = jM189242b3 * (jM189242b / jM189242b4);
        if (d14 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d14 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return C60598a.m189234c(d14, roundingMode);
    }

    /* renamed from: h */
    public static int m19257h(long[] jArr, long j14, boolean z14, boolean z15) {
        int i14;
        int i15;
        int iBinarySearch = Arrays.binarySearch(jArr, j14);
        if (iBinarySearch < 0) {
            i15 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i14 = iBinarySearch - 1;
                if (i14 < 0 || jArr[i14] != j14) {
                    break;
                }
                iBinarySearch = i14;
            }
            i15 = z14 ? iBinarySearch : i14;
        }
        return z15 ? Math.max(0, i15) : i15;
    }

    /* renamed from: h0 */
    public static long m19258h0(long j14, float f14) {
        return f14 == 1.0f ? j14 : Math.round(j14 * f14);
    }

    /* renamed from: h1 */
    public static void m19259h1(long[] jArr, long j14, long j15, RoundingMode roundingMode) {
        if (j14 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i14 = 0;
        if (j15 >= j14 && j15 % j14 == 0) {
            long jM189242b = C60601d.m189242b(j15, j14, RoundingMode.UNNECESSARY);
            while (i14 < jArr.length) {
                jArr[i14] = C60601d.m189242b(jArr[i14], jM189242b, roundingMode);
                i14++;
            }
            return;
        }
        if (j15 < j14 && j14 % j15 == 0) {
            long jM189242b2 = C60601d.m189242b(j14, j15, RoundingMode.UNNECESSARY);
            while (i14 < jArr.length) {
                jArr[i14] = C60601d.m189244d(jArr[i14], jM189242b2);
                i14++;
            }
            return;
        }
        for (int i15 = 0; i15 < jArr.length; i15++) {
            long j16 = jArr[i15];
            if (j16 != 0) {
                if (j15 >= j16 && j15 % j16 == 0) {
                    jArr[i15] = C60601d.m189242b(j14, C60601d.m189242b(j15, j16, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j15 >= j16 || j16 % j15 != 0) {
                    jArr[i15] = m19256g1(j16, j14, j15, roundingMode);
                } else {
                    jArr[i15] = C60601d.m189244d(j14, C60601d.m189242b(j16, j15, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    /* renamed from: i0 */
    public static long m19261i0(long j14) {
        return j14 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j14;
    }

    /* renamed from: i1 */
    public static boolean m19262i1(InterfaceC24027x interfaceC24027x, boolean z14) {
        return interfaceC24027x == null || !interfaceC24027x.mo21007v() || interfaceC24027x.mo20974g0() == 1 || interfaceC24027x.mo20974g0() == 4 || (z14 && interfaceC24027x.mo20950T() != 0);
    }

    /* renamed from: j0 */
    public static int m19264j0(int i14) {
        if (i14 == 8) {
            return 3;
        }
        if (i14 == 16) {
            return 2;
        }
        if (i14 != 24) {
            return i14 != 32 ? 0 : 22;
        }
        return 21;
    }

    /* renamed from: j1 */
    public static void m19265j1(Throwable th4) throws Throwable {
        m19268k1(th4);
    }

    /* renamed from: k */
    public static int m19266k(int i14, int i15) {
        return ((i14 + i15) - 1) / i15;
    }

    /* renamed from: k0 */
    public static C4165a m19267k0(int i14, int i15, int i16) {
        return new C4165a.b().m18931i0("audio/raw").m18907K(i15).m18932j0(i16).m18925c0(i14).m18904H();
    }

    /* renamed from: l */
    public static long m19269l(long j14, long j15) {
        return ((j14 + j15) - 1) / j15;
    }

    /* renamed from: l0 */
    public static int m19270l0(int i14, int i15) {
        if (i14 != 2) {
            if (i14 == 3) {
                return i15;
            }
            if (i14 != 4) {
                if (i14 != 21) {
                    if (i14 != 22) {
                        if (i14 != 268435456) {
                            if (i14 != 1342177280) {
                                if (i14 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return i15 * 3;
            }
            return i15 * 4;
        }
        return i15 * 2;
    }

    /* renamed from: l1 */
    public static String[] m19271l1(String str, String str2) {
        return str.split(str2, -1);
    }

    /* renamed from: m */
    public static void m19272m(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: m0 */
    public static long m19273m0(long j14, float f14) {
        return f14 == 1.0f ? j14 : Math.round(j14 / f14);
    }

    /* renamed from: m1 */
    public static String[] m19274m1(String str, String str2) {
        return str.split(str2, 2);
    }

    /* renamed from: n */
    public static int m19275n(long j14, long j15) {
        if (j14 < j15) {
            return -1;
        }
        return j14 == j15 ? 0 : 1;
    }

    /* renamed from: n0 */
    public static List<String> m19276n0(int i14) {
        ArrayList arrayList = new ArrayList();
        if ((i14 & 1) != 0) {
            arrayList.add(CommunicationCenterScreenKt.MAIN_DESTINATION);
        }
        if ((i14 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i14 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i14 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i14 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i14 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i14 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i14 & 128) != 0) {
            arrayList.add(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        }
        if ((i14 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i14 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i14 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i14 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i14 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i14 & Segment.SIZE) != 0) {
            arrayList.add("easy-read");
        }
        if ((i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            arrayList.add("trick-play");
        }
        return arrayList;
    }

    /* renamed from: n1 */
    public static String[] m19277n1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m19271l1(str.trim(), "(\\s*,\\s*)");
    }

    /* renamed from: o */
    public static float m19278o(float f14, float f15, float f16) {
        return Math.max(f15, Math.min(f14, f16));
    }

    /* renamed from: o0 */
    public static List<String> m19279o0(int i14) {
        ArrayList arrayList = new ArrayList();
        if ((i14 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i14 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i14 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    /* renamed from: o1 */
    public static long m19280o1(long j14, long j15, long j16) {
        long j17 = j14 - j15;
        return ((j14 ^ j17) & (j15 ^ j14)) < 0 ? j16 : j17;
    }

    /* renamed from: p */
    public static int m19281p(int i14, int i15, int i16) {
        return Math.max(i15, Math.min(i14, i16));
    }

    /* renamed from: p0 */
    public static int m19282p0(int i14) {
        if (i14 == 13) {
            return 1;
        }
        switch (i14) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* renamed from: p1 */
    public static boolean m19283p1(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* renamed from: q */
    public static long m19284q(long j14, long j15, long j16) {
        return Math.max(j15, Math.min(j14, j16));
    }

    /* renamed from: q0 */
    public static String m19285q0(StringBuilder sb4, Formatter formatter, long j14) {
        if (j14 == -9223372036854775807L) {
            j14 = 0;
        }
        String str = j14 < 0 ? FlightsConstants.MINUS_OPERATOR : "";
        long jAbs = (Math.abs(j14) + 500) / 1000;
        long j15 = jAbs % 60;
        long j16 = (jAbs / 60) % 60;
        long j17 = jAbs / 3600;
        sb4.setLength(0);
        return j17 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(j15)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j16), Long.valueOf(j15)).toString();
    }

    /* renamed from: q1 */
    public static byte[] m19286q1(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i14 = inputStream.read(bArr);
            if (i14 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i14);
        }
    }

    /* renamed from: r */
    public static <T> boolean m19287r(SparseArray<T> sparseArray, int i14) {
        return sparseArray.indexOfKey(i14) >= 0;
    }

    /* renamed from: r0 */
    public static String[] m19288r0() {
        String[] strArrM19291s0 = m19291s0();
        for (int i14 = 0; i14 < strArrM19291s0.length; i14++) {
            strArrM19291s0[i14] = m19223T0(strArrM19291s0[i14]);
        }
        return strArrM19291s0;
    }

    /* renamed from: r1 */
    public static float m19289r1(byte[] bArr) {
        C4176a.m19070a(bArr.length == 4);
        return Float.intBitsToFloat((bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8));
    }

    /* renamed from: s */
    public static boolean m19290s(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (m19242c(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s0 */
    public static String[] m19291s0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f23020a >= 24 ? m19294t0(configuration) : new String[]{m19249e0(configuration.locale)};
    }

    /* renamed from: s1 */
    public static String m19292s1(byte[] bArr) {
        StringBuilder sb4 = new StringBuilder(bArr.length * 2);
        for (int i14 = 0; i14 < bArr.length; i14++) {
            sb4.append(Character.forDigit((bArr[i14] >> 4) & 15, 16));
            sb4.append(Character.forDigit(bArr[i14] & 15, 16));
        }
        return sb4.toString();
    }

    /* renamed from: t */
    public static <T> boolean m19293t(SparseArray<T> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (f23020a >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i14 = 0; i14 < size; i14++) {
            if (!Objects.equals(sparseArray.valueAt(i14), sparseArray2.get(sparseArray.keyAt(i14)))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: t0 */
    public static String[] m19294t0(Configuration configuration) {
        return m19271l1(configuration.getLocales().toLanguageTags(), ",");
    }

    /* renamed from: t1 */
    public static int m19295t1(byte[] bArr) {
        C4176a.m19070a(bArr.length == 4);
        return bArr[3] | (bArr[0] << 24) | (bArr[1] << 16) | (bArr[2] << 8);
    }

    /* renamed from: u */
    public static <T> int m19296u(SparseArray<T> sparseArray) {
        if (f23020a >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i14 = 0; i14 < sparseArray.size(); i14++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i14)) * 31) + Objects.hashCode(sparseArray.valueAt(i14));
        }
        return iKeyAt;
    }

    /* renamed from: u0 */
    public static String m19297u0(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e14) {
            C4203p.m19338d("Util", "Failed to read system property " + str, e14);
            return null;
        }
    }

    /* renamed from: u1 */
    public static long m19298u1(int i14, int i15) {
        return m19301v1(i15) | (m19301v1(i14) << 32);
    }

    /* renamed from: v */
    public static int m19299v(byte[] bArr, int i14, int i15, int i16) {
        while (i14 < i15) {
            int iM194994b = C62658h.m194994b(bArr[i14]);
            i16 = m19302w(iM194994b & 15, m19302w(iM194994b >> 4, i16));
            i14++;
        }
        return i16;
    }

    /* renamed from: v0 */
    public static String m19300v0(int i14) {
        switch (i14) {
            case -2:
                return DevicePublicKeyStringDef.NONE;
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return TextNodeElement.JSON_PROPERTY_TEXT;
            case 4:
                return ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG;
            case 5:
                return Key.METADATA;
            case 6:
                return "camera motion";
            default:
                if (i14 < 10000) {
                    return "?";
                }
                return "custom (" + i14 + ")";
        }
    }

    /* renamed from: v1 */
    public static long m19301v1(int i14) {
        return i14 & 4294967295L;
    }

    /* renamed from: w */
    public static int m19302w(int i14, int i15) {
        int i16 = (i14 ^ ((i15 >> 12) & SuggestionResultType.REGION)) & SuggestionResultType.REGION;
        return (f23035p[i16] ^ ((i15 << 4) & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    }

    /* renamed from: w0 */
    public static byte[] m19303w0(String str) {
        return str.getBytes(C52597e.f210590c);
    }

    /* renamed from: w1 */
    public static String m19304w1(String str) {
        int length = str.length();
        int iEnd = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            if (str.charAt(i15) == '%') {
                i14++;
            }
        }
        if (i14 == 0) {
            return str;
        }
        int i16 = length - (i14 * 2);
        StringBuilder sb4 = new StringBuilder(i16);
        Matcher matcher = f23029j.matcher(str);
        while (i14 > 0 && matcher.find()) {
            char c14 = (char) Integer.parseInt((String) C4176a.m19074e(matcher.group(1)), 16);
            sb4.append((CharSequence) str, iEnd, matcher.start());
            sb4.append(c14);
            iEnd = matcher.end();
            i14--;
        }
        if (iEnd < length) {
            sb4.append((CharSequence) str, iEnd, length);
        }
        if (sb4.length() != i16) {
            return null;
        }
        return sb4.toString();
    }

    /* renamed from: x */
    public static int m19305x(byte[] bArr, int i14, int i15, int i16) {
        while (i14 < i15) {
            i16 = f23034o[((i16 >>> 24) ^ (bArr[i14] & SuggestionResultType.REGION)) & SuggestionResultType.REGION] ^ (i16 << 8);
            i14++;
        }
        return i16;
    }

    /* renamed from: x0 */
    public static boolean m19306x0(InterfaceC24027x interfaceC24027x) {
        if (interfaceC24027x == null || !interfaceC24027x.mo70634s(1)) {
            return false;
        }
        interfaceC24027x.mo70624c();
        return true;
    }

    /* renamed from: x1 */
    public static long m19307x1(long j14) {
        return (j14 == -9223372036854775807L || j14 == Long.MIN_VALUE) ? j14 : j14 / 1000;
    }

    /* renamed from: y */
    public static int m19308y(byte[] bArr, int i14, int i15, int i16) {
        while (i14 < i15) {
            i16 = f23036q[i16 ^ (bArr[i14] & SuggestionResultType.REGION)];
            i14++;
        }
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002e A[RETURN] */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m19309y0(p200e5.InterfaceC24027x r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r4.mo20974g0()
            r2 = 1
            if (r1 != r2) goto L17
            r3 = 2
            boolean r3 = r4.mo70634s(r3)
            if (r3 == 0) goto L17
            r4.mo20963b()
        L15:
            r0 = r2
            goto L24
        L17:
            r3 = 4
            if (r1 != r3) goto L24
            boolean r1 = r4.mo70634s(r3)
            if (r1 == 0) goto L24
            r4.mo70619M()
            goto L15
        L24:
            boolean r1 = r4.mo70634s(r2)
            if (r1 == 0) goto L2e
            r4.mo70627f()
            return r2
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.util.C4197k0.m19309y0(e5.x):boolean");
    }

    /* renamed from: y1 */
    public static void m19310y1(Parcel parcel, boolean z14) {
        parcel.writeInt(z14 ? 1 : 0);
    }

    /* renamed from: z */
    public static Handler m19311z(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* renamed from: z0 */
    public static boolean m19312z0(InterfaceC24027x interfaceC24027x, boolean z14) {
        return m19262i1(interfaceC24027x, z14) ? m19309y0(interfaceC24027x) : m19306x0(interfaceC24027x);
    }

    /* renamed from: i */
    public static <T> T m19260i(T t14) {
        return t14;
    }

    /* renamed from: j */
    public static <T> T[] m19263j(T[] tArr) {
        return tArr;
    }

    /* renamed from: k1 */
    public static <T extends Throwable> void m19268k1(Throwable th4) throws Throwable {
        throw th4;
    }
}
