package zg2;

import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import du3.C23268a;
import java.util.List;
import java.util.ListIterator;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import mf2.C52184u;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p307i2.C33519j;
import p497oy.LodgingEnrichedMessage;
import p497oy.RatePlanMessages;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sy.EtpDialog;
import sy.FreeCancellation;
import sy.LodgingForm;
import sy.LodgingPolicyDialog;
import sy.RatePlan;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import zg2.C87240b0;

/* compiled from: PropertyPriceSummaryBottomSheet.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aB\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00040\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ln0/d3;", "Lzg2/r;", "state", "Lkotlin/Function0;", "", "onDismissSheet", "priceSummaryComponent", "h", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lsy/qt;", "ratePlan", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onBookNowClick", "j", "(Landroidx/compose/ui/Modifier;Lsy/qt;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsy/s7;", "cancellationPolicyData", "e", "(Lsy/s7;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.b0 */
/* loaded from: classes19.dex */
public final class C87240b0 {

    /* compiled from: PropertyPriceSummaryBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.b0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPolicyDialog f361161d;

        public a(LodgingPolicyDialog lodgingPolicyDialog) {
            this.f361161d = lodgingPolicyDialog;
        }

        /* renamed from: a */
        public final void m274063a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(161495634, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.CancellationMessagingWithDialog.<anonymous>.<anonymous>.<anonymous> (PropertyPriceSummaryBottomSheet.kt:196)");
            }
            C52184u.m164180x(null, this.f361161d.getPolicyContent().getLodgingDetailedTimeline(), null, interfaceC3048a, 0, 5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274063a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyPriceSummaryBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummaryBottomSheetKt$PriceSummaryBottomSheet$1$1", m123675f = "PropertyPriceSummaryBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zg2.b0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361162d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<PriceSummaryBottomSheetState> f361163e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f361164f;

        /* renamed from: g */
        public final /* synthetic */ C20520z f361165g;

        /* renamed from: h */
        public final /* synthetic */ String f361166h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f361167i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f361168j;

        /* compiled from: PropertyPriceSummaryBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zg2.b0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f361169d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f361170e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f361169d = function0;
                this.f361170e = function2;
            }

            /* renamed from: a */
            public final void m274064a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(692587026, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PriceSummaryBottomSheet.<anonymous>.<anonymous>.<anonymous> (PropertyPriceSummaryBottomSheet.kt:81)");
                }
                C21020d.m61607a(false, this.f361169d, interfaceC3048a, 0, 1);
                this.f361170e.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m274064a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<PriceSummaryBottomSheetState> interfaceC53426d3, InterfaceC74590v interfaceC74590v, C20520z c20520z, String str, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f361163e = interfaceC53426d3;
            this.f361164f = interfaceC74590v;
            this.f361165g = c20520z;
            this.f361166h = str;
            this.f361167i = function0;
            this.f361168j = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f361163e, this.f361164f, this.f361165g, this.f361166h, this.f361167i, this.f361168j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361162d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f361163e.getValue().getOpenSheet()) {
                InterfaceC74590v.a.m234672f(this.f361164f, "booking_summary.presented", null, "Impression", null, 10, null);
                C20520z c20520z = this.f361165g;
                String str = this.f361166h;
                Function0<Unit> function0 = this.f361167i;
                c20520z.m59848h(new FullScreenDialogData(str, null, null, null, null, function0, C76975c.m241306c(692587026, true, new a(function0, this.f361168j)), 0, null, 414, null));
            } else {
                this.f361165g.m59847g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyPriceSummaryBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zg2.b0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f361171d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f361172e;

        /* renamed from: f */
        public final /* synthetic */ Function1<RatePlan, Unit> f361173f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(RatePlan ratePlan, InterfaceC74590v interfaceC74590v, Function1<? super RatePlan, Unit> function1) {
            this.f361171d = ratePlan;
            this.f361172e = interfaceC74590v;
            this.f361173f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m274068k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m274069m(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m274070n(InterfaceC74590v interfaceC74590v, Function1 function1, RatePlan ratePlan) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "purchase_button.selected", null, null, C41076s.m123584f(TuplesKt.m122991a("event.action_location", "Price Block")), 6, null);
            function1.invoke(ratePlan);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m274071i(InterfaceC3048a interfaceC3048a, int i14) {
            FreeCancellation.HighlightedMessage highlightedMessage;
            RatePlanMessages ratePlanMessages;
            FreeCancellation.HighlightedMessage highlightedMessagePrevious;
            String text;
            LodgingForm.Submit submit;
            LodgingEnrichedMessage lodgingEnrichedMessage;
            EtpDialog.Trigger trigger;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2022000283, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.SummaryPriceStickyFooter.<anonymous> (PropertyPriceSummaryBottomSheet.kt:110)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a2.mo12271u(-2042060150);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: zg2.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87240b0.c.m274068k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            LodgingPolicyDialog lodgingPolicyDialog = null;
            Modifier modifierM7573h = C2043r1.m7573h(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7573h, c18518c.m48144E5(interfaceC3048a2, i15), c18518c.m48128C5(interfaceC3048a2, i15));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
            final RatePlan ratePlan = this.f361171d;
            final InterfaceC74590v interfaceC74590v = this.f361172e;
            final Function1<RatePlan, Unit> function1 = this.f361173f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7420a, bVarM12804g, interfaceC3048a2, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7349l);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            RatePlan.ReserveCallToAction reserveCallToAction = ratePlan.getReserveCallToAction();
            interfaceC3048a2.mo12271u(-22298615);
            if (reserveCallToAction != null) {
                EtpDialog etpDialog = reserveCallToAction.getEtpDialog();
                if (etpDialog == null || (trigger = etpDialog.getTrigger()) == null || (text = trigger.getValue()) == null) {
                    LodgingForm lodgingForm = reserveCallToAction.getLodgingForm();
                    text = (lodgingForm == null || (submit = lodgingForm.getSubmit()) == null) ? null : submit.getText();
                }
                RatePlan.PaymentReassuranceMessage1 paymentReassuranceMessage = ratePlan.getPaymentReassuranceMessage();
                String value = (paymentReassuranceMessage == null || (lodgingEnrichedMessage = paymentReassuranceMessage.getLodgingEnrichedMessage()) == null) ? null : lodgingEnrichedMessage.getValue();
                if (value == null) {
                    value = "";
                }
                final String str = text + ". " + value;
                Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048a2.mo12271u(1976737288);
                boolean zMo12268t = interfaceC3048a2.mo12268t(str);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: zg2.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C87240b0.c.m274069m(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241495c(modifierM7573h2, (Function1) objMo12199O2), "StickyFooterCTA");
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, text, false, false, false, null, 122, null);
                interfaceC3048a2.mo12271u(1976753817);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12203Q(ratePlan);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: zg2.e0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87240b0.c.m274070n(interfaceC74590v, function1, ratePlan);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM15206a, null, interfaceC3048a2, 0, 8);
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48183J4(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            RatePlan.PaymentReassuranceMessage1 paymentReassuranceMessage2 = ratePlan.getPaymentReassuranceMessage();
            LodgingEnrichedMessage lodgingEnrichedMessage2 = paymentReassuranceMessage2 != null ? paymentReassuranceMessage2.getLodgingEnrichedMessage() : null;
            interfaceC3048a2.mo12271u(-22250377);
            if (lodgingEnrichedMessage2 != null) {
                C18465v0.m46468a(lodgingEnrichedMessage2.getValue(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48143E4(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            List<FreeCancellation.HighlightedMessage> listM219780a = ratePlan.getFreeCancellation().m219780a();
            if (listM219780a != null) {
                ListIterator<FreeCancellation.HighlightedMessage> listIterator = listM219780a.listIterator(listM219780a.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        highlightedMessagePrevious = null;
                        break;
                    } else {
                        highlightedMessagePrevious = listIterator.previous();
                        if (Intrinsics.m123810e(highlightedMessagePrevious.get__typename(), "LodgingPolicyDialog")) {
                            break;
                        }
                    }
                }
                highlightedMessage = highlightedMessagePrevious;
            } else {
                highlightedMessage = null;
            }
            if (highlightedMessage != null && (ratePlanMessages = highlightedMessage.getRatePlanMessages()) != null) {
                lodgingPolicyDialog = ratePlanMessages.getLodgingPolicyDialog();
            }
            interfaceC3048a2.mo12271u(-22234084);
            if (lodgingPolicyDialog != null) {
                C87240b0.m274055e(lodgingPolicyDialog, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274071i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0114  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274055e(final sy.LodgingPolicyDialog r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87240b0.m274055e(sy.s7, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: f */
    public static final Unit m274056f(C20520z c20520z, LodgingPolicyDialog lodgingPolicyDialog) {
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(161495634, true, new a(lodgingPolicyDialog)), 0, null, 447, null));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m274057g(LodgingPolicyDialog lodgingPolicyDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274055e(lodgingPolicyDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m274058h(@NotNull final InterfaceC53426d3<PriceSummaryBottomSheetState> state, @NotNull final Function0<Unit> onDismissSheet, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> priceSummaryComponent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDismissSheet, "onDismissSheet");
        Intrinsics.checkNotNullParameter(priceSummaryComponent, "priceSummaryComponent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(264628444);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissSheet) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryComponent) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(264628444, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PriceSummaryBottomSheet (PropertyPriceSummaryBottomSheet.kt:64)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1662053427);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C20520z();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C20520z c20520z = (C20520z) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            String strM223057b = C71330i.m223057b(C9324R.string.price_block_toolbar_title, interfaceC3048aMo12172C, 0);
            Boolean boolValueOf = Boolean.valueOf(state.getValue().getOpenSheet());
            interfaceC3048aMo12172C.mo12271u(1662059605);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12268t(strM223057b) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Object bVar = new b(state, tracking, c20520z, strM223057b, onDismissSheet, priceSummaryComponent, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O2 = bVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87240b0.m274059i(state, onDismissSheet, priceSummaryComponent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m274059i(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274058h(interfaceC53426d3, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m274060j(@NotNull final Modifier modifier, @NotNull final RatePlan ratePlan, @NotNull final Function1<? super RatePlan, Unit> onBookNowClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        Intrinsics.checkNotNullParameter(onBookNowClick, "onBookNowClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-340379049);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBookNowClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-340379049, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.SummaryPriceStickyFooter (PropertyPriceSummaryBottomSheet.kt:99)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "StickyFooter");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2774l3.m10993a(modifierM15206a, C2329e.m8720d(c18518c.m48143E4(interfaceC3048aMo12172C, i16)), 0L, 0L, C1962k.m7183a(c18518c.m48396k4(interfaceC3048aMo12172C, i16), C18516a.f60310a.m47024L3(interfaceC3048aMo12172C, C18516a.f60311b)), c18518c.m48183J4(interfaceC3048aMo12172C, i16), C76975c.m241308e(2022000283, true, new c(ratePlan, tracking, onBookNowClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87240b0.m274061k(modifier, ratePlan, onBookNowClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m274061k(Modifier modifier, RatePlan ratePlan, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274060j(modifier, ratePlan, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
