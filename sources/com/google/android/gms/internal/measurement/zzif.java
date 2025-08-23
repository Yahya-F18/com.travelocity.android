package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import mm3.InterfaceC52600h;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzif {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final InterfaceC52600h<Context, Boolean> zzh;
    private final boolean zzi;

    public zzif(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final zzif zza() {
        return new zzif(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, true, this.zzg, this.zzh);
    }

    public final zzif zzb() {
        if (!this.zzc.isEmpty()) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        InterfaceC52600h<Context, Boolean> interfaceC52600h = this.zzh;
        if (interfaceC52600h == null) {
            return new zzif(this.zza, this.zzb, this.zzc, this.zzd, true, this.zzf, this.zzi, this.zzg, interfaceC52600h);
        }
        throw new IllegalStateException("Cannot skip gservices both always and conditionally");
    }

    private zzif(String str, Uri uri, String str2, String str3, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC52600h<Context, Boolean> interfaceC52600h) {
        this.zza = str;
        this.zzb = uri;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z14;
        this.zzf = z15;
        this.zzi = z16;
        this.zzg = z17;
        this.zzh = interfaceC52600h;
    }

    public final zzhx<Double> zza(String str, double d14) {
        return zzhx.zza(this, str, Double.valueOf(-3.0d), true);
    }

    public final zzhx<Long> zza(String str, long j14) {
        return zzhx.zza(this, str, Long.valueOf(j14), true);
    }

    public final zzhx<String> zza(String str, String str2) {
        return zzhx.zza(this, str, str2, true);
    }

    public final zzhx<Boolean> zza(String str, boolean z14) {
        return zzhx.zza(this, str, Boolean.valueOf(z14), true);
    }
}
