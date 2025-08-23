package wk3;

import java.util.Iterator;
import java.util.concurrent.Executor;
import pk3.AbstractC60512p;
import xk3.InterfaceC83159d;
import yk3.InterfaceC85694a;

/* compiled from: WorkInitializer.java */
/* renamed from: wk3.v */
/* loaded from: classes10.dex */
public class C80018v {

    /* renamed from: a */
    public final Executor f330173a;

    /* renamed from: b */
    public final InterfaceC83159d f330174b;

    /* renamed from: c */
    public final InterfaceC80020x f330175c;

    /* renamed from: d */
    public final InterfaceC85694a f330176d;

    public C80018v(Executor executor, InterfaceC83159d interfaceC83159d, InterfaceC80020x interfaceC80020x, InterfaceC85694a interfaceC85694a) {
        this.f330173a = executor;
        this.f330174b = interfaceC83159d;
        this.f330175c = interfaceC80020x;
        this.f330176d = interfaceC85694a;
    }

    /* renamed from: a */
    public static /* synthetic */ Object m252382a(C80018v c80018v) {
        Iterator<AbstractC60512p> it = c80018v.f330174b.mo262447a0().iterator();
        while (it.hasNext()) {
            c80018v.f330175c.mo252351b(it.next(), 1);
        }
        return null;
    }

    /* renamed from: c */
    public void m252384c() {
        this.f330173a.execute(new Runnable() { // from class: wk3.t
            @Override // java.lang.Runnable
            public final void run() {
                C80018v c80018v = this.f330171d;
                c80018v.f330176d.mo262511d(new InterfaceC85694a.a() { // from class: wk3.u
                    @Override // yk3.InterfaceC85694a.a
                    public final Object execute() {
                        return C80018v.m252382a(c80018v);
                    }
                });
            }
        });
    }
}
