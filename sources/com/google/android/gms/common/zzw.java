package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
class zzw {
    private static final zzw zze = new zzw(true, 3, 1, null, null);
    final boolean zza;
    final String zzb;
    final Throwable zzc;
    final int zzd;

    private zzw(boolean z14, int i14, int i15, String str, Throwable th4) {
        this.zza = z14;
        this.zzd = i14;
        this.zzb = str;
        this.zzc = th4;
    }

    @Deprecated
    public static zzw zzb() {
        return zze;
    }

    public static zzw zzc(@NonNull String str) {
        return new zzw(false, 1, 5, str, null);
    }

    public static zzw zzd(@NonNull String str, @NonNull Throwable th4) {
        return new zzw(false, 1, 5, str, th4);
    }

    public static zzw zzf(int i14) {
        return new zzw(true, i14, 1, null, null);
    }

    public static zzw zzg(int i14, int i15, @NonNull String str, Throwable th4) {
        return new zzw(false, i14, i15, str, th4);
    }

    public String zza() {
        return this.zzb;
    }

    public final void zze() {
        if (this.zza || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.zzc != null) {
            Log.d("GoogleCertificatesRslt", zza(), this.zzc);
        } else {
            Log.d("GoogleCertificatesRslt", zza());
        }
    }
}
