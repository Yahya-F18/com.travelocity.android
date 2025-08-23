package org.joda.time;

import org.joda.time.format.DateTimeFormat;

/* loaded from: classes11.dex */
public class IllegalInstantException extends IllegalArgumentException {
    private static final long serialVersionUID = 2858712538216L;

    public IllegalInstantException(String str) {
        super(str);
    }

    private static String createMessage(long j14, String str) {
        String str2;
        String strPrint = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSS").print(new Instant(j14));
        if (str != null) {
            str2 = " (" + str + ")";
        } else {
            str2 = "";
        }
        return "Illegal instant due to time zone offset transition (daylight savings time 'gap'): " + strPrint + str2;
    }

    public static boolean isIllegalInstant(Throwable th4) {
        if (th4 instanceof IllegalInstantException) {
            return true;
        }
        if (th4.getCause() == null || th4.getCause() == th4) {
            return false;
        }
        return isIllegalInstant(th4.getCause());
    }

    public IllegalInstantException(long j14, String str) {
        super(createMessage(j14, str));
    }
}
