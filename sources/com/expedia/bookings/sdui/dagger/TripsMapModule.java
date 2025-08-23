package com.expedia.bookings.sdui.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.sdui.map.ImplicitIntentFactory;
import com.expedia.bookings.sdui.map.ImplicitIntentFactoryImpl;
import com.expedia.bookings.sdui.map.TripsMapFragmentViewModel;
import com.expedia.bookings.sdui.map.TripsMapFragmentViewModelImpl;
import com.expedia.bookings.sdui.map.TripsMapRouter;
import com.expedia.bookings.sdui.map.TripsMapRouterImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMapModule.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH!¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0010H!¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dagger/TripsMapModule;", "", "<init>", "()V", "Lcom/expedia/bookings/sdui/map/TripsMapFragmentViewModelImpl;", "viewModel", "Landroidx/lifecycle/d1;", "bindsEGTripsMapFragmentViewModel$trips_release", "(Lcom/expedia/bookings/sdui/map/TripsMapFragmentViewModelImpl;)Landroidx/lifecycle/d1;", "bindsEGTripsMapFragmentViewModel", "Lcom/expedia/bookings/sdui/map/ImplicitIntentFactoryImpl;", "factory", "Lcom/expedia/bookings/sdui/map/ImplicitIntentFactory;", "bindsImplicitIntentFactory$trips_release", "(Lcom/expedia/bookings/sdui/map/ImplicitIntentFactoryImpl;)Lcom/expedia/bookings/sdui/map/ImplicitIntentFactory;", "bindsImplicitIntentFactory", "Lcom/expedia/bookings/sdui/map/TripsMapRouterImpl;", "Lcom/expedia/bookings/sdui/map/TripsMapRouter;", "bindsEGTripsMapRouter$trips_release", "(Lcom/expedia/bookings/sdui/map/TripsMapRouterImpl;)Lcom/expedia/bookings/sdui/map/TripsMapRouter;", "bindsEGTripsMapRouter", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsMapModule {
    public static final int $stable = 0;

    @ViewModelKey(TripsMapFragmentViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindsEGTripsMapFragmentViewModel$trips_release(@NotNull TripsMapFragmentViewModelImpl viewModel);

    @NotNull
    public abstract TripsMapRouter bindsEGTripsMapRouter$trips_release(@NotNull TripsMapRouterImpl factory);

    @NotNull
    public abstract ImplicitIntentFactory bindsImplicitIntentFactory$trips_release(@NotNull ImplicitIntentFactoryImpl factory);
}
