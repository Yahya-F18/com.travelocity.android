package com.google.android.libraries.places.internal;

import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public class zzboc {
    final /* synthetic */ zzboe zza;
    private final Object zzb;
    private final zzawb zzc;
    private zzavz zze = new zzavr(zzavu.zzd());
    private zzaub zzd = zzaub.CONNECTING;

    public zzboc(zzboe zzboeVar, Object obj, zzavq zzavqVar) {
        this.zza = zzboeVar;
        this.zzb = obj;
        this.zzc = zzavqVar.zza(zza());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(this.zzd);
        String strValueOf3 = String.valueOf(this.zze.getClass());
        String strValueOf4 = String.valueOf(this.zzc);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        StringBuilder sb4 = new StringBuilder(length + 20 + length2 + 15 + strValueOf3.length() + 6 + strValueOf4.length());
        sb4.append("Address = ");
        sb4.append(strValueOf);
        sb4.append(", state = ");
        sb4.append(strValueOf2);
        sb4.append(", picker type: ");
        sb4.append(strValueOf3);
        sb4.append(", lb: ");
        sb4.append(strValueOf4);
        return sb4.toString();
    }

    public zzbob zza() {
        return new zzbob(this);
    }

    public final void zzb() {
        this.zzc.zzd();
        this.zzd = zzaub.SHUTDOWN;
        zzboe.zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer$ChildLbState", "shutdown", "Child balancer {0} deleted", this.zzb);
    }

    public final Object zzc() {
        return this.zzb;
    }

    public final zzawb zzd() {
        return this.zzc;
    }

    public final zzavz zze() {
        return this.zze;
    }

    public final zzaub zzf() {
        return this.zzd;
    }

    public final /* synthetic */ zzawb zzg() {
        return this.zzc;
    }

    public final /* synthetic */ zzaub zzh() {
        return this.zzd;
    }

    public final /* synthetic */ void zzi(zzaub zzaubVar) {
        this.zzd = zzaubVar;
    }

    public final /* synthetic */ void zzj(zzavz zzavzVar) {
        this.zze = zzavzVar;
    }
}
