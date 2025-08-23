package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.FragmentScope;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.profile.fragment.BasicInfoEditFragment;
import com.expedia.profile.fragment.ContactInfoEditFragment;
import com.expedia.profile.fragment.TravelerInfoFragment;
import com.expedia.profile.rewards.RewardsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileBaseComponent.kt */
@FragmentScope
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileBaseComponent;", "", "inject", "", "fragment", "Lcom/expedia/profile/fragment/TravelerInfoFragment;", "Lcom/expedia/profile/fragment/BasicInfoEditFragment;", "Lcom/expedia/profile/fragment/ContactInfoEditFragment;", PhoneLaunchActivity.TAG, "Lcom/expedia/profile/rewards/RewardsFragment;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileBaseComponent {

    /* compiled from: ProfileBaseComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileBaseComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/ProfileBaseComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        ProfileBaseComponent create();
    }

    void inject(@NotNull BasicInfoEditFragment fragment);

    void inject(@NotNull ContactInfoEditFragment fragment);

    void inject(@NotNull TravelerInfoFragment fragment);

    void inject(@NotNull RewardsFragment f14);
}
