package com.google.android.gms.internal.fido;

import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public class zzdk {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    public zzdk(String str, Class cls, boolean z14) {
        this(str, cls, z14, true);
    }

    public static zzdk zza(String str, Class cls) {
        return new zzdk(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        return getClass().getName() + AgentHeaderCreator.AGENT_DIVIDER + this.zza + "[" + cls.getName() + "]";
    }

    public final boolean zzb() {
        return this.zzc;
    }

    private zzdk(String str, Class cls, boolean z14, boolean z15) {
        zzfk.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z14;
        System.identityHashCode(this);
        for (int i14 = 0; i14 < 5; i14++) {
        }
    }
}
