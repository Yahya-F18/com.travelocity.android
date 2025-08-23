package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzako extends zzapo implements zzaqv {
    private static final zzako zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze;
    private zzasv zzf;
    private zzars zzg;

    static {
        zzako zzakoVar = new zzako();
        zzh = zzakoVar;
        zzapo.zzbk(zzako.class, zzakoVar);
    }

    private zzako() {
    }

    public final zzakn zza() {
        zzakn zzaknVar;
        switch (this.zze) {
            case 0:
                zzaknVar = zzakn.FUEL_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzaknVar = zzakn.DIESEL;
                break;
            case 2:
                zzaknVar = zzakn.REGULAR_UNLEADED;
                break;
            case 3:
                zzaknVar = zzakn.MIDGRADE;
                break;
            case 4:
                zzaknVar = zzakn.PREMIUM;
                break;
            case 5:
                zzaknVar = zzakn.SP91;
                break;
            case 6:
                zzaknVar = zzakn.SP91_E10;
                break;
            case 7:
                zzaknVar = zzakn.SP92;
                break;
            case 8:
                zzaknVar = zzakn.SP95;
                break;
            case 9:
                zzaknVar = zzakn.SP95_E10;
                break;
            case 10:
                zzaknVar = zzakn.SP98;
                break;
            case 11:
                zzaknVar = zzakn.SP99;
                break;
            case 12:
                zzaknVar = zzakn.SP100;
                break;
            case 13:
                zzaknVar = zzakn.LPG;
                break;
            case 14:
                zzaknVar = zzakn.E80;
                break;
            case 15:
                zzaknVar = zzakn.E85;
                break;
            case 16:
                zzaknVar = zzakn.METHANE;
                break;
            case 17:
                zzaknVar = zzakn.BIO_DIESEL;
                break;
            case 18:
                zzaknVar = zzakn.TRUCK_DIESEL;
                break;
            default:
                zzaknVar = null;
                break;
        }
        return zzaknVar == null ? zzakn.UNRECOGNIZED : zzaknVar;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzako();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzakm(bArr);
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
        synchronized (zzako.class) {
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

    public final zzasv zzc() {
        zzasv zzasvVar = this.zzf;
        return zzasvVar == null ? zzasv.zzf() : zzasvVar;
    }

    public final zzars zzd() {
        zzars zzarsVar = this.zzg;
        return zzarsVar == null ? zzars.zzf() : zzarsVar;
    }
}
