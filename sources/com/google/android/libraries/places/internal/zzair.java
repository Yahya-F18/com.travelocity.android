package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzair extends zzapo implements zzaqv {
    private static final zzair zzg;
    private static volatile zzarb zzh;
    private String zzb = "";
    private String zze = "";
    private String zzf = "";

    static {
        zzair zzairVar = new zzair();
        zzg = zzairVar;
        zzapo.zzbk(zzair.class, zzairVar);
    }

    private zzair() {
    }

    public static zzair zze() {
        return zzg;
    }

    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzair();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaiq(bArr);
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
        synchronized (zzair.class) {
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

    public final String zzc() {
        return this.zze;
    }

    public final String zzd() {
        return this.zzf;
    }
}
