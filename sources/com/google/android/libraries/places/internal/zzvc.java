package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzvc extends zzapo implements zzaqv {
    private static final zzvc zzA;
    private static volatile zzarb zzB;
    private int zzb;
    private long zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private int zzp;
    private long zzq;
    private zzud zzr;
    private long zzs;
    private zzwa zzv;
    private zzwa zzw;
    private zztu zzz;
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzt = zzapo.zzbq();
    private zzapx zzu = zzapo.zzbq();
    private zzapx zzx = zzapo.zzbq();
    private zzapx zzy = zzapo.zzbq();

    static {
        zzvc zzvcVar = new zzvc();
        zzA = zzvcVar;
        zzapo.zzbk(zzvc.class, zzvcVar);
    }

    private zzvc() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzA, "\u0001\u0016\u0000\u0001\u0001\u0019\u0016\u0000\u0006\u0000\u0001စ\u0000\u0003\u001b\u0004\u001b\u0005ဂ\u0001\u0006ဂ\u0002\u0007ဂ\u0003\bင\u0004\tင\u0005\nဂ\u0006\u000bဂ\u0007\fင\b\rင\t\u000eဂ\n\u000fဉ\u000b\u0010ဂ\f\u0011\u001b\u0012\u001b\u0013ဉ\r\u0014ဉ\u000e\u0015\u001b\u0016\u001b\u0019ဉ\u000f", new Object[]{"zzb", "zze", "zzf", zzvj.class, "zzg", zzvl.class, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", zzvt.class, "zzu", zzvt.class, "zzv", "zzw", "zzx", zzva.class, "zzy", zzva.class, "zzz"});
        }
        if (i15 == 3) {
            return new zzvc();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzvb(bArr);
        }
        if (i15 == 5) {
            return zzA;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzB;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzvc.class) {
            try {
                zzapkVar = zzB;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzA);
                    zzB = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
