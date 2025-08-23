package com.google.android.libraries.places.internal;

import okhttp3.internal.http2.Settings;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaoz {
    private final Object zza;
    private final int zzb;

    public zzaoz(Object obj, int i14) {
        this.zza = obj;
        this.zzb = i14;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaoz)) {
            return false;
        }
        zzaoz zzaozVar = (zzaoz) obj;
        return this.zza == zzaozVar.zza && this.zzb == zzaozVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.zzb;
    }
}
