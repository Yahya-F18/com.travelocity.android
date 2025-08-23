package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import com.expedia.bookings.sdui.TripsEGBottomSheetMenuListItemViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMenuItemToggleFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsMenuItemToggleFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsMenuItemToggleFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "iconFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "menuItem", "Lj23/d;", "", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;)Lj23/d;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsMenuItemToggleFactoryImpl implements TripsMenuItemToggleFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final DrawableResIdHolderFactory iconFactory;

    public TripsMenuItemToggleFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull DrawableResIdHolderFactory iconFactory) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        this.clickListenerFactory = clickListenerFactory;
        this.iconFactory = iconFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsMenuItemToggleFactory
    @NotNull
    public AbstractC36062d<Object> create(@NotNull SDUITripsMenuItem.TripsMenuItemToggle menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        String primary = menuItem.getPrimary();
        SDUIIcon icon = menuItem.getIcon();
        DrawableResource.ResIdHolder resIdHolderCreate = icon != null ? this.iconFactory.create(icon) : null;
        SDUITripsMenuItem.TripsMenuListItem enabledMenuItem = menuItem.getEnabledMenuItem();
        return new AbstractC36062d.MenuListItem(new TripsEGBottomSheetMenuListItemViewModel(primary, resIdHolderCreate, enabledMenuItem != null ? enabledMenuItem.getAccessibility() : null, this.clickListenerFactory.create(menuItem.getAction())));
    }
}
