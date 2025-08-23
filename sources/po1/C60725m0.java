package po1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.affirm.android.model.Checkout;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.checkout.C9031R;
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
import jm1.C37210b1;
import jm1.C37256n;
import jm1.C37259o;
import jm1.C37262p;
import jm1.C37271s;
import jm1.C37276t1;
import jm1.C37278u0;
import jm1.C37287x0;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.CheckoutPlatformUpdateData;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ServerSideSignalPayload;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import ko1.FopItemInputs;
import ko1.PaymentCompressedCtaState;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import la.C43325c;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PaymentAffirmConfigurationInput;
import md0.PaymentMethodConfigurationInput;
import md0.mp2;
import md0.xx1;
import mo1.C52654h;
import ni.PaymentModuleQuery;
import no1.C55752n;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p163d.C21024h;
import p513pi.PaymentInstrumentElement;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import po1.C60725m0;
import ro1.C65766p;
import to1.C73800b;
import to1.C73803e;
import to1.C73804f;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PaymentCollapsibleContainer.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a£\u0001\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\r2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aÓ\u0002\u00106\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00130\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e0\f2\u0018\u0010#\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u0013\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010*\u001a\u00020)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010,\u001a\u00020\r2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0006\u00102\u001a\u00020\r2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH\u0001¢\u0006\u0004\b6\u00107\u001aÝ\u0001\u0010H\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010>\u001a\u00020=2$\u0010B\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010@\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0A\u0012\u0006\u0012\u0004\u0018\u00010@0?2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010@\u0012\u0004\u0012\u00020\u000e0\f2\u001c\u0010D\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0A\u0012\u0006\u0012\u0004\u0018\u00010@0\f2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\bH\u0010I\u001a\u0019\u0010J\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\bJ\u0010K¨\u0006P²\u0006\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\"0\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010M\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010N\u001a\u0004\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010O\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lni/b$d;", "result", "", "checkoutSessionId", "sessionToken", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "", "dropDownSelectionLoadedState", "Lro1/p;", "paymentViewModel", "isProductionEnvironment", "", "filterFOPList", "domainUrl", "toggleBookingLoaderState", "L", "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Liz2/c;Lkotlin/jvm/functions/Function1;Lro1/p;ZLjava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lni/b$f;", "data", "Lkotlin/Function0;", "Lpi/t1$a;", "getPaymentContentSavedCardData", "setPaymentDataAndInitialize", "shouldValidateForm", "Lfo1/g;", "trackPaymentModuleEvents", "Ljm1/b2;", "onValidationCompletion", "shouldHidePaymentFields", "Lpi/t3;", "selectedFOPOption", "Lko1/a;", "updateSelectedFOPOption", "Lmo1/h;", "paymentFieldFactory", "paymentFormLoadedState", "paymentUIDataUpdatedPostMutation", "updatePaymentFormLoadedFlow", "Lko1/b;", "getCompressedCtaState", "updateCtaState", "resetValuesForUnSavedData", "shouldOpenFullSheetOnFOPUpdateSuccess", "closeFullSheet", "clearFormFieldEntries", "getBookingIdentifier", "z0", "(Landroidx/compose/ui/Modifier;Lni/b$f;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lpi/t3;Lkotlin/jvm/functions/Function1;Lmo1/h;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;IIII)V", "Lvj0/d;", "signalProvider", "Ltz2/u;", "telemetryProvider", "onValidationInitiated", "Lxv3/o0;", "scope", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "onValidationSuccess", "onServerSideSignalReceived", "scrollToFirstError", "onModuleRefreshSignalReceived", "isPaypalSelected", "updateBookingIdentifierId", "I0", "(Ljava/lang/String;Lmd0/xx1;Lvj0/d;Ltz2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lxv3/o0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "H0", "(Lpi/t3;)Ljava/lang/String;", "validationErrors", "shouldShowFopSelectionFailedBottomSheet", "webViewUrl", "token", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: po1.m0 */
/* loaded from: classes18.dex */
public final class C60725m0 {

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$PaymentCollapsibleContainer$10$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241461d;

