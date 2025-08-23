package com.google.android.libraries.places.internal;

import com.expedia.p125lx.common.MapConstants;
import java.text.ParseException;
import java.util.Map;
import java.util.Set;
import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbga {
    static final zzatf zza = zzatf.zza("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
    final Long zzb;
    final Boolean zzc;
    final Integer zzd;
    final Integer zze;
    final zzbje zzf;
    final zzbdb zzg;

    public zzbga(Map map, boolean z14, int i14, int i15) throws NumberFormatException, ParseException {
        long j14;
        zzbje zzbjeVar;
        zzbdb zzbdbVar;
        this.zzb = zzbed.zzh(map, "timeout");
        this.zzc = zzbed.zzi(map, "waitForReady");
        Integer numZzf = zzbed.zzf(map, "maxResponseMessageBytes");
        this.zzd = numZzf;
        if (numZzf != null) {
            C52609q.m165291l(numZzf.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numZzf);
        }
        Integer numZzf2 = zzbed.zzf(map, "maxRequestMessageBytes");
        this.zze = numZzf2;
        if (numZzf2 != null) {
            C52609q.m165291l(numZzf2.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numZzf2);
        }
        Map mapZzd = z14 ? zzbed.zzd(map, "retryPolicy") : null;
        if (mapZzd == null) {
            j14 = 0;
            zzbjeVar = null;
        } else {
            int iIntValue = ((Integer) C52609q.m165297r(zzbed.zzf(mapZzd, "maxAttempts"), "maxAttempts cannot be empty")).intValue();
            C52609q.m165287h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, 5);
            long jLongValue = ((Long) C52609q.m165297r(zzbed.zzh(mapZzd, "initialBackoff"), "initialBackoff cannot be empty")).longValue();
            C52609q.m165290k(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            long jLongValue2 = ((Long) C52609q.m165297r(zzbed.zzh(mapZzd, "maxBackoff"), "maxBackoff cannot be empty")).longValue();
            C52609q.m165290k(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double d14 = (Double) C52609q.m165297r(zzbed.zze(mapZzd, "backoffMultiplier"), "backoffMultiplier cannot be empty");
            double dDoubleValue = d14.doubleValue();
            j14 = 0;
            C52609q.m165291l(dDoubleValue > MapConstants.DEFAULT_COORDINATE, "backoffMultiplier must be greater than 0: %s", d14);
            Long lZzh = zzbed.zzh(mapZzd, "perAttemptRecvTimeout");
            C52609q.m165291l(lZzh == null || lZzh.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lZzh);
            Set setZza = zzbjr.zza(mapZzd);
            C52609q.m165284e((lZzh == null && setZza.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            zzbjeVar = new zzbje(iMin, jLongValue, jLongValue2, dDoubleValue, lZzh, setZza);
        }
        this.zzf = zzbjeVar;
        Map mapZzd2 = z14 ? zzbed.zzd(map, "hedgingPolicy") : null;
        if (mapZzd2 == null) {
            zzbdbVar = null;
        } else {
            int iIntValue2 = ((Integer) C52609q.m165297r(zzbed.zzf(mapZzd2, "maxAttempts"), "maxAttempts cannot be empty")).intValue();
            C52609q.m165287h(iIntValue2 >= 2, "maxAttempts must be greater than 1: %s", iIntValue2);
            int iMin2 = Math.min(iIntValue2, 5);
            long jLongValue3 = ((Long) C52609q.m165297r(zzbed.zzh(mapZzd2, "hedgingDelay"), "hedgingDelay cannot be empty")).longValue();
            C52609q.m165290k(jLongValue3 >= j14, "hedgingDelay must not be negative: %s", jLongValue3);
            zzbdbVar = new zzbdb(iMin2, jLongValue3, zzbjr.zzb(mapZzd2));
        }
        this.zzg = zzbdbVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbga)) {
            return false;
        }
        zzbga zzbgaVar = (zzbga) obj;
        return C52605m.m165271a(this.zzb, zzbgaVar.zzb) && C52605m.m165271a(this.zzc, zzbgaVar.zzc) && C52605m.m165271a(this.zzd, zzbgaVar.zzd) && C52605m.m165271a(this.zze, zzbgaVar.zze) && C52605m.m165271a(this.zzf, zzbgaVar.zzf) && C52605m.m165271a(this.zzg, zzbgaVar.zzg);
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("timeoutNanos", this.zzb).m165261d("waitForReady", this.zzc).m165261d("maxInboundMessageSize", this.zzd).m165261d("maxOutboundMessageSize", this.zze).m165261d("retryPolicy", this.zzf).m165261d("hedgingPolicy", this.zzg).toString();
    }
}
