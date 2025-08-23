package com.expedia.flights.error.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel;
import com.expedia.flights.error.FlightsErrorFragmentViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsErrorModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/error/dagger/FlightsErrorModuleBindings;", "", "<init>", "()V", "Lcom/expedia/flights/error/FlightsErrorFragmentViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "bindsFlightsErrorFragmentViewModel", "(Lcom/expedia/flights/error/FlightsErrorFragmentViewModel;)Landroidx/lifecycle/d1;", "viewModelImpl", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "bindsFlightsErrorFragmentViewModelImpl", "(Lcom/expedia/flights/error/FlightsErrorFragmentViewModel;)Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsErrorModuleBindings {
    public static final int $stable = 0;

    @FlightsErrorScope
    @ViewModelKey(ErrorFragmentViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindsFlightsErrorFragmentViewModel(@NotNull FlightsErrorFragmentViewModel viewModel);

    @FlightsErrorScope
    @NotNull
    public abstract ErrorFragmentViewModel bindsFlightsErrorFragmentViewModelImpl(@NotNull FlightsErrorFragmentViewModel viewModelImpl);
}
