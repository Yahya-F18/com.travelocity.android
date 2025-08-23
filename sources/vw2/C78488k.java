package vw2;

import a60.TripsUITab;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gd0.TripsUIOverviewTabs;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIOverviewTabsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lgd0/a;", "", "tabId", "Lvw2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgd0/a;Ljava/lang/String;)Lvw2/b;", "", "tabIndex", "b", "(Lgd0/a;I)Lvw2/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vw2.k */
/* loaded from: classes2.dex */
public final class C78488k {
    @NotNull
    /* renamed from: a */
    public static final Tab m246411a(@NotNull TripsUIOverviewTabs tripsUIOverviewTabs, String str) {
        Intrinsics.checkNotNullParameter(tripsUIOverviewTabs, "<this>");
        Iterator<TripsUIOverviewTabs.Tab> it = tripsUIOverviewTabs.m87259b().iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            }
            if (Intrinsics.m123810e(it.next().getTripsUITab().getTabId(), str)) {
                break;
            }
            i14++;
        }
        int iM123974l = C41123b.m123974l(C41123b.m123969g(i14, 0), tripsUIOverviewTabs.m87259b().size() - 1);
        TripsUITab tripsUITab = tripsUIOverviewTabs.m87259b().get(iM123974l).getTripsUITab();
        return new Tab(iM123974l, tripsUITab.getName(), tripsUITab.getTabId());
    }

    @NotNull
    /* renamed from: b */
    public static final Tab m246412b(@NotNull TripsUIOverviewTabs tripsUIOverviewTabs, int i14) {
        Intrinsics.checkNotNullParameter(tripsUIOverviewTabs, "<this>");
        int iM123979q = C41123b.m123979q(i14, 0, tripsUIOverviewTabs.m87259b().size() - 1);
        TripsUITab tripsUITab = tripsUIOverviewTabs.m87259b().get(iM123979q).getTripsUITab();
        return new Tab(iM123979q, tripsUITab.getName(), tripsUITab.getTabId());
    }
}
