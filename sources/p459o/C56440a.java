package p459o;

import android.os.Build;
import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: AuthenticatorUtils.java */
/* renamed from: o.a */
/* loaded from: classes.dex */
public class C56440a {
    /* renamed from: a */
    public static boolean m175778a(int i14) {
        return (i14 & 32768) != 0;
    }

    /* renamed from: b */
    public static boolean m175779b(int i14) {
        if (i14 != 15 && i14 != 255) {
            return i14 != 32768 ? i14 != 32783 ? i14 == 33023 || i14 == 0 : Build.VERSION.SDK_INT > 29 : Build.VERSION.SDK_INT >= 30;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m175780c(int i14) {
        return (i14 & SuggestionResultType.REGION) == 255;
    }
}
