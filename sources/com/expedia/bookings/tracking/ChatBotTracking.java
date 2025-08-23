package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.analytics.PageData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ChatBotTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackChatBotFabClick", "", "trackingPageName", "", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "trackChatBotWebViewClose", "trackTrackLinkEvent", "link", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChatBotTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public static /* synthetic */ void trackChatBotFabClick$default(ChatBotTracking chatBotTracking, String str, PageData pageData, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            pageData = null;
        }
        chatBotTracking.trackChatBotFabClick(str, pageData);
    }

    private final void trackTrackLinkEvent(String link, PageData pageData) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(link);
        appAnalyticsCreateTrackLinkEvent.setPageData(pageData);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "Chatbot View", null, false, null, 14, null);
    }

    public static /* synthetic */ void trackTrackLinkEvent$default(ChatBotTracking chatBotTracking, String str, PageData pageData, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            pageData = null;
        }
        chatBotTracking.trackTrackLinkEvent(str, pageData);
    }

    public final void trackChatBotFabClick(@NotNull String trackingPageName, PageData pageData) {
        Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
        trackTrackLinkEvent(trackingPageName + ".VA.FAB.Open", pageData);
    }

    public final void trackChatBotWebViewClose(@NotNull String trackingPageName) {
        Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
        trackTrackLinkEvent$default(this, trackingPageName + ".VA.FAB.Close", null, 2, null);
    }
}
