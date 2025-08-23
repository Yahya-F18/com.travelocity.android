package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.profile.fragment.ProfileFragment;
import com.expedia.profile.fragment.ProfileRootFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileFragmentComponent.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileFragmentComponent;", "", "inject", "", "fragment", "Lcom/expedia/profile/fragment/ProfileRootFragment;", "Lcom/expedia/profile/fragment/ProfileFragment;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileFragmentComponent {

    /* compiled from: ProfileFragmentComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileFragmentComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/ProfileFragmentComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        ProfileFragmentComponent create();
    }

    void inject(@NotNull ProfileFragment fragment);

    void inject(@NotNull ProfileRootFragment fragment);
}
