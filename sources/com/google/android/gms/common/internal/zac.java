package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import com.google.android.gms.base.C18794R;
import com.google.android.gms.common.C18796R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;
import p308i3.C33547e;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes10.dex */
public final class zac {
    private static final C1739a1 zaa = new C1739a1();
    private static Locale zab;

    public static String zaa(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.packageManager(context).getApplicationLabel(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    @NonNull
    public static String zab(Context context, int i14) {
        Resources resources = context.getResources();
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? resources.getString(R.string.ok) : resources.getString(C18794R.string.common_google_play_services_enable_button) : resources.getString(C18794R.string.common_google_play_services_update_button) : resources.getString(C18794R.string.common_google_play_services_install_button);
    }

    @NonNull
    public static String zac(Context context, int i14) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strZaa = zaa(context);
        if (i14 == 1) {
            return resources.getString(C18794R.string.common_google_play_services_install_text, strZaa);
        }
        if (i14 == 2) {
            return DeviceProperties.isWearableWithoutPlayStore(context) ? resources.getString(C18794R.string.common_google_play_services_wear_update_text) : resources.getString(C18794R.string.common_google_play_services_update_text, strZaa);
        }
        if (i14 == 3) {
            return resources.getString(C18794R.string.common_google_play_services_enable_text, strZaa);
        }
        if (i14 == 5) {
            return zag(context, "common_google_play_services_invalid_account_text", strZaa);
        }
        if (i14 == 7) {
            return zag(context, "common_google_play_services_network_error_text", strZaa);
        }
        if (i14 == 9) {
            return resources.getString(C18794R.string.common_google_play_services_unsupported_text, strZaa);
        }
        if (i14 == 20) {
            return zag(context, "common_google_play_services_restricted_profile_text", strZaa);
        }
        switch (i14) {
            case 16:
                return zag(context, "common_google_play_services_api_unavailable_text", strZaa);
            case 17:
                return zag(context, "common_google_play_services_sign_in_failed_text", strZaa);
            case 18:
                return resources.getString(C18794R.string.common_google_play_services_updating_text, strZaa);
            default:
                return resources.getString(C18796R.string.common_google_play_services_unknown_issue, strZaa);
        }
    }

    @NonNull
    public static String zad(Context context, int i14) {
        return (i14 == 6 || i14 == 19) ? zag(context, "common_google_play_services_resolution_required_text", zaa(context)) : zac(context, i14);
    }

    @NonNull
    public static String zae(Context context, int i14) {
        String strZah = i14 == 6 ? zah(context, "common_google_play_services_resolution_required_title") : zaf(context, i14);
        return strZah == null ? context.getResources().getString(C18794R.string.common_google_play_services_notification_ticker) : strZah;
    }

    public static String zaf(Context context, int i14) {
        Resources resources = context.getResources();
        switch (i14) {
            case 1:
                return resources.getString(C18794R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(C18794R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(C18794R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return zah(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return zah(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i14);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return zah(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return zah(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static String zag(Context context, String str, String str2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strZah = zah(context, str);
        if (strZah == null) {
            strZah = resources.getString(C18796R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strZah, str2);
    }

    private static String zah(Context context, String str) {
        C1739a1 c1739a1 = zaa;
        synchronized (c1739a1) {
            try {
                Locale localeM99662c = C33547e.m99652a(context.getResources().getConfiguration()).m99662c(0);
                if (!localeM99662c.equals(zab)) {
                    c1739a1.clear();
                    zab = localeM99662c;
                }
                String str2 = (String) c1739a1.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
                if (remoteResource == null) {
                    return null;
                }
                int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = remoteResource.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    c1739a1.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
