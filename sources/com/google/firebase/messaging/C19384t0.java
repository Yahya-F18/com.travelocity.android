package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: ServiceStarter.java */
@KeepForSdk
/* renamed from: com.google.firebase.messaging.t0 */
/* loaded from: classes10.dex */
public class C19384t0 {

    /* renamed from: e */
    public static C19384t0 f64021e;

    /* renamed from: a */
    public String f64022a = null;

    /* renamed from: b */
    public Boolean f64023b = null;

    /* renamed from: c */
    public Boolean f64024c = null;

    /* renamed from: d */
    public final Queue<Intent> f64025d = new ArrayDeque();

    /* renamed from: b */
    public static synchronized C19384t0 m53602b() {
        try {
            if (f64021e == null) {
                f64021e = new C19384t0();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f64021e;
    }

    /* renamed from: a */
    public final int m53603a(Context context, Intent intent) {
        ComponentName componentNameStartService;
        String strM53607f = m53607f(context, intent);
        if (strM53607f != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Restricting intent to a specific service: " + strM53607f);
            }
            intent.setClassName(context.getPackageName(), strM53607f);
        }
        try {
            if (m53606e(context)) {
                componentNameStartService = C19346c1.m53459g(context, intent);
            } else {
                componentNameStartService = context.startService(intent);
                Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
            }
            if (componentNameStartService != null) {
                return -1;
            }
            Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
            return 404;
        } catch (IllegalStateException e14) {
            Log.e("FirebaseMessaging", "Failed to start service while in background: " + e14);
            return Constants.LX_SET_SEARCH_PARAMS_RESULT_CODE;
        } catch (SecurityException e15) {
            Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e15);
            return Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE;
        }
    }

    /* renamed from: c */
    public Intent m53604c() {
        return this.f64025d.poll();
    }

    /* renamed from: d */
    public boolean m53605d(Context context) {
        if (this.f64024c == null) {
            this.f64024c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f64023b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f64024c.booleanValue();
    }

    /* renamed from: e */
    public boolean m53606e(Context context) {
        if (this.f64023b == null) {
            this.f64023b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f64023b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f64023b.booleanValue();
    }

    /* renamed from: f */
    public final synchronized String m53607f(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        try {
            String str2 = this.f64022a;
            if (str2 != null) {
                return str2;
            }
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(TypeaheadConstants.DOT_VALUE)) {
                        this.f64022a = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.f64022a = serviceInfo.name;
                    }
                    return this.f64022a;
                }
                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + AgentHeaderCreator.AGENT_DIVIDER + serviceInfo.name);
                return null;
            }
            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
            return null;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: g */
    public int m53608g(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Starting service");
        }
        this.f64025d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return m53603a(context, intent2);
    }
}
