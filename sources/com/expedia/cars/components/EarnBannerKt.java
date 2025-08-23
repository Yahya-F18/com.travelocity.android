package com.expedia.cars.components;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.details.Mark;
import com.expedia.cars.data.details.OfferBadge;
import com.expedia.cars.utils.CarConstants;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import nj2.C55303r;
import org.jetbrains.annotations.NotNull;
import p655uw.OneKeyStandardMessagingCard;
import p658v0.C76975c;
import sb3.EnumC68178c;

/* compiled from: EarnBanner.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/data/details/OfferBadge;", "offerBadge", "", "OneKeyEarnBanner", "(Lcom/expedia/cars/data/details/OfferBadge;Landroidx/compose/runtime/a;I)V", "", "id", "appendMarkPrefixIfMissing", "(Ljava/lang/String;)Ljava/lang/String;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EarnBannerKt {
    public static final void OneKeyEarnBanner(@NotNull final OfferBadge offerBadge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String theme;
        Intrinsics.checkNotNullParameter(offerBadge, "offerBadge");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1077213862);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offerBadge) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1077213862, i15, -1, "com.expedia.cars.components.OneKeyEarnBanner (EarnBanner.kt:13)");
            }
            String theme2 = offerBadge.getTheme();
            if (theme2 == null || StringsKt.m130339n0(theme2)) {
                theme = null;
            } else {
                theme = offerBadge.getTheme();
                Intrinsics.m123812g(theme);
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(1003747506, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.EarnBannerKt.OneKeyEarnBanner.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1003747506, i16, -1, "com.expedia.cars.components.OneKeyEarnBanner.<anonymous> (EarnBanner.kt:18)");
                    }
                    Mark mark = offerBadge.getMark();
                    C55303r.m172095u(new OneKeyStandardMessagingCard(offerBadge.getText(), null, new OneKeyStandardMessagingCard.Graphic("", null, new OneKeyStandardMessagingCard.OnMark("mark", EarnBannerKt.appendMarkPrefixIfMissing(mark != null ? mark.getId() : null)), null), null, null, null, theme, null), null, EnumC68178c.f272728e, null, null, interfaceC3048a2, 384, 26);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.n7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EarnBannerKt.OneKeyEarnBanner$lambda$0(offerBadge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyEarnBanner$lambda$0(OfferBadge offerBadge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        OneKeyEarnBanner(offerBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String appendMarkPrefixIfMissing(String str) {
        if (str == null || C41405k.m130413P(str, CarConstants.KEY_MARK, false, 2, null)) {
            return str == null ? "" : str;
        }
        return CarConstants.KEY_MARK + str;
    }
}
