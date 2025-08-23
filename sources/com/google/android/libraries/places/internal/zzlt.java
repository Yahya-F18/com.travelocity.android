package com.google.android.libraries.places.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzlt extends AbstractC4086d1 {
    private final zzll zza;
    private final zzly zzb;
    private final zzlz zzc;
    private Runnable zze;
    private final Handler zzd = new Handler(Looper.getMainLooper());
    private final C4103j0 zzf = new C4103j0();

    public /* synthetic */ zzlt(zzll zzllVar, zzly zzlyVar, zzlz zzlzVar, byte[] bArr) {
        this.zza = zzllVar;
        this.zzb = zzlyVar;
        this.zzc = zzlzVar;
    }

    private final void zzo(zzlg zzlgVar) {
        if (zzlgVar.equals(this.zzf.m18665f())) {
            return;
        }
        this.zzf.mo18675p(zzlgVar);
    }

    private static Status zzp(Exception exc) {
        return exc instanceof ApiException ? ((ApiException) exc).getStatus() : new Status(13, exc.getMessage());
    }

    private static boolean zzq(Status status) {
        return status.isCanceled() || status.getStatusCode() == 9012 || status.getStatusCode() == 9011;
    }

    @Override // androidx.view.AbstractC4086d1
    public final void onCleared() {
        try {
            this.zza.zzc();
            this.zzd.removeCallbacks(this.zze);
            this.zzb.zzr();
            this.zzc.zza(this.zzb);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public final AbstractC4088e0 zza() {
        return this.zzf;
    }

    public final void zzb(Bundle bundle) {
        if (bundle == null) {
            this.zzf.mo18675p(zzlg.zzg());
        }
    }

    public final void zzc(final String str, final int i14) {
        this.zzb.zzw(str);
        Runnable runnable = this.zze;
        if (runnable != null) {
            this.zzd.removeCallbacks(runnable);
        }
        if (str.isEmpty()) {
            this.zza.zzc();
            zzo(zzlg.zzh());
        } else {
            Runnable runnable2 = new Runnable() { // from class: com.google.android.libraries.places.internal.zzlw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzl(str, i14);
                }
            };
            this.zze = runnable2;
            this.zzd.postDelayed(runnable2, 100L);
            zzo(zzlg.zzi());
        }
    }

    public final void zzd(final AutocompletePrediction autocompletePrediction, int i14) {
        this.zzb.zzp(i14);
        Task taskZzb = this.zza.zzb(autocompletePrediction);
        if (!taskZzb.isComplete()) {
            zzo(zzlg.zzi());
        }
        taskZzb.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.libraries.places.internal.zzlv
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                this.zza.zzn(autocompletePrediction, task);
            }
        });
    }

    public final void zze() {
        this.zzb.zzy();
    }

    public final void zzf() {
        this.zzb.zzx();
        zzc("", 0);
    }

    public final void zzg(String str, int i14) {
        this.zza.zzc();
        zzc(str, i14);
        zzo(zzlg.zzj());
    }

    public final void zzh() {
        this.zzb.zzz();
    }

    public final void zzi() {
        this.zzb.zzA();
    }

    public final void zzj() {
        this.zzb.zzq();
        zzo(zzlg.zzp());
    }

    public final void zzk() {
        this.zza.zzd();
    }

    public final /* synthetic */ void zzl(final String str, int i14) {
        this.zza.zza(str, i14).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.libraries.places.internal.zzlu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                this.zza.zzm(str, task);
            }
        });
    }

    public final /* synthetic */ void zzm(String str, Task task) {
        if (task.isCanceled()) {
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            this.zzb.zzs();
            List<AutocompletePrediction> autocompletePredictions = ((FindAutocompletePredictionsResponse) task.getResult()).getAutocompletePredictions();
            if (autocompletePredictions.isEmpty()) {
                zzo(zzlg.zzl(str));
                return;
            } else {
                zzo(zzlg.zzk(autocompletePredictions));
                return;
            }
        }
        this.zzb.zzt();
        Status statusZzp = zzp(exception);
        if (zzq(statusZzp)) {
            zzo(zzlg.zzq(statusZzp));
        } else {
            zzo(zzlg.zzm(str, statusZzp));
        }
    }

    public final /* synthetic */ void zzn(AutocompletePrediction autocompletePrediction, Task task) {
        if (task.isCanceled()) {
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            this.zzb.zzu();
            zzo(zzlg.zzn(((FetchPlaceResponse) task.getResult()).getPlace()));
            return;
        }
        this.zzb.zzv();
        Status statusZzp = zzp(exception);
        if (zzq(statusZzp)) {
            zzo(zzlg.zzq(statusZzp));
        } else {
            zzo(zzlg.zzo(autocompletePrediction, statusZzp));
        }
    }
}
