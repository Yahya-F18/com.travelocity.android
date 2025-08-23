package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes10.dex */
final class zze extends ResultReceiver {

    /* renamed from: d */
    public final /* synthetic */ TaskCompletionSource f63326d;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i14, Bundle bundle) {
        if (i14 == 1) {
            this.f63326d.trySetResult(-1);
            return;
        }
        TaskCompletionSource taskCompletionSource = this.f63326d;
        if (i14 != 2) {
            taskCompletionSource.trySetResult(1);
        } else {
            taskCompletionSource.trySetResult(0);
        }
    }
}
