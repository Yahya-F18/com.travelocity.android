package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzans extends zzapo implements zzaqv {
    private static final zzans zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private zzamm zze;
    private int zzf;
    private zzaox zzg;
    private zzaox zzh;
    private int zzi;

    static {
        zzans zzansVar = new zzans();
        zzj = zzansVar;
        zzapo.zzbk(zzans.class, zzansVar);
    }

    private zzans() {
    }

    public static zzanr zza() {
        return (zzanr) zzj.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005င\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i15 == 3) {
            return new zzans();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzanr(bArr);
        }
        if (i15 == 5) {
            return zzj;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzk;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzans.class) {
            try {
                zzapkVar = zzk;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzj);
                    zzk = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(zzamm zzammVar) {
        zzammVar.getClass();
        this.zze = zzammVar;
        this.zzb |= 1;
    }
}
