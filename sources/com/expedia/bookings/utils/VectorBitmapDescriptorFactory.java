package com.expedia.bookings.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.google.android.gms.maps.model.BitmapDescriptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorBitmapDescriptorFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/VectorBitmapDescriptorFactory;", "", "<init>", "()V", "fromVectorResource", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "context", "Landroid/content/Context;", "vectorResId", "", "bitmapFromVectorResource", "Landroid/graphics/Bitmap;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class VectorBitmapDescriptorFactory {
    public static final int $stable = 0;

    @NotNull
    public static final VectorBitmapDescriptorFactory INSTANCE = new VectorBitmapDescriptorFactory();

    private VectorBitmapDescriptorFactory() {
    }

    @NotNull
    public final Bitmap bitmapFromVectorResource(@NotNull Context context, int vectorResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapBitmapFromVectorResource = new VectorToBitmapDescriptorProvider(new FetchResources(context)).bitmapFromVectorResource(vectorResId);
        Intrinsics.m123812g(bitmapBitmapFromVectorResource);
        return bitmapBitmapFromVectorResource;
    }

    @NotNull
    public final BitmapDescriptor fromVectorResource(@NotNull Context context, int vectorResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        BitmapDescriptor bitmapDescriptorFromVectorResource = new VectorToBitmapDescriptorProvider(new FetchResources(context)).fromVectorResource(vectorResId);
        Intrinsics.m123812g(bitmapDescriptorFromVectorResource);
        return bitmapDescriptorFromVectorResource;
    }
}
