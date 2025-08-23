package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
class zzbkt implements zzbmu {
    private final zzbmu zza;

    public zzbkt(zzbmu zzbmuVar) {
        this.zza = (zzbmu) C52609q.m165297r(zzbmuVar, "delegate");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public void zza(zzbng zzbngVar) throws IOException {
        this.zza.zza(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public void zzb(int i14, zzbmr zzbmrVar) throws IOException {
        this.zza.zzb(i14, zzbmrVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public void zzc(boolean z14, int i14, int i15) throws IOException {
        this.zza.zzc(z14, i14, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zze() throws IOException {
        this.zza.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzf(boolean z14, boolean z15, int i14, int i15, List list) throws IOException {
        this.zza.zzf(false, false, i14, 0, list);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final int zzg() {
        return this.zza.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzh(boolean z14, int i14, zzbov zzbovVar, int i15) throws IOException {
        this.zza.zzh(z14, i14, zzbovVar, i15);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzi(zzbng zzbngVar) throws IOException {
        this.zza.zzi(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzj(int i14, zzbmr zzbmrVar, byte[] bArr) throws IOException {
        this.zza.zzj(0, zzbmrVar, bArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzk(int i14, long j14) throws IOException {
        this.zza.zzk(i14, j14);
    }
}
