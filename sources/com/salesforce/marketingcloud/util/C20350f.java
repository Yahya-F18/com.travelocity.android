package com.salesforce.marketingcloud.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import p005a3.C0149a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.util.f */
/* loaded from: classes11.dex */
public final class C20350f {

    /* renamed from: a */
    private static String f69685a;

    /* renamed from: b */
    public static final String[] f69686b = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};

    private C20350f() {
    }

    @NonNull
    /* renamed from: a */
    public static String m59054a(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(f69685a)) {
            return f69685a;
        }
        f69685a = "";
        if (context == null) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            f69685a = String.format("%s : %s", packageInfo.versionName, Integer.valueOf(packageInfo.versionCode));
        } catch (PackageManager.NameNotFoundException e14) {
            C20144g.m57928b(C20354j.f69698c, e14, "Failed to get Application Version from the PackageManager.", new Object[0]);
        }
        return f69685a;
    }

    /* renamed from: b */
    public static boolean m59057b(Context context) {
        if (context == null) {
            return false;
        }
        for (String str : f69686b) {
            if (!m59055a(context, str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m59059c(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return m59055a(context, "android.permission.BLUETOOTH_SCAN") && m59055a(context, "android.permission.BLUETOOTH_CONNECT");
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m59055a(@NonNull Context context, @NonNull String str) {
        return C0149a.checkSelfPermission(context, str) == 0;
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: b */
    public static boolean m59058b(PackageManager packageManager, Intent intent) {
        return packageManager.queryIntentServices(intent, 65536).size() > 0;
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: a */
    public static boolean m59056a(PackageManager packageManager, Intent intent) {
        return packageManager.queryBroadcastReceivers(intent, 0).size() > 0;
    }
}
