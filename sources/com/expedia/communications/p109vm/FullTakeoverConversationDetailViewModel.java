package com.expedia.communications.p109vm;

import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullTakeoverConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rH&J\b\u0010\u0011\u001a\u00020\u000bH&¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModel;", "Lcom/expedia/communications/vm/ConversationDetailViewModel;", "updateConversationStateUseCase", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "conversationDetailActionHandler", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "appContextSource", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "<init>", "(Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;)V", "fetchConversation", "", "itineraryNumber", "", CancelUrlParams.orderNumber, "orderLineId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "trackCloseConversation", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FullTakeoverConversationDetailViewModel extends ConversationDetailViewModel {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullTakeoverConversationDetailViewModel(@NotNull UpdateConversationStateUseCase updateConversationStateUseCase, @NotNull CommunicationCenterConversationActionHandler conversationDetailActionHandler, @NotNull CommunicationCenterAppContextSource appContextSource) {
        super(updateConversationStateUseCase, conversationDetailActionHandler, appContextSource);
        Intrinsics.checkNotNullParameter(updateConversationStateUseCase, "updateConversationStateUseCase");
        Intrinsics.checkNotNullParameter(conversationDetailActionHandler, "conversationDetailActionHandler");
        Intrinsics.checkNotNullParameter(appContextSource, "appContextSource");
    }

    public abstract void fetchConversation(@NotNull String conversationId);

    public abstract void fetchConversation(@NotNull String itineraryNumber, String orderNumber, String orderLineId);

    public abstract void trackCloseConversation();
}
