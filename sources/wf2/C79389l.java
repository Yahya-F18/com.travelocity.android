package wf2;

import ag2.C0819b;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg2.C43974a;
import md0.v13;
import md0.y13;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p497oy.AdditionalFeesSection;
import p497oy.LodgingEnrichedMessage;
import p497oy.PropertyInfoContent;
import p497oy.PropertyInfoContentHeader;
import p520px.LodgingInstallmentPlan;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qq1.C62928j;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sy.EtpDialog;
import sy.LodgingForm;
import sy.Offer;
import sy.PropertyPaymentPolicyDescriptions;
import sy.PropertyUnitCategorization;
import sy.RatePlan;
import vp1.C78193g;
import wf2.C79389l;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ETPFullSheetDesign.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001ag\u0010\u0018\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001ag\u0010\u001a\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u0019\u001a'\u0010\u001c\u001a\u00020\u0002*\u00020\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010#\u001a\u0004\u0018\u00010\u0010*\u00020 2\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u000bH\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lwf2/a0;", "etpViewModel", "", "l", "(Lwf2/a0;Landroidx/compose/runtime/a;I)V", "", "cancellationText", "p", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "payHeader", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", "Loy/yb;", "propertyInfoContents", "Lcom/eg/shareduicomponents/pricesummary/c;", "priceSummary", "Lsy/ca;", "offer", "Lsy/qt$n;", "paymentReassuranceMessage", "Lkotlin/Function0;", "onclick", "Lpx/a;", "lodgingInstallmentPlans", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/eg/shareduicomponents/pricesummary/c;Lsy/ca;Lsy/qt$n;Lkotlin/jvm/functions/Function0;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "w", "Landroidx/compose/foundation/layout/q;", "y", "(Landroidx/compose/foundation/layout/q;Lsy/ca;Lcom/eg/shareduicomponents/pricesummary/c;Landroidx/compose/runtime/a;I)V", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lsy/qt;", "Lmd0/v13;", "acceptedModels", "D", "(Lsy/qt;Ljava/util/List;)Lsy/ca;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wf2.l */
/* loaded from: classes19.dex */
public final class C79389l {

    /* compiled from: ETPFullSheetDesign.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wf2.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f327324d;

        /* renamed from: e */
        public final /* synthetic */ String f327325e;

        /* renamed from: f */
        public final /* synthetic */ List<PropertyInfoContent> f327326f;

        /* renamed from: g */
        public final /* synthetic */ PriceSummaryData f327327g;

        /* renamed from: h */
        public final /* synthetic */ Offer f327328h;

        /* renamed from: i */
        public final /* synthetic */ RatePlan.PaymentReassuranceMessage f327329i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f327330j;

        /* renamed from: k */
        public final /* synthetic */ List<LodgingInstallmentPlan> f327331k;

        public a(String str, String str2, List<PropertyInfoContent> list, PriceSummaryData priceSummaryData, Offer offer, RatePlan.PaymentReassuranceMessage paymentReassuranceMessage, Function0<Unit> function0, List<LodgingInstallmentPlan> list2) {
            this.f327324d = str;
            this.f327325e = str2;
            this.f327326f = list;
            this.f327327g = priceSummaryData;
            this.f327328h = offer;
            this.f327329i = paymentReassuranceMessage;
            this.f327330j = function0;
            this.f327331k = list2;
        }

