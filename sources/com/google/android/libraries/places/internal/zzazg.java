package com.google.android.libraries.places.internal;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazg {
    static final Logger zza = Logger.getLogger(zzatj.class.getName());
    private final Object zzb = new Object();
    private final zzavg zzc;

    public zzazg(zzavg zzavgVar, int i14, long j14, String str) {
        C52609q.m165297r(str, "description");
        this.zzc = (zzavg) C52609q.m165297r(zzavgVar, "logId");
        zzauv zzauvVar = new zzauv();
        zzauvVar.zza(str.concat(" created"));
        zzauvVar.zzc(zzauw.CT_INFO);
        zzauvVar.zzb(j14);
        zza(zzauvVar.zze());
    }

    public static void zzc(zzavg zzavgVar, Level level, String str) {
        Logger logger = zza;
        if (logger.isLoggable(level)) {
            String strValueOf = String.valueOf(zzavgVar);
            StringBuilder sb4 = new StringBuilder(strValueOf.length() + 3 + String.valueOf(str).length());
            sb4.append("[");
            sb4.append(strValueOf);
            sb4.append("] ");
            sb4.append(str);
            LogRecord logRecord = new LogRecord(level, sb4.toString());
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void zza(zzaux zzauxVar) {
        int iOrdinal = zzauxVar.zzb.ordinal();
        Level level = iOrdinal != 2 ? iOrdinal != 3 ? Level.FINEST : Level.FINE : Level.FINER;
        synchronized (this.zzb) {
        }
        zzc(this.zzc, level, zzauxVar.zza);
    }

    public final boolean zzb() {
        synchronized (this.zzb) {
        }
        return false;
    }

    public final zzavg zzd() {
        return this.zzc;
    }
}
