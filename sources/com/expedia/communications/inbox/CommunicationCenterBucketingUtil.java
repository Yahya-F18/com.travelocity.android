package com.expedia.communications.inbox;

import kotlin.Metadata;

/* compiled from: CommunicationCenterBucketingUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "", "shouldShowNotificationsTab", "", "shouldShowInboxTab", "isCommunicationCenterEnabled", "checkForBadging", "reportCommunicationCenterExposure", "", "shouldShowEnhancedInbox", "shouldShowGroupChatsOnInbox", "shouldShowMPChatInbox", "shouldShowBookingConfirmationOnInbox", "shouldShowAppBadging", "isNewUpdatesNotificationEnabled", "isInboxInteractionsEnabled", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterBucketingUtil {

    /* compiled from: CommunicationCenterBucketingUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean isCommunicationCenterEnabled$default(CommunicationCenterBucketingUtil communicationCenterBucketingUtil, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isCommunicationCenterEnabled");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return communicationCenterBucketingUtil.isCommunicationCenterEnabled(z14);
        }
    }

    boolean isCommunicationCenterEnabled(boolean checkForBadging);

    boolean isInboxInteractionsEnabled();

    boolean isNewUpdatesNotificationEnabled();

    void reportCommunicationCenterExposure();

    boolean shouldShowAppBadging();

    boolean shouldShowBookingConfirmationOnInbox();

    boolean shouldShowEnhancedInbox();

    boolean shouldShowGroupChatsOnInbox();

    boolean shouldShowInboxTab();

    boolean shouldShowMPChatInbox();

    boolean shouldShowNotificationsTab();
}
