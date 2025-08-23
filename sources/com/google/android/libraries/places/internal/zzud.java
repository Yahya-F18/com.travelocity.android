package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzud extends zzapo implements zzaqv {
    private static final zzud zzq;
    private static volatile zzarb zzr;
    private int zzb;
    private zzapw zze = zzapo.zzbp();
    private zzapw zzf = zzapo.zzbp();
    private zzapw zzg = zzapo.zzbp();
    private zzapw zzh = zzapo.zzbp();
    private zzapw zzi = zzapo.zzbp();
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private zzts zzo;
    private int zzp;

    static {
        zzud zzudVar = new zzud();
        zzq = zzudVar;
        zzapo.zzbk(zzud.class, zzudVar);
    }

    private zzud() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzq, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0005\u0000\u0001\u0014\u0002\u0014\u0003\u0014\u0004\u0014\u0005\u0014\u0006င\u0000\u0007᠌\u0001\b᠌\u0002\t᠌\u0003\nင\u0004\u000bဉ\u0005\fင\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzuc.zza, "zzl", zzub.zza, "zzm", zztz.zza, "zzn", "zzo", "zzp"});
        }
        if (i15 == 3) {
            return new zzud();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzua(bArr);
        }
        if (i15 == 5) {
            return zzq;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzr;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzud.class) {
            try {
                zzapkVar = zzr;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzq);
                    zzr = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
