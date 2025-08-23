package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavg {
    private static final AtomicLong zza = new AtomicLong();
    private final String zzb;
    private final String zzc;
    private final long zzd;

    public zzavg(String str, String str2, long j14) {
        C52609q.m165297r(str, "typeName");
        C52609q.m165284e(!str.isEmpty(), "empty type");
        this.zzb = str;
        this.zzc = str2;
        this.zzd = j14;
    }

    public static zzavg zza(Class cls, String str) {
        String simpleName = ((Class) C52609q.m165297r(cls, "type")).getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return zzb(simpleName, str);
    }

    public static zzavg zzb(String str, String str2) {
        return new zzavg(str, str2, zza.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb4 = new StringBuilder();
        String str = this.zzb;
        int length = String.valueOf(str).length();
        long j14 = this.zzd;
        StringBuilder sb5 = new StringBuilder(length + 1 + String.valueOf(j14).length() + 1);
        sb5.append(str);
        sb5.append("<");
        sb5.append(j14);
        sb5.append(">");
        sb4.append(sb5.toString());
        if (this.zzc != null) {
            sb4.append(": (");
            sb4.append(this.zzc);
            sb4.append(')');
        }
        return sb4.toString();
    }

    public final long zzc() {
        return this.zzd;
    }
}
