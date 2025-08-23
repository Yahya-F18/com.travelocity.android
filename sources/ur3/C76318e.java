package ur3;

import android.content.ComponentCallbacks2;
import android.content.Context;
import rr3.C65912a;
import xr3.C83895d;
import xr3.InterfaceC83893b;

/* compiled from: BroadcastReceiverComponentManager.java */
/* renamed from: ur3.e */
/* loaded from: classes11.dex */
public final class C76318e {
    /* renamed from: a */
    public static Object m239065a(Context context) {
        ComponentCallbacks2 componentCallbacks2M206905a = C65912a.m206905a(context.getApplicationContext());
        C83895d.m264094a(componentCallbacks2M206905a instanceof InterfaceC83893b, "Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: %s", componentCallbacks2M206905a.getClass());
        return ((InterfaceC83893b) componentCallbacks2M206905a).generatedComponent();
    }
}
