package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbeu implements zzbgd {
    final /* synthetic */ zzbfs zza;

    public /* synthetic */ zzbeu(zzbfs zzbfsVar, byte[] bArr) {
        this.zza = zzbfsVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zzc(boolean z14) {
        zzbfs zzbfsVar = this.zza;
        zzbfsVar.zzf.zza(zzbfsVar.zzK(), z14);
        if (z14) {
            this.zza.zze();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zzd(zzaxs zzaxsVar) {
        C52609q.m165303x(this.zza.zzM().get(), "Channel must have been shut down");
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zze() {
        C52609q.m165303x(this.zza.zzM().get(), "Channel must have been shut down");
        this.zza.zzQ(true);
        this.zza.zzj(false);
        this.zza.zzi();
        this.zza.zzq();
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final void zzb() {
    }

    @Override // com.google.android.libraries.places.internal.zzbgd
    public final zzatc zza(zzatc zzatcVar) {
        return zzatcVar;
    }
}
