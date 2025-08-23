package gm3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.s */
/* loaded from: classes10.dex */
public final class ServiceConnectionC30386s implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ C30387t f113656d;

    public /* synthetic */ ServiceConnectionC30386s(C30387t c30387t, C30385r c30385r) {
        this.f113656d = c30387t;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f113656d.f113659b.m90740d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        C30387t c30387t = this.f113656d;
        c30387t.m90757c().post(new C30383p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f113656d.f113659b.m90740d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        C30387t c30387t = this.f113656d;
        c30387t.m90757c().post(new C30384q(this));
    }
}
