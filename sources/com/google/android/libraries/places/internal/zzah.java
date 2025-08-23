package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzah extends zzapo implements zzaqv {
    private static final zzah zzo;
    private static volatile zzarb zzp;
    private int zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;

    static {
        zzah zzahVar = new zzah();
        zzo = zzahVar;
        zzapo.zzbk(zzah.class, zzahVar);
    }

    private zzah() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nင\t", new Object[]{"zzb", "zze", zzag.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i15 == 3) {
            return new zzah();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaf(bArr);
        }
        if (i15 == 5) {
            return zzo;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzp;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzah.class) {
            try {
                zzapkVar = zzp;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzo);
                    zzp = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
