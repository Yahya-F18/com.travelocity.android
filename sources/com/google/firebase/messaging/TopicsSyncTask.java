package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes10.dex */
public class TopicsSyncTask implements Runnable {

    /* renamed from: i */
    public static final Object f63901i = new Object();

    /* renamed from: j */
    public static Boolean f63902j;

    /* renamed from: k */
    public static Boolean f63903k;

    /* renamed from: d */
    public final Context f63904d;

    /* renamed from: e */
    public final C19365j0 f63905e;

    /* renamed from: f */
    public final PowerManager.WakeLock f63906f;

    /* renamed from: g */
    public final C19340a1 f63907g;

    /* renamed from: h */
    public final long f63908h;

    public class ConnectivityChangeReceiver extends BroadcastReceiver {
        private TopicsSyncTask task;

        public ConnectivityChangeReceiver(TopicsSyncTask topicsSyncTask) {
            this.task = topicsSyncTask;
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                TopicsSyncTask topicsSyncTask = this.task;
                if (topicsSyncTask == null) {
                    return;
                }
                if (topicsSyncTask.m53410i()) {
                    if (TopicsSyncTask.m53409j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.task.f63907g.m53424k(this.task, 0L);
                    context.unregisterReceiver(this);
                    this.task = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }

        public void registerReceiver() {
            if (TopicsSyncTask.m53409j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            TopicsSyncTask.this.f63904d.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    public TopicsSyncTask(C19340a1 c19340a1, Context context, C19365j0 c19365j0, long j14) {
        this.f63907g = c19340a1;
        this.f63904d = context;
        this.f63908h = j14;
        this.f63905e = c19365j0;
        this.f63906f = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* renamed from: e */
    public static String m53405e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    /* renamed from: f */
    public static boolean m53406f(Context context) {
        boolean zBooleanValue;
        synchronized (f63901i) {
            try {
                Boolean bool = f63903k;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m53407g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f63903k = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: g */
    public static boolean m53407g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z14 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z14 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", m53405e(str));
        }
        return z14;
    }

    /* renamed from: h */
    public static boolean m53408h(Context context) {
        boolean zBooleanValue;
        synchronized (f63901i) {
            try {
                Boolean bool = f63902j;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m53407g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f63902j = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: j */
    public static boolean m53409j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m53410i() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.f63904d     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L12
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L22
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r2)
            return r0
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSyncTask.m53410i():boolean");
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (m53408h(this.f63904d)) {
            this.f63906f.acquire(C19347d.f63954a);
        }
        try {
            try {
                try {
                    this.f63907g.m53425l(true);
                    if (!this.f63905e.m53538g()) {
                        this.f63907g.m53425l(false);
                        if (m53408h(this.f63904d)) {
                            try {
                                this.f63906f.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (!m53406f(this.f63904d) || m53410i()) {
                        if (this.f63907g.m53428o()) {
                            this.f63907g.m53425l(false);
                        } else {
                            this.f63907g.m53429p(this.f63908h);
                        }
                        if (m53408h(this.f63904d)) {
                            this.f63906f.release();
                            return;
                        }
                        return;
                    }
                    new ConnectivityChangeReceiver(this).registerReceiver();
                    if (m53408h(this.f63904d)) {
                        try {
                            this.f63906f.release();
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                } catch (Throwable th4) {
                    if (m53408h(this.f63904d)) {
                        try {
                            this.f63906f.release();
                        } catch (RuntimeException unused3) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th4;
                }
            } catch (IOException e14) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e14.getMessage());
                this.f63907g.m53425l(false);
                if (m53408h(this.f63904d)) {
                    this.f63906f.release();
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
