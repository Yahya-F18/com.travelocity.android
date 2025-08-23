package lf2;

import android.content.Context;
import android.content.res.Resources;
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
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.EnumC73855f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf2.AbstractC43754b;
import lf2.C43813u1;
import md0.vr0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p497oy.LodgingEnrichedMessage;
import p556qy.BottomBarQuery;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;
import sy.PropertyPrice;
import sy.RatePlan;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vh2.C77793n;
import x12.C81455a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: VrboRedesignBottomBar.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001az\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aC\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001ab\u0010 \u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\n0\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"", "D", "(Landroidx/compose/runtime/a;I)Z", "Lsy/qt;", "ratePlan", "", "buttonLabel", "Ltp1/f;", "lodgingTemplate", "Lkotlin/Function0;", "", "checkAvailabilityButtonHandler", "showCheckAvailability", "Llf2/d1;", "selectedDates", "Lkotlin/Function1;", "Llf2/b;", "Lkotlin/ParameterName;", "name", "data", "launchExternalComponent", "Lqy/c$j;", "stickyBarPrice", "x", "(Lsy/qt;Ljava/lang/String;Ltp1/f;Lkotlin/jvm/functions/Function0;ZLlf2/d1;Lkotlin/jvm/functions/Function1;Lqy/c$j;Landroidx/compose/runtime/a;II)V", "lodgingEnrichedMessageLabel", "reserveButtonHandler", "Ltz2/v;", "tracking", "s", "(Lsy/qt;Ljava/lang/String;Ltp1/f;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "showDatePlayback", "m", "(Lsy/qt;ZLtp1/f;Lkotlin/jvm/functions/Function1;Llf2/d1;Ltz2/v;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf2.u1 */
/* loaded from: classes19.dex */
public final class C43813u1 {

    /* compiled from: VrboRedesignBottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lf2.u1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BottomBarQuery.PropertyPrice f175654d;

        /* renamed from: e */
        public final /* synthetic */ RatePlan f175655e;

        /* renamed from: f */
        public final /* synthetic */ EnumC73855f f175656f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC43754b, Unit> f175657g;

        /* renamed from: h */
        public final /* synthetic */ SelectedDates f175658h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f175659i;

        /* renamed from: j */
        public final /* synthetic */ boolean f175660j;

        /* renamed from: k */
        public final /* synthetic */ String f175661k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f175662l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(BottomBarQuery.PropertyPrice propertyPrice, RatePlan ratePlan, EnumC73855f enumC73855f, Function1<? super AbstractC43754b, Unit> function1, SelectedDates selectedDates, InterfaceC74590v interfaceC74590v, boolean z14, String str, Function0<Unit> function0) {
            this.f175654d = propertyPrice;
            this.f175655e = ratePlan;
            this.f175656f = enumC73855f;
            this.f175657g = function1;
            this.f175658h = selectedDates;
            this.f175659i = interfaceC74590v;
            this.f175660j = z14;
            this.f175661k = str;
            this.f175662l = function0;
        }

        /* renamed from: m */
        public static final Unit m137631m(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m137632n(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m137633r(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            C77035t.m241640h0(clearAndSetSemantics, true);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m137634v(AbstractC9428u1 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m137635k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m137635k(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            LodgingEnrichedMessage lodgingEnrichedMessage;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(484479566, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.RedesignPriceSummaryBottomBar.<anonymous>.<anonymous> (VrboRedesignBottomBar.kt:104)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7573h, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            BottomBarQuery.PropertyPrice propertyPrice = this.f175654d;
            RatePlan ratePlan = this.f175655e;
            EnumC73855f enumC73855f = this.f175656f;
            Function1<AbstractC43754b, Unit> function1 = this.f175657g;
            SelectedDates selectedDates = this.f175658h;
            InterfaceC74590v interfaceC74590v = this.f175659i;
            boolean z14 = this.f175660j;
            final String str = this.f175661k;
            Function0<Unit> function0 = this.f175662l;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            boolean zM137600D = C43813u1.m137600D(interfaceC3048a, 0);
            interfaceC3048a.mo12271u(254214041);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: lf2.q1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43813u1.a.m137631m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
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
            PropertyPrice propertyPrice2 = propertyPrice != null ? propertyPrice.getPropertyPrice() : null;
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, EnumC9444y1.f46094d, false, null, null, false, 32, null);
            interfaceC3048a.mo12271u(497334591);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lf2.r1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43813u1.a.m137634v((AbstractC9428u1) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C9373h3.m36877t0(propertyPrice2, priceSummaryV2Config, null, (Function1) objMo12199O2, interfaceC3048a, (PriceSummaryV2Config.f46072g << 3) | 3072, 4);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C43813u1.m137613m(ratePlan, zM137600D, enumC73855f, function1, selectedDates, interfaceC74590v, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(497355212);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: lf2.s1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43813u1.a.m137632n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7420a(), companion2.m12807j(), interfaceC3048a, 54);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            RatePlan.PaymentReassuranceMessage1 paymentReassuranceMessage = ratePlan.getPaymentReassuranceMessage();
            String value = (paymentReassuranceMessage == null || (lodgingEnrichedMessage = paymentReassuranceMessage.getLodgingEnrichedMessage()) == null) ? null : lodgingEnrichedMessage.getValue();
            if (value == null) {
                value = "";
            }
            if (z14) {
                interfaceC3048a.mo12271u(1515467416);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, str, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                interfaceC3048a.mo12271u(464541582);
                boolean zMo12268t = interfaceC3048a.mo12268t(str);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O4 == companion4.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: lf2.t1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43813u1.a.m137633r(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241495c(companion, (Function1) objMo12199O4), null, interfaceC3048a, 0, 8);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1516238634);
                C43813u1.m137619s(ratePlan, value, enumC73855f, function1, interfaceC74590v, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m137597A(RatePlan ratePlan, String str, EnumC73855f enumC73855f, Function0 function0, boolean z14, SelectedDates selectedDates, Function1 function1, BottomBarQuery.PropertyPrice propertyPrice, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137624x(ratePlan, str, enumC73855f, function0, z14, selectedDates, function1, propertyPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final boolean m137600D(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1635710723);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1635710723, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.isRedesignPriceBlockEnabled (VrboRedesignBottomBar.kt:62)");
        }
        boolean zM257919b = C81455a.m257919b((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM257919b;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137613m(final sy.RatePlan r25, boolean r26, final kotlin.EnumC73855f r27, kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b, kotlin.Unit> r28, final lf2.SelectedDates r29, final tz2.InterfaceC74590v r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43813u1.m137613m(sy.qt, boolean, tp1.f, kotlin.jvm.functions.Function1, lf2.d1, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m137614n(AbstractC43754b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m137615o(boolean z14, InterfaceC74590v interfaceC74590v, Function1 function1, EnumC73855f enumC73855f, RatePlan ratePlan) {
        if (z14) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "calendar.opened", null, null, C41076s.m123584f(TuplesKt.m122991a("event.action_location", "Sticky footer")), 6, null);
            function1.invoke(new AbstractC43754b.CheckAvailabilityButtonHandler(enumC73855f));
        } else {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "see_details.selected", null, "Interaction", null, 10, null);
            if (ratePlan != null) {
                function1.invoke(new AbstractC43754b.f(ratePlan, enumC73855f));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m137616p(RatePlan ratePlan, boolean z14, EnumC73855f enumC73855f, Function1 function1, SelectedDates selectedDates, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m137613m(ratePlan, z14, enumC73855f, function1, selectedDates, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m137617q(boolean z14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241640h0(semantics, true);
        C77035t.m241666u0(semantics, z14 ? "DatePlayback" : "SeeDetails");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m137618r(RatePlan ratePlan, boolean z14, EnumC73855f enumC73855f, Function1 function1, SelectedDates selectedDates, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m137613m(ratePlan, z14, enumC73855f, function1, selectedDates, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m137619s(final RatePlan ratePlan, final String str, final EnumC73855f enumC73855f, final Function1<? super AbstractC43754b, Unit> function1, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final EnumC73855f enumC73855f2;
        Function1<? super AbstractC43754b, Unit> function12;
        String string;
        Offer offer;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout;
        Offer.Action1 action;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1207879922);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            enumC73855f2 = enumC73855f;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC73855f2) ? 256 : 128;
        } else {
            enumC73855f2 = enumC73855f;
        }
        if ((i14 & 3072) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1207879922, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.RedesignButton (VrboRedesignBottomBar.kt:190)");
            }
            final boolean zM137600D = m137600D(interfaceC3048aMo12172C, 0);
            if (zM137600D) {
                interfaceC3048aMo12172C.mo12271u(-478208326);
                string = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(C9324R.string.price_block_variant2_reserve_button_label);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-985252551);
                string = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(C9324R.string.price_block_variant1_reserve_button_label);
                interfaceC3048aMo12172C.mo12262r();
            }
            Intrinsics.m123812g(string);
            final String str2 = string + ". " + str;
            RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
            List<LodgingPrepareCheckoutAction.AnalyticsList> listM219286c = (priceDetail == null || (offer = priceDetail.getOffer()) == null || (lodgingPrepareCheckout = offer.getLodgingPrepareCheckout()) == null || (action = lodgingPrepareCheckout.getAction()) == null || (lodgingPrepareCheckoutAction = action.getLodgingPrepareCheckoutAction()) == null) ? null : lodgingPrepareCheckoutAction.m219286c();
            interfaceC3048aMo12172C.mo12271u(-985240957);
            boolean zMo12274v = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12274v(zM137600D) | interfaceC3048aMo12172C.mo12203Q(ratePlan) | interfaceC3048aMo12172C.mo12203Q(listM219286c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final Function1<? super AbstractC43754b, Unit> function13 = function12;
                final List<LodgingPrepareCheckoutAction.AnalyticsList> list = listM219286c;
                Function0 function0 = new Function0() { // from class: lf2.k1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43813u1.m137620t(zM137600D, ratePlan, enumC73855f2, function13, list, interfaceC74590v);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            final Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, string, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-985201681);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str2) | interfaceC3048aMo12172C.mo12268t(function02);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lf2.l1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43813u1.m137621u(str2, function02, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function02, C77028m.m241495c(companion, (Function1) objMo12199O2), null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lf2.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43813u1.m137623w(ratePlan, str, enumC73855f, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m137620t(boolean z14, RatePlan ratePlan, EnumC73855f enumC73855f, Function1 function1, List list, InterfaceC74590v interfaceC74590v) {
        Object bVar;
        if (z14) {
            bVar = new AbstractC43754b.f(ratePlan, enumC73855f);
        } else {
            bVar = new AbstractC43754b.b(ratePlan, null, 2, null);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((LodgingPrepareCheckoutAction.AnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
                    interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), C77793n.m244609E(uisPrimeClientSideAnalytics.m120756c()));
                }
            }
            InterfaceC74590v.a.m234672f(interfaceC74590v, "purchase_button.selected", null, null, C41076s.m123584f(TuplesKt.m122991a("event.action_location", "Sticky footer")), 6, null);
        }
        function1.invoke(bVar);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m137621u(String str, final Function0 function0, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241666u0(clearAndSetSemantics, "ReserveButton");
        C77035t.m241593B(clearAndSetSemantics, null, new Function0() { // from class: lf2.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C43813u1.m137622v(function0));
            }
        }, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m137622v(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* renamed from: w */
    public static final Unit m137623w(RatePlan ratePlan, String str, EnumC73855f enumC73855f, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m137619s(ratePlan, str, enumC73855f, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137624x(@org.jetbrains.annotations.NotNull final sy.RatePlan r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, @org.jetbrains.annotations.NotNull final kotlin.EnumC73855f r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, boolean r28, lf2.SelectedDates r29, kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b, kotlin.Unit> r30, final p556qy.BottomBarQuery.PropertyPrice r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43813u1.m137624x(sy.qt, java.lang.String, tp1.f, kotlin.jvm.functions.Function0, boolean, lf2.d1, kotlin.jvm.functions.Function1, qy.c$j, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m137625y(AbstractC43754b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m137626z(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        C77035t.m241632d0(semantics, str);
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }
}
