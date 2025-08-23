package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaug {
    static final Logger zza = Logger.getLogger(zzaug.class.getName());
    public static final zzaug zzb = new zzaug();

    private zzaug() {
    }

    public static zzaug zza() {
        zzaug zzaugVarZzc = zzaue.zza.zzc();
        return zzaugVarZzc == null ? zzb : zzaugVarZzc;
    }

    public static Object zze(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public final zzaug zzb() {
        zzaug zzaugVarZza = zzaue.zza.zza(this);
        return zzaugVarZza == null ? zzb : zzaugVarZza;
    }

    public final void zzc(zzaug zzaugVar) {
        zze(zzaugVar, "toAttach");
        zzaue.zza.zzb(this, zzaugVar);
    }

    public final void zzd(zzaud zzaudVar, Executor executor) {
        zze(executor, "executor");
    }
}
