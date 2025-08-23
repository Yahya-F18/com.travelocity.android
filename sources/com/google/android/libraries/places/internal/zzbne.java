package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbne {
    private final zzbne[] zza;
    private final int zzb;
    private final int zzc;

    public zzbne() {
        this.zza = new zzbne[256];
        this.zzb = 0;
        this.zzc = 0;
    }

    public final /* synthetic */ zzbne[] zza() {
        return this.zza;
    }

    public final /* synthetic */ int zzb() {
        return this.zzb;
    }

    public final /* synthetic */ int zzc() {
        return this.zzc;
    }

    public zzbne(int i14, int i15) {
        this.zza = null;
        this.zzb = i14;
        int i16 = i15 & 7;
        this.zzc = i16 == 0 ? 8 : i16;
    }
}
