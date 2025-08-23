package pw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.C5508g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import e60.TripsUIBookedItemCard;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p307i2.C33529t;
import pw2.C61493w4;
import s72.C68042r;
import t50.TripsUIEnrichedSecondary;
import tv2.AbstractC74249l0;
import tv2.C74240h;
import tv2.C74269v0;
import tz2.InterfaceC74590v;
import u90.TripsUIBookableItineraryItemCard;
import u90.TripsUIItineraryItem;
import u90.TripsUIItinerarySection;

/* compiled from: TripsUIItineraryCard.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aK\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001e\b\u0002\u0010\b\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lu90/x5$a;", "fragment", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "onSignals", "Ltz2/v;", "tracking", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lu90/x5$a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lt50/r2;", "", "g", "(Lt50/r2;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.w4 */
/* loaded from: classes2.dex */
public final class C61493w4 {

    /* compiled from: TripsUIItineraryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.w4$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItinerarySection.SectionItem f244490d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f244491e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f244492f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsUIItinerarySection.SectionItem sectionItem, InterfaceC74590v interfaceC74590v, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f244490d = sectionItem;
            this.f244491e = interfaceC74590v;
            this.f244492f = function1;
        }

        /* renamed from: h */
        public static final Unit m192035h(InterfaceC74590v interfaceC74590v, TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard, Function1 function1, boolean z14) {
            C68042r.m213549l(interfaceC74590v, tripsUIBookableItineraryItemCard.getSaveToggle().getTripsUIItineraryItemSaveToggle().getToggle().getTripsUIFavoriteToggle().getAnalytics().getClientSideAnalytics());
            function1.invoke(C41062e.m123518e(new C74240h(C74269v0.m234039a(z14, tripsUIBookableItineraryItemCard.getSaveToggle().getTripsUIItineraryItemSaveToggle()))));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m192036g(InterfaceC3048a interfaceC3048a, int i14) {
            TripsUIItineraryItem.Card card;
            TripsUIItineraryItem.Card card2;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1740769969, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryCard.<anonymous> (TripsUIItineraryCard.kt:48)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48120B5(interfaceC3048a2, i15), c18518c.m48517z5(interfaceC3048a2, i15), c18518c.m48120B5(interfaceC3048a2, i15), c18518c.m48120B5(interfaceC3048a2, i15));
            TripsUIItinerarySection.SectionItem sectionItem = this.f244490d;
            final InterfaceC74590v interfaceC74590v = this.f244491e;
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f244492f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7351n);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUIItineraryItem tripsUIItineraryItem = sectionItem.getTripsUIItinerarySectionItem().getTripsUIItineraryItem();
            TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard = null;
            List<TripsUIItineraryItem.EnrichedSecondary> listM236012c = tripsUIItineraryItem != null ? tripsUIItineraryItem.m236012c() : null;
            interfaceC3048a2.mo12271u(-784979767);
            if (listM236012c != null) {
                Iterator<T> it = listM236012c.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a(C61493w4.m192033g(((TripsUIItineraryItem.EnrichedSecondary) it.next()).getTripsUIEnrichedSecondary()), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripItinerarySecondary"), C33529t.INSTANCE.m99605c(), 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 3072, 48);
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            interfaceC3048a2.mo12262r();
            TripsUIItineraryItem tripsUIItineraryItem2 = sectionItem.getTripsUIItinerarySectionItem().getTripsUIItineraryItem();
            TripsUIBookedItemCard tripsUIBookedItemCard = (tripsUIItineraryItem2 == null || (card2 = tripsUIItineraryItem2.getCard()) == null) ? null : card2.getTripsUIBookedItemCard();
            interfaceC3048a2.mo12271u(-784960019);
            if (tripsUIBookedItemCard != null) {
                C5508g1.m25387C(tripsUIBookedItemCard, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            TripsUIItineraryItem tripsUIItineraryItem3 = sectionItem.getTripsUIItinerarySectionItem().getTripsUIItineraryItem();
            if (tripsUIItineraryItem3 != null && (card = tripsUIItineraryItem3.getCard()) != null) {
                tripsUIBookableItineraryItemCard = card.getTripsUIBookableItineraryItemCard();
            }
            final TripsUIBookableItineraryItemCard tripsUIBookableItineraryItemCard2 = tripsUIBookableItineraryItemCard;
            interfaceC3048a2.mo12271u(-784951725);
            if (tripsUIBookableItineraryItemCard2 != null) {
                interfaceC3048a2.mo12271u(-1880824303);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12203Q(tripsUIBookableItineraryItemCard2) | interfaceC3048a2.mo12268t(function1);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pw2.v4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61493w4.a.m192035h(interfaceC74590v, tripsUIBookableItineraryItemCard2, function1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C61504y3.m192053q(tripsUIBookableItineraryItemCard2, null, (Function1) objMo12199O, null, null, interfaceC3048a2, 0, 26);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192036g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192029c(@org.jetbrains.annotations.NotNull final u90.TripsUIItinerarySection.SectionItem r22, androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r24, tz2.InterfaceC74590v r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61493w4.m192029c(u90.x5$a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m192030d(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m192031e(TripsUIItinerarySection.SectionItem sectionItem, Modifier modifier, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192029c(sectionItem, modifier, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final String m192033g(TripsUIEnrichedSecondary tripsUIEnrichedSecondary) {
        return tripsUIEnrichedSecondary.getEgdsGraphicText() != null ? tripsUIEnrichedSecondary.getEgdsGraphicText().getText() : tripsUIEnrichedSecondary.getEgdsPlainText() != null ? tripsUIEnrichedSecondary.getEgdsPlainText().getText() : tripsUIEnrichedSecondary.getTripsTruncatedText() != null ? tripsUIEnrichedSecondary.getTripsTruncatedText().getText() : "";
    }
}
