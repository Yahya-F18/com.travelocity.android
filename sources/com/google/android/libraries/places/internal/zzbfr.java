package com.google.android.libraries.places.internal;

import java.util.Collection;
import java.util.HashSet;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfr {
    final Object zza = new Object();
    Collection zzb = new HashSet();
    zzaxs zzc;
    final /* synthetic */ zzbfs zzd;

    public /* synthetic */ zzbfr(zzbfs zzbfsVar, byte[] bArr) {
        this.zzd = zzbfsVar;
    }

    public final void zza(zzaxs zzaxsVar) {
        synchronized (this.zza) {
            try {
                if (this.zzc != null) {
                    return;
                }
                this.zzc = zzaxsVar;
                boolean zIsEmpty = this.zzb.isEmpty();
                if (zIsEmpty) {
                    this.zzd.zzK().zzd(zzaxsVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
