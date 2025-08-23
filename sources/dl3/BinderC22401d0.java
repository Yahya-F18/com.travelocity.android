package dl3;

import android.os.Bundle;
import cl3.InterfaceC8380d;
import com.google.android.gms.internal.engage.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.d0 */
/* loaded from: classes10.dex */
public final class BinderC22401d0 extends InterfaceC8380d.a {

    /* renamed from: e */
    public final TaskCompletionSource f77442e;

    /* renamed from: f */
    public final /* synthetic */ C22404f f77443f;

    public /* synthetic */ BinderC22401d0(C22404f c22404f, TaskCompletionSource taskCompletionSource, C22407g0 c22407g0) {
        this.f77443f = c22404f;
        this.f77442e = taskCompletionSource;
    }

    @Override // cl3.InterfaceC8380d
    /* renamed from: D */
    public final void mo34266D(Bundle bundle) {
        zzo zzoVar = this.f77443f.f77456e;
        if (zzoVar != null) {
            zzoVar.zzu(this.f77442e);
        }
        this.f77442e.trySetResult(bundle);
    }
}
