package com.google.android.gms.internal.fido;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
final class zzfo implements zzfn {
    @Override // com.google.android.gms.internal.fido.zzfn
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
