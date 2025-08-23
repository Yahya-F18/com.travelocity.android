package com.expedia.destination.utils;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.cars.utils.CarConstants;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: DestinationTrackingProviderFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/destination/utils/DestinationTrackingProviderFactory;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Ltz2/w;", "createWizardProvider", "()Ltz2/w;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "createDestinationProvider", "(Ljava/lang/String;)Ltz2/w;", "createTravelGuideProvider", "createDestinationGalleryProvider", "categoryId", "createDestinationCategoryProvider", "createSeeFullWishlistProvider", "Ltz2/v;", "Companion", "DestinationTrackingProvider", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DestinationTrackingProviderFactory {

    @NotNull
    private static final String DESTINATION_CATEGORY_PAGE_IDENTIFIER = "App.Categories.";

    @NotNull
    private static final String DESTINATION_GALLERY_PAGE_IDENTIFIER = "App.TravelGuideGallery";

    @NotNull
    private static final String DESTINATION_PAGE_IDENTIFIER = "App.Wishlist.Destination.";

    @NotNull
    private static final String FULL_WISHLIST_PAGE_IDENTIFIER = "App.Wishlist.SeeAll";
    private static final int FUNNEL_LOCATION = 10;

    @NotNull
    private static final String LINE_OF_BUSINESS = "U";

    @NotNull
    private static final String TRAVEL_GUIDE_PAGE_IDENTIFIER = "App.TravelGuide.ID.";

    @NotNull
    private static final String WIZARD_PAGE_IDENTIFIER = "App.Wishlist.Wizard";

    @NotNull
    private final InterfaceC74590v tracking;
    public static final int $stable = 8;

    /* compiled from: DestinationTrackingProviderFactory.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/destination/utils/DestinationTrackingProviderFactory$DestinationTrackingProvider;", "Ltz2/w;", "Ltz2/v;", "tracking", "", CarConstants.KEY_FUNNEL_LOCATION, "", CarConstants.KEY_LINE_OF_BUSINESS, CarConstants.KEY_PAGE_IDENTIFIER, "<init>", "(Ltz2/v;ILjava/lang/String;Ljava/lang/String;)V", "", "setPageIdentity", "(Ljava/util/Map;)Ljava/util/Map;", "getTracking", "()Ltz2/v;", "Ltz2/v;", "I", "Ljava/lang/String;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DestinationTrackingProvider implements InterfaceC74591w {
        private final int funnelLocation;

        @NotNull
        private final String lineOfBusiness;

        @NotNull
        private final String pageIdentifier;

        @NotNull
        private final InterfaceC74590v tracking;

        public DestinationTrackingProvider(@NotNull InterfaceC74590v tracking, int i14, @NotNull String lineOfBusiness, @NotNull String pageIdentifier) {
            Intrinsics.checkNotNullParameter(tracking, "tracking");
            Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
            Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
            this.tracking = tracking;
            this.funnelLocation = i14;
            this.lineOfBusiness = lineOfBusiness;
            this.pageIdentifier = pageIdentifier;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> setPageIdentity(Map<String, String> map) {
            Map<String, String> mapM123589B = C41077t.m123589B(map);
            mapM123589B.put(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, new C19427e().m53917x(new UISPrimeData.PageIdentity(this.funnelLocation, this.lineOfBusiness, this.pageIdentifier)));
            mapM123589B.put(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES);
            return mapM123589B;
        }

        @Override // tz2.InterfaceC74591w
        @NotNull
        public InterfaceC74590v getTracking() {
            return new InterfaceC74590v() { // from class: com.expedia.destination.utils.DestinationTrackingProviderFactory$DestinationTrackingProvider$getTracking$1
                @Override // tz2.InterfaceC74590v
                public void track(Event event, String str) {
                    InterfaceC74590v.a.m234667a(this, event, str);
                }

                @Override // tz2.InterfaceC74590v
                @Deprecated
                public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                    InterfaceC74590v.a.m234669c(this, event, str, str2);
                }

                @Override // tz2.InterfaceC74590v
                public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(properties, "properties");
                    this.this$0.tracking.trackEvent(eventName, linkName, eventType, this.this$0.setPageIdentity(properties));
                }
            };
        }
    }

    public DestinationTrackingProviderFactory(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    @NotNull
    public final InterfaceC74591w createDestinationCategoryProvider(String categoryId) {
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (categoryId == null) {
            categoryId = "";
        }
        return new DestinationTrackingProvider(interfaceC74590v, 10, "U", DESTINATION_CATEGORY_PAGE_IDENTIFIER + categoryId);
    }

    @NotNull
    public final InterfaceC74591w createDestinationGalleryProvider() {
        return new DestinationTrackingProvider(this.tracking, 10, "U", DESTINATION_GALLERY_PAGE_IDENTIFIER);
    }

    @NotNull
    public final InterfaceC74591w createDestinationProvider(String placeId) {
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (placeId == null) {
            placeId = "";
        }
        return new DestinationTrackingProvider(interfaceC74590v, 10, "U", DESTINATION_PAGE_IDENTIFIER + placeId);
    }

    @NotNull
    public final InterfaceC74591w createSeeFullWishlistProvider() {
        return new DestinationTrackingProvider(this.tracking, 10, "U", FULL_WISHLIST_PAGE_IDENTIFIER);
    }

    @NotNull
    public final InterfaceC74591w createTravelGuideProvider(String placeId) {
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (placeId == null) {
            placeId = "";
        }
        return new DestinationTrackingProvider(interfaceC74590v, 10, "U", TRAVEL_GUIDE_PAGE_IDENTIFIER + placeId);
    }

    @NotNull
    public final InterfaceC74591w createWizardProvider() {
        return new DestinationTrackingProvider(this.tracking, 10, "U", WIZARD_PAGE_IDENTIFIER);
    }
}
