package po1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import fo1.EnumC27675c;
import fo1.PaymentTrackingData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37293z0;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import ko1.PaymentCompressedCtaState;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import mo1.AbstractC52655i;
import mo1.C52654h;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentFopModuleDetail;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentInstrumentView;
import p513pi.PaymentOptionsLogoList;
import to1.C73804f;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: PaymentCollapsibleModuleContent.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a³\u0002\u0010&\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u0004\u0012\u00020\u00100\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u001b\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0001¢\u0006\u0004\b&\u0010'\u001a]\u0010-\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00022\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0*\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010,\u001a\u00020+2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"", "checkoutSessionId", "", "Lpi/t1$a;", "data", "Lmo1/h;", "fieldFactory", "Landroidx/compose/ui/Modifier;", "modifier", "", "shouldValidateForm", "Lkotlin/Function0;", "Lko1/b;", "getCompressedCtaState", "Lkotlin/Function1;", "Ljm1/b2;", "", "onValidationCompletion", "Lpi/t3;", "selectedFOPOption", "Lko1/a;", "updateSelectedFOPOption", "paymentFormLoadedState", "paymentUIDataUpdatedPostMutation", "updatePaymentLoadedFlow", "updateCtaState", "resetValuesForUnSavedData", "shouldOpenFullSheetOnFOPUpdateSuccess", "closeFullSheet", "Lpi/q4;", "logoList", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "clearFormFieldEntries", "filterFOPList", "Lfo1/g;", "trackPaymentModuleEvents", "getBookingIdentifier", "b", "(Ljava/lang/String;Ljava/util/List;Lmo1/h;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lpi/t3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lpi/q4;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;IIII)V", "Lmo1/i;", "sections", "", "Lvj0/d;", "signalProvider", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lvj0/d;Lkotlin/jvm/functions/Function0;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: po1.i1 */
/* loaded from: classes18.dex */
public final class C60714i1 {

    /* compiled from: PaymentCollapsibleModuleContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleModuleContentKt$PaymentCollapsibleModuleContent$1$1", m123675f = "PaymentCollapsibleModuleContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: po1.i1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241416d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC52655i> f241417e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f241418f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f241419g;

        /* renamed from: h */
        public final /* synthetic */ List<PaymentCheckoutElement.FopModule> f241420h;

        /* renamed from: i */
        public final /* synthetic */ PaymentInstrumentElement f241421i;

        /* renamed from: j */
        public final /* synthetic */ boolean f241422j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Boolean, Unit> f241423k;

