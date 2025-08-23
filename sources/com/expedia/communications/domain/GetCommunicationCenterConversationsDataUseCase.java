package com.expedia.communications.domain;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.communications.data.repository.ConversationsEmptyStateRepository;
import com.expedia.communications.data.repository.ConversationsRepository;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;
import qs1.EmptyStateModel;

/* compiled from: GetCommunicationCenterConversationsDataUseCase.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/communications/domain/GetCommunicationCenterConversationsDataUseCase;", "", "Lcom/expedia/communications/data/repository/ConversationsRepository;", "conversationsRepository", "Lcom/expedia/communications/data/repository/ConversationsEmptyStateRepository;", "emptyStateRepository", "<init>", "(Lcom/expedia/communications/data/repository/ConversationsRepository;Lcom/expedia/communications/data/repository/ConversationsEmptyStateRepository;)V", "Law3/i;", "Lcom/expedia/communications/domain/CommunicationCenterConversationsUiState;", "invoke", "()Law3/i;", "Lcom/expedia/communications/data/repository/ConversationsRepository;", "Lcom/expedia/communications/data/repository/ConversationsEmptyStateRepository;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GetCommunicationCenterConversationsDataUseCase {
    public static final int $stable = 0;

    @NotNull
    private final ConversationsRepository conversationsRepository;

    @NotNull
    private final ConversationsEmptyStateRepository emptyStateRepository;

    /* compiled from: GetCommunicationCenterConversationsDataUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Lqs1/d;", "conversations", "Lqs1/h;", "emptyState", "Lcom/expedia/communications/domain/CommunicationCenterConversationsUiState;", "<anonymous>", "(Ljava/util/List;Lqs1/h;)Lcom/expedia/communications/domain/CommunicationCenterConversationsUiState;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.domain.GetCommunicationCenterConversationsDataUseCase$invoke$1", m123675f = "GetCommunicationCenterConversationsDataUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.domain.GetCommunicationCenterConversationsDataUseCase$invoke$1 */
    public static final class C141541 extends SuspendLambda implements Function3<List<? extends ConversationModel>, EmptyStateModel, Continuation<? super CommunicationCenterConversationsUiState>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C141541(Continuation<? super C141541> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(List<? extends ConversationModel> list, EmptyStateModel emptyStateModel, Continuation<? super CommunicationCenterConversationsUiState> continuation) {
            return invoke2((List<ConversationModel>) list, emptyStateModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return new CommunicationCenterConversationsUiState((List) this.L$0, (EmptyStateModel) this.L$1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<ConversationModel> list, EmptyStateModel emptyStateModel, Continuation<? super CommunicationCenterConversationsUiState> continuation) {
            C141541 c141541 = new C141541(continuation);
            c141541.L$0 = list;
            c141541.L$1 = emptyStateModel;
            return c141541.invokeSuspend(Unit.f159932a);
        }
    }

    public GetCommunicationCenterConversationsDataUseCase(@NotNull ConversationsRepository conversationsRepository, @NotNull ConversationsEmptyStateRepository emptyStateRepository) {
        Intrinsics.checkNotNullParameter(conversationsRepository, "conversationsRepository");
        Intrinsics.checkNotNullParameter(emptyStateRepository, "emptyStateRepository");
        this.conversationsRepository = conversationsRepository;
        this.emptyStateRepository = emptyStateRepository;
    }

    @NotNull
    public final InterfaceC5604i<CommunicationCenterConversationsUiState> invoke() {
        return C5608k.m25702o(this.conversationsRepository.getConversations(), this.emptyStateRepository.getEmptyState(), new C141541(null));
    }
}
