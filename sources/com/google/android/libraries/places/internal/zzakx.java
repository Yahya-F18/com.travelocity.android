package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakx extends zzapo implements zzaqv {
    private static final zzakx zzj;
    private static volatile zzarb zzk;
    private int zze;
    private int zzf;
    private String zzb = "";
    private zzapx zzg = zzapo.zzbq();
    private String zzh = "";
    private String zzi = "";

    static {
        zzakx zzakxVar = new zzakx();
        zzj = zzakxVar;
        zzapo.zzbk(zzakx.class, zzakxVar);
    }

    private zzakx() {
    }

    public final String zza() {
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
            return zzapo.zzbl(zzj, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u001b\u0005Ȉ\u0006Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg", zzair.class, "zzh", "zzi"});
        }
        if (i15 == 3) {
            return new zzakx();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzakw(bArr);
        }
        if (i15 == 5) {
            return zzj;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzk;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzakx.class) {
            try {
                zzapkVar = zzk;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzj);
                    zzk = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final int zzc() {
        return this.zze;
    }

    public final int zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }
}
