package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.HttpUrl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzgl {
    private static final AtomicReference<String[]> zza = new AtomicReference<>();
    private static final AtomicReference<String[]> zzb = new AtomicReference<>();
    private static final AtomicReference<String[]> zzc = new AtomicReference<>();
    private final zzgk zzd;

    public zzgl(zzgk zzgkVar) {
        this.zzd = zzgkVar;
    }

    private final String zza(Object[] objArr) {
        if (objArr == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[");
        for (Object obj : objArr) {
            String strZza = obj instanceof Bundle ? zza((Bundle) obj) : String.valueOf(obj);
            if (strZza != null) {
                if (sb4.length() != 1) {
                    sb4.append(", ");
                }
                sb4.append(strZza);
            }
        }
        sb4.append("]");
        return sb4.toString();
    }

    public final String zzb(String str) {
        if (str == null) {
            return null;
        }
        return !this.zzd.zza() ? str : zza(str, zzjo.zzb, zzjo.zza, zzb);
    }

    public final String zzc(String str) {
        if (str == null) {
            return null;
        }
        if (!this.zzd.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return zza(str, zzjr.zzb, zzjr.zza, zzc);
        }
        return "experiment_id(" + str + ")";
    }

    public final String zza(Bundle bundle) {
        String strValueOf;
        if (bundle == null) {
            return null;
        }
        if (!this.zzd.zza()) {
            return bundle.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb4.length() != 8) {
                sb4.append(", ");
            }
            sb4.append(zzb(str));
            sb4.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strValueOf = zza(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strValueOf = zza((Object[]) obj);
            } else if (obj instanceof ArrayList) {
                strValueOf = zza(((ArrayList) obj).toArray());
            } else {
                strValueOf = String.valueOf(obj);
            }
            sb4.append(strValueOf);
        }
        sb4.append("}]");
        return sb4.toString();
    }

    public final String zza(zzbl zzblVar) {
        String strZza = null;
        if (zzblVar == null) {
            return null;
        }
        if (!this.zzd.zza()) {
            return zzblVar.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("origin=");
        sb4.append(zzblVar.zzc);
        sb4.append(",name=");
        sb4.append(zza(zzblVar.zza));
        sb4.append(",params=");
        zzbg zzbgVar = zzblVar.zzb;
        if (zzbgVar != null) {
            if (!this.zzd.zza()) {
                strZza = zzbgVar.toString();
            } else {
                strZza = zza(zzbgVar.zzb());
            }
        }
        sb4.append(strZza);
        return sb4.toString();
    }

    public final String zza(String str) {
        if (str == null) {
            return null;
        }
        return !this.zzd.zza() ? str : zza(str, zzjp.zzc, zzjp.zza, zza);
    }

    private static String zza(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        Preconditions.checkNotNull(atomicReference);
        Preconditions.checkArgument(strArr.length == strArr2.length);
        for (int i14 = 0; i14 < strArr.length; i14++) {
            if (Objects.equals(str, strArr[i14])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i14] == null) {
                            strArr3[i14] = strArr2[i14] + "(" + strArr[i14] + ")";
                        }
                        str2 = strArr3[i14];
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return str2;
            }
        }
        return str;
    }
}
