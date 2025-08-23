package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasr extends zzapo implements zzaqv {
    private static final zzasr zzf;
    private static volatile zzarb zzg;
    private double zzb;
    private double zze;

    static {
        zzasr zzasrVar = new zzasr();
        zzf = zzasrVar;
        zzapo.zzbk(zzasr.class, zzasrVar);
    }

    private zzasr() {
    }

    public static zzasq zze() {
        return (zzasq) zzf.zzbg();
    }

    public static zzasr zzf() {
        return zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"zzb", "zze"});
        }
        if (i15 == 3) {
            return new zzasr();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzasq(bArr);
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
        synchronized (zzasr.class) {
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

    public final double zzc() {
        return this.zzb;
    }

    public final double zzd() {
        return this.zze;
    }

    public final /* synthetic */ void zzg(double d14) {
        this.zzb = d14;
    }

    public final /* synthetic */ void zzh(double d14) {
        this.zze = d14;
    }
}
