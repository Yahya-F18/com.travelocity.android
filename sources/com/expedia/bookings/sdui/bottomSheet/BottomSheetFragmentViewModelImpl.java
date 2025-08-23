package com.expedia.bookings.sdui.bottomSheet;

import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsBottomMenu;
import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import com.expedia.bookings.sdui.factory.TripsMenuItemFactory;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: BottomSheetFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR$\u0010\u0012\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0015\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00100\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModel;", "Lcom/expedia/bookings/sdui/factory/TripsMenuItemFactory;", "menuItemFactory", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsMenuItemFactory;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "", "bottomSheetJson", "", "setupBottomSheet", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/sdui/factory/TripsMenuItemFactory;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Landroidx/lifecycle/j0;", "", "Lj23/d;", "_listItems", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "listItems", "Landroidx/lifecycle/e0;", "getListItems", "()Landroidx/lifecycle/e0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BottomSheetFragmentViewModelImpl extends BottomSheetFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<List<AbstractC36062d<?>>> _listItems;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final AbstractC4088e0<List<AbstractC36062d<?>>> listItems;

    @NotNull
    private final TripsMenuItemFactory menuItemFactory;

    public BottomSheetFragmentViewModelImpl(@NotNull TripsMenuItemFactory menuItemFactory, @NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(menuItemFactory, "menuItemFactory");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.menuItemFactory = menuItemFactory;
        this.analyticsLogger = analyticsLogger;
        C4103j0<List<AbstractC36062d<?>>> c4103j0 = new C4103j0<>();
        this._listItems = c4103j0;
        this.listItems = c4103j0;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.BottomSheetFragmentViewModel
    @NotNull
    public AbstractC4088e0<List<AbstractC36062d<?>>> getListItems() {
        return this.listItems;
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.BottomSheetFragmentViewModel
    public void setupBottomSheet(@NotNull String bottomSheetJson) {
        Intrinsics.checkNotNullParameter(bottomSheetJson, "bottomSheetJson");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        SDUITripsBottomMenu sDUITripsBottomMenu = (SDUITripsBottomMenu) companion.mo175548b(SDUITripsBottomMenu.INSTANCE.serializer(), bottomSheetJson);
        C4103j0<List<AbstractC36062d<?>>> c4103j0 = this._listItems;
        List<SDUITripsMenuItem> items = sDUITripsBottomMenu.getItems();
        TripsMenuItemFactory tripsMenuItemFactory = this.menuItemFactory;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(tripsMenuItemFactory.create((SDUITripsMenuItem) it.next()));
        }
        c4103j0.mo18675p(arrayList);
        SDUIAnalytics trackingAnalytics = sDUITripsBottomMenu.getTrackingAnalytics();
        if (trackingAnalytics != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, trackingAnalytics, null, 2, null);
        }
    }
}
