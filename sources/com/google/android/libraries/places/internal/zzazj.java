package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazj extends zzbaf {
    final /* synthetic */ zzbka zza;
    final /* synthetic */ zzazm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzazj(zzazm zzazmVar, zzbol zzbolVar, zzbka zzbkaVar) {
        super(zzazmVar.zza.zzl());
        this.zza = zzbkaVar;
        this.zzb = zzazmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbaf
    public final void zza() throws IOException {
        int i14 = zzbom.zza;
        if (this.zzb.zzg() != null) {
            zzbda.zzg(this.zza);
            return;
        }
        while (true) {
            try {
                InputStream inputStreamZza = this.zza.zza();
                if (inputStreamZza == null) {
                    return;
                }
                try {
                    zzazm zzazmVar = this.zzb;
                    zzazmVar.zzf().zzb(zzazmVar.zza.zzi().zzd(inputStreamZza));
                    inputStreamZza.close();
                } catch (Throwable th4) {
                    zzbda.zzh(inputStreamZza);
                    throw th4;
                }
            } catch (Throwable th5) {
                zzbda.zzg(this.zza);
                this.zzb.zze(zzaxs.zzb.zzd(th5).zze("Failed to read message."));
                return;
            }
        }
    }
}
