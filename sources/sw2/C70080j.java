package sw2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import au2.C5425f;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21585p;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import ja0.TripsUIOpenInviteToTripSheetAction;
import ja0.TripsUITripListCardFloatingActionButton;
import ja0.TripsUITripListFullBleedImageCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.InterfaceC46486m0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import rt2.C65974h;
import sb3.EnumC68178c;
import t50.TripsFloatingButton;
import ta2.C72049a;
import va2.C77517d;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: TripListItemCard.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\"\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 \" \u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 \"\u0018\u0010*\u001a\u00020'*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lja0/y;", "card", "", "aspectRation", "", "s", "(Landroidx/compose/ui/Modifier;Lja0/y;FLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/f1;", "cardPadding", "w", "(Landroidx/compose/foundation/layout/f1;Lja0/y;Landroidx/compose/runtime/a;I)V", "j", "(Landroidx/compose/ui/Modifier;Lja0/y;Landroidx/compose/runtime/a;I)V", "", "Lja0/t;", "floatingButtons", "o", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lt50/y;", "button", "Lja0/o;", "action", "l", "(Lt50/y;Lja0/o;Landroidx/compose/runtime/a;I)V", "Lge/r7;", "badge", "q", "(Landroidx/compose/ui/Modifier;Lge/r7;Landroidx/compose/runtime/a;I)V", "Lma/m0;", "B", "(Lja0/y;)Ljava/util/List;", "secondaries", "A", "productBadges", "z", "floatingActions", "Lja0/y$c;", "", "C", "(Lja0/y$c;)Ljava/lang/String;", "url", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sw2.j */
/* loaded from: classes2.dex */
public final class C70080j {

