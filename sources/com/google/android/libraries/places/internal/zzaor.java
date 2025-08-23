package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Locale;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaor extends IOException {
    public zzaor() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzaor(long j14, long j15, int i14, Throwable th4) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j14), Long.valueOf(j15), Integer.valueOf(i14))), th4);
    }

    public zzaor(Throwable th4) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th4);
    }
}
