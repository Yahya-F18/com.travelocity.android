package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public class zzjt {
    static final zzjt zza = new zzjt(true);
    private static volatile boolean zzb = false;
    private static volatile zzjt zzc;
    private final Map<zza, zzkg.zzd<?, ?>> zzd;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static final class zza {
        private final Object zza;
        private final int zzb;

        public zza(Object obj, int i14) {
            this.zza = obj;
            this.zzb = i14;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.zzb;
        }
    }

    public zzjt() {
        this.zzd = new HashMap();
    }

    public static zzjt zza() {
        zzjt zzjtVar = zzc;
        if (zzjtVar != null) {
            return zzjtVar;
        }
        synchronized (zzjt.class) {
            try {
                zzjt zzjtVar2 = zzc;
                if (zzjtVar2 != null) {
                    return zzjtVar2;
                }
                zzjt zzjtVarZza = zzkf.zza(zzjt.class);
                zzc = zzjtVarZza;
                return zzjtVarZza;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    private zzjt(boolean z14) {
        this.zzd = Collections.EMPTY_MAP;
    }

    public final <ContainingType extends zzlm> zzkg.zzd<ContainingType, ?> zza(ContainingType containingtype, int i14) {
        return (zzkg.zzd) this.zzd.get(new zza(containingtype, i14));
    }
}
