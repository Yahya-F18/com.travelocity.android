package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaev extends zzapo implements zzaqv {
    private static final zzaev zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private double zze;
    private zzapv zzf = zzapo.zzbn();

    static {
        zzaev zzaevVar = new zzaev();
        zzg = zzaevVar;
        zzapo.zzbk(zzaev.class, zzaevVar);
    }

    private zzaev() {
    }

    public static zzaeu zza() {
        return (zzaeu) zzg.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001က\u0000\u0002ࠬ", new Object[]{"zzb", "zze", "zzf", zzaat.zza});
        }
        if (i15 == 3) {
            return new zzaev();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaeu(bArr);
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
        synchronized (zzaev.class) {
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

    public final /* synthetic */ void zzc(double d14) {
        this.zzb |= 1;
        this.zze = d14;
    }

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzapv zzapvVar = this.zzf;
        if (!zzapvVar.zza()) {
            this.zzf = zzapo.zzbo(zzapvVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzf.zzh(((zzaau) it.next()).zza());
        }
    }
}
