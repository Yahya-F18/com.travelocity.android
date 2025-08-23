package com.google.android.libraries.places.internal;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import mm3.C52615w;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasj {
    private static final ThreadLocal zza;

    static {
        zzarr zzarrVarZze = zzars.zze();
        zzarrVarZze.zza(-62135596800L);
        zzarrVarZze.zzb(0);
        zzarr zzarrVarZze2 = zzars.zze();
        zzarrVarZze2.zza(253402300799L);
        zzarrVarZze2.zzb(999999999);
        zzarr zzarrVarZze3 = zzars.zze();
        zzarrVarZze3.zza(0L);
        zzarrVarZze3.zzb(0);
        zza = new zzasi();
        zzb("now");
        zzb("getEpochSecond");
        zzb("getNano");
    }

    public static String zza(zzars zzarsVar) {
        long jZzc = zzarsVar.zzc();
        int iZzd = zzarsVar.zzd();
        if (jZzc < -62135596800L || jZzc > 253402300799L || iZzd < 0 || iZzd >= 1000000000) {
            throw new IllegalArgumentException(C52615w.m165335c("Timestamp is not valid. See proto definition for valid values. Seconds (%s) must be in range [-62,135,596,800, +253,402,300,799]. Nanos (%s) must be in range [0, +999,999,999].", Long.valueOf(jZzc), Integer.valueOf(iZzd)));
        }
        long jZzc2 = zzarsVar.zzc();
        int iZzd2 = zzarsVar.zzd();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(((SimpleDateFormat) zza.get()).format(new Date(jZzc2 * 1000)));
        if (iZzd2 != 0) {
            sb4.append(TypeaheadConstants.DOT_VALUE);
            sb4.append(iZzd2 % 1000000 == 0 ? String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(iZzd2 / 1000000)) : iZzd2 % 1000 == 0 ? String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(iZzd2 / 1000)) : String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(iZzd2)));
        }
        sb4.append("Z");
        return sb4.toString();
    }

    private static Method zzb(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
