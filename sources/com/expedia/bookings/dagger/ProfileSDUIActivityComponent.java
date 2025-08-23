package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.profile.ProfileComponentResolver;
import com.expedia.profile.activity.ProfileMainActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileSDUIActivityComponent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\rJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileSDUIActivityComponent;", "", "Landroidx/fragment/app/FragmentManager$l;", "fragmentLifecycleCallbacks", "()Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/profile/activity/ProfileMainActivity;", "activity", "", "inject", "(Lcom/expedia/profile/activity/ProfileMainActivity;)V", "Lcom/expedia/bookings/profile/ProfileComponentResolver;", "profileComponentResolver", "()Lcom/expedia/bookings/profile/ProfileComponentResolver;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileSDUIActivityComponent {

    /* compiled from: ProfileSDUIActivityComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileSDUIActivityComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/ProfileSDUIActivityComponent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        ProfileSDUIActivityComponent create(@NotNull AppCompatActivity activity);
    }

    @NotNull
    FragmentManager.AbstractC3984l fragmentLifecycleCallbacks();

    void inject(@NotNull ProfileMainActivity activity);

    @NotNull
    ProfileComponentResolver profileComponentResolver();
}
