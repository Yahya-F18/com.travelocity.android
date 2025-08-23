package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDialogViewModel;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDialogViewModelImpl;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepository;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl;
import com.expedia.bookings.launch.profilecompleteness.UserSessionCounter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileCompletenessModule;", "", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModelImpl;", "viewModel", "Landroidx/lifecycle/d1;", "provideProfileCompletenessDialogViewModel", "(Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessRepositoryImpl;", "repository", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessRepository;", "provideProfileCompletenessDialogRepository", "(Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessRepositoryImpl;)Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessRepository;", "Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;", "userSessionCounter", "provideUserSessionCounter", "(Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;)Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileCompletenessModule {
    @NotNull
    ProfileCompletenessRepository provideProfileCompletenessDialogRepository(@NotNull ProfileCompletenessRepositoryImpl repository);

    @ViewModelKey(ProfileCompletenessDialogViewModel.class)
    @NotNull
    AbstractC4086d1 provideProfileCompletenessDialogViewModel(@NotNull ProfileCompletenessDialogViewModelImpl viewModel);

    @NotNull
    UserSessionCounter provideUserSessionCounter(@NotNull UserSessionCounter userSessionCounter);
}
