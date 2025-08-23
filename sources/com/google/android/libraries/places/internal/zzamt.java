package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzamt extends zzapo implements zzaqv {
    private static final zzamt zzn;
    private static volatile zzarb zzo;
    private int zzb;
    private zzast zzg;
    private zzast zzh;
    private double zzi;
    private zzair zzj;
    private zzars zzk;
    private String zze = "";
    private String zzf = "";
    private String zzl = "";
    private String zzm = "";

    static {
        zzamt zzamtVar = new zzamt();
        zzn = zzamtVar;
        zzapo.zzbk(zzamt.class, zzamtVar);
    }

    private zzamt() {
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzn, "\u0000\t\u0000\u0001\u0001\u0010\t\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0007\u0000\tဉ\u0000\fဉ\u0001\rဉ\u0002\u000eဉ\u0003\u000fȈ\u0010Ȉ", new Object[]{"zzb", "zze", "zzf", "zzi", "zzg", "zzh", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i15 == 3) {
            return new zzamt();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzams(bArr);
        }
        if (i15 == 5) {
            return zzn;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzo;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzamt.class) {
            try {
                zzapkVar = zzo;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzn);
                    zzo = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final boolean zzc() {
        return (this.zzb & 1) != 0;
    }

    public final zzast zzd() {
        zzast zzastVar = this.zzg;
        return zzastVar == null ? zzast.zze() : zzastVar;
    }

    public final boolean zze() {
        return (this.zzb & 2) != 0;
    }

    public final zzast zzf() {
        zzast zzastVar = this.zzh;
        return zzastVar == null ? zzast.zze() : zzastVar;
    }

    public final double zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return (this.zzb & 4) != 0;
    }

    public final zzair zzi() {
        zzair zzairVar = this.zzj;
        return zzairVar == null ? zzair.zze() : zzairVar;
    }

    public final boolean zzj() {
        return (this.zzb & 8) != 0;
    }

    public final zzars zzk() {
        zzars zzarsVar = this.zzk;
        return zzarsVar == null ? zzars.zzf() : zzarsVar;
    }
}
