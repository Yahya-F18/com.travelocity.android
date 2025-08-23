package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzang extends zzapo implements zzaqv {
    private static final zzang zzf;
    private static volatile zzarb zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzang zzangVar = new zzang();
        zzf = zzangVar;
        zzapo.zzbk(zzang.class, zzangVar);
    }

    private zzang() {
    }

    public static zzanf zza() {
        return (zzanf) zzf.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003Ȼ\u0000\u0004<\u0000\u0005Ȼ\u0000", new Object[]{"zze", "zzb", zzakv.class, zzajn.class, zzane.class});
        }
        if (i15 == 3) {
            return new zzang();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzanf(bArr);
        }
        if (i15 == 5) {
            return zzf;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzg;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzang.class) {
            try {
                zzapkVar = zzg;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzf);
                    zzg = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(zzajn zzajnVar) {
        zzajnVar.getClass();
        this.zze = zzajnVar;
        this.zzb = 2;
    }
}
