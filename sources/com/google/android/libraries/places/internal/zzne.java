package com.google.android.libraries.places.internal;

import android.os.Build;
import dalvik.system.VMStack;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzne extends zzna {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zzmz zzc;

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    final class zza {
        public static boolean zza() {
            return zzne.zzp();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z14 = true;
        if (str != null && !"robolectric".equals(str)) {
            z14 = false;
        }
        zzb = z14;
        zzc = new zzmz() { // from class: com.google.android.libraries.places.internal.zzne.1
            @Override // com.google.android.libraries.places.internal.zzmz
            public String zza(Class cls) {
                StackTraceElement stackTraceElementZza;
                if (zzne.zza) {
                    try {
                        if (cls.equals(zzne.zzr())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!zzne.zzb || (stackTraceElementZza = zznz.zza(cls, 1)) == null) {
                    return null;
                }
                return stackTraceElementZza.getClassName();
            }

            @Override // com.google.android.libraries.places.internal.zzmz
            public zzmg zzb(Class<?> cls, int i14) {
                return zzmg.zza;
            }
        };
    }

    public static boolean zzp() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> zzr() {
        return VMStack.getStackClass2();
    }

    @Override // com.google.android.libraries.places.internal.zzna
    public zzmz zzc() {
        return zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzna
    public zzml zze(String str) {
        return zzni.zzb(str);
    }

    @Override // com.google.android.libraries.places.internal.zzna
    public zznn zzg() {
        return zznj.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzna
    public String zzn() {
        return "platform: Android";
    }
}
