package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaci extends zzapo implements zzaqv {
    private static final zzaci zzl;
    private static volatile zzarb zzm;
    private int zzb;
    private zzta zzf;
    private byte zzk = 2;
    private String zze = "";
    private String zzg = "";
    private zzapx zzh = zzapo.zzbq();
    private String zzi = "";
    private String zzj = "";

    static {
        zzaci zzaciVar = new zzaci();
        zzl = zzaciVar;
        zzapo.zzbk(zzaci.class, zzaciVar);
    }

    private zzaci() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzl, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဈ\u0002\u0004\u001a\u0005ဈ\u0003\u0006ဈ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i15 == 3) {
            return new zzaci();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzach(bArr);
        }
        if (i15 == 5) {
            return zzl;
        }
        if (i15 != 6) {
            this.zzk = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzm;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaci.class) {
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
}
