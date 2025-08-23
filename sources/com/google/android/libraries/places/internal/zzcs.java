package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzcs extends zzapo implements zzaqv {
    private static final zzcs zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private zzapx zze = zzapo.zzbq();
    private float zzf;
    private float zzg;

    static {
        zzcs zzcsVar = new zzcs();
        zzh = zzcsVar;
        zzapo.zzbk(zzcs.class, zzcsVar);
    }

    private zzcs() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ခ\u0000\u0003ခ\u0001", new Object[]{"zzb", "zze", zzda.class, "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzcs();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzcr(bArr);
        }
        if (i15 == 5) {
            return zzh;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzi;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzcs.class) {
            try {
                zzapkVar = zzi;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzh);
                    zzi = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
