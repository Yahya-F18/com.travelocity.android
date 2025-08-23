package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafl extends zzapo implements zzaqv {
    private static final zzafl zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze;
    private zzafj zzf;
    private int zzg;

    static {
        zzafl zzaflVar = new zzafl();
        zzh = zzaflVar;
        zzapo.zzbk(zzafl.class, zzaflVar);
    }

    private zzafl() {
    }

    public static zzafk zza() {
        return (zzafk) zzh.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", zzagc.zza, "zzf", "zzg", zzafm.zza});
        }
        if (i15 == 3) {
            return new zzafl();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzafk(bArr);
        }
        if (i15 == 5) {
            return zzh;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzi;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzafl.class) {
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

    public final /* synthetic */ void zzc(zzafj zzafjVar) {
        zzafjVar.getClass();
        this.zzf = zzafjVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zze(int i14) {
        this.zze = i14 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzf(int i14) {
        this.zzg = i14 - 1;
        this.zzb |= 4;
    }
}
