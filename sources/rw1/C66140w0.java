package rw1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.C88662h0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileRedirectAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: SettingsCommon.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\u00020\u0007*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "Lrw1/a;", "cards", "", "tag", "Lkotlin/Function1;", "", "onCardClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/layout/q;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw1.w0 */
/* loaded from: classes18.dex */
public final class C66140w0 {
    /* renamed from: c */
    public static final void m207410c(@NotNull final InterfaceC2039q interfaceC2039q, @NotNull final List<CardData> cards, @NotNull final String tag, @NotNull final Function1<? super String, Unit> onCardClick, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC2039q interfaceC2039q2 = interfaceC2039q;
        Intrinsics.checkNotNullParameter(interfaceC2039q2, "<this>");
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1100422421);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(interfaceC2039q2) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cards) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tag) ? 256 : 128;
        }
        int i16 = 2048;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardClick) ? 2048 : 1024;
        }
        int i17 = i15;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1100422421, i17, -1, "com.eg.shareduicomponents.customerprofile.settings.Cards (SettingsCommon.kt:18)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            int i18 = 0;
            for (Object obj : cards) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    C41063f.m123537x();
                }
                final CardData cardData = (CardData) obj;
                ProfileStandardMessagingCard card = cardData.getCard();
                Modifier modifierM7571f = C2043r1.m7571f(InterfaceC2039q.m7546b(interfaceC2039q2, C3519q2.m15206a(Modifier.INSTANCE, tag + "_" + i18), 1.0f, false, 2, null), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(610107778);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(cardData) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i17 & 7168) == i16);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: rw1.u0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C66140w0.m207411d(cardData, tracking, onCardClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C88662h0.m278579m(card, modifierM7571f, null, null, null, 0.0f, (Function0) objMo12199O, interfaceC3048a3, 0, 60);
                i16 = i16;
                tracking = tracking;
                i17 = i17;
                interfaceC3048aMo12172C = interfaceC3048a3;
                i18 = i19;
                interfaceC2039q2 = interfaceC2039q;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C66140w0.m207412e(interfaceC2039q, cards, tag, onCardClick, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m207411d(CardData cardData, InterfaceC74590v interfaceC74590v, Function1 function1) {
        UniversalProfileRedirectAction action = cardData != null ? cardData.getAction() : null;
        C88643b.m278525a(action != null ? C66144y0.m207423c(action) : null, interfaceC74590v);
        function1.invoke(cardData.getLink());
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m207412e(InterfaceC2039q interfaceC2039q, List list, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207410c(interfaceC2039q, list, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
