package com.expedia.bookings.storefront.collections;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.bookings.tracking.PackagesCollectionCarouselAnalyticsActionHandler;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import r02.InterfaceC63523d;

/* compiled from: PackagesCollectionCarouselAnalyticsActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lr02/d;", "eventMapper", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lr02/d;)V", "Ln02/a;", "event", "", CarConstants.KEY_PAGE_IDENTIFIER, "", "trackCarouselInteraction", "(Ln02/a;Ljava/lang/String;)V", "Lcom/expedia/analytics/legacy/AppAnalytics;", "Lr02/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackagesCollectionCarouselAnalyticsActionHandlerImpl implements PackagesCollectionCarouselAnalyticsActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalytics appAnalytics;

    @NotNull
    private final InterfaceC63523d eventMapper;

    public PackagesCollectionCarouselAnalyticsActionHandlerImpl(@NotNull AppAnalytics appAnalytics, @NotNull InterfaceC63523d eventMapper) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(eventMapper, "eventMapper");
        this.appAnalytics = appAnalytics;
        this.eventMapper = eventMapper;
    }

    @Override // com.expedia.bookings.tracking.PackagesCollectionCarouselAnalyticsActionHandler
    public void trackCarouselInteraction(@NotNull InterfaceC53526a event, @NotNull String pageIdentifier) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        Event eventMo197764a = this.eventMapper.mo197764a(event, pageIdentifier);
        if (eventMo197764a == null) {
            return;
        }
        this.appAnalytics.trackClickStream(eventMo197764a, (String) null);
    }
}
