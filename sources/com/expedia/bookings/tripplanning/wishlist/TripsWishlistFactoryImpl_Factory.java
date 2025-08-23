package com.expedia.bookings.tripplanning.wishlist;

import com.expedia.bookings.sdui.SharedWishListSnackbarEmiter;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import md0.l45;
import p183dn.DestinationWishListResponse;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripsWishlistFactoryImpl_Factory implements InterfaceC86007c<TripsWishlistFactoryImpl> {
    private final InterfaceC83974a<SharedWishListSnackbarEmiter> displaySnackbarMessageProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<WishlistRouter> routerProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> wishlistEntryPointRepoProvider;

    public TripsWishlistFactoryImpl_Factory(InterfaceC83974a<WishlistRouter> interfaceC83974a, InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<SharedWishListSnackbarEmiter> interfaceC83974a4) {
        this.routerProvider = interfaceC83974a;
        this.wishlistEntryPointRepoProvider = interfaceC83974a2;
        this.ioDispatcherProvider = interfaceC83974a3;
        this.displaySnackbarMessageProvider = interfaceC83974a4;
    }

    public static TripsWishlistFactoryImpl_Factory create(InterfaceC83974a<WishlistRouter> interfaceC83974a, InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<SharedWishListSnackbarEmiter> interfaceC83974a4) {
        return new TripsWishlistFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsWishlistFactoryImpl newInstance(WishlistRouter wishlistRouter, RefreshableEGResultRepo<l45, DestinationWishListResponse> refreshableEGResultRepo, AbstractC84087k0 abstractC84087k0, SharedWishListSnackbarEmiter sharedWishListSnackbarEmiter) {
        return new TripsWishlistFactoryImpl(wishlistRouter, refreshableEGResultRepo, abstractC84087k0, sharedWishListSnackbarEmiter);
    }

    @Override // xt3.InterfaceC83974a
    public TripsWishlistFactoryImpl get() {
        return newInstance(this.routerProvider.get(), this.wishlistEntryPointRepoProvider.get(), this.ioDispatcherProvider.get(), this.displaySnackbarMessageProvider.get());
    }
}
