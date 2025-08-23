package vw2;

import androidx.view.AbstractC4086d1;
import gd0.TripsUIOverviewTabs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIOverviewTabsViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvw2/j;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lgd0/a;", "tripsUIOverviewTabs", "Lvw2/b;", "p3", "(Lgd0/a;)Lvw2/b;", "", "tabId", "", "tabIndex", "", "q3", "(Ljava/lang/String;Ljava/lang/Integer;)V", "d", "Lgd0/a;", "getTabs", "()Lgd0/a;", "setTabs", "(Lgd0/a;)V", "tabs", "value", "e", "Lvw2/b;", "o3", "()Lvw2/b;", "selectedTab", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vw2.j */
/* loaded from: classes2.dex */
public final class C78487j extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public TripsUIOverviewTabs tabs;

    /* renamed from: e, reason: from kotlin metadata */
    public Tab selectedTab;

    /* renamed from: r3 */
    public static /* synthetic */ void m246407r3(C78487j c78487j, String str, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        if ((i14 & 2) != 0) {
            num = null;
        }
        c78487j.m246410q3(str, num);
    }

    /* renamed from: o3, reason: from getter */
    public final Tab getSelectedTab() {
        return this.selectedTab;
    }

    @NotNull
    /* renamed from: p3 */
    public final Tab m246409p3(@NotNull TripsUIOverviewTabs tripsUIOverviewTabs) {
        Intrinsics.checkNotNullParameter(tripsUIOverviewTabs, "tripsUIOverviewTabs");
        this.tabs = tripsUIOverviewTabs;
        m246407r3(this, tripsUIOverviewTabs.getSelectedTabId(), null, 2, null);
        return C78488k.m246411a(tripsUIOverviewTabs, tripsUIOverviewTabs.getSelectedTabId());
    }

    /* renamed from: q3 */
    public final void m246410q3(String tabId, Integer tabIndex) {
        TripsUIOverviewTabs tripsUIOverviewTabs = this.tabs;
        if (tripsUIOverviewTabs == null) {
            return;
        }
        this.selectedTab = tabId != null ? C78488k.m246411a(tripsUIOverviewTabs, tabId) : tabIndex != null ? C78488k.m246412b(tripsUIOverviewTabs, tabIndex.intValue()) : null;
    }
}
