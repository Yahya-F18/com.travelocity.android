package com.expedia.communications.p109vm;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.communications.p109vm.ConversationDetailsActions;
import com.expedia.communications.performance.VrboInboxConversationDetailComponentsKt;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.performance.tracker.model.ScreenId;
import du3.C23268a;
import fw3.C28469j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommCenterConversationDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006&"}, m122960d2 = {"Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModelImpl;", "Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModel;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangedModel", "Lur1/d;", "commCenterClickProvider", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communicationCenterTracking", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lur1/d;Lcom/expedia/communications/tracking/CommunicationCenterTracking;Ltj0/c0;)V", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "refreshConversationDetailsScreen", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lur1/d;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Law3/d0;", "Lcom/expedia/communications/vm/ConversationDetailsActions;", "_conversationDetailsState", "Law3/d0;", "_conversationIdState", "Ltz2/w;", "getLocalTracking", "()Ltz2/w;", "localTracking", "getClickProvider", "()Lur1/d;", "clickProvider", "Law3/i0;", "getConversationDetailsState", "()Law3/i0;", "conversationDetailsState", "getConversationIdState", "conversationIdState", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommCenterConversationDetailsViewModelImpl extends CommCenterConversationDetailsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<ConversationDetailsActions> _conversationDetailsState;

    @NotNull
    private final InterfaceC5595d0<String> _conversationIdState;

    @NotNull
    private final C76257d commCenterClickProvider;

    @NotNull
    private final CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangedModel;

    /* compiled from: CommCenterConversationDetailsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$1", m123675f = "CommCenterConversationDetailsViewModel.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$1 */
    public static final class C142201 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CommCenterConversationDetailsViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000b\u0010\u0002\u001a\u00070\u0003¢\u0006\u0002\b\u0004H\n"}, m122960d2 = {"<anonymous>", "", "it", "", "Lkotlin/jvm/internal/EnhancedNullability;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$1$1", m123675f = "CommCenterConversationDetailsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CommCenterConversationDetailsViewModelImpl this$0;

            /* compiled from: CommCenterConversationDetailsViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$1$1$1", m123675f = "CommCenterConversationDetailsViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894411 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CommCenterConversationDetailsViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C894411(CommCenterConversationDetailsViewModelImpl commCenterConversationDetailsViewModelImpl, Continuation<? super C894411> continuation) {
                    super(2, continuation);
                    this.this$0 = commCenterConversationDetailsViewModelImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C894411(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5595d0 interfaceC5595d0 = this.this$0._conversationDetailsState;
                        ConversationDetailsActions.RefreshScreenOnLoginChange refreshScreenOnLoginChange = ConversationDetailsActions.RefreshScreenOnLoginChange.INSTANCE;
                        this.label = 1;
                        if (interfaceC5595d0.emit(refreshScreenOnLoginChange, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C894411) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CommCenterConversationDetailsViewModelImpl commCenterConversationDetailsViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = commCenterConversationDetailsViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(bool, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C84086k.m264625d(C4089e1.m18680a(this.this$0), null, null, new C894411(this.this$0, null), 3, null);
                return Unit.f159932a;
            }
        }

        public C142201(Continuation<? super C142201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommCenterConversationDetailsViewModelImpl.this.new C142201(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(CommCenterConversationDetailsViewModelImpl.this.userLoginStateChangedModel.getUserLoginStateChanged()));
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CommCenterConversationDetailsViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25707t, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142201) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommCenterConversationDetailsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$refreshConversationDetailsScreen$1", m123675f = "CommCenterConversationDetailsViewModel.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.CommCenterConversationDetailsViewModelImpl$refreshConversationDetailsScreen$1 */
    public static final class C142211 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142211(String str, Continuation<? super C142211> continuation) {
            super(2, continuation);
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommCenterConversationDetailsViewModelImpl.this.new C142211(this.$conversationId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CommCenterConversationDetailsViewModelImpl.this._conversationIdState;
                String str = this.$conversationId;
                this.label = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142211) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommCenterConversationDetailsViewModelImpl(@NotNull UserLoginStateChangeListener userLoginStateChangedModel, @NotNull C76257d commCenterClickProvider, @NotNull CommunicationCenterTracking communicationCenterTracking, @NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(userLoginStateChangedModel, "userLoginStateChangedModel");
        Intrinsics.checkNotNullParameter(commCenterClickProvider, "commCenterClickProvider");
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "communicationCenterTracking");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.userLoginStateChangedModel = userLoginStateChangedModel;
        this.commCenterClickProvider = commCenterClickProvider;
        this.communicationCenterTracking = communicationCenterTracking;
        this._conversationDetailsState = C5609k0.m25715b(0, 0, null, 7, null);
        this._conversationIdState = C5609k0.m25715b(0, 0, null, 7, null);
        ScreenId screenId = ScreenId.VRBO_INBOX_CONVERSATION_DETAIL;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), VrboInboxConversationDetailComponentsKt.getVrboInboxConversationDetailComponentsIds(), null, 8, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142201(null), 3, null);
    }

    @Override // com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel
    @NotNull
    /* renamed from: getClickProvider, reason: from getter */
    public C76257d getCommCenterClickProvider() {
        return this.commCenterClickProvider;
    }

    @Override // com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel
    @NotNull
    public InterfaceC5605i0<ConversationDetailsActions> getConversationDetailsState() {
        return this._conversationDetailsState;
    }

    @Override // com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel
    @NotNull
    public InterfaceC5605i0<String> getConversationIdState() {
        return this._conversationIdState;
    }

    @Override // com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel
    @NotNull
    public InterfaceC74591w getLocalTracking() {
        return this.communicationCenterTracking;
    }

    @Override // com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel
    public void refreshConversationDetailsScreen(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142211(conversationId, null), 3, null);
    }
}
