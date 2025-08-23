package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadm extends zzapo implements zzaqv {
    private static final zzadm zzb;
    private static volatile zzarb zze;

    static {
        zzadm zzadmVar = new zzadm();
        zzb = zzadmVar;
        zzapo.zzbk(zzadm.class, zzadmVar);
    }

    private zzadm() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        byte[] bArr = null;
        if (i15 == 2) {
            return zzapo.zzbl(zzb, "\u0001\u0000", null);
        }
        if (i15 == 3) {
            return new zzadm();
        }
        if (i15 == 4) {
            return new zzadl(bArr);
        }
        if (i15 == 5) {
            return zzb;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zze;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadm.class) {
            try {
                zzapkVar = zze;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzb);
                    zze = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
