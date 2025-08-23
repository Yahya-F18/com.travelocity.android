package lo1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
import com.p063eg.shareduicomponents.checkout.common.composable.C9042e0;
import du3.C23268a;
import java.util.List;
import jm1.C37206a1;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationSignalPayload;
import ko1.FopItemInputs;
import ko1.PaymentCompressedCtaState;
import ko1.PaymentCtaData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lo1.C44481z;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p513pi.PaymentFOPSelector;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentOptionsLogoList;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import to1.C73804f;
import ug1.CardDetails;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: PaymentFOPSelectorDropdown.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\u001aß\u0001\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\b\u0002\u0010\u0014\u001a\u00020\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\b\u0002\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010#\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0003¢\u0006\u0004\b#\u0010$¨\u0006&²\u0006\f\u0010%\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "checkoutSessionId", "Lpi/y2;", "data", "Lko1/b;", "compressedCtaState", "Lpi/t3;", "selectedFOPOption", "", "isCollapsibleModule", "Lkotlin/Function1;", "Lko1/a;", "", "updateSelectedFOPOption", "", "Lmo1/i;", "paymentFormFields", "Lkotlin/Function0;", "updateCtaState", "resetValuesForUnSavedData", "shouldOpenFullSheetOnFOPUpdateSuccess", "closeFullSheet", "shouldShowChangeFopButton", "Lpi/q4;", "logoList", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "isDynamicErrorUpdateEnabled", "", "filterFOPList", "getBookingIdentifier", "m", "(Ljava/lang/String;Lpi/y2;Lko1/b;Lpi/t3;ZLkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;ZLpi/q4;Lmd0/xx1;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "selectedOption", "onClick", "j", "(Lpi/y2;Lpi/t3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isLargeScreenSize", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lo1.z */
/* loaded from: classes18.dex */
public final class C44481z {

    /* compiled from: PaymentFOPSelectorDropdown.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lo1.z$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentFOPSelector f178558d;

        /* renamed from: e */
        public final /* synthetic */ PaymentInstrumentElement f178559e;

        /* renamed from: f */
        public final /* synthetic */ String f178560f;

        public a(PaymentFOPSelector paymentFOPSelector, PaymentInstrumentElement paymentInstrumentElement, String str) {
            this.f178558d = paymentFOPSelector;
            this.f178559e = paymentInstrumentElement;
            this.f178560f = str;
        }

