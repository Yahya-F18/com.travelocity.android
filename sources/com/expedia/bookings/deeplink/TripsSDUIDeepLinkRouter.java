package com.expedia.bookings.deeplink;

import android.content.Context;
import com.expedia.bookings.sdui.deeplink.TripsDeepLink;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSDUIDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/TripsSDUIDeepLinkRouter;", "", PlaceTypes.ROUTE, "", "context", "Landroid/content/Context;", "link", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLink;", FlightsConstants.SKIP_SEARCHFORM_BACK, "", "skipTripHomeOnBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsSDUIDeepLinkRouter {

    /* compiled from: TripsSDUIDeepLinkRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void route$default(TripsSDUIDeepLinkRouter tripsSDUIDeepLinkRouter, Context context, TripsDeepLink tripsDeepLink, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: route");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            tripsSDUIDeepLinkRouter.route(context, tripsDeepLink, z14, z15);
        }
    }

    void route(@NotNull Context context, @NotNull TripsDeepLink link, boolean skipSearchFormBack, boolean skipTripHomeOnBack);
}
