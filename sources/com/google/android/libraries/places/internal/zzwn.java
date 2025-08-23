package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzwn extends zzapo implements zzaqv {
    private static final zzwn zzm;
    private static volatile zzarb zzn;
    private int zzb;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzl;
    private String zze = "";
    private zzapx zzk = zzapo.zzbq();

    static {
        zzwn zzwnVar = new zzwn();
        zzm = zzwnVar;
        zzapo.zzbk(zzwn.class, zzwnVar);
    }

    private zzwn() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007\u001b\bင\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzwk.class, "zzl"});
        }
        if (i15 == 3) {
            return new zzwn();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzwm(bArr);
        }
        if (i15 == 5) {
            return zzm;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzn;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzwn.class) {
            try {
                zzapkVar = zzn;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzm);
                    zzn = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
