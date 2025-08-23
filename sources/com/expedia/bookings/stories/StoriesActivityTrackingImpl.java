package com.expedia.bookings.stories;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.androidcommon.stories.StoriesActivityTracking;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesActivityTrackingImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesActivityTrackingImpl;", "Lcom/expedia/bookings/androidcommon/stories/StoriesActivityTracking;", "appAnalytics", "Lcom/expedia/analytics/legacy/AppAnalytics;", "impressionProvider", "Lcom/expedia/bookings/stories/StoriesImpressionProvider;", "storyCTA", "Lcom/expedia/bookings/stories/StoryCTA;", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/bookings/stories/StoriesImpressionProvider;Lcom/expedia/bookings/stories/StoryCTA;)V", "videoImpression", "", "videoId", "", "closeButtonClicked", "buttonClick", "swipeAction", "trackImpression", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackClick", "track", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StoriesActivityTrackingImpl implements StoriesActivityTracking {

    @NotNull
    private static final String CLOSE_BUTTON_CLICK = "App.EGStories.VideoID_<videoId>.Close.Click";

    @NotNull
    private static final String PAGE_NAME = "LaunchScreen";

    @NotNull
    private static final String SWIPE_ACTION = "App.EGStories.VideoID_<videoId>.Swipe";

    @NotNull
    private final AppAnalytics appAnalytics;

    @NotNull
    private final StoriesImpressionProvider impressionProvider;

    @NotNull
    private final StoryCTA storyCTA;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: StoriesActivityTrackingImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesActivityTrackingImpl$Companion;", "", "<init>", "()V", Constants.ARG_PAGE_NAME, "", "CLOSE_BUTTON_CLICK", "SWIPE_ACTION", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public StoriesActivityTrackingImpl(@NotNull AppAnalytics appAnalytics, @NotNull StoriesImpressionProvider impressionProvider, @NotNull StoryCTA storyCTA) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(impressionProvider, "impressionProvider");
        Intrinsics.checkNotNullParameter(storyCTA, "storyCTA");
        this.appAnalytics = appAnalytics;
        this.impressionProvider = impressionProvider;
        this.storyCTA = storyCTA;
    }

    private final void track(String referrerId, EventType eventType) {
        this.appAnalytics.track(StoriesCarouselTrackingImplKt.addReferrer(referrerId, PAGE_NAME, eventType.getType()), eventType);
    }

    private final void trackClick(String referrerId) {
        track(referrerId, EventType.Click.INSTANCE);
    }

    private final void trackImpression(String referrerId) {
        track(referrerId, EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesActivityTracking
    public void buttonClick(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        trackClick(this.storyCTA.getReferrerId(videoId));
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesActivityTracking
    public void closeButtonClicked(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        trackClick(C41405k.m130407J(CLOSE_BUTTON_CLICK, "<videoId>", videoId, false, 4, null));
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesActivityTracking
    public void swipeAction(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        trackClick(C41405k.m130407J(SWIPE_ACTION, "<videoId>", videoId, false, 4, null));
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesActivityTracking
    public void videoImpression(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        trackImpression(this.impressionProvider.videoImpression(videoId));
    }
}
