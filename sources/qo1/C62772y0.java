package qo1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import fo1.EnumC27675c;
import fo1.PaymentTrackingData;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37293z0;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import ko1.FopItemInputs;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lo1.C44481z;
import md0.m82;
import md0.mp2;
import md0.um0;
import md0.xx1;
import mo1.AbstractC52655i;
import mo1.C52654h;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentFOPSelector;
import p513pi.PaymentFopModuleDetail;
import p513pi.PaymentInstrumentContainer;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentInstrumentView;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import pq1.C60875j;
import qq1.C62931l;
import to1.C73804f;
import vj0.InterfaceC77835d;
import wn1.C80072a;
import wn1.C80082k;
import xv3.InterfaceC84103o0;

/* compiled from: PaymentSavedCardContent.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008d\u0002\u0010\"\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0000\u0012\u0004\u0012\u00020\r0\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u000bH\u0001¢\u0006\u0004\b\"\u0010#\u001aË\u0001\u0010+\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010'\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u000b2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190)2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0013H\u0003¢\u0006\u0004\b+\u0010,\u001a9\u0010/\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00192\b\u0010.\u001a\u0004\u0018\u00010\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0000H\u0003¢\u0006\u0004\b/\u00100\u001aM\u00104\u001a\u00020\r2\f\u00101\u001a\b\u0012\u0004\u0012\u00020%0\u00002\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0$\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u00103\u001a\u0002022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0002¢\u0006\u0004\b4\u00105\u001a+\u00106\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0000H\u0000¢\u0006\u0004\b6\u00107¨\u00068"}, m122960d2 = {"", "Lpi/t1$a;", "data", "Lmo1/h;", "fieldFactory", "Landroidx/compose/ui/Modifier;", "modifier", "", "shouldValidateForm", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function1;", "Ljm1/b2;", "", "onValidationCompletion", "Lpi/t3;", "selectedFOPOption", "Lko1/a;", "updateSelectedFOPOption", "Lkotlin/Function0;", "paymentFormLoadedState", "Ln0/d3;", "paymentUIDataUpdatedPostMutationState", "updatePaymentLoadedFlow", "clearFormFieldEntries", "", "checkoutSessionId", "filterFopList", "Lfo1/g;", "trackPaymentModuleEvents", "getBookingIdentifier", "Lkotlin/coroutines/Continuation;", "", "scrollToContainerModule", "h", "(Ljava/util/List;Lmo1/h;Landroidx/compose/ui/Modifier;ZLmd0/xx1;Lkotlin/jvm/functions/Function1;Lpi/t3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "", "Lmo1/i;", "paymentFormFields", "isMasterTnlBatchTestOnModernNativeEnabled", "isInModuleErrorBannerEnabled", "Ln0/i1;", "paymentFormHeading", "e", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLpi/t3;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "heading", "isLoaded", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "sections", "Lvj0/d;", "signalProvider", "n", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lvj0/d;Lkotlin/jvm/functions/Function0;)V", "m", "(Ljava/util/List;Ljava/util/List;)Z", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qo1.y0 */
/* loaded from: classes18.dex */
public final class C62772y0 {

    /* compiled from: PaymentSavedCardContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContentKt$PaymentSavedCardContent$1$1", m123675f = "PaymentSavedCardContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: qo1.y0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250399d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC52655i> f250400e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f250401f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f250402g;

        /* renamed from: h */
        public final /* synthetic */ List<PaymentCheckoutElement.FopModule> f250403h;

        /* renamed from: i */
        public final /* synthetic */ PaymentInstrumentElement f250404i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f250405j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Boolean, Unit> f250406k;

