package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.FragmentScope;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MobileNumberVerificationComponent.kt */
@FragmentScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/dagger/MobileNumberVerificationComponent;", "", "inject", "", PhoneLaunchActivity.TAG, "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationFragment;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MobileNumberVerificationComponent {

    /* compiled from: MobileNumberVerificationComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/MobileNumberVerificationComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/MobileNumberVerificationComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        MobileNumberVerificationComponent create();
    }

    void inject(@NotNull MobileNumberVerificationFragment f14);
}
