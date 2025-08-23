package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* compiled from: SystemClock.java */
/* renamed from: androidx.media3.common.util.b0 */
/* loaded from: classes.dex */
public class C4179b0 implements InterfaceC4182d {
    @Override // androidx.media3.common.util.InterfaceC4182d
    /* renamed from: b */
    public InterfaceC4198l mo19089b(Looper looper, Handler.Callback callback) {
        return new C4181c0(new Handler(looper, callback));
    }

    @Override // androidx.media3.common.util.InterfaceC4182d
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // androidx.media3.common.util.InterfaceC4182d
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // androidx.media3.common.util.InterfaceC4182d
    public long nanoTime() {
        return System.nanoTime();
    }

    @Override // androidx.media3.common.util.InterfaceC4182d
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }

    @Override // androidx.media3.common.util.InterfaceC4182d
    /* renamed from: a */
    public void mo19088a() {
    }
}
