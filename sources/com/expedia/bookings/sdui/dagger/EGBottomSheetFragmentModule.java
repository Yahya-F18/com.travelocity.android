package com.expedia.bookings.sdui.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.sdui.bottomSheet.BottomSheetFragmentViewModel;
import com.expedia.bookings.sdui.bottomSheet.BottomSheetFragmentViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGBottomSheetFragmentModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dagger/EGBottomSheetFragmentModule;", "", "Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModelImpl;", "vm", "Landroidx/lifecycle/d1;", "provideBottomSheetFragmentViewModel", "(Lcom/expedia/bookings/sdui/bottomSheet/BottomSheetFragmentViewModelImpl;)Landroidx/lifecycle/d1;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGBottomSheetFragmentModule {
    @ViewModelKey(BottomSheetFragmentViewModel.class)
    @NotNull
    AbstractC4086d1 provideBottomSheetFragmentViewModel(@NotNull BottomSheetFragmentViewModelImpl vm4);
}
