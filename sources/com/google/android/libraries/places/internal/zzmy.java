package com.google.android.libraries.places.internal;

import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzmy {
    private static final zzna zza = zzb(zzna.zzd);

    private static zzna zzb(String[] strArr) {
        zzne zzneVar;
        try {
            zzneVar = zznf.zza;
        } catch (NoClassDefFoundError unused) {
            zzneVar = null;
        }
        if (zzneVar != null) {
            return zzneVar;
        }
        StringBuilder sb4 = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzna) Class.forName(str).getConstructor(null).newInstance(null);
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
