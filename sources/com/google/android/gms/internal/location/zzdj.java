package com.google.android.gms.internal.location;

import com.expedia.flights.shared.FlightsConstants;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
/* loaded from: classes10.dex */
public final class zzdj {
    private static final SimpleDateFormat zza;
    private static final SimpleDateFormat zzb;
    private static final StringBuilder zzc;

    static {
        Locale locale = Locale.ROOT;
        zza = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        zzb = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        zzc = new StringBuilder(33);
    }

    public static String zza(long j14) {
        String string;
        StringBuilder sb4 = zzc;
        synchronized (sb4) {
            sb4.setLength(0);
            zzb(j14, sb4);
            string = sb4.toString();
        }
        return string;
    }

    public static void zzb(long j14, StringBuilder sb4) {
        if (j14 == 0) {
            sb4.append("0s");
            return;
        }
        sb4.ensureCapacity(sb4.length() + 27);
        boolean z14 = false;
        if (j14 < 0) {
            sb4.append(FlightsConstants.MINUS_OPERATOR);
            if (j14 != Long.MIN_VALUE) {
                j14 = -j14;
            } else {
                j14 = Long.MAX_VALUE;
                z14 = true;
            }
        }
        if (j14 >= NetworkManager.MAX_SERVER_RETRY) {
            sb4.append(j14 / NetworkManager.MAX_SERVER_RETRY);
            sb4.append("d");
            j14 %= NetworkManager.MAX_SERVER_RETRY;
        }
        if (true == z14) {
            j14 = 25975808;
        }
        if (j14 >= 3600000) {
            sb4.append(j14 / 3600000);
            sb4.append("h");
            j14 %= 3600000;
        }
        if (j14 >= 60000) {
            sb4.append(j14 / 60000);
            sb4.append("m");
            j14 %= 60000;
        }
        if (j14 >= 1000) {
            sb4.append(j14 / 1000);
            sb4.append("s");
            j14 %= 1000;
        }
        if (j14 > 0) {
            sb4.append(j14);
            sb4.append("ms");
        }
    }
}
