package com.google.android.libraries.places.internal;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.RectangularBounds;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzga {
    public static final zzasr zza(LatLng latLng) {
        zzasq zzasqVarZze = zzasr.zze();
        zzasqVarZze.zza(latLng.latitude);
        zzasqVarZze.zzb(latLng.longitude);
        return (zzasr) zzasqVarZze.zzx();
    }

    public static final zzajn zzb(CircularBounds circularBounds) {
        LatLng center = circularBounds.getCenter();
        zzajm zzajmVarZza = zzajn.zza();
        zzasq zzasqVarZze = zzasr.zze();
        zzasqVarZze.zza(center.latitude);
        zzasqVarZze.zzb(center.longitude);
        zzajmVarZza.zza(zzasqVarZze);
        zzajmVarZza.zzb(circularBounds.getRadius());
        return (zzajn) zzajmVarZza.zzx();
    }

    public static final zzahe zzc(RectangularBounds rectangularBounds) {
        LatLng southwest = rectangularBounds.getSouthwest();
        LatLng northeast = rectangularBounds.getNortheast();
        zzahd zzahdVarZzd = zzahe.zzd();
        zzasq zzasqVarZze = zzasr.zze();
        zzasqVarZze.zza(southwest.latitude);
        zzasqVarZze.zzb(southwest.longitude);
        zzahdVarZzd.zza((zzasr) zzasqVarZze.zzx());
        zzasq zzasqVarZze2 = zzasr.zze();
        zzasqVarZze2.zza(northeast.latitude);
        zzasqVarZze2.zzb(northeast.longitude);
        zzahdVarZzd.zzb((zzasr) zzasqVarZze2.zzx());
        return (zzahe) zzahdVarZzd.zzx();
    }
}
