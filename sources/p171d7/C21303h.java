package p171d7;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttParserUtil.java */
/* renamed from: d7.h */
/* loaded from: classes12.dex */
public final class C21303h {

    /* renamed from: a */
    public static final Pattern f73465a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static Matcher m62608a(C4212y c4212y) {
        String strM19422s;
        while (true) {
            String strM19422s2 = c4212y.m19422s();
            if (strM19422s2 == null) {
                return null;
            }
            if (f73465a.matcher(strM19422s2).matches()) {
                do {
                    strM19422s = c4212y.m19422s();
                    if (strM19422s != null) {
                    }
                } while (!strM19422s.isEmpty());
            } else {
                Matcher matcher = C21300e.f73439a.matcher(strM19422s2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean m62609b(C4212y c4212y) {
        String strM19422s = c4212y.m19422s();
        return strM19422s != null && strM19422s.startsWith("WEBVTT");
    }

    /* renamed from: c */
    public static float m62610c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: d */
    public static long m62611d(String str) throws NumberFormatException {
        String[] strArrM19274m1 = C4197k0.m19274m1(str, "\\.");
        long j14 = 0;
        for (String str2 : C4197k0.m19271l1(strArrM19274m1[0], ":")) {
            j14 = (j14 * 60) + Long.parseLong(str2);
        }
        long j15 = j14 * 1000;
        if (strArrM19274m1.length == 2) {
            j15 += Long.parseLong(strArrM19274m1[1]);
        }
        return j15 * 1000;
    }

    /* renamed from: e */
    public static void m62612e(C4212y c4212y) throws ParserException {
        int iM19409f = c4212y.m19409f();
        if (m62609b(c4212y)) {
            return;
        }
        c4212y.m19401U(iM19409f);
        throw ParserException.m18851a("Expected WEBVTT. Got " + c4212y.m19422s(), null);
    }
}
