package com.expedia.bookings.tripplanning.wishlist;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import md0.l45;
import p183dn.DestinationWishListResponse;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class WishlistRouterImpl_Factory implements InterfaceC86007c<WishlistRouterImpl> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> wishlistEntryPointRepoProvider;

    public WishlistRouterImpl_Factory(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a3, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a4, InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> interfaceC83974a5) {
        this.deepLinkProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.navUtilsWrapperProvider = interfaceC83974a4;
        this.wishlistEntryPointRepoProvider = interfaceC83974a5;
    }

    public static WishlistRouterImpl_Factory create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a3, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a4, InterfaceC83974a<RefreshableEGResultRepo<l45, DestinationWishListResponse>> interfaceC83974a5) {
        return new WishlistRouterImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static WishlistRouterImpl newInstance(DeepLinkIntentFactory deepLinkIntentFactory, UserLoginStateChangeListener userLoginStateChangeListener, IBaseUserStateManager iBaseUserStateManager, INavUtilsWrapper iNavUtilsWrapper, RefreshableEGResultRepo<l45, DestinationWishListResponse> refreshableEGResultRepo) {
        return new WishlistRouterImpl(deepLinkIntentFactory, userLoginStateChangeListener, iBaseUserStateManager, iNavUtilsWrapper, refreshableEGResultRepo);
    }

    @Override // xt3.InterfaceC83974a
    public WishlistRouterImpl get() {
        return newInstance(this.deepLinkProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userStateManagerProvider.get(), this.navUtilsWrapperProvider.get(), this.wishlistEntryPointRepoProvider.get());
    }
}
