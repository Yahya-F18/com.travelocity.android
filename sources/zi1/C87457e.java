package zi1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yi1.ActivityItenaryCardContent;
import yi1.HopOffContent;
import yi1.MultiDayContent;
import yi1.StandardContent;

/* compiled from: ActivityItineraryCard.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lyi1/d;", "itineraryCardContent", "", "b", "(Lyi1/d;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zi1.e */
/* loaded from: classes18.dex */
public final class C87457e {
    /* renamed from: b */
    public static final void m274757b(@NotNull final ActivityItenaryCardContent itineraryCardContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(itineraryCardContent, "itineraryCardContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1555597427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(itineraryCardContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1555597427, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityItineraryCard (ActivityItineraryCard.kt:8)");
            }
            StandardContent standardContentFragment = itineraryCardContent.getStandardContentFragment();
            interfaceC3048aMo12172C.mo12271u(631622998);
            if (standardContentFragment != null) {
                C87463k.m274768c(standardContentFragment, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            HopOffContent hopOffContentFragment = itineraryCardContent.getHopOffContentFragment();
            interfaceC3048aMo12172C.mo12271u(631626745);
            if (hopOffContentFragment != null) {
                C87455c.m274751c(hopOffContentFragment, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            MultiDayContent multiDayContentFragment = itineraryCardContent.getMultiDayContentFragment();
            if (multiDayContentFragment != null) {
                C87460h.m274761c(multiDayContentFragment, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zi1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87457e.m274758c(itineraryCardContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m274758c(ActivityItenaryCardContent activityItenaryCardContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274757b(activityItenaryCardContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
