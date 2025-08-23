package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaeg extends zzapo implements zzaqv {
    private static final zzaeg zze;
    private static volatile zzarb zzf;
    private zzapx zzb = zzapo.zzbq();

    static {
        zzaeg zzaegVar = new zzaeg();
        zze = zzaegVar;
        zzapo.zzbk(zzaeg.class, zzaegVar);
    }

    private zzaeg() {
    }

    public static zzaef zza() {
        return (zzaef) zze.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i15 == 3) {
            return new zzaeg();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaef(bArr);
        }
        if (i15 == 5) {
            return zze;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzf;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaeg.class) {
            try {
                zzapkVar = zzf;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zze);
                    zzf = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzapx zzapxVar = this.zzb;
        if (!zzapxVar.zza()) {
            this.zzb = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzb);
    }
}
