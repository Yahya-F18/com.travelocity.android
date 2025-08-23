package com.expedia.p125lx.dependency;

import android.location.Location;
import bg.InlineNotification;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.IGraphQLLXServices;
import com.expedia.bookings.services.ILXServices;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.navigation.ItinLauncher;
import com.expedia.p125lx.common.DestinationInputHelper;
import com.expedia.p125lx.common.LXCustomerNotificationOptionalContextInputUtil;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource;
import com.expedia.p125lx.common.LXState;
import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.searchresults.onekey.OneKeyBannerInteraction;
import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.expedia.search.utils.SearchFormHelper;
import kotlin.jvm.functions.Function1;
import md0.NotificationOptionalContextInput;
import tj0.InterfaceC72640c0;
import vt3.C78331a;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXDependencySource_Factory implements InterfaceC86007c<LXDependencySource> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AnimationAnimatorSource> animationAnimatorSourceProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<LXCustomerNotificationOptionalContextInputUtil> customerNotificationOptionalContextUtilProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<DestinationInputHelper> destinationInputHelperProvider;
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<IGraphQLLXServices> graphQLLXServicesProvider;
    private final InterfaceC83974a<ItinFiltersSource> itinFiltersProvider;
    private final InterfaceC83974a<ItinLauncher> itinLauncherProvider;
    private final InterfaceC83974a<ItinSource> jsonUtilProvider;
    private final InterfaceC83974a<AbstractC80849q<Location>> locationObservableProvider;
    private final InterfaceC83974a<LXFilterTrackingSource> lxFilterTrackingProvider;
    private final InterfaceC83974a<LXInfositeTrackingSource> lxInfositeTrackingProvider;
    private final InterfaceC83974a<LXResultsMapper> lxResultsMapperProvider;
    private final InterfaceC83974a<LXResultsTrackingSource> lxResultsTrackingProvider;
    private final InterfaceC83974a<ILXServices> lxServicesProvider;
    private final InterfaceC83974a<LXState> lxStateProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<LXNavigator> navigatorProvider;
    private final InterfaceC83974a<INoOpAccountRefresher> noOpAccountRefresherProvider;
    private final InterfaceC83974a<C78331a<NotificationOptionalContextInput>> notificationOptionalContextSubjectProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;
    private final InterfaceC83974a<LXOneKeyLoyaltyDataSource> oneKeyDataSourceProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsSurveyProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<GrowthShareViewModel> socialSharingViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionV4ServicesProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionV4UtilsProvider;
    private final InterfaceC83974a<C78331a<OneKeyBannerInteraction>> swpAppliedProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<Function1<InlineNotification, UDSBannerWidgetViewModel>> udsBannerWidgetViewModelFactoryProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebCheckoutCookieManager> webCheckoutCookieManagerProvider;
    private final InterfaceC83974a<WebViewConfirmationUtilsSource> webViewConfirmationUtilsProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public LXDependencySource_Factory(InterfaceC83974a<ItinLauncher> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ILXServices> interfaceC83974a4, InterfaceC83974a<IGraphQLLXServices> interfaceC83974a5, InterfaceC83974a<LXState> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a8, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a9, InterfaceC83974a<ItinSource> interfaceC83974a10, InterfaceC83974a<LXResultsTrackingSource> interfaceC83974a11, InterfaceC83974a<LXInfositeTrackingSource> interfaceC83974a12, InterfaceC83974a<LXFilterTrackingSource> interfaceC83974a13, InterfaceC83974a<FontProvider> interfaceC83974a14, InterfaceC83974a<IFetchResources> interfaceC83974a15, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a16, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a17, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a18, InterfaceC83974a<PointOfSaleSource> interfaceC83974a19, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a20, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a21, InterfaceC83974a<DateTimeSource> interfaceC83974a22, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a23, InterfaceC83974a<ItinFiltersSource> interfaceC83974a24, InterfaceC83974a<SystemEventLogger> interfaceC83974a25, InterfaceC83974a<LXResultsMapper> interfaceC83974a26, InterfaceC83974a<DestinationInputHelper> interfaceC83974a27, InterfaceC83974a<BrandNameSource> interfaceC83974a28, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a29, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a30, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a31, InterfaceC83974a<AnimationAnimatorSource> interfaceC83974a32, InterfaceC83974a<AppTestingStateSource> interfaceC83974a33, InterfaceC83974a<RemoteLogger> interfaceC83974a34, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a35, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a36, InterfaceC83974a<Function1<InlineNotification, UDSBannerWidgetViewModel>> interfaceC83974a37, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a38, InterfaceC83974a<LXCustomerNotificationOptionalContextInputUtil> interfaceC83974a39, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a40, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a41, InterfaceC83974a<CalendarTracking> interfaceC83974a42, InterfaceC83974a<LXNavigator> interfaceC83974a43, InterfaceC83974a<LXOneKeyLoyaltyDataSource> interfaceC83974a44, InterfaceC83974a<TnLEvaluator> interfaceC83974a45, InterfaceC83974a<C78331a<OneKeyBannerInteraction>> interfaceC83974a46, InterfaceC83974a<QualtricsSurvey> interfaceC83974a47, InterfaceC83974a<BuildConfigProvider> interfaceC83974a48, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a49, InterfaceC83974a<SearchFormHelper> interfaceC83974a50, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a51) {
        this.itinLauncherProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.lxServicesProvider = interfaceC83974a4;
        this.graphQLLXServicesProvider = interfaceC83974a5;
        this.lxStateProvider = interfaceC83974a6;
        this.endpointProvider = interfaceC83974a7;
        this.userStateManagerProvider = interfaceC83974a8;
        this.noOpAccountRefresherProvider = interfaceC83974a9;
        this.jsonUtilProvider = interfaceC83974a10;
        this.lxResultsTrackingProvider = interfaceC83974a11;
        this.lxInfositeTrackingProvider = interfaceC83974a12;
        this.lxFilterTrackingProvider = interfaceC83974a13;
        this.fontProvider = interfaceC83974a14;
        this.fetchResourcesProvider = interfaceC83974a15;
        this.locationObservableProvider = interfaceC83974a16;
        this.suggestionV4UtilsProvider = interfaceC83974a17;
        this.suggestionV4ServicesProvider = interfaceC83974a18;
        this.pointOfSaleSourceProvider = interfaceC83974a19;
        this.posInfoProvider = interfaceC83974a20;
        this.socialSharingViewModelProvider = interfaceC83974a21;
        this.dateTimeSourceProvider = interfaceC83974a22;
        this.namedDrawableFinderProvider = interfaceC83974a23;
        this.itinFiltersProvider = interfaceC83974a24;
        this.systemEventLoggerProvider = interfaceC83974a25;
        this.lxResultsMapperProvider = interfaceC83974a26;
        this.destinationInputHelperProvider = interfaceC83974a27;
        this.brandNameSourceProvider = interfaceC83974a28;
        this.notificationSpinnerServiceProvider = interfaceC83974a29;
        this.webViewConfirmationUtilsProvider = interfaceC83974a30;
        this.userLoginStateChangeListenerProvider = interfaceC83974a31;
        this.animationAnimatorSourceProvider = interfaceC83974a32;
        this.appTestingStateSourceProvider = interfaceC83974a33;
        this.remoteLoggerProvider = interfaceC83974a34;
        this.webCheckoutCookieManagerProvider = interfaceC83974a35;
        this.webViewHeaderProvider = interfaceC83974a36;
        this.udsBannerWidgetViewModelFactoryProvider = interfaceC83974a37;
        this.notificationOptionalContextSubjectProvider = interfaceC83974a38;
        this.customerNotificationOptionalContextUtilProvider = interfaceC83974a39;
        this.udsDatePickerFactoryProvider = interfaceC83974a40;
        this.productFlavourFeatureConfigProvider = interfaceC83974a41;
        this.calendarTrackingProvider = interfaceC83974a42;
        this.navigatorProvider = interfaceC83974a43;
        this.oneKeyDataSourceProvider = interfaceC83974a44;
        this.tnLEvaluatorProvider = interfaceC83974a45;
        this.swpAppliedProvider = interfaceC83974a46;
        this.qualtricsSurveyProvider = interfaceC83974a47;
        this.buildConfigProvider = interfaceC83974a48;
        this.rumTrackerProvider = interfaceC83974a49;
        this.searchFormHelperProvider = interfaceC83974a50;
        this.egMapMemoryLoggerProvider = interfaceC83974a51;
    }

    public static LXDependencySource_Factory create(InterfaceC83974a<ItinLauncher> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ILXServices> interfaceC83974a4, InterfaceC83974a<IGraphQLLXServices> interfaceC83974a5, InterfaceC83974a<LXState> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a8, InterfaceC83974a<INoOpAccountRefresher> interfaceC83974a9, InterfaceC83974a<ItinSource> interfaceC83974a10, InterfaceC83974a<LXResultsTrackingSource> interfaceC83974a11, InterfaceC83974a<LXInfositeTrackingSource> interfaceC83974a12, InterfaceC83974a<LXFilterTrackingSource> interfaceC83974a13, InterfaceC83974a<FontProvider> interfaceC83974a14, InterfaceC83974a<IFetchResources> interfaceC83974a15, InterfaceC83974a<AbstractC80849q<Location>> interfaceC83974a16, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a17, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a18, InterfaceC83974a<PointOfSaleSource> interfaceC83974a19, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a20, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a21, InterfaceC83974a<DateTimeSource> interfaceC83974a22, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a23, InterfaceC83974a<ItinFiltersSource> interfaceC83974a24, InterfaceC83974a<SystemEventLogger> interfaceC83974a25, InterfaceC83974a<LXResultsMapper> interfaceC83974a26, InterfaceC83974a<DestinationInputHelper> interfaceC83974a27, InterfaceC83974a<BrandNameSource> interfaceC83974a28, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a29, InterfaceC83974a<WebViewConfirmationUtilsSource> interfaceC83974a30, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a31, InterfaceC83974a<AnimationAnimatorSource> interfaceC83974a32, InterfaceC83974a<AppTestingStateSource> interfaceC83974a33, InterfaceC83974a<RemoteLogger> interfaceC83974a34, InterfaceC83974a<WebCheckoutCookieManager> interfaceC83974a35, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a36, InterfaceC83974a<Function1<InlineNotification, UDSBannerWidgetViewModel>> interfaceC83974a37, InterfaceC83974a<C78331a<NotificationOptionalContextInput>> interfaceC83974a38, InterfaceC83974a<LXCustomerNotificationOptionalContextInputUtil> interfaceC83974a39, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a40, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a41, InterfaceC83974a<CalendarTracking> interfaceC83974a42, InterfaceC83974a<LXNavigator> interfaceC83974a43, InterfaceC83974a<LXOneKeyLoyaltyDataSource> interfaceC83974a44, InterfaceC83974a<TnLEvaluator> interfaceC83974a45, InterfaceC83974a<C78331a<OneKeyBannerInteraction>> interfaceC83974a46, InterfaceC83974a<QualtricsSurvey> interfaceC83974a47, InterfaceC83974a<BuildConfigProvider> interfaceC83974a48, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a49, InterfaceC83974a<SearchFormHelper> interfaceC83974a50, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a51) {
        return new LXDependencySource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39, interfaceC83974a40, interfaceC83974a41, interfaceC83974a42, interfaceC83974a43, interfaceC83974a44, interfaceC83974a45, interfaceC83974a46, interfaceC83974a47, interfaceC83974a48, interfaceC83974a49, interfaceC83974a50, interfaceC83974a51);
    }

    public static LXDependencySource newInstance(ItinLauncher itinLauncher, ABTestEvaluator aBTestEvaluator, StringSource stringSource, ILXServices iLXServices, IGraphQLLXServices iGraphQLLXServices, LXState lXState, EndpointProviderInterface endpointProviderInterface, IBaseUserStateManager iBaseUserStateManager, INoOpAccountRefresher iNoOpAccountRefresher, ItinSource itinSource, LXResultsTrackingSource lXResultsTrackingSource, LXInfositeTrackingSource lXInfositeTrackingSource, LXFilterTrackingSource lXFilterTrackingSource, FontProvider fontProvider, IFetchResources iFetchResources, AbstractC80849q<Location> abstractC80849q, ISuggestionV4Utils iSuggestionV4Utils, ISuggestionV4Services iSuggestionV4Services, PointOfSaleSource pointOfSaleSource, IPOSInfoProvider iPOSInfoProvider, GrowthShareViewModel growthShareViewModel, DateTimeSource dateTimeSource, NamedDrawableFinder namedDrawableFinder, ItinFiltersSource itinFiltersSource, SystemEventLogger systemEventLogger, LXResultsMapper lXResultsMapper, DestinationInputHelper destinationInputHelper, BrandNameSource brandNameSource, NotificationSpinnerService notificationSpinnerService, WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, UserLoginStateChangeListener userLoginStateChangeListener, AnimationAnimatorSource animationAnimatorSource, AppTestingStateSource appTestingStateSource, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager, WebViewHeaderProvider webViewHeaderProvider, Function1<InlineNotification, UDSBannerWidgetViewModel> function1, C78331a<NotificationOptionalContextInput> c78331a, LXCustomerNotificationOptionalContextInputUtil lXCustomerNotificationOptionalContextInputUtil, UDSDatePickerFactory uDSDatePickerFactory, ProductFlavourFeatureConfig productFlavourFeatureConfig, CalendarTracking calendarTracking, LXNavigator lXNavigator, LXOneKeyLoyaltyDataSource lXOneKeyLoyaltyDataSource, TnLEvaluator tnLEvaluator, C78331a<OneKeyBannerInteraction> c78331a2, QualtricsSurvey qualtricsSurvey, BuildConfigProvider buildConfigProvider, InterfaceC72640c0 interfaceC72640c0, SearchFormHelper searchFormHelper, EGMapMemoryLogger eGMapMemoryLogger) {
        return new LXDependencySource(itinLauncher, aBTestEvaluator, stringSource, iLXServices, iGraphQLLXServices, lXState, endpointProviderInterface, iBaseUserStateManager, iNoOpAccountRefresher, itinSource, lXResultsTrackingSource, lXInfositeTrackingSource, lXFilterTrackingSource, fontProvider, iFetchResources, abstractC80849q, iSuggestionV4Utils, iSuggestionV4Services, pointOfSaleSource, iPOSInfoProvider, growthShareViewModel, dateTimeSource, namedDrawableFinder, itinFiltersSource, systemEventLogger, lXResultsMapper, destinationInputHelper, brandNameSource, notificationSpinnerService, webViewConfirmationUtilsSource, userLoginStateChangeListener, animationAnimatorSource, appTestingStateSource, remoteLogger, webCheckoutCookieManager, webViewHeaderProvider, function1, c78331a, lXCustomerNotificationOptionalContextInputUtil, uDSDatePickerFactory, productFlavourFeatureConfig, calendarTracking, lXNavigator, lXOneKeyLoyaltyDataSource, tnLEvaluator, c78331a2, qualtricsSurvey, buildConfigProvider, interfaceC72640c0, searchFormHelper, eGMapMemoryLogger);
    }

    @Override // xt3.InterfaceC83974a
    public LXDependencySource get() {
        return newInstance(this.itinLauncherProvider.get(), this.abTestEvaluatorProvider.get(), this.stringSourceProvider.get(), this.lxServicesProvider.get(), this.graphQLLXServicesProvider.get(), this.lxStateProvider.get(), this.endpointProvider.get(), this.userStateManagerProvider.get(), this.noOpAccountRefresherProvider.get(), this.jsonUtilProvider.get(), this.lxResultsTrackingProvider.get(), this.lxInfositeTrackingProvider.get(), this.lxFilterTrackingProvider.get(), this.fontProvider.get(), this.fetchResourcesProvider.get(), this.locationObservableProvider.get(), this.suggestionV4UtilsProvider.get(), this.suggestionV4ServicesProvider.get(), this.pointOfSaleSourceProvider.get(), this.posInfoProvider.get(), this.socialSharingViewModelProvider.get(), this.dateTimeSourceProvider.get(), this.namedDrawableFinderProvider.get(), this.itinFiltersProvider.get(), this.systemEventLoggerProvider.get(), this.lxResultsMapperProvider.get(), this.destinationInputHelperProvider.get(), this.brandNameSourceProvider.get(), this.notificationSpinnerServiceProvider.get(), this.webViewConfirmationUtilsProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.animationAnimatorSourceProvider.get(), this.appTestingStateSourceProvider.get(), this.remoteLoggerProvider.get(), this.webCheckoutCookieManagerProvider.get(), this.webViewHeaderProvider.get(), this.udsBannerWidgetViewModelFactoryProvider.get(), this.notificationOptionalContextSubjectProvider.get(), this.customerNotificationOptionalContextUtilProvider.get(), this.udsDatePickerFactoryProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.calendarTrackingProvider.get(), this.navigatorProvider.get(), this.oneKeyDataSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.swpAppliedProvider.get(), this.qualtricsSurveyProvider.get(), this.buildConfigProvider.get(), this.rumTrackerProvider.get(), this.searchFormHelperProvider.get(), this.egMapMemoryLoggerProvider.get());
    }
}
