package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzahe extends zzapo implements zzaqv {
    private static final zzahe zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzasr zze;
    private zzasr zzf;

    static {
        zzahe zzaheVar = new zzahe();
        zzg = zzaheVar;
        zzapo.zzbk(zzahe.class, zzaheVar);
    }

    private zzahe() {
    }

    public static zzahd zzd() {
        return (zzahd) zzg.zzbg();
    }

    public static zzahe zze() {
        return zzg;
    }

    public final zzasr zza() {
        zzasr zzasrVar = this.zze;
        return zzasrVar == null ? zzasr.zzf() : zzasrVar;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzahe();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzahd(bArr);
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
        synchronized (zzahe.class) {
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

    public final zzasr zzc() {
        zzasr zzasrVar = this.zzf;
        return zzasrVar == null ? zzasr.zzf() : zzasrVar;
    }

    public final /* synthetic */ void zzf(zzasr zzasrVar) {
        zzasrVar.getClass();
        this.zze = zzasrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(zzasr zzasrVar) {
        zzasrVar.getClass();
        this.zzf = zzasrVar;
        this.zzb |= 2;
    }
}
