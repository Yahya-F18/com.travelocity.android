package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzkn {
    public static zzkm zzd(Context context) {
        String packageName = context.getPackageName();
        int i14 = 0;
        try {
            i14 = context.getPackageManager().getPackageInfo(packageName, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        zzkk zzkkVar = new zzkk();
        zzkkVar.zza(packageName);
        zzkkVar.zzb(i14);
        zzkkVar.zzd(1);
        return zzkkVar;
    }

    public abstract String zza();

    public abstract int zzb();

    public abstract int zzc();
}
