package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbnl {
    private final zzbnj zza;
    private final zzbmg zzb;

    public /* synthetic */ zzbnl(zzbnk zzbnkVar, byte[] bArr) {
        this.zza = zzbnkVar.zzd();
        this.zzb = zzbnkVar.zze().zzb();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 13);
        sb4.append("Request{url=");
        sb4.append(strValueOf);
        sb4.append("}");
        return sb4.toString();
    }

    public final zzbnj zza() {
        return this.zza;
    }

    public final zzbmg zzb() {
        return this.zzb;
    }
}
