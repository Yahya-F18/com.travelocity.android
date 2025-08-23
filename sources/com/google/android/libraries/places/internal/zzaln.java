package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaln extends zzapo implements zzaqv {
    private static final zzaln zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private zzast zze;
    private zzast zzg;
    private zzamr zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zzaln zzalnVar = new zzaln();
        zzj = zzalnVar;
        zzapo.zzbk(zzaln.class, zzalnVar);
    }

    private zzaln() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004Ȉ\u0005Ȉ", new Object[]{"zzb", "zze", "zzg", "zzi", "zzf", "zzh"});
        }
        if (i15 == 3) {
            return new zzaln();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzalm(bArr);
        }
        if (i15 == 5) {
            return zzj;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzk;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaln.class) {
            try {
                zzapkVar = zzk;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzj);
                    zzk = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
