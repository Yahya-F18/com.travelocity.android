package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.exoplayer.hls.playlist.C4362c;
import androidx.media3.exoplayer.upstream.C4463c;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;
import p200e5.C24011i;
import p505p5.AbstractC59482e;
import p597s6.C67942l;

/* loaded from: classes.dex */
public final class HlsPlaylistParser implements C4463c.a<AbstractC59482e> {

    /* renamed from: a */
    public final C4362c f24027a;

    /* renamed from: b */
    public final C4361b f24028b;

    /* renamed from: c */
    public static final Pattern f24003c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f24004d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f24005e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f24006f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f24007g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f24008h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i */
    public static final Pattern f24009i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j */
    public static final Pattern f24010j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f24011k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l */
    public static final Pattern f24012l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f24013m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n */
    public static final Pattern f24014n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o */
    public static final Pattern f24015o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f24016p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q */
    public static final Pattern f24017q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r */
    public static final Pattern f24018r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s */
    public static final Pattern f24019s = m20431c("CAN-SKIP-DATERANGES");

    /* renamed from: t */
    public static final Pattern f24020t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f24021u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v */
    public static final Pattern f24022v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f24023w = m20431c("CAN-BLOCK-RELOAD");

    /* renamed from: x */
    public static final Pattern f24024x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y */
    public static final Pattern f24025y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z */
    public static final Pattern f24026z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: A */
    public static final Pattern f23975A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f23976B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f23977C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f23978D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: E */
    public static final Pattern f23979E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: F */
    public static final Pattern f23980F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: G */
    public static final Pattern f23981G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f23982H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: I */
    public static final Pattern f23983I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f23984J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f23985K = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f23986L = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: M */
    public static final Pattern f23987M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: N */
    public static final Pattern f23988N = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: O */
    public static final Pattern f23989O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f23990P = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f23991Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f23992R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f23993S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: T */
    public static final Pattern f23994T = m20431c("AUTOSELECT");

    /* renamed from: U */
    public static final Pattern f23995U = m20431c(OneKeyLoyaltyFragment.DEFAULT);

    /* renamed from: V */
    public static final Pattern f23996V = m20431c("FORCED");

    /* renamed from: W */
    public static final Pattern f23997W = m20431c("INDEPENDENT");

    /* renamed from: X */
    public static final Pattern f23998X = m20431c("GAP");

    /* renamed from: Y */
    public static final Pattern f23999Y = m20431c("PRECISE");

    /* renamed from: Z */
    public static final Pattern f24000Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f24001a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: b0 */
    public static final Pattern f24002b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public static final class DeltaUpdateException extends IOException {
    }

    /* renamed from: androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$a */
    public static class C4356a {

        /* renamed from: a */
        public final BufferedReader f24029a;

        /* renamed from: b */
        public final Queue<String> f24030b;

        /* renamed from: c */
        public String f24031c;

        public C4356a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f24030b = queue;
            this.f24029a = bufferedReader;
        }

