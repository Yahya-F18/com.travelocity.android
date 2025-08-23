package com.expedia.profile.dagger;

import com.expedia.bookings.services.repo.EGResultRepo;
import com.expedia.profile.dashboard.ProfileDashboardNetworkDataSource;
import com.expedia.profile.dashboard.ProfileDashboardNetworkDataSourceImpl;
import com.expedia.profile.dashboard.ProfileDashboardOfflineDataSource;
import com.expedia.profile.dashboard.ProfileDashboardOfflineDataSourceImpl;
import com.expedia.profile.dashboard.ProfileDashboardParser;
import com.expedia.profile.dashboard.ProfileDashboardParserImpl;
import com.expedia.profile.dashboard.ProfileDashboardRepo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DashboardModule.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0004\u001a\u00020\u0010H'¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/dagger/DashboardModule;", "", "bindsProfileDashboardNetworkDataSource", "Lcom/expedia/profile/dashboard/ProfileDashboardNetworkDataSource;", "impl", "Lcom/expedia/profile/dashboard/ProfileDashboardNetworkDataSourceImpl;", "bindsProfileDashboardOfflineRepo", "Lcom/expedia/profile/dashboard/ProfileDashboardOfflineDataSource;", "Lcom/expedia/profile/dashboard/ProfileDashboardOfflineDataSourceImpl;", "bindsProfileDashboardParser", "Lcom/expedia/profile/dashboard/ProfileDashboardParser;", "Lcom/expedia/profile/dashboard/ProfileDashboardParserImpl;", "bindsProfileDashboardRepo", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "", "", "Lcom/expedia/profile/dashboard/ProfileDashboardRepo;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface DashboardModule {
    @NotNull
    ProfileDashboardNetworkDataSource bindsProfileDashboardNetworkDataSource(@NotNull ProfileDashboardNetworkDataSourceImpl impl);

    @NotNull
    ProfileDashboardOfflineDataSource bindsProfileDashboardOfflineRepo(@NotNull ProfileDashboardOfflineDataSourceImpl impl);

    @NotNull
    ProfileDashboardParser bindsProfileDashboardParser(@NotNull ProfileDashboardParserImpl impl);

    @NotNull
    EGResultRepo<String, Boolean> bindsProfileDashboardRepo(@NotNull ProfileDashboardRepo impl);
}
