package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationToken;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzeu {
    private final zzkh zza;

    public zzeu(zzkh zzkhVar) {
        this.zza = zzkhVar;
    }

    public final zzkh zza() {
        return this.zza;
    }

    public final CancellationToken zzb() {
        return this.zza.getCancellationToken();
    }

    public abstract Map zzc();

    public abstract String zzd();
}
