package com.expedia.communications.domain;

import com.expedia.communications.data.model.CreateConversationTripInviteModel;
import com.expedia.communications.data.repository.ConversationsRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreateConversationTripInvitationUseCase.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/communications/domain/CreateConversationTripInvitationUseCase;", "", "conversationsRepository", "Lcom/expedia/communications/data/repository/ConversationsRepository;", "<init>", "(Lcom/expedia/communications/data/repository/ConversationsRepository;)V", "invoke", "Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", "tripViewId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreateConversationTripInvitationUseCase {
    public static final int $stable = 8;

    @NotNull
    private final ConversationsRepository conversationsRepository;

    public CreateConversationTripInvitationUseCase(@NotNull ConversationsRepository conversationsRepository) {
        Intrinsics.checkNotNullParameter(conversationsRepository, "conversationsRepository");
        this.conversationsRepository = conversationsRepository;
    }

    public final Object invoke(@NotNull String str, @NotNull Continuation<? super CreateConversationTripInviteModel> continuation) {
        return this.conversationsRepository.createConversationTripInvite(str, continuation);
    }
}
