package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakg extends zzapo implements zzaqv {
    private static final zzakg zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private int zze;
    private double zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzars zzj;

    static {
        zzakg zzakgVar = new zzakg();
        zzk = zzakgVar;
        zzapo.zzbk(zzakg.class, zzakgVar);
    }

    private zzakg() {
    }

    public final zzakk zza() {
        zzakk zzakkVar;
        switch (this.zze) {
            case 0:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_OTHER;
                break;
            case 2:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_J1772;
                break;
            case 3:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_TYPE_2;
                break;
            case 4:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_CHADEMO;
                break;
            case 5:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                break;
            case 6:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                break;
            case 7:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_TESLA;
                break;
            case 8:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                break;
            case 9:
                zzakkVar = zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                break;
            default:
                zzakkVar = null;
                break;
        }
        return zzakkVar == null ? zzakk.UNRECOGNIZED : zzakkVar;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0002\u0000\u0003\u0004\u0004င\u0000\u0005င\u0001\u0006ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i15 == 3) {
            return new zzakg();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzakf(bArr);
        }
        if (i15 == 5) {
            return zzk;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzl;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzakg.class) {
            try {
                zzapkVar = zzl;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzk);
                    zzl = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final double zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return (this.zzb & 1) != 0;
    }

    public final int zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        return (this.zzb & 2) != 0;
    }

    public final int zzh() {
        return this.zzi;
    }

    public final boolean zzi() {
        return (this.zzb & 4) != 0;
    }

    public final zzars zzj() {
        zzars zzarsVar = this.zzj;
        return zzarsVar == null ? zzars.zzf() : zzarsVar;
    }
}
