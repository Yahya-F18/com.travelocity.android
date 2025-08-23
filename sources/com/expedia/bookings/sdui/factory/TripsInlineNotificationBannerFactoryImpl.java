package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.SDUIInlineNotification;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationLink;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.sdui.customerNotification.EGInlineNotificationViewModelImpl;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsInlineNotificationBannerFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsInlineNotificationBannerFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsInlineNotificationBannerFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "tripsActionFactory", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;)V", "", "url", "refId", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "notification", "Lj23/d$k0;", "create", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;)Lj23/d$k0;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsInlineNotificationBannerFactoryImpl implements TripsInlineNotificationBannerFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    public TripsInlineNotificationBannerFactoryImpl(@NotNull TripsActionHandler tripsActionHandler, @NotNull TripsActionFactory tripsActionFactory) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        this.tripsActionHandler = tripsActionHandler;
        this.tripsActionFactory = tripsActionFactory;
    }

    private final SDUITripsAction action(String url, String refId) {
        if (url == null || StringsKt.m130339n0(url)) {
            return null;
        }
        return new SDUITripsAction.UILink(new SDUIAnalytics("Itinerary Action", refId == null ? "" : refId, (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null), false, new SDUIUri.Http(url, ""), false);
    }

    @Override // com.expedia.bookings.sdui.factory.TripsInlineNotificationBannerFactory
    @NotNull
    public AbstractC36062d.InlineNotificationBanner create(@NotNull SDUIInlineNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        String body = notification.getBody();
        SDUIInlineNotificationLink bottomLink = notification.getBottomLink();
        String text = bottomLink != null ? bottomLink.getText() : null;
        SDUIInlineNotificationLink bottomSecondaryLink = notification.getBottomSecondaryLink();
        String text2 = bottomSecondaryLink != null ? bottomSecondaryLink.getText() : null;
        String title = notification.getTitle();
        DrawableResource.ResIdHolder resIdHolder = new DrawableResource.ResIdHolder(C18515R.drawable.icon__warning, null, false, 6, null);
        SDUITripsAction sDUITripsActionAction = action(notification.getContainerLink(), notification.getContainerRefId());
        SDUIInlineNotificationLink bottomLink2 = notification.getBottomLink();
        SDUITripsAction sDUITripsActionAction2 = bottomLink2 != null ? action(bottomLink2.getUrl(), bottomLink2.getRefId()) : null;
        SDUIInlineNotificationLink bottomSecondaryLink2 = notification.getBottomSecondaryLink();
        return new AbstractC36062d.InlineNotificationBanner(new EGInlineNotificationViewModelImpl(body, text, text2, title, resIdHolder, sDUITripsActionAction, sDUITripsActionAction2, bottomSecondaryLink2 != null ? action(bottomSecondaryLink2.getUrl(), bottomSecondaryLink2.getRefId()) : null, this.tripsActionHandler, this.tripsActionFactory));
    }
}