    /* compiled from: TripListItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sw2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUITripListFullBleedImageCard f280605d;

        public a(TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
            this.f280605d = tripsUITripListFullBleedImageCard;
        }

        /* renamed from: a */
        public final void m218691a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1197752450, i14, -1, "com.eg.shareduicomponents.trips.tripList.CardContent.<anonymous>.<anonymous> (TripListItemCard.kt:159)");
            }
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "TripListItemCard_TripTitle"), new EGDSTypographyAttributes(this.f280605d.getPrimaryText(), null, false, null, null, 0, 62, null), AbstractC52077e.e.f208193b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.e.f208202k << 6), 0);
            Iterator it = C70080j.m218663B(this.f280605d).iterator();
            while (it.hasNext()) {
                C5425f.m25140f((InterfaceC46486m0) it.next(), C3519q2.m15206a(Modifier.INSTANCE, "TripListItemCard_EnrichedText"), interfaceC3048a, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218691a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripListItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw2.j$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUITripListFullBleedImageCard f280606d;

        /* compiled from: TripListItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sw2.j$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2006f1 f280607d;

            /* renamed from: e */
            public final /* synthetic */ TripsUITripListFullBleedImageCard f280608e;

            public a(InterfaceC2006f1 interfaceC2006f1, TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
                this.f280607d = interfaceC2006f1;
                this.f280608e = tripsUITripListFullBleedImageCard;
            }

            /* renamed from: a */
            public final void m218693a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(856280749, i14, -1, "com.eg.shareduicomponents.trips.tripList.TripListItemCard.<anonymous>.<anonymous> (TripListItemCard.kt:110)");
                }
                C70080j.m218687w(this.f280607d, this.f280608e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m218693a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
            this.f280606d = tripsUITripListFullBleedImageCard;
        }

        /* renamed from: a */
        public final void m218692a(InterfaceC2006f1 cardPadding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Image image;
            Intrinsics.checkNotNullParameter(cardPadding, "cardPadding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(cardPadding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1401260435, i15, -1, "com.eg.shareduicomponents.trips.tripList.TripListItemCard.<anonymous> (TripListItemCard.kt:103)");
            }
            TripsUITripListFullBleedImageCard.Background background = this.f280606d.getBackground();
            String strM120543g = (background == null || (image = background.getImage()) == null) ? null : image.m120543g();
            if (strM120543g == null) {
                strM120543g = "";
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C3519q2.m15206a(C77517d.m243247d(Modifier.INSTANCE, C72049a.m224845b(AbstractC3154b0.INSTANCE, C77517d.m243245b(interfaceC3048a, 0)), 0.0f, 0, 6, null), "TripListItemCard_Image"), null, null, EnumC62199a.f247576m, null, null, 0, false, null, null, null, C76975c.m241308e(856280749, true, new a(cardPadding, this.f280606d), interfaceC3048a, 54), interfaceC3048a, 24576, 384, 4076);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m218692a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final List<EgdsStandardBadge> m218662A(TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
        List<TripsUITripListFullBleedImageCard.ProductType> listM108712i = tripsUITripListFullBleedImageCard.m108712i();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM108712i, 10));
        Iterator<T> it = listM108712i.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUITripListFullBleedImageCard.ProductType) it.next()).getEgdsStandardBadge());
        }
        return arrayList;
    }

    /* renamed from: B */
    public static final List<InterfaceC46486m0> m218663B(TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
        List<TripsUITripListFullBleedImageCard.EnrichedSecondariesText> listM108708e = tripsUITripListFullBleedImageCard.m108708e();
        ArrayList arrayList = new ArrayList();
        for (TripsUITripListFullBleedImageCard.EnrichedSecondariesText enrichedSecondariesText : listM108708e) {
            InterfaceC46486m0 enrichedSecondaryGroup = enrichedSecondariesText.getTripsUIEnrichedSecondary().getEnrichedSecondaryGroup() != null ? enrichedSecondariesText.getTripsUIEnrichedSecondary().getEnrichedSecondaryGroup() : enrichedSecondariesText.getTripsUIEnrichedSecondary().getTripsTruncatedText() != null ? enrichedSecondariesText.getTripsUIEnrichedSecondary().getTripsTruncatedText() : enrichedSecondariesText.getTripsUIEnrichedSecondary().getEgdsPlainText() != null ? enrichedSecondariesText.getTripsUIEnrichedSecondary().getEgdsPlainText() : enrichedSecondariesText.getTripsUIEnrichedSecondary().getEgdsGraphicText() != null ? enrichedSecondariesText.getTripsUIEnrichedSecondary().getEgdsGraphicText() : null;
            if (enrichedSecondaryGroup != null) {
                arrayList.add(enrichedSecondaryGroup);
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public static final String m218664C(TripsUITripListFullBleedImageCard.CardAction cardAction) {
        return cardAction.getTripsUILinkAction().getResource().getUri().getValue();
    }

    /* renamed from: j */
    public static final void m218674j(@NotNull final Modifier modifier, @NotNull final TripsUITripListFullBleedImageCard card, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(916167500);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(card) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(916167500, i15, -1, "com.eg.shareduicomponents.trips.tripList.CardContent (TripListItemCard.kt:146)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "TripListItemCard_Content");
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
            Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "TripListItemCard_ProductTypeBadges");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(661723491);
            Iterator<T> it = m218662A(card).iterator();
            while (it.hasNext()) {
                C35325f.m105605c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), (EgdsStandardBadge) it.next(), null, interfaceC3048aMo12172C, 0, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C53482q.m167585a(C21585p.m63423d().m167645d(C21571b.m63344a(interfaceC3048aMo12172C, 0)), C76975c.m241308e(1197752450, true, new a(card), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70080j.m218675k(modifier, card, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m218675k(Modifier modifier, TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218674j(modifier, tripsUITripListFullBleedImageCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m218676l(@NotNull TripsFloatingButton button, final TripsUIOpenInviteToTripSheetAction tripsUIOpenInviteToTripSheetAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final TripsFloatingButton tripsFloatingButton;
        String primary;
        Icon icon;
        Intrinsics.checkNotNullParameter(button, "button");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1788649375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(button) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripsFloatingButton = button;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1788649375, i15, -1, "com.eg.shareduicomponents.trips.tripList.FloatingButton (TripListItemCard.kt:190)");
            }
            TripsFloatingButton.Icon icon2 = button.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1186946769);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC82436f leading = (numM195972m == null || !((primary = button.getPrimary()) == null || StringsKt.m130339n0(primary))) ? numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null) : AbstractC82436f.d.f340245d : new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null);
            AbstractC82441k.Overlay overlay = new AbstractC82441k.Overlay(EnumC82438h.f340259m);
            interfaceC3048aMo12172C.mo12271u(1186959696);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sw2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70080j.m218677m();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            tripsFloatingButton = button;
            C65974h.m207025h(tripsFloatingButton, overlay, leading, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 3120, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70080j.m218678n(tripsFloatingButton, tripsUIOpenInviteToTripSheetAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m218677m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m218678n(TripsFloatingButton tripsFloatingButton, TripsUIOpenInviteToTripSheetAction tripsUIOpenInviteToTripSheetAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218676l(tripsFloatingButton, tripsUIOpenInviteToTripSheetAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m218679o(@NotNull final Modifier modifier, @NotNull final List<TripsUITripListCardFloatingActionButton> floatingButtons, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(floatingButtons, "floatingButtons");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1076017039);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(floatingButtons) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1076017039, i15, -1, "com.eg.shareduicomponents.trips.tripList.FloatingButtons (TripListItemCard.kt:177)");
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
            interfaceC3048aMo12172C.mo12271u(-2075069530);
            for (TripsUITripListCardFloatingActionButton tripsUITripListCardFloatingActionButton : floatingButtons) {
                m218676l(tripsUITripListCardFloatingActionButton.getButton().getTripsFloatingButton(), tripsUITripListCardFloatingActionButton.getAction().getTripsUIFloatingButtonAction().getTripsUIOpenInviteToTripSheetAction(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70080j.m218680p(modifier, floatingButtons, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m218680p(Modifier modifier, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218679o(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m218681q(final Modifier modifier, EgdsStandardBadge egdsStandardBadge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EgdsStandardBadge egdsStandardBadge2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1259494831);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsStandardBadge2 = egdsStandardBadge;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1259494831, i15, -1, "com.eg.shareduicomponents.trips.tripList.TripBadge (TripListItemCard.kt:210)");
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
            egdsStandardBadge2 = egdsStandardBadge;
            C35325f.m105605c(null, egdsStandardBadge2, null, interfaceC3048aMo12172C, i15 & 112, 5);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70080j.m218682r(modifier, egdsStandardBadge2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m218682r(Modifier modifier, EgdsStandardBadge egdsStandardBadge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218681q(modifier, egdsStandardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m218683s(@NotNull final Modifier modifier, @NotNull final TripsUITripListFullBleedImageCard card, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1726643477);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(card) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1726643477, i15, -1, "com.eg.shareduicomponents.trips.tripList.TripListItemCard (TripListItemCard.kt:81)");
            }
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7455b = C2012h.m7455b(C1998d1.m7352o(modifier, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 3, null), f14, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(-735192136);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sw2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C70080j.m218684t(card, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7455b, false, (Function1) objMo12199O, 1, null);
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            interfaceC3048aMo12172C.mo12271u(-735184816);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC80867b) | interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sw2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C70080j.m218685u(interfaceC80867b, card);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, modifierM241498f, (Function0) objMo12199O2, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(1401260435, true, new b(card), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70080j.m218686v(modifier, card, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m218684t(TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, tripsUITripListFullBleedImageCard.getAccessibilityText());
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241666u0(semantics, "TripListItemCard");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m218685u(InterfaceC80867b interfaceC80867b, TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
        interfaceC80867b.navigate(new InterfaceC80868c.e(m218664C(tripsUITripListFullBleedImageCard.getCardAction()), false, false, false, false, 30, null));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m218686v(Modifier modifier, TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218683s(modifier, tripsUITripListFullBleedImageCard, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m218687w(@NotNull final InterfaceC2006f1 cardPadding, @NotNull final TripsUITripListFullBleedImageCard card, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(cardPadding, "cardPadding");
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1253548800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(cardPadding) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(card) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1253548800, i15, -1, "com.eg.shareduicomponents.trips.tripList.TripListItemCardContent (TripListItemCard.kt:120)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, cardPadding);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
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
            TripsUITripListFullBleedImageCard.Badge badge = card.getBadge();
            EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
            interfaceC3048aMo12172C.mo12271u(1161197134);
            if (egdsStandardBadge != null) {
                m218681q(C3519q2.m15206a(C1998d1.m7352o(c2024l.mo7508d(companion, companion2.m12812o()), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripListItemCard_Badge"), egdsStandardBadge, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<TripsUITripListCardFloatingActionButton> listM218690z = m218690z(card);
            interfaceC3048aMo12172C.mo12271u(1161206504);
            if (listM218690z != null) {
                m218679o(C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12811n()), "TripListItemCard_FloatingButtonList"), listM218690z, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m218674j(c2024l.mo7508d(companion, companion2.m12801d()), card, interfaceC3048aMo12172C, i15 & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C70080j.m218688x(cardPadding, card, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m218688x(InterfaceC2006f1 interfaceC2006f1, TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218687w(interfaceC2006f1, tripsUITripListFullBleedImageCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final List<TripsUITripListCardFloatingActionButton> m218690z(TripsUITripListFullBleedImageCard tripsUITripListFullBleedImageCard) {
        List<TripsUITripListFullBleedImageCard.FloatingButton> listM108709f = tripsUITripListFullBleedImageCard.m108709f();
        if (listM108709f == null) {
            return null;
        }
        List<TripsUITripListFullBleedImageCard.FloatingButton> list = listM108709f;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUITripListFullBleedImageCard.FloatingButton) it.next()).getTripsUITripListCardFloatingActionButton());
        }
        return arrayList;
    }
}
