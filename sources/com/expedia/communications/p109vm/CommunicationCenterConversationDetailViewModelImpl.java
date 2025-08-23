package com.expedia.communications.p109vm;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.communications.util.GenericUtilKt;
import gs1.ConversationTopBarDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/communications/vm/CommunicationCenterConversationDetailViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/communications/vm/CommunicationCenterConversationDetailViewModel;", "<init>", "()V", "", "cardJson", "", "updateCard", "(Ljava/lang/String;)V", "Law3/e0;", "Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "_conversationCard", "Law3/e0;", "Law3/s0;", "getConversationCard", "()Law3/s0;", "conversationCard", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterConversationDetailViewModelImpl extends AbstractC4086d1 implements CommunicationCenterConversationDetailViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<ConversationTopBarUiState> _conversationCard = C5629u0.m25784a(null);

    @Override // com.expedia.communications.p109vm.CommunicationCenterConversationDetailViewModel
    @NotNull
    public InterfaceC5625s0<ConversationTopBarUiState> getConversationCard() {
        return this._conversationCard;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterConversationDetailViewModel
    public void updateCard(@NotNull String cardJson) {
        Intrinsics.checkNotNullParameter(cardJson, "cardJson");
        ConversationTopBarDto conversationTopBarDto = GenericUtilKt.toConversationTopBarDto(cardJson);
        if (conversationTopBarDto != null) {
            this._conversationCard.setValue(new ConversationTopBarUiState(conversationTopBarDto));
        }
    }
}
