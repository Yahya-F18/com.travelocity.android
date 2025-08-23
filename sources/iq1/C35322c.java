package iq1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsLoyaltyBadge;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import s72.C68039o;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import wc3.AbstractC79166b;

/* compiled from: EGDSLoyaltyBadge.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/d5;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lge/d5;Landroidx/compose/runtime/a;II)V", "Lwc3/b;", PhoneLaunchActivity.TAG, "(Lge/d5;Landroidx/compose/runtime/a;I)Lwc3/b;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iq1.c */
/* loaded from: classes18.dex */
public final class C35322c {
    /* renamed from: c */
    public static final void m105599c(final Modifier modifier, @NotNull final EgdsLoyaltyBadge data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2145444265);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2145444265, i16, -1, "com.eg.shareduicomponents.common.composable.egds.badge.EGDSLoyaltyBadge (EGDSLoyaltyBadge.kt:25)");
            }
            if (data.getText() == null && data.getGraphic() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq1.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35322c.m105600d(modifier, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C7810a.m32195a(new AbstractC77610d.Loyalty(C68039o.m213530j(data.getTheme()), C68039o.m213521a(data.getSize(), EnumC77608b.f316457k)), C3519q2.m15206a(modifier, "EGDSLoyaltyBadge"), data.getText(), m105602f(data, interfaceC3048aMo12172C, (i16 >> 3) & 14), data.getAccessibility(), interfaceC3048aMo12172C, AbstractC77610d.Loyalty.f316501e | (AbstractC79166b.f326105c << 9), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: iq1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35322c.m105601e(modifier, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m105600d(Modifier modifier, EgdsLoyaltyBadge egdsLoyaltyBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105599c(modifier, egdsLoyaltyBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m105601e(Modifier modifier, EgdsLoyaltyBadge egdsLoyaltyBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105599c(modifier, egdsLoyaltyBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final AbstractC79166b m105602f(@NotNull EgdsLoyaltyBadge egdsLoyaltyBadge, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsLoyaltyBadge.OnIcon onIcon;
        Icon icon;
        EgdsLoyaltyBadge.OnIcon onIcon2;
        Icon icon2;
        EgdsLoyaltyBadge.OnMark onMark;
        Mark mark;
        EgdsLoyaltyBadge.OnMark onMark2;
        Mark mark2;
        Intrinsics.checkNotNullParameter(egdsLoyaltyBadge, "<this>");
        interfaceC3048a.mo12271u(-1148109944);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1148109944, i14, -1, "com.eg.shareduicomponents.common.composable.egds.badge.getGraphicResource (EGDSLoyaltyBadge.kt:46)");
        }
        EgdsLoyaltyBadge.Graphic graphic = egdsLoyaltyBadge.getGraphic();
        AbstractC79166b aVar = null;
        description = null;
        description = null;
        String description = null;
        aVar = null;
        description = null;
        description = null;
        String description2 = null;
        aVar = null;
        if ((graphic != null ? graphic.getOnMark() : null) != null) {
            interfaceC3048a.mo12271u(1047962479);
            EgdsLoyaltyBadge.Graphic graphic2 = egdsLoyaltyBadge.getGraphic();
            String token = (graphic2 == null || (onMark2 = graphic2.getOnMark()) == null || (mark2 = onMark2.getMark()) == null) ? null : mark2.getToken();
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EgdsLoyaltyBadge.Graphic graphic3 = egdsLoyaltyBadge.getGraphic();
                if (graphic3 != null && (onMark = graphic3.getOnMark()) != null && (mark = onMark.getMark()) != null) {
                    description = mark.getDescription();
                }
                aVar = new AbstractC79166b.b(iIntValue, description);
            }
            interfaceC3048a.mo12262r();
        } else {
            EgdsLoyaltyBadge.Graphic graphic4 = egdsLoyaltyBadge.getGraphic();
            if ((graphic4 != null ? graphic4.getOnIcon() : null) != null) {
                interfaceC3048a.mo12271u(1048260079);
                EgdsLoyaltyBadge.Graphic graphic5 = egdsLoyaltyBadge.getGraphic();
                String token2 = (graphic5 == null || (onIcon2 = graphic5.getOnIcon()) == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getToken();
                Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
                if (numM195972m2 != null) {
                    int iIntValue2 = numM195972m2.intValue();
                    EgdsLoyaltyBadge.Graphic graphic6 = egdsLoyaltyBadge.getGraphic();
                    if (graphic6 != null && (onIcon = graphic6.getOnIcon()) != null && (icon = onIcon.getIcon()) != null) {
                        description2 = icon.getDescription();
                    }
                    aVar = new AbstractC79166b.a(iIntValue2, null, description2, 2, null);
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1048521316);
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
