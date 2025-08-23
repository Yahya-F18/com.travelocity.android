package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzamx extends zzapo implements zzaqv {
    private static final zzamx zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private zzasr zze;
    private int zzf;
    private zzamv zzg;
    private int zzh;

    static {
        zzamx zzamxVar = new zzamx();
        zzi = zzamxVar;
        zzapo.zzbk(zzamx.class, zzamxVar);
    }

    private zzamx() {
    }

    public static zzamw zza() {
        return (zzamw) zzi.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzamx();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzamw(bArr);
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
        synchronized (zzamx.class) {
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

    public final /* synthetic */ void zzc(zzasr zzasrVar) {
        zzasrVar.getClass();
        this.zze = zzasrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzd(zzamv zzamvVar) {
        zzamvVar.getClass();
        this.zzg = zzamvVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzf(int i14) {
        this.zzf = i14 - 2;
    }

    public final /* synthetic */ void zzg(int i14) {
        this.zzh = i14 - 2;
    }
}
