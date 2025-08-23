package po1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.composable.C9042e0;
import fo1.C27678f;
import fo1.EnumC27675c;
import fo1.PaymentTrackingData;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ko1.PaymentCompressedCtaState;
import ko1.PaymentCtaData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import mo1.AbstractC52655i;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import p275h1.AbstractC31158c;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentOptionsLogoList;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qq1.C62931l;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import to1.C73804f;
import tz2.InterfaceC74590v;
import ug1.CardDetails;
import vq1.C78226i;

/* compiled from: PaymentCollapsibleCta.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aµ\u0001\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a}\u0010#\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u001f2\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0003¢\u0006\u0004\b#\u0010$\u001a;\u0010%\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u001fH\u0003¢\u0006\u0004\b%\u0010&\u001a;\u0010'\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00022\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u001fH\u0003¢\u0006\u0004\b'\u0010(\u001a3\u0010-\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b-\u0010.\u001a'\u00101\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u0002H\u0003¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Lko1/b;", "compressedCtaData", "", "Lmo1/i;", "paymentFormFields", "Lkotlin/Function0;", "", "openBottomSheet", "updateCTAState", "resetValuesForUnSavedData", "", "shouldOpenFullSheetOnCTAClick", "closeFullSheet", "shouldShowChangeFopButton", "Lpi/q4;", "logoList", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "isDynamicErrorUpdateEnabled", "filterFOPList", "getBookingIdentifier", "A", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lko1/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;ZLpi/q4;Lmd0/xx1;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lpc3/c;", "theme", "accessibilityText", "openFullSheet", "Lkotlin/Function1;", "Lfo1/g;", "trackPaymentModuleEvents", "validatePaymentFormField", "r", "(Landroidx/compose/ui/Modifier;Lko1/b;Lpc3/c;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "x", "(Landroidx/compose/ui/Modifier;Lko1/b;Lpc3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "I", "(Landroidx/compose/ui/Modifier;Lko1/b;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "Lug1/a;", "cardDetails", "errorMessage", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lug1/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lpi/t3;", "selectedOption", "L", "(Landroidx/compose/ui/Modifier;Lpi/t3;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: po1.g1 */
/* loaded from: classes18.dex */
public final class C60708g1 {

    /* compiled from: PaymentCollapsibleCta.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: po1.g1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f241370d;

        /* renamed from: e */
        public final /* synthetic */ PaymentCompressedCtaState f241371e;

        /* renamed from: f */
        public final /* synthetic */ EnumC59869c f241372f;

        /* renamed from: g */
        public final /* synthetic */ Function1<PaymentTrackingData, Unit> f241373g;

