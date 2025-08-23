package com.expedia.creditcard.application.presentation;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import bu1.CreditCardApplicationData;
import com.expedia.bookings.platformfeatures.p085di.AppString;
import com.expedia.bookings.platformfeatures.p085di.AppStrings;
import com.expedia.creditcard.application.data.model.CreditCardApplicationEvent;
import com.expedia.creditcard.utils.CreditCardTypeParser;
import com.p063eg.clickstream.serde.Key;
import cu1.InterfaceC20688b;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import qt1.InterfaceC63068a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardApplicationViewModel.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010!\u001a\u00020\u0013H\u0000¢\u0006\u0004\b \u0010\u0017J\u000f\u0010#\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\"\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068G¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R&\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130*8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010\u0017\u001a\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u0011018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R(\u00108\u001a\b\u0012\u0004\u0012\u000207068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010;R\u001f\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006068\u0006¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020B068\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010;¨\u0006E"}, m122960d2 = {"Lcom/expedia/creditcard/application/presentation/CreditCardApplicationViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/creditcard/utils/CreditCardTypeParser;", "creditCardTypeParser", "", "brandName", "Lqt1/a;", "sessionTimeoutHandler", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/creditcard/utils/CreditCardTypeParser;Ljava/lang/String;Lqt1/a;)V", "Lcu1/b;", "", "", "extras", "(Lcu1/b;)Ljava/util/Map;", "Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent;", "event", "", "sendEvent", "(Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent;)V", "collectUserInteractions", "()V", "onNavigationEvent$credit_card_release", "(Lcu1/b;)V", "onNavigationEvent", "Lbu1/a;", "data", "setApplicationData$credit_card_release", "(Lbu1/a;)V", "setApplicationData", "onUserInteraction$credit_card_release", "onUserInteraction", "onUserInteractionStop$credit_card_release", "onUserInteractionStop", "Ljava/lang/String;", "getBrandName", "()Ljava/lang/String;", "Lqt1/a;", "getSessionTimeoutHandler", "()Lqt1/a;", "Law3/d0;", "userInteractions", "Law3/d0;", "getUserInteractions", "()Law3/d0;", "getUserInteractions$annotations", "_events", "Law3/i0;", Key.EVENTS, "Law3/i0;", "getEvents", "()Law3/i0;", "Law3/e0;", "Lmd0/pa0;", "cardType", "Law3/e0;", "getCardType", "()Law3/e0;", "setCardType", "(Law3/e0;)V", "acquisitionId", "getAcquisitionId", CreditCardApplicationActivity.LANDING_URL, "getLandingUrl", "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "getSourcePage", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardApplicationViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<CreditCardApplicationEvent> _events;

    @NotNull
    private final InterfaceC5597e0<String> acquisitionId;

    @NotNull
    private final String brandName;
    public InterfaceC5597e0<pa0> cardType;

    @NotNull
    private final InterfaceC5605i0<CreditCardApplicationEvent> events;

    @NotNull
    private final InterfaceC5597e0<String> landingUrl;

    @NotNull
    private final InterfaceC63068a sessionTimeoutHandler;

    @NotNull
    private final InterfaceC5597e0<la0> sourcePage;

    @NotNull
    private final InterfaceC5595d0<Unit> userInteractions;

    /* compiled from: CreditCardApplicationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel$collectUserInteractions$1", m123675f = "CreditCardApplicationViewModel.kt", m123676l = {97}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel$collectUserInteractions$1 */
    public static final class C142491 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CreditCardApplicationViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "it"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel$collectUserInteractions$1$1", m123675f = "CreditCardApplicationViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel$collectUserInteractions$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CreditCardApplicationViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CreditCardApplicationViewModel creditCardApplicationViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = creditCardApplicationViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.getSessionTimeoutHandler().onSessionRestart();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(unit, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C142491(Continuation<? super C142491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardApplicationViewModel.this.new C142491(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(CreditCardApplicationViewModel.this.getUserInteractions(), 500L);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CreditCardApplicationViewModel.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25705r, anonymousClass1, this) == objM68194g) {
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
            return ((C142491) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreditCardApplicationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel$sendEvent$1", m123675f = "CreditCardApplicationViewModel.kt", m123676l = {90}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel$sendEvent$1 */
    public static final class C142501 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CreditCardApplicationEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142501(CreditCardApplicationEvent creditCardApplicationEvent, Continuation<? super C142501> continuation) {
            super(2, continuation);
            this.$event = creditCardApplicationEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardApplicationViewModel.this.new C142501(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CreditCardApplicationViewModel.this._events;
                CreditCardApplicationEvent creditCardApplicationEvent = this.$event;
                this.label = 1;
                if (interfaceC5595d0.emit(creditCardApplicationEvent, this) == objM68194g) {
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
            return ((C142501) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardApplicationViewModel(@NotNull C4135s0 savedStateHandle, @NotNull CreditCardTypeParser creditCardTypeParser, @AppString(AppStrings.BRAND) @NotNull String brandName, @NotNull InterfaceC63068a sessionTimeoutHandler) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(creditCardTypeParser, "creditCardTypeParser");
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        Intrinsics.checkNotNullParameter(sessionTimeoutHandler, "sessionTimeoutHandler");
        this.brandName = brandName;
        this.sessionTimeoutHandler = sessionTimeoutHandler;
        Map map = null;
        Object[] objArr = 0;
        this.userInteractions = C5609k0.m25715b(0, 1, null, 5, null);
        InterfaceC5595d0<CreditCardApplicationEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._events = interfaceC5595d0M25715b;
        this.events = interfaceC5595d0M25715b;
        this.acquisitionId = C5629u0.m25784a("");
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(savedStateHandle.m18773g(CreditCardApplicationActivity.LANDING_URL));
        this.landingUrl = interfaceC5597e0M25784a;
        la0 la0Var = (la0) savedStateHandle.m18773g(CreditCardApplicationActivity.SOURCE_PAGE);
        this.sourcePage = C5629u0.m25784a(la0Var == null ? la0.f194910g : la0Var);
        pa0 pa0Var = (pa0) savedStateHandle.m18773g(CreditCardApplicationActivity.CREDIT_CARD_TYPE);
        pa0Var = pa0Var == null ? creditCardTypeParser.parse(interfaceC5597e0M25784a.getValue()) : pa0Var;
        if (pa0Var == null) {
            sendEvent(new CreditCardApplicationEvent.Navigate(InterfaceC20688b.f.f71369a, map, 2, objArr == true ? 1 : 0));
        } else {
            setCardType(C5629u0.m25784a(pa0Var));
        }
        collectUserInteractions();
    }

    private final void collectUserInteractions() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142491(null), 3, null);
    }

    private final Map<String, Object> extras(InterfaceC20688b interfaceC20688b) {
        return interfaceC20688b instanceof InterfaceC20688b.NavigateToWebView ? C41076s.m123584f(TuplesKt.m122991a(CreditCardApplicationEvent.Navigate.WEB_VIEW_TITLE, this.brandName)) : C41077t.m123590j();
    }

    private final void sendEvent(CreditCardApplicationEvent event) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142501(event, null), 3, null);
    }

    @NotNull
    public final InterfaceC5597e0<String> getAcquisitionId() {
        return this.acquisitionId;
    }

    @NotNull
    public final String getBrandName() {
        return this.brandName;
    }

    @NotNull
    public final InterfaceC5597e0<pa0> getCardType() {
        InterfaceC5597e0<pa0> interfaceC5597e0 = this.cardType;
        if (interfaceC5597e0 != null) {
            return interfaceC5597e0;
        }
        Intrinsics.m123828w("cardType");
        return null;
    }

    @NotNull
    public final InterfaceC5605i0<CreditCardApplicationEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final InterfaceC5597e0<String> getLandingUrl() {
        return this.landingUrl;
    }

    @NotNull
    public final InterfaceC63068a getSessionTimeoutHandler() {
        return this.sessionTimeoutHandler;
    }

    @NotNull
    public final InterfaceC5597e0<la0> getSourcePage() {
        return this.sourcePage;
    }

    @NotNull
    public final InterfaceC5595d0<Unit> getUserInteractions() {
        return this.userInteractions;
    }

    public final void onNavigationEvent$credit_card_release(@NotNull InterfaceC20688b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        sendEvent(new CreditCardApplicationEvent.Navigate(event, extras(event)));
    }

    public final void onUserInteraction$credit_card_release() {
        if (this.sessionTimeoutHandler.isTimeoutState().getValue().booleanValue() || this.sessionTimeoutHandler.isInactiveState().getValue().booleanValue()) {
            return;
        }
        this.userInteractions.mo25601h(Unit.f159932a);
    }

    public final void onUserInteractionStop$credit_card_release() {
        this.sessionTimeoutHandler.onSessionTerminate();
    }

    public final void setApplicationData$credit_card_release(@NotNull CreditCardApplicationData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getCardType().setValue(data.getCardType());
        this.acquisitionId.setValue(data.getAcquisitionId());
    }

    public final void setCardType(@NotNull InterfaceC5597e0<pa0> interfaceC5597e0) {
        Intrinsics.checkNotNullParameter(interfaceC5597e0, "<set-?>");
        this.cardType = interfaceC5597e0;
    }

    public static /* synthetic */ void getUserInteractions$annotations() {
    }
}
