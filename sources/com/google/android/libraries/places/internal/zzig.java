package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzig {
    private Bitmap zza;

    public final zzih zza() {
        C52609q.m165303x(this.zza != null, "Photo must be set to non-null value.");
        return new zzih(this.zza, null);
    }

    public final zzig zzb(Bitmap bitmap) {
        this.zza = bitmap;
        return this;
    }
}
