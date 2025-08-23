package com.google.android.libraries.places.internal;

import com.android.volley.VolleyError;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import org.json.JSONObject;
import p376ka.C38989j;
import p376ka.C38990k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzej {
    private final C38989j zza;
    private final zziw zzb;

    public zzej(C38989j c38989j, zziw zziwVar) {
        this.zza = c38989j;
        this.zzb = zziwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzd(TaskCompletionSource taskCompletionSource, VolleyError volleyError) {
        try {
            taskCompletionSource.trySetException(zzeg.zza(volleyError));
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzb(Class cls, TaskCompletionSource taskCompletionSource, JSONObject jSONObject) {
        try {
            try {
                taskCompletionSource.trySetResult((zzev) this.zzb.zza(jSONObject.toString(), cls));
            } catch (Error | RuntimeException e14) {
                zzkp.zzb(e14);
                throw e14;
            }
        } catch (zzew e15) {
            taskCompletionSource.trySetException(new ApiException(new Status(8, e15.getMessage())));
        }
    }

    public final Task zza(zzeu zzeuVar, final Class cls) {
        String strZzd = zzeuVar.zzd();
        Map mapZzc = zzeuVar.zzc();
        CancellationToken cancellationTokenZzb = zzeuVar.zzb();
        final TaskCompletionSource taskCompletionSource = cancellationTokenZzb != null ? new TaskCompletionSource(cancellationTokenZzb) : new TaskCompletionSource();
        final zzei zzeiVar = new zzei(this, 0, strZzd, null, new C38990k.b() { // from class: com.google.android.libraries.places.internal.zzel
            @Override // p376ka.C38990k.b
            public final /* synthetic */ void onResponse(Object obj) {
                this.zza.zzb(cls, taskCompletionSource, (JSONObject) obj);
            }
        }, new C38990k.a() { // from class: com.google.android.libraries.places.internal.zzek
            @Override // p376ka.C38990k.a
            public final /* synthetic */ void onErrorResponse(VolleyError volleyError) {
                zzej.zzd(taskCompletionSource, volleyError);
            }
        }, mapZzc);
        if (cancellationTokenZzb != null) {
            cancellationTokenZzb.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzem
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    zzeiVar.cancel();
                }
            });
        }
        this.zza.m116477a(zzeiVar);
        return taskCompletionSource.getTask();
    }
}
