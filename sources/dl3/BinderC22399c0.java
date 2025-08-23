package dl3;

import android.os.Bundle;
import cl3.InterfaceC8379c;
import com.google.android.gms.internal.engage.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.c0 */
/* loaded from: classes10.dex */
public final class BinderC22399c0 extends InterfaceC8379c.a {

    /* renamed from: e */
    public final TaskCompletionSource f77438e;

    /* renamed from: f */
    public final /* synthetic */ C22404f f77439f;

    public /* synthetic */ BinderC22399c0(C22404f c22404f, TaskCompletionSource taskCompletionSource, C22407g0 c22407g0) {
        this.f77439f = c22404f;
        this.f77438e = taskCompletionSource;
    }

    @Override // cl3.InterfaceC8379c
    /* renamed from: x */
    public final void mo34265x(Bundle bundle) {
        zzo zzoVar = this.f77439f.f77456e;
        if (zzoVar != null) {
            zzoVar.zzu(this.f77438e);
        }
        this.f77438e.trySetResult(bundle);
    }
}
