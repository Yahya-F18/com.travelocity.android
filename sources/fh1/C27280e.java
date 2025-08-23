package fh1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import li1.LXOverviewColumn;
import li1.LXRowContent;
import org.jetbrains.annotations.NotNull;
import uk.ActivityCardHtmlContentFragment;
import uk.ActivityCardTextListContentFragment;
import xi1.C83019a;
import yi1.ActivityCardHtml;
import yi1.CardTextContent;

/* compiled from: ActivityCardSectionContent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "Lli1/b;", "overviewColumn", "", "b", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh1.e */
/* loaded from: classes18.dex */
public final class C27280e {
    /* renamed from: b */
    public static final void m81109b(@NotNull final List<LXOverviewColumn> overviewColumn, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(overviewColumn, "overviewColumn");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(573196526);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(overviewColumn) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(573196526, i15, -1, "com.eg.shareduicomponents.activities.lx.common.ActivityCardSectionContent (ActivityCardSectionContent.kt:8)");
            }
            List<LXOverviewColumn> list = overviewColumn;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (LXOverviewColumn lXOverviewColumn : list) {
                interfaceC3048aMo12172C.mo12271u(-1739165394);
                List<LXRowContent> listM138437a = lXOverviewColumn.m138437a();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM138437a, 10));
                for (LXRowContent lXRowContent : listM138437a) {
                    interfaceC3048aMo12172C.mo12271u(-1739164270);
                    ActivityCardHtmlContentFragment htmlContent = lXRowContent.getHtmlContent();
                    Unit unit = null;
                    ActivityCardHtml activityCardHtmlM262095b = htmlContent != null ? C83019a.m262095b(htmlContent) : null;
                    interfaceC3048aMo12172C.mo12271u(-1739162176);
                    if (activityCardHtmlM262095b != null) {
                        C27278c.m81104b(activityCardHtmlM262095b, interfaceC3048aMo12172C, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1739159142);
                    ActivityCardTextListContentFragment textListContent = lXRowContent.getTextListContent();
                    CardTextContent cardTextContentM262094a = textListContent != null ? C83019a.m262094a(textListContent) : null;
                    interfaceC3048aMo12172C.mo12271u(-1739155932);
                    if (cardTextContentM262094a != null) {
                        C27285j.m81118c(cardTextContentM262094a, interfaceC3048aMo12172C, 0);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList2.add(unit);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(arrayList2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fh1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27280e.m81110c(overviewColumn, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m81110c(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81109b(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
