package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzapa {
    static final zzapa zza = new zzapa(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    public zzapa() {
        this.zzd = new HashMap();
    }

    public static zzapa zza() {
        int i14 = zzard.zza;
        return zza;
    }

    public final zzapn zzb(zzaqu zzaquVar, int i14) {
        return (zzapn) this.zzd.get(new zzaoz(zzaquVar, i14));
    }

    public zzapa(boolean z14) {
        this.zzd = Collections.EMPTY_MAP;
    }
}
