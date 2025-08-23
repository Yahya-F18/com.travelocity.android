package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MobileNumberVerificationModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/dagger/MobileNumberVerificationModule;", "", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "bindsMobileNumberVerificationViewModel", "(Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationViewModel;)Landroidx/lifecycle/d1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MobileNumberVerificationModule {
    @ViewModelKey(MobileNumberVerificationViewModel.class)
    @NotNull
    AbstractC4086d1 bindsMobileNumberVerificationViewModel(@NotNull MobileNumberVerificationViewModel viewModel);
}
