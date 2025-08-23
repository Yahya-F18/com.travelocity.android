package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbld extends zzayj {
    private static final zzbov zzb = new zzbov();
    private final zzawu zzc;
    private final String zzd;
    private final zzbjy zze;
    private final String zzf;
    private final zzblc zzg;
    private final zzblb zzh;
    private final zzatc zzi;
    private final boolean zzj;

    public zzbld(zzawu zzawuVar, zzawq zzawqVar, zzbks zzbksVar, zzbll zzbllVar, zzblz zzblzVar, Object obj, int i14, int i15, String str, String str2, zzbjy zzbjyVar, zzbki zzbkiVar, zzatg zzatgVar, boolean z14) {
        super(new zzblu(), zzbjyVar, zzbkiVar, zzawqVar, zzatgVar, false);
        this.zzh = new zzblb(this);
        this.zzj = false;
        this.zze = (zzbjy) C52609q.m165297r(zzbjyVar, "statsTraceCtx");
        this.zzc = zzawuVar;
        this.zzf = str;
        this.zzd = str2;
        this.zzi = zzbllVar.zzf();
        this.zzg = new zzblc(this, i14, zzbjyVar, obj, zzbksVar, zzblzVar, zzbllVar, i15, zzawuVar.zzb(), zzatgVar);
    }

    public final /* synthetic */ zzawu zzE() {
        return this.zzc;
    }

    public final /* synthetic */ String zzF() {
        return this.zzd;
    }

    public final /* synthetic */ zzbjy zzG() {
        return this.zze;
    }

    public final /* synthetic */ String zzH() {
        return this.zzf;
    }

    public final /* synthetic */ zzblc zzI() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final zzatc zzam() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzayj
    public final /* synthetic */ zzayi zze() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzayj
    public final /* synthetic */ zzayg zzg() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzayj, com.google.android.libraries.places.internal.zzayn
    public final /* synthetic */ zzaym zzp() {
        return this.zzg;
    }

    public final zzblc zzx() {
        return this.zzg;
    }

    public final zzawt zzy() {
        return this.zzc.zza();
    }

    public final boolean zzz() {
        return false;
    }
}
