package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbom {
    public static final /* synthetic */ int zza = 0;

    static {
        Object obj;
        Class<?> cls;
        zzbok zzbokVar;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th4) {
            obj = th4;
            cls = null;
        }
        if (cls != null) {
            try {
                zzbokVar = (zzbok) cls.asSubclass(zzbok.class).getConstructor(zzbon.class).newInstance(zzbok.zza);
            } catch (Throwable th5) {
                obj = th5;
            }
        } else {
            zzbokVar = null;
        }
        if (zzbokVar == null) {
            new zzbok(zzbok.zza);
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, zzbom.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private zzbom() {
    }

    public static zzbon zza(String str) {
        return zzbok.zza;
    }

    public static zzbol zzb() {
        return zzbok.zzb;
    }
}
