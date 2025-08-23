package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.profileinstaller.C4647c;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p039b8.InterfaceC6142a;

/* loaded from: classes12.dex */
public class ProfileInstallerInitializer implements InterfaceC6142a<C4643b> {

    /* renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    public static class C4642a {
        /* renamed from: a */
        public static Handler m22121a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* renamed from: androidx.profileinstaller.ProfileInstallerInitializer$b */
    public static class C4643b {
    }

    /* renamed from: f */
    public static void m22118f(@NonNull final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: s7.h
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                C4647c.m22146h(context);
            }
        });
    }

    @Override // p039b8.InterfaceC6142a
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C4643b create(@NonNull Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: s7.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j14) {
                this.f271951d.m22120e(applicationContext);
            }
        });
        return new C4643b();
    }

    @Override // p039b8.InterfaceC6142a
    @NonNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }

    /* renamed from: e */
    public void m22120e(@NonNull final Context context) {
        C4642a.m22121a(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: s7.g
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m22118f(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }
}
