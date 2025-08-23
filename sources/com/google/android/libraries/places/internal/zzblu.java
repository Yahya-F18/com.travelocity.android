package com.google.android.libraries.places.internal;

import com.expedia.bookings.utils.Constants;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblu implements zzbkk {
    @Override // com.google.android.libraries.places.internal.zzbkk
    public final zzbkj zza(int i14) {
        return new zzblt(new zzbov(), Math.min(Constants.DEFAULT_MAX_CACHE_SIZE, Math.max(4096, i14)));
    }
}
