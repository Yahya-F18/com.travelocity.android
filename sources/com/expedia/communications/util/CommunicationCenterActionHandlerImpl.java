package com.expedia.communications.util;

import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ur1.InterfaceC76255b;
import ur1.InterfaceC76256c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020!0$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/communications/util/CommunicationCenterActionHandlerImpl;", "Lur1/c;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "ccPersistenceSource", "Lcom/expedia/communications/util/ExploreTripsDefaultUrlProvider;", "exploreTripsDefaultUrlProvider", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deeplinkHandler", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "communicationCenterRepo", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;Lcom/expedia/communications/util/ExploreTripsDefaultUrlProvider;Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/communications/inbox/CommunicationCenterRepo;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lur1/b$e;", "action", "", "navigateToExploreTrips", "(Lur1/b$e;)V", "emitErrorRecomposition", "()V", "Lur1/b;", "handle", "(Lur1/b;)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "Lcom/expedia/communications/util/ExploreTripsDefaultUrlProvider;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Law3/e0;", "", "_errorRecomposition", "Law3/e0;", "Law3/s0;", "getErrorRecomposition", "()Law3/s0;", "errorRecomposition", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterActionHandlerImpl implements InterfaceC76256c {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _errorRecomposition;

    @NotNull
    private final PushNotificationPersistenceSource ccPersistenceSource;

    @NotNull
    private final CommunicationCenterRepo communicationCenterRepo;

    @NotNull
    private final DeepLinkActionHandler deeplinkHandler;

    @NotNull
    private final ExploreTripsDefaultUrlProvider exploreTripsDefaultUrlProvider;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: CommunicationCenterActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.util.CommunicationCenterActionHandlerImpl$emitErrorRecomposition$1", m123675f = "CommunicationCenterActionHandlerImpl.kt", m123676l = {107}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.util.CommunicationCenterActionHandlerImpl$emitErrorRecomposition$1 */
    public static final class C142111 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142111(Continuation<? super C142111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterActionHandlerImpl.this.new C142111(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = CommunicationCenterActionHandlerImpl.this._errorRecomposition;
                Boolean boolM123669a = Boxing.m123669a(!((Boolean) CommunicationCenterActionHandlerImpl.this._errorRecomposition.getValue()).booleanValue());
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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
            return ((C142111) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenterActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.util.CommunicationCenterActionHandlerImpl$handle$1", m123675f = "CommunicationCenterActionHandlerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.util.CommunicationCenterActionHandlerImpl$handle$1 */
    public static final class C142121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142121(Continuation<? super C142121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterActionHandlerImpl.this.new C142121(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CommunicationCenterActionHandlerImpl.this.communicationCenterRepo.clearUnseenActivityOnAllConversationsSeen();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenterActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.util.CommunicationCenterActionHandlerImpl$handle$2", m123675f = "CommunicationCenterActionHandlerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.util.CommunicationCenterActionHandlerImpl$handle$2 */
    public static final class C142132 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC76255b $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142132(InterfaceC76255b interfaceC76255b, Continuation<? super C142132> continuation) {
            super(2, continuation);
            this.$action = interfaceC76255b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterActionHandlerImpl.this.new C142132(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CommunicationCenterActionHandlerImpl.this.communicationCenterRepo.updateEntryPoint(null, Boxing.m123672d(((InterfaceC76255b.t) this.$action).getUnreadConversations()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142132) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenterActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.util.CommunicationCenterActionHandlerImpl$handle$3", m123675f = "CommunicationCenterActionHandlerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.util.CommunicationCenterActionHandlerImpl$handle$3 */
    public static final class C142143 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142143(Continuation<? super C142143> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterActionHandlerImpl.this.new C142143(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CommunicationCenterActionHandlerImpl.this.communicationCenterRepo.clearUnseenNotificationsOnTabLoaded();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142143) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationCenterActionHandlerImpl(@NotNull INavUtilsWrapper navUtilsWrapper, @NotNull PushNotificationPersistenceSource ccPersistenceSource, @NotNull ExploreTripsDefaultUrlProvider exploreTripsDefaultUrlProvider, @NotNull DeepLinkActionHandler deeplinkHandler, @NotNull CommunicationCenterRepo communicationCenterRepo, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(ccPersistenceSource, "ccPersistenceSource");
        Intrinsics.checkNotNullParameter(exploreTripsDefaultUrlProvider, "exploreTripsDefaultUrlProvider");
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        Intrinsics.checkNotNullParameter(communicationCenterRepo, "communicationCenterRepo");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.navUtilsWrapper = navUtilsWrapper;
        this.ccPersistenceSource = ccPersistenceSource;
        this.exploreTripsDefaultUrlProvider = exploreTripsDefaultUrlProvider;
        this.deeplinkHandler = deeplinkHandler;
        this.communicationCenterRepo = communicationCenterRepo;
        this.tnLEvaluator = tnLEvaluator;
        this._errorRecomposition = C5629u0.m25784a(Boolean.FALSE);
    }

    private final void emitErrorRecomposition() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C142111(null), 3, null);
    }

    private final void navigateToExploreTrips(InterfaceC76255b.e action) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COMMUNICATION_CENTER_EMPTY_STATE_WEBVIEW_DEEPLINKING, false, 2, null)) {
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, action.getUrl(), action.getContext(), false, 4, null);
        } else {
            this.exploreTripsDefaultUrlProvider.navigateToExploreTrips(action);
        }
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getErrorRecomposition() {
        return this._errorRecomposition;
    }

    @Override // ur1.InterfaceC76256c
    public void handle(@NotNull InterfaceC76255b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.m123810e(action, InterfaceC76255b.d.f309346a)) {
            emitErrorRecomposition();
            return;
        }
        if (action instanceof InterfaceC76255b.b) {
            InterfaceC76255b.b bVar = (InterfaceC76255b.b) action;
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, bVar.getDeeplink(), bVar.getContext(), false, 4, null);
            return;
        }
        if (action instanceof InterfaceC76255b.e) {
            navigateToExploreTrips((InterfaceC76255b.e) action);
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC76255b.m.f309363a)) {
            this.ccPersistenceSource.onDismissPushOptIn();
            return;
        }
        if (action instanceof InterfaceC76255b.s) {
            INavUtilsWrapper iNavUtilsWrapper = this.navUtilsWrapper;
            InterfaceC76255b.s sVar = (InterfaceC76255b.s) action;
            Context contextActivity = ContextExtensionsKt.activity(sVar.getContext());
            if (contextActivity == null) {
                contextActivity = sVar.getContext();
            }
            iNavUtilsWrapper.showAccountSignIn(contextActivity);
            return;
        }
        if (action instanceof InterfaceC76255b.o) {
            this.ccPersistenceSource.setPushPromptSource(((InterfaceC76255b.o) action).getSource());
            return;
        }
        if (action instanceof InterfaceC76255b.g) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C142121(null), 3, null);
            return;
        }
        if (action instanceof InterfaceC76255b.t) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C142132(action, null), 3, null);
            return;
        }
        if (action instanceof InterfaceC76255b.h) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C142143(null), 3, null);
        } else if (action instanceof InterfaceC76255b.c) {
            InterfaceC76255b.c cVar = (InterfaceC76255b.c) action;
            this.navUtilsWrapper.navigateToConversationActivity(cVar.getContext(), cVar.getCom.expedia.communications.navigation.CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG java.lang.String());
        }
    }
}
