package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.FragmentScope;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.profile.helpfeedback.HelpAndFeedbackChatFragment;
import com.expedia.profile.helpfeedback.HelpCenterExpediaFragment;
import com.expedia.profile.helpfeedback.HelpCenterFragment;
import com.expedia.profile.helpfeedback.HelpFeedbackBaseActivity;
import com.expedia.profile.helpfeedback.HelpFeedbackBaseFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpFeedbackComponent.kt */
@FragmentScope
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HelpFeedbackComponent;", "", "inject", "", PhoneLaunchActivity.TAG, "Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseFragment;", "Lcom/expedia/profile/helpfeedback/HelpCenterFragment;", "Lcom/expedia/profile/helpfeedback/HelpCenterExpediaFragment;", "chatFragment", "Lcom/expedia/profile/helpfeedback/HelpAndFeedbackChatFragment;", "helpFeedbackBaseActivity", "Lcom/expedia/profile/helpfeedback/HelpFeedbackBaseActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HelpFeedbackComponent {

    /* compiled from: HelpFeedbackComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HelpFeedbackComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/HelpFeedbackComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        HelpFeedbackComponent create();
    }

    void inject(@NotNull HelpAndFeedbackChatFragment chatFragment);

    void inject(@NotNull HelpCenterExpediaFragment f14);

    void inject(@NotNull HelpCenterFragment f14);

    void inject(@NotNull HelpFeedbackBaseActivity helpFeedbackBaseActivity);

    void inject(@NotNull HelpFeedbackBaseFragment f14);
}
