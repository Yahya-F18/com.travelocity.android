package p336j5;

import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import com.expedia.flights.shared.FlightsConstants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: HttpUtil.java */
/* renamed from: j5.j */
/* loaded from: classes.dex */
public final class C36141j {

    /* renamed from: a */
    public static final Pattern f138686a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* renamed from: b */
    public static final Pattern f138687b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* renamed from: a */
    public static String m108203a(long j14, long j15) {
        if (j14 == 0 && j15 == -1) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("bytes=");
        sb4.append(j14);
        sb4.append(FlightsConstants.MINUS_OPERATOR);
        if (j15 != -1) {
            sb4.append((j14 + j15) - 1);
        }
        return sb4.toString();
    }

    /* renamed from: b */
    public static long m108204b(String str, String str2) throws NumberFormatException {
        long j14;
        if (TextUtils.isEmpty(str)) {
            j14 = -1;
        } else {
            try {
                j14 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                C4203p.m19337c("HttpUtil", "Unexpected Content-Length [" + str + "]");
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j14;
        }
        Matcher matcher = f138686a.matcher(str2);
        if (!matcher.matches()) {
            return j14;
        }
        try {
            long j15 = (Long.parseLong((String) C4176a.m19074e(matcher.group(2))) - Long.parseLong((String) C4176a.m19074e(matcher.group(1)))) + 1;
            if (j14 < 0) {
                return j15;
            }
            if (j14 == j15) {
                return j14;
            }
            C4203p.m19342h("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j14, j15);
        } catch (NumberFormatException unused2) {
            C4203p.m19337c("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j14;
        }
    }

    /* renamed from: c */
    public static long m108205c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f138687b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) C4176a.m19074e(matcher.group(1)));
        }
        return -1L;
    }
}
