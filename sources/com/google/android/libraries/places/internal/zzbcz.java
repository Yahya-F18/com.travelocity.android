package com.google.android.libraries.places.internal;

import java.util.concurrent.TimeUnit;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbcz implements zzawl {
    @Override // com.google.android.libraries.places.internal.zzawl
    public final /* bridge */ /* synthetic */ Object zza(String str) throws NumberFormatException {
        C52609q.m165284e(str.length() > 0, "empty timeout");
        C52609q.m165284e(str.length() <= 9, "bad timeout format");
        long j14 = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j14));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j14));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j14));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j14));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j14));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j14);
        }
        throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(cCharAt)));
    }

    @Override // com.google.android.libraries.places.internal.zzawl
    public final /* bridge */ /* synthetic */ String zzb(Object obj) {
        Long l14 = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l14.longValue() < 0) {
            throw new IllegalArgumentException("Timeout too small");
        }
        if (l14.longValue() < 100000000) {
            new StringBuilder(String.valueOf(l14).length() + 1);
            return String.valueOf(l14).concat("n");
        }
        if (l14.longValue() < 100000000000L) {
            long micros = timeUnit.toMicros(l14.longValue());
            StringBuilder sb4 = new StringBuilder(String.valueOf(micros).length() + 1);
            sb4.append(micros);
            sb4.append("u");
            return sb4.toString();
        }
        if (l14.longValue() < 100000000000000L) {
            long millis = timeUnit.toMillis(l14.longValue());
            StringBuilder sb5 = new StringBuilder(String.valueOf(millis).length() + 1);
            sb5.append(millis);
            sb5.append("m");
            return sb5.toString();
        }
        if (l14.longValue() < 100000000000000000L) {
            long seconds = timeUnit.toSeconds(l14.longValue());
            StringBuilder sb6 = new StringBuilder(String.valueOf(seconds).length() + 1);
            sb6.append(seconds);
            sb6.append("S");
            return sb6.toString();
        }
        if (l14.longValue() < 6000000000000000000L) {
            long minutes = timeUnit.toMinutes(l14.longValue());
            StringBuilder sb7 = new StringBuilder(String.valueOf(minutes).length() + 1);
            sb7.append(minutes);
            sb7.append("M");
            return sb7.toString();
        }
        long hours = timeUnit.toHours(l14.longValue());
        StringBuilder sb8 = new StringBuilder(String.valueOf(hours).length() + 1);
        sb8.append(hours);
        sb8.append("H");
        return sb8.toString();
    }
}
