package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;
import mm3.AbstractC52606n;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzhv {
    private static volatile AbstractC52606n<Boolean> zza = AbstractC52606n.m165273a();
    private static final Object zzb = new Object();

    private static boolean zza(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
    }

    public static boolean zza(Context context, Uri uri) {
        ProviderInfo providerInfoResolveContentProvider;
        String authority = uri.getAuthority();
        boolean z14 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", authority + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            return false;
        }
        if (zza.mo165204c()) {
            return zza.mo165203b().booleanValue();
        }
        synchronized (zzb) {
            try {
                if (zza.mo165204c()) {
                    return zza.mo165203b().booleanValue();
                }
                if ("com.google.android.gms".equals(context.getPackageName()) || ((providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 268435456)) != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName))) {
                    if (zza(context)) {
                        z14 = true;
                    }
                }
                zza = AbstractC52606n.m165274d(Boolean.valueOf(z14));
                return zza.mo165203b().booleanValue();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
