package com.expedia.communications.tracking;

import as1.AnalyticsUiState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: CommunicationCenterTracking.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Ltz2/w;", "", "trackAppExternalIndicator", "()V", "", "unseenNotificationCount", "unseenConversationCount", "trackMainNavClick", "(ILjava/lang/Integer;)V", "trackMainNavIndicatorImpression", "trackPushNotificationsPermissionDisabled", "trackPushNotificationsPermissionEnabled", "Las1/c;", "analyticsUiState", "trackAnalyticsUiState", "(Las1/c;)V", "trackPushOptInReminderSuccess", "trackFullTakeOverConversationBackClick", "trackEmptyStatePushEnabled", "trackMessageTabEmptyStatePushEnableSuccess", "", "marketingLink", "trackSFMCPushNotificationReceivedImpression", "(Ljava/lang/String;)V", "trackSFMCPushNotificationClick", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterTracking extends InterfaceC74591w {

    /* compiled from: CommunicationCenterTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackMainNavClick$default(CommunicationCenterTracking communicationCenterTracking, int i14, Integer num, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackMainNavClick");
            }
            if ((i15 & 2) != 0) {
                num = null;
            }
            communicationCenterTracking.trackMainNavClick(i14, num);
        }
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void trackAnalyticsUiState(@NotNull AnalyticsUiState analyticsUiState);

    void trackAppExternalIndicator();

    void trackEmptyStatePushEnabled();

    void trackFullTakeOverConversationBackClick();

    void trackMainNavClick(int unseenNotificationCount, Integer unseenConversationCount);

    void trackMainNavIndicatorImpression();

    void trackMessageTabEmptyStatePushEnableSuccess();

    void trackPushNotificationsPermissionDisabled();

    void trackPushNotificationsPermissionEnabled();

    void trackPushOptInReminderSuccess();

    void trackSFMCPushNotificationClick(@NotNull String marketingLink);

    void trackSFMCPushNotificationReceivedImpression(@NotNull String marketingLink);
}
