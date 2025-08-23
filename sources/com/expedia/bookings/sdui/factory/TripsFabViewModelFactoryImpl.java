package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.data.sdui.SDUIFloatingActionButton;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expedia.bookings.sdui.TripsFabViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFabViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsFabViewModelFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsFabViewModelFactory;", "clicklistenerFactory", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "iconFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "tripsActionFactory", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;)V", "create", "Lcom/expedia/bookings/sdui/TripsFabViewModel;", "fab", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsFabViewModelFactoryImpl implements TripsFabViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clicklistenerFactory;

    @NotNull
    private final DrawableResIdHolderFactory iconFactory;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    public TripsFabViewModelFactoryImpl(@NotNull EGClickListenerFactory clicklistenerFactory, @NotNull DrawableResIdHolderFactory iconFactory, @NotNull TripsActionFactory tripsActionFactory) {
        Intrinsics.checkNotNullParameter(clicklistenerFactory, "clicklistenerFactory");
        Intrinsics.checkNotNullParameter(iconFactory, "iconFactory");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        this.clicklistenerFactory = clicklistenerFactory;
        this.iconFactory = iconFactory;
        this.tripsActionFactory = tripsActionFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsFabViewModelFactory
    public TripsFabViewModel create(@NotNull SDUIFloatingActionButton fab) {
        Intrinsics.checkNotNullParameter(fab, "fab");
        SDUIIcon icon = fab.getIcon();
        return new TripsFabViewModelImpl(icon != null ? this.iconFactory.create(icon) : null, this.clicklistenerFactory.create(fab.getAction()), fab.getPrimary(), fab.getFloatingButtonType(), this.tripsActionFactory.create(fab.getAction()));
    }
}
