package com.expedia.bookings.stories;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarouselTrackingImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesCarouselTrackingImpl;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "appAnalytics", "Lcom/expedia/analytics/legacy/AppAnalytics;", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;)V", "egStoriesImpression", "", "carouselCellClick", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "videoId", "", "watchAllCarouselClick", "track", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StoriesCarouselTrackingImpl implements StoriesCarouselTracking {

    @NotNull
    private static final String PAGE_NAME = "LaunchScreen";

    @NotNull
    private static final String STORIES_IMPRESSION = "App.EGStoriesModule.Served";

    @NotNull
    private static final String STORIES_TRACKING_NAME = "App.EGStories.VideoThumbnailID_<videoId>.Card_Position_<index>.Click";

    @NotNull
    private static final String WATCH_ALL_CLICK = "App.EGStories.WatchAll.Click";

    @NotNull
    private final AppAnalytics appAnalytics;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: StoriesCarouselTrackingImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesCarouselTrackingImpl$Companion;", "", "<init>", "()V", Constants.ARG_PAGE_NAME, "", "STORIES_IMPRESSION", "STORIES_TRACKING_NAME", "WATCH_ALL_CLICK", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public StoriesCarouselTrackingImpl(@NotNull AppAnalytics appAnalytics) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        this.appAnalytics = appAnalytics;
    }

    private final void track(String referrerId, EventType eventType) {
        this.appAnalytics.track(StoriesCarouselTrackingImplKt.addReferrer(referrerId, PAGE_NAME, eventType.getType()), eventType);
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking
    public void carouselCellClick(int index, @NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        track(C41405k.m130407J(C41405k.m130407J(STORIES_TRACKING_NAME, "<videoId>", videoId.toString(), false, 4, null), "<index>", String.valueOf(index + 1), false, 4, null), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking
    public void egStoriesImpression() {
        track(STORIES_IMPRESSION, EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking
    public void watchAllCarouselClick() {
        track(WATCH_ALL_CLICK, EventType.Click.INSTANCE);
    }
}
