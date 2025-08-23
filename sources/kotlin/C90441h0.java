package kotlin;

import android.view.View;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.p063eg.android.core.template.models.TemplateState;
import com.p063eg.checkout.presentation.AbstractC8939o;
import com.p063eg.checkout.presentation.C8940p;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jm1.AbstractC37224f;
import jm1.C37206a1;
import jm1.C37208b;
import jm1.C37210b1;
import jm1.C37214c1;
import jm1.C37246k1;
import jm1.C37252m;
import jm1.C37263p0;
import jm1.C37266q0;
import jm1.C37269r0;
import jm1.C37276t1;
import jm1.C37280v;
import jm1.C37281v0;
import jm1.C37284w0;
import jm1.C37287x0;
import jm1.C37290y0;
import jm1.C37293z0;
import kk0.CheckoutSessionIdentifier;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.C90441h0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa0;
import md0.xx1;
import p735xc.CheckoutDetailsBookButtonQuery;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tk0.C72883p;
import tk0.CheckoutScreenState;
import tk0.InterfaceC72886s;
import tk0.InterfaceC72888u;
import tk0.UnrecoverableErrorData;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85668h;
import yk0.EnumC85665e;
import ym1.ErrorScreenIdentifiers;

/* compiled from: CheckoutScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u00ad\u0001\u0010\u0012\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a¿\u0002\u00103\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00002\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00020\u000e2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010/2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u0000H\u0003¢\u0006\u0004\b3\u00104\u001aý\u0002\u0010?\u001a\u00020\u00022\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010=\u001a\u00020\u001c2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010/2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00020\u0000H\u0003¢\u0006\u0004\b?\u0010@\u001a#\u0010C\u001a\u00020\u00022\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u00020\u0000H\u0003¢\u0006\u0004\bC\u0010D¨\u0006K²\u0006\f\u0010F\u001a\u00020E8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u0004\u0018\u00010(8\nX\u008a\u0084\u0002²\u0006\u000e\u0010+\u001a\u0004\u0018\u00010*8\nX\u008a\u0084\u0002²\u0006\f\u0010G\u001a\u00020\u001c8\nX\u008a\u0084\u0002²\u0006\u000e\u0010H\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010J\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function1;", "", "", "navigateToConfirmation", "Lym1/a;", "navigateToError", "navigateToWebView", "Lkotlin/Function0;", "reloadCheckoutScreen", "handleUrlRedirect", "Lcom/eg/checkout/presentation/p;", "activityViewModel", "Ltk0/p;", "screenViewModel", "Lkotlin/Function2;", "Lmd0/pa0;", "navigateToOKCCApplicationWebView", "handleBackPress", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/eg/checkout/presentation/p;Ltk0/p;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltk0/t;", "screenState", "checkoutSessionId", "b0", "(Ltk0/t;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "state", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "shouldShowLoader", "tripId", "uiState", "legacyUrl", "handleRedirectUrl", "toggleSpinnerState", "Lcom/eg/android/core/template/models/TemplateState;", "templateState", "shouldUseTemplateApi", "isUserLoggedIn", "isBookingInProgress", "Lxc/a$c;", "checkoutBookButtonsData", "Lxc/a$d;", "checkoutBookingDialogData", "buildVariant", "domainUrl", "isProductionEndpoint", "", "filterFOPList", "toggleBookingLoaderState", "toggleCenterLoadingSpinnerState", "L", "(Ltk0/t;Lmd0/xx1;ZLjava/lang/String;Ltk0/t;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lcom/eg/android/core/template/models/TemplateState;ZZZLxc/a$c;Lxc/a$d;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkk0/a;", "moduleIdentifiers", "shouldShowLoadingSpinner", "criticalModuleLoadingState", "loyaltyBurnModuleLoadingState", "partialBurnInputFocusState", "isBookButtonEnabled", "checkoutBookButtonData", "s", "(Landroidx/compose/ui/Modifier;Lkk0/a;Lmd0/xx1;Ljava/lang/String;ZLtk0/t;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Lcom/eg/android/core/template/models/TemplateState;ZZZLxc/a$c;Lxc/a$d;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "Ljm1/f;", "onSignal", "Z", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "checkoutIdentifiers", "isHapticsActive", "isCriticalModuleLoading", "isLoyaltyBurnModuleLoading", "isPartialBurnInputFocused", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.h0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C90441h0 {

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutModules$onShowToast$1$1$1", m123675f = "CheckoutScreen.kt", m123676l = {463}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276559d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f276560e;

        /* renamed from: f */
        public final /* synthetic */ String f276561f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2749h3 c2749h3, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f276560e = c2749h3;
            this.f276561f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f276560e, this.f276561f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276559d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f276560e;
                String str = this.f276561f;
                this.f276559d = 1;
                if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$10$1", m123675f = "CheckoutScreen.kt", m123676l = {221}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276562d;

        /* renamed from: e */
        public final /* synthetic */ C72883p f276563e;

        /* renamed from: f */
        public final /* synthetic */ String f276564f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C72883p c72883p, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f276563e = c72883p;
            this.f276564f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f276563e, this.f276564f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276562d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f276563e.m229457V4()) {
                    C72883p c72883p = this.f276563e;
                    String str = this.f276564f;
                    this.f276562d = 1;
                    if (c72883p.m229490n4(str, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.h0$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C72883p f276565d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C72883p c72883p) {
            super(1, Intrinsics.Kotlin.class, "toggleLoadingSpinnerState", "CheckoutScreen$toggleLoadingSpinnerState(Lcom/eg/checkout/presentation/checkoutScreen/viewModel/CheckoutContainerViewModel;Z)V", 0);
            this.f276565d = c72883p;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            C90441h0.m215714K(this.f276565d, z14);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.h0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C72883p f276566d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C72883p c72883p) {
            super(1, Intrinsics.Kotlin.class, "toggleCenterLoadingSpinnerState", "CheckoutScreen$toggleCenterLoadingSpinnerState(Lcom/eg/checkout/presentation/checkoutScreen/viewModel/CheckoutContainerViewModel;Z)V", 0);
            this.f276566d = c72883p;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            C90441h0.m215713J(this.f276566d, z14);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$3$1", m123675f = "CheckoutScreen.kt", m123676l = {110}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276567d;

        /* renamed from: e */
        public final /* synthetic */ C8940p f276568e;

        /* renamed from: f */
        public final /* synthetic */ C72883p f276569f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f276570g;

        /* compiled from: CheckoutScreen.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/eg/checkout/presentation/o;", "activityUiEvent", "", "<anonymous>", "(Lcom/eg/checkout/presentation/o;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$3$1$1", m123675f = "CheckoutScreen.kt", m123676l = {112}, m123677m = "invokeSuspend")
        /* renamed from: sk0.h0$e$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC8939o, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f276571d;

            /* renamed from: e */
            public /* synthetic */ Object f276572e;

            /* renamed from: f */
            public final /* synthetic */ C72883p f276573f;

            /* renamed from: g */
            public final /* synthetic */ xx1 f276574g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C72883p c72883p, xx1 xx1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f276573f = c72883p;
                this.f276574g = xx1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f276573f, this.f276574g, continuation);
                aVar.f276572e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f276571d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (!Intrinsics.m123810e((AbstractC8939o) this.f276572e, AbstractC8939o.a.f44532a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C72883p c72883p = this.f276573f;
                    String strName = this.f276574g.name();
                    this.f276571d = 1;
                    if (c72883p.m229467b6(strName, this) == objM68194g) {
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
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC8939o abstractC8939o, Continuation<? super Unit> continuation) {
                return ((a) create(abstractC8939o, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C8940p c8940p, C72883p c72883p, xx1 xx1Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f276568e = c8940p;
            this.f276569f = c72883p;
            this.f276570g = xx1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f276568e, this.f276569f, this.f276570g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276567d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<AbstractC8939o> interfaceC5605i0M35644q3 = this.f276568e.m35644q3();
                a aVar = new a(this.f276569f, this.f276570g, null);
                this.f276567d = 1;
                if (C5608k.m25696k(interfaceC5605i0M35644q3, aVar, this) == objM68194g) {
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

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$4$1", m123675f = "CheckoutScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276575d;

        /* renamed from: e */
        public final /* synthetic */ C72883p f276576e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<CheckoutIdentifiers> f276577f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C72883p c72883p, InterfaceC53426d3<CheckoutIdentifiers> interfaceC53426d3, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f276576e = c72883p;
            this.f276577f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f276576e, this.f276577f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f276575d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f276576e.m229458V5(C90441h0.m215709F(this.f276577f).getCheckoutUrl());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$5$1", m123675f = "CheckoutScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276578d;

        /* renamed from: e */
        public final /* synthetic */ View f276579e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f276580f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(View view, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f276579e = view;
            this.f276580f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f276579e, this.f276580f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f276578d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C90441h0.m215762y(this.f276580f)) {
                this.f276579e.performHapticFeedback(17);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$6$1", m123675f = "CheckoutScreen.kt", m123676l = {190}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276581d;

        /* renamed from: e */
        public final /* synthetic */ C72883p f276582e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f276583f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f276584g;

        /* renamed from: h */
        public final /* synthetic */ Function1<UnrecoverableErrorData, Unit> f276585h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f276586i;

        /* compiled from: CheckoutScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sk0.h0$h$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC77835d f276587d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f276588e;

            /* renamed from: f */
            public final /* synthetic */ Function1<UnrecoverableErrorData, Unit> f276589f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f276590g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC77835d interfaceC77835d, Function1<? super String, Unit> function1, Function1<? super UnrecoverableErrorData, Unit> function12, Function0<Unit> function0) {
                this.f276587d = interfaceC77835d;
                this.f276588e = function1;
                this.f276589f = function12;
                this.f276590g = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC72888u interfaceC72888u, Continuation<? super Unit> continuation) {
                C90441h0.m215760w(this.f276587d, this.f276588e, this.f276589f, this.f276590g, interfaceC72888u);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(C72883p c72883p, InterfaceC77835d interfaceC77835d, Function1<? super String, Unit> function1, Function1<? super UnrecoverableErrorData, Unit> function12, Function0<Unit> function0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f276582e = c72883p;
            this.f276583f = interfaceC77835d;
            this.f276584g = function1;
            this.f276585h = function12;
            this.f276586i = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f276582e, this.f276583f, this.f276584g, this.f276585h, this.f276586i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276581d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<InterfaceC72888u> interfaceC5605i0M229513z4 = this.f276582e.m229513z4();
                a aVar = new a(this.f276583f, this.f276584g, this.f276585h, this.f276586i);
                this.f276581d = 1;
                if (interfaceC5605i0M229513z4.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$7$1", m123675f = "CheckoutScreen.kt", m123676l = {197}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276591d;

        /* renamed from: e */
        public final /* synthetic */ C72883p f276592e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C72883p c72883p, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f276592e = c72883p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f276592e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276591d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C72883p c72883p = this.f276592e;
                this.f276591d = 1;
                if (c72883p.m229484k4(this) == objM68194g) {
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

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$9$1", m123675f = "CheckoutScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276593d;

        /* renamed from: e */
        public final /* synthetic */ C72883p f276594e;

        /* renamed from: f */
        public final /* synthetic */ String f276595f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f276596g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C72883p c72883p, String str, xx1 xx1Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f276594e = c72883p;
            this.f276595f = str;
            this.f276596g = xx1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f276594e, this.f276595f, this.f276596g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f276593d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f276594e.m229485k5(new InterfaceC72886s.SessionInitiated(this.f276595f, this.f276596g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$CheckoutScreen$onError$1$1$1", m123675f = "CheckoutScreen.kt", m123676l = {150}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276597d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f276598e;

        /* renamed from: f */
        public final /* synthetic */ UnrecoverableErrorData f276599f;

        /* renamed from: g */
        public final /* synthetic */ C72883p f276600g;

        /* renamed from: h */
        public final /* synthetic */ String f276601h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C85666f c85666f, UnrecoverableErrorData unrecoverableErrorData, C72883p c72883p, String str, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f276598e = c85666f;
            this.f276599f = unrecoverableErrorData;
            this.f276600g = c72883p;
            this.f276601h = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f276598e, this.f276599f, this.f276600g, this.f276601h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276597d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = this.f276598e;
                Log.Level level = Log.Level.ERROR;
                String reason = this.f276599f.getReason().getReason();
                CheckoutLoggingEvent.ErrorInitiated errorInitiated = new CheckoutLoggingEvent.ErrorInitiated(true, false, this.f276601h, Constants.LODGING_LOB_SURVEY, null, this.f276599f.getReason().getCom.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams.flow java.lang.String(), "", reason, this.f276600g.m229445K4(), 16, null);
                this.f276597d = 1;
                if (c85666f.m269095e(level, errorInitiated, this) == objM68194g) {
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

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.h0$l */
    public static final class l implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f276602d;

        public l(InterfaceC2021k interfaceC2021k) {
            this.f276602d = interfaceC2021k;
        }

        /* renamed from: a */
        public final void m215766a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1041544368, i14, -1, "com.eg.checkout.presentation.checkoutScreen.view.Container.<anonymous>.<anonymous> (CheckoutScreen.kt:399)");
            }
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C3519q2.m15206a(this.f276602d.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12802e()), "CenterLoadingSpinner"), null, interfaceC3048a, AbstractC68185j.b.f272776n, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215766a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$SignalProcessor$1$1", m123675f = "CheckoutScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sk0.h0$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276603d;

        /* renamed from: e */
        public /* synthetic */ Object f276604e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f276605f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC37224f, Unit> f276606g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(InterfaceC77835d interfaceC77835d, Function1<? super AbstractC37224f, Unit> function1, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f276605f = interfaceC77835d;
            this.f276606g = function1;
        }

        /* renamed from: R */
        public static final Unit m215778R(Function1 function1, C37266q0 c37266q0) {
            function1.invoke(c37266q0);
            return Unit.f159932a;
        }

        /* renamed from: S */
        public static final Unit m215779S(Function1 function1, C37269r0 c37269r0) {
            function1.invoke(c37269r0);
            return Unit.f159932a;
        }

        /* renamed from: T */
        public static final Unit m215780T(Function1 function1, C37276t1 c37276t1) {
            function1.invoke(c37276t1);
            return Unit.f159932a;
        }

        /* renamed from: U */
        public static final Unit m215781U(Function1 function1, C37252m c37252m) {
            function1.invoke(c37252m);
            return Unit.f159932a;
        }

        /* renamed from: V */
        public static final Unit m215782V(Function1 function1, C37246k1 c37246k1) {
            function1.invoke(c37246k1);
            return Unit.f159932a;
        }

        /* renamed from: W */
        public static final Unit m215783W(Function1 function1, C37284w0 c37284w0) {
            function1.invoke(c37284w0);
            return Unit.f159932a;
        }

        /* renamed from: X */
        public static final Unit m215784X(Function1 function1, C37208b c37208b) {
            function1.invoke(c37208b);
            return Unit.f159932a;
        }

        /* renamed from: Y */
        public static final Unit m215785Y(Function1 function1, C37280v c37280v) {
            function1.invoke(c37280v);
            return Unit.f159932a;
        }

        /* renamed from: Z */
        public static final Unit m215786Z(Function1 function1, C37263p0 c37263p0) {
            function1.invoke(c37263p0);
            return Unit.f159932a;
        }

        /* renamed from: a0 */
        public static final Unit m215787a0(Function1 function1, C37287x0 c37287x0) {
            function1.invoke(c37287x0);
            return Unit.f159932a;
        }

        /* renamed from: b0 */
        public static final Unit m215788b0(Function1 function1, C37214c1 c37214c1) {
            function1.invoke(c37214c1);
            return Unit.f159932a;
        }

        /* renamed from: c0 */
        public static final Unit m215789c0(Function1 function1, C37281v0 c37281v0) {
            function1.invoke(c37281v0);
            return Unit.f159932a;
        }

        /* renamed from: e0 */
        public static final Unit m215790e0(Function1 function1, C37293z0 c37293z0) {
            function1.invoke(c37293z0);
            return Unit.f159932a;
        }

        /* renamed from: f0 */
        public static final Unit m215791f0(Function1 function1, C37210b1 c37210b1) {
            function1.invoke(c37210b1);
            return Unit.f159932a;
        }

        /* renamed from: g0 */
        public static final Unit m215792g0(Function1 function1, C37290y0 c37290y0) {
            function1.invoke(c37290y0);
            return Unit.f159932a;
        }

        /* renamed from: h0 */
        public static final Unit m215793h0(Function1 function1, C37206a1 c37206a1) {
            function1.invoke(c37206a1);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = new m(this.f276605f, this.f276606g, continuation);
            mVar.f276604e = obj;
            return mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f276603d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f276604e;
            InterfaceC77835d interfaceC77835d = this.f276605f;
            final Function1<AbstractC37224f, Unit> function1 = this.f276606g;
            Function1 function12 = new Function1() { // from class: sk0.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215778R(function1, (C37266q0) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37266q0.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            InterfaceC77835d interfaceC77835d2 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function13 = this.f276606g;
            Function1 function14 = new Function1() { // from class: sk0.v0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215779S(function13, (C37269r0) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37269r0.class), interfaceC84103o0, C84060e1.m264496c(), null, function14);
            InterfaceC77835d interfaceC77835d3 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function15 = this.f276606g;
            Function1 function16 = new Function1() { // from class: sk0.w0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215786Z(function15, (C37263p0) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(C37263p0.class), interfaceC84103o0, C84060e1.m264496c(), null, function16);
            InterfaceC77835d interfaceC77835d4 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function17 = this.f276606g;
            Function1 function18 = new Function1() { // from class: sk0.x0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215787a0(function17, (C37287x0) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(C37287x0.class), interfaceC84103o0, C84060e1.m264496c(), null, function18);
            InterfaceC77835d interfaceC77835d5 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function19 = this.f276606g;
            Function1 function110 = new Function1() { // from class: sk0.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215788b0(function19, (C37214c1) obj2);
                }
            };
            interfaceC77835d5.subscribe(Reflection.m123839c(C37214c1.class), interfaceC84103o0, C84060e1.m264496c(), null, function110);
            InterfaceC77835d interfaceC77835d6 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function111 = this.f276606g;
            Function1 function112 = new Function1() { // from class: sk0.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215789c0(function111, (C37281v0) obj2);
                }
            };
            interfaceC77835d6.subscribe(Reflection.m123839c(C37281v0.class), interfaceC84103o0, C84060e1.m264496c(), null, function112);
            InterfaceC77835d interfaceC77835d7 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function113 = this.f276606g;
            Function1 function114 = new Function1() { // from class: sk0.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215790e0(function113, (C37293z0) obj2);
                }
            };
            interfaceC77835d7.subscribe(Reflection.m123839c(C37293z0.class), interfaceC84103o0, C84060e1.m264496c(), null, function114);
            InterfaceC77835d interfaceC77835d8 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function115 = this.f276606g;
            Function1 function116 = new Function1() { // from class: sk0.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215791f0(function115, (C37210b1) obj2);
                }
            };
            interfaceC77835d8.subscribe(Reflection.m123839c(C37210b1.class), interfaceC84103o0, C84060e1.m264496c(), null, function116);
            InterfaceC77835d interfaceC77835d9 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function117 = this.f276606g;
            Function1 function118 = new Function1() { // from class: sk0.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215792g0(function117, (C37290y0) obj2);
                }
            };
            interfaceC77835d9.subscribe(Reflection.m123839c(C37290y0.class), interfaceC84103o0, C84060e1.m264496c(), null, function118);
            InterfaceC77835d interfaceC77835d10 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function119 = this.f276606g;
            Function1 function120 = new Function1() { // from class: sk0.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215793h0(function119, (C37206a1) obj2);
                }
            };
            interfaceC77835d10.subscribe(Reflection.m123839c(C37206a1.class), interfaceC84103o0, C84060e1.m264496c(), null, function120);
            InterfaceC77835d interfaceC77835d11 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function121 = this.f276606g;
            Function1 function122 = new Function1() { // from class: sk0.p0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215780T(function121, (C37276t1) obj2);
                }
            };
            interfaceC77835d11.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function122);
            InterfaceC77835d interfaceC77835d12 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function123 = this.f276606g;
            Function1 function124 = new Function1() { // from class: sk0.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215781U(function123, (C37252m) obj2);
                }
            };
            interfaceC77835d12.subscribe(Reflection.m123839c(C37252m.class), interfaceC84103o0, C84060e1.m264496c(), null, function124);
            InterfaceC77835d interfaceC77835d13 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function125 = this.f276606g;
            Function1 function126 = new Function1() { // from class: sk0.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215782V(function125, (C37246k1) obj2);
                }
            };
            interfaceC77835d13.subscribe(Reflection.m123839c(C37246k1.class), interfaceC84103o0, C84060e1.m264496c(), null, function126);
            InterfaceC77835d interfaceC77835d14 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function127 = this.f276606g;
            Function1 function128 = new Function1() { // from class: sk0.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215783W(function127, (C37284w0) obj2);
                }
            };
            interfaceC77835d14.subscribe(Reflection.m123839c(C37284w0.class), interfaceC84103o0, C84060e1.m264496c(), null, function128);
            InterfaceC77835d interfaceC77835d15 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function129 = this.f276606g;
            Function1 function130 = new Function1() { // from class: sk0.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215784X(function129, (C37208b) obj2);
                }
            };
            interfaceC77835d15.subscribe(Reflection.m123839c(C37208b.class), interfaceC84103o0, C84060e1.m264496c(), null, function130);
            InterfaceC77835d interfaceC77835d16 = this.f276605f;
            final Function1<AbstractC37224f, Unit> function131 = this.f276606g;
            Function1 function132 = new Function1() { // from class: sk0.u0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C90441h0.m.m215785Y(function131, (C37280v) obj2);
                }
            };
            interfaceC77835d16.subscribe(Reflection.m123839c(C37280v.class), interfaceC84103o0, C84060e1.m264496c(), null, function132);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutScreenKt$UiStateLogger$1$1", m123675f = "CheckoutScreen.kt", m123676l = {278}, m123677m = "invokeSuspend")
    /* renamed from: sk0.h0$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276607d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f276608e;

        /* renamed from: f */
        public final /* synthetic */ String f276609f;

        /* renamed from: g */
        public final /* synthetic */ CheckoutScreenState f276610g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C85666f c85666f, String str, CheckoutScreenState checkoutScreenState, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f276608e = c85666f;
            this.f276609f = str;
            this.f276610g = checkoutScreenState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f276608e, this.f276609f, this.f276610g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276607d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = this.f276608e;
                Log.Level level = Log.Level.INFO;
                CheckoutLoggingEvent.UiStateUpdatedEvent uiStateUpdatedEvent = new CheckoutLoggingEvent.UiStateUpdatedEvent(this.f276609f, this.f276610g.toString(), true, false, "HOTELS");
                this.f276607d = 1;
                if (c85666f.m269095e(level, uiStateUpdatedEvent, this) == objM68194g) {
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
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m215704A(C72883p c72883p, AbstractC37224f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c72883p.m229485k5(new InterfaceC72886s.SignalReceived(it));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m215705B(C72883p c72883p, boolean z14) {
        c72883p.m229485k5(new InterfaceC72886s.ToggleBookingLoader(z14));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m215706C(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(url);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m215707D(Function1 function1, Function1 function12, Function1 function13, Function0 function0, Function1 function14, C8940p c8940p, C72883p c72883p, Function2 function2, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215759v(function1, function12, function13, function0, function14, c8940p, c72883p, function2, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m215708E(String str, pa0 pa0Var) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(pa0Var, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final CheckoutIdentifiers m215709F(InterfaceC53426d3<CheckoutIdentifiers> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: G */
    public static final CheckoutScreenState m215710G(InterfaceC53426d3<CheckoutScreenState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: H */
    public static final CheckoutDetailsBookButtonQuery.CheckoutBookButton m215711H(InterfaceC53426d3<CheckoutDetailsBookButtonQuery.CheckoutBookButton> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: I */
    public static final CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup m215712I(InterfaceC53426d3<CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: J */
    public static final void m215713J(C72883p c72883p, boolean z14) {
        c72883p.m229485k5(new InterfaceC72886s.ToggleCenterLoadingSpinner(z14));
    }

    /* renamed from: K */
    public static final void m215714K(C72883p c72883p, boolean z14) {
        c72883p.m229485k5(new InterfaceC72886s.ToggleLoadingSpinner(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f5 A[PHI: r26
  0x01f5: PHI (r26v14 int) = (r26v0 int), (r26v6 int), (r26v7 int) binds: [B:173:0x01f3, B:183:0x0210, B:182:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0219 A[PHI: r23
  0x0219: PHI (r23v66 int) = (r23v21 int), (r23v27 int), (r23v28 int) binds: [B:185:0x0217, B:195:0x0234, B:194:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:383:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215715L(final tk0.CheckoutScreenState r39, md0.xx1 r40, final boolean r41, final java.lang.String r42, final tk0.CheckoutScreenState r43, final java.lang.String r44, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r45, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r46, final kotlin.jvm.functions.Function0<kotlin.Unit> r47, final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r48, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super md0.pa0, kotlin.Unit> r49, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r50, final com.p063eg.android.core.template.models.TemplateState r51, final boolean r52, final boolean r53, final boolean r54, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r55, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup r56, final java.lang.String r57, final java.lang.String r58, final boolean r59, final java.util.List<java.lang.String> r60, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r61, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r62, androidx.compose.runtime.InterfaceC3048a r63, final int r64, final int r65, final int r66, final int r67) {
        /*
            Method dump skipped, instructions count: 1887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90441h0.m215715L(tk0.t, md0.xx1, boolean, java.lang.String, tk0.t, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, com.eg.android.core.template.models.TemplateState, boolean, boolean, boolean, xc.a$c, xc.a$d, java.lang.String, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: M */
    public static final boolean m215716M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m215717N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final boolean m215718O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m215719P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final boolean m215720Q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: R */
    public static final void m215721R(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: S */
    public static final Unit m215722S(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m215723T(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m215717N(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m215724U(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m215719P(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m215725V(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m215721R(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m215726W() {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m215727X(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m215728Y(CheckoutScreenState checkoutScreenState, xx1 xx1Var, boolean z14, String str, CheckoutScreenState checkoutScreenState2, String str2, Function1 function1, Function1 function12, Function0 function0, Function1 function13, Function2 function2, Function1 function14, TemplateState templateState, boolean z15, boolean z16, boolean z17, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, String str3, String str4, boolean z18, List list, Function1 function15, Function1 function16, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m215715L(checkoutScreenState, xx1Var, z14, str, checkoutScreenState2, str2, function1, function12, function0, function13, function2, function14, templateState, z15, z16, z17, checkoutBookButton, checkoutBookingDialogGroup, str3, str4, z18, list, function15, function16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m215729Z(final Function1<? super AbstractC37224f, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-749566627);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-749566627, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.SignalProcessor (CheckoutScreen.kt:536)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(288483739);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new m(interfaceC77835d, function1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sk0.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90441h0.m215731a0(function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m215731a0(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215729Z(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m215733b0(final CheckoutScreenState checkoutScreenState, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(249414499);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(checkoutScreenState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(249414499, i15, -1, "com.eg.checkout.presentation.checkoutScreen.view.UiStateLogger (CheckoutScreen.kt:272)");
            }
            C85666f c85666f = (C85666f) interfaceC3048aMo12172C.mo12231e(C85668h.m269101f());
            interfaceC3048aMo12172C.mo12271u(-682931995);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c85666f) | ((i15 & 112) == 32);
            int i16 = i15 & 14;
            boolean z14 = zMo12203Q | (i16 == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n(c85666f, str, checkoutScreenState, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(checkoutScreenState, (Function2) objMo12199O, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sk0.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90441h0.m215735c0(checkoutScreenState, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m215735c0(CheckoutScreenState checkoutScreenState, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215733b0(checkoutScreenState, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:348:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215756s(final androidx.compose.p019ui.Modifier r43, final kk0.CheckoutSessionIdentifier r44, final md0.xx1 r45, final java.lang.String r46, final boolean r47, final tk0.CheckoutScreenState r48, final java.lang.String r49, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r50, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r51, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r52, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r53, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r54, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r56, final boolean r57, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super md0.pa0, kotlin.Unit> r58, final com.p063eg.android.core.template.models.TemplateState r59, final boolean r60, final boolean r61, final boolean r62, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r63, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup r64, final java.lang.String r65, final java.lang.String r66, final boolean r67, final java.util.List<java.lang.String> r68, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r69, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r70, androidx.compose.runtime.InterfaceC3048a r71, final int r72, final int r73, final int r74, final int r75) {
        /*
            Method dump skipped, instructions count: 1468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90441h0.m215756s(androidx.compose.ui.Modifier, kk0.a, md0.xx1, java.lang.String, boolean, tk0.t, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function2, com.eg.android.core.template.models.TemplateState, boolean, boolean, boolean, xc.a$c, xc.a$d, java.lang.String, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m215757t(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2749h3, message, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m215758u(Modifier modifier, CheckoutSessionIdentifier checkoutSessionIdentifier, xx1 xx1Var, String str, boolean z14, CheckoutScreenState checkoutScreenState, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, boolean z15, Function2 function2, TemplateState templateState, boolean z16, boolean z17, boolean z18, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup, String str3, String str4, boolean z19, List list, Function1 function18, Function1 function19, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m215756s(modifier, checkoutSessionIdentifier, xx1Var, str, z14, checkoutScreenState, str2, function1, function12, function13, function14, function15, function16, function17, z15, function2, templateState, z16, z17, z18, checkoutBookButton, checkoutBookingDialogGroup, str3, str4, z19, list, function18, function19, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215759v(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r39, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r42, com.p063eg.checkout.presentation.C8940p r43, tk0.C72883p r44, kotlin.jvm.functions.Function2<? super java.lang.String, ? super md0.pa0, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90441h0.m215759v(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.eg.checkout.presentation.p, tk0.p, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final void m215760w(InterfaceC77835d interfaceC77835d, Function1<? super String, Unit> function1, Function1<? super UnrecoverableErrorData, Unit> function12, Function0<Unit> function0, InterfaceC72888u interfaceC72888u) {
        if (interfaceC72888u instanceof InterfaceC72888u.PublishSignal) {
            interfaceC77835d.publish(((InterfaceC72888u.PublishSignal) interfaceC72888u).getSignal());
        } else if (interfaceC72888u instanceof InterfaceC72888u.NavigateToConfirmation) {
            function1.invoke(((InterfaceC72888u.NavigateToConfirmation) interfaceC72888u).getOrderId());
        } else {
            if (!(interfaceC72888u instanceof InterfaceC72888u.NavigateToError)) {
                throw new NoWhenBranchMatchedException();
            }
            function12.invoke(((InterfaceC72888u.NavigateToError) interfaceC72888u).getErrorData());
        }
    }

    /* renamed from: x */
    public static final Unit m215761x(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m215762y(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final Unit m215763z(InterfaceC84103o0 interfaceC84103o0, C8940p c8940p, Function1 function1, C85666f c85666f, C72883p c72883p, String str, UnrecoverableErrorData errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        C84086k.m264625d(interfaceC84103o0, null, null, new k(c85666f, errorData, c72883p, str, null), 3, null);
        c8940p.m35639D3(EnumC85665e.f353400d, errorData.getUiSignalSharedTypeInput());
        String errorToken = errorData.getErrorToken();
        String errorName = errorData.getErrorName();
        if (errorName == null) {
            errorName = "";
        }
        String errorDescription = errorData.getErrorDescription();
        function1.invoke(new ErrorScreenIdentifiers(errorToken, errorName, errorDescription != null ? errorDescription : "", errorData.getReasonUrn()));
        return Unit.f159932a;
    }
}
