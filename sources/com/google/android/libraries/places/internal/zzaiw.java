package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaiw extends zzapo implements zzaqv {
    private static final zzaiw zzf;
    private static volatile zzarb zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzaiw zzaiwVar = new zzaiw();
        zzf = zzaiwVar;
        zzapo.zzbk(zzaiw.class, zzaiwVar);
    }

    private zzaiw() {
    }

    public static zzaiv zza() {
        return (zzaiv) zzf.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzb", zzahe.class, zzajn.class});
        }
        if (i15 == 3) {
            return new zzaiw();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaiv(bArr);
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
        synchronized (zzaiw.class) {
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

    public final /* synthetic */ void zzc(zzahe zzaheVar) {
        zzaheVar.getClass();
        this.zze = zzaheVar;
        this.zzb = 1;
    }

    public final /* synthetic */ void zzd(zzajn zzajnVar) {
        zzajnVar.getClass();
        this.zze = zzajnVar;
        this.zzb = 2;
    }
}
