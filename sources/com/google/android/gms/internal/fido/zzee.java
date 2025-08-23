package com.google.android.gms.internal.fido;

import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
final class zzee {
    private static final zzeg zza = zzb(zzeg.zzd);

    private static zzeg zzb(String[] strArr) {
        zzeg zzegVarZza;
        try {
            zzegVarZza = zzeh.zza();
        } catch (NoClassDefFoundError unused) {
            zzegVarZza = null;
        }
        if (zzegVarZza != null) {
            return zzegVarZza;
        }
        StringBuilder sb4 = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzeg) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th4) {
                th = th4;
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb4.append('\n');
                sb4.append(str);
                sb4.append(": ");
                sb4.append(th);
            }
        }
        throw new IllegalStateException(sb4.insert(0, "No logging platforms found:").toString());
    }
}
