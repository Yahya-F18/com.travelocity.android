package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.media3.common.util.C4203p;

/* compiled from: WifiLockManager.java */
/* renamed from: androidx.media3.exoplayer.q2 */
/* loaded from: classes.dex */
public final class C4413q2 {

    /* renamed from: a */
    public final WifiManager f24377a;

    /* renamed from: b */
    public WifiManager.WifiLock f24378b;

    /* renamed from: c */
    public boolean f24379c;

    /* renamed from: d */
    public boolean f24380d;

    public C4413q2(Context context) {
        this.f24377a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    /* renamed from: a */
    public void m20864a(boolean z14) {
        if (z14 && this.f24378b == null) {
            WifiManager wifiManager = this.f24377a;
            if (wifiManager == null) {
                C4203p.m19342h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f24378b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f24379c = z14;
        m20866c();
    }

    /* renamed from: b */
    public void m20865b(boolean z14) {
        this.f24380d = z14;
        m20866c();
    }

    /* renamed from: c */
    public final void m20866c() {
        WifiManager.WifiLock wifiLock = this.f24378b;
        if (wifiLock == null) {
            return;
        }
        if (this.f24379c && this.f24380d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }
}
