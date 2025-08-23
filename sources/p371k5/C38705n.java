package p371k5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: SimpleCacheSpan.java */
/* renamed from: k5.n */
/* loaded from: classes.dex */
public final class C38705n extends C38696e {

    /* renamed from: j */
    public static final Pattern f149671j = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: k */
    public static final Pattern f149672k = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: l */
    public static final Pattern f149673l = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public C38705n(String str, long j14, long j15, long j16, File file) {
        super(str, j14, j15, j16, file);
    }

    /* renamed from: l */
    public static C38705n m115760l(File file, long j14, long j15, C38698g c38698g) {
        String strM115712k;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = m115765s(file, c38698g);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f149673l.matcher(name);
        if (!matcher.matches() || (strM115712k = c38698g.m115712k(Integer.parseInt((String) C4176a.m19074e(matcher.group(1))))) == null) {
            return null;
        }
        if (j14 == -1) {
            j14 = file2.length();
        }
        long j16 = j14;
        if (j16 == 0) {
            return null;
        }
        return new C38705n(strM115712k, Long.parseLong((String) C4176a.m19074e(matcher.group(2))), j16, j15 == -9223372036854775807L ? Long.parseLong((String) C4176a.m19074e(matcher.group(3))) : j15, file2);
    }

    /* renamed from: m */
    public static C38705n m115761m(File file, long j14, C38698g c38698g) {
        return m115760l(file, j14, -9223372036854775807L, c38698g);
    }

    /* renamed from: p */
    public static C38705n m115762p(String str, long j14, long j15) {
        return new C38705n(str, j14, j15, -9223372036854775807L, null);
    }

    /* renamed from: q */
    public static C38705n m115763q(String str, long j14) {
        return new C38705n(str, j14, -1L, -9223372036854775807L, null);
    }

    /* renamed from: r */
    public static File m115764r(File file, int i14, long j14, long j15) {
        return new File(file, i14 + TypeaheadConstants.DOT_VALUE + j14 + TypeaheadConstants.DOT_VALUE + j15 + ".v3.exo");
    }

    /* renamed from: s */
    public static File m115765s(File file, C38698g c38698g) {
        String strM19304w1;
        String name = file.getName();
        Matcher matcher = f149672k.matcher(name);
        if (matcher.matches()) {
            strM19304w1 = C4197k0.m19304w1((String) C4176a.m19074e(matcher.group(1)));
        } else {
            matcher = f149671j.matcher(name);
            strM19304w1 = matcher.matches() ? (String) C4176a.m19074e(matcher.group(1)) : null;
        }
        if (strM19304w1 == null) {
            return null;
        }
        File fileM115764r = m115764r((File) C4176a.m19078i(file.getParentFile()), c38698g.m115708f(strM19304w1), Long.parseLong((String) C4176a.m19074e(matcher.group(2))), Long.parseLong((String) C4176a.m19074e(matcher.group(3))));
        if (file.renameTo(fileM115764r)) {
            return fileM115764r;
        }
        return null;
    }

    /* renamed from: k */
    public C38705n m115766k(File file, long j14) {
        C4176a.m19076g(this.f149634g);
        return new C38705n(this.f149631d, this.f149632e, this.f149633f, j14, file);
    }
}
