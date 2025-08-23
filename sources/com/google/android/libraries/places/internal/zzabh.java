package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzabh extends zzapo implements zzaqv {
    private static final zzabh zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzabh zzabhVar = new zzabh();
        zzg = zzabhVar;
        zzapo.zzbk(zzabh.class, zzabhVar);
    }

    private zzabh() {
    }

    public static zzabg zza() {
        return (zzabg) zzg.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzabh();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzabg(bArr);
        }
        if (i15 == 5) {
            return zzg;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzh;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzabh.class) {
            try {
                zzapkVar = zzh;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzg);
                    zzh = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(int i14) {
        this.zzb |= 1;
        this.zze = 1;
    }

    public final /* synthetic */ void zzd(int i14) {
        this.zzb |= 2;
        this.zzf = i14;
    }
}
