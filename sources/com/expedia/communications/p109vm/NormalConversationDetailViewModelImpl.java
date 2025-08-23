package com.expedia.communications.p109vm;

import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.communications.activity.ConversationGenericScreenUiState;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import com.expedia.communications.util.GenericUtilKt;
import gs1.ConversationTopBarDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl;", "Lcom/expedia/communications/vm/NormalConversationDetailViewModel;", "updateConversationStateUseCase", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "conversationDetailActionHandler", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "appContextSource", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "bucketingUtil", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "<init>", "(Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;)V", "updateCard", "", "cardJson", "", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NormalConversationDetailViewModelImpl extends NormalConversationDetailViewModel {

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalConversationDetailViewModelImpl(@NotNull UpdateConversationStateUseCase updateConversationStateUseCase, @NotNull CommunicationCenterConversationActionHandler conversationDetailActionHandler, @NotNull CommunicationCenterAppContextSource appContextSource, @NotNull CommunicationCenterBucketingUtil bucketingUtil) {
        super(updateConversationStateUseCase, conversationDetailActionHandler, appContextSource);
        Intrinsics.checkNotNullParameter(updateConversationStateUseCase, "updateConversationStateUseCase");
        Intrinsics.checkNotNullParameter(conversationDetailActionHandler, "conversationDetailActionHandler");
        Intrinsics.checkNotNullParameter(appContextSource, "appContextSource");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.bucketingUtil = bucketingUtil;
    }

    @Override // com.expedia.communications.p109vm.NormalConversationDetailViewModel
    public void updateCard(@NotNull String cardJson) {
        Intrinsics.checkNotNullParameter(cardJson, "cardJson");
        ConversationTopBarDto conversationTopBarDto = GenericUtilKt.toConversationTopBarDto(cardJson);
        if (conversationTopBarDto != null) {
            updateUiState(new EGResult.Success(new ConversationGenericScreenUiState(new ConversationTopBarUiState(conversationTopBarDto), null, this.bucketingUtil.shouldShowMPChatInbox(), 2, null)));
        }
    }
}
