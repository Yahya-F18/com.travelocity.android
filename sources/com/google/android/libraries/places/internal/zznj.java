package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zznj extends zznn {
    private static final zznj zza = new zznj(zznn.zze());
    private final AtomicReference zzb;

    public zznj(zznn zznnVar) {
        this.zzb = new AtomicReference(zznnVar);
    }

    public static final zznj zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final boolean zzb(String str, Level level, boolean z14) {
        ((zznn) this.zzb.get()).zzb(str, level, z14);
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zzny zzc() {
        return ((zznn) this.zzb.get()).zzc();
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zzmn zzd() {
        return ((zznn) this.zzb.get()).zzd();
    }
}
