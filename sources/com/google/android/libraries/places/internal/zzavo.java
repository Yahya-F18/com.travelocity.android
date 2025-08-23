package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavo {
    private final String zza;
    private final Object zzb;

    private zzavo(String str, Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    public static zzavo zza(String str) {
        C52609q.m165297r("internal:health-check-consumer-listener", "debugString");
        return new zzavo("internal:health-check-consumer-listener", null);
    }

    public static zzavo zzb(String str, Object obj) {
        C52609q.m165297r("internal:disable-subchannel-reconnect", "debugString");
        return new zzavo("internal:disable-subchannel-reconnect", obj);
    }

    public final String toString() {
        return this.zza;
    }

    public final /* synthetic */ Object zzc() {
        return this.zzb;
    }
}