        /* renamed from: a */
        public boolean m20456a() throws IOException {
            String strTrim;
            if (this.f24031c != null) {
                return true;
            }
            if (!this.f24030b.isEmpty()) {
                this.f24031c = (String) C4176a.m19074e(this.f24030b.poll());
                return true;
            }
            do {
                String line = this.f24029a.readLine();
                this.f24031c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f24031c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        /* renamed from: b */
        public String m20457b() throws IOException {
            if (!m20456a()) {
                throw new NoSuchElementException();
            }
            String str = this.f24031c;
            this.f24031c = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(C4362c.f24104n, null);
    }

    /* renamed from: A */
    public static long m20427A(String str, Pattern pattern) throws ParserException {
        return new BigDecimal(m20453z(str, pattern, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
    }

    /* renamed from: B */
    public static String m20428B(String str, Map<String, String> map) {
        Matcher matcher = f24002b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: C */
    public static int m20429C(BufferedReader bufferedReader, boolean z14, int i14) throws IOException {
        while (i14 != -1 && Character.isWhitespace(i14) && (z14 || !C4197k0.m19205K0(i14))) {
            i14 = bufferedReader.read();
        }
        return i14;
    }

    /* renamed from: b */
    public static boolean m20430b(BufferedReader bufferedReader) throws IOException {
        int i14 = bufferedReader.read();
        if (i14 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i14 = bufferedReader.read();
        }
        int iM20429C = m20429C(bufferedReader, true, i14);
        for (int i15 = 0; i15 < 7; i15++) {
            if (iM20429C != "#EXTM3U".charAt(i15)) {
                return false;
            }
            iM20429C = bufferedReader.read();
        }
        return C4197k0.m19205K0(m20429C(bufferedReader, false, iM20429C));
    }

    /* renamed from: c */
    public static Pattern m20431c(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    /* renamed from: d */
    public static DrmInitData m20432d(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i14 = 0; i14 < schemeDataArr.length; i14++) {
            schemeDataArr2[i14] = schemeDataArr[i14].m18834a(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    /* renamed from: e */
    public static String m20433e(long j14, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j14);
    }

    /* renamed from: f */
    public static C4362c.b m20434f(ArrayList<C4362c.b> arrayList, String str) {
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            C4362c.b bVar = arrayList.get(i14);
            if (str.equals(bVar.f24122d)) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: g */
    public static C4362c.b m20435g(ArrayList<C4362c.b> arrayList, String str) {
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            C4362c.b bVar = arrayList.get(i14);
            if (str.equals(bVar.f24123e)) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: h */
    public static C4362c.b m20436h(ArrayList<C4362c.b> arrayList, String str) {
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            C4362c.b bVar = arrayList.get(i14);
            if (str.equals(bVar.f24121c)) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static double m20437j(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(m20453z(str, pattern, Collections.EMPTY_MAP));
    }

    /* renamed from: k */
    public static DrmInitData.SchemeData m20438k(String str, String str2, Map<String, String> map) throws ParserException {
        String strM20448u = m20448u(str, f23984J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strM20453z = m20453z(str, f23985K, map);
            return new DrmInitData.SchemeData(C24011i.f84494d, "video/mp4", Base64.decode(strM20453z.substring(strM20453z.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C24011i.f84494d, "hls", C4197k0.m19303w0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strM20448u)) {
            return null;
        }
        String strM20453z2 = m20453z(str, f23985K, map);
        byte[] bArrDecode = Base64.decode(strM20453z2.substring(strM20453z2.indexOf(44)), 0);
        UUID uuid = C24011i.f84495e;
        return new DrmInitData.SchemeData(uuid, "video/mp4", C67942l.m213344a(uuid, bArrDecode));
    }

    /* renamed from: l */
    public static String m20439l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* renamed from: m */
    public static int m20440m(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(m20453z(str, pattern, Collections.EMPTY_MAP));
    }

    /* renamed from: n */
    public static long m20441n(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(m20453z(str, pattern, Collections.EMPTY_MAP));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0322 A[PHI: r13
  0x0322: PHI (r13v7 java.lang.String) = (r13v5 java.lang.String), (r13v2 java.lang.String) binds: [B:118:0x0331, B:112:0x0315] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0647  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.exoplayer.hls.playlist.C4361b m20442o(androidx.media3.exoplayer.hls.playlist.C4362c r89, androidx.media3.exoplayer.hls.playlist.C4361b r90, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.C4356a r91, java.lang.String r92) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.m20442o(androidx.media3.exoplayer.hls.playlist.c, androidx.media3.exoplayer.hls.playlist.b, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$a, java.lang.String):androidx.media3.exoplayer.hls.playlist.b");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:99:0x032a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02fc  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.exoplayer.hls.playlist.C4362c m20443p(androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.C4356a r40, java.lang.String r41) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.m20443p(androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$a, java.lang.String):androidx.media3.exoplayer.hls.playlist.c");
    }

    /* renamed from: q */
    public static boolean m20444q(String str, Pattern pattern, boolean z14) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z14;
    }

    /* renamed from: r */
    public static double m20445r(String str, Pattern pattern, double d14) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) C4176a.m19074e(matcher.group(1))) : d14;
    }

    /* renamed from: s */
    public static int m20446s(String str, Pattern pattern, int i14) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) C4176a.m19074e(matcher.group(1))) : i14;
    }

    /* renamed from: t */
    public static long m20447t(String str, Pattern pattern, long j14) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) C4176a.m19074e(matcher.group(1))) : j14;
    }

    /* renamed from: u */
    public static String m20448u(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) C4176a.m19074e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m20428B(str2, map);
    }

    /* renamed from: v */
    public static String m20449v(String str, Pattern pattern, Map<String, String> map) {
        return m20448u(str, pattern, null, map);
    }

    /* renamed from: w */
    public static int m20450w(String str, Map<String, String> map) {
        String strM20449v = m20449v(str, f23992R, map);
        if (TextUtils.isEmpty(strM20449v)) {
            return 0;
        }
        String[] strArrM19271l1 = C4197k0.m19271l1(strM20449v, ",");
        int i14 = C4197k0.m19290s(strArrM19271l1, "public.accessibility.describes-video") ? 512 : 0;
        if (C4197k0.m19290s(strArrM19271l1, "public.accessibility.transcribes-spoken-dialog")) {
            i14 |= 4096;
        }
        if (C4197k0.m19290s(strArrM19271l1, "public.accessibility.describes-music-and-sound")) {
            i14 |= 1024;
        }
        return C4197k0.m19290s(strArrM19271l1, "public.easy-to-read") ? i14 | Segment.SIZE : i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: x */
    public static int m20451x(String str) {
        boolean zM20444q = m20444q(str, f23995U, false);
        ?? r04 = zM20444q;
        if (m20444q(str, f23996V, false)) {
            r04 = (zM20444q ? 1 : 0) | 2;
        }
        return m20444q(str, f23994T, false) ? r04 | 4 : r04;
    }

    /* renamed from: y */
    public static C4361b.f m20452y(String str) {
        double dM20445r = m20445r(str, f24018r, -9.223372036854776E18d);
        long j14 = dM20445r == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM20445r * 1000000.0d);
        boolean zM20444q = m20444q(str, f24019s, false);
        double dM20445r2 = m20445r(str, f24021u, -9.223372036854776E18d);
        long j15 = dM20445r2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM20445r2 * 1000000.0d);
        double dM20445r3 = m20445r(str, f24022v, -9.223372036854776E18d);
        return new C4361b.f(j14, zM20444q, j15, dM20445r3 != -9.223372036854776E18d ? (long) (dM20445r3 * 1000000.0d) : -9223372036854775807L, m20444q(str, f24023w, false));
    }

