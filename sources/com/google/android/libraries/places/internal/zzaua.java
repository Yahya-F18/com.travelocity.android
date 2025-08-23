package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaua {
    private static zzaua zza;
    private final List zzb = Collections.EMPTY_LIST;

    public static synchronized zzaua zza() {
        try {
            if (zza == null) {
                zza = new zzaua();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return zza;
    }

    public final synchronized List zzb() {
        return this.zzb;
    }

    public final synchronized boolean zzc() {
        return false;
    }
}
