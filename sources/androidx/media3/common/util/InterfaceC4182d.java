package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;

/* compiled from: Clock.java */
/* renamed from: androidx.media3.common.util.d */
/* loaded from: classes.dex */
public interface InterfaceC4182d {

    /* renamed from: a */
    public static final InterfaceC4182d f22979a = new C4179b0();

    /* renamed from: a */
    void mo19088a();

    /* renamed from: b */
    InterfaceC4198l mo19089b(Looper looper, Handler.Callback callback);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();

    long uptimeMillis();
}
