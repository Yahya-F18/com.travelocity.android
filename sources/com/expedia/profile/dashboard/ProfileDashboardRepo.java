package com.expedia.profile.dashboard;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.cache.RateLimiterImpl;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.repo.GraphSourceRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.Navigation;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileDashboardQuery;
import xv3.AbstractC84087k0;

/* compiled from: ProfileDashboardRepo.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/profile/dashboard/ProfileDashboardRepo;", "Lcom/expedia/bookings/services/repo/GraphSourceRepo;", "", "", "Lrm/d$c;", "Lxv3/k0;", "coroutineContext", "Lcom/expedia/profile/dashboard/ProfileDashboardOfflineDataSource;", "offlineDataSource", "Lcom/expedia/profile/dashboard/ProfileDashboardNetworkDataSource;", "profileDashboardNetworkDataSource", "Lcom/expedia/profile/dashboard/ProfileDashboardParser;", "parser", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lxv3/k0;Lcom/expedia/profile/dashboard/ProfileDashboardOfflineDataSource;Lcom/expedia/profile/dashboard/ProfileDashboardNetworkDataSource;Lcom/expedia/profile/dashboard/ProfileDashboardParser;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "loadOfflineData", "(Ljava/lang/String;)Law3/i;", "shouldFetch", "(Ljava/lang/String;)Z", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "isUniversalProfileEnabled", "()Z", "getSkipOICheck", "skipOICheck", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileDashboardRepo extends GraphSourceRepo<String, Boolean, UniversalProfileDashboardQuery.Data> {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileDashboardRepo(@NotNull AbstractC84087k0 coroutineContext, @NotNull ProfileDashboardOfflineDataSource offlineDataSource, @NotNull ProfileDashboardNetworkDataSource profileDashboardNetworkDataSource, @NotNull ProfileDashboardParser parser, @NotNull TnLEvaluator tnLEvaluator) {
        super(coroutineContext, offlineDataSource, profileDashboardNetworkDataSource, parser, new RateLimiterImpl(TimeUnit.SECONDS.toMillis(5L)));
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(profileDashboardNetworkDataSource, "profileDashboardNetworkDataSource");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean getSkipOICheck() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.SKIP_OI_CHECK, false, 2, null);
    }

    private final boolean isUniversalProfileEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.ENABLE_UNIVERSAL_PROFILE, false, 2, null);
    }

    @Override // com.expedia.bookings.services.repo.EGDataSourcesRepo, com.expedia.bookings.services.repo.AbstractEGResultRepo
    @NotNull
    public InterfaceC5604i<Boolean> loadOfflineData(@NotNull String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return getSkipOICheck() ? C5608k.m25661L(Boolean.TRUE) : params.length() == 0 ? C5608k.m25661L(Boolean.FALSE) : !isUniversalProfileEnabled() ? C5608k.m25661L(Boolean.FALSE) : super.loadOfflineData((ProfileDashboardRepo) params);
    }

    @Override // com.expedia.bookings.services.repo.EGDataSourcesRepo, com.expedia.bookings.services.repo.AbstractEGResultRepo
    public boolean shouldFetch(@NotNull String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return params.length() > 0 && isUniversalProfileEnabled();
    }
}
