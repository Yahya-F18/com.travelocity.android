package com.google.android.libraries.places.internal;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import pm3.C60601d;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbed {
    private static final long zza = TimeUnit.SECONDS.toNanos(1);

    public static List zza(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    public static List zzb(Map map, String str) {
        List listZza = zza(map, str);
        if (listZza == null) {
            return null;
        }
        zzj(listZza);
        return listZza;
    }

    public static List zzc(Map map, String str) {
        List listZza = zza(map, str);
        if (listZza == null) {
            return null;
        }
        for (int i14 = 0; i14 < listZza.size(); i14++) {
            if (!(listZza.get(i14) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listZza.get(i14), Integer.valueOf(i14), listZza));
            }
        }
        return listZza;
    }

    public static Map zzd(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    public static Double zze(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
        }
    }

    public static Integer zzf(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        Double d14 = (Double) obj;
        int iIntValue = d14.intValue();
        if (iIntValue == d14.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        new StringBuilder(String.valueOf(d14).length() + 31);
        throw new ClassCastException("Number expected to be integer: ".concat(String.valueOf(d14)));
    }

    public static String zzg(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static Long zzh(Map map, String str) throws NumberFormatException, ParseException {
        boolean z14;
        int iCharAt;
        String strZzg = zzg(map, str);
        if (strZzg == null) {
            return null;
        }
        try {
            if (strZzg.isEmpty() || strZzg.charAt(strZzg.length() - 1) != 's') {
                throw new ParseException("Invalid duration string: ".concat(strZzg), 0);
            }
            if (strZzg.charAt(0) == '-') {
                strZzg = strZzg.substring(1);
                z14 = true;
            } else {
                z14 = false;
            }
            String strSubstring = strZzg.substring(0, strZzg.length() - 1);
            String strSubstring2 = "";
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf != -1) {
                strSubstring2 = strSubstring.substring(iIndexOf + 1);
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            long jM189241a = Long.parseLong(strSubstring);
            if (strSubstring2.isEmpty()) {
                iCharAt = 0;
            } else {
                iCharAt = 0;
                for (int i14 = 0; i14 < 9; i14++) {
                    iCharAt *= 10;
                    if (i14 < strSubstring2.length()) {
                        if (strSubstring2.charAt(i14) < '0' || strSubstring2.charAt(i14) > '9') {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                        iCharAt += strSubstring2.charAt(i14) - '0';
                    }
                }
            }
            if (jM189241a < 0) {
                throw new ParseException("Invalid duration string: ".concat(strZzg), 0);
            }
            if (z14) {
                jM189241a = -jM189241a;
                iCharAt = -iCharAt;
            }
            long j14 = iCharAt;
            try {
                long j15 = zza;
                if (j14 <= (-j15) || j14 >= j15) {
                    jM189241a = C60601d.m189241a(jM189241a, j14 / j15);
                    iCharAt = (int) (j14 % j15);
                }
                if (jM189241a > 0 && iCharAt < 0) {
                    jM189241a--;
                    iCharAt = (int) (iCharAt + j15);
                }
                if (jM189241a < 0 && iCharAt > 0) {
                    jM189241a++;
                    iCharAt = (int) (iCharAt - j15);
                }
                if (jM189241a >= -315576000000L && jM189241a <= 315576000000L) {
                    long j16 = iCharAt;
                    if (j16 >= -999999999 && j16 < j15 && ((jM189241a >= 0 && iCharAt >= 0) || (jM189241a <= 0 && iCharAt <= 0))) {
                        long nanos = TimeUnit.SECONDS.toNanos(jM189241a);
                        long j17 = nanos + j16;
                        if (!(((j16 ^ nanos) < 0) | ((nanos ^ j17) >= 0))) {
                            j17 = ((j17 >>> 63) ^ 1) + Long.MAX_VALUE;
                        }
                        return Long.valueOf(j17);
                    }
                }
                throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(jM189241a), Integer.valueOf(iCharAt)));
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        } catch (ParseException e14) {
            throw new RuntimeException(e14);
        }
    }

    public static Boolean zzi(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static List zzj(List list) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            if (!(list.get(i14) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i14), Integer.valueOf(i14), list));
            }
        }
        return list;
    }
}