        /* renamed from: a */
        public final void m250260a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-678025465, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PayOptionCard.<anonymous> (ETPFullSheetDesign.kt:246)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null);
            String str = this.f327324d;
            String str2 = this.f327325e;
            List<PropertyInfoContent> list = this.f327326f;
            PriceSummaryData priceSummaryData = this.f327327g;
            Offer offer = this.f327328h;
            RatePlan.PaymentReassuranceMessage paymentReassuranceMessage = this.f327329i;
            Function0<Unit> function0 = this.f327330j;
            List<LodgingInstallmentPlan> list2 = this.f327331k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C79389l.m250256w(str, str2, list, priceSummaryData, offer, paymentReassuranceMessage, function0, list2, interfaceC3048a, PriceSummaryData.f45741v << 9);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m250260a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ETPFullSheetDesign.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wf2.l$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AdditionalFeesSection> f327332d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f327333e;

        public b(List<AdditionalFeesSection> list, C20475j c20475j) {
            this.f327332d = list;
            this.f327333e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m250262h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m250263g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-786920395, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PriceSummarySection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ETPFullSheetDesign.kt:352)");
            }
            List<AdditionalFeesSection> list = this.f327332d;
            interfaceC3048a.mo12271u(78730502);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f327333e);
            final C20475j c20475j = this.f327333e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wf2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79389l.b.m250262h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78193g.m245594i(list, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m250263g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m250230A(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m250231B(InterfaceC2039q interfaceC2039q, Offer offer, PriceSummaryData priceSummaryData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250258y(interfaceC2039q, offer, priceSummaryData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Offer m250233D(RatePlan ratePlan, List<? extends v13> list) {
        Object next;
        Iterator<T> it = ratePlan.m221648q().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Offer offer = ((RatePlan.PriceDetail) next).getOffer();
            Offer.Availability availability = offer.getAvailability();
            if (availability != null && availability.getAvailable() && list.contains(offer.getPaymentModel())) {
                break;
            }
        }
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) next;
        if (priceDetail != null) {
            return priceDetail.getOffer();
        }
        return null;
    }

    /* renamed from: l */
    public static final void m250245l(@NotNull final C79378a0 etpViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        Object next;
        String str;
        RatePlan.PaymentReassuranceMessage paymentReassuranceMessage;
        Object next2;
        String str2;
        RatePlan.PaymentReassuranceMessage paymentReassuranceMessage2;
        Offer offer;
        Offer offer2;
        InterfaceC3048a interfaceC3048a2;
        int i15;
        EtpDialog etpDialog;
        EtpDialog.Content content;
        List<EtpDialog.Message> listM222438a;
        InterfaceC3048a interfaceC3048a3;
        RatePlan.Title title;
        Offer.OfferBookButton offerBookButton;
        LodgingForm lodgingForm;
        LodgingForm.Submit submit;
        Offer.OfferBookButton offerBookButton2;
        LodgingForm lodgingForm2;
        LodgingForm.Submit submit2;
        Intrinsics.checkNotNullParameter(etpViewModel, "etpViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(270842477);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(etpViewModel) ? 4 : 2) | i14 : i14;
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(270842477, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.ETPFullSheetDesign (ETPFullSheetDesign.kt:60)");
            }
            RatePlan ratePlan = etpViewModel.getRatePlan();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            PropertyInfoContent propertyInfoContent = null;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(modifierM6667f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17)), "etpFullSheet");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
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
            List<RatePlan.PaymentPolicy> listM221646o = ratePlan.m221646o();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : listM221646o) {
                RatePlan.PaymentPolicy paymentPolicy = (RatePlan.PaymentPolicy) obj;
                List<RatePlan.PriceDetail> listM221648q = ratePlan.m221648q();
                if (!(listM221648q instanceof Collection) || !listM221648q.isEmpty()) {
                    Iterator<T> it = listM221648q.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        v13 paymentModel = ((RatePlan.PriceDetail) it.next()).getOffer().getPaymentModel();
                        if (Intrinsics.m123810e(paymentModel != null ? paymentModel.name() : null, paymentPolicy.getPaymentType().name())) {
                            arrayList5.add(obj);
                            break;
                        }
                    }
                }
            }
            Iterator it4 = arrayList5.iterator();
            while (true) {
                if (it4.hasNext()) {
                    next = it4.next();
                    if (((RatePlan.PaymentPolicy) next).getPaymentType() == y13.f206506i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RatePlan.PaymentPolicy paymentPolicy2 = (RatePlan.PaymentPolicy) next;
            if (paymentPolicy2 != null) {
                String heading = paymentPolicy2.getHeading();
                RatePlan.PaymentReassuranceMessage paymentReassuranceMessage3 = paymentPolicy2.getPaymentReassuranceMessage();
                List<RatePlan.DescriptionsV2> listM221678a = paymentPolicy2.m221678a();
                ArrayList arrayList6 = new ArrayList();
                Iterator<T> it5 = listM221678a.iterator();
                while (it5.hasNext()) {
                    PropertyPaymentPolicyDescriptions.OnPropertyInfoContent onPropertyInfoContent = ((RatePlan.DescriptionsV2) it5.next()).getPropertyPaymentPolicyDescriptions().getOnPropertyInfoContent();
                    if (onPropertyInfoContent != null) {
                        propertyInfoContent = onPropertyInfoContent.getPropertyInfoContent();
                    }
                    if (propertyInfoContent != null) {
                        arrayList6.add(propertyInfoContent);
                    }
                    propertyInfoContent = null;
                }
                arrayList.addAll(arrayList6);
                List<RatePlan.DescriptionsV2> listM221678a2 = paymentPolicy2.m221678a();
                ArrayList arrayList7 = new ArrayList();
                Iterator<T> it6 = listM221678a2.iterator();
                while (it6.hasNext()) {
                    PropertyPaymentPolicyDescriptions.OnLodgingInstallmentPlan onLodgingInstallmentPlan = ((RatePlan.DescriptionsV2) it6.next()).getPropertyPaymentPolicyDescriptions().getOnLodgingInstallmentPlan();
                    LodgingInstallmentPlan lodgingInstallmentPlan = onLodgingInstallmentPlan != null ? onLodgingInstallmentPlan.getLodgingInstallmentPlan() : null;
                    if (lodgingInstallmentPlan != null) {
                        arrayList7.add(lodgingInstallmentPlan);
                    }
                }
                arrayList3.addAll(arrayList7);
                str = heading;
                paymentReassuranceMessage = paymentReassuranceMessage3;
            } else {
                str = "";
                paymentReassuranceMessage = null;
            }
            Iterator it7 = arrayList5.iterator();
            while (true) {
                if (it7.hasNext()) {
                    next2 = it7.next();
                    if (((RatePlan.PaymentPolicy) next2).getPaymentType() != y13.f206506i) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            RatePlan.PaymentPolicy paymentPolicy3 = (RatePlan.PaymentPolicy) next2;
            if (paymentPolicy3 != null) {
                String heading2 = paymentPolicy3.getHeading();
                RatePlan.PaymentReassuranceMessage paymentReassuranceMessage4 = paymentPolicy3.getPaymentReassuranceMessage();
                List<RatePlan.DescriptionsV2> listM221678a3 = paymentPolicy3.m221678a();
                ArrayList arrayList8 = new ArrayList();
                Iterator<T> it8 = listM221678a3.iterator();
                while (it8.hasNext()) {
                    PropertyPaymentPolicyDescriptions.OnPropertyInfoContent onPropertyInfoContent2 = ((RatePlan.DescriptionsV2) it8.next()).getPropertyPaymentPolicyDescriptions().getOnPropertyInfoContent();
                    PropertyInfoContent propertyInfoContent2 = onPropertyInfoContent2 != null ? onPropertyInfoContent2.getPropertyInfoContent() : null;
                    if (propertyInfoContent2 != null) {
                        arrayList8.add(propertyInfoContent2);
                    }
                }
                arrayList2.addAll(arrayList8);
                List<RatePlan.DescriptionsV2> listM221678a4 = paymentPolicy3.m221678a();
                ArrayList arrayList9 = new ArrayList();
                Iterator<T> it9 = listM221678a4.iterator();
                while (it9.hasNext()) {
                    PropertyPaymentPolicyDescriptions.OnLodgingInstallmentPlan onLodgingInstallmentPlan2 = ((RatePlan.DescriptionsV2) it9.next()).getPropertyPaymentPolicyDescriptions().getOnLodgingInstallmentPlan();
                    LodgingInstallmentPlan lodgingInstallmentPlan2 = onLodgingInstallmentPlan2 != null ? onLodgingInstallmentPlan2.getLodgingInstallmentPlan() : null;
                    if (lodgingInstallmentPlan2 != null) {
                        arrayList9.add(lodgingInstallmentPlan2);
                    }
                }
                arrayList4.addAll(arrayList9);
                str2 = heading2;
                paymentReassuranceMessage2 = paymentReassuranceMessage4;
            } else {
                str2 = "";
                paymentReassuranceMessage2 = null;
            }
            List<EtpDialog.Message> list = null;
            Offer offerM250233D = m250233D(ratePlan, C41063f.m123530q(v13.f202597i, null));
            String text = (offerM250233D == null || (offerBookButton2 = offerM250233D.getOfferBookButton()) == null || (lodgingForm2 = offerBookButton2.getLodgingForm()) == null || (submit2 = lodgingForm2.getSubmit()) == null) ? null : submit2.getText();
            String str3 = text == null ? "" : text;
            PriceSummaryData priceSummaryDataM36793c = offerM250233D != null ? PriceSummaryData.INSTANCE.m36793c(offerM250233D, false, etpViewModel.getPriceSummaryActionPattern()) : null;
            Offer offerM250233D2 = m250233D(ratePlan, C41063f.m123530q(v13.f202595g, v13.f202596h));
            String text2 = (offerM250233D2 == null || (offerBookButton = offerM250233D2.getOfferBookButton()) == null || (lodgingForm = offerBookButton.getLodgingForm()) == null || (submit = lodgingForm.getSubmit()) == null) ? null : submit.getText();
            String str4 = text2 == null ? "" : text2;
            PriceSummaryData priceSummaryDataM36793c2 = offerM250233D2 != null ? PriceSummaryData.INSTANCE.m36793c(offerM250233D2, false, etpViewModel.getPriceSummaryActionPattern()) : null;
            RatePlan.EtpDialogTopMessage etpDialogTopMessage = ratePlan.getEtpDialogTopMessage();
            String text3 = (etpDialogTopMessage == null || (title = etpDialogTopMessage.getTitle()) == null) ? null : title.getText();
            if (text3 == null || text3.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(-899281623);
                RatePlan.ReserveCallToAction reserveCallToAction = ratePlan.getReserveCallToAction();
                if (reserveCallToAction != null && (etpDialog = reserveCallToAction.getEtpDialog()) != null && (content = etpDialog.getContent()) != null && (listM222438a = content.m222438a()) != null && !listM222438a.isEmpty()) {
                    list = listM222438a;
                }
                if (list == null) {
                    offer = offerM250233D;
                    offer2 = offerM250233D2;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i15 = 0;
                } else {
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "ETP Messages Container");
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                    offer = offerM250233D;
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    interfaceC3048aMo12172C.mo12271u(1544593039);
                    int i18 = 0;
                    for (Object obj2 : list) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            C41063f.m123537x();
                        }
                        InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                        C62928j.m195884k(C3519q2.m15206a(Modifier.INSTANCE, "ETP Message #" + i18), 0.0f, ((EtpDialog.Message) obj2).getEgdsGraphicText(), null, null, interfaceC3048a4, 0, 26);
                        interfaceC3048aMo12172C = interfaceC3048a4;
                        i18 = i19;
                        offerM250233D2 = offerM250233D2;
                    }
                    offer2 = offerM250233D2;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i15 = 0;
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48215N4(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-899441583);
                m250249p(text3, interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
                offer = offerM250233D;
                offer2 = offerM250233D2;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i15 = 0;
            }
            interfaceC3048a2.mo12271u(1772143001);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(etpViewModel);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wf2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79389l.m250246m(etpViewModel);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            int i24 = PriceSummaryData.f45741v;
            int i25 = i15;
            InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
            m250254u(str, str3, arrayList, priceSummaryDataM36793c, offer, paymentReassuranceMessage, (Function0) objMo12199O, arrayList3, interfaceC3048a5, i24 << 9);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48183J4(interfaceC3048a5, C18518c.f60318b)), interfaceC3048a5, i25);
            interfaceC3048a5.mo12271u(1772160888);
            boolean zMo12203Q2 = interfaceC3048a5.mo12203Q(etpViewModel);
            Object objMo12199O2 = interfaceC3048a5.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: wf2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79389l.m250247n(etpViewModel);
                    }
                };
                interfaceC3048a5.mo12187I(objMo12199O2);
            }
            interfaceC3048a5.mo12262r();
            m250254u(str2, str4, arrayList2, priceSummaryDataM36793c2, offer2, paymentReassuranceMessage2, (Function0) objMo12199O2, arrayList4, interfaceC3048a5, i24 << 9);
            interfaceC3048a3 = interfaceC3048a5;
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C79389l.m250248o(etpViewModel, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m250246m(C79378a0 c79378a0) {
        c79378a0.m250228q3(false);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m250247n(C79378a0 c79378a0) {
        c79378a0.m250228q3(true);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m250248o(C79378a0 c79378a0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250245l(c79378a0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m250249p(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1163688711);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1163688711, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.FreeCancellationRow (ETPFullSheetDesign.kt:201)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "Free_Cancellation_view_Full_sheet");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C18470y.m46500a(C18515R.drawable.icon__done, EnumC59867a.f237976g, null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 48, 12);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48143E4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C2043r1.m7573h(companion, 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79389l.m250250q(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m250250q(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250249p(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m250251r(String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-243564170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-243564170, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PayButton (ETPFullSheetDesign.kt:370)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "EGDSButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, str, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            str2 = str;
            interfaceC3048aMo12172C.mo12271u(-1475098768);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wf2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79389l.m250252s(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a2, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79389l.m250253t(str2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m250252s(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m250253t(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250251r(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m250254u(final String str, final String str2, final List<PropertyInfoContent> list, final PriceSummaryData priceSummaryData, final Offer offer, final RatePlan.PaymentReassuranceMessage paymentReassuranceMessage, final Function0<Unit> function0, final List<LodgingInstallmentPlan> list2, InterfaceC3048a interfaceC3048a, final int i14) {
        String str3;
        int i15;
        String str4;
        List<PropertyInfoContent> list3;
        Offer offer2;
        RatePlan.PaymentReassuranceMessage paymentReassuranceMessage2;
        Function0<Unit> function02;
        List<LodgingInstallmentPlan> list4;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2135502280);
        if ((i14 & 6) == 0) {
            str3 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str3) ? 4 : 2) | i14;
        } else {
            str3 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str4 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i14 & 384) == 0) {
            list3 = list;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list3) ? 256 : 128;
        } else {
            list3 = list;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryData) : interfaceC3048aMo12172C.mo12203Q(priceSummaryData) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            offer2 = offer;
            i15 |= interfaceC3048aMo12172C.mo12203Q(offer2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            offer2 = offer;
        }
        if ((196608 & i14) == 0) {
            paymentReassuranceMessage2 = paymentReassuranceMessage;
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentReassuranceMessage2) ? 131072 : 65536;
        } else {
            paymentReassuranceMessage2 = paymentReassuranceMessage;
        }
        if ((1572864 & i14) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function02 = function0;
        }
        if ((12582912 & i14) == 0) {
            list4 = list2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list4) ? 8388608 : 4194304;
        } else {
            list4 = list2;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2135502280, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PayOptionCard (ETPFullSheetDesign.kt:234)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-678025465, true, new a(str3, str4, list3, priceSummaryData, offer2, paymentReassuranceMessage2, function02, list4), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "paymentTypeOption_Full_sheet"), null, interfaceC3048a2, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79389l.m250255v(str, str2, list, priceSummaryData, offer, paymentReassuranceMessage, function0, list2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m250255v(String str, String str2, List list, PriceSummaryData priceSummaryData, Offer offer, RatePlan.PaymentReassuranceMessage paymentReassuranceMessage, Function0 function0, List list2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250254u(str, str2, list, priceSummaryData, offer, paymentReassuranceMessage, function0, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m250256w(final String str, final String str2, final List<PropertyInfoContent> list, final PriceSummaryData priceSummaryData, final Offer offer, final RatePlan.PaymentReassuranceMessage paymentReassuranceMessage, final Function0<Unit> function0, List<LodgingInstallmentPlan> list2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final List<LodgingInstallmentPlan> list3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1651390109);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryData) : interfaceC3048aMo12172C.mo12203Q(priceSummaryData) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(offer) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentReassuranceMessage) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            list3 = list2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list3) ? 8388608 : 4194304;
        } else {
            list3 = list2;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1651390109, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PayOptionCardContent (ETPFullSheetDesign.kt:277)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            int i16 = i15;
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
            int i17 = 0;
            Object obj = null;
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion, "payHeader"), 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-543937541);
            Iterator it = list.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    C41063f.m123537x();
                }
                PropertyInfoContent propertyInfoContent = (PropertyInfoContent) next;
                Modifier modifierM7573h2 = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, obj);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i17);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h2);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                Iterator it4 = it;
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                PropertyInfoContent.Header header = propertyInfoContent.getHeader();
                PropertyInfoContentHeader propertyInfoContentHeader = header != null ? header.getPropertyInfoContentHeader() : null;
                interfaceC3048aMo12172C.mo12271u(482978754);
                if (propertyInfoContentHeader != null) {
                    C79403z.m250292t(propertyInfoContentHeader, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                List<LodgingInstallmentPlan> listM123527n = i18 == 0 ? list3 : null;
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
                C79403z.m250290r(propertyInfoContent.getPropertyInfoContentItems(), listM123527n, null, interfaceC3048aMo12172C, 0, 4);
                interfaceC3048aMo12172C.mo12244l();
                i18 = i19;
                it = it4;
                i17 = 0;
                obj = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48183J4(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            int i25 = i16 >> 3;
            m250258y(c2044s, offer, priceSummaryData, interfaceC3048aMo12172C, ((i16 >> 9) & 112) | 6 | (PriceSummaryData.f45741v << 6) | (i25 & 896));
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48143E4(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            m250251r(str2, function0, interfaceC3048aMo12172C, (i25 & 14) | ((i16 >> 15) & 112));
            LodgingEnrichedMessage lodgingEnrichedMessage = paymentReassuranceMessage != null ? paymentReassuranceMessage.getLodgingEnrichedMessage() : null;
            interfaceC3048aMo12172C.mo12271u(-543889507);
            if (lodgingEnrichedMessage != null) {
                C0819b.m2660b(c2044s.mo7548c(companion4, InterfaceC3070c.INSTANCE.m12804g()), lodgingEnrichedMessage, interfaceC3048aMo12172C, 0, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C79389l.m250257x(str, str2, list, priceSummaryData, offer, paymentReassuranceMessage, function0, list3, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m250257x(String str, String str2, List list, PriceSummaryData priceSummaryData, Offer offer, RatePlan.PaymentReassuranceMessage paymentReassuranceMessage, Function0 function0, List list2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m250256w(str, str2, list, priceSummaryData, offer, paymentReassuranceMessage, function0, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m250258y(final InterfaceC2039q interfaceC2039q, final Offer offer, final PriceSummaryData priceSummaryData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-245237742);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(offer) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryData) : interfaceC3048aMo12172C.mo12203Q(priceSummaryData) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-245237742, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.etp.PriceSummarySection (ETPFullSheetDesign.kt:331)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierMo7548c = interfaceC2039q.mo7548c(companion, companion2.m12807j());
            boolean z14 = false;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7548c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-315657703);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, EnumC9444y1.f46095e, false, null, null, false, 60, null);
            interfaceC3048aMo12172C.mo12271u(-315647575);
            if ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(priceSummaryData))) {
                z14 = true;
            }
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c20475j) | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wf2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79389l.m250259z(priceSummaryData, c20475j, (AbstractC9428u1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9373h3.m36875s0(offer, priceSummaryV2Config, null, (Function1) objMo12199O, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (PriceSummaryV2Config.f46072g << 3), 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wf2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79389l.m250231B(interfaceC2039q, offer, priceSummaryData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m250259z(PriceSummaryData priceSummaryData, final C20475j c20475j, AbstractC9428u1 action) {
        PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer;
        List<AdditionalFeesSection> listM138274b;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9428u1.HandleActionId) {
            if (priceSummaryData == null || (joinListContainer = priceSummaryData.getJoinListContainer()) == null || (listM138274b = C43974a.m138274b(joinListContainer, ((AbstractC9428u1.HandleActionId) action).getActionId(), priceSummaryData.m36767d())) == null) {
                return Unit.f159932a;
            }
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: wf2.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C79389l.m250230A(c20475j);
                }
            }, C76975c.m241306c(-786920395, true, new b(listM138274b, c20475j)), 0, 4, null), false, false, 6, null);
        }
        return Unit.f159932a;
    }
}
