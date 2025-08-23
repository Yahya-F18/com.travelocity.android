package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.stats.WakeLock;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;

/* compiled from: WakeLockHolder.java */
/* renamed from: com.google.firebase.messaging.c1 */
/* loaded from: classes10.dex */
public final class C19346c1 {

    /* renamed from: a */
    public static final long f63951a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b */
    public static final Object f63952b = new Object();

    /* renamed from: c */
    public static WakeLock f63953c;

    /* renamed from: b */
    public static void m53454b(Context context) {
        if (f63953c == null) {
            WakeLock wakeLock = new WakeLock(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f63953c = wakeLock;
            wakeLock.setReferenceCounted(true);
        }
    }

    /* renamed from: c */
    public static void m53455c(@NonNull Intent intent) {
        synchronized (f63952b) {
            try {
                if (f63953c != null && m53456d(intent)) {
                    m53458f(intent, false);
                    f63953c.release();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public static boolean m53456d(@NonNull Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    @SuppressLint({"TaskMainThread"})
    /* renamed from: e */
    public static void m53457e(Context context, ServiceConnectionC19361h1 serviceConnectionC19361h1, final Intent intent) {
        synchronized (f63952b) {
            try {
                m53454b(context);
                boolean zM53456d = m53456d(intent);
                m53458f(intent, true);
                if (!zM53456d) {
                    f63953c.acquire(f63951a);
                }
                serviceConnectionC19361h1.m53494d(intent).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.messaging.b1
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        C19346c1.m53455c(intent);
                    }
                });
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public static void m53458f(@NonNull Intent intent, boolean z14) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z14);
    }

    /* renamed from: g */
    public static ComponentName m53459g(@NonNull Context context, @NonNull Intent intent) {
        synchronized (f63952b) {
            try {
                m53454b(context);
                boolean zM53456d = m53456d(intent);
                m53458f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zM53456d) {
                    f63953c.acquire(f63951a);
                }
                return componentNameStartService;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
