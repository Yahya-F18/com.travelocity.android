package com.google.android.libraries.places.internal;

import com.appsflyer.AppsFlyerProperties;
import java.util.Arrays;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzbnr {
    private final zzath zza;
    private final zzatg zzb;

    public zzbnr(zzath zzathVar, zzatg zzatgVar) {
        this.zza = (zzath) C52609q.m165297r(zzathVar, AppsFlyerProperties.CHANNEL);
        this.zzb = (zzatg) C52609q.m165297r(zzatgVar, "callOptions");
    }

    public abstract zzbnr zza(zzath zzathVar, zzatg zzatgVar);

    public final zzath zzc() {
        return this.zza;
    }

    public final zzatg zzd() {
        return this.zzb;
    }

    public final zzbnr zze(zzatm... zzatmVarArr) {
        return zza(zzato.zza(this.zza, Arrays.asList(zzatmVarArr)), this.zzb);
    }
}
