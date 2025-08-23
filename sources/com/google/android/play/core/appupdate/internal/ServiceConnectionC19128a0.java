package com.google.android.play.core.appupdate.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.a0 */
/* loaded from: classes10.dex */
public final class ServiceConnectionC19128a0 implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ C19130b0 f63248d;

    public /* synthetic */ ServiceConnectionC19128a0(C19130b0 c19130b0, C19155z c19155z) {
        this.f63248d = c19130b0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f63248d.f63251b.m52183d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        C19130b0 c19130b0 = this.f63248d;
        c19130b0.m52158c().post(new C19153x(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f63248d.f63251b.m52183d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        C19130b0 c19130b0 = this.f63248d;
        c19130b0.m52158c().post(new C19154y(this));
    }
}
