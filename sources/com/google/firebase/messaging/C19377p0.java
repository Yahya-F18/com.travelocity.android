package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.OnSuccessListener;
import p594s3.ExecutorC67140i;

/* compiled from: ProxyNotificationPreferences.java */
/* renamed from: com.google.firebase.messaging.p0 */
/* loaded from: classes10.dex */
public final class C19377p0 {
    /* renamed from: b */
    public static SharedPreferences m53591b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* renamed from: c */
    public static boolean m53592c(Context context) {
        return m53591b(context).getBoolean("proxy_notification_initialized", false);
    }

    /* renamed from: d */
    public static boolean m53593d(SharedPreferences sharedPreferences, boolean z14) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z14;
    }

    /* renamed from: e */
    public static void m53594e(Context context, boolean z14) {
        SharedPreferences.Editor editorEdit = m53591b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z14);
        editorEdit.apply();
    }

    /* renamed from: f */
    public static void m53595f(final Context context, C19351e0 c19351e0, final boolean z14) {
        if (PlatformVersion.isAtLeastQ() && !m53593d(m53591b(context), z14)) {
            c19351e0.m53476k(z14).addOnSuccessListener(new ExecutorC67140i(), new OnSuccessListener() { // from class: com.google.firebase.messaging.o0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    C19377p0.m53596g(context, z14);
                }
            });
        }
    }

    /* renamed from: g */
    public static void m53596g(Context context, boolean z14) {
        SharedPreferences.Editor editorEdit = m53591b(context).edit();
        editorEdit.putBoolean("proxy_retention", z14);
        editorEdit.apply();
    }
}
