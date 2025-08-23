package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadp extends zzapo implements zzaqv {
    private static final zzadp zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private zzaby zze;
    private int zzf;
    private int zzg;
    private zzaeg zzh;

    static {
        zzadp zzadpVar = new zzadp();
        zzi = zzadpVar;
        zzapo.zzbk(zzadp.class, zzadpVar);
    }

    private zzadp() {
    }

    public static zzadn zza() {
        return (zzadn) zzi.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003င\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", zzado.zza, "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzadp();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzadn(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadp.class) {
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

    public final /* synthetic */ void zzc(int i14) {
        this.zzb |= 4;
        this.zzg = i14;
    }

    public final /* synthetic */ void zzd(zzaeg zzaegVar) {
        zzaegVar.getClass();
        this.zzh = zzaegVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzf(int i14) {
        this.zzf = i14 - 1;
        this.zzb |= 2;
    }
}
