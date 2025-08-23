package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaj extends zzapo implements zzaqv {
    private static final zzaj zzv;
    private static volatile zzarb zzw;
    private int zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private float zzi;
    private boolean zzj;
    private zzapx zzk = zzapo.zzbq();
    private zzapx zzl = zzapo.zzbq();
    private zzapx zzm = zzapo.zzbq();
    private zzapx zzn = zzapo.zzbq();
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private long zzu;

    static {
        zzaj zzajVar = new zzaj();
        zzv = zzajVar;
        zzapo.zzbk(zzaj.class, zzajVar);
    }

    private zzaj() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzv, "\u0004\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0004\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006ဇ\u0005\u0007\u001a\b\u001b\t\u001b\nင\u0006\u000bဂ\f\fင\u000b\rင\u0007\u000eင\b\u000fင\t\u0010င\n\u0011\u001b", new Object[]{"zzb", "zze", zzap.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzl", "zzm", zzao.class, "zzn", zzao.class, "zzo", "zzu", "zzt", "zzp", "zzq", "zzr", "zzs", "zzk", zzbu.class});
        }
        if (i15 == 3) {
            return new zzaj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzai(bArr);
        }
        if (i15 == 5) {
            return zzv;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzw;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaj.class) {
            try {
                zzapkVar = zzw;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzv);
                    zzw = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
