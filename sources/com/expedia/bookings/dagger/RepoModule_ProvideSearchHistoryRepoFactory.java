package com.expedia.bookings.dagger;

import com.expedia.bookings.repo.SearchHistoryRepo;
import com.expedia.bookings.repo.SearchHistoryRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideSearchHistoryRepoFactory implements InterfaceC86007c<SearchHistoryRepo> {
    private final InterfaceC83974a<SearchHistoryRepoImpl> implProvider;

    public RepoModule_ProvideSearchHistoryRepoFactory(InterfaceC83974a<SearchHistoryRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideSearchHistoryRepoFactory create(InterfaceC83974a<SearchHistoryRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvideSearchHistoryRepoFactory(interfaceC83974a);
    }

    public static SearchHistoryRepo provideSearchHistoryRepo(SearchHistoryRepoImpl searchHistoryRepoImpl) {
        return (SearchHistoryRepo) C86010f.m270122e(RepoModule.INSTANCE.provideSearchHistoryRepo(searchHistoryRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SearchHistoryRepo get() {
        return provideSearchHistoryRepo(this.implProvider.get());
    }
}
