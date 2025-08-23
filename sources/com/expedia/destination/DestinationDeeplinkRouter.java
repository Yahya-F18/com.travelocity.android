package com.expedia.destination;

import android.content.Context;
import com.expedia.bookings.deeplink.DestinationDeepLink;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationDeeplinkRouter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/destination/DestinationDeeplinkRouter;", "", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "getNavUtilsWrapper", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", PlaceTypes.ROUTE, "", "context", "Landroid/content/Context;", "destinationDeepLink", "Lcom/expedia/bookings/deeplink/DestinationDeepLink;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DestinationDeeplinkRouter {
    public static final int $stable = 8;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    public DestinationDeeplinkRouter(@NotNull INavUtilsWrapper navUtilsWrapper) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        this.navUtilsWrapper = navUtilsWrapper;
    }

    @NotNull
    public final INavUtilsWrapper getNavUtilsWrapper() {
        return this.navUtilsWrapper;
    }

    public final void route(@NotNull Context context, @NotNull DestinationDeepLink destinationDeepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destinationDeepLink, "destinationDeepLink");
        this.navUtilsWrapper.goToDestination(context, destinationDeepLink.getPlaceId(), destinationDeepLink.getCategoryId());
    }
}
