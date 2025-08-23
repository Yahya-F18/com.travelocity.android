package rw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.IconFragment;
import re.UiGraphicFragment;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import u90.TripsUIItineraryExploreMoreItem;
import wt2.C80871f;
import wt2.InterfaceC80867b;

/* compiled from: TripsUIItineraryCarouselExploreItemCard.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u0012\u001a\u00020\u000f*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\n*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lu90/a4;", "tripsUIItineraryExploreMoreItem", "", "h", "(Lu90/a4;Landroidx/compose/runtime/a;I)V", "Lwt2/b;", "navigator", "k", "(Lu90/a4;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Lu90/a4$a;", "", "u", "(Lu90/a4$a;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "Lu90/a4$b;", "Lke/l;", "s", "(Lu90/a4$b;)Lke/l;", "analytics", "r", "(Lu90/a4$b;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lre/kx;", "t", "(Lu90/a4;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw2.h */
/* loaded from: classes2.dex */
public final class C66160h {

    /* compiled from: TripsUIItineraryCarouselExploreItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryExploreMoreItem f265644d;

        public a(TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem) {
            this.f265644d = tripsUIItineraryExploreMoreItem;
        }

        /* renamed from: a */
        public final void m207453a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1505251268, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryCarouselExploreItemCard.<anonymous> (TripsUIItineraryCarouselExploreItemCard.kt:64)");
            }
            C66160h.m207442k(this.f265644d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207453a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m207439h(@NotNull final TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUIItineraryExploreMoreItem, "tripsUIItineraryExploreMoreItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-11877941);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryExploreMoreItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-11877941, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryCarouselExploreItemCard (TripsUIItineraryCarouselExploreItemCard.kt:49)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(C3519q2.m15206a(Modifier.INSTANCE, "TripsItineraryCarouselExploreItemCard"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7557A = C2043r1.m7557A(C1998d1.m7350m(modifierM7569d, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i16), 1, null), c18518c.m48167H4(interfaceC3048aMo12172C, i16));
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1505251268, true, new a(tripsUIItineraryExploreMoreItem), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null);
            interfaceC3048aMo12172C.mo12271u(1869359741);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rw2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C66160h.m207440i();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM7557A, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66160h.m207441j(tripsUIItineraryExploreMoreItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m207440i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m207441j(TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207439h(tripsUIItineraryExploreMoreItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0328  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m207442k(final u90.TripsUIItineraryExploreMoreItem r30, wt2.InterfaceC80867b r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rw2.C66160h.m207442k(u90.a4, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m207443l(TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM207449r = m207449r(tripsUIItineraryExploreMoreItem.getButtonAction());
        if (strM207449r == null) {
            strM207449r = "";
        }
        C77035t.m241632d0(semantics, strM207449r);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m207444m(InterfaceC74590v interfaceC74590v, TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem, InterfaceC80867b interfaceC80867b) {
        C68042r.m213549l(interfaceC74590v, m207450s(tripsUIItineraryExploreMoreItem.getButtonAction()));
        interfaceC80867b.navigate(C80871f.m255877h(tripsUIItineraryExploreMoreItem.getButtonAction().getUiLinkAction()));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m207445n(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m207446o(TripsUIItineraryExploreMoreItem.SecondaryText secondaryText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = secondaryText.getTripsEGDSPlainText().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m207447p(TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207442k(tripsUIItineraryExploreMoreItem, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final String m207449r(TripsUIItineraryExploreMoreItem.ButtonAction buttonAction) {
        return buttonAction.getUiLinkAction().getAccessibility();
    }

    /* renamed from: s */
    public static final ClientSideAnalytics m207450s(TripsUIItineraryExploreMoreItem.ButtonAction buttonAction) {
        return buttonAction.getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: t */
    public static final IconFragment m207451t(TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem) {
        UiGraphicFragment.OnIcon onIcon = tripsUIItineraryExploreMoreItem.getGraphic().getUiGraphicFragment().getOnIcon();
        if (onIcon != null) {
            return onIcon.getIconFragment();
        }
        return null;
    }

    /* renamed from: u */
    public static final String m207452u(TripsUIItineraryExploreMoreItem.Button button) {
        return button.getTripsUISecondaryButton().getTripsUIButton().getPrimary();
    }
}
