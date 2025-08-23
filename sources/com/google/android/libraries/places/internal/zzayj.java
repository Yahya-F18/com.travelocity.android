package com.google.android.libraries.places.internal;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzayj extends zzayn implements zzazo, zzbgl {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = Logger.getLogger(zzayj.class.getName());
    private final zzbki zzc;
    private final zzbcr zzd;
    private final boolean zze;
    private zzawq zzf;
    private volatile boolean zzg;

    public zzayj(zzbkk zzbkkVar, zzbjy zzbjyVar, zzbki zzbkiVar, zzawq zzawqVar, zzatg zzatgVar, boolean z14) {
        C52609q.m165297r(zzawqVar, "headers");
        this.zzc = (zzbki) C52609q.m165297r(zzbkiVar, "transportTracer");
        this.zze = !Boolean.TRUE.equals(zzatgVar.zzi(zzbda.zzl));
        this.zzd = new zzbgm(this, zzbkkVar, zzbjyVar);
        this.zzf = zzawqVar;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zza(zzauj zzaujVar) {
        zzawq zzawqVar = this.zzf;
        zzawm zzawmVar = zzbda.zza;
        zzawqVar.zzd(zzawmVar);
        this.zzf.zzc(zzawmVar, Long.valueOf(Math.max(0L, zzaujVar.zzc(TimeUnit.NANOSECONDS))));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzb(int i14) {
        this.zzd.zzf(i14);
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzc(int i14) {
        zze().zzm(i14);
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzd(zzaum zzaumVar) {
        zze().zzi(zzaumVar);
    }

    public abstract zzayi zze();

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzf(zzazq zzazqVar) {
        zze().zza(zzazqVar);
        zzg().zza(this.zzf, null);
        this.zzf = null;
    }

    public abstract zzayg zzg();

    @Override // com.google.android.libraries.places.internal.zzayn
    public final zzbcr zzh() {
        return this.zzd;
    }

    public final boolean zzi() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzbgl
    public final void zzj(zzbkj zzbkjVar, boolean z14, boolean z15, int i14) {
        boolean z16 = true;
        if (zzbkjVar == null && !z14) {
            z16 = false;
        }
        C52609q.m165284e(z16, "null frame before EOS");
        zzg().zzb(zzbkjVar, z14, z15, i14);
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzk() {
        if (zze().zzc()) {
            return;
        }
        zze().zzj();
        zzh().zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzl(zzaxs zzaxsVar) {
        C52609q.m165284e(!zzaxsVar.zzj(), "Should not cancel with OK status");
        this.zzg = true;
        zzg().zzc(zzaxsVar);
    }

    @Override // com.google.android.libraries.places.internal.zzayn, com.google.android.libraries.places.internal.zzbjz
    public final boolean zzm() {
        return zzp().zzv() && !this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzn(zzbdg zzbdgVar) {
        zzbdgVar.zzb("remote_addr", zzam().zza(zzaus.zza));
    }

    public final zzbki zzo() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzayn
    public /* bridge */ /* synthetic */ zzaym zzp() {
        throw null;
    }
}
