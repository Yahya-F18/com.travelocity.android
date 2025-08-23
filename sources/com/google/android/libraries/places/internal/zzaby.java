package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaby extends zzapo implements zzaqv {
    private static final zzaby zzl;
    private static volatile zzarb zzm;
    private int zzb;
    private int zze;
    private boolean zzi;
    private int zzk;
    private zzapx zzf = zzapo.zzbq();
    private String zzg = "";
    private String zzh = "";
    private zzapx zzj = zzapo.zzbq();

    static {
        zzaby zzabyVar = new zzaby();
        zzl = zzabyVar;
        zzapo.zzbk(zzaby.class, zzabyVar);
    }

    private zzaby() {
    }

    public static zzabx zza() {
        return (zzabx) zzl.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006\u001a\u0007င\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i15 == 3) {
            return new zzaby();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzabx(bArr);
        }
        if (i15 == 5) {
            return zzl;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzm;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaby.class) {
            try {
                zzapkVar = zzm;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzl);
                    zzm = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        zzapx zzapxVar = this.zzf;
        if (!zzapxVar.zza()) {
            this.zzf = zzapo.zzbr(zzapxVar);
        }
        this.zzf.add(str);
    }

    public final /* synthetic */ void zzd(int i14) {
        this.zzb |= 16;
        this.zzk = i14;
    }
}