    /* renamed from: z */
    public static String m20453z(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String strM20449v = m20449v(str, pattern, map);
        if (strM20449v != null) {
            return strM20449v;
        }
        throw ParserException.m18853c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    @Override // androidx.media3.exoplayer.upstream.C4463c.a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC59482e mo20454a(Uri uri, InputStream inputStream) throws IOException {
        String strTrim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!m20430b(bufferedReader)) {
                throw ParserException.m18853c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    C4197k0.m19272m(bufferedReader);
                    throw ParserException.m18853c("Failed to parse the playlist, could not identify any tags.", null);
                }
                strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (!strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        if (strTrim.startsWith("#EXT-X-TARGETDURATION") || strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") || strTrim.startsWith("#EXTINF") || strTrim.startsWith("#EXT-X-KEY") || strTrim.startsWith("#EXT-X-BYTERANGE") || strTrim.equals("#EXT-X-DISCONTINUITY") || strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || strTrim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(strTrim);
                    } else {
                        arrayDeque.add(strTrim);
                        return m20443p(new C4356a(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(strTrim);
            return m20442o(this.f24027a, this.f24028b, new C4356a(arrayDeque, bufferedReader), uri.toString());
        } finally {
            C4197k0.m19272m(bufferedReader);
        }
    }

    public HlsPlaylistParser(C4362c c4362c, C4361b c4361b) {
        this.f24027a = c4362c;
        this.f24028b = c4361b;
    }
}
