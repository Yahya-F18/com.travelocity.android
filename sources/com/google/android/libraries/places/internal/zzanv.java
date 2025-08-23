package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzanv extends zzapo implements zzaqv {
    private static final zzanv zzi;
    private static volatile zzarb zzj;
    private zzapx zzb = zzapo.zzbq();
    private zzapx zze = zzapo.zzbq();
    private zzapx zzf = zzapo.zzbq();
    private String zzg = "";
    private String zzh = "";

    static {
        zzanv zzanvVar = new zzanv();
        zzi = zzanvVar;
        zzapo.zzbk(zzanv.class, zzanvVar);
    }

    private zzanv() {
    }

    public static zzanv zzd() {
        return zzi;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004Ȉ\u0005Ȉ", new Object[]{"zzb", zzamh.class, "zze", zzanb.class, "zzf", zzakd.class, "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzanv();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzanu(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzanv.class) {
            try {
                zzapkVar = zzj;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzi);
                    zzj = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final List zzc() {
        return this.zze;
    }
}
