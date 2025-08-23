package com.google.android.libraries.places.internal;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import io.ably.lib.transport.Defaults;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbnj {
    private final String zza;
    private final int zzb;
    private final String zzc;

    public /* synthetic */ zzbnj(zzbni zzbniVar, byte[] bArr) {
        this.zza = zzbniVar.zzb;
        this.zzb = zzbniVar.zzd();
        this.zzc = zzbniVar.toString();
    }

    public static int zzc(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals(CarSearchUrlQueryParams.SCHEME_HTTPS)) {
            return Defaults.TLS_PORT;
        }
        return -1;
    }

    public static int zzd(char c14) {
        if (c14 >= '0' && c14 <= '9') {
            return c14 - '0';
        }
        if (c14 >= 'a' && c14 <= 'f') {
            return c14 - 'W';
        }
        if (c14 < 'A' || c14 > 'F') {
            return -1;
        }
        return c14 - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzbnj) && ((zzbnj) obj).zzc.equals(this.zzc);
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }

    public final String toString() {
        return this.zzc;
    }

    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }
}
