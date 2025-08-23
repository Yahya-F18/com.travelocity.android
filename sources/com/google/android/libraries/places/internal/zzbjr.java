package com.google.android.libraries.places.internal;

import com.google.common.base.VerifyException;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mm3.C52595c0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbjr {
    private zzbjr() {
    }

    public static Set zza(Map map) {
        Set setZzc = zzc(map, "retryableStatusCodes");
        C52595c0.m165223a(setZzc != null, "%s is required in retry policy", "retryableStatusCodes");
        C52595c0.m165223a(true ^ setZzc.contains(zzaxp.OK), "%s must not contain OK", "retryableStatusCodes");
        return setZzc;
    }

    public static Set zzb(Map map) {
        Set setZzc = zzc(map, "nonFatalStatusCodes");
        if (setZzc == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(zzaxp.class));
        }
        C52595c0.m165223a(!setZzc.contains(zzaxp.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return setZzc;
    }

    private static Set zzc(Map map, String str) {
        zzaxp zzaxpVarZzg;
        List listZza = zzbed.zza(map, str);
        if (listZza == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(zzaxp.class);
        for (Object obj : listZza) {
            if (obj instanceof Double) {
                Double d14 = (Double) obj;
                int iIntValue = d14.intValue();
                C52595c0.m165223a(((double) iIntValue) == d14.doubleValue(), "Status code %s is not integral", obj);
                zzaxpVarZzg = zzaxs.zza(iIntValue).zzg();
                C52595c0.m165223a(zzaxpVarZzg.zza() == d14.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    String strValueOf = String.valueOf(obj);
                    String strValueOf2 = String.valueOf(obj.getClass());
                    StringBuilder sb4 = new StringBuilder(strValueOf.length() + 65 + strValueOf2.length());
                    sb4.append("Can not convert status code ");
                    sb4.append(strValueOf);
                    sb4.append(" to Status.Code, because its type is ");
                    sb4.append(strValueOf2);
                    throw new VerifyException(sb4.toString());
                }
                try {
                    zzaxpVarZzg = (zzaxp) Enum.valueOf(zzaxp.class, (String) obj);
                } catch (IllegalArgumentException e14) {
                    String strValueOf3 = String.valueOf(obj);
                    StringBuilder sb5 = new StringBuilder(strValueOf3.length() + 25);
                    sb5.append("Status code ");
                    sb5.append(strValueOf3);
                    sb5.append(" is not valid");
                    throw new VerifyException(sb5.toString(), e14);
                }
            }
            enumSetNoneOf.add(zzaxpVarZzg);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }
}
