package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.C3743m;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.C19344c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: DisplayNotification.java */
/* renamed from: com.google.firebase.messaging.e */
/* loaded from: classes10.dex */
public class C19350e {

    /* renamed from: a */
    public final ExecutorService f63957a;

    /* renamed from: b */
    public final Context f63958b;

    /* renamed from: c */
    public final C19367k0 f63959c;

    public C19350e(Context context, C19367k0 c19367k0, ExecutorService executorService) {
        this.f63957a = executorService;
        this.f63958b = context;
        this.f63959c = c19367k0;
    }

    /* renamed from: a */
    public boolean m53461a() throws PackageManager.NameNotFoundException {
        if (this.f63959c.m53546a("gcm.n.noui")) {
            return true;
        }
        if (m53462b()) {
            return false;
        }
        C19357g0 c19357g0M53464d = m53464d();
        C19344c.a aVarM53440e = C19344c.m53440e(this.f63958b, this.f63959c);
        m53465e(aVarM53440e.f63947a, c19357g0M53464d);
        m53463c(aVarM53440e);
        return true;
    }

    /* renamed from: b */
    public final boolean m53462b() {
        if (((KeyguardManager) this.f63958b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!PlatformVersion.isAtLeastLollipop()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f63958b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m53463c(C19344c.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f63958b.getSystemService("notification")).notify(aVar.f63948b, aVar.f63949c, aVar.f63947a.m16316b());
    }

    /* renamed from: d */
    public final C19357g0 m53464d() {
        C19357g0 c19357g0M53484d = C19357g0.m53484d(this.f63959c.m53560p("gcm.n.image"));
        if (c19357g0M53484d != null) {
            c19357g0M53484d.m53488f(this.f63957a);
        }
        return c19357g0M53484d;
    }

    /* renamed from: e */
    public final void m53465e(C3743m.e eVar, C19357g0 c19357g0) {
        if (c19357g0 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Tasks.await(c19357g0.m53487e(), 5L, TimeUnit.SECONDS);
            eVar.m16330q(bitmap);
            eVar.m16310A(new C3743m.b().m16299i(bitmap).m16298h(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            c19357g0.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e14) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e14.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            c19357g0.close();
        }
    }
}
