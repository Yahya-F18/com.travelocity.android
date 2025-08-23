package com.google.android.libraries.places.internal;

import android.os.Parcelable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.ArrayList;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzle implements Parcelable {
    public static zzld zzo(AutocompleteActivityMode autocompleteActivityMode, List list, zzlc zzlcVar) {
        zzkv zzkvVar = new zzkv();
        zzkvVar.zzh(new ArrayList());
        zzkvVar.zzj(new ArrayList());
        zzkvVar.zza(autocompleteActivityMode);
        zzkvVar.zzb(list);
        zzkvVar.zzc(zzlcVar);
        zzkvVar.zzk(0);
        zzkvVar.zzl(0);
        return zzkvVar;
    }

    public abstract AutocompleteActivityMode zza();

    public abstract AbstractC55507l0 zzb();

    public abstract zzlc zzc();

    public abstract String zzd();

    public abstract String zze();

    public abstract LocationBias zzf();

    public abstract LocationRestriction zzg();

    public abstract AbstractC55507l0 zzh();

    @Deprecated
    public abstract TypeFilter zzi();

    public abstract AbstractC55507l0 zzj();

    public abstract int zzk();

    public abstract int zzl();

    public abstract String zzm();

    public abstract zzld zzn();
}
