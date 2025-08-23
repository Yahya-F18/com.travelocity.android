package com.expedia.bookings.dagger;

import com.expedia.bookings.activity.SplashScreenVisibilityManager;
import com.expedia.bookings.activity.SplashScreenVisibilityManagerInt;
import com.expedia.bookings.utils.RouterResourceProvider;
import com.expedia.bookings.utils.RouterResourceProviderImpl;
import com.expedia.p148vm.RouterActivityViewModel;
import com.expedia.p148vm.RouterActivityViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoutingActivityModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/RoutingActivityModule;", "", "bindsRouterActivityViewModel", "Lcom/expedia/vm/RouterActivityViewModel;", "impl", "Lcom/expedia/vm/RouterActivityViewModelImpl;", "bindsRouterResourceProvider", "Lcom/expedia/bookings/utils/RouterResourceProvider;", "Lcom/expedia/bookings/utils/RouterResourceProviderImpl;", "bindsSplashScreenManager", "Lcom/expedia/bookings/activity/SplashScreenVisibilityManagerInt;", "Lcom/expedia/bookings/activity/SplashScreenVisibilityManager;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RoutingActivityModule {
    @NotNull
    RouterActivityViewModel bindsRouterActivityViewModel(@NotNull RouterActivityViewModelImpl impl);

    @NotNull
    RouterResourceProvider bindsRouterResourceProvider(@NotNull RouterResourceProviderImpl impl);

    @NotNull
    SplashScreenVisibilityManagerInt bindsSplashScreenManager(@NotNull SplashScreenVisibilityManager impl);
}
