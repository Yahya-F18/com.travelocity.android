package et2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import i50.TripsUIMessagingCard;
import i50.TripsUIMessagingLinkActionCard;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import s72.C68032h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import t50.TripsUiLinkAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: BabyQuipExploreSlimCard.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Li50/k;", "exploreSlimCard", "", "accessibilityText", "Lkotlin/Function1;", "", "", "onClick", "i", "(Landroidx/compose/ui/Modifier;Li50/k;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "n", "(Li50/k;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/ui/Modifier;Li50/k;Landroidx/compose/runtime/a;II)V", "", "resource", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "q", "(Landroidx/compose/ui/Modifier;ILcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: et2.g0 */
/* loaded from: classes2.dex */
public final class C25632g0 {

    /* compiled from: BabyQuipExploreSlimCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: et2.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIMessagingLinkActionCard f92657d;

        public a(TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard) {
            this.f92657d = tripsUIMessagingLinkActionCard;
        }

        /* renamed from: a */
        public final void m76214a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1983417193, i14, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipExploreSlimCard.<anonymous> (BabyQuipExploreSlimCard.kt:75)");
            }
            C25632g0.m76207n(this.f92657d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m76214a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m76202i(Modifier modifier, @NotNull final TripsUIMessagingLinkActionCard exploreSlimCard, final String str, @NotNull final Function1<? super Boolean, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(exploreSlimCard, "exploreSlimCard");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1863541448);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(exploreSlimCard) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1863541448, i16, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipExploreSlimCard (BabyQuipExploreSlimCard.kt:47)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1659661648);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(exploreSlimCard) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: et2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25632g0.m76203j(exploreSlimCard, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(modifier3, "BabyQuipCarouselExploreSlimCard"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1659643989);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: et2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25632g0.m76204k(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O2);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(-1983417193, true, new a(exploreSlimCard), interfaceC3048aMo12172C, 54)), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            interfaceC3048aMo12172C.mo12271u(-1659628033);
            boolean zMo12203Q2 = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(exploreSlimCard) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: et2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25632g0.m76205l(onClick, exploreSlimCard, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM241495c, (Function0) objMo12199O3, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25632g0.m76206m(modifier3, exploreSlimCard, str, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m76203j(TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent;
        TripsUIMessagingLinkActionCard.Analytics analytics = tripsUIMessagingLinkActionCard.getAnalytics();
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = analytics != null ? analytics.getTripsUIClickstreamAnalytics() : null;
        if (tripsUIClickstreamAnalytics != null && (clickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent()) != null && (tripsUIEGClickstreamEvent = clickstreamEvent.getTripsUIEGClickstreamEvent()) != null) {
            interfaceC74590v.track(C25634h0.m76218d(tripsUIEGClickstreamEvent), tripsUIClickstreamAnalytics.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m76204k(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        if (str != null) {
            C77035t.m241632d0(clearAndSetSemantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m76205l(Function1 function1, TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent;
        TripsUiLinkAction tripsUiLinkAction;
        TripsUiLinkAction.Analytics analytics;
        function1.invoke(Boolean.TRUE);
        TripsUIMessagingLinkActionCard.Link link = tripsUIMessagingLinkActionCard.getLink();
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = (link == null || (tripsUiLinkAction = link.getTripsUiLinkAction()) == null || (analytics = tripsUiLinkAction.getAnalytics()) == null) ? null : analytics.getTripsUIClickstreamAnalytics();
        if (tripsUIClickstreamAnalytics != null && (clickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent()) != null && (tripsUIEGClickstreamEvent = clickstreamEvent.getTripsUIEGClickstreamEvent()) != null) {
            interfaceC74590v.track(C25634h0.m76219e(tripsUIEGClickstreamEvent), tripsUIClickstreamAnalytics.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m76206m(Modifier modifier, TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76202i(modifier, tripsUIMessagingLinkActionCard, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m76207n(@NotNull final TripsUIMessagingLinkActionCard exploreSlimCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(exploreSlimCard, "exploreSlimCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1608874166);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(exploreSlimCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1608874166, i15, -1, "com.eg.shareduicomponents.trips.babyquip.SlimCardContent (BabyQuipExploreSlimCard.kt:97)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(845814865);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: et2.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25632g0.m76208o((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), false, null, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            TripsUIMessagingCard.Icon icon = exploreSlimCard.getTripsUIMessagingCard().getIcon();
            Icon icon2 = (icon == null || (uIGraphicFragment = icon.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
            interfaceC3048aMo12172C.mo12271u(599286651);
            if (icon2 != null) {
                Integer numM195972m = C62963h.m195972m(icon2.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(599288315);
                if (numM195972m != null) {
                    m76210q(C1998d1.m7348k(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), numM195972m.intValue(), icon2, interfaceC3048aMo12172C, 0, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            Icon icon3 = null;
            m76212s(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), exploreSlimCard, interfaceC3048aMo12172C, (i15 << 3) & 112, 0);
            TripsUIMessagingLinkActionCard.TrailingIcon trailingIcon = exploreSlimCard.getTrailingIcon();
            if (trailingIcon != null) {
                icon3 = trailingIcon.getIcon();
            }
            interfaceC3048aMo12172C.mo12271u(599300257);
            if (icon3 != null) {
                Integer numM195972m2 = C62963h.m195972m(icon3.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(599301921);
                if (numM195972m2 != null) {
                    m76210q(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), numM195972m2.intValue(), icon3, interfaceC3048aMo12172C, 0, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25632g0.m76209p(exploreSlimCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m76208o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m76209p(TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76207n(tripsUIMessagingLinkActionCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m76210q(Modifier modifier, final int i14, @NotNull final Icon icon, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-786834795);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-786834795, i17, -1, "com.eg.shareduicomponents.trips.babyquip.SlimCardIcon (BabyQuipExploreSlimCard.kt:172)");
            }
            C18470y.m46501b(C71326e.m223049c(i14, interfaceC3048aMo12172C, (i17 >> 3) & 14), C68031g.m213507b(icon.getSize()), C3519q2.m15206a(modifier, "BabyQuipCarouselExploreSlimCardIcon"), icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25632g0.m76211r(modifier2, i14, icon, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m76211r(Modifier modifier, int i14, Icon icon, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m76210q(modifier, i14, icon, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m76212s(Modifier modifier, @NotNull final TripsUIMessagingLinkActionCard exploreSlimCard, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(exploreSlimCard, "exploreSlimCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2069164011);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(exploreSlimCard) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2069164011, i16, -1, "com.eg.shareduicomponents.trips.babyquip.SlimCardText (BabyQuipExploreSlimCard.kt:137)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(modifier3, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            Modifier modifier4 = modifier3;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18465v0.m46468a(exploreSlimCard.getTripsUIMessagingCard().getPrimary(), new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(companion3, "BabyQuipCarouselExploreSlimCardLabel"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<String> listM99869c = exploreSlimCard.getTripsUIMessagingCard().m99869c();
            interfaceC3048aMo12172C.mo12271u(1148663712);
            if (listM99869c != null) {
                Iterator<T> it = listM99869c.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "BabyQuipCarouselExploreSlimCardDates"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25632g0.m76213t(modifier2, exploreSlimCard, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m76213t(Modifier modifier, TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76212s(modifier, tripsUIMessagingLinkActionCard, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
