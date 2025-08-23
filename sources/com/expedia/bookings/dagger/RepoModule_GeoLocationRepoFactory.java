package com.expedia.bookings.dagger;

import com.expedia.bookings.services.geolocation.GeoLocationQueryParams;
import com.expedia.bookings.services.geolocation.GeoLocationRemoteDataSourceImpl;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import p709wm.GeoLocationQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_GeoLocationRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<GeoLocationQueryParams, GeoLocationQuery.Data>> {
    private final InterfaceC83974a<GeoLocationRemoteDataSourceImpl> remoteDataSourceProvider;

    public RepoModule_GeoLocationRepoFactory(InterfaceC83974a<GeoLocationRemoteDataSourceImpl> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_GeoLocationRepoFactory create(InterfaceC83974a<GeoLocationRemoteDataSourceImpl> interfaceC83974a) {
        return new RepoModule_GeoLocationRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<GeoLocationQueryParams, GeoLocationQuery.Data> geoLocationRepo(GeoLocationRemoteDataSourceImpl geoLocationRemoteDataSourceImpl) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.geoLocationRepo(geoLocationRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<GeoLocationQueryParams, GeoLocationQuery.Data> get() {
        return geoLocationRepo(this.remoteDataSourceProvider.get());
    }
}
