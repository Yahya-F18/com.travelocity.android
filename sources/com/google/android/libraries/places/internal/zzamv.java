package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzamv extends zzapo implements zzaqv {
    private static final zzamv zzh;
    private static volatile zzarb zzi;
    private boolean zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;

    static {
        zzamv zzamvVar = new zzamv();
        zzh = zzamvVar;
        zzapo.zzbk(zzamv.class, zzamvVar);
    }

    private zzamv() {
    }

    public static zzamu zza() {
        return (zzamu) zzh.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzamv();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzamu(bArr);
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
        synchronized (zzamv.class) {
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

    public final /* synthetic */ void zzc(boolean z14) {
        this.zzb = z14;
    }

    public final /* synthetic */ void zzd(boolean z14) {
        this.zze = z14;
    }

    public final /* synthetic */ void zze(boolean z14) {
        this.zzf = z14;
    }

    public final /* synthetic */ void zzf(boolean z14) {
        this.zzg = z14;
    }
}
