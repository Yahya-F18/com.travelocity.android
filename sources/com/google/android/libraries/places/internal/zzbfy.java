package com.google.android.libraries.places.internal;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfy extends WeakReference {
    private static final boolean zza = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", InterfaceC20301b.a.f69438p));
    private static final RuntimeException zzb;
    private final ReferenceQueue zzc;
    private final ConcurrentMap zzd;
    private final String zze;
    private final Reference zzf;
    private final AtomicBoolean zzg;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        zzb = runtimeException;
    }

    public zzbfy(zzbfz zzbfzVar, zzawg zzawgVar, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(zzbfzVar, referenceQueue);
        this.zzg = new AtomicBoolean();
        this.zzf = new SoftReference(zza ? new RuntimeException("ManagedChannel allocation site") : zzb);
        this.zze = zzawgVar.toString();
        this.zzc = referenceQueue;
        this.zzd = concurrentMap;
        concurrentMap.put(this, this);
        zza(referenceQueue);
    }

    public static int zza(ReferenceQueue referenceQueue) {
        int i14 = 0;
        while (true) {
            zzbfy zzbfyVar = (zzbfy) referenceQueue.poll();
            if (zzbfyVar == null) {
                return i14;
            }
            RuntimeException runtimeException = (RuntimeException) zzbfyVar.zzf.get();
            zzbfyVar.zzc();
            if (!zzbfyVar.zzg.get()) {
                i14++;
                Level level = Level.SEVERE;
                if (zzbfz.zzc.isLoggable(level)) {
                    String property = System.getProperty("line.separator");
                    StringBuilder sb4 = new StringBuilder(String.valueOf(property).length() + 127);
                    sb4.append("*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*");
                    sb4.append(property);
                    sb4.append("    Make sure to call shutdown()/shutdownNow()");
                    LogRecord logRecord = new LogRecord(level, sb4.toString());
                    logRecord.setLoggerName(zzbfz.zzc.getName());
                    logRecord.setParameters(new Object[]{zzbfyVar.zze});
                    logRecord.setThrown(runtimeException);
                    zzbfz.zzc.log(logRecord);
                }
            }
        }
    }

    private final void zzc() {
        super.clear();
        this.zzd.remove(this);
        this.zzf.clear();
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        zzc();
        zza(this.zzc);
    }

    public final /* synthetic */ void zzb() {
        if (this.zzg.getAndSet(true)) {
            return;
        }
        clear();
    }
}
