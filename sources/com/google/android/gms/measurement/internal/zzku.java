package com.google.android.gms.measurement.internal;

import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzku extends zzbb {
    private final /* synthetic */ zzju zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzku(zzju zzjuVar, zzjh zzjhVar) {
        super(zzjhVar);
        this.zza = zzjuVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzbb
    public final void zzb() {
        if (this.zza.zzu.zzaj()) {
            this.zza.zzr.zza(DefaultTileServerConfiguration.timeout);
        }
    }
}
