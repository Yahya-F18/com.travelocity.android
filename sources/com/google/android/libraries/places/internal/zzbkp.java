package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbkp implements Runnable {
    final /* synthetic */ zzbkq zzb;

    public /* synthetic */ zzbkp(zzbkq zzbkqVar, byte[] bArr) {
        this.zzb = zzbkqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        try {
            if (this.zzb.zzi() == null) {
                throw new IOException("Unable to perform write due to unavailable sink.");
            }
            zza();
        } catch (Exception e14) {
            this.zzb.zzf().zzg(e14);
        }
    }

    public abstract void zza() throws IOException;
}
