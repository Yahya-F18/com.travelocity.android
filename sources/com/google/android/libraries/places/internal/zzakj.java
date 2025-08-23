package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakj extends zzapo implements zzaqv {
    private static final zzakj zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzapx zze = zzapo.zzbq();
    private zzapx zzf = zzapo.zzbq();

    static {
        zzakj zzakjVar = new zzakj();
        zzg = zzakjVar;
        zzapo.zzbk(zzakj.class, zzakjVar);
    }

    private zzakj() {
    }

    public static zzakj zzd() {
        return zzg;
    }

    public final int zza() {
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
            return zzapo.zzbl(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003\u001b", new Object[]{"zzb", "zze", zzakg.class, "zzf", zzaki.class});
        }
        if (i15 == 3) {
            return new zzakj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzake(bArr);
        }
        if (i15 == 5) {
            return zzg;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzh;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzakj.class) {
            try {
                zzapkVar = zzh;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzg);
                    zzh = zzapkVar;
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
