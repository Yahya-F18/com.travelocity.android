package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzip implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ long zzd;
    private final /* synthetic */ zzig zze;

    public zzip(zzig zzigVar, String str, String str2, String str3, long j14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = j14;
        this.zze = zzigVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.zza;
        if (str == null) {
            this.zze.zza.zza(this.zzb, (zzlw) null);
        } else {
            this.zze.zza.zza(this.zzb, new zzlw(this.zzc, str, this.zzd));
        }
    }
}
