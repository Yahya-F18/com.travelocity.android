package ur3;

import android.app.Application;
import android.app.Service;
import nr3.C55922a;
import sr3.InterfaceC69642d;
import xr3.C83895d;
import xr3.InterfaceC83893b;

/* compiled from: ServiceComponentManager.java */
/* renamed from: ur3.i */
/* loaded from: classes11.dex */
public final class C76322i implements InterfaceC83893b<Object> {

    /* renamed from: d */
    public final Service f309555d;

    /* renamed from: e */
    public Object f309556e;

    /* compiled from: ServiceComponentManager.java */
    /* renamed from: ur3.i$a */
    public interface a {
        InterfaceC69642d serviceComponentBuilder();
    }

    public C76322i(Service service) {
        this.f309555d = service;
    }

    /* renamed from: a */
    private Object m239074a() {
        Application application = this.f309555d.getApplication();
        C83895d.m264097d(application instanceof InterfaceC83893b, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        return ((a) C55922a.m174487a(application, a.class)).serviceComponentBuilder().service(this.f309555d).build();
    }

    @Override // xr3.InterfaceC83893b
    public Object generatedComponent() {
        if (this.f309556e == null) {
            this.f309556e = m239074a();
        }
        return this.f309556e;
    }
}
