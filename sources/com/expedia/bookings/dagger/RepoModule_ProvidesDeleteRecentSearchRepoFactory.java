package com.expedia.bookings.dagger;

import com.expedia.bookings.services.trips.DeleteRecentSearchDataSource;
import com.expedia.bookings.services.trips.DeleteRecentSearchRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesDeleteRecentSearchRepoFactory implements InterfaceC86007c<DeleteRecentSearchRepo> {
    private final InterfaceC83974a<DeleteRecentSearchDataSource> deleteRecentSearchDataSourceProvider;

    public RepoModule_ProvidesDeleteRecentSearchRepoFactory(InterfaceC83974a<DeleteRecentSearchDataSource> interfaceC83974a) {
        this.deleteRecentSearchDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesDeleteRecentSearchRepoFactory create(InterfaceC83974a<DeleteRecentSearchDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesDeleteRecentSearchRepoFactory(interfaceC83974a);
    }

    public static DeleteRecentSearchRepo providesDeleteRecentSearchRepo(DeleteRecentSearchDataSource deleteRecentSearchDataSource) {
        return (DeleteRecentSearchRepo) C86010f.m270122e(RepoModule.INSTANCE.providesDeleteRecentSearchRepo(deleteRecentSearchDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public DeleteRecentSearchRepo get() {
        return providesDeleteRecentSearchRepo(this.deleteRecentSearchDataSourceProvider.get());
    }
}
