package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazm implements zzazq {
    final /* synthetic */ zzazn zza;
    private final zzatk zzb;
    private zzaxs zzc;

    public zzazm(zzazn zzaznVar, zzatk zzatkVar) {
        this.zza = zzaznVar;
        this.zzb = (zzatk) C52609q.m165297r(zzatkVar, "observer");
    }

    @Override // com.google.android.libraries.places.internal.zzazq
    public final void zza(zzawq zzawqVar) {
        this.zza.zzj().execute(new zzazi(this, zzbom.zzb(), zzawqVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbkb
    public final void zzb(zzbka zzbkaVar) {
        this.zza.zzj().execute(new zzazj(this, zzbom.zzb(), zzbkaVar));
    }

    @Override // com.google.android.libraries.places.internal.zzazq
    public final void zzc(zzaxs zzaxsVar, zzazp zzazpVar, zzawq zzawqVar) {
        int i14 = zzbom.zza;
        zzauj zzaujVarZzg = this.zza.zzg();
        if (zzaxsVar.zzg() == zzaxp.CANCELLED && zzaujVarZzg != null && zzaujVarZzg.zzb()) {
            zzaxsVar = this.zza.zzm().zzc();
            zzawqVar = new zzawq();
        }
        this.zza.zzj().execute(new zzazk(this, zzbom.zzb(), zzaxsVar, zzawqVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbkb
    public final void zzd() {
        zzawt zzawtVarZza = this.zza.zzi().zza();
        if (zzawtVarZza == zzawt.UNARY || zzawtVarZza == zzawt.SERVER_STREAMING) {
            return;
        }
        this.zza.zzj().execute(new zzazl(this, zzbom.zzb()));
    }

    public final /* synthetic */ void zze(zzaxs zzaxsVar) {
        this.zzc = zzaxsVar;
        this.zza.zzo().zzl(zzaxsVar);
    }

    public final /* synthetic */ zzatk zzf() {
        return this.zzb;
    }

    public final /* synthetic */ zzaxs zzg() {
        return this.zzc;
    }
}
