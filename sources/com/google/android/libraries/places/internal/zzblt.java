package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblt implements zzbkj {
    private final zzbov zza;
    private int zzb;
    private int zzc;

    public zzblt(zzbov zzbovVar, int i14) {
        this.zza = zzbovVar;
        this.zzb = i14;
    }

    @Override // com.google.android.libraries.places.internal.zzbkj
    public final void zza(byte[] bArr, int i14, int i15) {
        this.zza.zzz(bArr, i14, i15);
        this.zzb -= i15;
        this.zzc += i15;
    }

    @Override // com.google.android.libraries.places.internal.zzbkj
    public final void zzb(byte b14) {
        this.zza.zzA(b14);
        this.zzb--;
        this.zzc++;
    }

    @Override // com.google.android.libraries.places.internal.zzbkj
    public final int zzc() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbkj
    public final int zzd() {
        return this.zzc;
    }

    public final zzbov zze() {
        return this.zza;
    }
}
