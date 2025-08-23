package com.expedia.communications.activity;

import androidx.view.C4089e1;
import as1.AnalyticsUiState;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.data.model.CommunicationCenterError;
import com.expedia.communications.data.model.CreateOrResumeConversationModel;
import com.expedia.communications.domain.CreateOrResumeConversationUseCase;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.o20;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;
import ur1.CommunicationCenterAppContext;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationViewModel.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R&\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020/058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lcom/expedia/communications/activity/ConversationViewModelImpl;", "Lcom/expedia/communications/activity/ConversationViewModel;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "tracking", "Lcom/expedia/communications/domain/CreateOrResumeConversationUseCase;", "createOrResumeConversationUseCase", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationActionHandlerImpl", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "appContextSource", "<init>", "(Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lcom/expedia/communications/domain/CreateOrResumeConversationUseCase;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;)V", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "error", "", "handleErrorState", "(Lcom/expedia/communications/data/model/CommunicationCenterError;)V", "updateToErrorState", "Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "result", "handleSuccessState", "(Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;)V", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "fetchConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackCloseConversation", "()V", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Lcom/expedia/communications/domain/CreateOrResumeConversationUseCase;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/communications/activity/ConversationGenericScreenUiState;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "Ln0/i1;", "Lur1/e;", "_communicationCenterAppContext", "Ln0/i1;", "getConversationDetailActionHandler", "()Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationDetailActionHandler", "Ln0/d3;", "getCommunicationCenterAppContext", "()Ln0/d3;", "communicationCenterAppContext", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ConversationViewModelImpl extends ConversationViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53449i1<CommunicationCenterAppContext> _communicationCenterAppContext;

    @NotNull
    private final InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> _uiState;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final CommunicationCenterConversationActionHandler conversationActionHandlerImpl;

    @NotNull
    private final CreateOrResumeConversationUseCase createOrResumeConversationUseCase;

    @NotNull
    private final CommunicationCenterTracking tracking;

    @NotNull
    private final InterfaceC5625s0<EGResult<ConversationGenericScreenUiState>> uiState;

    /* compiled from: ConversationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.activity.ConversationViewModelImpl$fetchConversation$2", m123675f = "ConversationViewModel.kt", m123676l = {69}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.activity.ConversationViewModelImpl$fetchConversation$2 */
    public static final class C140972 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $itineraryNumber;
        final /* synthetic */ String $orderLineId;
        final /* synthetic */ String $orderNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C140972(String str, String str2, String str3, Continuation<? super C140972> continuation) {
            super(2, continuation);
            this.$itineraryNumber = str;
            this.$orderNumber = str2;
            this.$orderLineId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConversationViewModelImpl.this.new C140972(this.$itineraryNumber, this.$orderNumber, this.$orderLineId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CreateOrResumeConversationUseCase createOrResumeConversationUseCase = ConversationViewModelImpl.this.createOrResumeConversationUseCase;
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
                ConversationViewModelImpl.updateToErrorState$default(ConversationViewModelImpl.this, null, 1, null);
                return Unit.f159932a;
            }
            if (createOrResumeConversationModel.getErrorMessage() != null) {
                ConversationViewModelImpl.this.handleErrorState(createOrResumeConversationModel.getErrorMessage());
                return Unit.f159932a;
            }
            ConversationViewModelImpl.this.handleSuccessState(createOrResumeConversationModel);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C140972) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ConversationViewModelImpl(@NotNull CommunicationCenterTracking tracking, @NotNull CreateOrResumeConversationUseCase createOrResumeConversationUseCase, @NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull CommunicationCenterConversationActionHandler conversationActionHandlerImpl, @NotNull CommunicationCenterAppContextSource appContextSource) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(createOrResumeConversationUseCase, "createOrResumeConversationUseCase");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(conversationActionHandlerImpl, "conversationActionHandlerImpl");
        Intrinsics.checkNotNullParameter(appContextSource, "appContextSource");
        this.tracking = tracking;
        this.createOrResumeConversationUseCase = createOrResumeConversationUseCase;
        this.bucketingUtil = bucketingUtil;
        this.conversationActionHandlerImpl = conversationActionHandlerImpl;
        InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> interfaceC5597e0M25784a = C5629u0.m25784a(new EGResult.Loading(null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this._communicationCenterAppContext = C53513x2.m167685f(appContextSource.provideAppContext(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleErrorState(CommunicationCenterError error) {
        updateToErrorState(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessState(CreateOrResumeConversationModel result) {
        EGResult<ConversationGenericScreenUiState> value;
        String conversationId;
        String participantId;
        o20 o20Var;
        AbstractC62997f.b entityDetail;
        AnalyticsUiState backClickAnalyticsUiState;
        String author;
        String authorChannel;
        String sentDateTime;
        Boolean boolIsRead;
        AnalyticsUiState impressionAnalytics = result.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            this.tracking.trackAnalyticsUiState(impressionAnalytics);
        }
        InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
            conversationId = result.getConversationId();
            participantId = result.getParticipantId();
            o20Var = o20.f196770g;
            entityDetail = result.getEntityDetail();
            backClickAnalyticsUiState = result.getBackClickAnalyticsUiState();
            author = result.getAuthor();
            authorChannel = result.getAuthorChannel();
            sentDateTime = result.getSentDateTime();
            boolIsRead = result.isRead();
        } while (!interfaceC5597e0.compareAndSet(value, new EGResult.Success(new ConversationGenericScreenUiState(new ConversationTopBarUiState(conversationId, participantId, o20Var, entityDetail, backClickAnalyticsUiState, author, authorChannel, sentDateTime, boolIsRead != null ? boolIsRead.booleanValue() : false), null, this.bucketingUtil.shouldShowMPChatInbox(), 2, null))));
    }

    private final void updateToErrorState(CommunicationCenterError error) {
        InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> interfaceC5597e0 = this._uiState;
        while (true) {
            CommunicationCenterError communicationCenterError = error;
            if (interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new EGResult.Error(new ConversationGenericScreenUiState(null, communicationCenterError, false, 5, null), new Throwable()))) {
                return;
            } else {
                error = communicationCenterError;
            }
        }
    }

    public static /* synthetic */ void updateToErrorState$default(ConversationViewModelImpl conversationViewModelImpl, CommunicationCenterError communicationCenterError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            communicationCenterError = CommunicationCenterError.GenericError.INSTANCE;
        }
        conversationViewModelImpl.updateToErrorState(communicationCenterError);
    }

    @Override // com.expedia.communications.activity.ConversationViewModel
    public void fetchConversation(@NotNull String itineraryNumber, String orderNumber, String orderLineId) {
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        InterfaceC5597e0<EGResult<ConversationGenericScreenUiState>> interfaceC5597e0 = this._uiState;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new EGResult.Loading(null))) {
        }
        if (StringsKt.m130339n0(itineraryNumber)) {
            updateToErrorState$default(this, null, 1, null);
        } else {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C140972(itineraryNumber, orderNumber, orderLineId, null), 3, null);
        }
    }

    @Override // com.expedia.communications.activity.ConversationViewModel
    @NotNull
    public InterfaceC53426d3<CommunicationCenterAppContext> getCommunicationCenterAppContext() {
        return this._communicationCenterAppContext;
    }

    @Override // com.expedia.communications.activity.ConversationViewModel
    @NotNull
    /* renamed from: getConversationDetailActionHandler, reason: from getter */
    public CommunicationCenterConversationActionHandler getConversationActionHandlerImpl() {
        return this.conversationActionHandlerImpl;
    }

    @Override // com.expedia.communications.activity.ConversationViewModel
    @NotNull
    public InterfaceC5625s0<EGResult<ConversationGenericScreenUiState>> getUiState() {
        return this.uiState;
    }

    @Override // com.expedia.communications.activity.ConversationViewModel
    public void trackCloseConversation() {
        ConversationTopBarUiState topBarUiState;
        AnalyticsUiState backClickAnalytics;
        ConversationGenericScreenUiState data = this._uiState.getValue().getData();
        if (data == null || (topBarUiState = data.getTopBarUiState()) == null || (backClickAnalytics = topBarUiState.getBackClickAnalytics()) == null) {
            this.tracking.trackFullTakeOverConversationBackClick();
        } else {
            this.tracking.trackAnalyticsUiState(backClickAnalytics);
        }
    }
}
