package xw1;

import ax1.AllDestinationFilterPillData;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicTriggerPill;
import ge.EgdsPillCommonFields;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p319ih.InsightsFilterStandardLinkOption;
import p319ih.InsightsSortAndFilters;
import yw1.AllDestinationBottomSheetData;
import yw1.AllDestinationFilterGroup;

/* compiled from: AllDestinationFilterResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lih/a2$d;", "Lax1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lih/a2$d;)Lax1/a;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw1.a */
/* loaded from: classes18.dex */
public final class C84262a {
    @NotNull
    /* renamed from: a */
    public static final AllDestinationFilterPillData m265162a(@NotNull InsightsSortAndFilters.QuickFilter quickFilter) {
        InsightsFilterStandardLinkOption.Link link;
        Icon icon;
        Intrinsics.checkNotNullParameter(quickFilter, "<this>");
        String primary = quickFilter.getPill().getEgdsBasicTriggerPill().getEgdsPillCommonFields().getPrimary();
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        EgdsPillCommonFields.Icon icon2 = quickFilter.getPill().getEgdsBasicTriggerPill().getEgdsPillCommonFields().getIcon();
        String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
        String accessibility = quickFilter.getPill().getEgdsBasicTriggerPill().getEgdsPillCommonFields().getAccessibility();
        boolean selected = quickFilter.getPill().getEgdsBasicTriggerPill().getEgdsPillCommonFields().getSelected();
        EgdsBasicTriggerPill.SelectAnalytics selectAnalytics = quickFilter.getPill().getEgdsBasicTriggerPill().getSelectAnalytics();
        ClientSideAnalytics clientSideAnalytics = selectAnalytics != null ? selectAnalytics.getClientSideAnalytics() : null;
        boolean z14 = !quickFilter.getPill().getEgdsBasicTriggerPill().getEgdsPillCommonFields().getDisabled();
        String title = quickFilter.getToolbar().getEgdsDialogToolbar().getTitle();
        List<InsightsSortAndFilters.Field> listM102812a = quickFilter.m102812a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM102812a, 10));
        for (InsightsSortAndFilters.Field field : listM102812a) {
            String primary2 = field.getPrimary();
            List<InsightsSortAndFilters.Option> listM102806a = field.m102806a();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM102806a.iterator();
            while (it.hasNext()) {
                InsightsFilterStandardLinkOption insightsFilterStandardLinkOption = ((InsightsSortAndFilters.Option) it.next()).getInsightsFilterStandardLinkOption();
                EgdsStandardLink egdsStandardLink = (insightsFilterStandardLinkOption == null || (link = insightsFilterStandardLinkOption.getLink()) == null) ? null : link.getEgdsStandardLink();
                if (egdsStandardLink != null) {
                    arrayList2.add(egdsStandardLink);
                }
            }
            arrayList.add(new AllDestinationFilterGroup(primary2, arrayList2));
        }
        return new AllDestinationFilterPillData(str, token, new AllDestinationBottomSheetData(title, arrayList), clientSideAnalytics, selected, accessibility, z14);
    }
}
