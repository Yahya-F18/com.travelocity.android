package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams;
import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import p809zf.InlineNotificationQuery;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationBannersViewModel_Factory implements InterfaceC86007c<ItinConfirmationBannersViewModel> {
    private final InterfaceC83974a<CoroutineNetworkErrorHandler> coroutineErrorHandlerProvider;
    private final InterfaceC83974a<RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data>> oneIdentityBannerRepoProvider;
    private final InterfaceC83974a<OneIdentityItemFactory> oneIdentityItemFactoryProvider;
    private final InterfaceC83974a<OneKeyLoyaltyBannerRemoteDataSource> oneKeyLoyaltyBannerRemoteDataSourceProvider;
    private final InterfaceC83974a<ReferFriendHelper> referFriendHelperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ItinConfirmationBannersViewModel_Factory(InterfaceC83974a<ReferFriendHelper> interfaceC83974a, InterfaceC83974a<OneKeyLoyaltyBannerRemoteDataSource> interfaceC83974a2, InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data>> interfaceC83974a5, InterfaceC83974a<OneIdentityItemFactory> interfaceC83974a6) {
        this.referFriendHelperProvider = interfaceC83974a;
        this.oneKeyLoyaltyBannerRemoteDataSourceProvider = interfaceC83974a2;
        this.coroutineErrorHandlerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.oneIdentityBannerRepoProvider = interfaceC83974a5;
        this.oneIdentityItemFactoryProvider = interfaceC83974a6;
    }

    public static ItinConfirmationBannersViewModel_Factory create(InterfaceC83974a<ReferFriendHelper> interfaceC83974a, InterfaceC83974a<OneKeyLoyaltyBannerRemoteDataSource> interfaceC83974a2, InterfaceC83974a<CoroutineNetworkErrorHandler> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data>> interfaceC83974a5, InterfaceC83974a<OneIdentityItemFactory> interfaceC83974a6) {
        return new ItinConfirmationBannersViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ItinConfirmationBannersViewModel newInstance(ReferFriendHelper referFriendHelper, OneKeyLoyaltyBannerRemoteDataSource oneKeyLoyaltyBannerRemoteDataSource, CoroutineNetworkErrorHandler coroutineNetworkErrorHandler, TnLEvaluator tnLEvaluator, RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> refreshableEGResultRepo, OneIdentityItemFactory oneIdentityItemFactory) {
        return new ItinConfirmationBannersViewModel(referFriendHelper, oneKeyLoyaltyBannerRemoteDataSource, coroutineNetworkErrorHandler, tnLEvaluator, refreshableEGResultRepo, oneIdentityItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationBannersViewModel get() {
        return newInstance(this.referFriendHelperProvider.get(), this.oneKeyLoyaltyBannerRemoteDataSourceProvider.get(), this.coroutineErrorHandlerProvider.get(), this.tnLEvaluatorProvider.get(), this.oneIdentityBannerRepoProvider.get(), this.oneIdentityItemFactoryProvider.get());
    }
}
