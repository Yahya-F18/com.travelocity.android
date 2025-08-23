package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import com.expedia.bookings.sdui.TripsEGBottomSheetMenuListTitleViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMenuListTitleFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsMenuListTitleFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsMenuListTitleFactory;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;", "menuItem", "Lj23/d;", "", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;)Lj23/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMenuListTitleFactoryImpl implements TripsMenuListTitleFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.factory.TripsMenuListTitleFactory
    @NotNull
    public AbstractC36062d<Object> create(@NotNull SDUITripsMenuItem.TripsMenuListTitle menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        return new AbstractC36062d.MenuListTitle(new TripsEGBottomSheetMenuListTitleViewModel(menuItem.getPrimary()));
    }
}
