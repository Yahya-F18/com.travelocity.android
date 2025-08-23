package gm3;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.p */
/* loaded from: classes10.dex */
public final class C30383p extends AbstractRunnableC30377j {

    /* renamed from: e */
    public final /* synthetic */ IBinder f113653e;

    /* renamed from: f */
    public final /* synthetic */ ServiceConnectionC30386s f113654f;

    public C30383p(ServiceConnectionC30386s serviceConnectionC30386s, IBinder iBinder) {
        this.f113654f = serviceConnectionC30386s;
        this.f113653e = iBinder;
    }

    @Override // gm3.AbstractRunnableC30377j
    /* renamed from: a */
    public final void mo52214a() throws RemoteException {
        this.f113654f.f113656d.f113670m = AbstractBinderC30372e.m90735T(this.f113653e);
        C30387t.m90755n(this.f113654f.f113656d);
        this.f113654f.f113656d.f113664g = false;
        Iterator it = this.f113654f.f113656d.f113661d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f113654f.f113656d.f113661d.clear();
    }
}
