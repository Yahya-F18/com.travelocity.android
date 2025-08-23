package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzanm extends zzapo implements zzaqv {
    private static final zzanm zzg;
    private static volatile zzarb zzh;
    private double zzb;
    private zzapv zze = zzapo.zzbn();
    private zzapx zzf = zzapo.zzbq();

    static {
        zzanm zzanmVar = new zzanm();
        zzg = zzanmVar;
        zzapo.zzbk(zzanm.class, zzanmVar);
    }

    private zzanm() {
    }

    public static zzanl zza() {
        return (zzanl) zzg.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u0000\u0002,\u0003Ț", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzanm();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzanl(bArr);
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
        synchronized (zzanm.class) {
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
        this.zzb = d14;
    }

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzapv zzapvVar = this.zze;
        if (!zzapvVar.zza()) {
            this.zze = zzapo.zzbo(zzapvVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zze.zzh(((zzakk) it.next()).zza());
        }
    }
}
