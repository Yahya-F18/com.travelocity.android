package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzajj extends zzapo implements zzaqv {
    private static final zzajj zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzajb zze;
    private zzajb zzf;

    static {
        zzajj zzajjVar = new zzajj();
        zzg = zzajjVar;
        zzapo.zzbk(zzajj.class, zzajjVar);
    }

    private zzajj() {
    }

    public static zzajj zzd() {
        return zzg;
    }

    public final zzajb zza() {
        zzajb zzajbVar = this.zze;
        return zzajbVar == null ? zzajb.zzd() : zzajbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzajj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaji(bArr);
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
        synchronized (zzajj.class) {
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

    public final zzajb zzc() {
        zzajb zzajbVar = this.zzf;
        return zzajbVar == null ? zzajb.zzd() : zzajbVar;
    }
}
