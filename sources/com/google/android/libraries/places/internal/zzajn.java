package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzajn extends zzapo implements zzaqv {
    private static final zzajn zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzasr zze;
    private double zzf;

    static {
        zzajn zzajnVar = new zzajn();
        zzg = zzajnVar;
        zzapo.zzbk(zzajn.class, zzajnVar);
    }

    private zzajn() {
    }

    public static zzajm zza() {
        return (zzajm) zzg.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0000", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzajn();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzajm(bArr);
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
        synchronized (zzajn.class) {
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

    public final /* synthetic */ void zzc(zzasr zzasrVar) {
        zzasrVar.getClass();
        this.zze = zzasrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzd(double d14) {
        this.zzf = d14;
    }
}