        /* renamed from: e */
        public final /* synthetic */ C65766p f241462e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC76863d<PaymentModuleQuery.Data> f241463f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C65766p c65766p, AbstractC76863d<PaymentModuleQuery.Data> abstractC76863d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f241462e = c65766p;
            this.f241463f = abstractC76863d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f241462e, this.f241463f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f241461d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f241462e.m206331U4(this.f241463f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$PaymentCollapsibleContainer$11$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241464d;

        /* renamed from: e */
        public /* synthetic */ Object f241465e;

        /* renamed from: f */
        public final /* synthetic */ String f241466f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f241467g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f241468h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f241469i;

        /* renamed from: j */
        public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> f241470j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Object, Unit> f241471k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f241472l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Boolean> f241473m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f241474n;

        /* renamed from: o */
        public final /* synthetic */ C65766p f241475o;

        /* renamed from: p */
        public final /* synthetic */ float f241476p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3<PaymentCompressedCtaState> f241477q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC2306b f241478r;

        /* compiled from: PaymentCollapsibleContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: po1.m0$b$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f241479d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0, Intrinsics.Kotlin.class, "onValidationInitiated", "PaymentCollapsibleContainer$onValidationInitiated(Landroidx/compose/runtime/MutableState;)V", 0);
                this.f241479d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C60725m0.m189601x0(this.f241479d);
            }
        }

        /* compiled from: PaymentCollapsibleContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: po1.m0$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C90047b extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {

            /* renamed from: d */
            public final /* synthetic */ float f241480d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<PaymentCompressedCtaState> f241481e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2306b f241482f;

            /* renamed from: g */
            public final /* synthetic */ C65766p f241483g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90047b(float f14, InterfaceC53426d3<PaymentCompressedCtaState> interfaceC53426d3, InterfaceC2306b interfaceC2306b, C65766p c65766p) {
                super(1, Intrinsics.Kotlin.class, "scrollToFirstError", "PaymentCollapsibleContainer$scrollToFirstError(FLandroidx/compose/runtime/State;Landroidx/compose/foundation/relocation/BringIntoViewRequester;Lcom/eg/shareduicomponents/checkout/payment/presentation/viewModel/collapsible/PaymentCollapsibleViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                this.f241480d = f14;
                this.f241481e = interfaceC53426d3;
                this.f241482f = interfaceC2306b;
                this.f241483g = c65766p;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return C60725m0.m189603y0(this.f241480d, this.f241481e, this.f241482f, this.f241483g, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, xx1 xx1Var, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Function1<Object, Unit> function1, Function0<Unit> function0, Function0<Boolean> function02, InterfaceC53449i1<Boolean> interfaceC53449i1, C65766p c65766p, float f14, InterfaceC53426d3<PaymentCompressedCtaState> interfaceC53426d3, InterfaceC2306b interfaceC2306b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f241466f = str;
            this.f241467g = xx1Var;
            this.f241468h = interfaceC77835d;
            this.f241469i = interfaceC74589u;
            this.f241470j = function2;
            this.f241471k = function1;
            this.f241472l = function0;
            this.f241473m = function02;
            this.f241474n = interfaceC53449i1;
            this.f241475o = c65766p;
            this.f241476p = f14;
            this.f241477q = interfaceC53426d3;
            this.f241478r = interfaceC2306b;
        }

        /* renamed from: w */
        public static final boolean m189608w(C65766p c65766p) {
            return c65766p.getShouldHidePaymentFields();
        }

        /* renamed from: x */
        public static final boolean m189609x(C65766p c65766p, String str) {
            return c65766p.m206324P4(str);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f241466f, this.f241467g, this.f241468h, this.f241469i, this.f241470j, this.f241471k, this.f241472l, this.f241473m, this.f241474n, this.f241475o, this.f241476p, this.f241477q, this.f241478r, continuation);
            bVar.f241465e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f241464d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f241465e;
            String str = this.f241466f;
            xx1 xx1Var = this.f241467g;
            InterfaceC77835d interfaceC77835d = this.f241468h;
            InterfaceC74589u interfaceC74589u = this.f241469i;
            a aVar = new a(this.f241474n);
            final C65766p c65766p = this.f241475o;
            Function0 function0 = new Function0() { // from class: po1.n0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C60725m0.b.m189608w(c65766p));
                }
            };
            Function2<Object, Continuation<? super Unit>, Object> function2 = this.f241470j;
            Function1<Object, Unit> function1 = this.f241471k;
            C90047b c90047b = new C90047b(this.f241476p, this.f241477q, this.f241478r, this.f241475o);
            Function0<Unit> function02 = this.f241472l;
            Function0<Boolean> function03 = this.f241473m;
            final C65766p c65766p2 = this.f241475o;
            C60725m0.m189530I0(str, xx1Var, interfaceC77835d, interfaceC74589u, aVar, function0, interfaceC84103o0, function2, function1, c90047b, function02, function03, new Function1() { // from class: po1.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(C60725m0.b.m189609x(c65766p2, (String) obj2));
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$PaymentCollapsibleContainer$4$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241484d;

        /* renamed from: e */
        public final /* synthetic */ boolean f241485e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f241485e = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f241485e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f241484d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C55752n.f220955a.m173942e(this.f241485e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$PaymentCollapsibleContainer$5$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241486d;

        /* renamed from: e */
        public final /* synthetic */ C65766p f241487e;

        /* renamed from: f */
        public final /* synthetic */ String f241488f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<String> f241489g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C65766p c65766p, String str, InterfaceC53426d3<String> interfaceC53426d3, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f241487e = c65766p;
            this.f241488f = str;
            this.f241489g = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f241487e, this.f241488f, this.f241489g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f241486d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f241487e.m206306D4(this.f241488f, C60725m0.m189548U(this.f241489g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$PaymentCollapsibleContainer$affirmLauncher$1$1$1$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {357}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241490d;

        /* renamed from: e */
        public final /* synthetic */ C65766p f241491e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f241492f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f241493g;

        /* renamed from: h */
        public final /* synthetic */ String f241494h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f241495i;

        /* renamed from: j */
        public final /* synthetic */ PaymentAffirmConfigurationInput f241496j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f241497k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C65766p c65766p, InterfaceC74589u interfaceC74589u, ContextInput contextInput, String str, xx1 xx1Var, PaymentAffirmConfigurationInput paymentAffirmConfigurationInput, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f241491e = c65766p;
            this.f241492f = interfaceC74589u;
            this.f241493g = contextInput;
            this.f241494h = str;
            this.f241495i = xx1Var;
            this.f241496j = paymentAffirmConfigurationInput;
            this.f241497k = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f241491e, this.f241492f, this.f241493g, this.f241494h, this.f241495i, this.f241496j, this.f241497k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f241490d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C65766p c65766p = this.f241491e;
                InterfaceC74589u interfaceC74589u = this.f241492f;
                ContextInput contextInput = this.f241493g;
                String str = this.f241494h;
                xx1 xx1Var = this.f241495i;
                PaymentMethodConfigurationInput paymentMethodConfigurationInput = new PaymentMethodConfigurationInput(null, AbstractC46506w0.INSTANCE.m146518b(this.f241496j), null, null, null, null, null, null, null, null, null, null, null, 8189, null);
                Function0<Unit> function0 = this.f241497k;
                this.f241490d = 1;
                if (c65766p.m206322O4(interfaceC74589u, contextInput, str, xx1Var, paymentMethodConfigurationInput, function0, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "smartformDetails", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$PaymentCollapsibleContainer$onValidationSuccess$1$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {410}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$f */
    public static final class f extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241498d;

        /* renamed from: e */
        public /* synthetic */ Object f241499e;

        /* renamed from: f */
        public final /* synthetic */ Function1<PaymentTrackingData, Unit> f241500f;

        /* renamed from: g */
        public final /* synthetic */ C65766p f241501g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f241502h;

        /* renamed from: i */
        public final /* synthetic */ String f241503i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f241504j;

        /* renamed from: k */
        public final /* synthetic */ C21024h<Checkout, PaymentAffirmConfigurationInput> f241505k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f241506l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f241507m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super PaymentTrackingData, Unit> function1, C65766p c65766p, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C21024h<Checkout, PaymentAffirmConfigurationInput> c21024h, ContextInput contextInput, Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f241500f = function1;
            this.f241501g = c65766p;
            this.f241502h = interfaceC74589u;
            this.f241503i = str;
            this.f241504j = xx1Var;
            this.f241505k = c21024h;
            this.f241506l = contextInput;
            this.f241507m = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f241500f, this.f241501g, this.f241502h, this.f241503i, this.f241504j, this.f241505k, this.f241506l, this.f241507m, continuation);
            fVar.f241499e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f241498d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Object obj2 = this.f241499e;
                this.f241500f.invoke(new PaymentTrackingData(EnumC27675c.f102234m, null, C41062e.m123518e(C73804f.m232812b(this.f241501g.m206335X3().getValue())), Intrinsics.m123810e(this.f241501g.m206332V3().getValue().get("payment_card_checkbox"), "CHECKED") ? "save_card_for_future:yes" : "save_card_for_future:no", this.f241501g.getTrackingAgencySubtype(), null, null, null, 226, null));
                if (this.f241501g.m206313J4()) {
                    C37256n.f143137a.m111428d(this.f241502h, new ModalEvent("affirm_modal", "modal_launch", null, this.f241503i, this.f241504j, 4, null));
                    this.f241501g.m206353o4(this.f241505k, obj2);
                } else {
                    C65766p c65766p = this.f241501g;
                    InterfaceC74589u interfaceC74589u = this.f241502h;
                    ContextInput contextInput = this.f241506l;
                    String str = this.f241503i;
                    xx1 xx1Var = this.f241504j;
                    PaymentMethodConfigurationInput paymentMethodConfigurationInputM206314K3 = c65766p.m206314K3();
                    Function0<Unit> function0 = this.f241507m;
                    this.f241498d = 1;
                    if (c65766p.m206322O4(interfaceC74589u, contextInput, str, xx1Var, paymentMethodConfigurationInputM206314K3, function0, this) == objM68194g) {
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
            return ((f) create(obj, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {428, 430, 431}, m123677m = "PaymentCollapsibleContainer$scrollToFirstError")
    /* renamed from: po1.m0$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f241508d;

        /* renamed from: e */
        public /* synthetic */ Object f241509e;

        /* renamed from: f */
        public int f241510f;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f241509e = obj;
            this.f241510f |= Integer.MIN_VALUE;
            return C60725m0.m189603y0(0.0f, null, null, null, this);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$handleSignals$2$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {795}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241511d;

        /* renamed from: e */
        public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> f241512e;

        /* renamed from: f */
        public final /* synthetic */ C37287x0 f241513f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, C37287x0 c37287x0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f241512e = function2;
            this.f241513f = c37287x0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f241512e, this.f241513f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f241511d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function2<Object, Continuation<? super Unit>, Object> function2 = this.f241512e;
                Object additionalInformation = this.f241513f.getPayload().getAdditionalInformation();
                this.f241511d = 1;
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleContainerKt$handleSignals$3$1", m123675f = "PaymentCollapsibleContainer.kt", m123676l = {806}, m123677m = "invokeSuspend")
    /* renamed from: po1.m0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241514d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f241515e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f241515e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f241515e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f241514d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.f241515e;
                this.f241514d = 1;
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final Unit m189514A0(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function1, PaymentInstrumentElement paymentInstrumentElement) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("payment_collapsible", "saved_cards", null, str, null, xx1Var, 20, null));
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102237p, null, null, null, null, null, m189528H0(paymentInstrumentElement), "collapsible", 62, null));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m189516B0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m189518C0(Modifier modifier, PaymentModuleQuery.PaymentModule paymentModule, String str, xx1 xx1Var, Function0 function0, Function0 function02, boolean z14, Function1 function1, Function1 function12, Function0 function03, PaymentInstrumentElement paymentInstrumentElement, Function1 function13, C52654h c52654h, Function0 function04, boolean z15, Function1 function14, Function0 function05, Function0 function06, Function0 function07, boolean z16, Function0 function08, Function0 function09, List list, Function0 function010, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m189605z0(modifier, paymentModule, str, xx1Var, function0, function02, z14, function1, function12, function03, paymentInstrumentElement, function13, c52654h, function04, z15, function14, function05, function06, function07, z16, function08, function09, list, function010, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final String m189528H0(PaymentInstrumentElement paymentInstrumentElement) {
        String viewType = paymentInstrumentElement != null ? paymentInstrumentElement.getViewType() : null;
        return Intrinsics.m123810e(viewType, "savedCardView") ? "card|CVV" : Intrinsics.m123810e(viewType, "savedCardViewWithNoCvv") ? "card" : "";
    }

    /* renamed from: I0 */
    public static final void m189530I0(final String str, final xx1 xx1Var, InterfaceC77835d interfaceC77835d, final InterfaceC74589u interfaceC74589u, final Function0<Unit> function0, final Function0<Boolean> function02, final InterfaceC84103o0 interfaceC84103o0, final Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, final Function1<Object, Unit> function1, final Function1<? super Continuation<? super Unit>, ? extends Object> function12, final Function0<Unit> function03, final Function0<Boolean> function04, final Function1<? super String, Boolean> function13) {
        Function1 function14 = new Function1() { // from class: po1.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189532J0(function13, function0, interfaceC74589u, str, xx1Var, (C37293z0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
        Function1 function15 = new Function1() { // from class: po1.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189534K0(function02, interfaceC84103o0, function2, (C37287x0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37287x0.class), interfaceC84103o0, C84060e1.m264496c(), null, function15);
        Function1 function16 = new Function1() { // from class: po1.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189536L0(interfaceC84103o0, function12, (C37278u0) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37278u0.class), interfaceC84103o0, C84060e1.m264496c(), null, function16);
        Function1 function17 = new Function1() { // from class: po1.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189538M0(function1, function04, function03, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function17);
        Function1 function18 = new Function1() { // from class: po1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189540N0(function03, (C37271s) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37271s.class), interfaceC84103o0, C84060e1.m264496c(), null, function18);
        Function1 function19 = new Function1() { // from class: po1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189542O0(function03, (C37259o) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37259o.class), interfaceC84103o0, C84060e1.m264496c(), null, function19);
    }

    /* renamed from: J0 */
    public static final Unit m189532J0(Function1 function1, Function0 function0, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, C37293z0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "checkout")) {
            if (((Boolean) function1.invoke(signal.getPayload().getBookingIdentifier())).booleanValue()) {
                function0.invoke();
            } else {
                C37256n.m111425c(C37256n.f143137a, interfaceC74589u, new BreadCrumbLogEvent("payment_collapsible", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("bookingIdentifier", signal.getPayload().getBookingIdentifier())), 4, null), null, 4, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m189534K0(Function0 function0, InterfaceC84103o0 interfaceC84103o0, Function2 function2, C37287x0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (C73800b.m232774a().contains(signal.getTopic()) && !((Boolean) function0.invoke()).booleanValue()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new h(function2, signal, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x09c0  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0b0a  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0b45  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0e78  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189535L(androidx.compose.p019ui.Modifier r75, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<ni.PaymentModuleQuery.Data> r76, @org.jetbrains.annotations.NotNull final java.lang.String r77, @org.jetbrains.annotations.NotNull final java.lang.String r78, @org.jetbrains.annotations.NotNull final md0.xx1 r79, iz2.InterfaceC35841c r80, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r81, ro1.C65766p r82, boolean r83, java.util.List<java.lang.String> r84, java.lang.String r85, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r86, androidx.compose.runtime.InterfaceC3048a r87, final int r88, final int r89, final int r90) {
        /*
            Method dump skipped, instructions count: 3758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60725m0.m189535L(androidx.compose.ui.Modifier, uz2.d, java.lang.String, java.lang.String, md0.xx1, iz2.c, kotlin.jvm.functions.Function1, ro1.p, boolean, java.util.List, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: L0 */
    public static final Unit m189536L0(InterfaceC84103o0 interfaceC84103o0, Function1 function1, C37278u0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), "payment_collapsible")) {
            C84086k.m264625d(interfaceC84103o0, null, null, new i(function1, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m189537M(boolean z14) {
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m189538M0(kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0 r4, jm1.C37276t1 r5) {
        /*
            java.lang.String r0 = "signal"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            jm1.u1 r0 = r5.getPayload()
            jm1.d r0 = r0.getSignal()
            java.lang.String r0 = r0.name()
            int r1 = r0.hashCode()
            switch(r1) {
                case -541591243: goto L48;
                case -227917116: goto L2b;
                case 1042355582: goto L22;
                case 1110283609: goto L19;
                default: goto L18;
            }
        L18:
            goto L60
        L19:
            java.lang.String r3 = "USER_STATE_UPDATED"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L34
            goto L60
        L22:
            java.lang.String r3 = "PRICE_CHANGED"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L60
            goto L34
        L2b:
            java.lang.String r3 = "PRICE_ADJUSTED"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L34
            goto L60
        L34:
            java.lang.String r3 = r5.getModuleName()
            java.lang.String r4 = "OneKeyCreditCardModule"
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r4)
            if (r3 != 0) goto L60
            jm1.u1 r3 = r5.getPayload()
            r2.invoke(r3)
            goto L60
        L48:
            java.lang.String r2 = "BOOKING_SUSPENDED"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L51
            goto L60
        L51:
            java.lang.Object r2 = r3.invoke()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L60
            r4.invoke()
        L60:
            kotlin.Unit r2 = kotlin.Unit.f159932a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60725m0.m189538M0(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, jm1.t1):kotlin.Unit");
    }

    /* renamed from: N */
    public static final void m189539N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N0 */
    public static final Unit m189540N0(Function0 function0, C37271s signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getPayload().getTargetModule(), "payment_collapsible")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final boolean m189541O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O0 */
    public static final Unit m189542O0(Function0 function0, C37259o signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getModuleName(), "gift_card_module")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m189543P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final String m189544Q(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m189545R(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: S */
    public static final Unit m189546S(InterfaceC53449i1 interfaceC53449i1) {
        m189545R(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m189547T(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, PaymentTrackingData paymentTrackingData) {
        Intrinsics.checkNotNullParameter(paymentTrackingData, "paymentTrackingData");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C27678f.f102255a.m82480a(str, paymentTrackingData, xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final String m189548U(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: V */
    public static final boolean m189549V(C65766p c65766p) {
        return !c65766p.getShouldHidePaymentFields();
    }

    /* renamed from: W */
    public static final Unit m189550W(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final boolean m189551X(C65766p c65766p) {
        return c65766p.getShouldHidePaymentFields();
    }

    /* renamed from: Y */
    public static final Unit m189552Y(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m189553Z(Function1 function1, AbstractC76863d.Error errorResponse) {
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

    /* renamed from: a0 */
    public static final Unit m189555a0(InterfaceC77835d interfaceC77835d, boolean z14, final Function1 function1, final C65766p c65766p, final InterfaceC74589u interfaceC74589u, final ContextInput contextInput, final xx1 xx1Var, final InterfaceC53449i1 interfaceC53449i1, final FopItemInputs fop) {
        Intrinsics.checkNotNullParameter(fop, "fop");
        C9039d.m35725e(fop.getCurrentSelectedInstrument().getFopText().getText(), interfaceC77835d, z14, new Function0() { // from class: po1.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C60725m0.m189557b0(function1, fop, c65766p, interfaceC74589u, contextInput, xx1Var, interfaceC53449i1);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m189557b0(Function1 function1, FopItemInputs fopItemInputs, C65766p c65766p, InterfaceC74589u interfaceC74589u, ContextInput contextInput, xx1 xx1Var, final InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102226e, null, C41062e.m123518e(C73804f.m232813c(fopItemInputs.getCurrentSelectedInstrument())), null, null, null, null, null, Constants.SWIPE_THRESHOLD_VELOCITY, null));
        c65766p.m206337Y4(interfaceC74589u, contextInput, fopItemInputs.getPreviousSelectedInstrument(), fopItemInputs.getCurrentSelectedInstrument(), xx1Var, new Function0() { // from class: po1.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C60725m0.m189559c0(interfaceC53449i1);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m189559c0(InterfaceC53449i1 interfaceC53449i1) {
        m189543P(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m189561d0(Function1 function1) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102228g, null, null, null, null, null, null, null, 254, null));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m189563e0(C65766p c65766p, InterfaceC35841c interfaceC35841c, Object obj) {
        c65766p.m206340a5(obj);
        if ((obj instanceof ServerSideSignalPayload) && Intrinsics.m123810e(((ServerSideSignalPayload) obj).getSignal().name(), "USER_STATE_UPDATED")) {
            c65766p.m206310H4(true);
        }
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m189565f0(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final boolean m189567g0(InterfaceC53426d3 interfaceC53426d3) {
        PaymentInstrumentElement paymentInstrumentElement = (PaymentInstrumentElement) interfaceC53426d3.getValue();
        return (paymentInstrumentElement != null ? paymentInstrumentElement.getPaymentMethod() : null) == mp2.f195874o;
    }

    /* renamed from: h0 */
    public static final Unit m189569h0(InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC84103o0 interfaceC84103o0, C65766p c65766p, ContextInput contextInput, Function0 function0, PaymentAffirmConfigurationInput paymentAffirmConfigurationInput) {
        if (paymentAffirmConfigurationInput != null) {
            interfaceC77835d.publish(new C37262p("payment", new CheckoutPlatformUpdateData(null, false, false, 4, null)));
            C37256n.f143137a.m111428d(interfaceC74589u, new ModalEvent("affirm_modal", "modal_success", null, str, xx1Var, 4, null));
            C84086k.m264625d(interfaceC84103o0, null, null, new e(c65766p, interfaceC74589u, contextInput, str, xx1Var, paymentAffirmConfigurationInput, function0, null), 3, null);
        } else {
            C37256n.m111425c(C37256n.f143137a, interfaceC74589u, new ModalEvent("affirm_modal", "modal_cancel", null, str, xx1Var, 4, null), null, 4, null);
            c65766p.m206315K4();
        }
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m189571i0(InterfaceC53426d3 interfaceC53426d3, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC77835d interfaceC77835d, C65766p c65766p, Context context, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, List it) throws Resources.NotFoundException {
        PaymentCompressedCtaState paymentCompressedCtaState;
        Intrinsics.checkNotNullParameter(it, "it");
        m189583o0(interfaceC53449i1, it);
        m189539N(interfaceC53449i12, false);
        if (m189573j0(interfaceC53449i1).isEmpty() && (paymentCompressedCtaState = (PaymentCompressedCtaState) interfaceC53426d3.getValue()) != null && paymentCompressedCtaState.getIsValidated()) {
            C37256n.f143137a.m111428d(interfaceC74589u, new ModuleValidationSuccessEvent("payment_collapsible", null, null, str, xx1Var, 6, null));
            interfaceC77835d.publish(new C37210b1("payment_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, c65766p.getBookingIdentifierId(), 9, null)));
        } else {
            String string = context.getResources().getString(C9031R.string.payment_collapsible_fullsheet_guest_user_error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c65766p.m206327R4(string);
            C37256n c37256n = C37256n.f143137a;
            List<ValidationError> listM189573j0 = m189573j0(interfaceC53449i1);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM189573j0, 10));
            Iterator<T> it4 = listM189573j0.iterator();
            while (it4.hasNext()) {
                arrayList.add(((ValidationError) it4.next()).getInputId());
            }
            C37256n.m111425c(c37256n, interfaceC74589u, new ModuleValidationFailedEvent("payment_collapsible", null, null, str, xx1Var, C73804f.m232822l((PaymentCompressedCtaState) interfaceC53426d3.getValue()) ? 1 : m189573j0(interfaceC53449i1).size(), arrayList, null, 134, null), null, 4, null);
            interfaceC77835d.publish(new C37290y0("payment_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, Integer.valueOf(C73804f.m232822l((PaymentCompressedCtaState) interfaceC53426d3.getValue()) ? 1 : m189573j0(interfaceC53449i1).size()), c65766p.getBookingIdentifierId(), 1, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final List<ValidationError> m189573j0(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k0 */
    public static final Unit m189575k0(InterfaceC53449i1 interfaceC53449i1) {
        m189543P(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m189577l0(C65766p c65766p, InterfaceC74589u interfaceC74589u, AbstractC76863d abstractC76863d, OkHttpClient okHttpClient, C43325c c43325c, ContextInput contextInput, boolean z14, String str, final InterfaceC53449i1 interfaceC53449i1) throws RequiredDataMissingInQueryException {
        c65766p.m206307E4(interfaceC74589u, ((PaymentModuleQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getPaymentModule(), okHttpClient, new C73803e(c43325c), contextInput, z14, str, new Function1() { // from class: po1.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60725m0.m189579m0(interfaceC53449i1, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m189579m0(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m189545R(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final List m189581n0(InterfaceC53426d3 interfaceC53426d3) {
        return (List) interfaceC53426d3.getValue();
    }

    /* renamed from: o0 */
    public static final void m189583o0(InterfaceC53449i1<List<ValidationError>> interfaceC53449i1, List<ValidationError> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: p0 */
    public static final boolean m189585p0(C65766p c65766p) {
        return c65766p.getShouldHidePaymentFields();
    }

    /* renamed from: q0 */
    public static final boolean m189587q0(InterfaceC53426d3 interfaceC53426d3) {
        return ((Boolean) interfaceC53426d3.getValue()).booleanValue();
    }

    /* renamed from: r0 */
    public static final PaymentCompressedCtaState m189589r0(InterfaceC53426d3 interfaceC53426d3) {
        return (PaymentCompressedCtaState) interfaceC53426d3.getValue();
    }

    /* renamed from: s0 */
    public static final Unit m189591s0(C65766p c65766p) {
        c65766p.m206325Q4();
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m189593t0(C65766p c65766p) {
        c65766p.m206362z4();
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final String m189595u0(C65766p c65766p) {
        return c65766p.getBookingIdentifierId();
    }

    /* renamed from: v0 */
    public static final Unit m189597v0(Modifier modifier, AbstractC76863d abstractC76863d, String str, String str2, xx1 xx1Var, InterfaceC35841c interfaceC35841c, Function1 function1, C65766p c65766p, boolean z14, List list, String str3, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m189535L(modifier, abstractC76863d, str, str2, xx1Var, interfaceC35841c, function1, c65766p, z14, list, str3, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final boolean m189599w0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x0 */
    public static final void m189601x0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m189539N(interfaceC53449i1, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r8.mo8647a(r10, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r6.invoke(r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m189603y0(float r6, kotlin.InterfaceC53426d3<ko1.PaymentCompressedCtaState> r7, androidx.compose.foundation.relocation.InterfaceC2306b r8, ro1.C65766p r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof po1.C60725m0.g
            if (r0 == 0) goto L13
            r0 = r10
            po1.m0$g r0 = (po1.C60725m0.g) r0
            int r1 = r0.f241510f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f241510f = r1
            goto L18
        L13:
            po1.m0$g r0 = new po1.m0$g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f241509e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f241510f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L40
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.m122984b(r10)
            goto L8b
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.f241508d
            r9 = r6
            ro1.p r9 = (ro1.C65766p) r9
            kotlin.ResultKt.m122984b(r10)
            goto L73
        L40:
            kotlin.ResultKt.m122984b(r10)
            goto L65
        L44:
            kotlin.ResultKt.m122984b(r10)
            d1.i r10 = new d1.i
            r2 = 1069547520(0x3fc00000, float:1.5)
            float r6 = r6 * r2
            r2 = 0
            r10.<init>(r2, r2, r2, r6)
            java.lang.Object r6 = r7.getValue()
            ko1.b r6 = (ko1.PaymentCompressedCtaState) r6
            boolean r6 = to1.C73804f.m232822l(r6)
            if (r6 == 0) goto L68
            r0.f241510f = r5
            java.lang.Object r6 = r8.mo8647a(r10, r0)
            if (r6 != r1) goto L65
            goto L8a
        L65:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L68:
            r0.f241508d = r9
            r0.f241510f = r4
            java.lang.Object r6 = r8.mo8647a(r10, r0)
            if (r6 != r1) goto L73
            goto L8a
        L73:
            jm1.b2 r6 = r9.m206328S3()
            if (r6 == 0) goto L8e
            kotlin.jvm.functions.Function1 r6 = r6.m111362a()
            if (r6 == 0) goto L8e
            r7 = 0
            r0.f241508d = r7
            r0.f241510f = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L8b
        L8a:
            return r1
        L8b:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L8e:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60725m0.m189603y0(float, n0.d3, androidx.compose.foundation.relocation.b, ro1.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:340:? A[RETURN, SYNTHETIC] */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189605z0(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final ni.PaymentModuleQuery.PaymentModule r47, @org.jetbrains.annotations.NotNull final java.lang.String r48, @org.jetbrains.annotations.NotNull final md0.xx1 r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<? extends java.util.List<p513pi.PaymentCheckoutElement.FopModule>> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r51, boolean r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fo1.PaymentTrackingData, kotlin.Unit> r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<jm1.ValidationError>, kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r55, final p513pi.PaymentInstrumentElement r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ko1.FopItemInputs, kotlin.Unit> r57, @org.jetbrains.annotations.NotNull final mo1.C52654h r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r59, final boolean r60, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<ko1.PaymentCompressedCtaState> r62, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r63, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r64, final boolean r65, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r66, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r67, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r68, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r69, androidx.compose.runtime.InterfaceC3048a r70, final int r71, final int r72, final int r73, final int r74) {
        /*
            Method dump skipped, instructions count: 1853
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60725m0.m189605z0(androidx.compose.ui.Modifier, ni.b$f, java.lang.String, md0.xx1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, pi.t3, kotlin.jvm.functions.Function1, mo1.h, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int, int):void");
    }
}
