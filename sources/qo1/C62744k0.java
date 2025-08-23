package qo1;

import android.net.Uri;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.InterfaceC3048a;
import com.affirm.android.model.Checkout;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import com.p063eg.shareduicomponents.checkout.common.ModalEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleValidationFailedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleValidationSuccessEvent;
import com.p063eg.shareduicomponents.checkout.common.RequiredDataMissingInQueryException;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import du3.C23268a;
import fo1.C27678f;
import fo1.EnumC27675c;
import fo1.PaymentFailedAttributes;
import fo1.PaymentTrackingData;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.AbandonBookingPayload;
import jm1.C37208b;
import jm1.C37210b1;
import jm1.C37232h;
import jm1.C37256n;
import jm1.C37259o;
import jm1.C37262p;
import jm1.C37271s;
import jm1.C37276t1;
import jm1.C37278u0;
import jm1.C37280v;
import jm1.C37287x0;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.CardholderNamePrefillPayload;
import jm1.CheckoutPlatformUpdateData;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.InterfaceC37222e1;
import jm1.ServerSideSignalPayload;
import jm1.UpdateAndBookMutationPayload;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import ko1.FopItemInputs;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PaymentAffirmConfigurationInput;
import md0.PaymentMethodConfigurationInput;
import md0.mp2;
import md0.xx1;
import mo1.C52654h;
import ni.PaymentModuleQuery;
import no1.C55752n;
import p163d.C21024h;
import p165d1.C21063i;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentInstrumentElement;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qo1.C62744k0;
import so1.C69503m;
import to1.C73800b;
import to1.C73804f;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PaymentSavedCardContainer.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001aµ\u0001\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aÏ\u0002\u00108\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00140\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\b\b\u0002\u0010 \u001a\u00020\r2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0\f2\u0018\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0014\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010-\u001a\u00020,2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\r0/2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u00104\u001a\u00020\r2\u001c\u00107\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r05\u0012\u0006\u0012\u0004\u0018\u0001060\fH\u0001¢\u0006\u0004\b8\u00109\u001a\u008d\u0002\u0010L\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010@\u001a\u00020?2$\u0010B\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u000106\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e05\u0012\u0006\u0012\u0004\u0018\u0001060A2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000106\u0012\u0004\u0012\u00020\u000e0\f2\u001c\u0010D\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e05\u0012\u0006\u0012\u0004\u0018\u0001060\f2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010G\u001a\u00020\r2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\u000e0\fH\u0002¢\u0006\u0004\bL\u0010M¨\u0006R²\u0006\u000e\u0010N\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010O\u001a\u0004\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020#0\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010Q\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lni/b$d;", "result", "", "checkoutSessionId", "sessionToken", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "", "dropDownSelectionLoadedState", "Lso1/m;", "paymentViewModel", "domainUrl", "isProductionEnvironment", "", "filterFopList", "toggleBookingLoaderState", "toggleCentreLoadingSpinner", "O", "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Liz2/c;Lkotlin/jvm/functions/Function1;Lso1/m;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lni/b$f;", "data", "Lkotlin/Function0;", "Lpi/t1$a;", "getPaymentContentSavedCardData", "setPaymentDataAndInitialize", "shouldValidateForm", "Lfo1/g;", "trackPaymentModuleEvents", "Ljm1/b2;", "onValidationCompletion", "shouldHidePaymentFields", "trackingEventActionAgencySubType", "trackingEventActionReloadReason", "Lpi/t3;", "selectedFOPOption", "Lko1/a;", "updateSelectedFOPOption", "Lmo1/h;", "paymentFieldFactory", "paymentFormLoadedState", "Ln0/d3;", "paymentUIDataUpdatedPostMutationState", "updatePaymentFormLoadedFlow", "clearFormFieldEntries", "getBookingIdentifier", "isVariantForMasterBatchTest", "Lkotlin/coroutines/Continuation;", "", "scrollToContainerModule", "J", "(Landroidx/compose/ui/Modifier;Lni/b$f;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lpi/t3;Lkotlin/jvm/functions/Function1;Lmo1/h;Lkotlin/jvm/functions/Function0;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "Lvj0/d;", "signalProvider", "Ltz2/u;", "telemetryProvider", "onValidationInitiated", "Lxv3/o0;", "scope", "Lkotlin/Function2;", "onValidationSuccess", "onServerSideSignalReceived", "scrollToFirstError", "onModuleRefreshSignalReceived", "isPaypalSelected", "isCvvRecoveryPathEnabled", "updateBookingIdentifierId", "updateBookingState", "Ljm1/g;", "onCardholderNamePrefillSignalReceived", "E0", "(Ljava/lang/String;Lmd0/xx1;Lvj0/d;Ltz2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lxv3/o0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "shouldShowFopSelectionFailedBottomSheet", "webViewUrl", "validationErrors", "token", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qo1.k0 */
/* loaded from: classes18.dex */
public final class C62744k0 {

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$11$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250209d;

