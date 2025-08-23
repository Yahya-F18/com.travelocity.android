package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMenuItemFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsMenuItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsMenuItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsMenuTitleFactory;", "menuTitleFactory", "Lcom/expedia/bookings/sdui/factory/TripsMenuListTitleFactory;", "menuListTitleFactory", "Lcom/expedia/bookings/sdui/factory/TripsMenuListItemFactory;", "menuListItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsMenuItemToggleFactory;", "menuItemToggleFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsMenuTitleFactory;Lcom/expedia/bookings/sdui/factory/TripsMenuListTitleFactory;Lcom/expedia/bookings/sdui/factory/TripsMenuListItemFactory;Lcom/expedia/bookings/sdui/factory/TripsMenuItemToggleFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "menuItem", "Lj23/d;", "", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;)Lj23/d;", "Lcom/expedia/bookings/sdui/factory/TripsMenuTitleFactory;", "Lcom/expedia/bookings/sdui/factory/TripsMenuListTitleFactory;", "Lcom/expedia/bookings/sdui/factory/TripsMenuListItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsMenuItemToggleFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMenuItemFactoryImpl implements TripsMenuItemFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsMenuItemToggleFactory menuItemToggleFactory;

    @NotNull
    private final TripsMenuListItemFactory menuListItemFactory;

    @NotNull
    private final TripsMenuListTitleFactory menuListTitleFactory;

    @NotNull
    private final TripsMenuTitleFactory menuTitleFactory;

    public TripsMenuItemFactoryImpl(@NotNull TripsMenuTitleFactory menuTitleFactory, @NotNull TripsMenuListTitleFactory menuListTitleFactory, @NotNull TripsMenuListItemFactory menuListItemFactory, @NotNull TripsMenuItemToggleFactory menuItemToggleFactory) {
        Intrinsics.checkNotNullParameter(menuTitleFactory, "menuTitleFactory");
        Intrinsics.checkNotNullParameter(menuListTitleFactory, "menuListTitleFactory");
        Intrinsics.checkNotNullParameter(menuListItemFactory, "menuListItemFactory");
        Intrinsics.checkNotNullParameter(menuItemToggleFactory, "menuItemToggleFactory");
        this.menuTitleFactory = menuTitleFactory;
        this.menuListTitleFactory = menuListTitleFactory;
        this.menuListItemFactory = menuListItemFactory;
        this.menuItemToggleFactory = menuItemToggleFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsMenuItemFactory
    @NotNull
    public AbstractC36062d<Object> create(@NotNull SDUITripsMenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem instanceof SDUITripsMenuItem.TripsMenuTitle) {
            return this.menuTitleFactory.create((SDUITripsMenuItem.TripsMenuTitle) menuItem);
        }
        if (menuItem instanceof SDUITripsMenuItem.TripsMenuListTitle) {
            return this.menuListTitleFactory.create((SDUITripsMenuItem.TripsMenuListTitle) menuItem);
        }
        if (menuItem instanceof SDUITripsMenuItem.TripsMenuListItem) {
            return this.menuListItemFactory.create((SDUITripsMenuItem.TripsMenuListItem) menuItem);
        }
        if (menuItem instanceof SDUITripsMenuItem.TripsMenuItemToggle) {
            return this.menuItemToggleFactory.create((SDUITripsMenuItem.TripsMenuItemToggle) menuItem);
        }
        throw new NoWhenBranchMatchedException();
    }
}
