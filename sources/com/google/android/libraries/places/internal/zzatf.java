package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzatf {
    private final String zza;

    private zzatf(String str, Object obj) {
        this.zza = str;
    }

    public static zzatf zza(String str) {
        C52609q.m165297r(str, "debugString");
        return new zzatf(str, null);
    }

    public final String toString() {
        return this.zza;
    }
}
