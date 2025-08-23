package com.google.android.gms.common;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
public class PackageVerificationResult {
    private final String zza;
    private final boolean zzb;
    private final String zzc;
    private final Throwable zzd;

    private PackageVerificationResult(String str, int i14, boolean z14, String str2, Throwable th4) {
        this.zza = str;
        this.zzb = z14;
        this.zzc = str2;
        this.zzd = th4;
    }

    @NonNull
    public static PackageVerificationResult zza(@NonNull String str, @NonNull String str2, Throwable th4) {
        return new PackageVerificationResult(str, 1, false, str2, th4);
    }

    @NonNull
    public static PackageVerificationResult zzd(@NonNull String str, int i14) {
        return new PackageVerificationResult(str, i14, true, null, null);
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        String str = this.zzc;
        Throwable th4 = this.zzd;
        String strConcat = "PackageVerificationRslt: ".concat(String.valueOf(str));
        if (th4 == null) {
            throw new SecurityException(strConcat);
        }
        throw new SecurityException(strConcat, th4);
    }

    public final boolean zzc() {
        return this.zzb;
    }
}
