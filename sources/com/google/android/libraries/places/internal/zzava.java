package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzava {
    private Object zza;

    private zzava() {
        throw null;
    }

    public final zzava zza(Object obj) {
        this.zza = C52609q.m165297r(obj, "config");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzavb zzb() {
        C52609q.m165303x(this.zza != null, "config is not set");
        return new zzavb(zzaxs.zza, this.zza, null, 0 == true ? 1 : 0);
    }

    public /* synthetic */ zzava(byte[] bArr) {
    }
}
