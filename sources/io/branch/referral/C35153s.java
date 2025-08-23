package io.branch.referral;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import io.branch.referral.C35130g;

/* compiled from: BranchUtil.java */
/* renamed from: io.branch.referral.s */
/* loaded from: classes11.dex */
public class C35153s {

    /* renamed from: a */
    public static boolean f133878a = false;

    /* renamed from: b */
    public static Boolean f133879b;

    /* renamed from: a */
    public static boolean m105218a(Context context) {
        if (!f133878a && f133879b == null) {
            C35130g c35130gM105034e = C35130g.m105034e(context);
            if (c35130gM105034e.m105043j(C35130g.a.useTestInstance)) {
                Boolean boolM105041h = c35130gM105034e.m105041h();
                f133878a = boolM105041h != null ? boolM105041h.booleanValue() : false;
            } else {
                f133878a = m105223f(context);
            }
            f133879b = Boolean.valueOf(f133878a);
        }
        return f133878a;
    }

    /* renamed from: b */
    public static boolean m105219b(Context context) {
        C35130g c35130gM105034e = C35130g.m105034e(context);
        if (c35130gM105034e.m105042i()) {
            return Boolean.TRUE.equals(c35130gM105034e.m105037c());
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m105220c(Context context) {
        C35130g c35130gM105034e = C35130g.m105034e(context);
        if (c35130gM105034e.m105042i()) {
            return Boolean.TRUE.equals(c35130gM105034e.m105038d());
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m105221d() {
        return f133878a;
    }

    /* renamed from: e */
    public static String m105222e(Context context) {
        C35130g c35130gM105034e = C35130g.m105034e(context);
        String strM105036b = c35130gM105034e.m105042i() ? c35130gM105034e.m105036b() : null;
        if (strM105036b != null) {
            return strM105036b;
        }
        String str = m105221d() ? "io.branch.sdk.BranchKey.test" : "io.branch.sdk.BranchKey";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null && (strM105036b = bundle.getString(str)) == null && m105221d()) {
                strM105036b = applicationInfo.metaData.getString("io.branch.sdk.BranchKey");
            }
        } catch (PackageManager.NameNotFoundException e14) {
            C35134i.m105067a(e14.getMessage());
        }
        if (strM105036b != null) {
            return strM105036b;
        }
        Resources resources = context.getResources();
        return resources.getString(resources.getIdentifier(str, "string", context.getPackageName()));
    }

    /* renamed from: f */
    public static boolean m105223f(Context context) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null && bundle.containsKey("io.branch.sdk.TestMode")) {
                return applicationInfo.metaData.getBoolean("io.branch.sdk.TestMode", false);
            }
            Resources resources = context.getResources();
            return Boolean.parseBoolean(resources.getString(resources.getIdentifier("io.branch.sdk.TestMode", "string", context.getPackageName())));
        } catch (Exception unused) {
            return f133878a;
        }
    }

    /* renamed from: g */
    public static void m105224g(Context context) {
        C35122c.m104895t0(C35130g.m105034e(context).m105035a());
    }

    /* renamed from: h */
    public static void m105225h(boolean z14) {
        f133878a = z14;
    }
}
