package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl;
import com.expedia.bookings.growth.utils.DecryptIdRepo;
import com.expedia.bookings.growth.utils.DecryptIdRepoImpl;
import com.expedia.bookings.growth.utils.ShareRepo;
import com.expedia.bookings.growth.utils.ShareRepoImpl;
import com.expedia.bookings.growth.utils.ShareUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/dagger/GrowthModule;", "", "<init>", "()V", "provideIShareUtils", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "provideViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "impl", "Lcom/expedia/bookings/growth/vm/NewGrowthViewModelImpl;", "shareRepo", "Lcom/expedia/bookings/growth/utils/ShareRepo;", "Lcom/expedia/bookings/growth/utils/ShareRepoImpl;", "decryptIdRepoImpl", "Lcom/expedia/bookings/growth/utils/DecryptIdRepo;", "Lcom/expedia/bookings/growth/utils/DecryptIdRepoImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GrowthModule {
    public static final int $stable = 0;

    @NotNull
    public final DecryptIdRepo decryptIdRepoImpl(@NotNull DecryptIdRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final IShareUtils provideIShareUtils() {
        return new ShareUtils();
    }

    @NotNull
    public final NewGrowthViewModel provideViewModel(@NotNull NewGrowthViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShareRepo shareRepo(@NotNull ShareRepoImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
