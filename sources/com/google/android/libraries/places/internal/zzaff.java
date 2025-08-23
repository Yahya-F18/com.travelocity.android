package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaff extends zzapo implements zzaqv {
    private static final zzaff zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzaff zzaffVar = new zzaff();
        zzh = zzaffVar;
        zzapo.zzbk(zzaff.class, zzaffVar);
    }

    private zzaff() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", zzaan.zza, "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzaff();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzafe(bArr);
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
        synchronized (zzaff.class) {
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
}