        /* renamed from: h */
        public final /* synthetic */ String f241374h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, PaymentCompressedCtaState paymentCompressedCtaState, EnumC59869c enumC59869c, Function1<? super PaymentTrackingData, Unit> function1, String str) {
            this.f241370d = z14;
            this.f241371e = paymentCompressedCtaState;
            this.f241372f = enumC59869c;
            this.f241373g = function1;
            this.f241374h = str;
        }

        /* renamed from: a */
        public final void m189507a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-91579027, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.CtaContent.<anonymous> (PaymentCollapsibleCta.kt:211)");
            }
            if (this.f241370d) {
                interfaceC3048a.mo12271u(-2070890642);
                C60708g1.m189504x(Modifier.INSTANCE, this.f241371e, this.f241372f, this.f241373g, interfaceC3048a, 6);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-2070589260);
                C60708g1.m189473I(Modifier.INSTANCE, this.f241371e, this.f241374h, this.f241373g, interfaceC3048a, 6);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m189507a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0402  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189465A(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, @org.jetbrains.annotations.NotNull final ko1.PaymentCompressedCtaState r34, final java.util.List<? extends mo1.AbstractC52655i> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, final boolean r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r40, final boolean r41, final p513pi.PaymentOptionsLogoList r42, @org.jetbrains.annotations.NotNull final md0.xx1 r43, final boolean r44, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60708g1.m189465A(androidx.compose.ui.Modifier, java.lang.String, ko1.b, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, boolean, pi.q4, md0.xx1, boolean, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m189466B(InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m189467C(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m189468D(List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC52655i) it.next()).mo165394k();
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m189469E(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m189470F(Modifier modifier, String str, PaymentCompressedCtaState paymentCompressedCtaState, List list, Function0 function0, Function0 function02, Function0 function03, boolean z14, Function0 function04, boolean z15, PaymentOptionsLogoList paymentOptionsLogoList, xx1 xx1Var, boolean z16, List list2, Function0 function05, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m189465A(modifier, str, paymentCompressedCtaState, list, function0, function02, function03, z14, function04, z15, paymentOptionsLogoList, xx1Var, z16, list2, function05, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m189471G(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, PaymentTrackingData paymentTrackingData) {
        Intrinsics.checkNotNullParameter(paymentTrackingData, "paymentTrackingData");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C27678f.f102255a.m82480a(str, paymentTrackingData, xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m189472H(InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m189473I(final Modifier modifier, final PaymentCompressedCtaState paymentCompressedCtaState, final String str, final Function1<? super PaymentTrackingData, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(163463128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentCompressedCtaState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(163463128, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.SavedCardView (PaymentCollapsibleCta.kt:300)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PaymentCtaData paymentData = paymentCompressedCtaState.getPaymentData();
            PaymentInstrumentElement paymentInstrumentElement = paymentData != null ? paymentData.getPaymentInstrumentElement() : null;
            interfaceC3048aMo12172C.mo12271u(534655410);
            if (paymentInstrumentElement != null) {
                C9042e0.m35731e(C3519q2.m15206a(Modifier.INSTANCE, "PaymentCollapsibleCtaSelectedOptionIcon"), paymentInstrumentElement.getLogo().getPaymentTypeLogo(), interfaceC3048aMo12172C, 6, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            PaymentCtaData paymentData2 = paymentCompressedCtaState.getPaymentData();
            PaymentInstrumentElement paymentInstrumentElement2 = paymentData2 != null ? paymentData2.getPaymentInstrumentElement() : null;
            interfaceC3048aMo12172C.mo12271u(534664586);
            if (paymentInstrumentElement2 != null) {
                m189476L(InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(Modifier.INSTANCE, "PaymentCollapsibleCtaSavedCardContent"), 1.0f, false, 2, null), paymentInstrumentElement2, str, interfaceC3048aMo12172C, i15 & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18522g c18522g = C18522g.f60324a;
            int i17 = C18522g.f60325b;
            AbstractC31158c abstractC31158cM48566n = c18522g.m48566n(interfaceC3048aMo12172C, i17);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "PaymentCollapsibleCtaValidationIcon");
            interfaceC3048aMo12172C.mo12271u(534686579);
            boolean z14 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: po1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60708g1.m189474J(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46501b(abstractC31158cM48566n, enumC59867a, C78226i.m245677h(modifierM15206a, "PaymentCollapsibleCtaValidationIcon", false, true, (Function0) objMo12199O, 2, null), null, EnumC59869c.f237995f, interfaceC3048aMo12172C, 24624, 8);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18470y.m46501b(c18522g.m48567o(interfaceC3048aMo12172C, i17), enumC59867a, C3519q2.m15206a(companion2, "PaymentCollapsibleCtaExpandMoreIcon"), null, null, interfaceC3048aMo12172C, 432, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: po1.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60708g1.m189475K(modifier, paymentCompressedCtaState, str, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m189474J(Function1 function1) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102236o, null, null, null, null, null, null, "collapsible", WebSocketProtocol.PAYLOAD_SHORT, null));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m189475K(Modifier modifier, PaymentCompressedCtaState paymentCompressedCtaState, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189473I(modifier, paymentCompressedCtaState, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m189476L(final Modifier modifier, final PaymentInstrumentElement paymentInstrumentElement, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1725950905);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentInstrumentElement) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1725950905, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.SavedPaymentInstrumentCardContent (PaymentCollapsibleCta.kt:402)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String text = paymentInstrumentElement.getFopText().getText();
            um0 um0Var = um0.f202305l;
            EgdsHeading egdsHeading = new EgdsHeading(text, um0Var);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PaymentCollapsibleCtaSelectedOptionText");
            interfaceC3048aMo12172C.mo12271u(-1891066067);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: po1.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60708g1.m189477M(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), egdsHeading, null, um0Var, 0, interfaceC3048aMo12172C, 3072, 20);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: po1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60708g1.m189478N(modifier, paymentInstrumentElement, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m189477M(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m189478N(Modifier modifier, PaymentInstrumentElement paymentInstrumentElement, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189476L(modifier, paymentInstrumentElement, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m189498r(final Modifier modifier, final PaymentCompressedCtaState paymentCompressedCtaState, final EnumC59869c enumC59869c, final String str, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function1<? super PaymentTrackingData, Unit> function1, final Function0<Unit> function04, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1226849634);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentCompressedCtaState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC59869c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 67108864 : 33554432;
        }
        if ((i15 & 38347923) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1226849634, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.CtaContent (PaymentCollapsibleCta.kt:174)");
            }
            interfaceC3048aMo12172C.mo12271u(-255070061);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(paymentCompressedCtaState);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = Boolean.valueOf(C73804f.m232822l(paymentCompressedCtaState));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final boolean zBooleanValue = ((Boolean) objMo12199O).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "PaymentCollapsibleCta");
            interfaceC3048aMo12172C.mo12271u(-255058910);
            int i16 = 29360128 & i15;
            boolean zMo12203Q = (i16 == 8388608) | interfaceC3048aMo12172C.mo12203Q(paymentCompressedCtaState);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: po1.d1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60708g1.m189499s(paymentCompressedCtaState, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "PaymentCollapsibleCTA", false, true, (Function0) objMo12199O2, 2, null);
            int i17 = i15;
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-91579027, true, new a(zBooleanValue, paymentCompressedCtaState, enumC59869c, function1, str), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            interfaceC3048aMo12172C.mo12271u(-255045153);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zBooleanValue) | (i16 == 8388608) | ((3670016 & i17) == 1048576) | interfaceC3048aMo12172C.mo12203Q(paymentCompressedCtaState) | ((234881024 & i17) == 67108864) | ((458752 & i17) == 131072) | ((57344 & i17) == 16384);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function05 = new Function0() { // from class: po1.e1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60708g1.m189500t(function1, zBooleanValue, function03, paymentCompressedCtaState, function04, function02, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function05);
                objMo12199O3 = function05;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(eGDSCardAttributes, modifierM245677h, (Function0) objMo12199O3, interfaceC3048a2, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: po1.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60708g1.m189501u(modifier, paymentCompressedCtaState, enumC59869c, str, function0, function02, function03, function1, function04, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m189499s(PaymentCompressedCtaState paymentCompressedCtaState, Function1 function1) {
        String errorMessage = paymentCompressedCtaState.getErrorMessage();
        if (errorMessage != null && errorMessage.length() != 0) {
            function1.invoke(new PaymentTrackingData(EnumC27675c.f102237p, null, null, null, null, null, null, "collapsible_error", WebSocketProtocol.PAYLOAD_SHORT, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m189500t(Function1 function1, boolean z14, Function0 function0, PaymentCompressedCtaState paymentCompressedCtaState, Function0 function02, Function0 function03, Function0 function04) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102235n, null, null, null, null, null, null, "collapsible", WebSocketProtocol.PAYLOAD_SHORT, null));
        if (z14) {
            function0.invoke();
            if (paymentCompressedCtaState.getErrorMessage() != null) {
                function02.invoke();
            }
            function03.invoke();
        } else {
            function04.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m189501u(Modifier modifier, PaymentCompressedCtaState paymentCompressedCtaState, EnumC59869c enumC59869c, String str, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189498r(modifier, paymentCompressedCtaState, enumC59869c, str, function0, function02, function03, function1, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m189502v(final Modifier modifier, final String str, final CardDetails cardDetails, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        Unit unit;
        Modifier.Companion companion;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-546289920);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(cardDetails) : interfaceC3048aMo12172C.mo12203Q(cardDetails) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-546289920, i16, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.GuestUserCardContent (PaymentCollapsibleCta.kt:357)");
            }
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String maskedCardNumber = cardDetails != null ? cardDetails.getMaskedCardNumber() : null;
            interfaceC3048aMo12172C.mo12271u(152758482);
            if (maskedCardNumber == null) {
                unit = null;
                str3 = "PaymentCollapsibleCtaNewCardViewLabel";
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(companion4, "PaymentCollapsibleCtaNewCardViewLabel");
                um0 um0Var = um0.f202305l;
                str3 = "PaymentCollapsibleCtaNewCardViewLabel";
                C62931l.m195906b(modifierM15206a, new EgdsHeading(maskedCardNumber, um0Var), null, um0Var, 0, interfaceC3048aMo12172C, 3078, 20);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(152757815);
            if (unit == null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(companion4, str3);
                um0 um0Var2 = um0.f202305l;
                C62931l.m195906b(modifierM15206a2, new EgdsHeading(str, um0Var2), null, um0Var2, 0, interfaceC3048aMo12172C, 3078, 20);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion4, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(152782027);
            if (cardDetails == null) {
                companion = companion4;
                C18465v0.m46468a("*", new AbstractC52073a.d(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(companion4, "PaymentCollapsibleCtaRequiredMark"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 390, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                companion = companion4;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-692344907);
            if (str2 != null) {
                interfaceC3048aMo12172C.mo12271u(-692344359);
                if (str2.length() > 0) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18465v0.m46468a(str2, new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(companion, "PaymentCollapsibleCtaErrorMessage"), 0, 0, null, interfaceC3048a2, ((i16 >> 9) & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: po1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60708g1.m189503w(modifier, str, cardDetails, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m189503w(Modifier modifier, String str, CardDetails cardDetails, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189502v(modifier, str, cardDetails, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m189504x(final Modifier modifier, PaymentCompressedCtaState paymentCompressedCtaState, final EnumC59869c enumC59869c, final Function1<? super PaymentTrackingData, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        PaymentCompressedCtaState paymentCompressedCtaState2;
        Unit unit;
        C18518c c18518c;
        int i16;
        int i17;
        CardDetails cardDetails;
        Modifier.Companion companion;
        CardDetails paymentCardDetails;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-961953489);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            paymentCompressedCtaState2 = paymentCompressedCtaState;
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentCompressedCtaState2) ? 32 : 16;
        } else {
            paymentCompressedCtaState2 = paymentCompressedCtaState;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC59869c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-961953489, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.NewCardView (PaymentCollapsibleCta.kt:237)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM7573h, 0.0f, c18518c2.m48128C5(interfaceC3048aMo12172C, i18), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PaymentCtaData paymentData = paymentCompressedCtaState2.getPaymentData();
            String logo = (paymentData == null || (paymentCardDetails = paymentData.getPaymentCardDetails()) == null) ? null : paymentCardDetails.getLogo();
            interfaceC3048aMo12172C.mo12271u(1712365612);
            if (logo == null) {
                unit = null;
            } else {
                C9042e0.m35731e(C3519q2.m15206a(Modifier.INSTANCE, "PaymentCollapsibleCtaLeftIcon"), C73804f.m232816f(logo), interfaceC3048aMo12172C, 6, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1712364023);
            if (unit == null) {
                c18518c = c18518c2;
                i17 = 0;
                i16 = i18;
                cardDetails = null;
                C18470y.m46501b(C18522g.f60324a.m48555c(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237978i, C3519q2.m15206a(Modifier.INSTANCE, "PaymentCollapsibleCtaLeftIcon"), null, null, interfaceC3048aMo12172C, 432, 24);
            } else {
                c18518c = c18518c2;
                i16 = i18;
                i17 = 0;
                cardDetails = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, i17);
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(companion3, "PaymentCollapsibleCtaNewCardContent"), 1.0f, false, 2, null);
            String strM223057b = C71330i.m223057b(C9031R.string.payment_collapsible_module_new_payment_method_text, interfaceC3048aMo12172C, i17);
            PaymentCtaData paymentData2 = paymentCompressedCtaState2.getPaymentData();
            m189502v(modifierM7538e, strM223057b, paymentData2 != null ? paymentData2.getPaymentCardDetails() : cardDetails, paymentCompressedCtaState2.getErrorMessage(), interfaceC3048aMo12172C, CardDetails.f306266c << 6);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Integer validationResultIcon = paymentCompressedCtaState2.getValidationResultIcon();
            interfaceC3048aMo12172C.mo12271u(1712394435);
            if (validationResultIcon == null) {
                companion = companion3;
            } else {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(validationResultIcon.intValue(), interfaceC3048aMo12172C, i17);
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "PaymentCollapsibleCtaValidationIcon");
                interfaceC3048aMo12172C.mo12271u(1085215719);
                int i19 = (i15 & 7168) == 2048 ? 1 : i17;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (i19 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: po1.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C60708g1.m189505y(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i24 = ((i15 << 6) & 57344) | 48;
                companion = companion3;
                C18470y.m46501b(abstractC31158cM223049c, enumC59867a, C78226i.m245677h(modifierM15206a, "PaymentCollapsibleCtaValidationIcon", false, true, (Function0) objMo12199O, 2, null), null, enumC59869c, interfaceC3048aMo12172C, i24, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, i17);
            C18470y.m46501b(C18522g.f60324a.m48567o(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237977h, C3519q2.m15206a(companion, "PaymentCollapsibleCtaExpandMoreIcon"), null, null, interfaceC3048aMo12172C, 432, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final PaymentCompressedCtaState paymentCompressedCtaState3 = paymentCompressedCtaState2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: po1.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60708g1.m189506z(modifier, paymentCompressedCtaState3, enumC59869c, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m189505y(Function1 function1) {
        function1.invoke(new PaymentTrackingData(EnumC27675c.f102236o, null, null, null, null, null, null, "collapsible", WebSocketProtocol.PAYLOAD_SHORT, null));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m189506z(Modifier modifier, PaymentCompressedCtaState paymentCompressedCtaState, EnumC59869c enumC59869c, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m189504x(modifier, paymentCompressedCtaState, enumC59869c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
