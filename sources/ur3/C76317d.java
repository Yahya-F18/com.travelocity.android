package ur3;

import xr3.InterfaceC83893b;

/* compiled from: ApplicationComponentManager.java */
/* renamed from: ur3.d */
/* loaded from: classes11.dex */
public final class C76317d implements InterfaceC83893b<Object> {

    /* renamed from: d */
    public volatile Object f309546d;

    /* renamed from: e */
    public final Object f309547e = new Object();

    /* renamed from: f */
    public final InterfaceC76319f f309548f;

    public C76317d(InterfaceC76319f interfaceC76319f) {
        this.f309548f = interfaceC76319f;
    }

    @Override // xr3.InterfaceC83893b
    public Object generatedComponent() {
        if (this.f309546d == null) {
            synchronized (this.f309547e) {
                try {
                    if (this.f309546d == null) {
                        this.f309546d = this.f309548f.get();
                    }
                } finally {
                }
            }
        }
        return this.f309546d;
    }
}
