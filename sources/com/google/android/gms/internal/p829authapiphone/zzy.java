package com.google.android.gms.internal.p829authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: classes10.dex */
final class zzy extends zzi {
    final /* synthetic */ TaskCompletionSource zza;

    public zzy(zzz zzzVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p829authapiphone.zzj
    public final void zzb(Status status, boolean z14) {
        TaskUtil.setResultOrApiException(status, Boolean.valueOf(z14), this.zza);
    }
}
