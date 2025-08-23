package com.expedia.bookings.dagger;

import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.profile.fragment.ProfileNavigationViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileSDUIActivityModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileSDUIActivityModule;", "", "Lcom/expedia/profile/fragment/ProfileNavigationViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "providesNavigationViewModelKey", "(Lcom/expedia/profile/fragment/ProfileNavigationViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/dagger/ProfileNavigationFragmentLifeCycle;", "callbacks", "Landroidx/fragment/app/FragmentManager$l;", "provideFragmentLifecycleCallbacks", "(Lcom/expedia/bookings/dagger/ProfileNavigationFragmentLifeCycle;)Landroidx/fragment/app/FragmentManager$l;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileSDUIActivityModule {
    @NotNull
    FragmentManager.AbstractC3984l provideFragmentLifecycleCallbacks(@NotNull ProfileNavigationFragmentLifeCycle callbacks);

    @ViewModelKey(ProfileNavigationViewModel.class)
    @NotNull
    AbstractC4086d1 providesNavigationViewModelKey(@NotNull ProfileNavigationViewModel viewModel);
}
