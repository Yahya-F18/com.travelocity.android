package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.VolleyError;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.Map;
import p376ka.C38987h;
import p376ka.C38989j;
import p376ka.C38990k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzep {
    private final C38989j zza;

    public zzep(C38989j c38989j) {
        this.zza = c38989j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zzd(TaskCompletionSource taskCompletionSource, VolleyError volleyError) {
        ApiException apiExceptionZza;
        try {
            C38987h c38987h = volleyError.f43764d;
            if (c38987h != null) {
                int i14 = c38987h.f151083a;
                apiExceptionZza = i14 != 400 ? i14 != 403 ? zzeg.zza(volleyError) : new ApiException(new Status(PlacesStatusCodes.REQUEST_DENIED, "The provided API key is invalid.")) : new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "The provided parameters are invalid (did you include a max width or height?)."));
            }
            taskCompletionSource.trySetException(apiExceptionZza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zze(zzig zzigVar, TaskCompletionSource taskCompletionSource, Bitmap bitmap) {
        try {
            zzigVar.zzb(bitmap);
            taskCompletionSource.trySetResult(zzigVar.zza());
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public final Task zzb(zzeu zzeuVar, final zzig zzigVar) {
        String strZzd = zzeuVar.zzd();
        Map mapZzc = zzeuVar.zzc();
        CancellationToken cancellationTokenZzb = zzeuVar.zzb();
        final TaskCompletionSource taskCompletionSource = cancellationTokenZzb != null ? new TaskCompletionSource(cancellationTokenZzb) : new TaskCompletionSource();
        final zzeo zzeoVar = new zzeo(this, strZzd, new C38990k.b() { // from class: com.google.android.libraries.places.internal.zzer
            @Override // p376ka.C38990k.b
            public final /* synthetic */ void onResponse(Object obj) {
                zzep.zze(zzigVar, taskCompletionSource, (Bitmap) obj);
            }
        }, 0, 0, ImageView.ScaleType.CENTER, Bitmap.Config.ARGB_8888, new C38990k.a() { // from class: com.google.android.libraries.places.internal.zzeq
            @Override // p376ka.C38990k.a
            public final /* synthetic */ void onErrorResponse(VolleyError volleyError) {
                zzep.zzd(taskCompletionSource, volleyError);
            }
        }, mapZzc);
        if (cancellationTokenZzb != null) {
            cancellationTokenZzb.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzes
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    zzeoVar.cancel();
                }
            });
        }
        this.zza.m116477a(zzeoVar);
        return taskCompletionSource.getTask();
    }
}
