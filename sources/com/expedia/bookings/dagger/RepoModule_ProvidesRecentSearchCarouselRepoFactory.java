package com.expedia.bookings.dagger;

import com.expedia.bookings.data.sdui.trips.RecentSearchesCarouselDataParser;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.services.homeScreenHero.RecentSearchCarouselRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import kotlin.Unit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesRecentSearchCarouselRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<Unit, SDUITripsRecentSearches>> {
    private final InterfaceC83974a<RecentSearchesCarouselDataParser> recentSearchesCarouselDataParserProvider;
    private final InterfaceC83974a<RecentSearchCarouselRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesRecentSearchCarouselRepoFactory(InterfaceC83974a<RecentSearchCarouselRemoteDataSource> interfaceC83974a, InterfaceC83974a<RecentSearchesCarouselDataParser> interfaceC83974a2) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.recentSearchesCarouselDataParserProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvidesRecentSearchCarouselRepoFactory create(InterfaceC83974a<RecentSearchCarouselRemoteDataSource> interfaceC83974a, InterfaceC83974a<RecentSearchesCarouselDataParser> interfaceC83974a2) {
        return new RepoModule_ProvidesRecentSearchCarouselRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static RefreshableEGResultRepo<Unit, SDUITripsRecentSearches> providesRecentSearchCarouselRepo(RecentSearchCarouselRemoteDataSource recentSearchCarouselRemoteDataSource, RecentSearchesCarouselDataParser recentSearchesCarouselDataParser) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesRecentSearchCarouselRepo(recentSearchCarouselRemoteDataSource, recentSearchesCarouselDataParser));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<Unit, SDUITripsRecentSearches> get() {
        return providesRecentSearchCarouselRepo(this.remoteDataSourceProvider.get(), this.recentSearchesCarouselDataParserProvider.get());
    }
}
