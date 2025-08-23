package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zztc extends zzapo implements zzaqv {
    private static final zztc zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private zzta zze;
    private zzta zzf;
    private byte zzg = 2;

    static {
        zztc zztcVar = new zztc();
        zzh = zztcVar;
        zzapo.zzbk(zztc.class, zztcVar);
    }

    private zztc() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zztc();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zztb(bArr);
        }
        if (i15 == 5) {
            return zzh;
        }
        if (i15 != 6) {
            this.zzg = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzi;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zztc.class) {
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
