package zi1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fh1.C27278c;
import fh1.C27282g;
import fh1.C27285j;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yi1.ActivityCardHtml;
import yi1.ActivityCardText;
import yi1.CardTextContent;
import yi1.StaticDetailsContent;

/* compiled from: ActivityStaticDetailCard.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lyi1/q;", "item", "", "b", "(Lyi1/q;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zi1.p */
/* loaded from: classes18.dex */
public final class C87468p {
    /* renamed from: b */
    public static final void m274781b(@NotNull final StaticDetailsContent item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(174085635);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(174085635, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.ActivityStaticDetailCardComponent (ActivityStaticDetailCard.kt:12)");
            }
            ActivityCardHtml activityCardHtmlContent = item.getActivityCardHtmlContent();
            interfaceC3048aMo12172C.mo12271u(283162893);
            if (activityCardHtmlContent != null) {
                C27278c.m81104b(activityCardHtmlContent, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityCardText activityCardTextContentFragment = item.getActivityCardTextContentFragment();
            interfaceC3048aMo12172C.mo12271u(283166553);
            if (activityCardTextContentFragment != null) {
                C27282g.m81112b(activityCardTextContentFragment, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            CardTextContent activityCardTextListContent = item.getActivityCardTextListContent();
            if (activityCardTextListContent != null) {
                C27285j.m81118c(new CardTextContent(activityCardTextListContent.getCardTextListContent()), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zi1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87468p.m274782c(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m274782c(StaticDetailsContent staticDetailsContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274781b(staticDetailsContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
