package op3;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: PreJava9DateFormatProvider.java */
/* renamed from: op3.j */
/* loaded from: classes10.dex */
public class C58193j {
    /* renamed from: a */
    public static String m182068a(int i14) {
        if (i14 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i14 == 1) {
            return "MMMM d, yyyy";
        }
        if (i14 == 2) {
            return "MMM d, yyyy";
        }
        if (i14 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i14);
    }

    /* renamed from: b */
    public static String m182069b(int i14) {
        if (i14 == 0 || i14 == 1) {
            return "h:mm:ss a z";
        }
        if (i14 == 2) {
            return "h:mm:ss a";
        }
        if (i14 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i14);
    }

    /* renamed from: c */
    public static DateFormat m182070c(int i14, int i15) {
        return new SimpleDateFormat(m182068a(i14) + " " + m182069b(i15), Locale.US);
    }
}
