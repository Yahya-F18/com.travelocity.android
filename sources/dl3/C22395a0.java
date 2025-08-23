package dl3;

import android.os.RemoteException;
import cl3.InterfaceC8377a;
import com.google.android.engage.service.AppEngageException;
import com.google.android.gms.internal.engage.zze;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.a0 */
/* loaded from: classes10.dex */
public final class C22395a0 extends zze {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC22405f0 f77429d;

    /* renamed from: e */
    public final /* synthetic */ TaskCompletionSource f77430e;

    /* renamed from: f */
    public final /* synthetic */ C22404f f77431f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22395a0(C22404f c22404f, TaskCompletionSource taskCompletionSource, InterfaceC22405f0 interfaceC22405f0, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f77429d = interfaceC22405f0;
        this.f77430e = taskCompletionSource2;
        this.f77431f = c22404f;
    }

    @Override // com.google.android.gms.internal.engage.zze
    public final void zza() {
        try {
            InterfaceC8377a interfaceC8377a = (InterfaceC8377a) this.f77431f.f77456e.zze();
            if (interfaceC8377a != null) {
                this.f77429d.mo65555a(interfaceC8377a, this.f77430e);
            } else {
                this.f77430e.trySetException(new AppEngageException(2));
            }
        } catch (RemoteException unused) {
            this.f77430e.trySetException(new AppEngageException(3));
        }
    }
}
