package com.google.android.libraries.places.internal;

import java.text.MessageFormat;
import java.util.logging.Level;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazf extends zzatj {
    private final zzazg zza;

    public zzazf(zzazg zzazgVar, zzbkd zzbkdVar) {
        this.zza = (zzazg) C52609q.m165297r(zzazgVar, "tracer");
    }

    public static void zzc(zzavg zzavgVar, int i14, String str) {
        Level levelZzf = zzf(i14);
        if (zzazg.zza.isLoggable(levelZzf)) {
            zzazg.zzc(zzavgVar, levelZzf, str);
        }
    }

    public static void zzd(zzavg zzavgVar, int i14, String str, Object... objArr) {
        Level levelZzf = zzf(2);
        if (zzazg.zza.isLoggable(levelZzf)) {
            zzazg.zzc(zzavgVar, levelZzf, MessageFormat.format(str, objArr));
        }
    }

    private final boolean zze(int i14) {
        if (i14 == 1) {
            return false;
        }
        this.zza.zzb();
        return false;
    }

    private static Level zzf(int i14) {
        int i15 = i14 - 1;
        return i15 != 1 ? (i15 == 2 || i15 == 3) ? Level.FINE : Level.FINEST : Level.FINER;
    }

    @Override // com.google.android.libraries.places.internal.zzatj
    public final void zza(int i14, String str) {
        zzc(this.zza.zzd(), i14, str);
        zze(i14);
    }

    @Override // com.google.android.libraries.places.internal.zzatj
    public final void zzb(int i14, String str, Object... objArr) {
        Level levelZzf = zzf(i14);
        zze(i14);
        zza(i14, zzazg.zza.isLoggable(levelZzf) ? MessageFormat.format(str, objArr) : null);
    }
}
