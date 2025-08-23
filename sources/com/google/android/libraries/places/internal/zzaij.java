package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaij extends zzapo implements zzaqv {
    private static final zzaij zzn;
    private static volatile zzarb zzo;
    private int zzb;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private zzapx zzj = zzapo.zzbq();
    private zzaid zzk;
    private zzaig zzl;
    private zzaii zzm;

    static {
        zzaij zzaijVar = new zzaij();
        zzn = zzaijVar;
        zzapo.zzbk(zzaij.class, zzaijVar);
    }

    private zzaij() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzn, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006Ț\u0007ဉ\u0005\bဉ\u0006\tဉ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i15 == 3) {
            return new zzaij();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaie(bArr);
        }
        if (i15 == 5) {
            return zzn;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzo;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaij.class) {
            try {
                zzapkVar = zzo;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzn);
                    zzo = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
