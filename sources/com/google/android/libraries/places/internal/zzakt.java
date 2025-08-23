package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakt extends zzapo implements zzaqv {
    private static final zzakt zzh;
    private static volatile zzarb zzi;
    private String zzb = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        zzakt zzaktVar = new zzakt();
        zzh = zzaktVar;
        zzapo.zzbk(zzakt.class, zzaktVar);
    }

    private zzakt() {
    }

    public static zzaks zza() {
        return (zzaks) zzh.zzbg();
    }

    public static zzakt zzc() {
        return zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzakt();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaks(bArr);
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
        synchronized (zzakt.class) {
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

    public final /* synthetic */ void zzd(String str) {
        this.zzb = str;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zze = str;
    }

    public final /* synthetic */ void zzf(String str) {
        this.zzf = str;
    }

    public final /* synthetic */ void zzg(String str) {
        str.getClass();
        this.zzg = str;
    }
}
