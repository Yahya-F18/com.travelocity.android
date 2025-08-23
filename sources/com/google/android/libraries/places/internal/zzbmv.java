package com.google.android.libraries.places.internal;

import okhttp3.internal.http2.Header;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbmv {
    public static final zzboz zza;
    public static final zzboz zzb;
    public static final zzboz zzc;
    public static final zzboz zzd;
    public static final zzboz zze;
    public final zzboz zzf;
    public final zzboz zzg;
    final int zzh;

    static {
        zzboz zzbozVar = zzboz.zza;
        zza = zzboy.zza(Header.RESPONSE_STATUS_UTF8);
        zzb = zzboy.zza(Header.TARGET_METHOD_UTF8);
        zzc = zzboy.zza(Header.TARGET_PATH_UTF8);
        zzd = zzboy.zza(Header.TARGET_SCHEME_UTF8);
        zze = zzboy.zza(Header.TARGET_AUTHORITY_UTF8);
        zzboy.zza(":host");
        zzboy.zza(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzbmv(String str, String str2) {
        this(zzboy.zza(str), zzboy.zza(str2));
        zzboz zzbozVar = zzboz.zza;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbmv) {
            zzbmv zzbmvVar = (zzbmv) obj;
            if (this.zzf.equals(zzbmvVar.zzf) && this.zzg.equals(zzbmvVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzf.hashCode() + 527) * 31) + this.zzg.hashCode();
    }

    public final String toString() {
        return String.format("%s: %s", this.zzf.zze(), this.zzg.zze());
    }

    public zzbmv(zzboz zzbozVar, zzboz zzbozVar2) {
        this.zzf = zzbozVar;
        this.zzg = zzbozVar2;
        this.zzh = zzbozVar.zzj() + 32 + zzbozVar2.zzj();
    }
}
