package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.SDUIUriFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cx3;
import org.jetbrains.annotations.NotNull;
import s30.TripsLinkAction;

/* compiled from: SDUITripsLinkActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsLinkActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsLinkActionFactory;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "uriFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIUriFactory;)V", "Ls30/td;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$UILink;", "create", "(Ls30/td;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$UILink;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsLinkActionFactoryImpl implements SDUITripsLinkActionFactory {

    @NotNull
    private final SDUIUriFactory uriFactory;

    public SDUITripsLinkActionFactoryImpl(@NotNull SDUIUriFactory uriFactory) {
        Intrinsics.checkNotNullParameter(uriFactory, "uriFactory");
        this.uriFactory = uriFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsLinkActionFactory
    public SDUITripsAction.UILink create(@NotNull TripsLinkAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        SDUITripsAction.UILink uILink = null;
        SDUIAnalytics sDUIAnalytics$default = SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null);
        boolean enabledForOfflineView = action.getTripsActionFields().getEnabledForOfflineView();
        SDUIUri sDUIUriCreate = this.uriFactory.create(action.getResource().getUri());
        if (sDUIUriCreate != null) {
            uILink = new SDUITripsAction.UILink(sDUIAnalytics$default, enabledForOfflineView, sDUIUriCreate, action.getTarget() == cx3.f189468g);
        }
        return uILink;
    }
}
