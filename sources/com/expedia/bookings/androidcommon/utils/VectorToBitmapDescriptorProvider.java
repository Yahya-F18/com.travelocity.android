package com.expedia.bookings.androidcommon.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorToBitmapDescriptorProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorProvider;", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "resourcesSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "fromVectorResource", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "vectorResId", "", "bitmapFromVectorResource", "Landroid/graphics/Bitmap;", "generateBitmap", "vectorDrawable", "Landroid/graphics/drawable/Drawable;", "fromVectorDrawable", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class VectorToBitmapDescriptorProvider implements VectorToBitmapDescriptorSource {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources resourcesSource;

    public VectorToBitmapDescriptorProvider(@NotNull IFetchResources resourcesSource) {
        Intrinsics.checkNotNullParameter(resourcesSource, "resourcesSource");
        this.resourcesSource = resourcesSource;
    }

    private final BitmapDescriptor fromVectorDrawable(Drawable vectorDrawable) {
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(generateBitmap(vectorDrawable));
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }

    private final Bitmap generateBitmap(Drawable vectorDrawable) {
        vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        vectorDrawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource
    public Bitmap bitmapFromVectorResource(int vectorResId) {
        Drawable drawable = this.resourcesSource.drawable(vectorResId);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate != null) {
            return generateBitmap(drawableMutate);
        }
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource
    public BitmapDescriptor fromVectorResource(int vectorResId) {
        Drawable drawable = this.resourcesSource.drawable(vectorResId);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate != null) {
            return fromVectorDrawable(drawableMutate);
        }
        return null;
    }
}
