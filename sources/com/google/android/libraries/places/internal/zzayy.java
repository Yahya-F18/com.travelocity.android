package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzayy {
    private final zzawf zza;
    private final String zzb = (String) C52609q.m165297r("pick_first", "defaultPolicy");

    public zzayy(zzawf zzawfVar, String str) {
        this.zza = (zzawf) C52609q.m165297r(zzawfVar, "registry");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.libraries.places.internal.zzawy zza(java.util.Map r11) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzayy.zza(java.util.Map):com.google.android.libraries.places.internal.zzawy");
    }

    public final /* synthetic */ zzawd zzb(String str, String str2) throws zzayx {
        zzawd zzawdVarZzb = this.zza.zzb(str);
        if (zzawdVarZzb != null) {
            return zzawdVarZzb;
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 68);
        sb4.append("Trying to load '");
        sb4.append(str);
        sb4.append("' because using default policy, but it's unavailable");
        throw new zzayx(sb4.toString(), null);
    }

    public final /* synthetic */ zzawf zzc() {
        return this.zza;
    }

    public final /* synthetic */ String zzd() {
        return this.zzb;
    }
}
