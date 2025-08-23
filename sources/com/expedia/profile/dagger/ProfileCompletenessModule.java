package com.expedia.profile.dagger;

import com.expedia.profile.profilecompleteness.ProfileCompletenessCardDismissManagerImpl;
import com.expedia.profile.profilecompleteness.ProfileCompletenessRepo;
import com.expedia.profile.profilecompleteness.ProfileCompletenessRepoImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qw1.InterfaceC63254a;

/* compiled from: ProfileCompletenessModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/dagger/ProfileCompletenessModule;", "", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;", "manager", "Lqw1/a;", "bindsProfileCompletenessCardDismissManager", "(Lcom/expedia/profile/profilecompleteness/ProfileCompletenessCardDismissManagerImpl;)Lqw1/a;", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepoImpl;", "repo", "Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepo;", "bindsProfileCompletenessRepo", "(Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepoImpl;)Lcom/expedia/profile/profilecompleteness/ProfileCompletenessRepo;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ProfileCompletenessModule {
    @NotNull
    InterfaceC63254a bindsProfileCompletenessCardDismissManager(@NotNull ProfileCompletenessCardDismissManagerImpl manager);

    @NotNull
    ProfileCompletenessRepo bindsProfileCompletenessRepo(@NotNull ProfileCompletenessRepoImpl repo);
}
