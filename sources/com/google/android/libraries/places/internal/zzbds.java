package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbds extends zzbco {
    private final zzbac zza;
    private final zzaze zzb;

    public /* synthetic */ zzbds(zzbac zzbacVar, zzaze zzazeVar, byte[] bArr) {
        this.zza = zzbacVar;
        this.zzb = zzazeVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbco
    public final zzbac zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbco, com.google.android.libraries.places.internal.zzazr
    public final zzazo zzb(zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzats[] zzatsVarArr) {
        return new zzbdr(this, this.zza.zzb(zzawuVar, zzawqVar, zzatgVar, zzatsVarArr));
    }

    public final /* synthetic */ zzaze zzg() {
        return this.zzb;
    }
}
