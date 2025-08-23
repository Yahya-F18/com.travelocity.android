package com.expedia.bookings.dagger;

import com.expedia.bookings.services.destination.WishlistEntryPointRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import md0.l45;
import p183dn.DestinationWishListResponse;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesWishlistEntryPointRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<l45, DestinationWishListResponse>> {
    private final InterfaceC83974a<WishlistEntryPointRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesWishlistEntryPointRepoFactory(InterfaceC83974a<WishlistEntryPointRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesWishlistEntryPointRepoFactory create(InterfaceC83974a<WishlistEntryPointRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesWishlistEntryPointRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<l45, DestinationWishListResponse> providesWishlistEntryPointRepo(WishlistEntryPointRemoteDataSource wishlistEntryPointRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesWishlistEntryPointRepo(wishlistEntryPointRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<l45, DestinationWishListResponse> get() {
        return providesWishlistEntryPointRepo(this.remoteDataSourceProvider.get());
    }
}
