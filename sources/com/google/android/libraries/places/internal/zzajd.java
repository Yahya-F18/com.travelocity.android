package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzajd extends zzapo implements zzaqv {
    private static final zzajd zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private zzajb zzg;
    private zzajj zzh;
    private int zzj;
    private String zze = "";
    private String zzf = "";
    private zzapx zzi = zzapo.zzbq();

    static {
        zzajd zzajdVar = new zzajd();
        zzk = zzajdVar;
        zzapo.zzbk(zzajd.class, zzajdVar);
    }

    private zzajd() {
    }

    public static zzajd zzg() {
        return zzk;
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
            return zzapo.zzbl(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ț\u0006\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i15 == 3) {
            return new zzajd();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzajc(bArr);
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
        synchronized (zzajd.class) {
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

    public final zzajb zzc() {
        zzajb zzajbVar = this.zzg;
        return zzajbVar == null ? zzajb.zzd() : zzajbVar;
    }

    public final zzajj zzd() {
        zzajj zzajjVar = this.zzh;
        return zzajjVar == null ? zzajj.zzd() : zzajjVar;
    }

    public final List zze() {
        return this.zzi;
    }

    public final int zzf() {
        return this.zzj;
    }
}
