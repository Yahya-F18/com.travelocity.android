package com.expedia.bookings.creditcard.presentation.application.webview;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewEvent;
import com.expedia.bookings.creditcard.presentation.application.webview.model.ApplicationSignalType;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.la0;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardApplicationWebViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\nH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0007¢\u0006\u0004\b\"\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00101\u001a\u0004\u0018\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\n038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\n068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "headerProvider", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;)V", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "getWebViewEventBySourcePage", "()Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "", "", "getWebViewHeaders", "()Ljava/util/Map;", "url", "", "handleUrlRedirect", "(Ljava/lang/String;)Z", "", "onBackPressed", "()V", "data", "Lxv3/b2;", "onPrintButtonClick", "(Ljava/lang/String;)Lxv3/b2;", "topic", "updatePublishSignal", "(Ljava/lang/String;)V", "event", "sendRedirectEvent", "(Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;)Lxv3/b2;", "getWebViewEventBySignalType", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "tracking", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "getTracking", "()Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "setTracking", "(Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;)V", "path", "Ljava/lang/String;", "applyPath", "checkoutPath", "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Lmd0/la0;", "Law3/d0;", "_events", "Law3/d0;", "Law3/i0;", Key.EVENTS, "Law3/i0;", "getEvents", "()Law3/i0;", "Law3/e0;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/model/ApplicationSignalType;", "applicationSignalType", "Law3/e0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardApplicationWebViewViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<CreditCardApplicationWebViewEvent> _events;

    @NotNull
    private final InterfaceC5597e0<ApplicationSignalType> applicationSignalType;

    @NotNull
    private final String applyPath;

    @NotNull
    private final String checkoutPath;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final InterfaceC5605i0<CreditCardApplicationWebViewEvent> events;

    @NotNull
    private final WebViewHeaderProvider headerProvider;

    @NotNull
    private final String path;
    private final la0 sourcePage;
    public CreditCardAnalyticsTracking tracking;

    /* compiled from: CreditCardApplicationWebViewViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[la0.values().length];
            try {
                iArr[la0.f194910g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[la0.f194911h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CreditCardApplicationWebViewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel$onPrintButtonClick$1", m123675f = "CreditCardApplicationWebViewViewModel.kt", m123676l = {75}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel$onPrintButtonClick$1 */
    public static final class C107261 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107261(String str, Continuation<? super C107261> continuation) {
            super(2, continuation);
            this.$data = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardApplicationWebViewViewModel.this.new C107261(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CreditCardApplicationWebViewViewModel.this._events;
                CreditCardApplicationWebViewEvent.PrintTermAndConditions printTermAndConditions = new CreditCardApplicationWebViewEvent.PrintTermAndConditions(this.$data);
                this.label = 1;
                if (interfaceC5595d0.emit(printTermAndConditions, this) == objM68194g) {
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
            return ((C107261) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CreditCardApplicationWebViewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel$sendRedirectEvent$1", m123675f = "CreditCardApplicationWebViewViewModel.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel$sendRedirectEvent$1 */
    public static final class C107271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CreditCardApplicationWebViewEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107271(CreditCardApplicationWebViewEvent creditCardApplicationWebViewEvent, Continuation<? super C107271> continuation) {
            super(2, continuation);
            this.$event = creditCardApplicationWebViewEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardApplicationWebViewViewModel.this.new C107271(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CreditCardApplicationWebViewViewModel.this._events;
                CreditCardApplicationWebViewEvent creditCardApplicationWebViewEvent = this.$event;
                this.label = 1;
                if (interfaceC5595d0.emit(creditCardApplicationWebViewEvent, this) == objM68194g) {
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
            return ((C107271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CreditCardApplicationWebViewViewModel(@NotNull C4135s0 savedStateHandle, @NotNull EndpointProviderInterface endPointProvider, @NotNull WebViewHeaderProvider headerProvider) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(headerProvider, "headerProvider");
        this.endPointProvider = endPointProvider;
        this.headerProvider = headerProvider;
        this.path = "/one-key-cards";
        this.applyPath = "/apply";
        this.checkoutPath = "/continue-hybrid-cko";
        this.sourcePage = (la0) savedStateHandle.m18773g(CreditCardApplicationWebViewActivity.SOURCE_PAGE);
        InterfaceC5595d0<CreditCardApplicationWebViewEvent> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._events = interfaceC5595d0M25715b;
        this.events = C5608k.m25676a(interfaceC5595d0M25715b);
        this.applicationSignalType = C5629u0.m25784a(null);
    }

    private final CreditCardApplicationWebViewEvent getWebViewEventBySourcePage() {
        la0 la0Var = this.sourcePage;
        int i14 = la0Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[la0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? CreditCardApplicationWebViewEvent.CloseScreen.INSTANCE : getWebViewEventBySignalType() : CreditCardApplicationWebViewEvent.CloseScreenWithSuccess.INSTANCE;
    }

    @NotNull
    public final InterfaceC5605i0<CreditCardApplicationWebViewEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final CreditCardAnalyticsTracking getTracking() {
        CreditCardAnalyticsTracking creditCardAnalyticsTracking = this.tracking;
        if (creditCardAnalyticsTracking != null) {
            return creditCardAnalyticsTracking;
        }
        Intrinsics.m123828w("tracking");
        return null;
    }

    @NotNull
    public final CreditCardApplicationWebViewEvent getWebViewEventBySignalType() {
        return this.applicationSignalType.getValue() == ApplicationSignalType.OKCC_APPLICATION_APPROVED ? CreditCardApplicationWebViewEvent.CloseScreenWithSuccess.INSTANCE : CreditCardApplicationWebViewEvent.CloseScreen.INSTANCE;
    }

    @NotNull
    public final Map<String, String> getWebViewHeaders() {
        return this.headerProvider.headers();
    }

    public final boolean handleUrlRedirect(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.m130301U(url, this.checkoutPath, false, 2, null)) {
            sendRedirectEvent(getWebViewEventBySignalType());
            return true;
        }
        if (StringsKt.m130301U(url, this.path, false, 2, null)) {
            if (StringsKt.m130301U(url, this.applyPath, false, 2, null)) {
                return false;
            }
            sendRedirectEvent(CreditCardApplicationWebViewEvent.CloseScreenWithSuccess.INSTANCE);
            return true;
        }
        if (Intrinsics.m123810e(url, this.endPointProvider.getE3EndpointUrl())) {
            sendRedirectEvent(CreditCardApplicationWebViewEvent.HomepageRedirect.INSTANCE);
            return true;
        }
        sendRedirectEvent(new CreditCardApplicationWebViewEvent.ExternalRedirect(url));
        return true;
    }

    public final void onBackPressed() {
        sendRedirectEvent(getWebViewEventBySourcePage());
    }

    @NotNull
    public final InterfaceC84046b2 onPrintButtonClick(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107261(data, null), 3, null);
    }

    @NotNull
    public final InterfaceC84046b2 sendRedirectEvent(@NotNull CreditCardApplicationWebViewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C107271(event, null), 3, null);
    }

    public final void setTracking(@NotNull CreditCardAnalyticsTracking creditCardAnalyticsTracking) {
        Intrinsics.checkNotNullParameter(creditCardAnalyticsTracking, "<set-?>");
        this.tracking = creditCardAnalyticsTracking;
    }

    public final void updatePublishSignal(@NotNull String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        ApplicationSignalType applicationSignalTypeFromString = ApplicationSignalType.INSTANCE.fromString(topic);
        if (applicationSignalTypeFromString != null) {
            this.applicationSignalType.setValue(applicationSignalTypeFromString);
        }
    }
}
