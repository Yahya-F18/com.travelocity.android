package com.expedia.communications.inbox;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterBucketingUtil.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\n¨\u0006!"}, m122960d2 = {"Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtilImpl;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "featureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;)V", "isVariantOfCommunicationCenter", "", "()Z", "isVariantCommunicationCenterInboxHcom", "isVariantCommunicationCenterInboxVrbo", "isVariantOfCommunicationCenterInboxBex", "isVariantOfInboxEnhancements", "isVariantOfInboxEnhancementsHcom", "isVariantOfGroupChatOnInbox", "isVariantOfMPChatInbox", "isVariantOfBookingConfirmationOnNotification", "isAppBadgingVrboVariant", "shouldShowNotificationsTab", "reportCommunicationCenterExposure", "", "shouldShowInboxTab", "isCommunicationCenterEnabled", "checkForBadging", "shouldShowEnhancedInbox", "shouldShowGroupChatsOnInbox", "shouldShowMPChatInbox", "shouldShowBookingConfirmationOnInbox", "shouldShowAppBadging", "isNewUpdatesNotificationEnabled", "isInboxInteractionsEnabled", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterBucketingUtilImpl implements CommunicationCenterBucketingUtil {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfiguration;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CommunicationCenterBucketingUtilImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull BaseFeatureConfigurationInterface featureConfiguration) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.tnLEvaluator = tnLEvaluator;
        this.featureConfiguration = featureConfiguration;
    }

    private final boolean isAppBadgingVrboVariant() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.APP_BADGING_VRBO, true);
    }

    private final boolean isVariantCommunicationCenterInboxHcom() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.COMMUNICATION_CENTER_INBOX_HCOM, true);
    }

    private final boolean isVariantCommunicationCenterInboxVrbo() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.COMMUNICATION_CENTER_INBOX_VRBO, true);
    }

    private final boolean isVariantOfBookingConfirmationOnNotification() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.BOOKING_CONFIRMATION_INBOX_NOTIFICATIONS, true);
    }

    private final boolean isVariantOfCommunicationCenter() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.COMMUNICATION_CENTER, true);
    }

    private final boolean isVariantOfCommunicationCenterInboxBex() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.COMMUNICATION_CENTER_INBOX_BEX, true);
    }

    private final boolean isVariantOfGroupChatOnInbox() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.GROUP_CHATS_INBOX, true);
    }

    private final boolean isVariantOfInboxEnhancements() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS, true);
    }

    private final boolean isVariantOfInboxEnhancementsHcom() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS_HCOM, true);
    }

    private final boolean isVariantOfMPChatInbox() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MPCHAT_INBOX_VARIANT, true);
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean isCommunicationCenterEnabled(boolean checkForBadging) {
        if (shouldShowNotificationsTab() || shouldShowInboxTab()) {
            return true;
        }
        return checkForBadging && shouldShowAppBadging();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean isInboxInteractionsEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.INBOX_INTERACTIONS_STACK, true);
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean isNewUpdatesNotificationEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.NEW_UPDATES_NOTIFICATION_CONTENT, false, 2, null);
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public void reportCommunicationCenterExposure() {
        this.tnLEvaluator.report(TnLMVTValue.COMMUNICATION_CENTER);
        this.tnLEvaluator.report(TnLMVTValue.COMMUNICATION_CENTER_INBOX_BEX);
        this.tnLEvaluator.report(TnLMVTValue.COMMUNICATION_CENTER_INBOX_HCOM);
        this.tnLEvaluator.report(TnLMVTValue.COMMUNICATION_CENTER_INBOX_VRBO);
        this.tnLEvaluator.report(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS);
        this.tnLEvaluator.report(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS_HCOM);
        this.tnLEvaluator.report(TnLMVTValue.LTI_AA);
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowAppBadging() {
        return isAppBadgingVrboVariant();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowBookingConfirmationOnInbox() {
        return isVariantOfBookingConfirmationOnNotification();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowEnhancedInbox() {
        return isVariantOfInboxEnhancements() || isVariantOfInboxEnhancementsHcom();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowGroupChatsOnInbox() {
        return isVariantOfGroupChatOnInbox();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowInboxTab() {
        return isVariantOfCommunicationCenterInboxBex() || isVariantCommunicationCenterInboxHcom() || isVariantCommunicationCenterInboxVrbo();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowMPChatInbox() {
        return isVariantOfMPChatInbox();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterBucketingUtil
    public boolean shouldShowNotificationsTab() {
        return isVariantOfCommunicationCenter() || this.featureConfiguration.isCommunicationCenterEnabled();
    }
}
