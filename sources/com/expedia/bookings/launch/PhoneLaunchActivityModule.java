package com.expedia.bookings.launch;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.profile.account.AccountFragmentSharedViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PhoneLaunchActivityModule.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchActivityModule;", "", "Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModelImpl;", "viewModel", "Landroidx/lifecycle/d1;", "bindsPhoneLaunchActivityViewModel", "(Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/profile/account/AccountFragmentSharedViewModel;", "provideAccountFragmentSharedViewModel", "(Lcom/expedia/profile/account/AccountFragmentSharedViewModel;)Landroidx/lifecycle/d1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PhoneLaunchActivityModule {
    @ViewModelKey(PhoneLaunchActivityViewModel.class)
    @NotNull
    AbstractC4086d1 bindsPhoneLaunchActivityViewModel(@NotNull PhoneLaunchActivityViewModelImpl viewModel);

    @ViewModelKey(AccountFragmentSharedViewModel.class)
    @NotNull
    AbstractC4086d1 provideAccountFragmentSharedViewModel(@NotNull AccountFragmentSharedViewModel viewModel);
}