        /* renamed from: e */
        public final /* synthetic */ C69503m f250210e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<PaymentModuleQuery.Data> f250211f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C69503m c69503m, AbstractC76863d<PaymentModuleQuery.Data> abstractC76863d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f250210e = c69503m;
            this.f250211f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f250210e, this.f250211f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250209d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250210e.m217014c5(this.f250211f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$13$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250212d;

        /* renamed from: e */
        public /* synthetic */ Object f250213e;

        /* renamed from: f */
        public final /* synthetic */ String f250214f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f250215g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f250216h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f250217i;

        /* renamed from: j */
        public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> f250218j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Object, Unit> f250219k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f250220l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Boolean> f250221m;

        /* renamed from: n */
        public final /* synthetic */ boolean f250222n;

        /* renamed from: o */
        public final /* synthetic */ Function1<CardholderNamePrefillPayload, Unit> f250223o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f250224p;

        /* renamed from: q */
        public final /* synthetic */ C69503m f250225q;

        /* compiled from: PaymentSavedCardContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qo1.k0$b$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f250226d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0, Intrinsics.Kotlin.class, "onValidationInitiated", "PaymentSavedCardContainer$onValidationInitiated(Landroidx/compose/runtime/MutableState;)V", 0);
                this.f250226d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C62744k0.m195504w0(this.f250226d);
            }
        }

        /* compiled from: PaymentSavedCardContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qo1.k0$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C90085b extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {

            /* renamed from: d */
            public final /* synthetic */ C69503m f250227d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90085b(C69503m c69503m) {
                super(1, Intrinsics.Kotlin.class, "scrollToFirstError", "PaymentSavedCardContainer$scrollToFirstError(Lcom/eg/shareduicomponents/checkout/payment/presentation/viewModel/standard/PaymentSavedCardViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                this.f250227d = c69503m;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return C62744k0.m195506x0(this.f250227d, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, xx1 xx1Var, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Function1<Object, Unit> function1, Function0<Unit> function0, Function0<Boolean> function02, boolean z14, Function1<? super CardholderNamePrefillPayload, Unit> function12, InterfaceC53449i1<Boolean> interfaceC53449i1, C69503m c69503m, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f250214f = str;
            this.f250215g = xx1Var;
            this.f250216h = interfaceC77835d;
            this.f250217i = interfaceC74589u;
            this.f250218j = function2;
            this.f250219k = function1;
            this.f250220l = function0;
            this.f250221m = function02;
            this.f250222n = z14;
            this.f250223o = function12;
            this.f250224p = interfaceC53449i1;
            this.f250225q = c69503m;
        }

        /* renamed from: C */
        public static final Unit m195511C(C69503m c69503m, boolean z14) {
            c69503m.m217027m4().invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final boolean m195515x(C69503m c69503m) {
            return c69503m.getShouldHidePaymentFields();
        }

        /* renamed from: y */
        public static final boolean m195516y(C69503m c69503m, String str) {
            return c69503m.m217010Y4(str);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f250214f, this.f250215g, this.f250216h, this.f250217i, this.f250218j, this.f250219k, this.f250220l, this.f250221m, this.f250222n, this.f250223o, this.f250224p, this.f250225q, continuation);
            bVar.f250213e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250212d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f250213e;
            String str = this.f250214f;
            xx1 xx1Var = this.f250215g;
            InterfaceC77835d interfaceC77835d = this.f250216h;
            InterfaceC74589u interfaceC74589u = this.f250217i;
            a aVar = new a(this.f250224p);
            final C69503m c69503m = this.f250225q;
            Function0 function0 = new Function0() { // from class: qo1.l0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C62744k0.b.m195515x(c69503m));
                }
            };
            Function2<Object, Continuation<? super Unit>, Object> function2 = this.f250218j;
            Function1<Object, Unit> function1 = this.f250219k;
            C90085b c90085b = new C90085b(this.f250225q);
            Function0<Unit> function02 = this.f250220l;
            Function0<Boolean> function03 = this.f250221m;
            boolean z14 = this.f250222n;
            final C69503m c69503m2 = this.f250225q;
            Function1 function12 = new Function1() { // from class: qo1.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(C62744k0.b.m195516y(c69503m2, (String) obj2));
                }
            };
            final C69503m c69503m3 = this.f250225q;
            C62744k0.m195430E0(str, xx1Var, interfaceC77835d, interfaceC74589u, aVar, function0, interfaceC84103o0, function2, function1, c90085b, function02, function03, z14, function12, new Function1() { // from class: qo1.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C62744k0.b.m195511C(c69503m3, ((Boolean) obj2).booleanValue());
                }
            }, this.f250223o);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qo1.k0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: A */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f250228A;

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PaymentModuleQuery.Data> f250229d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f250230e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f250231f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2306b f250232g;

        /* renamed from: h */
        public final /* synthetic */ C69503m f250233h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<PaymentInstrumentElement> f250234i;

        /* renamed from: j */
        public final /* synthetic */ String f250235j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f250236k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53426d3<List<PaymentCheckoutElement.FopModule>> f250237l;

        /* renamed from: m */
        public final /* synthetic */ Function1<PaymentTrackingData, Unit> f250238m;

        /* renamed from: n */
        public final /* synthetic */ Function1<List<ValidationError>, Unit> f250239n;

