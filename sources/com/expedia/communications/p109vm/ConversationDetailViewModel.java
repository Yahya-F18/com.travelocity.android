package com.expedia.communications.p109vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.communications.activity.ConversationGenericScreenUiState;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ur1.CommunicationCenterAppContext;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\u0011\u001a\u00020\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR%\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/communications/vm/ConversationDetailViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "updateConversationStateUseCase", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationDetailActionHandler", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "communicationCenterAppContextSource", "<init>", "(Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cardId", "", "onSuccess", "markAsSeen", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/communications/activity/ConversationGenericScreenUiState;", "data", "updateUiState", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "getConversationDetailActionHandler", "()Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "Law3/e0;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "Lur1/e;", "appContext", "Lur1/e;", "getAppContext", "()Lur1/e;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ConversationDetailViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> _uiState;

    @NotNull
    private final CommunicationCenterAppContext appContext;

    @NotNull
    private final CommunicationCenterConversationActionHandler conversationDetailActionHandler;

    @NotNull
    private final InterfaceC5625s0<EGResult<ConversationGenericScreenUiState>> uiState;

    @NotNull
    private final UpdateConversationStateUseCase updateConversationStateUseCase;

    /* compiled from: ConversationDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.ConversationDetailViewModel$markAsSeen$1", m123675f = "ConversationDetailViewModel.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.ConversationDetailViewModel$markAsSeen$1 */
    public static final class C142301 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Unit> $onSuccess;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C142301(Function1<? super String, Unit> function1, Continuation<? super C142301> continuation) {
            super(2, continuation);
            this.$onSuccess = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConversationDetailViewModel.this.new C142301(this.$onSuccess, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ConversationTopBarUiState conversationTopBarUiState;
            Function1<String, Unit> function1;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ConversationGenericScreenUiState data = ConversationDetailViewModel.this.getUiState().getValue().getData();
                ConversationTopBarUiState topBarUiState = data != null ? data.getTopBarUiState() : null;
                ConversationDetailViewModel conversationDetailViewModel = ConversationDetailViewModel.this;
                Function1<String, Unit> function12 = this.$onSuccess;
                if (topBarUiState != null && !topBarUiState.isRead()) {
                    UpdateConversationStateUseCase updateConversationStateUseCase = conversationDetailViewModel.updateConversationStateUseCase;
                    String author = topBarUiState.getAuthor();
                    String authorChannel = topBarUiState.getAuthorChannel();
                    String cardId = topBarUiState.getCardId();
                    String sentDateTime = topBarUiState.getSentDateTime();
                    this.L$0 = function12;
                    this.L$1 = topBarUiState;
                    this.label = 1;
                    Object objInvoke = updateConversationStateUseCase.invoke(author, authorChannel, cardId, sentDateTime, this);
                    if (objInvoke == objM68194g) {
                        return objM68194g;
                    }
                    conversationTopBarUiState = topBarUiState;
                    obj = objInvoke;
                    function1 = function12;
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationTopBarUiState = (ConversationTopBarUiState) this.L$1;
            function1 = (Function1) this.L$0;
            ResultKt.m122984b(obj);
            if (((Boolean) obj).booleanValue()) {
                function1.invoke(conversationTopBarUiState.getCardId());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142301) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ConversationDetailViewModel(@NotNull UpdateConversationStateUseCase updateConversationStateUseCase, @NotNull CommunicationCenterConversationActionHandler conversationDetailActionHandler, @NotNull CommunicationCenterAppContextSource communicationCenterAppContextSource) {
        Intrinsics.checkNotNullParameter(updateConversationStateUseCase, "updateConversationStateUseCase");
        Intrinsics.checkNotNullParameter(conversationDetailActionHandler, "conversationDetailActionHandler");
        Intrinsics.checkNotNullParameter(communicationCenterAppContextSource, "communicationCenterAppContextSource");
        this.updateConversationStateUseCase = updateConversationStateUseCase;
        this.conversationDetailActionHandler = conversationDetailActionHandler;
        InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> interfaceC5597e0M25784a = C5629u0.m25784a(new EGResult.Loading(null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        this.appContext = communicationCenterAppContextSource.provideAppContext();
    }

    @NotNull
    public final CommunicationCenterAppContext getAppContext() {
        return this.appContext;
    }

    @NotNull
    public final CommunicationCenterConversationActionHandler getConversationDetailActionHandler() {
        return this.conversationDetailActionHandler;
    }

    @NotNull
    public final InterfaceC5625s0<EGResult<ConversationGenericScreenUiState>> getUiState() {
        return this.uiState;
    }

    public void markAsSeen(@NotNull Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C142301(onSuccess, null), 2, null);
    }

    public final void updateUiState(@NotNull EGResult<ConversationGenericScreenUiState> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._uiState.setValue(data);
    }
}
