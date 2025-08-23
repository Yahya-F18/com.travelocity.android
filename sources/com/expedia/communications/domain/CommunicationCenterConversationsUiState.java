package com.expedia.communications.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;
import qs1.EmptyStateModel;

/* compiled from: GetCommunicationCenterConversationsDataUseCase.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/communications/domain/CommunicationCenterConversationsUiState;", "", "", "Lqs1/d;", "conversations", "Lqs1/h;", "emptyStateModel", "<init>", "(Ljava/util/List;Lqs1/h;)V", "component1", "()Ljava/util/List;", "component2", "()Lqs1/h;", "copy", "(Ljava/util/List;Lqs1/h;)Lcom/expedia/communications/domain/CommunicationCenterConversationsUiState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConversations", "Lqs1/h;", "getEmptyStateModel", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CommunicationCenterConversationsUiState {
    public static final int $stable = 8;

    @NotNull
    private final List<ConversationModel> conversations;
    private final EmptyStateModel emptyStateModel;

    public CommunicationCenterConversationsUiState(@NotNull List<ConversationModel> conversations, EmptyStateModel emptyStateModel) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        this.conversations = conversations;
        this.emptyStateModel = emptyStateModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommunicationCenterConversationsUiState copy$default(CommunicationCenterConversationsUiState communicationCenterConversationsUiState, List list, EmptyStateModel emptyStateModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = communicationCenterConversationsUiState.conversations;
        }
        if ((i14 & 2) != 0) {
            emptyStateModel = communicationCenterConversationsUiState.emptyStateModel;
        }
        return communicationCenterConversationsUiState.copy(list, emptyStateModel);
    }

    @NotNull
    public final List<ConversationModel> component1() {
        return this.conversations;
    }

    /* renamed from: component2, reason: from getter */
    public final EmptyStateModel getEmptyStateModel() {
        return this.emptyStateModel;
    }

    @NotNull
    public final CommunicationCenterConversationsUiState copy(@NotNull List<ConversationModel> conversations, EmptyStateModel emptyStateModel) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        return new CommunicationCenterConversationsUiState(conversations, emptyStateModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterConversationsUiState)) {
            return false;
        }
        CommunicationCenterConversationsUiState communicationCenterConversationsUiState = (CommunicationCenterConversationsUiState) other;
        return Intrinsics.m123810e(this.conversations, communicationCenterConversationsUiState.conversations) && Intrinsics.m123810e(this.emptyStateModel, communicationCenterConversationsUiState.emptyStateModel);
    }

    @NotNull
    public final List<ConversationModel> getConversations() {
        return this.conversations;
    }

    public final EmptyStateModel getEmptyStateModel() {
        return this.emptyStateModel;
    }

    public int hashCode() {
        int iHashCode = this.conversations.hashCode() * 31;
        EmptyStateModel emptyStateModel = this.emptyStateModel;
        return iHashCode + (emptyStateModel == null ? 0 : emptyStateModel.hashCode());
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterConversationsUiState(conversations=" + this.conversations + ", emptyStateModel=" + this.emptyStateModel + ")";
    }
}
