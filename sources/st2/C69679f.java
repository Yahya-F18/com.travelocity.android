package st2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p773yd.TripContextualCardCarousel;
import p773yd.TripsContextualMessagingCard;
import t50.TripsMessagingCard;
import wt2.InterfaceC80868c;

/* compiled from: TripsCarouselMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", "Lyd/a$b;", "messageCardItemsList", "", "pageIndex", "currentlyVisiblePageIndex", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: st2.f */
/* loaded from: classes2.dex */
public final class C69679f {
    /* renamed from: c */
    public static final void m217557c(@NotNull final List<TripContextualCardCarousel.Content> messageCardItemsList, final int i14, final int i15, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(messageCardItemsList, "messageCardItemsList");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1992400937);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(messageCardItemsList) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1992400937, i17, -1, "com.eg.shareduicomponents.trips.common.container.TripsCarouselMessagingCard (TripsCarouselMessagingCard.kt:21)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C42759h c42759hM134760k = C42759h.m134760k(c18518c.m48144E5(interfaceC3048aMo12172C, i18));
            c42759hM134760k.m134769v();
            if (i14 != 0) {
                c42759hM134760k = null;
            }
            interfaceC3048aMo12172C.mo12271u(-529582884);
            float fM48461s5 = c42759hM134760k == null ? c18518c.m48461s5(interfaceC3048aMo12172C, i18) : c42759hM134760k.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            C42759h c42759hM134760k2 = C42759h.m134760k(c18518c.m48144E5(interfaceC3048aMo12172C, i18));
            c42759hM134760k2.m134769v();
            if (i14 != messageCardItemsList.size() - 1) {
                c42759hM134760k2 = null;
            }
            interfaceC3048aMo12172C.mo12271u(-529579776);
            float fM48461s52 = c42759hM134760k2 == null ? c18518c.m48461s5(interfaceC3048aMo12172C, i18) : c42759hM134760k2.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            final String accessibility = messageCardItemsList.get(i14).getTripsContextualMessagingCard().getCard().getTripsMessagingCard().getAccessibility();
            String heading = messageCardItemsList.get(i14).getTripsContextualMessagingCard().getCard().getTripsMessagingCard().getHeading();
            String message = messageCardItemsList.get(i14).getTripsContextualMessagingCard().getCard().getTripsMessagingCard().getMessage();
            List<TripsContextualMessagingCard.Action> listM267898a = messageCardItemsList.get(i14).getTripsContextualMessagingCard().m267898a();
            TripsMessagingCard.Graphic graphic = messageCardItemsList.get(i14).getTripsContextualMessagingCard().getCard().getTripsMessagingCard().getGraphic();
            TripsMessagingCard.Analytics analytics = messageCardItemsList.get(i14).getTripsContextualMessagingCard().getCard().getTripsMessagingCard().getAnalytics();
            TripsMessagingCard.ImpressionAnalytics impressionAnalytics = messageCardItemsList.get(i14).getTripsContextualMessagingCard().getCard().getTripsMessagingCard().getImpressionAnalytics();
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7571f(C1998d1.m7352o(Modifier.INSTANCE, fM48461s5, 0.0f, fM48461s52, 0.0f, 10, null), 0.0f, 1, null), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(-529533849);
            boolean zMo12268t = ((i17 & 112) == 32) | ((i17 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(accessibility);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: st2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69679f.m217558d(i14, i15, accessibility, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C69680f0.m217613l0(heading, message, graphic, analytics, impressionAnalytics, listM267898a, C77028m.m241497e(modifierM6657c, true, (Function1) objMo12199O), navAction, interfaceC3048aMo12172C, (i17 << 12) & 29360128, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69679f.m217559e(messageCardItemsList, i14, i15, navAction, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m217558d(int i14, int i15, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        boolean z14 = i14 == i15;
        C77035t.m241640h0(semantics, z14);
        if (!z14) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m217559e(List list, int i14, int i15, Function1 function1, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m217557c(list, i14, i15, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }
}
