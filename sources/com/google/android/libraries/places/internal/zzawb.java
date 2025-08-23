package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzawb {
    public static final zzatb zza = zzatb.zza("internal:health-checking-config");
    public static final zzavo zzb = zzavo.zza("internal:health-check-consumer-listener");
    public static final zzavo zzc = zzavo.zzb("internal:disable-subchannel-reconnect", Boolean.FALSE);
    public static final zzatb zzd = zzatb.zza("internal:has-health-check-producer-listener");
    public static final zzatb zze = zzatb.zza("io.grpc.IS_PETIOLE_POLICY");
    private int zzf;

    public void zza(zzavx zzavxVar) {
        int i14 = this.zzf;
        this.zzf = i14 + 1;
        if (i14 == 0) {
            zzb(zzavxVar);
        }
        this.zzf = 0;
    }

    public zzaxs zzb(zzavx zzavxVar) {
        throw null;
    }

    public abstract void zzc(zzaxs zzaxsVar);

    public abstract void zzd();

    public void zze() {
    }
}
