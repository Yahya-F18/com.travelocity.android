package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzack extends zzapo implements zzaqv {
    private static final zzack zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private zztc zzf;
    private zzaby zzg;
    private byte zzh = 2;
    private String zze = "";

    static {
        zzack zzackVar = new zzack();
        zzi = zzackVar;
        zzapo.zzbk(zzack.class, zzackVar);
    }

    private zzack() {
    }

    public static zzacj zza() {
        return (zzacj) zzi.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzack();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzacj(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            this.zzh = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzack.class) {
            try {
                zzapkVar = zzj;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzi);
                    zzj = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(zzaby zzabyVar) {
        this.zzg = zzabyVar;
        this.zzb |= 4;
    }
}
