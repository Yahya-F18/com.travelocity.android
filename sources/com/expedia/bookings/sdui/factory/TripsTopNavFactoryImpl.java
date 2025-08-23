package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsToolbar;
import com.expedia.bookings.data.sdui.trips.SDUITripsToolbarActions;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewHeader;
import com.expedia.bookings.sdui.TripsTopViewNavigationViewModel;
import com.expedia.bookings.sdui.navigation.TripsNavButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: TripsTopNavFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTopNavFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;", "rightActionItemFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "iconFactory", "<init>", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "headerView", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "fallbackNavIcon", "Lx43/k;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;)Lx43/k;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsTopNavFactoryImpl implements TripsTopNavFactory {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final DrawableResIdHolderFactory iconFactory;

    @NotNull
    private final TripsTopNavRightActionItemFactory rightActionItemFactory;

    public TripsTopNavFactoryImpl(@NotNull AnalyticsLogger analyticsLogger, @NotNull TripsTopNavRightActionItemFactory rightActionItemFactory, @NotNull DrawableResIdHolderFactory iconFactory) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(rightActionItemFactory, "rightActionItemFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        this.analyticsLogger = analyticsLogger;
        this.rightActionItemFactory = rightActionItemFactory;
        this.iconFactory = iconFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsTopNavFactory
    @NotNull
    public InterfaceViewOnClickListenerC81572k create(SDUITripsViewHeader headerView, DrawableResource.ResIdHolder fallbackNavIcon) {
        TripsNavButton tripsNavButton;
        SDUITripsAction action;
        String secondary;
        SDUITripsToolbar toolbar;
        SDUITripsToolbarActions actions;
        SDUIIcon icon;
        DrawableResource.ResIdHolder resIdHolderCreate;
        SDUITripsToolbar toolbar2;
        SDUITripsToolbarActions actions2;
        SDUIButton primary;
        ArrayList arrayList = null;
        SDUITripsButton button = (headerView == null || (toolbar2 = headerView.getToolbar()) == null || (actions2 = toolbar2.getActions()) == null || (primary = actions2.getPrimary()) == null) ? null : primary.getButton();
        if (button != null && (icon = button.getIcon()) != null && (resIdHolderCreate = this.iconFactory.create(icon)) != null) {
            fallbackNavIcon = resIdHolderCreate;
        }
        List<SDUIButton> secondaries = (headerView == null || (toolbar = headerView.getToolbar()) == null || (actions = toolbar.getActions()) == null) ? null : actions.getSecondaries();
        String primary2 = headerView != null ? headerView.getPrimary() : null;
        String strM1 = (headerView == null || (secondary = headerView.getSecondary()) == null) ? null : StringsKt.m130338m1(secondary, "\n", null, 2, null);
        if (fallbackNavIcon != null) {
            tripsNavButton = new TripsNavButton(fallbackNavIcon, (button == null || (action = button.getAction()) == null) ? null : action.getAnalytics());
        } else {
            tripsNavButton = null;
        }
        if (secondaries != null) {
            List<SDUIButton> list = secondaries;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.rightActionItemFactory.create(((SDUIButton) it.next()).getButton()));
            }
        }
        return new TripsTopViewNavigationViewModel(primary2, strM1, arrayList, tripsNavButton, this.analyticsLogger);
    }
}
