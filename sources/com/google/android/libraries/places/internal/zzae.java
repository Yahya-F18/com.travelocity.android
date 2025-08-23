package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzae extends zzapo implements zzaqv {
    private static final zzae zzn;
    private static volatile zzarb zzo;
    private int zzb;
    private zzcd zze;
    private boolean zzf;
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzh = zzapo.zzbq();
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;

    static {
        zzae zzaeVar = new zzae();
        zzn = zzaeVar;
        zzapo.zzbk(zzae.class, zzaeVar);
    }

    private zzae() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzn, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003\u001b\u0004\u001b\u0005င\u0002\u0006င\u0003\u0007င\u0004\bင\u0005\tဂ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", zzao.class, "zzh", zzao.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i15 == 3) {
            return new zzae();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzad(bArr);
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
        synchronized (zzae.class) {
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
