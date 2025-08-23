package com.google.android.gms.internal.p829authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: classes10.dex */
final class zzx extends zzd {
    final /* synthetic */ TaskCompletionSource zza;

    public zzx(zzz zzzVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p829authapiphone.zze
    public final void zzb(Status status, int i14) {
        TaskUtil.setResultOrApiException(status, Integer.valueOf(i14), this.zza);
    }
}
