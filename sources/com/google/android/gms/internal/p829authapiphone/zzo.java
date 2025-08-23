package com.google.android.gms.internal.p829authapiphone;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: classes10.dex */
public final class zzo extends zzf {
    final /* synthetic */ TaskCompletionSource zza;

    public zzo(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p829authapiphone.zzg
    public final void zzb(PendingIntent pendingIntent, Status status) {
        zzp.zzb.m49770i("InternalMissedCallRetrieverClient#onMissedCallRetrieverResult invoked with status: %s", status != null ? Integer.valueOf(status.getStatusCode()) : null);
        TaskUtil.setResultOrApiException(status, pendingIntent, this.zza);
    }
}
