package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import p005a3.C0152d;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzhq implements zzhl {
    private static zzhq zza;
    private final Context zzb;
    private final ContentObserver zzc;

    private zzhq() {
        this.zzb = null;
        this.zzc = null;
    }

    public static zzhq zza(Context context) {
        zzhq zzhqVar;
        synchronized (zzhq.class) {
            try {
                if (zza == null) {
                    zza = C0152d.m397b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzhq(context) : new zzhq();
                }
                zzhqVar = zza;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzhqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzhl
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final String zza(final String str) {
        Context context = this.zzb;
        if (context != null && !zzhg.zza(context)) {
            try {
                return (String) zzho.zza(new zzhn() { // from class: com.google.android.gms.internal.measurement.zzhp
                    @Override // com.google.android.gms.internal.measurement.zzhn
                    public final Object zza() {
                        return zzgt.zza(this.zza.zzb.getContentResolver(), str, null);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e14) {
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e14);
            }
        }
        return null;
    }

    private zzhq(Context context) {
        this.zzb = context;
        zzhs zzhsVar = new zzhs(this, null);
        this.zzc = zzhsVar;
        context.getContentResolver().registerContentObserver(zzgw.zza, true, zzhsVar);
    }

    public static synchronized void zza() {
        Context context;
        try {
            zzhq zzhqVar = zza;
            if (zzhqVar != null && (context = zzhqVar.zzb) != null && zzhqVar.zzc != null) {
                context.getContentResolver().unregisterContentObserver(zza.zzc);
            }
            zza = null;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
