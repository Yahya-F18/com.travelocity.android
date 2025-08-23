package com.expedia.bookings.car.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.car.p072vm.CarSearchViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarSearchViewModelModule.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/car/dagger/CarSearchViewModelModule;", "", "<init>", "()V", "Lcom/expedia/bookings/car/vm/CarSearchViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "bindsCarSearchViewModel", "(Lcom/expedia/bookings/car/vm/CarSearchViewModel;)Landroidx/lifecycle/d1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class CarSearchViewModelModule {
    public static final int $stable = 0;

    @ViewModelKey(CarSearchViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindsCarSearchViewModel(@NotNull CarSearchViewModel viewModel);
}
