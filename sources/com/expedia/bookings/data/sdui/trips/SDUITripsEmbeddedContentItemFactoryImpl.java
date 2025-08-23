package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.SDUIUriFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import ke.UisPrimeClientSideAnalytics;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx3;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionFields;
import s30.TripsEmbeddedContentItem;
import s30.TripsLinkAction;

/* compiled from: SDUITripsEmbeddedContentItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItemFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItemFactory;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "uriFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIUriFactory;)V", "Ls30/k9;", "embeddedContentItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItem;", "create", "(Ls30/k9;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItem;", "Lcom/expedia/bookings/data/sdui/SDUIUriFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsEmbeddedContentItemFactoryImpl implements SDUITripsEmbeddedContentItemFactory {

    @NotNull
    private final SDUIUriFactory uriFactory;

    public SDUITripsEmbeddedContentItemFactoryImpl(@NotNull SDUIUriFactory uriFactory) {
        Intrinsics.checkNotNullParameter(uriFactory, "uriFactory");
        this.uriFactory = uriFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentItemFactory
    @NotNull
    public SDUITripsEmbeddedContentItem create(@NotNull TripsEmbeddedContentItem embeddedContentItem) {
        SDUITripsAction.UILink uILink;
        Icon icon;
        TripsLinkAction tripsLinkAction;
        TripsLinkAction tripsLinkAction2;
        TripsActionFields tripsActionFields;
        TripsLinkAction tripsLinkAction3;
        TripsActionFields tripsActionFields2;
        TripsActionFields.Analytics analytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        TripsLinkAction tripsLinkAction4;
        TripsLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(embeddedContentItem, "embeddedContentItem");
        TripsEmbeddedContentItem.Action action = embeddedContentItem.getAction();
        SDUIIcon sDUIIcon = null;
        SDUIUri sDUIUriCreate = (action == null || (tripsLinkAction4 = action.getTripsLinkAction()) == null || (resource = tripsLinkAction4.getResource()) == null || (uri = resource.getUri()) == null) ? null : this.uriFactory.create(uri);
        TripsEmbeddedContentItem.Action action2 = embeddedContentItem.getAction();
        SDUIAnalytics sDUIAnalytics$default = (action2 == null || (tripsLinkAction3 = action2.getTripsLinkAction()) == null || (tripsActionFields2 = tripsLinkAction3.getTripsActionFields()) == null || (analytics = tripsActionFields2.getAnalytics()) == null || (uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics()) == null) ? null : SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(uisPrimeClientSideAnalytics, null, 1, null);
        TripsEmbeddedContentItem.Action action3 = embeddedContentItem.getAction();
        boolean enabledForOfflineView = (action3 == null || (tripsLinkAction2 = action3.getTripsLinkAction()) == null || (tripsActionFields = tripsLinkAction2.getTripsActionFields()) == null) ? false : tripsActionFields.getEnabledForOfflineView();
        if (sDUIUriCreate == null || sDUIAnalytics$default == null) {
            uILink = null;
        } else {
            TripsEmbeddedContentItem.Action action4 = embeddedContentItem.getAction();
            uILink = new SDUITripsAction.UILink(sDUIAnalytics$default, enabledForOfflineView, sDUIUriCreate, ((action4 == null || (tripsLinkAction = action4.getTripsLinkAction()) == null) ? null : tripsLinkAction.getTarget()) == cx3.f189468g);
        }
        String primary = embeddedContentItem.getPrimary();
        TripsEmbeddedContentItem.Icon icon2 = embeddedContentItem.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        return new SDUITripsEmbeddedContentItem(primary, sDUIIcon, uILink);
    }
}
