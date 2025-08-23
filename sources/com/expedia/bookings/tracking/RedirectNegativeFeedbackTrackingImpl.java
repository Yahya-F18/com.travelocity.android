package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: RedirectNegativeFeedbackTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/tracking/RedirectNegativeFeedbackTrackingImpl;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/androidcommon/tracking/RedirectNegativeFeedbackTracking;", "<init>", "()V", "trackRNFDialogImpression", "", "trackRNFDialogClickNo", "trackRNFDialogClickYes", "trackRNFInAppReviewPromptImpression", "trackRNFDialogClick", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RedirectNegativeFeedbackTrackingImpl extends OmnitureTracking implements RedirectNegativeFeedbackTracking {
    public static final int $stable = 0;

    @NotNull
    private static final String APP_RATINGS = "AppRatings";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String DIALOG_POP_UP_NAME = "App Dialog Popup Prompt";

    @NotNull
    private static final String DO_YOU_LOVE_THE_APP = "DoYouLoveTheApp";

    @NotNull
    private static final String IMPRESSION = "Impression";

    @NotNull
    private static final String NO_CLICK = "No.Click";

    @NotNull
    private static final String NO_CLICK_NAME = "No Click";

    @NotNull
    private static final String RATING_PROMPT = "RatingPrompt";

    @NotNull
    private static final String YES_CLICK = "Yes.Click";

    @NotNull
    private static final String YES_CLICK_NAME = "Yes Click";

    /* compiled from: RedirectNegativeFeedbackTrackingImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/tracking/RedirectNegativeFeedbackTrackingImpl$Companion;", "", "<init>", "()V", "APP_RATINGS", "", "DO_YOU_LOVE_THE_APP", MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, "NO_CLICK", "YES_CLICK", "RATING_PROMPT", "DIALOG_POP_UP_NAME", "NO_CLICK_NAME", "YES_CLICK_NAME", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void trackRNFDialogClick(String referrerId, String linkName, EventType eventType) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(APP_RATINGS);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(28, referrerId);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(16, referrerId);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackPageLoadEventBase, linkName, eventType, false, null, 12, null);
    }

    public static /* synthetic */ void trackRNFDialogClick$default(RedirectNegativeFeedbackTrackingImpl redirectNegativeFeedbackTrackingImpl, String str, String str2, EventType eventType, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            eventType = EventType.Click.INSTANCE;
        }
        redirectNegativeFeedbackTrackingImpl.trackRNFDialogClick(str, str2, eventType);
    }

    @Override // com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking
    public void trackRNFDialogClickNo() {
        trackRNFDialogClick$default(this, "AppRatings.DoYouLoveTheApp.No.Click", "App Dialog Popup Prompt No Click", null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking
    public void trackRNFDialogClickYes() {
        trackRNFDialogClick$default(this, "AppRatings.DoYouLoveTheApp.Yes.Click", "App Dialog Popup Prompt Yes Click", null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking
    public void trackRNFDialogImpression() {
        trackRNFDialogClick("AppRatings.DoYouLoveTheApp.Impression", "App Dialog Popup Prompt Impression", EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking
    public void trackRNFInAppReviewPromptImpression() {
        trackRNFDialogClick("AppRatings.RatingPrompt.Impression", "App Rating Prompt Impression", EventType.Impression.INSTANCE);
    }
}
