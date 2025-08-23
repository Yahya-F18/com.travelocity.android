package com.expedia.communications.p109vm;

import androidx.view.C4089e1;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.communications.activity.ConversationGenericScreenUiState;
import com.expedia.communications.data.model.CommunicationCenterError;
import com.expedia.communications.data.model.GetConversationByIdModel;
import com.expedia.communications.domain.GetConversationByIdUseCase;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DeeplinkConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl;", "Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModel;", "updateConversationStateUseCase", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "conversationActionHandler", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "communicationCenterAppContextSource", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "getConversationByIdUseCase", "Lcom/expedia/communications/domain/GetConversationByIdUseCase;", "<init>", "(Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;Lcom/expedia/communications/domain/GetConversationByIdUseCase;)V", "fetchConversation", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "updateToErrorState", "error", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "handleSuccessState", "result", "Lcom/expedia/communications/data/model/GetConversationByIdModel;", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeeplinkConversationDetailViewModelImpl extends DeeplinkConversationDetailViewModel {

    @NotNull
    private final GetConversationByIdUseCase getConversationByIdUseCase;
    public static final int $stable = 8;

    /* compiled from: DeeplinkConversationDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.DeeplinkConversationDetailViewModelImpl$fetchConversation$1", m123675f = "DeeplinkConversationDetailViewModel.kt", m123676l = {44}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.DeeplinkConversationDetailViewModelImpl$fetchConversation$1 */
    public static final class C142311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142311(String str, Continuation<? super C142311> continuation) {
            super(2, continuation);
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeeplinkConversationDetailViewModelImpl.this.new C142311(this.$conversationId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                GetConversationByIdUseCase getConversationByIdUseCase = DeeplinkConversationDetailViewModelImpl.this.getConversationByIdUseCase;
                String str = this.$conversationId;
                this.label = 1;
                obj = getConversationByIdUseCase.invoke(str, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            GetConversationByIdModel getConversationByIdModel = (GetConversationByIdModel) obj;
            if (getConversationByIdModel == null) {
                DeeplinkConversationDetailViewModelImpl.updateToErrorState$default(DeeplinkConversationDetailViewModelImpl.this, null, 1, null);
                return Unit.f159932a;
            }
            if (getConversationByIdModel.getError() != null) {
                DeeplinkConversationDetailViewModelImpl.this.updateToErrorState(getConversationByIdModel.getError());
                return Unit.f159932a;
            }
            DeeplinkConversationDetailViewModelImpl.this.handleSuccessState(getConversationByIdModel);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplinkConversationDetailViewModelImpl(@NotNull UpdateConversationStateUseCase updateConversationStateUseCase, @NotNull CommunicationCenterConversationActionHandler conversationActionHandler, @NotNull CommunicationCenterAppContextSource communicationCenterAppContextSource, @NotNull GetConversationByIdUseCase getConversationByIdUseCase) {
        super(updateConversationStateUseCase, conversationActionHandler, communicationCenterAppContextSource);
        Intrinsics.checkNotNullParameter(updateConversationStateUseCase, "updateConversationStateUseCase");
        Intrinsics.checkNotNullParameter(conversationActionHandler, "conversationActionHandler");
        Intrinsics.checkNotNullParameter(communicationCenterAppContextSource, "communicationCenterAppContextSource");
        Intrinsics.checkNotNullParameter(getConversationByIdUseCase, "getConversationByIdUseCase");
        this.getConversationByIdUseCase = getConversationByIdUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessState(GetConversationByIdModel result) {
        ConversationModel conversation = result.getConversation();
        if (conversation != null) {
            updateUiState(new EGResult.Success(new ConversationGenericScreenUiState(new ConversationTopBarUiState(conversation.getCardId(), conversation.getParticipantId(), conversation.getConversationTypeModel().m196082b(), conversation.getTopBarModel(), conversation.getClickAnalytics(), conversation.getAuthor(), conversation.getAuthorChannel(), conversation.getSentDateTime(), !conversation.m196067j()), null, false, 6, null)));
        } else {
            updateToErrorState$default(this, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateToErrorState(CommunicationCenterError error) {
        updateUiState(new EGResult.Error(new ConversationGenericScreenUiState(null, error, false, 5, null), new Throwable()));
    }

    public static /* synthetic */ void updateToErrorState$default(DeeplinkConversationDetailViewModelImpl deeplinkConversationDetailViewModelImpl, CommunicationCenterError communicationCenterError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            communicationCenterError = CommunicationCenterError.GenericError.INSTANCE;
        }
        deeplinkConversationDetailViewModelImpl.updateToErrorState(communicationCenterError);
    }

    @Override // com.expedia.communications.p109vm.DeeplinkConversationDetailViewModel
    public void fetchConversation(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        updateUiState(new EGResult.Loading(null));
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C142311(conversationId, null), 2, null);
    }
}
