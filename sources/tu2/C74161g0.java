package tu2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b80.PricingSummariesFragment;
import b80.TripsPricingAndRewardsSuccessResponse;
import b80.TripsUIOneKeyMessage;
import b80.TripsUIPricingSummaryButton;
import com.appsflyer.AdRevenueScheme;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.p063eg.clickstream.Event;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C66040k;
import kotlin.C90423g0;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.gj0;
import md0.tn3;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import ou2.C58400e;
import p307i2.C33529t;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qq1.C62931l;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import s72.C68038n;
import t50.TripsUiLinkAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.InterfaceC80868c;

/* compiled from: TripsPricingAndRewardsSuccessComponent.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000eH\u0003¢\u0006\u0004\b\u001d\u0010\u0012\u001a!\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a;\u0010$\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b$\u0010%\u001a3\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\"2\u0006\u0010(\u001a\u00020'2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b)\u0010*\u001a-\u0010/\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010,\u001a\u00020+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0003¢\u0006\u0004\b/\u00100\"\u001a\u00104\u001a\u0004\u0018\u000101*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lb80/e;", "tripPricingAndRewardsSuccessResponse", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "z", "(Landroidx/compose/ui/Modifier;Lb80/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lb80/e$b;", "heading", "s", "(Landroidx/compose/ui/Modifier;Lb80/e$b;Landroidx/compose/runtime/a;II)V", "", "Lb80/e$f;", "pricingSummaries", "L", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lb80/a;", "pricingSummariesFragment", "I", "(Lb80/a;Landroidx/compose/runtime/a;I)V", "Lre/fu;", "fragment", "N", "(Landroidx/compose/ui/Modifier;Lre/fu;Landroidx/compose/runtime/a;II)V", "Lb80/e$e;", "paymentDetailMessages", "x", "Lb80/e$d;", "oneKeyMessageContent", "u", "(Landroidx/compose/ui/Modifier;Lb80/e$d;Landroidx/compose/runtime/a;II)V", "Lb80/e$g;", "pricingSummaryButtons", "C", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "pricingSummaryButton", "Ltz2/v;", "tracking", "Q", "(Lb80/e$g;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lb80/e$a;", TabsElement.JSON_PROPERTY_DIVIDER, "Lmd0/gj0;", AdRevenueScheme.PLACEMENT, "q", "(Landroidx/compose/ui/Modifier;Lb80/e$a;Lmd0/gj0;Landroidx/compose/runtime/a;II)V", "Lt50/h5;", "P", "(Lb80/e$g;)Lt50/h5;", "tripsUiLinkAction", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tu2.g0 */
/* loaded from: classes2.dex */
public final class C74161g0 {
    /* renamed from: A */
    public static final Unit m233802A(Modifier modifier, TripsPricingAndRewardsSuccessResponse tripsPricingAndRewardsSuccessResponse, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233844z(modifier, tripsPricingAndRewardsSuccessResponse, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m233803B(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C74163h0.m233847c(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233804C(androidx.compose.p019ui.Modifier r26, final java.util.List<b80.TripsPricingAndRewardsSuccessResponse.PricingSummaryButton> r27, final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tu2.C74161g0.m233804C(androidx.compose.ui.Modifier, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m233805D(TripsPricingAndRewardsSuccessResponse.PricingSummaryButton pricingSummaryButton, InterfaceC74590v interfaceC74590v, Function1 function1) {
        m233818Q(pricingSummaryButton, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m233806E(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m233807F(TripsUIPricingSummaryButton.Button button, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C66040k c66040k = C66040k.f265250a;
        String accessibility = button.getTripsUIButton().getAccessibility();
        String primary = button.getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, c66040k.m207186a(accessibility, primary));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m233808G(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m233809H(Modifier modifier, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233804C(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m233810I(final PricingSummariesFragment pricingSummariesFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(661673100);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pricingSummariesFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(661673100, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.PricingSummaryComponent (TripsPricingAndRewardsSuccessComponent.kt:178)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "TripsPricingAndRewardsPricingSummaryRow");
            interfaceC3048aMo12172C.mo12271u(-1348603890);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(pricingSummariesFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tu2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74161g0.m233811J(pricingSummariesFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            m233815N(null, pricingSummariesFragment.getPrimary().getEgdsStylizedTextFragment(), interfaceC3048aMo12172C, 0, 1);
            PricingSummariesFragment.Secondary secondary = pricingSummariesFragment.getSecondary();
            interfaceC3048aMo12172C.mo12271u(-879835949);
            if (secondary != null) {
                m233815N(null, secondary.getEgdsStylizedTextFragment(), interfaceC3048aMo12172C, 0, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233812K(pricingSummariesFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m233811J(PricingSummariesFragment pricingSummariesFragment, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = pricingSummariesFragment.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m233812K(PricingSummariesFragment pricingSummariesFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233810I(pricingSummariesFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m233813L(final Modifier modifier, final List<TripsPricingAndRewardsSuccessResponse.PricingSummary> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-618494649);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-618494649, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.PricingSummarySection (TripsPricingAndRewardsSuccessComponent.kt:163)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(C2043r1.m7561E(modifier, null, false, 3, null), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "TripsPricingRewardsPricingSummarySection");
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
            interfaceC3048aMo12172C.mo12271u(1442133342);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m233810I(((TripsPricingAndRewardsSuccessResponse.PricingSummary) it.next()).getPricingSummariesFragment(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233814M(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m233814M(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233813L(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m233815N(Modifier modifier, final EgdsStylizedTextFragment egdsStylizedTextFragment, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Pair pairM122991a;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(329838694);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsStylizedTextFragment) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(329838694, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.PricingSummaryTextComponent (TripsPricingAndRewardsSuccessComponent.kt:205)");
            }
            if (egdsStylizedTextFragment.getWeight() == tn3.f201664g) {
                interfaceC3048aMo12172C.mo12271u(-2121908144);
                pairM122991a = TuplesKt.m122991a(new AbstractC52073a.d(C68038n.m213519a(egdsStylizedTextFragment.getWeight()), null, 0, null, 14, null), C42759h.m134760k(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2121810928);
                pairM122991a = TuplesKt.m122991a(new AbstractC52073a.c(C68038n.m213519a(egdsStylizedTextFragment.getWeight()), null, 0, null, 14, null), C42759h.m134760k(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)));
                interfaceC3048aMo12172C.mo12262r();
            }
            modifier3 = modifier4;
            C18465v0.m46468a(egdsStylizedTextFragment.getText(), (AbstractC52073a) pairM122991a.m122967a(), C3519q2.m15206a(C1998d1.m7352o(modifier4, 0.0f, 0.0f, 0.0f, ((C42759h) pairM122991a.m122968b()).m134769v(), 7, null), "TripsPricingAndRewardsPricingSummaryTextComponent"), C33529t.INSTANCE.m99605c(), 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 3072, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233816O(modifier3, egdsStylizedTextFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m233816O(Modifier modifier, EgdsStylizedTextFragment egdsStylizedTextFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233815N(modifier, egdsStylizedTextFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final TripsUiLinkAction m233817P(TripsPricingAndRewardsSuccessResponse.PricingSummaryButton pricingSummaryButton) {
        return pricingSummaryButton.getTripsUIPricingSummaryButton().getAction().getTripsUIPriceAction().getTripsUiLinkAction();
    }

    /* renamed from: Q */
    public static final void m233818Q(TripsPricingAndRewardsSuccessResponse.PricingSummaryButton pricingSummaryButton, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC80868c, Unit> function1) {
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        TripsUiLinkAction.Analytics analytics;
        TripsUiLinkAction tripsUiLinkActionM233817P = m233817P(pricingSummaryButton);
        Event eventM233850f = null;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = (tripsUiLinkActionM233817P == null || (analytics = tripsUiLinkActionM233817P.getAnalytics()) == null) ? null : analytics.getTripsUIClickstreamAnalytics();
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent = (tripsUIClickstreamAnalytics == null || (clickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent()) == null) ? null : clickstreamEvent.getTripsUIEGClickstreamEvent();
        String payload = tripsUIClickstreamAnalytics != null ? tripsUIClickstreamAnalytics.getPayload() : null;
        String eventName = tripsUIEGClickstreamEvent != null ? tripsUIEGClickstreamEvent.getEventName() : null;
        if (Intrinsics.m123810e(eventName, "pay_now.selected")) {
            eventM233850f = C74163h0.m233846b(tripsUIEGClickstreamEvent);
        } else if (Intrinsics.m123810e(eventName, "view_details_receipt.selected")) {
            eventM233850f = C74163h0.m233850f(tripsUIEGClickstreamEvent);
        }
        if (eventM233850f != null) {
            interfaceC74590v.track(eventM233850f, payload);
        }
        TripsUiLinkAction tripsUiLinkActionM233817P2 = m233817P(pricingSummaryButton);
        if (tripsUiLinkActionM233817P2 != null) {
            C58400e.m182682d(tripsUiLinkActionM233817P2, interfaceC74590v, null, null, function1, 6, null);
        }
    }

    /* renamed from: q */
    public static final void m233835q(Modifier modifier, final TripsPricingAndRewardsSuccessResponse.Divider divider, gj0 gj0Var, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1733058852);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(divider) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(gj0Var) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                gj0Var = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1733058852, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.Divider (TripsPricingAndRewardsSuccessComponent.kt:365)");
            }
            if (divider.getTripsUIDivider().getPlacement() == gj0Var) {
                C18452r.m46347a(C3519q2.m15206a(modifier, "TripsPricingRewardsSectionDivider"), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final gj0 gj0Var2 = gj0Var;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233836r(modifier2, divider, gj0Var2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m233836r(Modifier modifier, TripsPricingAndRewardsSuccessResponse.Divider divider, gj0 gj0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233835q(modifier, divider, gj0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m233837s(final Modifier modifier, final TripsPricingAndRewardsSuccessResponse.Heading heading, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-529900410);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(heading) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-529900410, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.Heading (TripsPricingAndRewardsSuccessComponent.kt:147)");
            }
            C62931l.m195906b(C3519q2.m15206a(modifier, "TripsPricingRewardsHeading"), new EgdsHeading(heading.getEgdsHeadingFragment().getText(), um0.f202304k), EnumC39133a.f151749g, null, 0, interfaceC3048aMo12172C, 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233838t(modifier, heading, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m233838t(Modifier modifier, TripsPricingAndRewardsSuccessResponse.Heading heading, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233837s(modifier, heading, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m233839u(Modifier modifier, final TripsPricingAndRewardsSuccessResponse.OneKeyMessageContent oneKeyMessageContent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        EnumC52076d enumC52076dM213519a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(320317008);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(oneKeyMessageContent) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(320317008, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.OneKeyContentSection (TripsPricingAndRewardsSuccessComponent.kt:253)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUIOneKeyMessage tripsUIOneKeyMessage = oneKeyMessageContent.getTripsUIOneKeyMessage();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            modifier3 = modifier4;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier4, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), "TripsPricingRewardsOneKeyContentSection");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(28730855);
            for (TripsUIOneKeyMessage.OneKeyContent oneKeyContent : tripsUIOneKeyMessage.m27289b()) {
                interfaceC3048aMo12172C.mo12271u(28732515);
                EgdsStylizedTextFragment egdsStylizedTextFragment = oneKeyContent.getEgdsStylizedTextFragment();
                TripsUIOneKeyMessage tripsUIOneKeyMessage2 = tripsUIOneKeyMessage;
                String text = egdsStylizedTextFragment.getText();
                tn3 weight = egdsStylizedTextFragment.getWeight();
                if (weight == null || (enumC52076dM213519a = C68038n.m213519a(weight)) == null) {
                    enumC52076dM213519a = EnumC52076d.f208149f;
                }
                C18465v0.m46468a(text, new AbstractC52073a.b(enumC52076dM213519a, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "TripsPricingRewardsOneKeyContent"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
                tripsUIOneKeyMessage = tripsUIOneKeyMessage2;
            }
            final TripsUIOneKeyMessage tripsUIOneKeyMessage3 = tripsUIOneKeyMessage;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-572220072);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIOneKeyMessage3) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tu2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74161g0.m233840v(tripsUIOneKeyMessage3, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233841w(modifier3, oneKeyMessageContent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m233840v(TripsUIOneKeyMessage tripsUIOneKeyMessage, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsUIOneKeyMessage.getAnalytics().getTripsUIClickstreamAnalytics();
        interfaceC74590v.track(C74163h0.m233845a(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m233841w(Modifier modifier, TripsPricingAndRewardsSuccessResponse.OneKeyMessageContent oneKeyMessageContent, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233839u(modifier, oneKeyMessageContent, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m233842x(Modifier modifier, final List<TripsPricingAndRewardsSuccessResponse.PaymentDetailMessage> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        FontWeight fontWeightM213520b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1979052215);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1979052215, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.PaymentDetailMessageSection (TripsPricingAndRewardsSuccessComponent.kt:226)");
            }
            C81400d.a aVar = new C81400d.a(0, 1, null);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EgdsStylizedTextFragment egdsStylizedTextFragment = ((TripsPricingAndRewardsSuccessResponse.PaymentDetailMessage) it.next()).getEgdsStylizedTextFragment();
                tn3 weight = egdsStylizedTextFragment.getWeight();
                if (weight == null || (fontWeightM213520b = C68038n.m213520b(weight)) == null) {
                    fontWeightM213520b = C68038n.m213520b(tn3.f201665h);
                }
                int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, fontWeightM213520b, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.m257448g(egdsStylizedTextFragment.getText());
                    aVar.m257448g(" ");
                    Unit unit = Unit.f159932a;
                } finally {
                    aVar.m257453l(iM257456o);
                }
            }
            modifier3 = modifier4;
            C18465v0.m46469b(aVar.m257458q(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(modifier4, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "TripsPricingRewardsPaymentDetailMessageSection"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233843y(modifier3, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m233843y(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233842x(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m233844z(Modifier modifier, @NotNull final TripsPricingAndRewardsSuccessResponse tripPricingAndRewardsSuccessResponse, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(tripPricingAndRewardsSuccessResponse, "tripPricingAndRewardsSuccessResponse");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-353861851);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripPricingAndRewardsSuccessResponse) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-353861851, i18, -1, "com.eg.shareduicomponents.trips.itemdetails.pricingAndRewards.PricingAndRewardsSuccessComponent (TripsPricingAndRewardsSuccessComponent.kt:82)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsPricingAndRewardsSuccessResponse.ImpressionAnalytics impressionAnalytics = tripPricingAndRewardsSuccessResponse.getImpressionAnalytics();
            final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = impressionAnalytics != null ? impressionAnalytics.getTripsUIClickstreamAnalytics() : null;
            interfaceC3048aMo12172C.mo12271u(-1894321090);
            if (tripsUIClickstreamAnalytics != null) {
                interfaceC3048aMo12172C.mo12271u(-2066082626);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(tripsUIClickstreamAnalytics);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tu2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74161g0.m233803B(tracking, tripsUIClickstreamAnalytics);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(modifier4, null, false, 3, null), 0.0f, 1, null), "TripsPricingRewardsSuccessComponent");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
            TripsPricingAndRewardsSuccessResponse.Divider divider = tripPricingAndRewardsSuccessResponse.getDivider();
            interfaceC3048aMo12172C.mo12271u(416949996);
            if (divider != null) {
                m233835q(null, divider, gj0.f191728h, interfaceC3048aMo12172C, 384, 1);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7349l(modifier4, c18518c.m48144E5(interfaceC3048aMo12172C, i19), c18518c.m48477u5(interfaceC3048aMo12172C, i19)), "TripsPricingRewardsSuccessContent");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            m233837s(null, tripPricingAndRewardsSuccessResponse.getHeading(), interfaceC3048aMo12172C, 0, 1);
            m233813L(null, tripPricingAndRewardsSuccessResponse.m27256f(), interfaceC3048aMo12172C, 0, 1);
            List<TripsPricingAndRewardsSuccessResponse.PaymentDetailMessage> listM27255e = tripPricingAndRewardsSuccessResponse.m27255e();
            interfaceC3048aMo12172C.mo12271u(-1035158157);
            if (listM27255e != null) {
                m233842x(null, listM27255e, interfaceC3048aMo12172C, 0, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18452r.m46347a(C3519q2.m15206a(modifier4, "TripsPricingRewardsContentDivider"), interfaceC3048aMo12172C, 0);
            TripsPricingAndRewardsSuccessResponse.OneKeyMessageContent oneKeyMessageContent = tripPricingAndRewardsSuccessResponse.getOneKeyMessageContent();
            interfaceC3048aMo12172C.mo12271u(-1035148597);
            if (oneKeyMessageContent != null) {
                m233839u(null, oneKeyMessageContent, interfaceC3048aMo12172C, 0, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            m233804C(null, tripPricingAndRewardsSuccessResponse.m27257g(), navAction, interfaceC3048aMo12172C, i18 & 896, 1);
            interfaceC3048aMo12172C.mo12244l();
            TripsPricingAndRewardsSuccessResponse.Divider divider2 = tripPricingAndRewardsSuccessResponse.getDivider();
            interfaceC3048aMo12172C.mo12271u(416987119);
            if (divider2 != null) {
                m233835q(null, divider2, gj0.f191727g, interfaceC3048aMo12172C, 384, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74161g0.m233802A(modifier3, tripPricingAndRewardsSuccessResponse, navAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
