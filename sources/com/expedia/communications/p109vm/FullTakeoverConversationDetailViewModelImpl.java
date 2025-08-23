package com.expedia.communications.p109vm;

import androidx.view.C4089e1;
import as1.AnalyticsUiState;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.activity.ConversationGenericScreenUiState;
import com.expedia.communications.data.model.CommunicationCenterError;
import com.expedia.communications.data.model.CreateOrResumeConversationModel;
import com.expedia.communications.data.model.GetConversationByIdModel;
import com.expedia.communications.domain.CreateOrResumeConversationUseCase;
import com.expedia.communications.domain.GetConversationByIdUseCase;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.communications.tracking.CommunicationCenterTracking;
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
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o20;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;
import qs1.ConversationModel;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FullTakeoverConversationDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020!H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, m122960d2 = {"Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModelImpl;", "Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModel;", "updateConversationStateUseCase", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "conversationDetailActionHandler", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "appContextSource", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "tracking", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "createOrResumeConversationUseCase", "Lcom/expedia/communications/domain/CreateOrResumeConversationUseCase;", "getConversationByIdUseCase", "Lcom/expedia/communications/domain/GetConversationByIdUseCase;", "bucketingUtil", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "<init>", "(Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lcom/expedia/communications/domain/CreateOrResumeConversationUseCase;Lcom/expedia/communications/domain/GetConversationByIdUseCase;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;)V", "fetchConversation", "", "itineraryNumber", "", CancelUrlParams.orderNumber, "orderLineId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "trackCloseConversation", "handleErrorState", "error", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "updateToErrorState", "handleSuccessState", "result", "Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "Lcom/expedia/communications/data/model/GetConversationByIdModel;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FullTakeoverConversationDetailViewModelImpl extends FullTakeoverConversationDetailViewModel {
    public static final int $stable = 0;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final CreateOrResumeConversationUseCase createOrResumeConversationUseCase;

    @NotNull
    private final GetConversationByIdUseCase getConversationByIdUseCase;

    @NotNull
    private final CommunicationCenterTracking tracking;

    /* compiled from: FullTakeoverConversationDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.FullTakeoverConversationDetailViewModelImpl$fetchConversation$1", m123675f = "FullTakeoverConversationDetailViewModel.kt", m123676l = {66}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.FullTakeoverConversationDetailViewModelImpl$fetchConversation$1 */
    public static final class C142331 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $itineraryNumber;
        final /* synthetic */ String $orderLineId;
        final /* synthetic */ String $orderNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142331(String str, String str2, String str3, Continuation<? super C142331> continuation) {
            super(2, continuation);
            this.$itineraryNumber = str;
            this.$orderNumber = str2;
            this.$orderLineId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullTakeoverConversationDetailViewModelImpl.this.new C142331(this.$itineraryNumber, this.$orderNumber, this.$orderLineId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CreateOrResumeConversationUseCase createOrResumeConversationUseCase = FullTakeoverConversationDetailViewModelImpl.this.createOrResumeConversationUseCase;
                String str = this.$itineraryNumber;
                String str2 = this.$orderNumber;
                String str3 = this.$orderLineId;
                this.label = 1;
                obj = createOrResumeConversationUseCase.invoke(str, str2, str3, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            CreateOrResumeConversationModel createOrResumeConversationModel = (CreateOrResumeConversationModel) obj;
            if (createOrResumeConversationModel == null) {
                FullTakeoverConversationDetailViewModelImpl.updateToErrorState$default(FullTakeoverConversationDetailViewModelImpl.this, null, 1, null);
                return Unit.f159932a;
            }
            if (createOrResumeConversationModel.getErrorMessage() != null) {
                FullTakeoverConversationDetailViewModelImpl.this.handleErrorState(createOrResumeConversationModel.getErrorMessage());
                return Unit.f159932a;
            }
            FullTakeoverConversationDetailViewModelImpl.this.handleSuccessState(createOrResumeConversationModel);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142331) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FullTakeoverConversationDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.FullTakeoverConversationDetailViewModelImpl$fetchConversation$2", m123675f = "FullTakeoverConversationDetailViewModel.kt", m123676l = {85}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.FullTakeoverConversationDetailViewModelImpl$fetchConversation$2 */
    public static final class C142342 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142342(String str, Continuation<? super C142342> continuation) {
            super(2, continuation);
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FullTakeoverConversationDetailViewModelImpl.this.new C142342(this.$conversationId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                GetConversationByIdUseCase getConversationByIdUseCase = FullTakeoverConversationDetailViewModelImpl.this.getConversationByIdUseCase;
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
                FullTakeoverConversationDetailViewModelImpl.updateToErrorState$default(FullTakeoverConversationDetailViewModelImpl.this, null, 1, null);
                return Unit.f159932a;
            }
            if (getConversationByIdModel.getError() != null) {
                FullTakeoverConversationDetailViewModelImpl.this.updateToErrorState(getConversationByIdModel.getError());
                return Unit.f159932a;
            }
            FullTakeoverConversationDetailViewModelImpl.this.handleSuccessState(getConversationByIdModel);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142342) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullTakeoverConversationDetailViewModelImpl(@NotNull UpdateConversationStateUseCase updateConversationStateUseCase, @NotNull CommunicationCenterConversationActionHandler conversationDetailActionHandler, @NotNull CommunicationCenterAppContextSource appContextSource, @NotNull CommunicationCenterTracking tracking, @NotNull CreateOrResumeConversationUseCase createOrResumeConversationUseCase, @NotNull GetConversationByIdUseCase getConversationByIdUseCase, @NotNull CommunicationCenterBucketingUtil bucketingUtil) {
        super(updateConversationStateUseCase, conversationDetailActionHandler, appContextSource);
        Intrinsics.checkNotNullParameter(updateConversationStateUseCase, "updateConversationStateUseCase");
        Intrinsics.checkNotNullParameter(conversationDetailActionHandler, "conversationDetailActionHandler");
        Intrinsics.checkNotNullParameter(appContextSource, "appContextSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(createOrResumeConversationUseCase, "createOrResumeConversationUseCase");
        Intrinsics.checkNotNullParameter(getConversationByIdUseCase, "getConversationByIdUseCase");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.tracking = tracking;
        this.createOrResumeConversationUseCase = createOrResumeConversationUseCase;
        this.getConversationByIdUseCase = getConversationByIdUseCase;
        this.bucketingUtil = bucketingUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleErrorState(CommunicationCenterError error) {
        updateToErrorState(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessState(CreateOrResumeConversationModel result) {
        AnalyticsUiState impressionAnalytics = result.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            this.tracking.trackAnalyticsUiState(impressionAnalytics);
        }
        String conversationId = result.getConversationId();
        String participantId = result.getParticipantId();
        o20 o20Var = o20.f196770g;
        AbstractC62997f.b entityDetail = result.getEntityDetail();
        AnalyticsUiState backClickAnalyticsUiState = result.getBackClickAnalyticsUiState();
        String author = result.getAuthor();
        String authorChannel = result.getAuthorChannel();
        String sentDateTime = result.getSentDateTime();
        Boolean boolIsRead = result.isRead();
        updateUiState(new EGResult.Success(new ConversationGenericScreenUiState(new ConversationTopBarUiState(conversationId, participantId, o20Var, entityDetail, backClickAnalyticsUiState, author, authorChannel, sentDateTime, boolIsRead != null ? boolIsRead.booleanValue() : false), null, this.bucketingUtil.shouldShowMPChatInbox(), 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateToErrorState(CommunicationCenterError error) {
        updateUiState(new EGResult.Error(new ConversationGenericScreenUiState(null, error, false, 5, null), new Throwable()));
    }

    public static /* synthetic */ void updateToErrorState$default(FullTakeoverConversationDetailViewModelImpl fullTakeoverConversationDetailViewModelImpl, CommunicationCenterError communicationCenterError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            communicationCenterError = CommunicationCenterError.GenericError.INSTANCE;
        }
        fullTakeoverConversationDetailViewModelImpl.updateToErrorState(communicationCenterError);
    }

    @Override // com.expedia.communications.p109vm.FullTakeoverConversationDetailViewModel
    public void fetchConversation(@NotNull String itineraryNumber, String orderNumber, String orderLineId) {
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        updateUiState(new EGResult.Loading(null));
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C142331(itineraryNumber, orderNumber, orderLineId, null), 2, null);
    }

    @Override // com.expedia.communications.p109vm.FullTakeoverConversationDetailViewModel
    public void trackCloseConversation() {
        ConversationTopBarUiState topBarUiState;
        AnalyticsUiState backClickAnalytics;
        ConversationGenericScreenUiState data = getUiState().getValue().getData();
        if (data == null || (topBarUiState = data.getTopBarUiState()) == null || (backClickAnalytics = topBarUiState.getBackClickAnalytics()) == null) {
            this.tracking.trackFullTakeOverConversationBackClick();
        } else {
            this.tracking.trackAnalyticsUiState(backClickAnalytics);
        }
    }

    @Override // com.expedia.communications.p109vm.FullTakeoverConversationDetailViewModel
    public void fetchConversation(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        updateUiState(new EGResult.Loading(null));
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C142342(conversationId, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessState(GetConversationByIdModel result) {
        AnalyticsUiState impressionAnalytics;
        ConversationModel conversation = result.getConversation();
        if (conversation != null && (impressionAnalytics = conversation.getImpressionAnalytics()) != null) {
            this.tracking.trackAnalyticsUiState(impressionAnalytics);
        }
        ConversationModel conversation2 = result.getConversation();
        if (conversation2 != null) {
            updateUiState(new EGResult.Success(new ConversationGenericScreenUiState(new ConversationTopBarUiState(conversation2.getCardId(), conversation2.getParticipantId(), conversation2.getConversationTypeModel().m196082b(), conversation2.getTopBarModel(), conversation2.getClickAnalytics(), conversation2.getAuthor(), conversation2.getAuthorChannel(), conversation2.getSentDateTime(), !conversation2.m196067j()), null, false, 6, null)));
        } else {
            updateToErrorState$default(this, null, 1, null);
        }
    }
}
