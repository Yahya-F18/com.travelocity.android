package com.google.android.gms.internal.auth;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzeh extends zzej {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public /* synthetic */ zzeh(byte[] bArr, int i14, int i15, boolean z14, zzeg zzegVar) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = bArr;
        this.zzc = 0;
    }

    public final int zza(int i14) throws zzfb {
        int i15 = this.zze;
        this.zze = 0;
        int i16 = this.zzc + this.zzd;
        this.zzc = i16;
        if (i16 <= 0) {
            this.zzd = 0;
            return i15;
        }
        this.zzd = i16;
        this.zzc = 0;
        return i15;
    }
}
