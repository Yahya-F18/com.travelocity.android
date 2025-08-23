package com.google.android.libraries.places.internal;

import com.expedia.cars.utils.CarSearchUrlQueryParams;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbku {
    public static final zzbmv zza;
    public static final zzbmv zzb;
    public static final zzbmv zzc;
    public static final zzbmv zzd;
    public static final zzbmv zze;
    public static final zzbmv zzf;

    static {
        zzboz zzbozVar = zzbmv.zzd;
        zzboz zzbozVar2 = zzboz.zza;
        zza = new zzbmv(zzbozVar, zzboy.zza(CarSearchUrlQueryParams.SCHEME_HTTPS));
        zzb = new zzbmv(zzbozVar, zzboy.zza("http"));
        zzboz zzbozVar3 = zzbmv.zzb;
        zzc = new zzbmv(zzbozVar3, zzboy.zza("POST"));
        zzd = new zzbmv(zzbozVar3, zzboy.zza("GET"));
        zze = new zzbmv(zzbda.zzg.zzd(), "application/grpc");
        zzf = new zzbmv("te", "trailers");
    }
}
