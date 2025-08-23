package com.google.android.libraries.places.internal;

import java.io.Closeable;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzoc implements Closeable {
    private static final ThreadLocal zza = new zzob();
    private int zzb = 0;

    public static int zza() {
        return ((zzoc) zza.get()).zzb;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i14 = this.zzb;
        if (i14 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.zzb = i14 - 1;
    }
}
