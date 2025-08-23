package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakr extends zzapo implements zzaqv {
    private static final zzakr zzh;
    private static volatile zzarb zzi;
    private String zzb = "";
    private int zze;
    private int zzf;
    private boolean zzg;

    static {
        zzakr zzakrVar = new zzakr();
        zzh = zzakrVar;
        zzapo.zzbk(zzakr.class, zzakrVar);
    }

    private zzakr() {
    }

    public static zzakq zza() {
        return (zzakq) zzh.zzbg();
    }

    public static zzakr zzc() {
        return zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u0007", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzakr();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzakq(bArr);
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
        synchronized (zzakr.class) {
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

    public final /* synthetic */ void zzd(String str) {
        this.zzb = str;
    }

    public final /* synthetic */ void zze(int i14) {
        this.zze = i14;
    }

    public final /* synthetic */ void zzf(int i14) {
        this.zzf = i14;
    }

    public final /* synthetic */ void zzg(boolean z14) {
        this.zzg = true;
    }
}
