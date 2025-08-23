package com.google.android.gms.common.internal;

import android.net.Uri;
import com.expedia.cars.utils.CarConstants;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@KeepForSdk
/* loaded from: classes10.dex */
public final class ResourceUtils {
    private static final Uri zza = new Uri.Builder().scheme("android.resource").authority("com.google.android.gms").appendPath(CarConstants.KEY_DRAWABLE).build();

    private ResourceUtils() {
    }
}
