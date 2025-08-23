package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.ServiceConnectionC19361h1;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: WithinAppServiceConnection.java */
/* renamed from: com.google.firebase.messaging.h1 */
/* loaded from: classes10.dex */
public class ServiceConnectionC19361h1 implements ServiceConnection {

    /* renamed from: d */
    public final Context f63980d;

    /* renamed from: e */
    public final Intent f63981e;

    /* renamed from: f */
    public final ScheduledExecutorService f63982f;

    /* renamed from: g */
    public final Queue<a> f63983g;

    /* renamed from: h */
    public BinderC19352e1 f63984h;

    /* renamed from: i */
    public boolean f63985i;

    /* compiled from: WithinAppServiceConnection.java */
    /* renamed from: com.google.firebase.messaging.h1$a */
    public static class a {

        /* renamed from: a */
        public final Intent f63986a;

        /* renamed from: b */
        public final TaskCompletionSource<Void> f63987b = new TaskCompletionSource<>();

        public a(Intent intent) {
            this.f63986a = intent;
        }

        /* renamed from: b */
        public static /* synthetic */ void m53497b(a aVar) {
            aVar.getClass();
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar.f63986a.getAction() + " finishing.");
            aVar.m53499d();
        }

        /* renamed from: c */
        public void m53498c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.f1
                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC19361h1.a.m53497b(this.f63971d);
                }
            }, 20L, TimeUnit.SECONDS);
            m53500e().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.g1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* renamed from: d */
        public void m53499d() {
            this.f63987b.trySetResult(null);
        }

        /* renamed from: e */
        public Task<Void> m53500e() {
            return this.f63987b.getTask();
        }
    }

    public ServiceConnectionC19361h1(Context context, String str) {
        this(context, str, m53491a());
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m53491a() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    /* renamed from: b */
    public final void m53492b() {
        while (!this.f63983g.isEmpty()) {
            this.f63983g.poll().m53499d();
        }
    }

    /* renamed from: c */
    public final synchronized void m53493c() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f63983g.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                BinderC19352e1 binderC19352e1 = this.f63984h;
                if (binderC19352e1 == null || !binderC19352e1.isBinderAlive()) {
                    m53495e();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f63984h.m53481b(this.f63983g.poll());
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: d */
    public synchronized Task<Void> m53494d(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.m53498c(this.f63982f);
            this.f63983g.add(aVar);
            m53493c();
        } catch (Throwable th4) {
            throw th4;
        }
        return aVar.m53500e();
    }

    /* renamed from: e */
    public final void m53495e() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("binder is dead. start connection? ");
            sb4.append(!this.f63985i);
            Log.d("FirebaseMessaging", sb4.toString());
        }
        if (this.f63985i) {
            return;
        }
        this.f63985i = true;
        try {
        } catch (SecurityException e14) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e14);
        }
        if (ConnectionTracker.getInstance().bindService(this.f63980d, this.f63981e, this, 65)) {
            return;
        }
        Log.e("FirebaseMessaging", "binding to the service failed");
        this.f63985i = false;
        m53492b();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f63985i = false;
            if (iBinder instanceof BinderC19352e1) {
                this.f63984h = (BinderC19352e1) iBinder;
                m53493c();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            m53492b();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        m53493c();
    }

    public ServiceConnectionC19361h1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f63983g = new ArrayDeque();
        this.f63985i = false;
        Context applicationContext = context.getApplicationContext();
        this.f63980d = applicationContext;
        this.f63981e = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f63982f = scheduledExecutorService;
    }
}
