package com.google.android.libraries.places.internal;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzatv implements zzatw {
    public static final zzatw zza = new zzatv();

    private zzatv() {
    }

    @Override // com.google.android.libraries.places.internal.zzatx, com.google.android.libraries.places.internal.zzauk
    public final String zza() {
        return "identity";
    }

    @Override // com.google.android.libraries.places.internal.zzatx
    public final OutputStream zzb(OutputStream outputStream) {
        return outputStream;
    }

    @Override // com.google.android.libraries.places.internal.zzauk
    public final InputStream zzc(InputStream inputStream) {
        return inputStream;
    }
}
