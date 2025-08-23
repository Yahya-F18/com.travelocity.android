package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzacd extends zzapo implements zzaqv {
    private static final zzacd zzp;
    private static volatile zzarb zzq;
    private int zzb;
    private zzaby zzg;
    private zztc zzh;
    private int zzk;
    private int zzl;
    private int zzn;
    private byte zzo = 2;
    private String zze = "";
    private String zzf = "";
    private int zzi = 1;
    private String zzj = "";
    private String zzm = "";

    static {
        zzacd zzacdVar = new zzacd();
        zzp = zzacdVar;
        zzapo.zzbk(zzacd.class, zzacdVar);
    }

    private zzacd() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzo);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzp, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005᠌\u0004\u0006ဈ\u0005\u0007᠌\u0006\bင\u0007\tဈ\b\n᠌\t", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzaca.zza, "zzj", "zzk", zzacc.zza, "zzl", "zzm", "zzn", zzacb.zza});
        }
        if (i15 == 3) {
            return new zzacd();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzabz(bArr);
        }
        if (i15 == 5) {
            return zzp;
        }
        if (i15 != 6) {
            this.zzo = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzq;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzacd.class) {
            try {
                zzapkVar = zzq;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzp);
                    zzq = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
