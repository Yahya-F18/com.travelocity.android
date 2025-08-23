package p499p;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import p030b.InterfaceC5802a;
import p030b.InterfaceC5803b;

/* compiled from: CustomTabsSession.java */
/* renamed from: p.f */
/* loaded from: classes.dex */
public final class C59135f {

    /* renamed from: a */
    public final Object f235143a = new Object();

    /* renamed from: b */
    public final InterfaceC5803b f235144b;

    /* renamed from: c */
    public final InterfaceC5802a f235145c;

    /* renamed from: d */
    public final ComponentName f235146d;

    /* renamed from: e */
    public final PendingIntent f235147e;

    public C59135f(InterfaceC5803b interfaceC5803b, InterfaceC5802a interfaceC5802a, ComponentName componentName, PendingIntent pendingIntent) {
        this.f235144b = interfaceC5803b;
        this.f235145c = interfaceC5802a;
        this.f235146d = componentName;
        this.f235147e = pendingIntent;
    }

    /* renamed from: a */
    public final void m185050a(Bundle bundle) {
        PendingIntent pendingIntent = this.f235147e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    /* renamed from: b */
    public final Bundle m185051b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        m185050a(bundle2);
        return bundle2;
    }

    /* renamed from: c */
    public IBinder m185052c() {
        return this.f235145c.asBinder();
    }

    /* renamed from: d */
    public ComponentName m185053d() {
        return this.f235146d;
    }

    /* renamed from: e */
    public PendingIntent m185054e() {
        return this.f235147e;
    }

    /* renamed from: f */
    public boolean m185055f(Uri uri, Bundle bundle, List<Bundle> list) {
        try {
            return this.f235144b.mo26258J(this.f235145c, uri, m185051b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
