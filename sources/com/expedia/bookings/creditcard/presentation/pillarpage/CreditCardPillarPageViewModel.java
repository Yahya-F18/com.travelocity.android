package com.expedia.bookings.creditcard.presentation.pillarpage;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageEvent;
import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import com.expedia.creditcard.analytics.CreditCardTrackingConstants;
import com.expedia.creditcard.analytics.CreditCardTrackingEvent;
import com.expedia.creditcard.analytics.performance.CreditCardPillarPageKeyComponents;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.performance.tracker.model.ScreenId;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUsable;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardPillarPageViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R(\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b(\u0010\u0012\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R(\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010$\u0012\u0004\b+\u0010\u0012\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageViewModel;", "Landroidx/lifecycle/d1;", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponents;", "keyComponents", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "analyticsTracking", "<init>", "(Ltj0/c0;Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponents;Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;)V", "", CreditCardApplicationActivity.LANDING_URL, "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "", "onCheckNow", "(Ljava/lang/String;Lmd0/pa0;)V", "trackPageLoad", "()V", "trackViewUsable", "trackViewInit", "onCleared", "Ltj0/c0;", "Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponents;", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "Law3/d0;", "Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent;", "_events", "Law3/d0;", "Law3/i0;", Key.EVENTS, "Law3/i0;", "getEvents", "()Law3/i0;", "", "isViewInitEventTracked", "Z", "()Z", "setViewInitEventTracked", "(Z)V", "isViewInitEventTracked$annotations", "isViewUsableEventTracked", "setViewUsableEventTracked", "isViewUsableEventTracked$annotations", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardPillarPageViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<CreditCardPillarPageEvent> _events;

    @NotNull
    private final CreditCardAnalyticsTracking analyticsTracking;

    @NotNull
    private final InterfaceC5605i0<CreditCardPillarPageEvent> events;
    private boolean isViewInitEventTracked;
    private boolean isViewUsableEventTracked;

    @NotNull
    private final CreditCardPillarPageKeyComponents keyComponents;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    /* compiled from: CreditCardPillarPageViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageViewModel$onCheckNow$1", m123675f = "CreditCardPillarPageViewModel.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageViewModel$onCheckNow$1 */
    public static final class C107531 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ pa0 $creditCardType;
        final /* synthetic */ String $landingUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107531(String str, pa0 pa0Var, Continuation<? super C107531> continuation) {
            super(2, continuation);
            this.$landingUrl = str;
            this.$creditCardType = pa0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardPillarPageViewModel.this.new C107531(this.$landingUrl, this.$creditCardType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CreditCardPillarPageViewModel.this._events;
                CreditCardPillarPageEvent.NavigateToWebViewApplication navigateToWebViewApplication = new CreditCardPillarPageEvent.NavigateToWebViewApplication(this.$landingUrl, this.$creditCardType);
                this.label = 1;
                if (interfaceC5595d0.emit(navigateToWebViewApplication, this) == objM68194g) {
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
            return ((C107531) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CreditCardPillarPageViewModel(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull CreditCardPillarPageKeyComponents keyComponents, @NotNull CreditCardAnalyticsTracking analyticsTracking) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(keyComponents, "keyComponents");
        Intrinsics.checkNotNullParameter(analyticsTracking, "analyticsTracking");
        this.rumTrackerProvider = rumTrackerProvider;
        this.keyComponents = keyComponents;
        this.analyticsTracking = analyticsTracking;
        InterfaceC5595d0<CreditCardPillarPageEvent> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._events = interfaceC5595d0M25715b;
        this.events = interfaceC5595d0M25715b;
        trackViewInit();
    }

    @NotNull
    public final InterfaceC5605i0<CreditCardPillarPageEvent> getEvents() {
        return this.events;
    }

    /* renamed from: isViewInitEventTracked, reason: from getter */
    public final boolean getIsViewInitEventTracked() {
        return this.isViewInitEventTracked;
    }

    /* renamed from: isViewUsableEventTracked, reason: from getter */
    public final boolean getIsViewUsableEventTracked() {
        return this.isViewUsableEventTracked;
    }

    public final void onCheckNow(@NotNull String landingUrl, @NotNull pa0 creditCardType) {
        Intrinsics.checkNotNullParameter(landingUrl, "landingUrl");
        Intrinsics.checkNotNullParameter(creditCardType, "creditCardType");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107531(landingUrl, creditCardType, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.rumTrackerProvider.trackEvent(new ViewUnload(ScreenId.ONE_KEY_CREDIT_CARD_LANDING.getId(), null, 2, 0 == true ? 1 : 0));
    }

    public final void setViewInitEventTracked(boolean z14) {
        this.isViewInitEventTracked = z14;
    }

    public final void setViewUsableEventTracked(boolean z14) {
        this.isViewUsableEventTracked = z14;
    }

    public final void trackPageLoad() {
        this.analyticsTracking.trackEvent(new CreditCardTrackingEvent.LandingViewed("landing", CreditCardTrackingConstants.LANDING_PAGE_NAME));
    }

    public final void trackViewInit() {
        if (this.isViewInitEventTracked) {
            return;
        }
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.ONE_KEY_CREDIT_CARD_LANDING;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.keyComponents.keyComponentsIds(), null, 8, null));
        this.isViewInitEventTracked = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackViewUsable() {
        if (this.isViewUsableEventTracked) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.ONE_KEY_CREDIT_CARD_LANDING.getId(), null, 2, 0 == true ? 1 : 0));
        this.isViewUsableEventTracked = true;
    }

    public static /* synthetic */ void isViewInitEventTracked$annotations() {
    }

    public static /* synthetic */ void isViewUsableEventTracked$annotations() {
    }
}
