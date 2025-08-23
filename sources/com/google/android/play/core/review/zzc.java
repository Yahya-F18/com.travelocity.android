package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes10.dex */
final class zzc extends ResultReceiver {

    /* renamed from: d */
    public final /* synthetic */ TaskCompletionSource f63344d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(C19176d c19176d, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f63344d = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i14, Bundle bundle) {
        this.f63344d.trySetResult(null);
    }
}
