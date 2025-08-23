package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzamk {
    private static volatile zzawu zza;
    private static volatile zzawu zzb;
    private static volatile zzawu zzc;
    private static volatile zzawu zzd;
    private static volatile zzawu zze;

    private zzamk() {
    }

    public static zzawu zza() {
        zzawu zzawuVarZzf;
        zzawu zzawuVar = zza;
        if (zzawuVar != null) {
            return zzawuVar;
        }
        synchronized (zzamk.class) {
            try {
                zzawuVarZzf = zza;
                if (zzawuVarZzf == null) {
                    zzawr zzawrVarZzg = zzawu.zzg(null, null);
                    zzawrVarZzg.zzc(zzawt.UNARY);
                    zzawrVarZzg.zzd(zzawu.zzf("google.maps.places.v1.Places", "SearchNearby"));
                    zzawrVarZzg.zze(true);
                    zzawrVarZzg.zza(zzbno.zza(zzanh.zzc()));
                    zzawrVarZzg.zzb(zzbno.zza(zzanj.zzd()));
                    zzawuVarZzf = zzawrVarZzg.zzf();
                    zza = zzawuVarZzf;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzawuVarZzf;
    }

    public static zzawu zzb() {
        zzawu zzawuVarZzf;
        zzawu zzawuVar = zzb;
        if (zzawuVar != null) {
            return zzawuVar;
        }
        synchronized (zzamk.class) {
            try {
                zzawuVarZzf = zzb;
                if (zzawuVarZzf == null) {
                    zzawr zzawrVarZzg = zzawu.zzg(null, null);
                    zzawrVarZzg.zzc(zzawt.UNARY);
                    zzawrVarZzg.zzd(zzawu.zzf("google.maps.places.v1.Places", "SearchText"));
                    zzawrVarZzg.zze(true);
                    zzawrVarZzg.zza(zzbno.zza(zzant.zzc()));
                    zzawrVarZzg.zzb(zzbno.zza(zzanv.zzd()));
                    zzawuVarZzf = zzawrVarZzg.zzf();
                    zzb = zzawuVarZzf;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzawuVarZzf;
    }

    public static zzawu zzc() {
        zzawu zzawuVarZzf;
        zzawu zzawuVar = zzc;
        if (zzawuVar != null) {
            return zzawuVar;
        }
        synchronized (zzamk.class) {
            try {
                zzawuVarZzf = zzc;
                if (zzawuVarZzf == null) {
                    zzawr zzawrVarZzg = zzawu.zzg(null, null);
                    zzawrVarZzg.zzc(zzawt.UNARY);
                    zzawrVarZzg.zzd(zzawu.zzf("google.maps.places.v1.Places", "GetPhotoMedia"));
                    zzawrVarZzg.zze(true);
                    zzawrVarZzg.zza(zzbno.zza(zzakr.zzc()));
                    zzawrVarZzg.zzb(zzbno.zza(zzakz.zzc()));
                    zzawuVarZzf = zzawrVarZzg.zzf();
                    zzc = zzawuVarZzf;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzawuVarZzf;
    }

    public static zzawu zzd() {
        zzawu zzawuVarZzf;
        zzawu zzawuVar = zzd;
        if (zzawuVar != null) {
            return zzawuVar;
        }
        synchronized (zzamk.class) {
            try {
                zzawuVarZzf = zzd;
                if (zzawuVarZzf == null) {
                    zzawr zzawrVarZzg = zzawu.zzg(null, null);
                    zzawrVarZzg.zzc(zzawt.UNARY);
                    zzawrVarZzg.zzd(zzawu.zzf("google.maps.places.v1.Places", "GetPlace"));
                    zzawrVarZzg.zze(true);
                    zzawrVarZzg.zza(zzbno.zza(zzakt.zzc()));
                    zzawrVarZzg.zzb(zzbno.zza(zzamh.zzaT()));
                    zzawuVarZzf = zzawrVarZzg.zzf();
                    zzd = zzawuVarZzf;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzawuVarZzf;
    }

    public static zzawu zze() {
        zzawu zzawuVarZzf;
        zzawu zzawuVar = zze;
        if (zzawuVar != null) {
            return zzawuVar;
        }
        synchronized (zzamk.class) {
            try {
                zzawuVarZzf = zze;
                if (zzawuVarZzf == null) {
                    zzawr zzawrVarZzg = zzawu.zzg(null, null);
                    zzawrVarZzg.zzc(zzawt.UNARY);
                    zzawrVarZzg.zzd(zzawu.zzf("google.maps.places.v1.Places", "AutocompletePlaces"));
                    zzawrVarZzg.zze(true);
                    zzawrVarZzg.zza(zzbno.zza(zzaix.zzc()));
                    zzawrVarZzg.zzb(zzbno.zza(zzajl.zzc()));
                    zzawuVarZzf = zzawrVarZzg.zzf();
                    zze = zzawuVarZzf;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzawuVarZzf;
    }

    public static zzamj zzf(zzath zzathVar) {
        return (zzamj) zzbnp.zzb(new zzami(), zzathVar, zzatg.zza);
    }
}
