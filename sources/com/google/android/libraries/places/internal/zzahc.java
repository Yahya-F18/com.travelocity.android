package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzahc extends zzapo implements zzaqv {
    private static final zzahc zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private long zze;
    private float zzf;

    static {
        zzahc zzahcVar = new zzahc();
        zzg = zzahcVar;
        zzapo.zzbk(zzahc.class, zzahcVar);
    }

    private zzahc() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ခ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzahc();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzahb(bArr);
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
        synchronized (zzahc.class) {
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
