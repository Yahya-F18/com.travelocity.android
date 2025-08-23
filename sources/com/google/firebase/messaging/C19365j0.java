package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import java.util.List;

/* compiled from: Metadata.java */
/* renamed from: com.google.firebase.messaging.j0 */
/* loaded from: classes10.dex */
public class C19365j0 {

    /* renamed from: a */
    public final Context f63993a;

    /* renamed from: b */
    public String f63994b;

    /* renamed from: c */
    public String f63995c;

    /* renamed from: d */
    public int f63996d;

    /* renamed from: e */
    public int f63997e = 0;

    public C19365j0(Context context) {
        this.f63993a = context;
    }

    /* renamed from: c */
    public static String m53532c(FirebaseApp firebaseApp) {
        String strM53352d = firebaseApp.m53258o().m53352d();
        if (strM53352d != null) {
            return strM53352d;
        }
        String strM53351c = firebaseApp.m53258o().m53351c();
        if (!strM53351c.startsWith("1:")) {
            return strM53351c;
        }
        String[] strArrSplit = strM53351c.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* renamed from: a */
    public synchronized String m53533a() {
        try {
            if (this.f63994b == null) {
                m53539h();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f63994b;
    }

    /* renamed from: b */
    public synchronized String m53534b() {
        try {
            if (this.f63995c == null) {
                m53539h();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f63995c;
    }

    /* renamed from: d */
    public synchronized int m53535d() {
        PackageInfo packageInfoM53537f;
        try {
            if (this.f63996d == 0 && (packageInfoM53537f = m53537f("com.google.android.gms")) != null) {
                this.f63996d = packageInfoM53537f.versionCode;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f63996d;
    }

    /* renamed from: e */
    public synchronized int m53536e() {
        int i14 = this.f63997e;
        if (i14 != 0) {
            return i14;
        }
        PackageManager packageManager = this.f63993a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f63997e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f63997e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (PlatformVersion.isAtLeastO()) {
            this.f63997e = 2;
        } else {
            this.f63997e = 1;
        }
        return this.f63997e;
    }

    /* renamed from: f */
    public final PackageInfo m53537f(String str) {
        try {
            return this.f63993a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e14) {
            Log.w("FirebaseMessaging", "Failed to find package " + e14);
            return null;
        }
    }

    /* renamed from: g */
    public boolean m53538g() {
        return m53536e() != 0;
    }

    /* renamed from: h */
    public final synchronized void m53539h() {
        PackageInfo packageInfoM53537f = m53537f(this.f63993a.getPackageName());
        if (packageInfoM53537f != null) {
            this.f63994b = Integer.toString(packageInfoM53537f.versionCode);
            this.f63995c = packageInfoM53537f.versionName;
        }
    }
}
