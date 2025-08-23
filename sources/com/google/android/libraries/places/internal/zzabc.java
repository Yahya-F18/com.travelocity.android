package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzabc extends zzapo implements zzaqv {
    private static final zzabc zzf;
    private static volatile zzarb zzg;
    private int zzb;
    private int zze;

    static {
        zzabc zzabcVar = new zzabc();
        zzf = zzabcVar;
        zzapo.zzbk(zzabc.class, zzabcVar);
    }

    private zzabc() {
    }

    public static zzabb zza() {
        return (zzabb) zzf.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zze"});
        }
        if (i15 == 3) {
            return new zzabc();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzabb(bArr);
        }
        if (i15 == 5) {
            return zzf;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzg;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzabc.class) {
            try {
                zzapkVar = zzg;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzf);
                    zzg = zzapkVar;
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
}
