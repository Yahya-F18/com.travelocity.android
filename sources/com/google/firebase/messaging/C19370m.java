package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p594s3.ExecutorC67140i;

/* compiled from: FcmBroadcastProcessor.java */
@KeepForSdk
/* renamed from: com.google.firebase.messaging.m */
/* loaded from: classes10.dex */
public class C19370m {

    /* renamed from: c */
    public static final Object f64000c = new Object();

    /* renamed from: d */
    public static ServiceConnectionC19361h1 f64001d;

    /* renamed from: a */
    public final Context f64002a;

    /* renamed from: b */
    public final Executor f64003b = new ExecutorC67140i();

    public C19370m(Context context) {
        this.f64002a = context;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m53568a(Context context, Intent intent, boolean z14, Task task) {
        return (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) ? m53572e(context, intent, z14).continueWith(new ExecutorC67140i(), new Continuation() { // from class: com.google.firebase.messaging.k
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return C19370m.m53571d(task2);
            }
        }) : task;
    }

    /* renamed from: c */
    public static /* synthetic */ Integer m53570c(Task task) {
        return -1;
    }

    /* renamed from: d */
    public static /* synthetic */ Integer m53571d(Task task) {
        return 403;
    }

    /* renamed from: e */
    public static Task<Integer> m53572e(Context context, Intent intent, boolean z14) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        ServiceConnectionC19361h1 serviceConnectionC19361h1M53573f = m53573f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z14) {
            return serviceConnectionC19361h1M53573f.m53494d(intent).continueWith(new ExecutorC67140i(), new Continuation() { // from class: com.google.firebase.messaging.l
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return C19370m.m53570c(task);
                }
            });
        }
        if (C19384t0.m53602b().m53606e(context)) {
            C19346c1.m53457e(context, serviceConnectionC19361h1M53573f, intent);
        } else {
            serviceConnectionC19361h1M53573f.m53494d(intent);
        }
        return Tasks.forResult(-1);
    }

    /* renamed from: f */
    public static ServiceConnectionC19361h1 m53573f(Context context, String str) {
        ServiceConnectionC19361h1 serviceConnectionC19361h1;
        synchronized (f64000c) {
            try {
                if (f64001d == null) {
                    f64001d = new ServiceConnectionC19361h1(context, str);
                }
                serviceConnectionC19361h1 = f64001d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return serviceConnectionC19361h1;
    }

    @KeepForSdk
    /* renamed from: g */
    public Task<Integer> m53574g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return m53575h(this.f64002a, intent);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: h */
    public Task<Integer> m53575h(final Context context, final Intent intent) {
        boolean z14 = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z15 = (intent.getFlags() & 268435456) != 0;
        return (!z14 || z15) ? Tasks.call(this.f64003b, new Callable() { // from class: com.google.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(C19384t0.m53602b().m53608g(context, intent));
            }
        }).continueWithTask(this.f64003b, new Continuation() { // from class: com.google.firebase.messaging.j
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return C19370m.m53568a(context, intent, z15, task);
            }
        }) : m53572e(context, intent, z15);
    }
}
