package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbnk {
    private zzbnj zza;
    private final zzbmf zzb = new zzbmf();

    public final zzbnk zza(zzbnj zzbnjVar) {
        this.zza = zzbnjVar;
        return this;
    }

    public final zzbnk zzb(String str, String str2) {
        this.zzb.zza(str, str2);
        return this;
    }

    public final zzbnl zzc() {
        if (this.zza != null) {
            return new zzbnl(this, null);
        }
        throw new IllegalStateException("url == null");
    }

    public final /* synthetic */ zzbnj zzd() {
        return this.zza;
    }

    public final /* synthetic */ zzbmf zze() {
        return this.zzb;
    }
}
