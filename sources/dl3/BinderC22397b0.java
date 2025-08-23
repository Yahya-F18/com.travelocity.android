package dl3;

import android.os.Bundle;
import cl3.InterfaceC8378b;
import com.google.android.gms.internal.engage.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.b0 */
/* loaded from: classes10.dex */
public final class BinderC22397b0 extends InterfaceC8378b.a {

    /* renamed from: e */
    public final TaskCompletionSource f77434e;

    /* renamed from: f */
    public final /* synthetic */ C22404f f77435f;

    public /* synthetic */ BinderC22397b0(C22404f c22404f, TaskCompletionSource taskCompletionSource, C22407g0 c22407g0) {
        this.f77435f = c22404f;
        this.f77434e = taskCompletionSource;
    }

    @Override // cl3.InterfaceC8378b
    /* renamed from: h */
    public final void mo34264h(Bundle bundle) {
        zzo zzoVar = this.f77435f.f77456e;
        if (zzoVar != null) {
            zzoVar.zzu(this.f77434e);
        }
        this.f77434e.trySetResult(bundle);
    }
}
