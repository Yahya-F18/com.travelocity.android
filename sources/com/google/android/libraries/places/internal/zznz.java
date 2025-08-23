package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zznz {
    private static final String[] zza = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    private static final zzod zzb;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.libraries.places.internal.zzod] */
    static {
        zzoe zzoeVar;
        int i14 = 0;
        while (true) {
            if (i14 >= 2) {
                zzoeVar = new zzoe();
                break;
            }
            zzoeVar = null;
            try {
                zzoeVar = (zzod) Class.forName(zza[i14]).asSubclass(zzod.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (zzoeVar != null) {
                break;
            } else {
                i14++;
            }
        }
        zzb = zzoeVar;
    }

    public static StackTraceElement zza(Class cls, int i14) {
        zzoa.zza(cls, "target");
        return zzb.zza(cls, 2);
    }
}
