package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.media3.common.util.C4203p;

/* compiled from: WakeLockManager.java */
/* renamed from: androidx.media3.exoplayer.p2 */
/* loaded from: classes.dex */
public final class C4409p2 {

    /* renamed from: a */
    public final PowerManager f24372a;

    /* renamed from: b */
    public PowerManager.WakeLock f24373b;

    /* renamed from: c */
    public boolean f24374c;

    /* renamed from: d */
    public boolean f24375d;

    public C4409p2(Context context) {
        this.f24372a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* renamed from: a */
    public void m20861a(boolean z14) {
        if (z14 && this.f24373b == null) {
            PowerManager powerManager = this.f24372a;
            if (powerManager == null) {
                C4203p.m19342h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f24373b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f24374c = z14;
        m20863c();
    }

    /* renamed from: b */
    public void m20862b(boolean z14) {
        this.f24375d = z14;
        m20863c();
    }

    @SuppressLint({"WakelockTimeout"})
    /* renamed from: c */
    public final void m20863c() {
        PowerManager.WakeLock wakeLock = this.f24373b;
        if (wakeLock == null) {
            return;
        }
        if (this.f24374c && this.f24375d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }
}
