package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafy extends zzapo implements zzaqv {
    private static final zzafy zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzafy zzafyVar = new zzafy();
        zzh = zzafyVar;
        zzapo.zzbk(zzafy.class, zzafyVar);
    }

    private zzafy() {
    }

    public static zzafx zza() {
        return (zzafx) zzh.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzafy();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzafx(bArr);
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
        synchronized (zzafy.class) {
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

    public final /* synthetic */ void zzc(int i14) {
        this.zzb |= 1;
        this.zze = i14;
    }

    public final /* synthetic */ void zzd(int i14) {
        this.zzb |= 2;
        this.zzf = i14;
    }

    public final /* synthetic */ void zze(int i14) {
        this.zzb |= 4;
        this.zzg = i14;
    }
}
