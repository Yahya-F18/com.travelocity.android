package com.google.android.gms.internal.location;

/* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
/* loaded from: classes10.dex */
final class zzdq extends zzdo {
    private final zzds zza;

    public zzdq(zzds zzdsVar, int i14) {
        super(zzdsVar.size(), i14);
        this.zza = zzdsVar;
    }

    @Override // com.google.android.gms.internal.location.zzdo
    public final Object zza(int i14) {
        return this.zza.get(i14);
    }
}