        /* renamed from: h */
        public static final Unit m139971h(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m139972g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(348754386, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorCard.<anonymous> (PaymentFOPSelectorDropdown.kt:256)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7573h(companion, 0.0f, 1, null), it);
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            PaymentFOPSelector paymentFOPSelector = this.f178558d;
            PaymentInstrumentElement paymentInstrumentElement = this.f178559e;
            final String str = this.f178560f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(paymentFOPSelector.getLabel(), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(companion, "PaymentFOPSelectorCardLabel"), 0, 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C9042e0.m35731e(C3519q2.m15206a(companion, "PaymentFOPSelectorCardSelectedOptionIcon"), paymentInstrumentElement.getLogo().getPaymentTypeLogo(), interfaceC3048a, 6, 0);
            String text = paymentInstrumentElement.getFopText().getText();
            Modifier modifierM15206a = C3519q2.m15206a(companion, "PaymentFOPSelectorCardSelectedOptionText");
            interfaceC3048a.mo12271u(-1892148560);
            boolean zMo12268t = interfaceC3048a.mo12268t(str);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lo1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44481z.a.m139971h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            C18470y.m46501b(C18522g.f60324a.m48576x(interfaceC3048a, C18522g.f60325b), EnumC59867a.f237977h, C3519q2.m15206a(companion, "PaymentFOPSelectorCardExpandMoreIcon"), null, null, interfaceC3048a, 432, 24);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m139972g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PaymentFOPSelectorDropdown.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lo1.z$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentFOPSelector f178561d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f178562e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f178563f;

        /* renamed from: g */
        public final /* synthetic */ PaymentInstrumentElement f178564g;

        /* renamed from: h */
        public final /* synthetic */ boolean f178565h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC77835d f178566i;

        /* renamed from: j */
        public final /* synthetic */ Function0<String> f178567j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f178568k;

        /* renamed from: l */
        public final /* synthetic */ Function1<FopItemInputs, Unit> f178569l;

        /* renamed from: m */
        public final /* synthetic */ PaymentCompressedCtaState f178570m;

        /* renamed from: n */
        public final /* synthetic */ List<String> f178571n;

        /* compiled from: PaymentFOPSelectorDropdown.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: lo1.z$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PaymentInstrumentElement f178572d;

            /* renamed from: e */
            public final /* synthetic */ PaymentFOPSelector f178573e;

            /* renamed from: f */
            public final /* synthetic */ boolean f178574f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC77835d f178575g;

            /* renamed from: h */
            public final /* synthetic */ Function0<String> f178576h;

            /* renamed from: i */
            public final /* synthetic */ C2738f2 f178577i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC84103o0 f178578j;

            /* renamed from: k */
            public final /* synthetic */ Function0<Unit> f178579k;

            /* renamed from: l */
            public final /* synthetic */ Function1<FopItemInputs, Unit> f178580l;

            /* renamed from: m */
            public final /* synthetic */ PaymentCompressedCtaState f178581m;

            /* renamed from: n */
            public final /* synthetic */ List<String> f178582n;

            /* compiled from: PaymentFOPSelectorDropdown.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorDropdownKt$PaymentFOPSelectorDropdown$7$2$1$1$1", m123675f = "PaymentFOPSelectorDropdown.kt", m123676l = {192}, m123677m = "invokeSuspend")
            /* renamed from: lo1.z$b$a$a, reason: collision with other inner class name */
            public static final class C89941a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f178583d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f178584e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89941a(C2738f2 c2738f2, Continuation<? super C89941a> continuation) {
                    super(2, continuation);
                    this.f178584e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89941a(this.f178584e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f178583d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f178584e;
                        this.f178583d = 1;
                        if (c2738f2.m10810j(this) == objM68194g) {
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
                    return ((C89941a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(PaymentInstrumentElement paymentInstrumentElement, PaymentFOPSelector paymentFOPSelector, boolean z14, InterfaceC77835d interfaceC77835d, Function0<String> function0, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function02, Function1<? super FopItemInputs, Unit> function1, PaymentCompressedCtaState paymentCompressedCtaState, List<String> list) {
                this.f178572d = paymentInstrumentElement;
                this.f178573e = paymentFOPSelector;
                this.f178574f = z14;
                this.f178575g = interfaceC77835d;
                this.f178576h = function0;
                this.f178577i = c2738f2;
                this.f178578j = interfaceC84103o0;
                this.f178579k = function02;
                this.f178580l = function1;
                this.f178581m = paymentCompressedCtaState;
                this.f178582n = list;
            }

            /* renamed from: h */
            public static final Unit m139977h(PaymentInstrumentElement paymentInstrumentElement, boolean z14, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, Function0 function0, Function1 function1, InterfaceC77835d interfaceC77835d, Function0 function02, PaymentInstrumentElement paymentInstrumentElement2) {
                Intrinsics.checkNotNullParameter(paymentInstrumentElement2, "paymentInstrumentElement");
                if (!Intrinsics.m123810e(paymentInstrumentElement2.getElementId(), paymentInstrumentElement.getElementId()) || (Intrinsics.m123810e(paymentInstrumentElement2.getViewType(), "newCardView") && z14)) {
                    C44481z.m139968v(interfaceC77835d, function02);
                    if (Intrinsics.m123810e(paymentInstrumentElement2.getViewType(), "newCardView")) {
                        if (c2738f2.m10812l()) {
                            C84086k.m264625d(interfaceC84103o0, null, null, new C89941a(c2738f2, null), 3, null);
                        }
                        function0.invoke();
                    } else {
                        C9033a.m35720a(interfaceC84103o0, c2738f2);
                    }
                    function1.invoke(new FopItemInputs(paymentInstrumentElement2, paymentInstrumentElement));
                } else {
                    C9033a.m35720a(interfaceC84103o0, c2738f2);
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m139978g(InterfaceC3048a interfaceC3048a, int i14) {
                PaymentCtaData paymentData;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(616982452, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorDropdown.<anonymous>.<anonymous> (PaymentFOPSelectorDropdown.kt:179)");
                }
                PaymentInstrumentElement paymentInstrumentElement = this.f178572d;
                List<PaymentFOPSelector.SelectOption> listM188130c = this.f178573e.m188130c();
                interfaceC3048a.mo12271u(42444551);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f178572d) | interfaceC3048a.mo12274v(this.f178574f) | interfaceC3048a.mo12203Q(this.f178575g) | interfaceC3048a.mo12268t(this.f178576h) | interfaceC3048a.mo12203Q(this.f178577i) | interfaceC3048a.mo12203Q(this.f178578j) | interfaceC3048a.mo12268t(this.f178579k) | interfaceC3048a.mo12268t(this.f178580l);
                final PaymentInstrumentElement paymentInstrumentElement2 = this.f178572d;
                final boolean z14 = this.f178574f;
                final C2738f2 c2738f2 = this.f178577i;
                final InterfaceC84103o0 interfaceC84103o0 = this.f178578j;
                final Function0<Unit> function0 = this.f178579k;
                final Function1<FopItemInputs, Unit> function1 = this.f178580l;
                final InterfaceC77835d interfaceC77835d = this.f178575g;
                final Function0<String> function02 = this.f178576h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function12 = new Function1() { // from class: lo1.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C44481z.b.a.m139977h(paymentInstrumentElement2, z14, c2738f2, interfaceC84103o0, function0, function1, interfaceC77835d, function02, (PaymentInstrumentElement) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(function12);
                    objMo12199O = function12;
                }
                Function1 function13 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                PaymentCompressedCtaState paymentCompressedCtaState = this.f178581m;
                C44468n.m139929g(paymentInstrumentElement, listM188130c, function13, (paymentCompressedCtaState == null || (paymentData = paymentCompressedCtaState.getPaymentData()) == null) ? null : paymentData.getPaymentCardDetails(), this.f178582n, interfaceC3048a, CardDetails.f306266c << 9, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m139978g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(PaymentFOPSelector paymentFOPSelector, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, PaymentInstrumentElement paymentInstrumentElement, boolean z14, InterfaceC77835d interfaceC77835d, Function0<String> function0, Function0<Unit> function02, Function1<? super FopItemInputs, Unit> function1, PaymentCompressedCtaState paymentCompressedCtaState, List<String> list) {
            this.f178561d = paymentFOPSelector;
            this.f178562e = interfaceC84103o0;
            this.f178563f = c2738f2;
            this.f178564g = paymentInstrumentElement;
            this.f178565h = z14;
            this.f178566i = interfaceC77835d;
            this.f178567j = function0;
            this.f178568k = function02;
            this.f178569l = function1;
            this.f178570m = paymentCompressedCtaState;
            this.f178571n = list;
        }

        /* renamed from: h */
        public static final Unit m139974h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            C9033a.m35720a(interfaceC84103o0, c2738f2);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m139975g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-38932615, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorDropdown.<anonymous> (PaymentFOPSelectorDropdown.kt:168)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PaymentFOPSelectorBottomSheet");
            String bottomPopoverTitle = this.f178561d.getBottomPopoverTitle();
            interfaceC3048a.mo12271u(-1601365851);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f178562e) | interfaceC3048a.mo12203Q(this.f178563f);
            final InterfaceC84103o0 interfaceC84103o0 = this.f178562e;
            final C2738f2 c2738f2 = this.f178563f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lo1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44481z.b.m139974h(interfaceC84103o0, c2738f2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87004d.m273024e(new AbstractC7990d.e(bottomPopoverTitle, (Function0) objMo12199O, null, null, null, null, false, C76975c.m241308e(616982452, true, new a(this.f178564g, this.f178561d, this.f178565h, this.f178566i, this.f178567j, this.f178563f, this.f178562e, this.f178568k, this.f178569l, this.f178570m, this.f178571n), interfaceC3048a, 54), 124, null), modifierM15206a, this.f178563f, true, false, false, null, interfaceC3048a, 224304 | AbstractC7990d.e.f41035o | (C2738f2.f14586e << 6), 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m139975g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m139956j(final PaymentFOPSelector paymentFOPSelector, final PaymentInstrumentElement paymentInstrumentElement, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1172707156);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(paymentFOPSelector) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentInstrumentElement) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1172707156, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentFOPSelectorCard (PaymentFOPSelectorDropdown.kt:243)");
            }
            String strM223057b = C71330i.m223057b(C9031R.string.payment_fop_list_item, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1478432682);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(paymentInstrumentElement);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C73804f.m232815e(paymentInstrumentElement, strM223057b);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            String str = (String) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "PaymentFOPSelectorCard"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1478440955);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: lo1.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44481z.m139957k(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, modifierM7573h, (Function0) objMo12199O2, null, null, false, false, false, null, null, C76975c.m241308e(348754386, true, new a(paymentFOPSelector, paymentInstrumentElement, str), interfaceC3048aMo12172C, 54), interfaceC3048a2, 54, 6, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lo1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44481z.m139958l(paymentFOPSelector, paymentInstrumentElement, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m139957k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m139958l(PaymentFOPSelector paymentFOPSelector, PaymentInstrumentElement paymentInstrumentElement, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m139956j(paymentFOPSelector, paymentInstrumentElement, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0157  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139959m(@org.jetbrains.annotations.NotNull final java.lang.String r43, @org.jetbrains.annotations.NotNull final p513pi.PaymentFOPSelector r44, ko1.PaymentCompressedCtaState r45, @org.jetbrains.annotations.NotNull final p513pi.PaymentInstrumentElement r46, boolean r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ko1.FopItemInputs, kotlin.Unit> r48, java.util.List<mo1.AbstractC52655i> r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, boolean r52, kotlin.jvm.functions.Function0<kotlin.Unit> r53, boolean r54, p513pi.PaymentOptionsLogoList r55, @org.jetbrains.annotations.NotNull final md0.xx1 r56, final boolean r57, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r59, androidx.compose.runtime.InterfaceC3048a r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instructions count: 1457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lo1.C44481z.m139959m(java.lang.String, pi.y2, ko1.b, pi.t3, boolean, kotlin.jvm.functions.Function1, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, boolean, pi.q4, md0.xx1, boolean, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m139960n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m139961o(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m139962p(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m139963q(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m139964r(String str, PaymentFOPSelector paymentFOPSelector, PaymentCompressedCtaState paymentCompressedCtaState, PaymentInstrumentElement paymentInstrumentElement, boolean z14, Function1 function1, List list, Function0 function0, Function0 function02, boolean z15, Function0 function03, boolean z16, PaymentOptionsLogoList paymentOptionsLogoList, xx1 xx1Var, boolean z17, List list2, Function0 function04, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m139959m(str, paymentFOPSelector, paymentCompressedCtaState, paymentInstrumentElement, z14, function1, list, function0, function02, z15, function03, z16, paymentOptionsLogoList, xx1Var, z17, list2, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m139965s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m139966t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m139967u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m139968v(InterfaceC77835d interfaceC77835d, Function0<String> function0) {
        interfaceC77835d.publish(new C37206a1("payment", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 0, function0.invoke(), 1, null)));
    }
}
