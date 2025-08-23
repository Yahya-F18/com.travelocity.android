package com.google.android.gms.measurement.internal;

import androidx.collection.C1738a0;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzhs extends C1738a0<String, com.google.android.gms.internal.measurement.zzb> {
    private final /* synthetic */ zzhm zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhs(zzhm zzhmVar, int i14) {
        super(20);
        this.zza = zzhmVar;
    }

    @Override // androidx.collection.C1738a0
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzb create(String str) {
        String str2 = str;
        Preconditions.checkNotEmpty(str2);
        return zzhm.zza(this.zza, str2);
    }
}
