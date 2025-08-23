package dl3;

import android.os.Bundle;
import cl3.InterfaceC8381e;
import com.google.android.gms.internal.engage.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: dl3.e0 */
/* loaded from: classes10.dex */
public final class BinderC22403e0 extends InterfaceC8381e.a {

    /* renamed from: e */
    public final TaskCompletionSource f77446e;

    /* renamed from: f */
    public final /* synthetic */ C22404f f77447f;

    public /* synthetic */ BinderC22403e0(C22404f c22404f, TaskCompletionSource taskCompletionSource, C22407g0 c22407g0) {
        this.f77447f = c22404f;
        this.f77446e = taskCompletionSource;
    }

    @Override // cl3.InterfaceC8381e
    /* renamed from: v */
    public final void mo34267v(Bundle bundle) {
        zzo zzoVar = this.f77447f.f77456e;
        if (zzoVar != null) {
            zzoVar.zzu(this.f77446e);
        }
        this.f77446e.trySetResult(bundle);
    }
}
