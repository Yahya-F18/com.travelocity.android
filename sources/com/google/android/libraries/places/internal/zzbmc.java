package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbmc {
    private String[] zza;
    private String[] zzb;
    private boolean zzc;

    public zzbmc(boolean z14) {
    }

    public final zzbmc zza(zzbmb... zzbmbVarArr) {
        String[] strArr = new String[zzbmbVarArr.length];
        for (int i14 = 0; i14 < zzbmbVarArr.length; i14++) {
            strArr[i14] = zzbmbVarArr[i14].zzbb;
        }
        this.zza = strArr;
        return this;
    }

    public final zzbmc zzb(String... strArr) {
        this.zza = strArr == null ? null : (String[]) strArr.clone();
        return this;
    }

    public final zzbmc zzc(zzbmp... zzbmpVarArr) {
        String[] strArr = new String[zzbmpVarArr.length];
        for (int i14 = 0; i14 < zzbmpVarArr.length; i14++) {
            strArr[i14] = zzbmpVarArr[i14].zzf;
        }
        this.zzb = strArr;
        return this;
    }

    public final zzbmc zzd(String... strArr) {
        this.zzb = strArr == null ? null : (String[]) strArr.clone();
        return this;
    }

    public final zzbmc zze(boolean z14) {
        this.zzc = true;
        return this;
    }

    public final zzbmd zzf() {
        return new zzbmd(this, null);
    }

    public final /* synthetic */ String[] zzg() {
        return this.zza;
    }

    public final /* synthetic */ String[] zzh() {
        return this.zzb;
    }

    public final /* synthetic */ boolean zzi() {
        return this.zzc;
    }

    public zzbmc(zzbmd zzbmdVar) {
        boolean z14 = zzbmdVar.zzb;
        this.zza = zzbmdVar.zzc();
        this.zzb = zzbmdVar.zzd();
        this.zzc = zzbmdVar.zzc;
    }
}
