package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbc {
    final zzavz zza;
    final zzaxs zzb;

    private zzbbc(zzavz zzavzVar, zzaxs zzaxsVar) {
        this.zza = zzavzVar;
        this.zzb = zzaxsVar;
    }

    public final zzbbc zza(zzavz zzavzVar) {
        return new zzbbc(zzavzVar, this.zzb);
    }

    public final zzbbc zzb(zzaxs zzaxsVar) {
        return new zzbbc(this.zza, zzaxsVar);
    }

    public /* synthetic */ zzbbc(zzavz zzavzVar, zzaxs zzaxsVar, byte[] bArr) {
        this(null, null);
    }
}
