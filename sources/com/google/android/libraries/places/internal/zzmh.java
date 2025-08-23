package com.google.android.libraries.places.internal;

import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public class zzmh {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    public zzmh(String str, Class cls, boolean z14) {
        this(str, cls, z14, true);
    }

    public static zzmh zza(String str, Class cls) {
        return new zzmh(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        String name2 = cls.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.zza;
        StringBuilder sb4 = new StringBuilder(length + 1 + str.length() + 1 + length2 + 1);
        sb4.append(name);
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(str);
        sb4.append("[");
        sb4.append(name2);
        sb4.append("]");
        return sb4.toString();
    }

    public final boolean zzb() {
        return this.zzc;
    }

    private zzmh(String str, Class cls, boolean z14, boolean z15) {
        zzoa.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z14;
        System.identityHashCode(this);
        for (int i14 = 0; i14 < 5; i14++) {
        }
    }
}
