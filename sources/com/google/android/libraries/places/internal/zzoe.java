package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzoe implements zzod {
    @Override // com.google.android.libraries.places.internal.zzod
    public final StackTraceElement zza(Class cls, int i14) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = cls.getName();
        int i15 = 3;
        boolean z14 = false;
        while (true) {
            if (i15 >= stackTrace.length) {
                i15 = -1;
                break;
            }
            if (stackTrace[i15].getClassName().equals(name)) {
                z14 = true;
            } else {
                if (z14) {
                    break;
                }
                z14 = false;
            }
            i15++;
        }
        if (i15 != -1) {
            return stackTrace[i15];
        }
        return null;
    }
}
