package com.google.android.gms.internal.p829authapiphone;

import com.google.android.gms.common.api.Api;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: classes10.dex */
public final class zzr {

    @NotNull
    private static final Api.ClientKey zza;

    @NotNull
    private static final zzq zzb;

    @NotNull
    private static final Api zzc;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zzq zzqVar = new zzq();
        zzb = zzqVar;
        zzc = new Api("MissedCallRetriever.API", zzqVar, clientKey);
    }
}
