package com.expedia.bookings.deeplink;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/IDeepLinkRouter;", "", PlaceTypes.ROUTE, "", "deepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "buildNewTask", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IDeepLinkRouter {

    /* compiled from: IDeepLinkRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void route$default(IDeepLinkRouter iDeepLinkRouter, DeepLink deepLink, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: route");
            }
            if ((i14 & 2) != 0) {
                z14 = true;
            }
            iDeepLinkRouter.route(deepLink, z14);
        }
    }

    void route(@NotNull DeepLink deepLink, boolean buildNewTask);
}
