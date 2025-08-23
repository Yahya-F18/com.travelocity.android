package com.google.android.gms.auth;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
public final class CookieUtil {
    private CookieUtil() {
    }

    @NonNull
    public static String getCookieUrl(@NonNull String str, Boolean bool) {
        Preconditions.checkNotEmpty(str);
        return (true != zza(bool) ? "http" : CarSearchUrlQueryParams.SCHEME_HTTPS) + "://" + str;
    }

    @NonNull
    public static String getCookieValue(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Long l14) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb4 = new StringBuilder(str);
        sb4.append('=');
        if (!TextUtils.isEmpty(str2)) {
            sb4.append(str2);
        }
        if (zza(bool)) {
            sb4.append(";HttpOnly");
        }
        if (zza(bool2)) {
            sb4.append(";Secure");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb4.append(";Domain=");
            sb4.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb4.append(";Path=");
            sb4.append(str4);
        }
        if (l14 != null && l14.longValue() > 0) {
            sb4.append(";Max-Age=");
            sb4.append(l14);
        }
        if (!TextUtils.isEmpty(null)) {
            sb4.append(";Priority=null");
        }
        if (!TextUtils.isEmpty(null)) {
            sb4.append(";SameSite=null");
        }
        if (zza(null)) {
            sb4.append(";SameParty");
        }
        return sb4.toString();
    }

    private static boolean zza(Boolean bool) {
        return bool != null && bool.booleanValue();
    }
}
