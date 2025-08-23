package tw2;

import a60.TripsUITab;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import wc0.TripsUIListTabs;

/* compiled from: TripListTabsViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ltw2/i;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lwc0/a;", "tabs", "", "o3", "(Lwc0/a;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "p3", "(ILwc0/a;)V", "Law3/e0;", "Ltw2/b;", "d", "Law3/e0;", "_selectedTab", "Law3/s0;", "e", "Law3/s0;", "getSelectedTab", "()Law3/s0;", "selectedTab", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw2.i */
/* loaded from: classes2.dex */
public final class C74318i extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SelectedTab> _selectedTab;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<SelectedTab> selectedTab;

    public C74318i() {
        InterfaceC5597e0<SelectedTab> interfaceC5597e0M25784a = C5629u0.m25784a(new SelectedTab(0, ""));
        this._selectedTab = interfaceC5597e0M25784a;
        this.selectedTab = interfaceC5597e0M25784a;
    }

    @NotNull
    public final InterfaceC5625s0<SelectedTab> getSelectedTab() {
        return this.selectedTab;
    }

    /* renamed from: o3 */
    public final void m234109o3(@NotNull TripsUIListTabs tabs) {
        TripsUITab tripsUITab;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Iterator<TripsUIListTabs.Tab> it = tabs.m249522b().iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            } else if (Intrinsics.m123810e(it.next().getTripsUITab().getTabId(), tabs.getSelectedTabId())) {
                break;
            } else {
                i14++;
            }
        }
        int iM123969g = C41123b.m123969g(i14, 0);
        TripsUIListTabs.Tab tab = (TripsUIListTabs.Tab) CollectionsKt.m123365x0(tabs.m249522b(), iM123969g);
        String name = (tab == null || (tripsUITab = tab.getTripsUITab()) == null) ? null : tripsUITab.getName();
        if (name == null) {
            name = "";
        }
        this._selectedTab.setValue(new SelectedTab(iM123969g, name));
    }

    /* renamed from: p3 */
    public final void m234110p3(int index, @NotNull TripsUIListTabs tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Integer numValueOf = Integer.valueOf(index);
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue >= tabs.m249522b().size()) {
            numValueOf = null;
        }
        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
        this._selectedTab.setValue(new SelectedTab(iIntValue2, tabs.m249522b().get(iIntValue2).getTripsUITab().getName()));
    }
}
