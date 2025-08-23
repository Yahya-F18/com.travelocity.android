package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbho extends zzayk {
    int zza;
    final int zzb;
    final byte[] zzc;
    int zzd = -1;

    public zzbho(byte[] bArr, int i14, int i15) {
        C52609q.m165284e(i14 >= 0, "offset must be >= 0");
        C52609q.m165284e(i15 >= 0, "length must be >= 0");
        int i16 = i15 + i14;
        C52609q.m165284e(i16 <= bArr.length, "offset + length exceeds array boundary");
        this.zzc = (byte[]) C52609q.m165297r(bArr, "bytes");
        this.zza = i14;
        this.zzb = i16;
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm
    public final void zzb() {
        this.zzd = this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm
    public final void zzc() {
        int i14 = this.zzd;
        if (i14 == -1) {
            throw new InvalidMarkException();
        }
        this.zza = i14;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final int zzf() {
        return this.zzb - this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final int zzg() {
        zzd(1);
        int i14 = this.zza;
        this.zza = i14 + 1;
        return this.zzc[i14] & 255;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzh(int i14) {
        zzd(i14);
        this.zza += i14;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzi(byte[] bArr, int i14, int i15) {
        System.arraycopy(this.zzc, this.zza, bArr, i14, i15);
        this.zza += i15;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzj(ByteBuffer byteBuffer) {
        C52609q.m165297r(byteBuffer, "dest");
        int iRemaining = byteBuffer.remaining();
        zzd(iRemaining);
        byteBuffer.put(this.zzc, this.zza, iRemaining);
        this.zza += iRemaining;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzk(OutputStream outputStream, int i14) throws IOException {
        zzd(i14);
        outputStream.write(this.zzc, this.zza, i14);
        this.zza += i14;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final /* bridge */ /* synthetic */ zzbhm zzl(int i14) {
        zzd(i14);
        int i15 = this.zza;
        this.zza = i15 + i14;
        return new zzbho(this.zzc, i15, i14);
    }
}
