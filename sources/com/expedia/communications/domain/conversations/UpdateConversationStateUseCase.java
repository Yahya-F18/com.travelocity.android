package com.expedia.communications.domain.conversations;

import com.expedia.communications.data.repository.ConversationsRepository;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdateConversationStateUseCase.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0086B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "", "conversationsRepository", "Lcom/expedia/communications/data/repository/ConversationsRepository;", "<init>", "(Lcom/expedia/communications/data/repository/ConversationsRepository;)V", "invoke", "", "author", "", "authorChannel", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "sentDateTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UpdateConversationStateUseCase {
    public static final int $stable = 8;

    @NotNull
    private final ConversationsRepository conversationsRepository;

    public UpdateConversationStateUseCase(@NotNull ConversationsRepository conversationsRepository) {
        Intrinsics.checkNotNullParameter(conversationsRepository, "conversationsRepository");
        this.conversationsRepository = conversationsRepository;
    }

    public final Object invoke(String str, String str2, @NotNull String str3, String str4, @NotNull Continuation<? super Boolean> continuation) {
        return this.conversationsRepository.updateConversationState(str, str2, str3, str4, continuation);
    }
}
