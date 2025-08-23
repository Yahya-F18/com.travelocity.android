package nv2;

import android.content.Context;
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
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsGraphicText;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qq1.C62928j;
import s72.C68036l;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import t50.TripsTruncatedText;
import t50.TripsUiLinkAction;
import v80.TripItemRideShareOffersSuccess;
import v80.TripsUIIconText;
import v80.TripsUITripItemRideShareOfferCard;
import v80.TripsUITripItemRideShareOfferPrimary;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;

/* compiled from: RideShareOfferCard.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0011\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lv80/a$b;", "offerCard", "", "l", "(Lv80/a$b;Landroidx/compose/runtime/a;I)V", "Lv80/y;", "o", "(Lv80/y;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "w", "(Landroidx/compose/ui/Modifier;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "", "Lv80/y$d;", "list", "s", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lv80/f0;", "tripsUITripItemRideShareOfferPrimary", "q", "(Lv80/f0;Landroidx/compose/runtime/a;I)V", "Lt50/r0;", "tripsTruncatedText", "y", "(Lt50/r0;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nv2.t */
/* loaded from: classes2.dex */
public final class C56307t {

    /* compiled from: RideShareOfferCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nv2.t$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripItemRideShareOffersSuccess.OfferCard f223238d;

        public a(TripItemRideShareOffersSuccess.OfferCard offerCard) {
            this.f223238d = offerCard;
        }

        /* renamed from: a */
        public final void m175458a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(975544050, i14, -1, "com.eg.shareduicomponents.trips.rideshare.RideShareOfferCard.<anonymous> (RideShareOfferCard.kt:58)");
            }
            C56307t.m175446o(this.f223238d.getTripsUITripItemRideShareOfferCard(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m175458a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m175429A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m175430B(TripsTruncatedText tripsTruncatedText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175456y(tripsTruncatedText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m175443l(@NotNull final TripItemRideShareOffersSuccess.OfferCard offerCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(offerCard, "offerCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1051534845);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offerCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1051534845, i15, -1, "com.eg.shareduicomponents.trips.rideshare.RideShareOfferCard (RideShareOfferCard.kt:46)");
            }
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "tripsUIRidesharingItemCard"), 0.0f, 1, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(975544050, true, new a(offerCard), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null);
            interfaceC3048aMo12172C.mo12271u(-179580921);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC80867b) | interfaceC3048aMo12172C.mo12203Q(offerCard);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nv2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56307t.m175444m(interfaceC80867b, offerCard);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM7573h, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56307t.m175445n(offerCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m175444m(InterfaceC80867b interfaceC80867b, TripItemRideShareOffersSuccess.OfferCard offerCard) {
        TripsUiLinkAction tripsUiLinkAction = offerCard.getTripsUITripItemRideShareOfferCard().getAction().getTripsUiLinkAction();
        interfaceC80867b.navigate(new InterfaceC80868c.e(tripsUiLinkAction.getResource().getUri().getValue(), C80871f.m255876g(tripsUiLinkAction.getTarget()), false, true, false, 20, null));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m175445n(TripItemRideShareOffersSuccess.OfferCard offerCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175443l(offerCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m175446o(final TripsUITripItemRideShareOfferCard tripsUITripItemRideShareOfferCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        C2008g c2008g;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(425911960);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITripItemRideShareOfferCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(425911960, i15, -1, "com.eg.shareduicomponents.trips.rideshare.RideShareOfferCardBody (RideShareOfferCard.kt:77)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            C2008g c2008g2 = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g2.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            UIGraphicFragment.OnIllustration onIllustration = tripsUITripItemRideShareOfferCard.getGraphic().getUIGraphicFragment().getOnIllustration();
            interfaceC3048aMo12172C.mo12271u(-430388221);
            if (onIllustration == null) {
                companion = companion2;
                c2008g = c2008g2;
                i16 = 0;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 14, null);
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "IllustrationGraphic");
                String description = onIllustration.getDescription();
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                companion = companion2;
                i16 = 0;
                c2008g = c2008g2;
                C18399a0.m45666b(remote, modifierM15206a, description, new AbstractC62205g.SizeValue(c18518c.m48508y4(interfaceC3048aMo12172C, i17), c18518c.m48508y4(interfaceC3048aMo12172C, i17), null), null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 48, 0, 8176);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion5 = companion;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion5, 1.0f, false, 2, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7538e, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c2.m48388j4(interfaceC3048aMo12172C, i18)), companion3.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m175448q(tripsUITripItemRideShareOfferCard.getPrimary().getTripsUITripItemRideShareOfferPrimary(), interfaceC3048aMo12172C, i16);
            List<TripsUITripItemRideShareOfferCard.Secondary> listM242839d = tripsUITripItemRideShareOfferCard.m242839d();
            interfaceC3048aMo12172C.mo12271u(-1080788590);
            if (listM242839d != null) {
                m175450s(tripsUITripItemRideShareOfferCard.m242839d(), interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            m175454w(C3519q2.m15206a(companion5, "TrailingIcon"), tripsUITripItemRideShareOfferCard.getTrailingIcon().getIcon(), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56307t.m175447p(tripsUITripItemRideShareOfferCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m175447p(TripsUITripItemRideShareOfferCard tripsUITripItemRideShareOfferCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175446o(tripsUITripItemRideShareOfferCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m175448q(@NotNull final TripsUITripItemRideShareOfferPrimary tripsUITripItemRideShareOfferPrimary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUITripItemRideShareOfferPrimary, "tripsUITripItemRideShareOfferPrimary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1652618322);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITripItemRideShareOfferPrimary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1652618322, i15, -1, "com.eg.shareduicomponents.trips.rideshare.RideShareOfferCardPrimaryIconText (RideShareOfferCard.kt:170)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "primary");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String text = tripsUITripItemRideShareOfferPrimary.getText();
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
            int i16 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(text, dVar, modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            TripsUITripItemRideShareOfferPrimary.IconText iconText = tripsUITripItemRideShareOfferPrimary.getIconText();
            TripsUIIconText tripsUIIconText = iconText != null ? iconText.getTripsUIIconText() : null;
            interfaceC3048aMo12172C.mo12271u(-211104582);
            if (tripsUIIconText != null) {
                C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), tripsUIIconText.getIcon().getIconFragment().getToken()), EnumC59867a.f237975f, null, tripsUIIconText.getIcon().getIconFragment().getDescription(), null, interfaceC3048aMo12172C, 48, 20);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C18465v0.m46468a(tripsUIIconText.getText(), new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56307t.m175449r(tripsUITripItemRideShareOfferPrimary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m175449r(TripsUITripItemRideShareOfferPrimary tripsUITripItemRideShareOfferPrimary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175448q(tripsUITripItemRideShareOfferPrimary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m175450s(final List<TripsUITripItemRideShareOfferCard.Secondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1231486798);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1231486798, i15, -1, "com.eg.shareduicomponents.trips.rideshare.Secondaries (RideShareOfferCard.kt:134)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48388j4(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-1288722585);
            for (TripsUITripItemRideShareOfferCard.Secondary secondary : list) {
                secondary.getTripsUIEnrichedSecondary().getEgdsGraphicText();
                if (secondary.getTripsUIEnrichedSecondary().getEgdsGraphicText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1027302679);
                    float fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(1213793292);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: nv2.o
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C56307t.m175451t((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62928j.m195884k(C77028m.m241497e(companion3, true, (Function1) objMo12199O), fM48517z5, secondary.getTripsUIEnrichedSecondary().getEgdsGraphicText(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 9, 16);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (secondary.getTripsUIEnrichedSecondary().getEgdsPlainText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1026834765);
                    String text = secondary.getTripsUIEnrichedSecondary().getEgdsPlainText().getText();
                    AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(1213812012);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: nv2.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C56307t.m175452u((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18465v0.m46468a(text, cVar, C77028m.m241497e(companion4, true, (Function1) objMo12199O2), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    interfaceC3048aMo12172C.mo12262r();
                } else if (secondary.getTripsUIEnrichedSecondary().getTripsTruncatedText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1026409879);
                    m175456y(secondary.getTripsUIEnrichedSecondary().getTripsTruncatedText(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1026288359);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56307t.m175453v(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m175451t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m175452u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m175453v(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175450s(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m175454w(@NotNull Modifier modifier, @NotNull final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1445451915);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1445451915, i15, -1, "com.eg.shareduicomponents.trips.rideshare.TrailingIcon (RideShareOfferCard.kt:116)");
            }
            int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), icon.getToken());
            interfaceC3048aMo12172C.mo12271u(-1928048245);
            if (iM213517a > 0) {
                modifier2 = modifier;
                C18470y.m46500a(iM213517a, EnumC59867a.f237977h, modifier2, icon.getDescription(), null, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 48, 16);
            } else {
                modifier2 = modifier;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56307t.m175455x(modifier2, icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m175455x(Modifier modifier, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175454w(modifier, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m175456y(final TripsTruncatedText tripsTruncatedText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-489348448);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsTruncatedText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-489348448, i15, -1, "com.eg.shareduicomponents.trips.rideshare.TruncatedSecondaryText (RideShareOfferCard.kt:200)");
            }
            if ((tripsTruncatedText != null ? tripsTruncatedText.getTruncatedTextGraphic() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(-170066852);
                EgdsGraphicText egdsGraphicText = new EgdsGraphicText(tripsTruncatedText.getText(), new EgdsGraphicText.Graphic(tripsTruncatedText.getTruncatedTextGraphic().get__typename(), tripsTruncatedText.getTruncatedTextGraphic().getUIGraphicFragment()), null);
                float fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1657097261);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: nv2.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56307t.m175457z((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62928j.m195883j(C77028m.m241497e(companion, true, (Function1) objMo12199O), fM48517z5, egdsGraphicText, null, C56282b.f223202a.m175400a(), interfaceC3048aMo12172C, 24576, 8);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-169102318);
                String text = tripsTruncatedText != null ? tripsTruncatedText.getText() : null;
                if (text != null) {
                    AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-1579705236);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: nv2.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C56307t.m175429A((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, bVar, C77028m.m241497e(companion2, true, (Function1) objMo12199O2), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56307t.m175430B(tripsTruncatedText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m175457z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }
}
