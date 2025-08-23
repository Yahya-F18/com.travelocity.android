package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbf extends zzapo implements zzaqv {
    private static final zzbf zzn;
    private static volatile zzarb zzo;
    private int zzb;
    private zzapv zze = zzapo.zzbn();
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private float zzj;
    private float zzk;
    private int zzl;
    private zzbb zzm;

    static {
        zzbf zzbfVar = new zzbf();
        zzn = zzbfVar;
        zzapo.zzbk(zzbf.class, zzbfVar);
    }

    private zzbf() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            zzapt zzaptVar = zzap.zza;
            zzapt zzaptVar2 = zzaz.zza;
            return zzapo.zzbl(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ࠬ\u0002᠌\u0000\u0003᠌\u0001\u0004င\u0002\u0005ဂ\u0003\u0006ခ\u0004\u0007ခ\u0005\b᠌\u0006\tဉ\u0007", new Object[]{"zzb", "zze", zzaptVar, "zzf", zzaptVar2, "zzg", zzaptVar2, "zzh", "zzi", "zzj", "zzk", "zzl", zzaptVar, "zzm"});
        }
        if (i15 == 3) {
            return new zzbf();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzbe(bArr);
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
        synchronized (zzbf.class) {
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
