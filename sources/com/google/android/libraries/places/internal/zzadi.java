package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadi extends zzapo implements zzaqv {
    private static final zzadi zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private zzapx zze = zzapo.zzbq();
    private int zzf;
    private int zzg;
    private zzaeg zzh;

    static {
        zzadi zzadiVar = new zzadi();
        zzi = zzadiVar;
        zzapo.zzbk(zzadi.class, zzadiVar);
    }

    private zzadi() {
    }

    public static zzadh zza() {
        return (zzadh) zzi.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002᠌\u0000\u0003ဋ\u0001\u0004ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzabd.zza, "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzadi();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzadh(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadi.class) {
            try {
                zzapkVar = zzj;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzi);
                    zzj = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(int i14) {
        this.zzb |= 2;
        this.zzg = 1;
    }

    public final /* synthetic */ void zzd(zzaeg zzaegVar) {
        zzaegVar.getClass();
        this.zzh = zzaegVar;
        this.zzb |= 4;
    }
}
