package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionOrActionContainerAction;
import s30.TripsDismissAction;
import s30.TripsSlimCard;

/* compiled from: SDUITripsSlimCardFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;", "subTextFactory", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;)V", "Ls30/qm;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "create", "(Ls30/qm;)Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsSlimCardFactoryImpl implements SDUITripsSlimCardFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    @NotNull
    private final SDUITripsSlimCardSubTextFactory subTextFactory;

    public SDUITripsSlimCardFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory, @NotNull SDUITripsSlimCardSubTextFactory subTextFactory, @NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(subTextFactory, "subTextFactory");
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        this.actionFactory = actionFactory;
        this.subTextFactory = subTextFactory;
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSlimCardFactory
    @NotNull
    public SDUISlimCard create(@NotNull TripsSlimCard card) {
        List listM123527n;
        TripsDismissAction tripsDismissAction;
        TripsDismissAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        TripsDismissAction tripsDismissAction2;
        TripsDismissAction.Icon icon;
        Icon icon2;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Intrinsics.checkNotNullParameter(card, "card");
        TripsSlimCard.Action action = card.getAction();
        String primary = card.getPrimary();
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        List<String> listM212234h = card.m212234h();
        if (listM212234h == null) {
            listM212234h = C41063f.m123527n();
        }
        List<String> list = listM212234h;
        List<TripsSlimCard.SlimCardSubText> listM212235i = card.m212235i();
        SDUIAnalytics sDUIAnalytics = null;
        if (listM212235i != null) {
            listM123527n = new ArrayList();
            Iterator<T> it = listM212235i.iterator();
            while (it.hasNext()) {
                SDUISlimCardSubText sDUISlimCardSubTextCreate = this.subTextFactory.create(((TripsSlimCard.SlimCardSubText) it.next()).getTripsText());
                if (sDUISlimCardSubTextCreate != null) {
                    listM123527n.add(sDUISlimCardSubTextCreate);
                }
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        TripsSlimCard.Graphic graphic = card.getGraphic();
        SDUIGraphic sDUIGraphic = graphic != null ? SDUIExtensionsKt.toSDUIGraphic(graphic) : null;
        SDUITripsAction sDUITripsActionCreate = (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        TripsSlimCard.Accessibility accessibility = card.getAccessibility();
        String label = accessibility != null ? accessibility.getLabel() : null;
        TripsSlimCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        TripsSlimCard.DismissAction dismissAction = card.getDismissAction();
        SDUIIcon sDUIIcon = (dismissAction == null || (tripsDismissAction2 = dismissAction.getTripsDismissAction()) == null || (icon = tripsDismissAction2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon2);
        String cardId = card.getCardId();
        TripsSlimCard.DismissAction dismissAction2 = card.getDismissAction();
        if (dismissAction2 != null && (tripsDismissAction = dismissAction2.getTripsDismissAction()) != null && (analytics = tripsDismissAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            sDUIAnalytics = SDUIAnalyticsExtensionsKt.toSDUIAnalytics(clientSideAnalytics);
        }
        return new SDUISlimCard(str, list, listM123527n, sDUIGraphic, sDUITripsActionCreate, label, sDUIIcon, cardId, sDUIAnalytics, sDUIImpressionAnalyticsCreate);
    }
}
