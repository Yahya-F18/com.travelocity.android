package com.expedia.bookings.launch.referral.invite;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.utils.IUserLoginStateProvider;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.referral.ReferralCodeServiceManager;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.util.LinkProperties;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InviteFriendViewModel_Factory implements InterfaceC86007c<InviteFriendViewModel> {
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;
    private final InterfaceC83974a<String> brandProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FriendReferralOmnitureTracking> friendReferralOmnitureTrackingProvider;
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ReferralCodeServiceManager> referralCodeServiceManagerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserLoginStateProvider> userLoginStateProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public InviteFriendViewModel_Factory(InterfaceC83974a<ReferralCodeServiceManager> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<IUserLoginStateProvider> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<IFetchResources> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9, InterfaceC83974a<BranchUniversalObject> interfaceC83974a10, InterfaceC83974a<LinkProperties> interfaceC83974a11, InterfaceC83974a<String> interfaceC83974a12, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a13) {
        this.referralCodeServiceManagerProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.userLoginStateProvider = interfaceC83974a3;
        this.pointOfSaleSourceProvider = interfaceC83974a4;
        this.friendReferralOmnitureTrackingProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.fetchResourcesProvider = interfaceC83974a7;
        this.featureSourceProvider = interfaceC83974a8;
        this.userLoginStateChangeListenerProvider = interfaceC83974a9;
        this.branchUniversalObjectProvider = interfaceC83974a10;
        this.linkPropertiesProvider = interfaceC83974a11;
        this.brandProvider = interfaceC83974a12;
        this.deviceUserAgentIdProvider = interfaceC83974a13;
    }

    public static InviteFriendViewModel_Factory create(InterfaceC83974a<ReferralCodeServiceManager> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<IUserLoginStateProvider> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<IFetchResources> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9, InterfaceC83974a<BranchUniversalObject> interfaceC83974a10, InterfaceC83974a<LinkProperties> interfaceC83974a11, InterfaceC83974a<String> interfaceC83974a12, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a13) {
        return new InviteFriendViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13);
    }

    public static InviteFriendViewModel newInstance(ReferralCodeServiceManager referralCodeServiceManager, IUserStateManager iUserStateManager, IUserLoginStateProvider iUserLoginStateProvider, PointOfSaleSource pointOfSaleSource, FriendReferralOmnitureTracking friendReferralOmnitureTracking, StringSource stringSource, IFetchResources iFetchResources, FeatureSource featureSource, UserLoginStateChangeListener userLoginStateChangeListener, BranchUniversalObject branchUniversalObject, LinkProperties linkProperties, String str) {
        return new InviteFriendViewModel(referralCodeServiceManager, iUserStateManager, iUserLoginStateProvider, pointOfSaleSource, friendReferralOmnitureTracking, stringSource, iFetchResources, featureSource, userLoginStateChangeListener, branchUniversalObject, linkProperties, str);
    }

    @Override // xt3.InterfaceC83974a
    public InviteFriendViewModel get() {
        InviteFriendViewModel inviteFriendViewModelNewInstance = newInstance(this.referralCodeServiceManagerProvider.get(), this.userStateManagerProvider.get(), this.userLoginStateProvider.get(), this.pointOfSaleSourceProvider.get(), this.friendReferralOmnitureTrackingProvider.get(), this.stringSourceProvider.get(), this.fetchResourcesProvider.get(), this.featureSourceProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.branchUniversalObjectProvider.get(), this.linkPropertiesProvider.get(), this.brandProvider.get());
        InviteFriendViewModel_MembersInjector.injectDeviceUserAgentIdProvider(inviteFriendViewModelNewInstance, this.deviceUserAgentIdProvider.get());
        return inviteFriendViewModelNewInstance;
    }
}