        /* renamed from: l */
        public final /* synthetic */ C52654h f241424l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<AbstractC52655i> list, Function0<Unit> function0, InterfaceC53449i1<String> interfaceC53449i1, List<PaymentCheckoutElement.FopModule> list2, PaymentInstrumentElement paymentInstrumentElement, boolean z14, Function1<? super Boolean, Unit> function1, C52654h c52654h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f241417e = list;
            this.f241418f = function0;
            this.f241419g = interfaceC53449i1;
            this.f241420h = list2;
            this.f241421i = paymentInstrumentElement;
            this.f241422j = z14;
            this.f241423k = function1;
            this.f241424l = c52654h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f241417e, this.f241418f, this.f241419g, this.f241420h, this.f241421i, this.f241422j, this.f241423k, this.f241424l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<PaymentInstrumentView.Component> listM187667a;
            C23268a.m68194g();
            if (this.f241416d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f241417e.clear();
            this.f241418f.invoke();
            this.f241419g.setValue(null);
            ArrayList arrayList = new ArrayList();
            List<PaymentCheckoutElement.FopModule> list = this.f241420h;
            PaymentInstrumentElement paymentInstrumentElement = this.f241421i;
            String component = paymentInstrumentElement != null ? paymentInstrumentElement.getComponent() : null;
            if (component == null) {
                component = "";
            }
            PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetailM232818h = C73804f.m232818h(list, component);
            PaymentInstrumentElement paymentInstrumentElement2 = this.f241421i;
            String viewType = paymentInstrumentElement2 != null ? paymentInstrumentElement2.getViewType() : null;
            PaymentInstrumentView paymentInstrumentViewM232820j = C73804f.m232820j(fopSpecificDetailM232818h, viewType != null ? viewType : "");
            if (paymentInstrumentViewM232820j != null && (listM187667a = paymentInstrumentViewM232820j.m187667a()) != null) {
                C52654h c52654h = this.f241424l;
                Iterator<T> it = listM187667a.iterator();
                while (it.hasNext()) {
                    AbstractC52655i abstractC52655iM165400b = C52654h.m165400b(c52654h, null, (PaymentInstrumentView.Component) it.next(), fopSpecificDetailM232818h, 1, null);
                    if (abstractC52655iM165400b != null) {
                        arrayList.add(abstractC52655iM165400b);
                    }
                }
            }
            this.f241417e.addAll(arrayList);
            if (this.f241422j) {
                this.f241423k.invoke(Boxing.m123669a(true));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleModuleContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleModuleContentKt$PaymentCollapsibleModuleContent$2$1", m123675f = "PaymentCollapsibleModuleContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: po1.i1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241425d;

        /* renamed from: e */
        public final /* synthetic */ Function1<PaymentTrackingData, Unit> f241426e;

        /* renamed from: f */
        public final /* synthetic */ List<PaymentCheckoutElement.FopModule> f241427f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super PaymentTrackingData, Unit> function1, List<PaymentCheckoutElement.FopModule> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f241426e = function1;
            this.f241427f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f241426e, this.f241427f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f241425d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f241426e.invoke(new PaymentTrackingData(EnumC27675c.f102227f, null, C41062e.m123518e(C73804f.m232812b(this.f241427f)), null, null, null, null, null, Constants.SWIPE_THRESHOLD_VELOCITY, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaymentCollapsibleModuleContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleModuleContentKt$PaymentCollapsibleModuleContent$4$1", m123675f = "PaymentCollapsibleModuleContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: po1.i1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241428d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC52655i> f241429e;

        /* renamed from: f */
        public final /* synthetic */ Function0<PaymentCompressedCtaState> f241430f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<ValidationError>, Unit> f241431g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f241432h;

        /* renamed from: i */
        public final /* synthetic */ Function0<String> f241433i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<AbstractC52655i> list, Function0<PaymentCompressedCtaState> function0, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Function0<String> function02, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f241429e = list;
            this.f241430f = function0;
            this.f241431g = function1;
            this.f241432h = interfaceC77835d;
            this.f241433i = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f241429e, this.f241430f, this.f241431g, this.f241432h, this.f241433i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f241428d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C60714i1.m189512e(this.f241429e, this.f241430f, this.f241431g, this.f241432h, this.f241433i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:362:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189509b(@org.jetbrains.annotations.NotNull final java.lang.String r44, @org.jetbrains.annotations.NotNull final java.util.List<p513pi.PaymentCheckoutElement.FopModule> r45, @org.jetbrains.annotations.NotNull final mo1.C52654h r46, androidx.compose.p019ui.Modifier r47, final boolean r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<ko1.PaymentCompressedCtaState> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<jm1.ValidationError>, kotlin.Unit> r50, final p513pi.PaymentInstrumentElement r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ko1.FopItemInputs, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r53, final boolean r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r57, final boolean r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r59, final p513pi.PaymentOptionsLogoList r60, @org.jetbrains.annotations.NotNull final md0.xx1 r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r62, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r63, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fo1.PaymentTrackingData, kotlin.Unit> r64, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r65, androidx.compose.runtime.InterfaceC3048a r66, final int r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instructions count: 1889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60714i1.m189509b(java.lang.String, java.util.List, mo1.h, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, pi.t3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, pi.q4, md0.xx1, kotlin.jvm.functions.Function0, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m189510c(String str, List list, C52654h c52654h, Modifier modifier, boolean z14, Function0 function0, Function1 function1, PaymentInstrumentElement paymentInstrumentElement, Function1 function12, Function0 function02, boolean z15, Function1 function13, Function0 function03, Function0 function04, boolean z16, Function0 function05, PaymentOptionsLogoList paymentOptionsLogoList, xx1 xx1Var, Function0 function06, List list2, Function1 function14, Function0 function07, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m189509b(str, list, c52654h, modifier, z14, function0, function1, paymentInstrumentElement, function12, function02, z15, function13, function03, function04, z16, function05, paymentOptionsLogoList, xx1Var, function06, list2, function14, function07, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m189512e(List<? extends AbstractC52655i> list, Function0<PaymentCompressedCtaState> function0, Function1<? super List<ValidationError>, Unit> function1, InterfaceC77835d interfaceC77835d, Function0<String> function02) {
        interfaceC77835d.publish(new C37293z0("payment_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, function02.invoke(), 9, null)));
        PaymentCompressedCtaState paymentCompressedCtaStateInvoke = function0.invoke();
        if (paymentCompressedCtaStateInvoke == null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll(((AbstractC52655i) it.next()).mo165394k());
            }
            function1.invoke(arrayList);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        if (C73804f.m232822l(paymentCompressedCtaStateInvoke) && (!C73804f.m232822l(paymentCompressedCtaStateInvoke) || paymentCompressedCtaStateInvoke.getIsValidated())) {
            function1.invoke(arrayList2);
            return;
        }
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.addAll(((AbstractC52655i) it4.next()).mo165394k());
        }
        function1.invoke(arrayList2);
    }
}