        /* renamed from: o */
        public final /* synthetic */ Function1<FopItemInputs, Unit> f250240o;

        /* renamed from: p */
        public final /* synthetic */ C52654h f250241p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f250242q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f250243r;

        /* renamed from: s */
        public final /* synthetic */ List<String> f250244s;

        /* renamed from: t */
        public final /* synthetic */ boolean f250245t;

        /* renamed from: u */
        public final /* synthetic */ Function1<Continuation<? super Boolean>, Object> f250246u;

        /* renamed from: v */
        public final /* synthetic */ ContextInput f250247v;

        /* renamed from: w */
        public final /* synthetic */ boolean f250248w;

        /* renamed from: x */
        public final /* synthetic */ String f250249x;

        /* renamed from: y */
        public final /* synthetic */ InterfaceC74589u f250250y;

        /* renamed from: z */
        public final /* synthetic */ InterfaceC53449i1<String> f250251z;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<PaymentModuleQuery.Data> abstractC76863d, Modifier modifier, C3143y c3143y, InterfaceC2306b interfaceC2306b, C69503m c69503m, InterfaceC53426d3<PaymentInstrumentElement> interfaceC53426d3, String str, xx1 xx1Var, InterfaceC53426d3<? extends List<PaymentCheckoutElement.FopModule>> interfaceC53426d32, Function1<? super PaymentTrackingData, Unit> function1, Function1<? super List<ValidationError>, Unit> function12, Function1<? super FopItemInputs, Unit> function13, C52654h c52654h, InterfaceC53426d3<Boolean> interfaceC53426d33, InterfaceC53426d3<Boolean> interfaceC53426d34, List<String> list, boolean z14, Function1<? super Continuation<? super Boolean>, ? extends Object> function14, ContextInput contextInput, boolean z15, String str2, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f250229d = abstractC76863d;
            this.f250230e = modifier;
            this.f250231f = c3143y;
            this.f250232g = interfaceC2306b;
            this.f250233h = c69503m;
            this.f250234i = interfaceC53426d3;
            this.f250235j = str;
            this.f250236k = xx1Var;
            this.f250237l = interfaceC53426d32;
            this.f250238m = function1;
            this.f250239n = function12;
            this.f250240o = function13;
            this.f250241p = c52654h;
            this.f250242q = interfaceC53426d33;
            this.f250243r = interfaceC53426d34;
            this.f250244s = list;
            this.f250245t = z14;
            this.f250246u = function14;
            this.f250247v = contextInput;
            this.f250248w = z15;
            this.f250249x = str2;
            this.f250250y = interfaceC74589u;
            this.f250251z = interfaceC53449i1;
            this.f250228A = interfaceC53449i12;
        }

        /* renamed from: C */
        public static final Boolean m195517C(InterfaceC53426d3 interfaceC53426d3) {
            return (Boolean) interfaceC53426d3.getValue();
        }

        /* renamed from: r */
        public static final String m195524r(C69503m c69503m) {
            return c69503m.getBookingIdentifierId();
        }

        /* renamed from: v */
        public static final Unit m195525v(C69503m c69503m, AbstractC76863d abstractC76863d, String str, ContextInput contextInput, boolean z14, String str2, InterfaceC74589u interfaceC74589u, final InterfaceC53449i1 interfaceC53449i1) {
            c69503m.m216989M4(((PaymentModuleQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getPaymentModule(), str, contextInput, z14, new Function1() { // from class: qo1.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C62744k0.c.m195526w(interfaceC53449i1, (String) obj);
                }
            }, str2, interfaceC74589u);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m195526w(InterfaceC53449i1 interfaceC53449i1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C62744k0.m195502v0(interfaceC53449i1, it);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final List m195527x(InterfaceC53426d3 interfaceC53426d3) {
            return (List) interfaceC53426d3.getValue();
        }

        /* renamed from: y */
        public static final boolean m195528y(C69503m c69503m) {
            return c69503m.getShouldHidePaymentFields();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m195529n(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0188  */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m195529n(androidx.compose.runtime.InterfaceC3048a r29, int r30) {
            /*
                Method dump skipped, instructions count: 488
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: qo1.C62744k0.c.m195529n(androidx.compose.runtime.a, int):void");
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$3$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250252d;

        /* renamed from: e */
        public final /* synthetic */ boolean f250253e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f250253e = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f250253e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250252d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C55752n.f220955a.m173942e(this.f250253e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$4$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250254d;

        /* renamed from: e */
        public final /* synthetic */ C69503m f250255e;

        /* renamed from: f */
        public final /* synthetic */ String f250256f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f250257g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f250258h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<String> f250259i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C69503m c69503m, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, InterfaceC53426d3<String> interfaceC53426d3, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f250255e = c69503m;
            this.f250256f = str;
            this.f250257g = xx1Var;
            this.f250258h = interfaceC74589u;
            this.f250259i = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f250255e, this.f250256f, this.f250257g, this.f250258h, this.f250259i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250254d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250255e.m216988L4(this.f250256f, C62744k0.m195453U(this.f250259i), this.f250257g, this.f250258h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$6$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250260d;

        /* renamed from: e */
        public final /* synthetic */ C69503m f250261e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C69503m c69503m, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f250261e = c69503m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f250261e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250260d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f250261e.getShouldHidePaymentFields()) {
                this.f250261e.m217018f4().invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$affirmLauncher$1$1$1$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {410}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250262d;

        /* renamed from: e */
        public final /* synthetic */ C69503m f250263e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f250264f;

        /* renamed from: g */
        public final /* synthetic */ String f250265g;

        /* renamed from: h */
        public final /* synthetic */ xx1 f250266h;

        /* renamed from: i */
        public final /* synthetic */ PaymentAffirmConfigurationInput f250267i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f250268j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C69503m c69503m, ContextInput contextInput, String str, xx1 xx1Var, PaymentAffirmConfigurationInput paymentAffirmConfigurationInput, Function0<Unit> function0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f250263e = c69503m;
            this.f250264f = contextInput;
            this.f250265g = str;
            this.f250266h = xx1Var;
            this.f250267i = paymentAffirmConfigurationInput;
            this.f250268j = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f250263e, this.f250264f, this.f250265g, this.f250266h, this.f250267i, this.f250268j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f250262d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C69503m c69503m = this.f250263e;
                ContextInput contextInput = this.f250264f;
                String str = this.f250265g;
                xx1 xx1Var = this.f250266h;
                PaymentMethodConfigurationInput paymentMethodConfigurationInput = new PaymentMethodConfigurationInput(null, AbstractC46506w0.INSTANCE.m146518b(this.f250267i), null, null, null, null, null, null, null, null, null, null, null, 8189, null);
                Function0<Unit> function0 = this.f250268j;
                this.f250262d = 1;
                if (c69503m.m217008X4(contextInput, str, xx1Var, paymentMethodConfigurationInput, function0, this) == objM68194g) {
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "smartformDetails", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$onValidationSuccess$1$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {463}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$h */
    public static final class h extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250269d;

        /* renamed from: e */
        public /* synthetic */ Object f250270e;

        /* renamed from: f */
        public final /* synthetic */ Function1<PaymentTrackingData, Unit> f250271f;

        /* renamed from: g */
        public final /* synthetic */ C69503m f250272g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f250273h;

        /* renamed from: i */
        public final /* synthetic */ String f250274i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f250275j;

        /* renamed from: k */
        public final /* synthetic */ C21024h<Checkout, PaymentAffirmConfigurationInput> f250276k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f250277l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f250278m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super PaymentTrackingData, Unit> function1, C69503m c69503m, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C21024h<Checkout, PaymentAffirmConfigurationInput> c21024h, ContextInput contextInput, Function0<Unit> function0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f250271f = function1;
            this.f250272g = c69503m;
            this.f250273h = interfaceC74589u;
            this.f250274i = str;
            this.f250275j = xx1Var;
            this.f250276k = c21024h;
            this.f250277l = contextInput;
            this.f250278m = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f250271f, this.f250272g, this.f250273h, this.f250274i, this.f250275j, this.f250276k, this.f250277l, this.f250278m, continuation);
            hVar.f250270e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f250269d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Object obj2 = this.f250270e;
                this.f250271f.invoke(new PaymentTrackingData(EnumC27675c.f102234m, null, C41062e.m123518e(C73804f.m232812b(this.f250272g.m217012a4().getValue())), Intrinsics.m123810e(this.f250272g.m217009Y3().getValue().get("payment_card_checkbox"), "CHECKED") ? "save_card_for_future:yes" : "save_card_for_future:no", this.f250272g.getTrackingAgencySubtype(), null, null, null, 226, null));
                if (this.f250272g.m216999S4()) {
                    C37256n.f143137a.m111428d(this.f250273h, new ModalEvent("affirm_modal", "modal_launch", null, this.f250274i, this.f250275j, 4, null));
                    this.f250272g.m217035v4(this.f250276k, obj2);
                } else {
                    PaymentMethodConfigurationInput paymentMethodConfigurationInputM216991O3 = this.f250272g.m216991O3();
                    C69503m c69503m = this.f250272g;
                    ContextInput contextInput = this.f250277l;
                    String str = this.f250274i;
                    xx1 xx1Var = this.f250275j;
                    Function0<Unit> function0 = this.f250278m;
                    this.f250269d = 1;
                    if (c69503m.m217008X4(contextInput, str, xx1Var, paymentMethodConfigurationInputM216991O3, function0, this) == objM68194g) {
                        return objM68194g;
                    }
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((h) create(obj, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$PaymentSavedCardContainer$scrollToParentModule$1$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$i */
    public static final class i extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f250279d;

        /* renamed from: e */
        public final /* synthetic */ float f250280e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2306b f250281f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f250282g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f14, InterfaceC2306b interfaceC2306b, C3143y c3143y, Continuation<? super i> continuation) {
            super(1, continuation);
            this.f250280e = f14;
            this.f250281f = interfaceC2306b;
            this.f250282g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new i(this.f250280e, this.f250281f, this.f250282g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f250279d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C21063i c21063i = new C21063i(0.0f, 0.0f, 0.0f, this.f250280e * 1.5f);
                InterfaceC2306b interfaceC2306b = this.f250281f;
                this.f250279d = 1;
                if (interfaceC2306b.mo8647a(c21063i, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f250282g.m13095g();
            return Boxing.m123669a(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((i) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$handleSignals$2$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {924}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250283d;

        /* renamed from: e */
        public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> f250284e;

        /* renamed from: f */
        public final /* synthetic */ C37287x0 f250285f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, C37287x0 c37287x0, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f250284e = function2;
            this.f250285f = c37287x0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f250284e, this.f250285f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f250283d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function2<Object, Continuation<? super Unit>, Object> function2 = this.f250284e;
                Object additionalInformation = this.f250285f.getPayload().getAdditionalInformation();
                this.f250283d = 1;
                if (function2.invoke(additionalInformation, this) == objM68194g) {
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
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainerKt$handleSignals$3$1", m123675f = "PaymentSavedCardContainer.kt", m123676l = {935}, m123677m = "invokeSuspend")
    /* renamed from: qo1.k0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250286d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f250287e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f250287e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f250287e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f250286d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.f250287e;
                this.f250286d = 1;
                if (function1.invoke(this) == objM68194g) {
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
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: E0 */
    public static final void m195430E0(final String str, final xx1 xx1Var, InterfaceC77835d interfaceC77835d, final InterfaceC74589u interfaceC74589u, final Function0<Unit> function0, final Function0<Boolean> function02, final InterfaceC84103o0 interfaceC84103o0, final Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, final Function1<Object, Unit> function1, final Function1<? super Continuation<? super Unit>, ? extends Object> function12, final Function0<Unit> function03, final Function0<Boolean> function04, final boolean z14, final Function1<? super String, Boolean> function13, final Function1<? super Boolean, Unit> function14, final Function1<? super CardholderNamePrefillPayload, Unit> function15) {
        Function1 function16 = new Function1() { // from class: qo1.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195432F0(function02, function13, function0, interfaceC74589u, str, xx1Var, (C37293z0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function16);
        Function1 function17 = new Function1() { // from class: qo1.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195434G0(function02, interfaceC84103o0, function2, (C37287x0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37287x0.class), interfaceC84103o0, C84060e1.m264496c(), null, function17);
        Function1 function18 = new Function1() { // from class: qo1.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195436H0(interfaceC84103o0, function12, (C37278u0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37278u0.class), interfaceC84103o0, C84060e1.m264496c(), null, function18);
        Function1 function19 = new Function1() { // from class: qo1.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195438I0(function04, function14, function03, z14, interfaceC74589u, str, xx1Var, function1, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function19);
        Function1 function110 = new Function1() { // from class: qo1.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195440J0(function15, (C37232h) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37232h.class), interfaceC84103o0, C84060e1.m264496c(), null, function110);
        Function1 function111 = new Function1() { // from class: qo1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195442K0(function03, (C37271s) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37271s.class), interfaceC84103o0, C84060e1.m264496c(), null, function111);
        Function1 function112 = new Function1() { // from class: qo1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195444L0(function03, (C37259o) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37259o.class), interfaceC84103o0, C84060e1.m264496c(), null, function112);
    }

    /* renamed from: F0 */
    public static final Unit m195432F0(Function0 function0, Function1 function1, Function0 function02, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C37293z0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "checkout") && !((Boolean) function0.invoke()).booleanValue()) {
            if (((Boolean) function1.invoke(signal.getPayload().getBookingIdentifier())).booleanValue()) {
                function02.invoke();
            } else {
                C37256n.m111425c(C37256n.f143137a, interfaceC74589u, new BreadCrumbLogEvent("payment", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("bookingIdentifier", signal.getPayload().getBookingIdentifier())), 4, null), null, 4, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final Unit m195434G0(Function0 function0, InterfaceC84103o0 interfaceC84103o0, Function2 function2, C37287x0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (C73800b.m232774a().contains(signal.getTopic()) && !((Boolean) function0.invoke()).booleanValue()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new j(function2, signal, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m195436H0(InterfaceC84103o0 interfaceC84103o0, Function1 function1, C37278u0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "payment")) {
            C84086k.m264625d(interfaceC84103o0, null, null, new k(function1, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m195438I0(kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function0 r10, boolean r11, tz2.InterfaceC74589u r12, java.lang.String r13, md0.xx1 r14, kotlin.jvm.functions.Function1 r15, jm1.C37276t1 r16) {
        /*
            java.lang.String r0 = "signal"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            jm1.u1 r0 = r1.getPayload()
            jm1.d r0 = r0.getSignal()
            java.lang.String r0 = r0.name()
            int r2 = r0.hashCode()
            switch(r2) {
                case -1721971018: goto L69;
                case -541591243: goto L4b;
                case -227917116: goto L2e;
                case 1042355582: goto L25;
                case 1110283609: goto L1c;
                default: goto L1a;
            }
        L1a:
            goto L8a
        L1c:
            java.lang.String r8 = "USER_STATE_UPDATED"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L37
            goto L8a
        L25:
            java.lang.String r8 = "PRICE_CHANGED"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L37
            goto L8a
        L2e:
            java.lang.String r8 = "PRICE_ADJUSTED"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L37
            goto L8a
        L37:
            java.lang.String r8 = r1.getModuleName()
            java.lang.String r9 = "OneKeyCreditCardModule"
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r8, r9)
            if (r8 != 0) goto L8a
            jm1.u1 r8 = r1.getPayload()
            r15.invoke(r8)
            goto L8a
        L4b:
            java.lang.String r11 = "BOOKING_SUSPENDED"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto L54
            goto L8a
        L54:
            java.lang.Object r8 = r8.invoke()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L8a
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r9.invoke(r8)
            r10.invoke()
            goto L8a
        L69:
            java.lang.String r8 = "PAYMENT_METHOD_UPDATED"
            boolean r8 = r0.equals(r8)
            if (r8 != 0) goto L72
            goto L8a
        L72:
            if (r11 == 0) goto L8a
            r10.invoke()
            jm1.n r8 = jm1.C37256n.f143137a
            com.eg.shareduicomponents.checkout.common.ModalEvent r0 = new com.eg.shareduicomponents.checkout.common.ModalEvent
            r6 = 4
            r7 = 0
            java.lang.String r1 = "payment"
            java.lang.String r2 = "cvv_recovery_path"
            r3 = 0
            r4 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.m111428d(r12, r0)
        L8a:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: qo1.C62744k0.m195438I0(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, tz2.u, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, jm1.t1):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:393:? A[RETURN, SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195439J(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, @org.jetbrains.annotations.NotNull ni.PaymentModuleQuery.PaymentModule r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, @org.jetbrains.annotations.NotNull final md0.xx1 r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<? extends java.util.List<p513pi.PaymentCheckoutElement.FopModule>> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r50, boolean r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fo1.PaymentTrackingData, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<jm1.ValidationError>, kotlin.Unit> r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r54, @org.jetbrains.annotations.NotNull final java.lang.String r55, @org.jetbrains.annotations.NotNull final java.lang.String r56, final p513pi.PaymentInstrumentElement r57, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ko1.FopItemInputs, kotlin.Unit> r58, @org.jetbrains.annotations.NotNull final mo1.C52654h r59, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r60, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<java.lang.Boolean> r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r62, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r63, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r64, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r65, final boolean r66, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r67, androidx.compose.runtime.InterfaceC3048a r68, final int r69, final int r70, final int r71, final int r72) {
        /*
            Method dump skipped, instructions count: 2224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo1.C62744k0.m195439J(androidx.compose.ui.Modifier, ni.b$f, java.lang.String, md0.xx1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, pi.t3, kotlin.jvm.functions.Function1, mo1.h, kotlin.jvm.functions.Function0, n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.util.List, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: J0 */
    public static final Unit m195440J0(Function1 function1, C37232h signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        function1.invoke(signal.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m195441K(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function1, Function0 function0, String str2, String str3) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("payment", "saved_cards", null, str, null, xx1Var, 20, null));
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102225d, null, C73804f.m232814d((List) function0.invoke()), null, str2, str3, null, null, 202, null));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m195442K0(Function0 function0, C37271s signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getPayload().getTargetModule(), "payment")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m195443L(String str) {
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m195444L0(Function0 function0, C37259o signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getModuleName(), "gift_card_module")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m195445M(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m195446N(Modifier modifier, PaymentModuleQuery.PaymentModule paymentModule, String str, xx1 xx1Var, Function0 function0, Function0 function02, boolean z14, Function1 function1, Function1 function12, Function0 function03, String str2, String str3, PaymentInstrumentElement paymentInstrumentElement, Function1 function13, C52654h c52654h, Function0 function04, InterfaceC53426d3 interfaceC53426d3, Function1 function14, Function0 function05, List list, Function0 function06, boolean z15, Function1 function15, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m195439J(modifier, paymentModule, str, xx1Var, function0, function02, z14, function1, function12, function03, str2, str3, paymentInstrumentElement, function13, c52654h, function04, interfaceC53426d3, function14, function05, list, function06, z15, function15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0ba7  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0c10  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:445:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013a  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195447O(androidx.compose.p019ui.Modifier r80, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<ni.PaymentModuleQuery.Data> r81, @org.jetbrains.annotations.NotNull final java.lang.String r82, @org.jetbrains.annotations.NotNull final java.lang.String r83, @org.jetbrains.annotations.NotNull final md0.xx1 r84, iz2.InterfaceC35841c r85, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r86, so1.C69503m r87, @org.jetbrains.annotations.NotNull final java.lang.String r88, boolean r89, java.util.List<java.lang.String> r90, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r91, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r92, androidx.compose.runtime.InterfaceC3048a r93, final int r94, final int r95, final int r96) {
        /*
            Method dump skipped, instructions count: 3143
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo1.C62744k0.m195447O(androidx.compose.ui.Modifier, uz2.d, java.lang.String, java.lang.String, md0.xx1, iz2.c, kotlin.jvm.functions.Function1, so1.m, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m195448P(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final List<ValidationError> m195449Q(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m195450R(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1, List<ValidationError> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: S */
    public static final boolean m195451S(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: T */
    public static final void m195452T(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: U */
    public static final String m195453U(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: V */
    public static final Unit m195454V(C69503m c69503m, CardholderNamePrefillPayload cardholderNamePrefillPayload) {
        Intrinsics.checkNotNullParameter(cardholderNamePrefillPayload, "<destruct>");
        c69503m.m217031r4(cardholderNamePrefillPayload.getFirstName(), cardholderNamePrefillPayload.getLastName());
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m195455W(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m195456X(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, PaymentTrackingData paymentTrackingData) {
        Intrinsics.checkNotNullParameter(paymentTrackingData, "paymentTrackingData");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C27678f.f102255a.m82480a(str, paymentTrackingData, xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final boolean m195457Y(C69503m c69503m) {
        return !c69503m.getShouldHidePaymentFields();
    }

    /* renamed from: Z */
    public static final boolean m195458Z(C69503m c69503m) {
        return c69503m.getShouldHidePaymentFields();
    }

    /* renamed from: a0 */
    public static final Unit m195460a0(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m195462b0(Function1 function1, AbstractC76863d.Error errorResponse) {
        Object next;
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        EnumC27675c enumC27675c = EnumC27675c.f102229h;
        List<EGError> listM240754c = errorResponse.m240754c();
        String message = null;
        if (listM240754c != null) {
            Iterator<T> it = listM240754c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EGError) next).getMessage().length() > 1) {
                    break;
                }
            }
            EGError eGError = (EGError) next;
            if (eGError != null) {
                message = eGError.getMessage();
            }
        }
        if (message == null) {
            message = "";
        }
        function1.invoke(new PaymentTrackingData(enumC27675c, C41063f.m123533t(new PaymentFailedAttributes(null, null, message, 3, null)), null, null, null, null, null, null, 252, null));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m195464c0(final InterfaceC77835d interfaceC77835d, final boolean z14, final String str, final InterfaceC37222e1 interfaceC37222e1, final InterfaceC74589u interfaceC74589u, final Function1 function1, final C69503m c69503m, final xx1 xx1Var, final InterfaceC53449i1 interfaceC53449i1, final Function1 function12, final FopItemInputs fop) {
        Intrinsics.checkNotNullParameter(fop, "fop");
        C9039d.m35725e(fop.getCurrentSelectedInstrument().getFopText().getText(), interfaceC77835d, z14, new Function0() { // from class: qo1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C62744k0.m195466d0(str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, function1, fop, c69503m, xx1Var, interfaceC53449i1, z14, function12);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m195466d0(String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, final Function1 function1, final FopItemInputs fopItemInputs, final C69503m c69503m, final xx1 xx1Var, final InterfaceC53449i1 interfaceC53449i1, final boolean z14, final Function1 function12) {
        C9039d.m35723c("updateSelectedFOPOption", "payment", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: qo1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C62744k0.m195468e0(function1, fopItemInputs, c69503m, xx1Var, interfaceC53449i1, z14, function12);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m195468e0(final Function1 function1, final FopItemInputs fopItemInputs, C69503m c69503m, xx1 xx1Var, final InterfaceC53449i1 interfaceC53449i1, final boolean z14, final Function1 function12) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102226e, null, C41062e.m123518e(C73804f.m232813c(fopItemInputs.getCurrentSelectedInstrument())), null, null, null, null, null, Constants.SWIPE_THRESHOLD_VELOCITY, null));
        c69503m.m217020g5(fopItemInputs.getPreviousSelectedInstrument(), fopItemInputs.getCurrentSelectedInstrument(), xx1Var, new Function0() { // from class: qo1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C62744k0.m195470f0(function1, fopItemInputs, interfaceC53449i1);
            }
        }, new Function1() { // from class: qo1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62744k0.m195472g0(z14, function12, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m195470f0(Function1 function1, FopItemInputs fopItemInputs, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102238q, C41062e.m123518e(C73804f.m232811a(fopItemInputs.getCurrentSelectedInstrument(), fopItemInputs.getPreviousSelectedInstrument())), null, null, null, null, null, null, 252, null));
        m195486n0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m195472g0(boolean z14, Function1 function1, boolean z15) {
        if (z14) {
            function1.invoke(Boolean.valueOf(z15));
        }
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m195474h0(Function1 function1) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102228g, null, null, null, null, null, null, null, 254, null));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m195476i0(C69503m c69503m, InterfaceC35841c interfaceC35841c, Object obj) throws RequiredDataMissingInQueryException {
        c69503m.m217022h5(obj);
        if ((obj instanceof ServerSideSignalPayload) && Intrinsics.m123810e(((ServerSideSignalPayload) obj).getSignal().name(), "USER_STATE_UPDATED")) {
            c69503m.m216985D4();
            c69503m.m217018f4().invoke();
        }
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final boolean m195478j0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k0 */
    public static final Unit m195480k0(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final boolean m195482l0(InterfaceC53426d3 interfaceC53426d3) {
        PaymentInstrumentElement paymentInstrumentElement = (PaymentInstrumentElement) interfaceC53426d3.getValue();
        return (paymentInstrumentElement != null ? paymentInstrumentElement.getPaymentMethod() : null) == mp2.f195874o;
    }

    /* renamed from: m0 */
    public static final Unit m195484m0(InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC84103o0 interfaceC84103o0, C69503m c69503m, ContextInput contextInput, Function0 function0, PaymentAffirmConfigurationInput paymentAffirmConfigurationInput) {
        if (paymentAffirmConfigurationInput != null) {
            interfaceC77835d.publish(new C37262p("payment", new CheckoutPlatformUpdateData(null, false, false, 4, null)));
            C37256n.f143137a.m111428d(interfaceC74589u, new ModalEvent("affirm_modal", "modal_success", null, str, xx1Var, 4, null));
            C84086k.m264625d(interfaceC84103o0, null, null, new g(c69503m, contextInput, str, xx1Var, paymentAffirmConfigurationInput, function0, null), 3, null);
        } else {
            C37256n.m111425c(C37256n.f143137a, interfaceC74589u, new ModalEvent("affirm_modal", "modal_cancel", null, str, xx1Var, 4, null), null, 4, null);
            c69503m.m217001T4();
        }
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m195486n0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o0 */
    public static final Unit m195488o0(InterfaceC53449i1 interfaceC53449i1) {
        m195486n0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m195490p0(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC77835d interfaceC77835d, C69503m c69503m, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m195450R(interfaceC53449i1, it);
        m195452T(interfaceC53449i12, false);
        if (m195449Q(interfaceC53449i1).isEmpty()) {
            C37256n.f143137a.m111428d(interfaceC74589u, new ModuleValidationSuccessEvent("payment", null, null, str, xx1Var, 6, null));
            interfaceC77835d.publish(new C37210b1("payment", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, c69503m.getBookingIdentifierId(), 9, null)));
        } else {
            C37256n c37256n = C37256n.f143137a;
            List<ValidationError> listM195449Q = m195449Q(interfaceC53449i1);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM195449Q, 10));
            Iterator<T> it4 = listM195449Q.iterator();
            while (it4.hasNext()) {
                arrayList.add(((ValidationError) it4.next()).getInputId());
            }
            C37256n.m111425c(c37256n, interfaceC74589u, new ModuleValidationFailedEvent("payment", null, null, str, xx1Var, z14 ? c69503m.m217005W3().invoke().intValue() : m195449Q(interfaceC53449i1).size(), arrayList, null, 134, null), null, 4, null);
            interfaceC77835d.publish(new C37290y0("payment", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, Integer.valueOf(z14 ? c69503m.m217005W3().invoke().intValue() : m195449Q(interfaceC53449i1).size()), c69503m.getBookingIdentifierId(), 1, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m195492q0(InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1) {
        m195502v0(interfaceC53449i1, null);
        interfaceC77835d.publish(new C37208b("payment", new AbandonBookingPayload(false, 1, null)));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m195494r0(Function1 function1, InterfaceC53426d3 interfaceC53426d3, InterfaceC77835d interfaceC77835d, C69503m c69503m, InterfaceC53449i1 interfaceC53449i1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        m195502v0(interfaceC53449i1, null);
        String queryParameter = Uri.parse(url).getQueryParameter("cstatus");
        if (Intrinsics.m123810e(queryParameter, "complete")) {
            function1.invoke(new PaymentTrackingData(EnumC27675c.f102239r, null, C41062e.m123518e(C73804f.m232813c((PaymentInstrumentElement) interfaceC53426d3.getValue())), null, null, null, null, null, Constants.SWIPE_THRESHOLD_VELOCITY, null));
        }
        interfaceC77835d.publish(new C37280v("payment", new UpdateAndBookMutationPayload(queryParameter, c69503m.getBookingIdentifierId())));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final boolean m195496s0(AbstractC76863d abstractC76863d) {
        return abstractC76863d instanceof AbstractC76863d.Success;
    }

    /* renamed from: t0 */
    public static final Unit m195498t0(Modifier modifier, AbstractC76863d abstractC76863d, String str, String str2, xx1 xx1Var, InterfaceC35841c interfaceC35841c, Function1 function1, C69503m c69503m, String str3, boolean z14, List list, Function1 function12, Function1 function13, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m195447O(modifier, abstractC76863d, str, str2, xx1Var, interfaceC35841c, function1, c69503m, str3, z14, list, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final String m195500u0(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: v0 */
    public static final void m195502v0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: w0 */
    public static final void m195504w0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m195452T(interfaceC53449i1, true);
    }

    /* renamed from: x0 */
    public static final Object m195506x0(C69503m c69503m, Continuation<? super Unit> continuation) {
        Function1<Continuation<? super Unit>, Object> function1M111362a;
        ValidationError validationErrorM217002U3 = c69503m.m217002U3();
        if (validationErrorM217002U3 == null || (function1M111362a = validationErrorM217002U3.m111362a()) == null) {
            return Unit.f159932a;
        }
        Object objInvoke = function1M111362a.invoke(continuation);
        return objInvoke == C23268a.m68194g() ? objInvoke : Unit.f159932a;
    }
}
