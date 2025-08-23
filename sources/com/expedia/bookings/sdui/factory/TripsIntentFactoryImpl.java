package com.expedia.bookings.sdui.factory;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.mediagallery.MediaGalleryData;
import com.expedia.bookings.androidcommon.mediagallery.MediaGalleryFullScreenActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsIntentFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsIntentFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsIntentFactory;", "<init>", "()V", "getMediaGalleryIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "mediaGalleryData", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsIntentFactoryImpl implements TripsIntentFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.factory.TripsIntentFactory
    @NotNull
    public Intent getMediaGalleryIntent(@NotNull Context context, @NotNull MediaGalleryData mediaGalleryData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaGalleryData, "mediaGalleryData");
        return MediaGalleryFullScreenActivity.INSTANCE.createIntent(context, mediaGalleryData);
    }
}