        /* renamed from: l */
        public final /* synthetic */ C52654h f250407l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<AbstractC52655i> list, Function0<Unit> function0, InterfaceC53449i1<String> interfaceC53449i1, List<PaymentCheckoutElement.FopModule> list2, PaymentInstrumentElement paymentInstrumentElement, InterfaceC53426d3<Boolean> interfaceC53426d3, Function1<? super Boolean, Unit> function1, C52654h c52654h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f250400e = list;
            this.f250401f = function0;
            this.f250402g = interfaceC53449i1;
            this.f250403h = list2;
            this.f250404i = paymentInstrumentElement;
            this.f250405j = interfaceC53426d3;
            this.f250406k = function1;
            this.f250407l = c52654h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f250400e, this.f250401f, this.f250402g, this.f250403h, this.f250404i, this.f250405j, this.f250406k, this.f250407l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<PaymentInstrumentView.Component> listM187667a;
            String label;
            C23268a.m68194g();
            if (this.f250399d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250400e.clear();
            this.f250401f.invoke();
            this.f250402g.setValue(null);
            ArrayList arrayList = new ArrayList();
            List<PaymentCheckoutElement.FopModule> list = this.f250403h;
            PaymentInstrumentElement paymentInstrumentElement = this.f250404i;
            String component = paymentInstrumentElement != null ? paymentInstrumentElement.getComponent() : null;
            if (component == null) {
                component = "";
            }
            PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetailM232818h = C73804f.m232818h(list, component);
            PaymentInstrumentElement paymentInstrumentElement2 = this.f250404i;
            String viewType = paymentInstrumentElement2 != null ? paymentInstrumentElement2.getViewType() : null;
            PaymentInstrumentView paymentInstrumentViewM232820j = C73804f.m232820j(fopSpecificDetailM232818h, viewType != null ? viewType : "");
            if (paymentInstrumentViewM232820j != null && (label = paymentInstrumentViewM232820j.getLabel()) != null) {
                InterfaceC53449i1<String> interfaceC53449i1 = this.f250402g;
                if (label.length() > 0) {
                    interfaceC53449i1.setValue(label);
                }
            }
            if (paymentInstrumentViewM232820j != null && (listM187667a = paymentInstrumentViewM232820j.m187667a()) != null) {
                C52654h c52654h = this.f250407l;
                Iterator<T> it = listM187667a.iterator();
                while (it.hasNext()) {
                    AbstractC52655i abstractC52655iM165400b = C52654h.m165400b(c52654h, null, (PaymentInstrumentView.Component) it.next(), fopSpecificDetailM232818h, 1, null);
                    if (abstractC52655iM165400b != null) {
                        arrayList.add(abstractC52655iM165400b);
                    }
                }
            }
            this.f250400e.addAll(arrayList);
            if (this.f250405j.getValue().booleanValue()) {
                this.f250406k.invoke(Boxing.m123669a(true));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContentKt$PaymentSavedCardContent$2$1", m123675f = "PaymentSavedCardContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.y0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250408d;

        /* renamed from: e */
        public final /* synthetic */ Function1<PaymentTrackingData, Unit> f250409e;

        /* renamed from: f */
        public final /* synthetic */ List<PaymentCheckoutElement.FopModule> f250410f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super PaymentTrackingData, Unit> function1, List<PaymentCheckoutElement.FopModule> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f250409e = function1;
            this.f250410f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f250409e, this.f250410f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250408d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250409e.invoke(new PaymentTrackingData(EnumC27675c.f102227f, null, C41062e.m123518e(C73804f.m232812b(this.f250410f)), null, null, null, null, null, Constants.SWIPE_THRESHOLD_VELOCITY, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentSavedCardContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContentKt$PaymentSavedCardContent$3$1", m123675f = "PaymentSavedCardContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.y0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250411d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC52655i> f250412e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<ValidationError>, Unit> f250413f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f250414g;

        /* renamed from: h */
        public final /* synthetic */ Function0<String> f250415h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<AbstractC52655i> list, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Function0<String> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f250412e = list;
            this.f250413f = function1;
            this.f250414g = interfaceC77835d;
            this.f250415h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f250412e, this.f250413f, this.f250414g, this.f250415h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250411d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C62772y0.m195544n(this.f250412e, this.f250413f, this.f250414g, this.f250415h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m195535e(final Modifier modifier, final List<PaymentCheckoutElement.FopModule> list, final List<String> list2, final List<AbstractC52655i> list3, final boolean z14, final PaymentInstrumentElement paymentInstrumentElement, final Function1<? super FopItemInputs, Unit> function1, final xx1 xx1Var, final Function0<String> function0, final boolean z15, final String str, final Function1<? super Continuation<? super Boolean>, ? extends Object> function12, final InterfaceC53449i1<String> interfaceC53449i1, final Function0<Boolean> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        float fM48461s5;
        float fM48152F5;
        InterfaceC3048a interfaceC3048a2;
        Iterator it;
        float f14;
        float f15;
        int i18;
        InterfaceC3048a interfaceC3048a3;
        int i19;
        PaymentInstrumentElement paymentInstrumentElement2 = paymentInstrumentElement;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-289249868);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(paymentInstrumentElement2) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        int i24 = i17;
        if ((i16 & 306783379) == 306783378 && (i24 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-289249868, i16, i24, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentMethodSection (PaymentSavedCardContent.kt:167)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "PaymentSavedCardContent");
            int i25 = i24;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1385691123);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = Boolean.valueOf(m195543m(list, list2));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            if (list3.isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(1385695896);
                fM48461s5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1385696728);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1385699960);
                fM48152F5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1385701048);
                fM48152F5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(1385702561);
            if (!zBooleanValue && paymentInstrumentElement2 != null) {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    PaymentCheckoutElement.FopModule fopModule = (PaymentCheckoutElement.FopModule) it4.next();
                    interfaceC3048aMo12172C.mo12271u(1385705854);
                    if (fopModule.getPaymentFOPSelector() != null) {
                        PaymentFOPSelector paymentFOPSelector = fopModule.getPaymentFOPSelector();
                        int i26 = i16 >> 6;
                        it = it4;
                        int i27 = i16 << 9;
                        InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                        f14 = fM48461s5;
                        i19 = i25;
                        f15 = fM48152F5;
                        i18 = i16;
                        C44481z.m139959m("", paymentFOPSelector, null, paymentInstrumentElement2, false, function1, list3, null, null, false, null, false, null, xx1Var, true, list2, function0, interfaceC3048a4, (i26 & 7168) | 6 | ((i16 >> 3) & 458752) | (i27 & 3670016), ((i16 >> 12) & 7168) | 24576 | (i27 & 458752) | (i26 & 3670016), 8084);
                        interfaceC3048a3 = interfaceC3048a4;
                        if (!list3.isEmpty()) {
                            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, f15), interfaceC3048a3, 0);
                        }
                    } else {
                        it = it4;
                        f14 = fM48461s5;
                        f15 = fM48152F5;
                        i18 = i16;
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                        i19 = i25;
                    }
                    interfaceC3048a3.mo12262r();
                    paymentInstrumentElement2 = paymentInstrumentElement;
                    i16 = i18;
                    fM48152F5 = f15;
                    interfaceC3048aMo12172C = interfaceC3048a3;
                    it4 = it;
                    i25 = i19;
                    fM48461s5 = f14;
                }
            }
            float f16 = fM48461s5;
            int i28 = i16;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            int i29 = i25;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1385732796);
            if (z15) {
                m82 m82Var = m82.f195602w;
                float fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b);
                interfaceC3048a2.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a2, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C80072a.class), interfaceC4101i1M258235a, "MESSAGE_MODULE_VIEWMODEL_KEYCPM_IN_MODULE", null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12221Z();
                C80072a c80072a = (C80072a) abstractC4086d1M258242e;
                interfaceC3048a2.mo12271u(1385740209);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: qo1.v0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62772y0.m195536f((String) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                Function1 function13 = (Function1) objMo12199O2;
                interfaceC3048a2.mo12262r();
                int i34 = i29 << 3;
                C80082k.m252926q(null, str, m82Var, true, fM48128C5, f16, function13, null, null, xx1Var, c80072a, null, function12, null, interfaceC3048a2, (i34 & 112) | 1576320 | ((i28 << 6) & 1879048192), i34 & 896, 10625);
            }
            interfaceC3048a2.mo12262r();
            m195540j(Modifier.INSTANCE, interfaceC53449i1.getValue(), function02.invoke(), list3, interfaceC3048a2, (i28 & 7168) | 6);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62772y0.m195537g(modifier, list, list2, list3, z14, paymentInstrumentElement, function1, xx1Var, function0, z15, str, function12, interfaceC53449i1, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m195536f(String str) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m195537g(Modifier modifier, List list, List list2, List list3, boolean z14, PaymentInstrumentElement paymentInstrumentElement, Function1 function1, xx1 xx1Var, Function0 function0, boolean z15, String str, Function1 function12, InterfaceC53449i1 interfaceC53449i1, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195535e(modifier, list, list2, list3, z14, paymentInstrumentElement, function1, xx1Var, function0, z15, str, function12, interfaceC53449i1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195538h(@org.jetbrains.annotations.NotNull final java.util.List<p513pi.PaymentCheckoutElement.FopModule> r31, @org.jetbrains.annotations.NotNull final mo1.C52654h r32, androidx.compose.p019ui.Modifier r33, final boolean r34, @org.jetbrains.annotations.NotNull final md0.xx1 r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<jm1.ValidationError>, kotlin.Unit> r36, final p513pi.PaymentInstrumentElement r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ko1.FopItemInputs, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r39, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<java.lang.Boolean> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final java.lang.String r43, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fo1.PaymentTrackingData, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo1.C62772y0.m195538h(java.util.List, mo1.h, androidx.compose.ui.Modifier, boolean, md0.xx1, kotlin.jvm.functions.Function1, pi.t3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m195539i(List list, C52654h c52654h, Modifier modifier, boolean z14, xx1 xx1Var, Function1 function1, PaymentInstrumentElement paymentInstrumentElement, Function1 function12, Function0 function0, InterfaceC53426d3 interfaceC53426d3, Function1 function13, Function0 function02, String str, List list2, Function1 function14, Function0 function03, Function1 function15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m195538h(list, c52654h, modifier, z14, xx1Var, function1, paymentInstrumentElement, function12, function0, interfaceC53426d3, function13, function02, str, list2, function14, function03, function15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m195540j(final Modifier modifier, final String str, final Boolean bool, final List<? extends AbstractC52655i> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(513129661);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bool) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(513129661, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardForm (PaymentSavedCardContent.kt:221)");
            }
            if (Intrinsics.m123810e(bool, Boolean.FALSE)) {
                interfaceC3048aMo12172C.mo12271u(2015012023);
                C60875j.m190242r(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "LoadingCard"), null, null, null, null, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), null, interfaceC3048aMo12172C, 6, 94);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2015226667);
                interfaceC3048aMo12172C.mo12271u(-766276659);
                if (str != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C62931l.m195906b(C3519q2.m15206a(companion, "PaymentSavedCardFormTitle"), new EgdsHeading(str, um0.f202306m), null, null, 0, interfaceC3048aMo12172C, 6, 28);
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "PaymentSavedCardForm");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(1307987981);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC52655i) it.next()).mo165393a(Modifier.INSTANCE, interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62772y0.m195541k(modifier, str, bool, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m195541k(Modifier modifier, String str, Boolean bool, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195540j(modifier, str, bool, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m195543m(@NotNull List<PaymentCheckoutElement.FopModule> data, @NotNull List<String> filterFopList) {
        int size;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(filterFopList, "filterFopList");
        for (PaymentCheckoutElement.FopModule fopModule : data) {
            if (fopModule.getPaymentFOPSelector() != null) {
                Iterator<T> it = fopModule.getPaymentFOPSelector().m188130c().iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    List<PaymentInstrumentContainer.Instrument> listM187979a = ((PaymentFOPSelector.SelectOption) it.next()).getPaymentInstrumentContainer().m187979a();
                    if (listM187979a != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listM187979a) {
                            List<String> list = filterFopList;
                            mp2 paymentMethod = ((PaymentInstrumentContainer.Instrument) obj).getPaymentInstrumentElement().getPaymentMethod();
                            if (!CollectionsKt.m123339k0(list, paymentMethod != null ? paymentMethod.getRawValue() : null)) {
                                arrayList.add(obj);
                            }
                        }
                        size = arrayList.size();
                    } else {
                        size = 0;
                    }
                    i14 += size;
                }
                return i14 <= 1;
            }
        }
        return true;
    }

    /* renamed from: n */
    public static final void m195544n(List<? extends AbstractC52655i> list, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Function0<String> function0) {
        interfaceC77835d.publish(new C37293z0("payment", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, function0.invoke(), 9, null)));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((AbstractC52655i) it.next()).mo165394k());
        }
        function1.invoke(arrayList);
    }
}
