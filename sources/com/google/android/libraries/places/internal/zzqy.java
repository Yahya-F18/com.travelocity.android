package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzqy extends zzapo implements zzaqv {
    private static final zzqy zzq;
    private static volatile zzarb zzr;
    private int zzb;
    private zzre zzf;
    private zzrg zzg;
    private zzahx zzh;
    private zzrv zzi;
    private zzsb zzj;
    private zzrx zzk;
    private zzri zzl;
    private zzrc zzm;
    private zzrp zzn;
    private zzrr zzo;
    private byte zzp = 2;
    private int zze = 1;

    static {
        zzqy zzqyVar = new zzqy();
        zzq = zzqyVar;
        zzapo.zzbk(zzqy.class, zzqyVar);
    }

    private zzqy() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzp);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzq, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0001\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n", new Object[]{"zzb", "zze", zzqx.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i15 == 3) {
            return new zzqy();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzqw(bArr);
        }
        if (i15 == 5) {
            return zzq;
        }
        if (i15 != 6) {
            this.zzp = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzr;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzqy.class) {
            try {
                zzapkVar = zzr;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzq);
                    zzr = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
