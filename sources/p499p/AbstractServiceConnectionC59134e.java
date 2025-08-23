package p499p;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import p030b.InterfaceC5803b;

/* compiled from: CustomTabsServiceConnection.java */
/* renamed from: p.e */
/* loaded from: classes.dex */
public abstract class AbstractServiceConnectionC59134e implements ServiceConnection {

    /* renamed from: d */
    public Context f235141d;

    /* compiled from: CustomTabsServiceConnection.java */
    /* renamed from: p.e$a */
    public class a extends C59132c {
        public a(InterfaceC5803b interfaceC5803b, ComponentName componentName, Context context) {
            super(interfaceC5803b, componentName, context);
        }
    }

    /* renamed from: a */
    public abstract void mo49209a(@NonNull ComponentName componentName, @NonNull C59132c c59132c);

    /* renamed from: b */
    public void m185049b(@NonNull Context context) {
        this.f235141d = context;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        if (this.f235141d == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        mo49209a(componentName, new a(InterfaceC5803b.a.m26261S(iBinder), componentName, this.f235141d));
    }
}
