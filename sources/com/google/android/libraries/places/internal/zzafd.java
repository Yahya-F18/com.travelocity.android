package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafd extends zzapo implements zzaqv {
    private static final zzafd zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private zztc zze;
    private int zzf;
    private int zzg;
    private int zzi;
    private byte zzj = 2;
    private String zzh = "";

    static {
        zzafd zzafdVar = new zzafd();
        zzk = zzafdVar;
        zzapo.zzbk(zzafd.class, zzafdVar);
    }

    private zzafd() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzj);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzk, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ᐉ\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005᠌\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzafc.zza});
        }
        if (i15 == 3) {
            return new zzafd();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzafb(bArr);
        }
        if (i15 == 5) {
            return zzk;
        }
        if (i15 != 6) {
            this.zzj = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzl;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzafd.class) {
            try {
                zzapkVar = zzl;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzk);
                    zzl = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
