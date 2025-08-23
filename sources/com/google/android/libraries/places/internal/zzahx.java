package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzahx extends zzapo implements zzaqv {
    private static final zzahx zzu;
    private static volatile zzarb zzv;
    private int zzb;
    private int zze;
    private zzahh zzf;
    private zzahh zzg;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private zzahh zzn;
    private zzahj zzo;
    private zzahn zzp;
    private int zzq;
    private int zzr;
    private zzahl zzs;
    private byte zzt = 2;
    private zzapx zzh = zzapo.zzbq();

    static {
        zzahx zzahxVar = new zzahx();
        zzu = zzahxVar;
        zzapo.zzbk(zzahx.class, zzahxVar);
    }

    private zzahx() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzt);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzu, "\u0004\u000f\u0000\u0001\u0002\u0010\u000f\u0000\u0001\u0001\u0002ᔄ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005\u001b\u0006င\u0003\u0007င\u0004\bင\u0005\tင\u0006\nင\u0007\u000bဉ\b\fဉ\t\rဉ\n\u000eင\u000b\u000fင\f\u0010ဉ\r", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzahv.class, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i15 == 3) {
            return new zzahx();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzahw(bArr);
        }
        if (i15 == 5) {
            return zzu;
        }
        if (i15 != 6) {
            this.zzt = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzv;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzahx.class) {
            try {
                zzapkVar = zzv;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzu);
                    zzv = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
