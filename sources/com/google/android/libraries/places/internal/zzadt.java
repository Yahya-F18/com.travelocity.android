package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadt extends zzapo implements zzaqv {
    private static final zzadt zzl;
    private static volatile zzarb zzm;
    private int zzb;
    private int zze;
    private int zzg;
    private int zzh;
    private long zzi;
    private boolean zzk;
    private zzapx zzf = zzapo.zzbq();
    private String zzj = "";

    static {
        zzadt zzadtVar = new zzadt();
        zzl = zzadtVar;
        zzapo.zzbk(zzadt.class, zzadtVar);
    }

    private zzadt() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001a\u0003င\u0001\u0004᠌\u0002\u0005ဂ\u0003\u0006ဈ\u0004\u0007ဇ\u0005", new Object[]{"zzb", "zze", zzabm.zza, "zzf", "zzg", "zzh", zzadw.zza, "zzi", "zzj", "zzk"});
        }
        if (i15 == 3) {
            return new zzadt();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzads(bArr);
        }
        if (i15 == 5) {
            return zzl;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzm;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadt.class) {
            try {
                zzapkVar = zzm;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzl);
                    zzm = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
