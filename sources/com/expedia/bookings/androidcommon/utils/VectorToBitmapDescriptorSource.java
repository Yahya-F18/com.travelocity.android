package com.expedia.bookings.androidcommon.utils;

import android.graphics.Bitmap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import kotlin.Metadata;

/* compiled from: VectorToBitmapDescriptorSource.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "", "fromVectorResource", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "vectorResId", "", "bitmapFromVectorResource", "Landroid/graphics/Bitmap;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface VectorToBitmapDescriptorSource {
    Bitmap bitmapFromVectorResource(int vectorResId);

    BitmapDescriptor fromVectorResource(int vectorResId);
}
