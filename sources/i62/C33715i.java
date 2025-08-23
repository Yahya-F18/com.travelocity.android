package i62;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21272c;
import du3.C23268a;
import ge.EgdsLoyaltyBadge;
import ge.EgdsPriceLockup;
import ge.EgdsStandardBadge;
import iq1.C35322c;
import iq1.C35325f;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsOfferJourney;
import p714wr.ListingFlightsStandardOffer;
import p714wr.PricingInformation;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsStandardOfferView.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u0000*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Li62/d;", "data", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "e", "(Li62/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lwr/ai$j;", "", "urgencyMessage", "i", "(Lwr/ai$j;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lwr/ai;", "l", "(Lwr/ai;)Li62/d;", "Lge/r6;", "m", "(Lwr/ai$j;)Lge/r6;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i62.i */
/* loaded from: classes19.dex */
public final class C33715i {

    /* compiled from: FlightsStandardOfferView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.standardoffer.FlightsStandardOfferViewKt$FlightsStandardOfferView$1$1", m123675f = "FlightsStandardOfferView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: i62.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127323d;

        /* renamed from: e */
        public final /* synthetic */ FlightsStandardOfferData f127324e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f127325f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsStandardOfferData flightsStandardOfferData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f127324e = flightsStandardOfferData;
            this.f127325f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f127324e, this.f127325f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f127323d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<ListingFlightsStandardOffer.OnViewedAnalyticsList> listM253702a = this.f127324e.getFlightsOfferAnalytics().m253702a();
            InterfaceC74590v interfaceC74590v = this.f127325f;
            Iterator<T> it = listM253702a.iterator();
            while (it.hasNext()) {
                C21272c.m62466e(interfaceC74590v, ((ListingFlightsStandardOffer.OnViewedAnalyticsList) it.next()).getFlightsAnalytics());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsStandardOfferView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i62.i$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f127326d;

        public b(String str) {
            this.f127326d = str;
        }

        /* renamed from: a */
        public final void m100017a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1418420343, i14, -1, "com.eg.shareduicomponents.flights.listing.standardoffer.FlightsStandardOfferView.<anonymous>.<anonymous> (FlightsStandardOfferView.kt:60)");
            }
            C18436j.m46015e(this.f127326d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m100017a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsStandardOfferView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.standardoffer.FlightsStandardOfferViewKt$FlightsStandardOfferView$3$1$1", m123675f = "FlightsStandardOfferView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: i62.i$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f127327d;

        /* renamed from: e */
        public final /* synthetic */ FlightsStandardOfferData f127328e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f127329f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FlightsStandardOfferData flightsStandardOfferData, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f127328e = flightsStandardOfferData;
            this.f127329f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f127328e, this.f127329f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f127327d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<ListingFlightsStandardOffer.OnClickAnalyticsList> listM100001e = this.f127328e.m100001e();
            InterfaceC74590v interfaceC74590v = this.f127329f;
            Iterator<T> it = listM100001e.iterator();
            while (it.hasNext()) {
                C21272c.m62466e(interfaceC74590v, ((ListingFlightsStandardOffer.OnClickAnalyticsList) it.next()).getFlightsAnalytics());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsStandardOfferView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i62.i$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsStandardOfferData f127330d;

        public d(FlightsStandardOfferData flightsStandardOfferData) {
            this.f127330d = flightsStandardOfferData;
        }

        /* renamed from: a */
        public final void m100018a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String hygieneAmenitiesMessage;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2) : i14;
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-204363389, i15, -1, "com.eg.shareduicomponents.flights.listing.standardoffer.FlightsStandardOfferView.<anonymous> (FlightsStandardOfferView.kt:70)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(companion, paddingValues), "flights_standard_offer_content_test_tag");
            FlightsStandardOfferData flightsStandardOfferData = this.f127330d;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b)), companion2.m12808k(), interfaceC3048a, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            List<ListingFlightsStandardOffer.BadgesList> listM99998b = flightsStandardOfferData.m99998b();
            interfaceC3048a.mo12271u(-1588473531);
            if (listM99998b != null) {
                for (ListingFlightsStandardOffer.BadgesList badgesList : listM99998b) {
                    EgdsStandardBadge egdsStandardBadge = badgesList.getEgdsBadge().getEgdsStandardBadge();
                    interfaceC3048a.mo12271u(-1588471726);
                    if (egdsStandardBadge != null) {
                        C35325f.m105605c(null, egdsStandardBadge, null, interfaceC3048a, 0, 5);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    EgdsLoyaltyBadge egdsLoyaltyBadge = badgesList.getEgdsBadge().getEgdsLoyaltyBadge();
                    interfaceC3048a.mo12271u(-1588468527);
                    if (egdsLoyaltyBadge != null) {
                        C35322c.m105599c(null, egdsLoyaltyBadge, interfaceC3048a, 0, 1);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                }
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b));
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12809l, interfaceC3048a, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion4);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            FlightsOfferJourneyViewData journey = flightsStandardOfferData.getJourney();
            interfaceC3048a.mo12271u(2138314629);
            if (journey != null) {
                C33709c.m99994b(journey, InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7571f(companion4, 0.0f, 1, null), 2.0f, false, 2, null), interfaceC3048a, 0, 0);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            ListingFlightsStandardOffer.PricingInformation pricingInformation = flightsStandardOfferData.getPricingInformation();
            FlightsOfferJourneyViewData journey2 = flightsStandardOfferData.getJourney();
            C33715i.m100012i(pricingInformation, journey2 != null ? journey2.getUrgencyMessage() : null, InterfaceC2035o1.m7538e(c2038p1, companion4, 1.0f, false, 2, null), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            FlightsOfferJourneyViewData journey3 = flightsStandardOfferData.getJourney();
            if (journey3 == null || (hygieneAmenitiesMessage = journey3.getHygieneAmenitiesMessage()) == null || hygieneAmenitiesMessage.length() <= 0) {
                hygieneAmenitiesMessage = null;
            }
            interfaceC3048a.mo12271u(702079043);
            if (hygieneAmenitiesMessage != null) {
                C18465v0.m46468a(hygieneAmenitiesMessage, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m100018a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100008e(@org.jetbrains.annotations.NotNull final i62.FlightsStandardOfferData r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i62.C33715i.m100008e(i62.d, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m100009f(FlightsStandardOfferData flightsStandardOfferData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, flightsStandardOfferData.getAccessibilityMessage());
        C77035t.m241666u0(clearAndSetSemantics, "flights_standard_offer_test_tag");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m100010g(InterfaceC84103o0 interfaceC84103o0, Function0 function0, FlightsStandardOfferData flightsStandardOfferData, InterfaceC74590v interfaceC74590v) {
        C84086k.m264625d(interfaceC84103o0, null, null, new c(flightsStandardOfferData, interfaceC74590v, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m100011h(FlightsStandardOfferData flightsStandardOfferData, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m100008e(flightsStandardOfferData, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0291  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100012i(final p714wr.ListingFlightsStandardOffer.PricingInformation r24, final java.lang.String r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i62.C33715i.m100012i(wr.ai$j, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m100013j(ListingFlightsStandardOffer.PricingInformation pricingInformation, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m100012i(pricingInformation, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: l */
    public static final FlightsStandardOfferData m100015l(@NotNull ListingFlightsStandardOffer listingFlightsStandardOffer) {
        FlightsOfferJourneyViewData flightsOfferJourneyViewDataM99996d;
        String str;
        FlightsOfferJourney flightsOfferJourney;
        FlightsOfferJourney flightsOfferJourney2;
        FlightsOfferJourney flightsOfferJourney3;
        Intrinsics.checkNotNullParameter(listingFlightsStandardOffer, "<this>");
        List<ListingFlightsStandardOffer.BadgesList> listM253684b = listingFlightsStandardOffer.m253684b();
        ListingFlightsStandardOffer.Journey journey = (ListingFlightsStandardOffer.Journey) CollectionsKt.m123365x0(listingFlightsStandardOffer.m253687e(), 0);
        if (journey == null || (flightsOfferJourney3 = journey.getFlightsOfferJourney()) == null) {
            flightsOfferJourneyViewDataM99996d = null;
            str = null;
        } else {
            flightsOfferJourneyViewDataM99996d = C33709c.m99996d(flightsOfferJourney3);
            str = null;
        }
        ListingFlightsStandardOffer.PricingInformation pricingInformation = listingFlightsStandardOffer.getPricingInformation();
        ListingFlightsStandardOffer.Journey journey2 = (ListingFlightsStandardOffer.Journey) CollectionsKt.m123365x0(listingFlightsStandardOffer.m253687e(), 0);
        String hygieneAmenitiesMessage = (journey2 == null || (flightsOfferJourney2 = journey2.getFlightsOfferJourney()) == null) ? str : flightsOfferJourney2.getHygieneAmenitiesMessage();
        ListingFlightsStandardOffer.Journey journey3 = (ListingFlightsStandardOffer.Journey) CollectionsKt.m123365x0(listingFlightsStandardOffer.m253687e(), 0);
        return new FlightsStandardOfferData(listM253684b, flightsOfferJourneyViewDataM99996d, pricingInformation, hygieneAmenitiesMessage, (journey3 == null || (flightsOfferJourney = journey3.getFlightsOfferJourney()) == null) ? str : flightsOfferJourney.getUrgencyMessage(), listingFlightsStandardOffer.getPinnedOfferMessage(), listingFlightsStandardOffer.getFlightsOfferAnalytics(), listingFlightsStandardOffer.m253690h(), listingFlightsStandardOffer.getAccessibilityMessage());
    }

    /* renamed from: m */
    public static final EgdsPriceLockup m100016m(ListingFlightsStandardOffer.PricingInformation pricingInformation) {
        String priceSubtextBold;
        EgdsPriceLockup egdsPriceLockup = pricingInformation.getPricingInformation().getPriceLockup().getEgdsPriceLockup();
        String leadingCaption = egdsPriceLockup.getLeadingCaption();
        String lockupPrice = egdsPriceLockup.getLockupPrice();
        if (lockupPrice == null) {
            lockupPrice = pricingInformation.getPricingInformation().getMainPrice().getCompleteText();
        }
        String str = lockupPrice;
        String lockupFormattedPoints = egdsPriceLockup.getLockupFormattedPoints();
        String accessibilityPrice = egdsPriceLockup.getAccessibilityPrice();
        String accessibilityStrikeThroughDialogTrigger = egdsPriceLockup.getAccessibilityStrikeThroughDialogTrigger();
        List<String> listM88149h = egdsPriceLockup.m88149h();
        if (listM88149h == null) {
            List<String> listM255663e = pricingInformation.getPricingInformation().m255663e();
            listM88149h = C41063f.m123531r(listM255663e != null ? CollectionsKt.m123302E0(listM255663e, "\n", null, null, 0, null, null, 62, null) : null);
        }
        List<String> list = listM88149h;
        PricingInformation.SubPrice subPrice = pricingInformation.getPricingInformation().getSubPrice();
        if (subPrice == null || (priceSubtextBold = subPrice.getCompleteText()) == null) {
            priceSubtextBold = egdsPriceLockup.getPriceSubtextBold();
        }
        return new EgdsPriceLockup(leadingCaption, str, lockupFormattedPoints, egdsPriceLockup.getStrikeThroughPrice(), accessibilityPrice, accessibilityStrikeThroughDialogTrigger, egdsPriceLockup.m88148g(), priceSubtextBold, list, egdsPriceLockup.getIsPointsFirst(), egdsPriceLockup.getIsStrikeThroughFirst());
    }
}
