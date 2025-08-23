package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzkz extends zzlf {
    private String zza;
    private AbstractC55507l0 zzb;
    private Place zzc;
    private AutocompletePrediction zzd;
    private Status zze;
    private int zzf;

    @Override // com.google.android.libraries.places.internal.zzlf
    public final zzlf zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzlf
    public final zzlf zzb(List list) {
        this.zzb = list == null ? null : AbstractC55507l0.m172900u(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzlf
    public final zzlf zzc(Place place) {
        this.zzc = place;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzlf
    public final zzlf zzd(AutocompletePrediction autocompletePrediction) {
        this.zzd = autocompletePrediction;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzlf
    public final zzlf zze(Status status) {
        this.zze = status;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzlf
    public final zzlg zzf() {
        int i14 = this.zzf;
        if (i14 != 0) {
            return new zzla(i14, this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
        }
        throw new IllegalStateException("Missing required properties: type");
    }

    public final zzlf zzg(int i14) {
        this.zzf = i14;
        return this;
    }
}
