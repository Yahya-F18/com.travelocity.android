package hi1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import hi1.C32129g;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivityOfferFilterInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p707wk.Offers;
import pq1.C60875j;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: LXOfferCard.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u000e\u001a\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwk/cb;", "state", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "createTrip", "", "onResult", "Lkotlin/Function2;", "Lhi1/a;", "onSelectionUpdated", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hi1.g */
/* loaded from: classes18.dex */
public final class C32129g {

    /* compiled from: LXOfferCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.g$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<Offers>> f120845d;

        /* renamed from: e */
        public final /* synthetic */ Function2<ActivityOfferLazyQueryParams, Offers, Offers> f120846e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f120847f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<Offers>> interfaceC53426d3, Function2<? super ActivityOfferLazyQueryParams, ? super Offers, Offers> function2, Function1<? super String, Unit> function1) {
            this.f120845d = interfaceC53426d3;
            this.f120846e = function2;
            this.f120847f = function1;
        }

        /* renamed from: i */
        public static final Unit m95162i(Function2 function2, Offers offers, ActivityOfferFilterInput it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(new ActivityOfferLazyQueryParams(offers.getElementId(), it), offers);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m95163k(InterfaceC74590v interfaceC74590v, Offers offers, Function1 function1) {
            C68042r.m213549l(interfaceC74590v, offers.getCreateTripAction().getClientSideAnalytics().getClientSideAnalytics());
            function1.invoke(offers.getCreateTripAction().getCreateTripRequestBody());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m95164h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Offers.List list;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2045057349, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.LXOfferDetailCard.<anonymous>.<anonymous> (LXOfferCard.kt:31)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15));
            InterfaceC53426d3<AbstractC76863d<Offers>> interfaceC53426d3 = this.f120845d;
            final Function2<ActivityOfferLazyQueryParams, Offers, Offers> function2 = this.f120846e;
            final Function1<String, Unit> function1 = this.f120847f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (interfaceC53426d3.getValue() instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(614995729);
                C60875j.m190236l(C2043r1.m7574i(companion, C42759h.m134762p(300)), null, null, null, 0.0f, 0.0f, false, null, interfaceC3048a, 6, 254);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(615185976);
                final Offers offersMo240752a = interfaceC53426d3.getValue().mo240752a();
                if (offersMo240752a != null) {
                    String heading = offersMo240752a.getHeading();
                    Offers.Features features = offersMo240752a.getFeatures();
                    List<Offers.ListItem> listM251088a = (features == null || (list = features.getList()) == null) ? null : list.m251088a();
                    Offers.Description description = offersMo240752a.getDescription();
                    C32137k.m95168d(heading, listM251088a, description != null ? description.getText() : null, interfaceC3048a, 0);
                    List<Offers.Selection> listM251045h = offersMo240752a.m251045h();
                    interfaceC3048a.mo12271u(274717436);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(offersMo240752a);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: hi1.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C32129g.a.m95162i(function2, offersMo240752a, (ActivityOfferFilterInput) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C32144n0.m95197r(listM251045h, (Function1) objMo12199O, interfaceC3048a, 0);
                    C32112a0.m95110w(offersMo240752a.getPriceDetails(), interfaceC3048a, 0);
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048a, i15)), interfaceC3048a, 0);
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.d.f340283b, null, offersMo240752a.getBookButton().getEgdsButton().getPrimary(), false, false, false, null, 122, null);
                    interfaceC3048a.mo12271u(274745540);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(offersMo240752a) | interfaceC3048a.mo12268t(function1);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: hi1.f
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C32129g.a.m95163k(tracking, offersMo240752a, function1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, null, null, interfaceC3048a, 0, 12);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m95164h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m95158b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<Offers>> state, @NotNull final Function1<? super String, Unit> onResult, @NotNull final Function2<? super ActivityOfferLazyQueryParams, ? super Offers, Offers> onSelectionUpdated, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(onSelectionUpdated, "onSelectionUpdated");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1095948915);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSelectionUpdated) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1095948915, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.LXOfferDetailCard (LXOfferCard.kt:26)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, null, null, null, null, false, false, false, null, null, C76975c.m241308e(2045057349, true, new a(state, onSelectionUpdated, onResult), interfaceC3048aMo12172C, 54), interfaceC3048a2, 6, 6, 1022);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32129g.m95159c(state, onResult, onSelectionUpdated, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m95159c(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95158b(interfaceC53426d3, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
