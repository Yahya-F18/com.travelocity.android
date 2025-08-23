package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.C19212t;
import com.google.common.util.concurrent.InterfaceC19201i;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzgl implements InterfaceC19201i {
    final /* synthetic */ C19212t zza;

    public zzgl(zzgm zzgmVar, C19212t c19212t) {
        this.zza = c19212t;
    }

    @Override // com.google.common.util.concurrent.InterfaceC19201i
    public final void onFailure(Throwable th4) {
        com.google.android.libraries.places.api.auth.zza zzaVarZzd = com.google.android.libraries.places.api.auth.zzb.zzd();
        zzaVarZzd.zza(true);
        zzaVarZzd.zzb("eyJlcnJvciI6IlVOS05PV05fRVJST1IifQ==");
        zzaVarZzd.zzc(th4.getMessage());
        this.zza.set(zzaVarZzd.zzd());
    }

    @Override // com.google.common.util.concurrent.InterfaceC19201i
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        com.google.android.libraries.places.api.auth.zza zzaVarZzd = com.google.android.libraries.places.api.auth.zzb.zzd();
        zzaVarZzd.zza(true);
        zzaVarZzd.zzb((String) obj);
        zzaVarZzd.zzc(null);
        this.zza.set(zzaVarZzd.zzd());
    }
}
