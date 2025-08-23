package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsNavigateToViewAction;

/* compiled from: SDUITripsSideEffectActionExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ls30/zf;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "toSDUITripsSideEffectsAction", "(Ls30/zf;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsSideEffectActionExtensionsKt {
    @NotNull
    public static final SDUITripsSideEffectsAction.NavigateToViewAction toSDUITripsSideEffectsAction(@NotNull TripsNavigateToViewAction c67872zf, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(c67872zf, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsNavigateToViewAction.EssentialInfoItem bVarM213059c = c67872zf.getEssentialInfoItem();
        String strM213069a = bVarM213059c != null ? bVarM213059c.getItemId() : null;
        String strM213061e = c67872zf.getTripItemId();
        String strM213062f = c67872zf.getTripViewId();
        TripsNavigateToViewAction.ViewFilter cVarM213064h = c67872zf.getViewFilter();
        return new SDUITripsSideEffectsAction.NavigateToViewAction(analytics, z14, strM213069a, c67872zf.getInviteId(), strM213061e, strM213062f, cVarM213064h != null ? cVarM213064h.getFilter() : null, c67872zf.getViewType(), c67872zf.getUpdateHistory(), c67872zf.getViewUrl(), c67872zf.getDisplayMode());
    }
}
