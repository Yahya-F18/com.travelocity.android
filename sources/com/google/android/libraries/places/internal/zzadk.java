package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadk extends zzapo implements zzaqv {
    private static final zzadk zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzta zze;
    private byte zzf = 2;

    static {
        zzadk zzadkVar = new zzadk();
        zzg = zzadkVar;
        zzapo.zzbk(zzadk.class, zzadkVar);
    }

    private zzadk() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i15 == 3) {
            return new zzadk();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzadj(bArr);
        }
        if (i15 == 5) {
            return zzg;
        }
        if (i15 != 6) {
            this.zzf = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzh;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadk.class) {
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
}
