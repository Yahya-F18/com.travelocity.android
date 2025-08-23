package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafj extends zzapo implements zzaqv {
    private static final zzafj zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        zzafj zzafjVar = new zzafj();
        zzi = zzafjVar;
        zzapo.zzbk(zzafj.class, zzafjVar);
    }

    private zzafj() {
    }

    public static zzafi zza() {
        return (zzafi) zzi.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzafj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzafi(bArr);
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
        synchronized (zzafj.class) {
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

    public final /* synthetic */ void zzc(boolean z14) {
        this.zzb |= 1;
        this.zze = z14;
    }

    public final /* synthetic */ void zzd(boolean z14) {
        this.zzb |= 2;
        this.zzf = z14;
    }

    public final /* synthetic */ void zze(boolean z14) {
        this.zzb |= 4;
        this.zzg = z14;
    }

    public final /* synthetic */ void zzf(boolean z14) {
        this.zzb |= 8;
        this.zzh = z14;
    }
}
