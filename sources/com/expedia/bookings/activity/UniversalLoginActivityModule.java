package com.expedia.bookings.activity;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.universallogin.arkose.ArkoseService;
import com.expedia.bookings.universallogin.arkose.ArkoseServiceImpl;
import com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler;
import com.expedia.p148vm.UniversalLoginViewModel;
import com.expedia.p148vm.UniversalLoginViewModelImpl;
import g82.InterfaceC29132d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginActivityModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/activity/UniversalLoginActivityModule;", "", "Lcom/expedia/vm/UniversalLoginViewModelImpl;", "impl", "Landroidx/lifecycle/d1;", "bindsUniversalLoginViewModel", "(Lcom/expedia/vm/UniversalLoginViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/universallogin/arkose/ArkoseServiceImpl;", "arkoseServiceImpl", "Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "bindArkoseService", "(Lcom/expedia/bookings/universallogin/arkose/ArkoseServiceImpl;)Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;", "ulNavigationActionHandler", "Lg82/d;", "bindULNavigationActionHandler", "(Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;)Lg82/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UniversalLoginActivityModule {
    @NotNull
    ArkoseService bindArkoseService(@NotNull ArkoseServiceImpl arkoseServiceImpl);

    @NotNull
    InterfaceC29132d bindULNavigationActionHandler(@NotNull ULNavigationActionHandler ulNavigationActionHandler);

    @ViewModelKey(UniversalLoginViewModel.class)
    @NotNull
    AbstractC4086d1 bindsUniversalLoginViewModel(@NotNull UniversalLoginViewModelImpl impl);
}
