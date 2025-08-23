package com.expedia.bookings.account.fragment;

import com.expedia.account.user.IUserStateManager;
import com.expedia.account.user.ProductFlavourUserConfig;
import com.expedia.bookings.account.fragment.AccountSettingsFragment;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.launch.directword.AccountDirectWordViewModelFactory;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.profile.ProfileAccountSettingsUtil;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.loyalty.LoyaltyService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import com.expedia.p148vm.AccountSettingsFragmentViewModel;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccountSettingsFragment_Dependencies_Factory implements InterfaceC86007c<AccountSettingsFragment.Dependencies> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AccountSettingsFragmentViewModel> accountSettingsViewModelProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ClickstreamComponent> clickstreamComponentProvider;
    private final InterfaceC83974a<CommunicationCenterRepo> communicationCenterRepoProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<AccountDirectWordViewModelFactory> directWordViewModelFactoryProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigurationProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<FriendReferralLauncher> friendReferralLauncherProvider;
    private final InterfaceC83974a<FriendReferralOmnitureTracking> friendReferralOmnitureTrackingProvider;
    private final InterfaceC83974a<LaunchListLogic> launchListLogicProvider;
    private final InterfaceC83974a<LoyaltyService> loyaltyServiceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProfileAccountSettingsUtil> profileAccountSettingsUtilProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UISPrimeUserTraceIdFetcher> uisPrimeUserTraceIdFetcherProvider;
    private final InterfaceC83974a<IUserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<ProductFlavourUserConfig> userConfigurationProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebViewCookieHandler> webViewCookieHandlerProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public AccountSettingsFragment_Dependencies_Factory(InterfaceC83974a<AccountSettingsFragmentViewModel> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<LaunchListLogic> interfaceC83974a4, InterfaceC83974a<UISPrimeUserTraceIdFetcher> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a7, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a8, InterfaceC83974a<ProductFlavourUserConfig> interfaceC83974a9, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a10, InterfaceC83974a<ABTestEvaluator> interfaceC83974a11, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a12, InterfaceC83974a<LoyaltyService> interfaceC83974a13, InterfaceC83974a<StringSource> interfaceC83974a14, InterfaceC83974a<FeatureSource> interfaceC83974a15, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a16, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a17, InterfaceC83974a<AccountDirectWordViewModelFactory> interfaceC83974a18, InterfaceC83974a<CommunicationCenterRepo> interfaceC83974a19, InterfaceC83974a<WebViewCookieHandler> interfaceC83974a20, InterfaceC83974a<ProfileAccountSettingsUtil> interfaceC83974a21, InterfaceC83974a<ClickstreamComponent> interfaceC83974a22, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a23, InterfaceC83974a<BuildConfigProvider> interfaceC83974a24, InterfaceC83974a<TnLEvaluator> interfaceC83974a25) {
        this.accountSettingsViewModelProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.launchListLogicProvider = interfaceC83974a4;
        this.uisPrimeUserTraceIdFetcherProvider = interfaceC83974a5;
        this.endpointProvider = interfaceC83974a6;
        this.currencyCodeProvider = interfaceC83974a7;
        this.featureConfigurationProvider = interfaceC83974a8;
        this.userConfigurationProvider = interfaceC83974a9;
        this.userAccountRefresherProvider = interfaceC83974a10;
        this.abTestEvaluatorProvider = interfaceC83974a11;
        this.friendReferralOmnitureTrackingProvider = interfaceC83974a12;
        this.loyaltyServiceProvider = interfaceC83974a13;
        this.stringSourceProvider = interfaceC83974a14;
        this.featureSourceProvider = interfaceC83974a15;
        this.userLoginStateChangeListenerProvider = interfaceC83974a16;
        this.friendReferralLauncherProvider = interfaceC83974a17;
        this.directWordViewModelFactoryProvider = interfaceC83974a18;
        this.communicationCenterRepoProvider = interfaceC83974a19;
        this.webViewCookieHandlerProvider = interfaceC83974a20;
        this.profileAccountSettingsUtilProvider = interfaceC83974a21;
        this.clickstreamComponentProvider = interfaceC83974a22;
        this.webViewLauncherProvider = interfaceC83974a23;
        this.buildConfigProvider = interfaceC83974a24;
        this.tnLEvaluatorProvider = interfaceC83974a25;
    }

    public static AccountSettingsFragment_Dependencies_Factory create(InterfaceC83974a<AccountSettingsFragmentViewModel> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<LaunchListLogic> interfaceC83974a4, InterfaceC83974a<UISPrimeUserTraceIdFetcher> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a7, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a8, InterfaceC83974a<ProductFlavourUserConfig> interfaceC83974a9, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a10, InterfaceC83974a<ABTestEvaluator> interfaceC83974a11, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a12, InterfaceC83974a<LoyaltyService> interfaceC83974a13, InterfaceC83974a<StringSource> interfaceC83974a14, InterfaceC83974a<FeatureSource> interfaceC83974a15, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a16, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a17, InterfaceC83974a<AccountDirectWordViewModelFactory> interfaceC83974a18, InterfaceC83974a<CommunicationCenterRepo> interfaceC83974a19, InterfaceC83974a<WebViewCookieHandler> interfaceC83974a20, InterfaceC83974a<ProfileAccountSettingsUtil> interfaceC83974a21, InterfaceC83974a<ClickstreamComponent> interfaceC83974a22, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a23, InterfaceC83974a<BuildConfigProvider> interfaceC83974a24, InterfaceC83974a<TnLEvaluator> interfaceC83974a25) {
        return new AccountSettingsFragment_Dependencies_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25);
    }

    public static AccountSettingsFragment.Dependencies newInstance(AccountSettingsFragmentViewModel accountSettingsFragmentViewModel, IUserStateManager iUserStateManager, PointOfSaleSource pointOfSaleSource, LaunchListLogic launchListLogic, UISPrimeUserTraceIdFetcher uISPrimeUserTraceIdFetcher, EndpointProviderInterface endpointProviderInterface, CurrencyCodeProvider currencyCodeProvider, ProductFlavourFeatureConfig productFlavourFeatureConfig, ProductFlavourUserConfig productFlavourUserConfig, IUserAccountRefresher iUserAccountRefresher, ABTestEvaluator aBTestEvaluator, FriendReferralOmnitureTracking friendReferralOmnitureTracking, LoyaltyService loyaltyService, StringSource stringSource, FeatureSource featureSource, UserLoginStateChangeListener userLoginStateChangeListener, FriendReferralLauncher friendReferralLauncher, AccountDirectWordViewModelFactory accountDirectWordViewModelFactory, CommunicationCenterRepo communicationCenterRepo, WebViewCookieHandler webViewCookieHandler, ProfileAccountSettingsUtil profileAccountSettingsUtil, ClickstreamComponent clickstreamComponent, EGWebViewLauncher eGWebViewLauncher, BuildConfigProvider buildConfigProvider, TnLEvaluator tnLEvaluator) {
        return new AccountSettingsFragment.Dependencies(accountSettingsFragmentViewModel, iUserStateManager, pointOfSaleSource, launchListLogic, uISPrimeUserTraceIdFetcher, endpointProviderInterface, currencyCodeProvider, productFlavourFeatureConfig, productFlavourUserConfig, iUserAccountRefresher, aBTestEvaluator, friendReferralOmnitureTracking, loyaltyService, stringSource, featureSource, userLoginStateChangeListener, friendReferralLauncher, accountDirectWordViewModelFactory, communicationCenterRepo, webViewCookieHandler, profileAccountSettingsUtil, clickstreamComponent, eGWebViewLauncher, buildConfigProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AccountSettingsFragment.Dependencies get() {
        return newInstance(this.accountSettingsViewModelProvider.get(), this.userStateManagerProvider.get(), this.pointOfSaleSourceProvider.get(), this.launchListLogicProvider.get(), this.uisPrimeUserTraceIdFetcherProvider.get(), this.endpointProvider.get(), this.currencyCodeProvider.get(), this.featureConfigurationProvider.get(), this.userConfigurationProvider.get(), this.userAccountRefresherProvider.get(), this.abTestEvaluatorProvider.get(), this.friendReferralOmnitureTrackingProvider.get(), this.loyaltyServiceProvider.get(), this.stringSourceProvider.get(), this.featureSourceProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.friendReferralLauncherProvider.get(), this.directWordViewModelFactoryProvider.get(), this.communicationCenterRepoProvider.get(), this.webViewCookieHandlerProvider.get(), this.profileAccountSettingsUtilProvider.get(), this.clickstreamComponentProvider.get(), this.webViewLauncherProvider.get(), this.buildConfigProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
