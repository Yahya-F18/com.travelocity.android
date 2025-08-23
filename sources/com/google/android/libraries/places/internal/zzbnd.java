package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbnd implements zzbnh {
    private static final Logger zza = Logger.getLogger(zzbna.class.getName());
    private static final zzboz zzb;

    static {
        zzboz zzbozVar = zzboz.zza;
        zzb = zzboy.zza("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    public static /* synthetic */ IllegalArgumentException zzc(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    public static /* synthetic */ int zze(int i14, byte b14, short s14) throws IOException {
        if ((b14 & 8) != 0) {
            i14--;
        }
        if (s14 <= i14) {
            return i14 - s14;
        }
        throw zzi("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s14), Integer.valueOf(i14));
    }

    public static /* synthetic */ int zzf(zzbox zzboxVar) {
        return (zzboxVar.zzj() & 255) | ((zzboxVar.zzj() & 255) << 16) | ((zzboxVar.zzj() & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException zzi(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    @Override // com.google.android.libraries.places.internal.zzbnh
    public final zzbmt zza(zzbox zzboxVar, boolean z14) {
        return new zzbnb(zzboxVar, 4096, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbnh
    public final zzbmu zzb(zzbow zzbowVar, boolean z14) {
        return new zzbnc(zzbowVar, true);
    }
}
