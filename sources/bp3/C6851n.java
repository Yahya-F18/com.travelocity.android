package bp3;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import okhttp3.HttpUrl;
import uo3.C76121a;

/* compiled from: Utils.java */
/* renamed from: bp3.n */
/* loaded from: classes10.dex */
public class C6851n {

    /* renamed from: a */
    public static Boolean f35772a;

    /* renamed from: a */
    public static void m29494a(boolean z14, String str) {
        if (!z14) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static boolean m29495b(@NonNull Context context) {
        Boolean bool = f35772a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            f35772a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e14) {
            C76121a.m238306e().m238307a("No perf logcat meta data found " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static int m29496c(long j14) {
        if (j14 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j14 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j14;
    }

    /* renamed from: d */
    public static String m29497d(@NonNull String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        return httpUrl != null ? httpUrl.newBuilder().username("").password("").query(null).fragment(null).toString() : str;
    }

    /* renamed from: e */
    public static String m29498e(String str, int i14) {
        int iLastIndexOf;
        if (str.length() <= i14) {
            return str;
        }
        if (str.charAt(i14) == '/') {
            return str.substring(0, i14);
        }
        HttpUrl httpUrl = HttpUrl.parse(str);
        return httpUrl == null ? str.substring(0, i14) : (httpUrl.encodedPath().lastIndexOf(47) < 0 || (iLastIndexOf = str.lastIndexOf(47, i14 + (-1))) < 0) ? str.substring(0, i14) : str.substring(0, iLastIndexOf);
    }
}
