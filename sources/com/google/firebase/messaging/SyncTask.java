package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class SyncTask implements Runnable {

    /* renamed from: d */
    public final long f63897d;

    /* renamed from: e */
    public final PowerManager.WakeLock f63898e;

    /* renamed from: f */
    public final FirebaseMessaging f63899f;

    /* renamed from: g */
    @SuppressLint({"ThreadPoolCreation"})
    public ExecutorService f63900g = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    public static class ConnectivityChangeReceiver extends BroadcastReceiver {
        private SyncTask task;

        public ConnectivityChangeReceiver(SyncTask syncTask) {
            this.task = syncTask;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SyncTask syncTask = this.task;
            if (syncTask != null && syncTask.m53399d()) {
                if (SyncTask.m53397c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.task.f63899f.m53380o(this.task, 0L);
                this.task.m53398b().unregisterReceiver(this);
                this.task = null;
            }
        }

        public void registerReceiver() {
            if (SyncTask.m53397c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.task.m53398b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    public SyncTask(FirebaseMessaging firebaseMessaging, long j14) {
        this.f63899f = firebaseMessaging;
        this.f63897d = j14;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) m53398b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f63898e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* renamed from: c */
    public static boolean m53397c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* renamed from: b */
    public Context m53398b() {
        return this.f63899f.m53381p();
    }

    /* renamed from: d */
    public boolean m53399d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) m53398b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: e */
    public boolean m53400e() throws IOException {
        try {
            if (this.f63899f.m53378m() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e14) {
            if (!C19351e0.m53468i(e14.getMessage())) {
                if (e14.getMessage() != null) {
                    throw e14;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e14.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (C19384t0.m53602b().m53606e(m53398b())) {
            this.f63898e.acquire();
        }
        try {
            try {
                this.f63899f.m53372B(true);
                if (!this.f63899f.m53371A()) {
                    this.f63899f.m53372B(false);
                    if (!C19384t0.m53602b().m53606e(m53398b())) {
                        return;
                    }
                } else if (!C19384t0.m53602b().m53605d(m53398b()) || m53399d()) {
                    if (m53400e()) {
                        this.f63899f.m53372B(false);
                    } else {
                        this.f63899f.m53376F(this.f63897d);
                    }
                    if (!C19384t0.m53602b().m53606e(m53398b())) {
                        return;
                    }
                } else {
                    new ConnectivityChangeReceiver(this).registerReceiver();
                    if (!C19384t0.m53602b().m53606e(m53398b())) {
                        return;
                    }
                }
                this.f63898e.release();
            } catch (IOException e14) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e14.getMessage() + ". Won't retry the operation.");
                this.f63899f.m53372B(false);
                if (C19384t0.m53602b().m53606e(m53398b())) {
                    this.f63898e.release();
                }
            }
        } catch (Throwable th4) {
            if (C19384t0.m53602b().m53606e(m53398b())) {
                this.f63898e.release();
            }
            throw th4;
        }
    }
}
