package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzarw extends zzaru {
    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* bridge */ /* synthetic */ void zza(Object obj, int i14, long j14) {
        ((zzarv) obj).zzk(i14 << 3, Long.valueOf(j14));
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* bridge */ /* synthetic */ void zzb(Object obj, int i14, int i15) {
        ((zzarv) obj).zzk((i14 << 3) | 5, Integer.valueOf(i15));
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* bridge */ /* synthetic */ void zzc(Object obj, int i14, long j14) {
        ((zzarv) obj).zzk((i14 << 3) | 1, Long.valueOf(j14));
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i14, zzaok zzaokVar) {
        ((zzarv) obj).zzk((i14 << 3) | 2, zzaokVar);
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i14, Object obj2) {
        ((zzarv) obj).zzk((i14 << 3) | 3, (zzarv) obj2);
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* synthetic */ Object zzf() {
        return zzarv.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* synthetic */ Object zzg(Object obj) {
        zzarv zzarvVar = (zzarv) obj;
        zzarvVar.zzd();
        return zzarvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* bridge */ /* synthetic */ Object zzh(Object obj) {
        zzapo zzapoVar = (zzapo) obj;
        zzarv zzarvVar = zzapoVar.zzc;
        if (zzarvVar != zzarv.zza()) {
            return zzarvVar;
        }
        zzarv zzarvVarZzb = zzarv.zzb();
        zzapoVar.zzc = zzarvVarZzb;
        return zzarvVarZzb;
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final /* synthetic */ void zzi(Object obj, Object obj2) {
        ((zzapo) obj).zzc = (zzarv) obj2;
    }

    @Override // com.google.android.libraries.places.internal.zzaru
    public final void zzj(Object obj) {
        ((zzapo) obj).zzc.zzd();
    }
}
