package com.expedia.communications.p109vm;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/vm/CommunicationCenterConversationDetailViewModel;", "", "", "cardJson", "", "updateCard", "(Ljava/lang/String;)V", "Law3/s0;", "Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "getConversationCard", "()Law3/s0;", "conversationCard", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterConversationDetailViewModel {
    @NotNull
    InterfaceC5625s0<ConversationTopBarUiState> getConversationCard();

    void updateCard(@NotNull String cardJson);
}
