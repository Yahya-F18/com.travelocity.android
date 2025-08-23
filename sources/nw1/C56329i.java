package nw1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.C88662h0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p551qt.UniversalProfileCallPhoneNumberActionFragment;
import p551qt.UniversalProfileShowSheetActionFragment;
import rz2.C66903q;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfileRedirectAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: HelpAndFeedbackCards.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnw1/a;", "cardData", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "", "", "onCardClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnw1/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "", "Lqt/f$a;", "analyticsMap", PhoneLaunchActivity.TAG, "(Lnw1/a;Ltz2/v;Ljava/util/Map;)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nw1.i */
/* loaded from: classes18.dex */
public final class C56329i {
    /* renamed from: c */
    public static final void m175514c(@NotNull final CardData cardData, @NotNull final Modifier modifier, @NotNull final Function2<? super String, ? super String, Unit> onCardClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1773636126);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1773636126, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.helpfeedbackcomponents.HelpFeedbackCard (HelpAndFeedbackCards.kt:25)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ProfileStandardMessagingCard card = cardData.getCard();
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12271u(607594754);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(cardData) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nw1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56329i.m175515d(cardData, tracking, onCardClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88662h0.m278579m(card, modifierM7573h, null, null, interfaceC2006f1M7338a, fM48120B5, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nw1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56329i.m175516e(cardData, modifier, onCardClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m175515d(CardData cardData, InterfaceC74590v interfaceC74590v, Function2 function2) {
        List<UniversalProfileCallPhoneNumberActionFragment.Analytic> listM196195a;
        UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;
        UniversalProfileCallPhoneNumberActionFragment callPhoneAction = cardData.getCallPhoneAction();
        LinkedHashMap linkedHashMap = null;
        if (callPhoneAction != null && (listM196195a = callPhoneAction.m196195a()) != null) {
            List<UniversalProfileCallPhoneNumberActionFragment.Analytic> list = listM196195a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (UniversalProfileCallPhoneNumberActionFragment.Analytic analytic : list) {
                Pair pairM122991a = TuplesKt.m122991a((analytic == null || (universalProfileInteractionAnalyticEvent = analytic.getUniversalProfileInteractionAnalyticEvent()) == null) ? null : universalProfileInteractionAnalyticEvent.getEventName(), analytic);
                linkedHashMap2.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            linkedHashMap = linkedHashMap2;
        }
        m175517f(cardData, interfaceC74590v, linkedHashMap);
        function2.invoke(cardData.getLink(), cardData.getInput());
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m175516e(CardData cardData, Modifier modifier, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175514c(cardData, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m175517f(CardData cardData, InterfaceC74590v interfaceC74590v, Map<String, UniversalProfileCallPhoneNumberActionFragment.Analytic> map) {
        if (!Intrinsics.m123810e(cardData.getType(), Constants.BRAND_CALL)) {
            UniversalProfileRedirectAction action = cardData.getAction();
            C88643b.m278525a(action != null ? C56326f.m175509a(action) : null, interfaceC74590v);
        } else if (cardData.getSheetData() != null) {
            UniversalProfileShowSheetActionFragment showSheetAction = cardData.getShowSheetAction();
            C88643b.m278529e(showSheetAction != null ? C56326f.m175511c(showSheetAction) : null, interfaceC74590v);
        } else {
            UniversalProfileCallPhoneNumberActionFragment callPhoneAction = cardData.getCallPhoneAction();
            C88643b.m278529e(callPhoneAction != null ? C56326f.m175510b(callPhoneAction, map, "user_account_card.selected") : null, interfaceC74590v);
            C88643b.m278529e(callPhoneAction != null ? C56326f.m175510b(callPhoneAction, map, "call.initiated") : null, interfaceC74590v);
        }
    }
}
