package com.expedia.bookings.launch;

import android.content.Context;
import android.location.Location;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bb2.InterfaceC6297a;
import bb2.InterfaceC6298b;
import bb2.InterfaceC6299c;
import bg.InlineNotification;
import com.appsflyer.AdRevenueScheme;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.aerofoil.AerofoilRepo;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.permissions.LocationPermission;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.reviews.ReviewSheetController;
import com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerFactory;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.SelectedTab;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.androidcommon.uilistitem.CategoricalRecommendationsItem;
import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem;
import com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel;
import com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem;
import com.expedia.bookings.androidcommon.uilistitem.LxActivityRecommendationsItem;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import com.expedia.bookings.androidcommon.uilistitem.OneKeyLoyaltyBannerItem;
import com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsToastFactory;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.enums.TemplateBrandID;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource;
import com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl;
import com.expedia.bookings.launch.mojo.MojoActionHandler;
import com.expedia.bookings.launch.template.TemplateID;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepo;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepo;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepo;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsQueryParams;
import com.expedia.bookings.services.chatbot.ChatBotAvailabilityChecker;
import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import com.expedia.bookings.services.geolocation.GeoLocationQueryParams;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalData;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataKt;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsQueryParams;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.mojo.MojoParams;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerQueryParams;
import com.expedia.bookings.services.personalizedoffers.PersonalizedOffersRecommendationRecommendationsQueryParams;
import com.expedia.bookings.services.recentlyViewed.RecentlyViewedV2Params;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams;
import com.expedia.bookings.services.trips.DeleteRecentSearchRepo;
import com.expedia.bookings.storefront.StorefrontDebounceProvider;
import com.expedia.bookings.storefront.StorefrontItemFactory;
import com.expedia.bookings.storefront.StorefrontState;
import com.expedia.bookings.storefront.action.StorefrontActionHandlerImpl;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactory;
import com.expedia.bookings.storefront.destinationtravelguide.DestinationTravelGuideItemHelper;
import com.expedia.bookings.storefront.effect.ShowSnackbar;
import com.expedia.bookings.storefront.effect.StorefrontEffect;
import com.expedia.bookings.storefront.fastnfurious.FnFStoreFrontItemFactory;
import com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelper;
import com.expedia.bookings.storefront.messagingcard.CouponCardItemProvider;
import com.expedia.bookings.storefront.mojo.MojoPlacement;
import com.expedia.bookings.storefront.mojo.SDUIMojoData;
import com.expedia.bookings.storefront.recommendations.PersonalizedOffersRecommendationBucketingHelper;
import com.expedia.bookings.storefront.sheets.StorefrontSheetItem;
import com.expedia.bookings.stories.domain.FetchStoriesCarouselUseCase;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.IWarmStartNameTracking;
import com.expedia.bookings.tracking.ReviewCollectionTracking;
import com.expedia.bookings.utils.DuetSurveyData;
import com.expedia.bookings.utils.FlowExtKt;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import com.expedia.cars.C13193R;
import com.expedia.cars.utils.Navigation;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.profile.WarmStartNameQueryParams;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.util.EGResultToSharedUIEGResultMapper;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
import com.google.android.gms.base.C18794R;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateState;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import fo.CategoricalRecommendationsModuleQuery;
import fo.DiscoveryRecentActivityModuleQuery;
import fo.DiscoveryRecommendationsModuleQuery;
import fw3.C28469j;
import gs2.C30621a;
import gs2.C30627g;
import gu.InsurtechProductCollectionQuery;
import hg3.C32087a;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.C46469e;
import ma.Error;
import md0.ChatbotIntentValueInput;
import md0.CoordinatesInput;
import md0.DiscoveryRecentActivityContextInput;
import md0.MojoContextInput;
import md0.TravelGuidePageContextInput;
import md0.af2;
import md0.bm2;
import md0.nh0;
import md0.p43;
import md0.qh0;
import md0.qo3;
import md0.s73;
import md0.t52;
import md0.uf0;
import md0.xx1;
import md0.zl2;
import o30.SavedUpcomingTripCarouselQuery;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import p326iw.OffersRecommendationsModuleQuery;
import p353jl.SweepstakesBannerQuery;
import p412ln.TravelShopCollectionsQuery;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p699wb.LoyaltyAccountSummaryQuery;
import p708wl.ChatbotConfigQuery;
import p709wm.DestinationTravelGuideRecommendationQuery;
import p709wm.GeoLocationQuery;
import p809zf.InlineNotificationQuery;
import re.ReferAFriendTile;
import s30.TripsToast;
import ss.AbandonedCheckoutPriceDetailsQuery;
import ss.AbandonedCheckoutQuery;
import ss.HomePrepareCheckoutMutation;
import tj0.InterfaceC72640c0;
import tj0.ViewUsable;
import u62.PrepareCheckoutState;
import us.HomePrepareCheckoutAction;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xj0.InterfaceC83041d;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000ä\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0085\u00042\u00020\u0001:\u0002\u0085\u0004BÌ\u0007\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000b\u0010\n\u001a\u00070\b¢\u0006\u0002\b\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\t\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u001d\u0010(\u001a\u0019\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0\u0017¢\u0006\u0002\b\t\u0012\u0006\u0010*\u001a\u00020)\u0012\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\u0017¢\u0006\u0002\b\t\u0012\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0\u0017¢\u0006\u0002\b\t\u0012\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u0017¢\u0006\u0002\b\t\u0012\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\u0017¢\u0006\u0002\b\t\u0012\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u0017¢\u0006\u0002\b\t\u0012\u0017\u0010<\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;0\u0017¢\u0006\u0002\b\t\u0012\u0006\u0010>\u001a\u00020=\u0012\u0017\u0010@\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020?0\u0017¢\u0006\u0002\b\t\u0012\u000b\u0010B\u001a\u00070A¢\u0006\u0002\b\t\u0012\u000b\u0010D\u001a\u00070C¢\u0006\u0002\b\t\u0012\u000b\u0010F\u001a\u00070E¢\u0006\u0002\b\t\u0012\u000b\u0010H\u001a\u00070G¢\u0006\u0002\b\t\u0012\u0017\u0010K\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0\u0017¢\u0006\u0002\b\t\u0012\u0017\u0010N\u001a\u0013\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0\u0017¢\u0006\u0002\b\t\u0012\u0017\u0010P\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020O0\u0017¢\u0006\u0002\b\t\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u0010T\u001a\u00020S\u0012\u0006\u0010V\u001a\u00020U\u0012\u0006\u0010X\u001a\u00020W\u0012\u0006\u0010Z\u001a\u00020Y\u0012\u0006\u0010\\\u001a\u00020[\u0012\u0006\u0010^\u001a\u00020]\u0012\u0006\u0010`\u001a\u00020_\u0012\u0006\u0010b\u001a\u00020a\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010f\u001a\u00020e\u0012\u0006\u0010h\u001a\u00020g\u0012\u0006\u0010j\u001a\u00020i\u0012\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020k\u0012\u0006\u0012\u0004\u0018\u00010l0\u0017¢\u0006\u0002\b\t\u0012\u0017\u0010p\u001a\u0013\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020o0\u0017¢\u0006\u0002\b\t\u0012\u0006\u0010r\u001a\u00020q\u0012\u0006\u0010t\u001a\u00020s\u0012\u0006\u0010v\u001a\u00020u\u0012\u0006\u0010x\u001a\u00020w\u0012\b\b\u0001\u0010z\u001a\u00020y\u0012\u0006\u0010|\u001a\u00020{\u0012\u0006\u0010~\u001a\u00020}\u0012\u0019\u0010\u0081\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u007f\u0012\u0005\u0012\u00030\u0080\u00010\u0017¢\u0006\u0002\b\t\u0012\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001\u0012\"\u0010\u0086\u0001\u001a\u001d\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u00010&\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0017¢\u0006\u0002\b\t\u0012\u0019\u0010\u0088\u0001\u001a\u0014\u0012\u0004\u0012\u000201\u0012\u0005\u0012\u00030\u0087\u00010\u0017¢\u0006\u0002\b\t\u0012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001\u0012\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001\u0012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001\u0012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001\u0012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001\u0012\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001\u0012\u001a\u0010\u0097\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0005\u0012\u00030\u0096\u00010\u0017¢\u0006\u0002\b\t\u0012\b\u0010\u0099\u0001\u001a\u00030\u0098\u0001\u0012\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001\u0012\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001\u0012\b\u0010\u009f\u0001\u001a\u00030\u009e\u0001\u0012\b\u0010¡\u0001\u001a\u00030 \u0001\u0012\b\u0010£\u0001\u001a\u00030¢\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001c\u0010¨\u0001\u001a\u00020I2\b\u0010§\u0001\u001a\u00030¦\u0001H\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J=\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010¯\u00012\u0007\u0010ª\u0001\u001a\u00020I2\n\b\u0002\u0010¬\u0001\u001a\u00030«\u00012\f\b\u0002\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J#\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010¯\u00012\u0007\u0010ª\u0001\u001a\u00020IH\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001a\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001d\u0010º\u0001\u001a\u00030«\u00012\b\u0010¹\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001a\u0010¼\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\b¼\u0001\u0010·\u0001J\u001a\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\b½\u0001\u0010·\u0001J\u001a\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\b¾\u0001\u0010·\u0001J\u001a\u0010¿\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\b¿\u0001\u0010·\u0001J\u001a\u0010À\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\bÀ\u0001\u0010·\u0001J\u001a\u0010Á\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010·\u0001J \u0010Â\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030°\u00010&0µ\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010·\u0001J#\u0010Ã\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u00012\u0007\u0010ª\u0001\u001a\u00020IH\u0002¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001a\u0010Å\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\bÅ\u0001\u0010·\u0001J\u001a\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\bÆ\u0001\u0010·\u0001J\u001a\u0010Ç\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010·\u0001J\u001a\u0010È\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010µ\u0001H\u0002¢\u0006\u0006\bÈ\u0001\u0010·\u0001J\u001d\u0010Ê\u0001\u001a\u00030«\u00012\b\u0010É\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001a\u0010Í\u0001\u001a\n\u0012\u0005\u0012\u00030Ì\u00010µ\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010·\u0001J\u001a\u0010Ï\u0001\u001a\n\u0012\u0005\u0012\u00030Î\u00010µ\u0001H\u0002¢\u0006\u0006\bÏ\u0001\u0010·\u0001J\u001c\u0010Ñ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00010µ\u0001H\u0002¢\u0006\u0006\bÑ\u0001\u0010·\u0001J\u001c\u0010Ó\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ò\u00010µ\u0001H\u0002¢\u0006\u0006\bÓ\u0001\u0010·\u0001J\u001c\u0010Õ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ô\u00010µ\u0001H\u0002¢\u0006\u0006\bÕ\u0001\u0010·\u0001J\u001c\u0010×\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ö\u00010µ\u0001H\u0002¢\u0006\u0006\b×\u0001\u0010·\u0001J\u001c\u0010Ù\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ø\u00010µ\u0001H\u0002¢\u0006\u0006\bÙ\u0001\u0010·\u0001J\u001a\u0010Û\u0001\u001a\n\u0012\u0005\u0012\u00030Ú\u00010¯\u0001H\u0002¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u0013\u0010Ý\u0001\u001a\u000201H\u0082@¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0013\u0010ß\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\bß\u0001\u0010à\u0001J\u0012\u0010á\u0001\u001a\u000201H\u0002¢\u0006\u0006\bá\u0001\u0010â\u0001J*\u0010ä\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030ã\u0001\u0018\u00010&0µ\u00012\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0006\bä\u0001\u0010å\u0001J$\u0010ç\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010æ\u00010µ\u00012\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0006\bç\u0001\u0010å\u0001J\u0013\u0010è\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\bè\u0001\u0010à\u0001J\u0013\u0010é\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\bé\u0001\u0010à\u0001J\u0012\u0010ê\u0001\u001a\u000201H\u0002¢\u0006\u0006\bê\u0001\u0010â\u0001J\u001c\u0010í\u0001\u001a\u0002012\b\u0010ì\u0001\u001a\u00030ë\u0001H\u0002¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0013\u0010ï\u0001\u001a\u00030«\u0001H\u0016¢\u0006\u0006\bï\u0001\u0010à\u0001J\u001c\u0010ñ\u0001\u001a\u0002012\b\u0010ð\u0001\u001a\u00030«\u0001H\u0016¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u001c\u0010õ\u0001\u001a\u00020n2\n\u0010ô\u0001\u001a\u0005\u0018\u00010ó\u0001¢\u0006\u0006\bõ\u0001\u0010ö\u0001J\u0011\u0010÷\u0001\u001a\u00030«\u0001¢\u0006\u0006\b÷\u0001\u0010à\u0001J$\u0010ù\u0001\u001a\u0002012\u0010\u0010ø\u0001\u001a\u000b\u0012\u0005\u0012\u00030ë\u0001\u0018\u00010&H\u0016¢\u0006\u0006\bù\u0001\u0010ú\u0001J\u0012\u0010û\u0001\u001a\u000201H\u0016¢\u0006\u0006\bû\u0001\u0010â\u0001J\u0012\u0010ü\u0001\u001a\u000201H\u0016¢\u0006\u0006\bü\u0001\u0010â\u0001J\u0012\u0010ý\u0001\u001a\u000201H\u0016¢\u0006\u0006\bý\u0001\u0010â\u0001J\u0012\u0010þ\u0001\u001a\u000201H\u0016¢\u0006\u0006\bþ\u0001\u0010â\u0001J\u0012\u0010ÿ\u0001\u001a\u000201H\u0016¢\u0006\u0006\bÿ\u0001\u0010â\u0001J\u001c\u0010\u0082\u0002\u001a\u0002012\b\u0010\u0081\u0002\u001a\u00030\u0080\u0002H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u0012\u0010\u0084\u0002\u001a\u000201H\u0016¢\u0006\u0006\b\u0084\u0002\u0010â\u0001J\u0012\u0010\u0085\u0002\u001a\u000201H\u0016¢\u0006\u0006\b\u0085\u0002\u0010â\u0001J\u0012\u0010\u0086\u0002\u001a\u000201H\u0016¢\u0006\u0006\b\u0086\u0002\u0010â\u0001J\u0012\u0010\u0087\u0002\u001a\u000201H\u0016¢\u0006\u0006\b\u0087\u0002\u0010â\u0001J\u0010\u0010\u0088\u0002\u001a\u000201¢\u0006\u0006\b\u0088\u0002\u0010â\u0001J\u0010\u0010\u0089\u0002\u001a\u000201¢\u0006\u0006\b\u0089\u0002\u0010â\u0001J\u0012\u0010\u008a\u0002\u001a\u000201H\u0014¢\u0006\u0006\b\u008a\u0002\u0010â\u0001J\u001c\u0010\u008d\u0002\u001a\u0002012\b\u0010\u008c\u0002\u001a\u00030\u008b\u0002H\u0016¢\u0006\u0006\b\u008d\u0002\u0010\u008e\u0002J\u001c\u0010\u0091\u0002\u001a\u0002012\b\u0010\u0090\u0002\u001a\u00030\u008f\u0002H\u0016¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J\u001c\u0010\u0094\u0002\u001a\u0002012\b\u0010\u0090\u0002\u001a\u00030\u0093\u0002H\u0016¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002J\u0012\u0010\u0096\u0002\u001a\u000201H\u0016¢\u0006\u0006\b\u0096\u0002\u0010â\u0001J\u001c\u0010\u0098\u0002\u001a\u0002012\b\u0010\u0097\u0002\u001a\u00030«\u0001H\u0016¢\u0006\u0006\b\u0098\u0002\u0010ò\u0001J\u0013\u0010\u0099\u0002\u001a\u00030«\u0001H\u0016¢\u0006\u0006\b\u0099\u0002\u0010à\u0001J\u001c\u0010\u009c\u0002\u001a\u0002012\b\u0010\u009b\u0002\u001a\u00030\u009a\u0002H\u0016¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J\u001e\u0010\u009f\u0002\u001a\u0002012\n\u0010\u009e\u0002\u001a\u0005\u0018\u00010ë\u0001H\u0016¢\u0006\u0006\b\u009f\u0002\u0010î\u0001J\u001e\u0010¡\u0002\u001a\u0002012\n\u0010 \u0002\u001a\u0005\u0018\u00010ë\u0001H\u0016¢\u0006\u0006\b¡\u0002\u0010î\u0001J3\u0010¥\u0002\u001a\u0002012\b\u0010\u0090\u0002\u001a\u00030¢\u00022\u0015\u0010¤\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0080\u0002\u0012\u0004\u0012\u0002010£\u0002H\u0016¢\u0006\u0006\b¥\u0002\u0010¦\u0002J\u001e\u0010©\u0002\u001a\u0002012\n\u0010¨\u0002\u001a\u0005\u0018\u00010§\u0002H\u0016¢\u0006\u0006\b©\u0002\u0010ª\u0002J\u0012\u0010«\u0002\u001a\u000201H\u0016¢\u0006\u0006\b«\u0002\u0010â\u0001J.\u0010°\u0002\u001a\u0002012\b\u0010\u00ad\u0002\u001a\u00030¬\u00022\u0010\u0010¯\u0002\u001a\u000b\u0012\u0004\u0012\u000201\u0018\u00010®\u0002H\u0016¢\u0006\u0006\b°\u0002\u0010±\u0002R\u001a\u0010\n\u001a\u00070\b¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010²\u0002R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010³\u0002R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010´\u0002R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010µ\u0002R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010¶\u0002R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010·\u0002R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010¸\u0002R&\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010¹\u0002R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010º\u0002R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010»\u0002R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010¼\u0002R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010½\u0002R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010¾\u0002R,\u0010(\u001a\u0019\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010¹\u0002R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010¿\u0002R&\u0010-\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010¹\u0002R&\u00100\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010¹\u0002R&\u00103\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010¹\u0002R&\u00106\u001a\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010¹\u0002R&\u00109\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010¹\u0002R&\u0010<\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010¹\u0002R\u0015\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010À\u0002R&\u0010@\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020?0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b@\u0010¹\u0002R\u001a\u0010B\u001a\u00070A¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010Á\u0002R\u001a\u0010D\u001a\u00070C¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010Â\u0002R\u001a\u0010F\u001a\u00070E¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010Ã\u0002R\u001a\u0010H\u001a\u00070G¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bH\u0010Ä\u0002R&\u0010K\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010¹\u0002R&\u0010N\u001a\u0013\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bN\u0010¹\u0002R&\u0010P\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020O0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010¹\u0002R\u0015\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010Å\u0002R\u0015\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bT\u0010Æ\u0002R\u0015\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010Ç\u0002R\u0015\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bX\u0010È\u0002R\u0015\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010É\u0002R\u0015\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\\\u0010Ê\u0002R\u0015\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b^\u0010Ë\u0002R\u0015\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010Ì\u0002R\u0015\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010Í\u0002R\u0015\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010Î\u0002R(\u0010m\u001a\u0015\u0012\u0004\u0012\u00020k\u0012\u0006\u0012\u0004\u0018\u00010l0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bm\u0010¹\u0002R&\u0010p\u001a\u0013\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020o0\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010¹\u0002R\u0015\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010Ï\u0002R\u0015\u0010t\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bt\u0010Ð\u0002R\u0015\u0010v\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bv\u0010Ñ\u0002R\u0015\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bx\u0010Ò\u0002R\u0015\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010Ó\u0002R\u0015\u0010|\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010Ô\u0002R\u0015\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b~\u0010Õ\u0002R)\u0010\u0081\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u007f\u0012\u0005\u0012\u00030\u0080\u00010\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010¹\u0002R2\u0010\u0086\u0001\u001a\u001d\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u00010&\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010¹\u0002R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010Ö\u0002R\u0018\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010×\u0002R\u0018\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010Ø\u0002R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010Ù\u0002R\u0018\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010Ú\u0002R*\u0010\u0097\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0005\u0012\u00030\u0096\u00010\u0017¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010¹\u0002R\u0018\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010Û\u0002R\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010Ü\u0002R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010Ý\u0002R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010Þ\u0002R\u0018\u0010¡\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010ß\u0002R\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010à\u0002R\u001c\u0010â\u0002\u001a\u0005\u0018\u00010á\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0002\u0010ã\u0002R\u001f\u0010å\u0002\u001a\n\u0012\u0005\u0012\u00030ë\u00010ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0002\u0010æ\u0002R\u001a\u0010ï\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ç\u0002R\u001a\u0010è\u0002\u001a\u00030«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010ç\u0002R\u001a\u0010é\u0002\u001a\u00030«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0002\u0010ç\u0002R\u0018\u0010ê\u0002\u001a\u00030ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0002\u0010ë\u0002R\u0018\u0010ì\u0002\u001a\u00030ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0002\u0010ë\u0002R\u001f\u0010î\u0002\u001a\n\u0012\u0005\u0012\u00030\u0080\u00020í\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0002\u0010ï\u0002R*\u0010ð\u0002\u001a\u00030«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bð\u0002\u0010ç\u0002\u001a\u0006\bð\u0002\u0010à\u0001\"\u0006\bñ\u0002\u0010ò\u0001R/\u0010É\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010ä\u00028\u0006X\u0087\u0004¢\u0006\u0018\n\u0006\bÉ\u0001\u0010æ\u0002\u0012\u0006\bó\u0002\u0010â\u0001\u001a\u0006\bÉ\u0001\u0010ò\u0002R\u001f\u0010ô\u0002\u001a\n\u0012\u0005\u0012\u00030«\u00010ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0002\u0010æ\u0002R!\u0010ö\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010õ\u00020ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0002\u0010æ\u0002R!\u0010ø\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010÷\u00020ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0002\u0010æ\u0002R!\u0010þ\u0002\u001a\u00030ù\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bú\u0002\u0010û\u0002\u001a\u0006\bü\u0002\u0010ý\u0002R\u0018\u0010ÿ\u0002\u001a\u00030«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0002\u0010ç\u0002R\u0017\u0010\u0080\u0003\u001a\u0002048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0003\u0010\u0081\u0003R\u0017\u0010\u0082\u0003\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0003\u0010\u0083\u0003R\u0017\u0010\u0084\u0003\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0003\u0010\u0085\u0003R\u0017\u0010\u0086\u0003\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0003\u0010\u0087\u0003R\u0017\u0010\u0088\u0003\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0003\u0010\u0089\u0003R\u0017\u0010\u008a\u0003\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0003\u0010\u008b\u0003R\u0017\u0010\u008c\u0003\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0003\u0010\u008d\u0003R\u0017\u0010\u008e\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0003\u0010\u008f\u0003R\u0017\u0010\u0090\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0003\u0010\u008f\u0003R\u0017\u0010\u0091\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0003\u0010\u008f\u0003R\u0017\u0010\u0092\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0003\u0010\u008f\u0003R\u0017\u0010\u0093\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0003\u0010\u008f\u0003R\u0017\u0010\u0094\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0003\u0010\u008f\u0003R\u0017\u0010\u0095\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0003\u0010\u008f\u0003R\u0017\u0010\u0096\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0003\u0010\u008f\u0003R\u0017\u0010\u0097\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0003\u0010\u008f\u0003R\u0017\u0010\u0098\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0003\u0010\u008f\u0003R\u0017\u0010\u0099\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0003\u0010\u008f\u0003R\u0017\u0010\u009a\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0003\u0010\u008f\u0003R\u0017\u0010\u009b\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u008f\u0003R\u0017\u0010\u009c\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0003\u0010\u008f\u0003R\u0017\u0010\u009d\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0003\u0010\u008f\u0003R\u0017\u0010\u009e\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0003\u0010\u008f\u0003R\u0017\u0010\u009f\u0003\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0003\u0010\u008f\u0003R\u001a\u0010 \u0003\u001a\u0005\u0018\u00010ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0003\u0010ë\u0002R\u0018\u0010¢\u0003\u001a\u00030¡\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0003\u0010£\u0003R#\u0010¥\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¤\u00030¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0003\u0010¦\u0003R\u001f\u0010§\u0003\u001a\n\u0012\u0005\u0012\u00030«\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0003\u0010¦\u0003R$\u0010¨\u0003\u001a\n\u0012\u0005\u0012\u00030«\u00010¯\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0003\u0010¦\u0003\u001a\u0006\b©\u0003\u0010Ü\u0001R\u001f\u0010«\u0003\u001a\n\u0012\u0005\u0012\u00030ª\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0003\u0010¦\u0003R)\u0010\u00ad\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¬\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0003\u0010®\u0003\u0012\u0006\b¯\u0003\u0010â\u0001R#\u0010\u009e\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ë\u00010ä\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010æ\u0002R!\u0010±\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010°\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0003\u0010®\u0003R\u001f\u0010²\u0003\u001a\n\u0012\u0005\u0012\u00030«\u00010ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0003\u0010æ\u0002R!\u0010´\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010³\u00030ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0003\u0010æ\u0002R-\u0010·\u0003\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030ë\u0001\u0012\u0005\u0012\u00030¶\u00030µ\u00030ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0003\u0010æ\u0002R&\u0010º\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¹\u00030¸\u00030ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0003\u0010æ\u0002R\u001f\u0010¼\u0003\u001a\n\u0012\u0005\u0012\u00030»\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0003\u0010®\u0003R \u0010½\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010O0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0003\u0010®\u0003R)\u0010¾\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010¯\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¾\u0003\u0010¦\u0003\u001a\u0006\b¿\u0003\u0010Ü\u0001R*\u0010Á\u0003\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u0001\u0018\u00010À\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0003\u0010¦\u0003R$\u0010Â\u0003\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0003\u0010®\u0003R \u0010Ã\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010'0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0003\u0010®\u0003R!\u0010Å\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ä\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0003\u0010®\u0003R\u001f\u0010Ç\u0003\u001a\n\u0012\u0005\u0012\u00030Æ\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0003\u0010®\u0003R\u001f\u0010É\u0003\u001a\n\u0012\u0005\u0012\u00030È\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0003\u0010®\u0003R\u001f\u0010Ë\u0003\u001a\n\u0012\u0005\u0012\u00030Ê\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0003\u0010®\u0003R\u001f\u0010Í\u0003\u001a\n\u0012\u0005\u0012\u00030Ì\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0003\u0010®\u0003R\u001f\u0010Ï\u0003\u001a\n\u0012\u0005\u0012\u00030Î\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0003\u0010®\u0003R!\u0010Ð\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0003\u0010®\u0003R\u001f\u0010Ò\u0003\u001a\n\u0012\u0005\u0012\u00030Ñ\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0003\u0010®\u0003R\u001f\u0010Ô\u0003\u001a\n\u0012\u0005\u0012\u00030Ó\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0003\u0010®\u0003R!\u0010Ö\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Õ\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0003\u0010®\u0003R \u0010×\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010,0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0003\u0010®\u0003R\u001f\u0010Ù\u0003\u001a\n\u0012\u0005\u0012\u00030Ø\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0003\u0010¦\u0003R&\u0010Û\u0003\u001a\u0011\u0012\u0005\u0012\u00030ë\u0001\u0012\u0005\u0012\u00030«\u00010Ú\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0003\u0010Ü\u0003R!\u0010Þ\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ý\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0003\u0010¦\u0003R'\u0010à\u0003\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030ß\u0003\u0018\u00010&0¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0003\u0010¦\u0003R\u001f\u0010á\u0003\u001a\n\u0012\u0005\u0012\u00030Ú\u00010ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0003\u0010æ\u0002R\u001f\u0010â\u0003\u001a\n\u0012\u0005\u0012\u00030Ú\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0003\u0010¦\u0003R%\u0010ã\u0003\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030÷\u00020&0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0003\u0010®\u0003R\u0018\u0010å\u0003\u001a\u00030ä\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0003\u0010æ\u0003R%\u0010è\u0003\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ç\u00030&0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0003\u0010®\u0003R\u0018\u0010é\u0003\u001a\u00030«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0003\u0010ç\u0002R&\u0010í\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ì\u00030ë\u00030ê\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0003\u0010î\u0003R.\u0010ð\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ì\u00030ë\u00030ï\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bð\u0003\u0010ñ\u0003\u001a\u0006\bò\u0003\u0010ó\u0003R'\u0010ô\u0003\u001a\n\u0012\u0005\u0012\u00030«\u00010¯\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bô\u0003\u0010¦\u0003\u001a\u0006\bô\u0003\u0010Ü\u0001R\u001f\u0010õ\u0003\u001a\n\u0012\u0005\u0012\u00030«\u00010ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0003\u0010æ\u0002R\u001f\u0010ø\u0003\u001a\n\u0012\u0005\u0012\u00030÷\u00030ö\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0003\u0010ù\u0003R'\u0010ú\u0003\u001a\n\u0012\u0005\u0012\u00030÷\u00030µ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bú\u0003\u0010®\u0003\u001a\u0006\bû\u0003\u0010·\u0001R'\u0010ý\u0003\u001a\n\u0012\u0005\u0012\u00030ü\u00030µ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bý\u0003\u0010®\u0003\u001a\u0006\bþ\u0003\u0010·\u0001R\u001f\u0010\u0080\u0004\u001a\n\u0012\u0005\u0012\u00030ë\u00010ÿ\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0004\u0010\u0081\u0004R\u0017\u0010\u0084\u0004\u001a\u00020k8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0082\u0004\u0010\u0083\u0004¨\u0006\u0086\u0004"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragmentViewModelImpl;", "Lcom/expedia/bookings/launch/PhoneLaunchFragmentViewModel;", "Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityChecker;", "chatBotAvailabilityChecker", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "deviceTypeSource", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "inMemoryItins", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;", "Lkotlin/jvm/JvmSuppressWildcards;", "lastActivitySignalRepo", "Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelper;", "bucketingHelper", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "categoricalRecommendationsBucketingHelper", "Lxs3/b;", "compositeDisposable", "Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProvider;", "couponCardItemProvider", "Lcom/expedia/bookings/storefront/StorefrontDebounceProvider;", "debounceProvider", "Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelper;", "destinationTravelGuideItemHelper", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "Lwm/i$j;", "destinationTravelGuideRepo", "Lcom/expedia/util/EGResultToSharedUIEGResultMapper;", "egResultToSharedUIEGResultMapper", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "launchListLogic", "Lcom/expedia/bookings/launch/LaunchTracking;", "launchTracking", "Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelper;", "lxActivityRecommendationsBucketingHelper", "Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "tripReviewCollectionTracking", "Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", "", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "merchRepo", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "networkStatusProvider", "Lcom/expedia/bookings/data/oneidentity/InlineNotificationQueryParams;", "Lzf/a$b;", "oneIdentityBannerRepo", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerQueryParams;", "Lsw/a$b;", "oneKeyLoyaltyBannerRepo", "", "Lgu/d$c;", "insurtechProductCollectionRepo", "Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRecommendationRecommendationsQueryParams;", "Liw/a$b;", "personalizedOffersRecommendationRepo", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsQueryParams;", "Lfo/a$e;", "categoricalRecommendationsRepo", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsQueryParams;", "Lfo/d$b;", "lxActivityRecommendationRepo", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "priceInsightRepoHandler", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "recentSearchCarouselRepo", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepo;", "abandonedCheckoutRepo", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepo;", "deleteRecentSearchRepo", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;", "prepareCheckoutRepo", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;", "abandonedCheckoutPriceDetailRepo", "Lcom/expedia/bookings/services/mojo/MojoParams;", "Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "mojoDataRepo", "Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2Params;", "Lfo/c$b;", "recentlyViewedV2Repo", "Lo30/f$h;", "savedUpComingRepo", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/storefront/StorefrontItemFactory;", "storefrontItemFactory", "Lcom/expedia/bookings/storefront/fastnfurious/FnFStoreFrontItemFactory;", "fnfStoreFrontItemFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "toastFactory", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "tripFolderOfflineDataSource", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "tripsSnackbarViewModelFactory", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "uisPrimeFetcher", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;", "rafGraphqlServiceRepo", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "tabLayoutEventProducer", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/profile/WarmStartNameQueryParams;", "Lwb/k0$e;", "loyaltyAccountSummaryRepo", "Lcom/expedia/bookings/services/geolocation/GeoLocationQueryParams;", "Lwm/n$c;", "geoLocationRepo", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tracking/IWarmStartNameTracking;", "tracking", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "Lkotlin/coroutines/CoroutineContext;", "backgroundCoroutineContext", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "Lcom/expedia/bookings/stories/domain/FetchStoriesCarouselUseCase;", "fetchStoriesCarouselUseCase", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", "Ld00/e$h;", "tripReviewCollectionRepo", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerFactory;", "reviewsSheetControllerFactory", "Lmd0/oz;", "Lwl/a$b;", "chatBotRepo", "Ljl/c$d;", "sweepstakesBannerRepo", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "engagementBucketingUtil", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/bookings/launch/template/TemplateOrderingUseCase;", "templateOrderingUseCase", "Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "isOneKeyEnabledSource", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "oneKeyUser", "Lmd0/qo3;", "Lln/a$h;", "destinationCollectionsRepo", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtricsSurvey", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lxj0/d;", "templateDataProvider", "Lcom/expedia/bookings/launch/mojo/MojoActionHandler;", "mojoActionHandler", "Lhg3/a;", "aiAgentHelper", "Lcom/expedia/bookings/aerofoil/AerofoilRepo;", "aerofoil", "<init>", "(Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityChecker;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelper;Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;Lxs3/b;Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProvider;Lcom/expedia/bookings/storefront/StorefrontDebounceProvider;Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelper;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/util/EGResultToSharedUIEGResultMapper;Lcom/expedia/bookings/launch/widget/LaunchListLogic;Lcom/expedia/bookings/launch/LaunchTracking;Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelper;Lcom/expedia/bookings/tracking/ReviewCollectionTracking;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepo;Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepo;Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Ltj0/c0;Lcom/expedia/bookings/storefront/StorefrontItemFactory;Lcom/expedia/bookings/storefront/fastnfurious/FnFStoreFrontItemFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tracking/IWarmStartNameTracking;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/bookings/stories/domain/FetchStoriesCarouselUseCase;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerFactory;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/bookings/launch/template/TemplateOrderingUseCase;Lcom/expedia/bookings/launch/OneKeyEnabledSource;Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/bookings/loyalty/OneKeyUser;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/survey/QualtricsSurvey;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lxj0/d;Lcom/expedia/bookings/launch/mojo/MojoActionHandler;Lhg3/a;Lcom/expedia/bookings/aerofoil/AerofoilRepo;)V", "Lcom/expedia/bookings/storefront/mojo/MojoPlacement;", AdRevenueScheme.PLACEMENT, "getMojoParams", "(Lcom/expedia/bookings/storefront/mojo/MojoPlacement;)Lcom/expedia/bookings/services/mojo/MojoParams;", Navigation.CAR_SEARCH_PARAMS, "", "isFnFVersion", "Lmd0/s73;", "lob", "Law3/s0;", "Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "getFlowForMojo", "(Lcom/expedia/bookings/services/mojo/MojoParams;ZLmd0/s73;)Law3/s0;", "getFlowForAerofoil", "(Lcom/expedia/bookings/services/mojo/MojoParams;)Law3/s0;", "Law3/i;", "merchHeroAerofoilData", "()Law3/i;", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "tnl", "shouldLoadMojoData", "(Lcom/expedia/bookings/data/tnl/TnLMVTValue;)Z", "mojoNextUpcomingAndTripsData", "mojoMerchTilesData", "mojoSlimBrandMessagingData", "mojoMerchHeroData", "mojoSavedTripsData", "mojoSnowflakeData", "mojoRecentSearchesData", "mojoFastNFuriousComponent", "(Lcom/expedia/bookings/services/mojo/MojoParams;)Law3/i;", "mojoRTBData", "mojoPromotionsData", "mojoDealsBannerData", "mojoSavingFootnotesData", "isSignedIn", "shouldLoadRecentlyViewedV2", "(Z)Z", "Lcom/expedia/bookings/androidcommon/uilistitem/PersonalizedOffersRecommendationItem;", "getPersonalizedOffersRecommendation", "Lcom/expedia/bookings/androidcommon/uilistitem/CategoricalRecommendationsItem;", "getCategoricalRecommendations", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelGuideItem;", "getDestinationTravelGuideItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;", "getDestinationTravelCollections", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "getUserProfileDetails", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "getGeoLocationDetails", "Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;", "insurtechProductCollectionCarousel", "Lcom/eg/android/core/template/models/TemplateState;", "fetchTemplateState", "()Law3/s0;", "updateTemplate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableMojoFeaturesOnVrbo", "()Z", "refreshMessagingCard", "()V", "Lbg/a$j;", "getFlowForRafUsingSurface", "(Lcom/expedia/bookings/utils/IRAFGraphqlServiceRepo;)Law3/i;", "Lre/cc0;", "getFlowForRaf", "isAdaptexMetadataValid", "canSendAdaptexAttempt", "sendTemplateAdaptexAttemptEvent", "", GrowthMobileProviderImpl.MESSAGE, "displayToastErrorMessage", "(Ljava/lang/String;)V", "isFragmentInitialCreation", "created", "setIsFragmentInitialCreation", "(Z)V", "Landroid/location/Location;", "location", "getGeoLocationQueryParams", "(Landroid/location/Location;)Lcom/expedia/bookings/services/geolocation/GeoLocationQueryParams;", "shouldLoadSavedUpcomingTrip", "urls", "fireBeacon", "(Ljava/util/List;)V", "navigateToMarquee", "navigateToSponsoredContent", "smoothScrollToTop", "stopHomePerformanceTracker", "refresh", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "storefrontAction", "addPendingAction", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;)V", "closeAbandonedCheckoutAction", "closeReviewsSheet", "openChatbot", "onStart", "refreshMarquee", "refreshSponsoredContent", "onCleared", "Lbb2/a;", "interaction", "handle", "(Lbb2/a;)V", "Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexAttemptAction;", "action", "handleTemplateComponentAdaptexAttempt", "(Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexAttemptAction;)V", "Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexSuccessAction;", "handleTemplateComponentAdaptexSuccess", "(Lcom/expedia/bookings/androidcommon/action/TemplateComponentAdaptexSuccessAction;)V", "invalidateAdaptexAttempt", "value", "setShouldRefreshTemplate", "getShouldRefreshTemplate", "Landroid/content/Context;", "context", "handleDuetSurveyLaunch", "(Landroid/content/Context;)V", "abandonedCheckoutId", "fetchFinishBookingPriceDetails", "recentSearchId", "deleteRecentSearchItem", "Lcom/expedia/bookings/androidcommon/action/MojoAction;", "Lkotlin/Function1;", "handleAction", "handleMojoAction", "(Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;)V", "Lus/f0;", "prepareCheckout", "prepareCheckoutAction", "(Lus/f0;)V", "resetPrepareCheckoutState", "Ldn/g9;", "toast", "Lkotlin/Function0;", "toastAction", "displayWishlistToast", "(Ldn/g9;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;", "Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelper;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "Lxs3/b;", "Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProvider;", "Lcom/expedia/bookings/storefront/StorefrontDebounceProvider;", "Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelper;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/util/EGResultToSharedUIEGResultMapper;", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "Lcom/expedia/bookings/launch/LaunchTracking;", "Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelper;", "Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepo;", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepo;", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;", "Ltj0/c0;", "Lcom/expedia/bookings/storefront/StorefrontItemFactory;", "Lcom/expedia/bookings/storefront/fastnfurious/FnFStoreFrontItemFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tracking/IWarmStartNameTracking;", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Lcom/expedia/bookings/stories/domain/FetchStoriesCarouselUseCase;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/bookings/launch/template/TemplateOrderingUseCase;", "Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lxj0/d;", "Lcom/expedia/bookings/launch/mojo/MojoActionHandler;", "Lhg3/a;", "Lcom/expedia/bookings/aerofoil/AerofoilRepo;", "Lmd0/m50;", "coordinatesInput", "Lmd0/m50;", "Law3/e0;", "userId", "Law3/e0;", "Z", "isMarqueeAdClicked", "isSponsoredContentClicked", "warmStartNameString", "Ljava/lang/String;", "signInTitle", "Ljava/util/Queue;", "pendingActionQueue", "Ljava/util/Queue;", "isHomeViewUsable", "setHomeViewUsable", "()Law3/e0;", "isSignedIn$annotations", "shouldLoadChatbot", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "couponCard", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "storiesCarousel", "Lvj0/d;", "sharedUiSignalProvider$delegate", "Lkotlin/Lazy;", "getSharedUiSignalProvider", "()Lvj0/d;", "sharedUiSignalProvider", "useNewLastActivitySignal", "persOffersRecParams", "Lcom/expedia/bookings/services/personalizedoffers/PersonalizedOffersRecommendationRecommendationsQueryParams;", "categoricalRecommendationsParams", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsQueryParams;", "lxActivityRecParams", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsQueryParams;", "travelGuidePersonalizedQueryParams", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "oneKeyLoyaltyBannerQueryParams", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerQueryParams;", "oneIdentityBannerQueryParams", "Lcom/expedia/bookings/data/oneidentity/InlineNotificationQueryParams;", "recentlyViewedV2Params", "Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2Params;", "mojoNextUpcomingAndTripParams", "Lcom/expedia/bookings/services/mojo/MojoParams;", "mojoSavedTripsAllLOBsParams", "mojoMerchHeroParams", "mojoSlimBrandMessagingParams", "mojoMerchTilesParams", "mojoSnowflakeParams", "mojoRecentSearchesAllLOBsParams", "mojoRecentSearchesStaysParams", "mojoRecentSearchesFlightsParams", "mojoRecentSearchesCarsParams", "mojoRecentSearchesPackagesParams", "mojoRecentSearchesActivitiesParams", "mojoRTBParams", "mojoPromotionsParams", "mojoDealsBannerParams", "mojoSavingFootnotesParams", "merchHeroAerofoilParams", "templateId", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "templateRequestInput", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", LastActivitySignalDataKt.LAST_ACTIVITY_SIGNAL_KEY, "Law3/s0;", "fastNFuriousExperience", "showRecentSearches", "getShowRecentSearches", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "recentSearchesCarousel", "Lss/b$d;", "abandonedCheckout", "Law3/i;", "getAbandonedCheckout$annotations", "Lss/a$c;", "fybPriceDetails", "isFybPriceDetailedErrorState", "Lu62/j0;", "prepareCheckoutState", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "mojoBottomSheets", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/StateProperty;", "mojoLocalStateProperties", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "recentlyViewedV2", "savedUpcomingTrip", "tripsReviewCollectionStateFlow", "getTripsReviewCollectionStateFlow$project_travelocityRelease", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "chatBotConfig", "merchCampaigns", "merchHero", "Lcom/expedia/bookings/androidcommon/uilistitem/LxActivityRecommendationsItem;", "lxActivityRecommendation", "Lcom/expedia/bookings/launch/HomeFYBState;", "homeFYBV2State", "Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;", "homeCollectionsAndRecommendationsState", "Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;", "upcomingSavedTripsAndReviewCollectionState", "Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "homeContinueUserStateModules", "Lcom/expedia/bookings/launch/MojoCollection;", "mojoCollectionState", "sweepstakesBannerQueryData", "Lcom/expedia/bookings/launch/ReferralCollectionState;", "referralCollectionState", "Lcom/expedia/bookings/launch/DestinationDiscoveryModules;", "destinationDiscoveryState", "Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;", "oneKeyBanner", "oneIdentityBanner", "Lcom/expedia/bookings/launch/template/TemplateState;", "templateState", "", "templateComponentAttempts", "Ljava/util/Map;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "priceInsight", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "priceInsightLivePrices", "_templateStateCore", "templateStateCore", "storefrontItems", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetController;", "reviewSheetController", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetController;", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetItem;", "storeFrontSheets", "isTablet", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "", "_smoothScrollToPosition", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "smoothScrollToPosition", "Landroidx/lifecycle/e0;", "getSmoothScrollToPosition", "()Landroidx/lifecycle/e0;", "isFabVisible", "isBottomLoaderVisible", "Law3/d0;", "Lcom/expedia/bookings/storefront/effect/StorefrontEffect;", "_effect", "Law3/d0;", "effect", "getEffect", "Lcom/expedia/bookings/storefront/StorefrontState;", "state", "getState", "", "beaconUrls", "Ljava/util/Set;", "getWarmStartNameQueryParams", "()Lcom/expedia/profile/WarmStartNameQueryParams;", "warmStartNameQueryParams", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl extends PhoneLaunchFragmentViewModel {

    @NotNull
    private static final String PAGE_ID = "Homepage";

    @NotNull
    private final InterfaceC5595d0<StorefrontEffect> _effect;

    @NotNull
    private final C4103j0<Event<Integer>> _smoothScrollToPosition;

    @NotNull
    private final InterfaceC5597e0<TemplateState> _templateStateCore;

    @NotNull
    private final InterfaceC5604i<AbandonedCheckoutQuery.Data> abandonedCheckout;

    @NotNull
    private InterfaceC5597e0<String> abandonedCheckoutId;

    @NotNull
    private final AbandonedCheckoutPriceDetailsRepo abandonedCheckoutPriceDetailRepo;

    @NotNull
    private final AbandonedCheckoutRepo abandonedCheckoutRepo;

    @NotNull
    private final AerofoilRepo aerofoil;

    @NotNull
    private final C32087a aiAgentHelper;

    @NotNull
    private final AppAnalytics appAnalytics;

    @NotNull
    private final CoroutineContext backgroundCoroutineContext;

    @NotNull
    private final Set<String> beaconUrls;

    @NotNull
    private final PersonalizedOffersRecommendationBucketingHelper bucketingHelper;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CategoricalRecommendationsItemFactory categoricalRecommendationsBucketingHelper;

    @NotNull
    private final CategoricalRecommendationsQueryParams categoricalRecommendationsParams;

    @NotNull
    private final RefreshableEGResultRepo<CategoricalRecommendationsQueryParams, CategoricalRecommendationsModuleQuery.Data> categoricalRecommendationsRepo;

    @NotNull
    private final InterfaceC5625s0<EGResult<ChatbotConfigQuery.ChatbotConfig>> chatBotConfig;

    @NotNull
    private final RefreshableEGResultRepo<List<ChatbotIntentValueInput>, ChatbotConfigQuery.ChatbotConfig> chatBotRepo;

    @NotNull
    private final C83961b compositeDisposable;
    private CoordinatesInput coordinatesInput;

    @NotNull
    private final InterfaceC5597e0<CouponCardItem> couponCard;

    @NotNull
    private final CouponCardItemProvider couponCardItemProvider;

    @NotNull
    private final StorefrontDebounceProvider debounceProvider;

    @NotNull
    private final DeleteRecentSearchRepo deleteRecentSearchRepo;

    @NotNull
    private final RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> destinationCollectionsRepo;

    @NotNull
    private final InterfaceC5604i<DestinationDiscoveryModules> destinationDiscoveryState;

    @NotNull
    private final DestinationTravelGuideItemHelper destinationTravelGuideItemHelper;

    @NotNull
    private final RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> destinationTravelGuideRepo;

    @NotNull
    private final InterfaceC5604i<StorefrontEffect> effect;

    @NotNull
    private final EGResultToSharedUIEGResultMapper egResultToSharedUIEGResultMapper;

    @NotNull
    private final InterfaceC5625s0<Boolean> fastNFuriousExperience;

    @NotNull
    private final FetchStoriesCarouselUseCase fetchStoriesCarouselUseCase;

    @NotNull
    private final FnFStoreFrontItemFactory fnfStoreFrontItemFactory;

    @NotNull
    private final InterfaceC5604i<AbandonedCheckoutPriceDetailsQuery.Data> fybPriceDetails;

    @NotNull
    private final RefreshableEGResultRepo<GeoLocationQueryParams, GeoLocationQuery.Data> geoLocationRepo;

    @NotNull
    private final InterfaceC5604i<HomeCollectionsAndRecommendations> homeCollectionsAndRecommendationsState;

    @NotNull
    private final InterfaceC5604i<HomeContinueUserStateModules> homeContinueUserStateModules;

    @NotNull
    private final InterfaceC5604i<HomeFYBState> homeFYBV2State;

    @NotNull
    private final RefreshableEGResultRepo<Unit, InsurtechProductCollectionQuery.Data> insurtechProductCollectionRepo;

    @NotNull
    private final InterfaceC5597e0<Boolean> isBottomLoaderVisible;

    @NotNull
    private final InterfaceC5625s0<Boolean> isFabVisible;
    private boolean isFragmentInitialCreation;

    @NotNull
    private final InterfaceC5597e0<Boolean> isFybPriceDetailedErrorState;
    private boolean isHomeViewUsable;
    private boolean isMarqueeAdClicked;

    @NotNull
    private final OneKeyEnabledSource isOneKeyEnabledSource;

    @NotNull
    private final InterfaceC5597e0<Boolean> isSignedIn;
    private boolean isSponsoredContentClicked;
    private final boolean isTablet;

    @NotNull
    private InterfaceC5625s0<? extends LastActivitySignalData> lastActivitySignal;

    @NotNull
    private final LastActivitySignalRepo lastActivitySignalRepo;

    @NotNull
    private final LaunchListLogic launchListLogic;

    @NotNull
    private final LaunchTracking launchTracking;

    @NotNull
    private final LocationProvider locationProvider;

    @NotNull
    private final RefreshableEGResultRepo<WarmStartNameQueryParams, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> loyaltyAccountSummaryRepo;

    @NotNull
    private final LxActivityRecommendationsQueryParams lxActivityRecParams;

    @NotNull
    private final InterfaceC5604i<LxActivityRecommendationsItem> lxActivityRecommendation;

    @NotNull
    private final RefreshableEGResultRepo<LxActivityRecommendationsQueryParams, DiscoveryRecommendationsModuleQuery.Data> lxActivityRecommendationRepo;

    @NotNull
    private final LxActivityRecommendationsBucketingHelper lxActivityRecommendationsBucketingHelper;

    @NotNull
    private final InterfaceC5604i<List<MerchandisingCampaign>> merchCampaigns;

    @NotNull
    private final InterfaceC5604i<MerchandisingCampaign> merchHero;

    @NotNull
    private final MojoParams merchHeroAerofoilParams;

    @NotNull
    private final RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> merchRepo;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final MojoActionHandler mojoActionHandler;

    @NotNull
    private final InterfaceC5597e0<Map<String, Element>> mojoBottomSheets;

    @NotNull
    private final InterfaceC5604i<MojoCollection> mojoCollectionState;

    @NotNull
    private final RefreshableEGResultRepo<MojoParams, SDUIMojoData> mojoDataRepo;

    @NotNull
    private final MojoParams mojoDealsBannerParams;

    @NotNull
    private final InterfaceC5597e0<Set<StateProperty>> mojoLocalStateProperties;

    @NotNull
    private final MojoParams mojoMerchHeroParams;

    @NotNull
    private final MojoParams mojoMerchTilesParams;

    @NotNull
    private final MojoParams mojoNextUpcomingAndTripParams;

    @NotNull
    private final MojoParams mojoPromotionsParams;

    @NotNull
    private final MojoParams mojoRTBParams;

    @NotNull
    private final MojoParams mojoRecentSearchesActivitiesParams;

    @NotNull
    private final MojoParams mojoRecentSearchesAllLOBsParams;

    @NotNull
    private final MojoParams mojoRecentSearchesCarsParams;

    @NotNull
    private final MojoParams mojoRecentSearchesFlightsParams;

    @NotNull
    private final MojoParams mojoRecentSearchesPackagesParams;

    @NotNull
    private final MojoParams mojoRecentSearchesStaysParams;

    @NotNull
    private final MojoParams mojoSavedTripsAllLOBsParams;

    @NotNull
    private final MojoParams mojoSavingFootnotesParams;

    @NotNull
    private final MojoParams mojoSlimBrandMessagingParams;

    @NotNull
    private final MojoParams mojoSnowflakeParams;

    @NotNull
    private final EGNetworkStatusProvider networkStatusProvider;

    @NotNull
    private final InterfaceC5604i<InlineNotificationQuery.Data> oneIdentityBanner;

    @NotNull
    private final InlineNotificationQueryParams oneIdentityBannerQueryParams;

    @NotNull
    private final RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> oneIdentityBannerRepo;

    @NotNull
    private final InterfaceC5604i<OneKeyLoyaltyBannerItem> oneKeyBanner;

    @NotNull
    private final OneKeyLoyaltyBannerQueryParams oneKeyLoyaltyBannerQueryParams;

    @NotNull
    private final RefreshableEGResultRepo<OneKeyLoyaltyBannerQueryParams, AndroidOneKeyLoyaltyBannerQuery.Data> oneKeyLoyaltyBannerRepo;

    @NotNull
    private final OneKeyUser oneKeyUser;

    @NotNull
    private final Queue<StorefrontAction> pendingActionQueue;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final PersonalizedOffersRecommendationRecommendationsQueryParams persOffersRecParams;

    @NotNull
    private final RefreshableEGResultRepo<PersonalizedOffersRecommendationRecommendationsQueryParams, OffersRecommendationsModuleQuery.Data> personalizedOffersRecommendationRepo;

    @NotNull
    private final PrepareCheckoutRepo prepareCheckoutRepo;

    @NotNull
    private final InterfaceC5597e0<PrepareCheckoutState> prepareCheckoutState;

    @NotNull
    private final InterfaceC5625s0<PriceInsightItem> priceInsight;

    @NotNull
    private final InterfaceC5625s0<List<PriceInsightLivePriceItem>> priceInsightLivePrices;

    @NotNull
    private final PriceInsightRepoHandler priceInsightRepoHandler;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final QualtricsSurvey qualtricsSurvey;

    @NotNull
    private final RefreshableEGResultRepo<Unit, SDUITripsRecentSearches> recentSearchCarouselRepo;

    @NotNull
    private final InterfaceC5625s0<RecentSearchCarouselItem> recentSearchesCarousel;

    @NotNull
    private final InterfaceC5604i<RecentlyViewedPropertiesV2Item> recentlyViewedV2;

    @NotNull
    private final RecentlyViewedV2Params recentlyViewedV2Params;

    @NotNull
    private final RefreshableEGResultRepo<RecentlyViewedV2Params, DiscoveryRecentActivityModuleQuery.Data> recentlyViewedV2Repo;

    @NotNull
    private final InterfaceC5604i<ReferralCollectionState> referralCollectionState;

    @NotNull
    private final ReviewSheetController reviewSheetController;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final RefreshableEGResultRepo<Unit, SavedUpcomingTripCarouselQuery.TripsCollection> savedUpComingRepo;

    @NotNull
    private final InterfaceC5604i<SavedUpcomingTripCarouselQuery.TripsCollection> savedUpcomingTrip;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    /* renamed from: sharedUiSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUiSignalProvider;

    @NotNull
    private final InterfaceC5597e0<Boolean> shouldLoadChatbot;

    @NotNull
    private final InterfaceC5625s0<Boolean> showRecentSearches;

    @NotNull
    private final String signInTitle;

    @NotNull
    private final AbstractC4088e0<Event<Integer>> smoothScrollToPosition;

    @NotNull
    private final InterfaceC5604i<StorefrontState> state;

    @NotNull
    private final InterfaceC5604i<List<StorefrontSheetItem>> storeFrontSheets;

    @NotNull
    private final StorefrontItemFactory storefrontItemFactory;

    @NotNull
    private final InterfaceC5604i<List<StorefrontItem>> storefrontItems;

    @NotNull
    private final InterfaceC5597e0<StorefrontItem> storiesCarousel;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final InterfaceC5604i<SweepstakesBannerQuery.Data> sweepstakesBannerQueryData;

    @NotNull
    private final Map<String, Boolean> templateComponentAttempts;

    @NotNull
    private final InterfaceC83041d templateDataProvider;
    private final String templateId;

    @NotNull
    private final TemplateOrderingUseCase templateOrderingUseCase;

    @NotNull
    private final TemplateRequestInput templateRequestInput;

    @NotNull
    private final InterfaceC5625s0<com.expedia.bookings.launch.template.TemplateState> templateState;

    @NotNull
    private final InterfaceC5625s0<TemplateState> templateStateCore;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final SDUITripsToastFactory toastFactory;

    @NotNull
    private final IWarmStartNameTracking tracking;

    @NotNull
    private final DestinationTravelGuideQueryParams travelGuidePersonalizedQueryParams;

    @NotNull
    private final TripFolderOfflineDataSource tripFolderOfflineDataSource;

    @NotNull
    private final RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> tripReviewCollectionRepo;

    @NotNull
    private final ReviewCollectionTracking tripReviewCollectionTracking;

    @NotNull
    private final InterfaceC5625s0<TripsReviewCollectionQuery.TripsReviewCollection> tripsReviewCollectionStateFlow;

    @NotNull
    private final TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory;

    @NotNull
    private final UISPrimeUserTraceIdFetcher uisPrimeFetcher;

    @NotNull
    private final InterfaceC5604i<UpcomingSavedTripsAndReviewCollection> upcomingSavedTripsAndReviewCollectionState;
    private final boolean useNewLastActivitySignal;

    @NotNull
    private final InterfaceC5597e0<String> userId;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final String warmStartNameString;
    public static final int $stable = 8;

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1451}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$1 */
    public static final class C116901 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PhoneLaunchFragmentViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "isOnline", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$1$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Boolean> $previousStatus;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Ref.ObjectRef<Boolean> objectRef, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$previousStatus = objectRef;
                this.this$0 = phoneLaunchFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$previousStatus, this.this$0, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                boolean z14 = this.Z$0;
                Boolean bool = this.$previousStatus.f160328d;
                if (bool != null && !Intrinsics.m123810e(bool, Boxing.m123669a(z14))) {
                    this.this$0.refresh();
                }
                this.$previousStatus.f160328d = Boxing.m123669a(z14);
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C116901(Continuation<? super C116901> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C116901(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC5625s0<Boolean> interfaceC5625s0IsOnline = PhoneLaunchFragmentViewModelImpl.this.networkStatusProvider.isOnline();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef, PhoneLaunchFragmentViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5625s0IsOnline, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116901) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1461}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$2 */
    public static final class C116912 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116912(Continuation<? super C116912> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C116912(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = PhoneLaunchFragmentViewModelImpl.this;
                this.label = 1;
                if (phoneLaunchFragmentViewModelImpl.updateTemplate(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116912) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$3", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1467, 1469}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$3 */
    public static final class C116923 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116923(Continuation<? super C116923> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C116923(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        
            if (r5.refreshSignal(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
        
            if (r5.refreshNewSignal(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L5c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                boolean r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUseNewLastActivitySignal$p(r5)
                if (r5 != 0) goto L41
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getLastActivitySignalRepo$p(r5)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserId$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                r4.label = r3
                java.lang.Object r4 = r5.refreshSignal(r1, r4)
                if (r4 != r0) goto L5c
                goto L5b
            L41:
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getLastActivitySignalRepo$p(r5)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserId$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                r4.label = r2
                java.lang.Object r4 = r5.refreshNewSignal(r1, r4)
                if (r4 != r0) goto L5c
            L5b:
                return r0
            L5c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.C116923.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116923) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$4", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1474}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$4 */
    public static final class C116934 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InMemoryItins $inMemoryItins;
        int label;
        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116934(InMemoryItins inMemoryItins, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super C116934> continuation) {
            super(2, continuation);
            this.$inMemoryItins = inMemoryItins;
            this.this$0 = phoneLaunchFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C116934(this.$inMemoryItins, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> inMemoryItinsUpdated = this.$inMemoryItins.getInMemoryItinsUpdated();
                final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.4.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        phoneLaunchFragmentViewModelImpl.tripFolderOfflineDataSource.reloadFromDisk();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (inMemoryItinsUpdated.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116934) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$5", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1480}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$5 */
    public static final class C116945 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TabLayoutEventProducer $tabLayoutEventProducer;
        int label;
        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116945(TabLayoutEventProducer tabLayoutEventProducer, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super C116945> continuation) {
            super(2, continuation);
            this.$tabLayoutEventProducer = tabLayoutEventProducer;
            this.this$0 = phoneLaunchFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C116945(this.$tabLayoutEventProducer, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<HomeScreenBottomNavItem> onTabReselected = this.$tabLayoutEventProducer.getOnTabReselected();
                final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                InterfaceC5606j<? super HomeScreenBottomNavItem> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.5.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HomeScreenBottomNavItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(HomeScreenBottomNavItem homeScreenBottomNavItem, Continuation<? super Unit> continuation) {
                        if (homeScreenBottomNavItem == HomeScreenBottomNavItem.HOME) {
                            phoneLaunchFragmentViewModelImpl._smoothScrollToPosition.mo18675p(new Event(Boxing.m123672d(0)));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (onTabReselected.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116945) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$6", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1488}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$6 */
    public static final class C116956 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TabLayoutEventProducer $tabLayoutEventProducer;
        int label;
        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116956(TabLayoutEventProducer tabLayoutEventProducer, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super C116956> continuation) {
            super(2, continuation);
            this.$tabLayoutEventProducer = tabLayoutEventProducer;
            this.this$0 = phoneLaunchFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C116956(this.$tabLayoutEventProducer, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<SelectedTab> selectedTab = this.$tabLayoutEventProducer.getSelectedTab();
                final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = this.this$0;
                InterfaceC5606j<? super SelectedTab> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.6.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SelectedTab) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SelectedTab selectedTab2, Continuation<? super Unit> continuation) {
                        if (selectedTab2.getItem() == HomeScreenBottomNavItem.HOME) {
                            LaunchTracking launchTracking = phoneLaunchFragmentViewModelImpl.launchTracking;
                            List<TripFolder> value = phoneLaunchFragmentViewModelImpl.tripFolderOfflineDataSource.getTripFolders().getValue();
                            Object value2 = phoneLaunchFragmentViewModelImpl.lastActivitySignal.getValue();
                            LastActivitySignalDataModel lastActivitySignalDataModel = value2 instanceof LastActivitySignalDataModel ? (LastActivitySignalDataModel) value2 : null;
                            launchTracking.trackPageLoad(value, Intrinsics.m123810e(lastActivitySignalDataModel != null ? lastActivitySignalDataModel.getSignal() : null, "WARM"), phoneLaunchFragmentViewModelImpl.couponCard.getValue() != null);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (selectedTab.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116956) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$7", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1505}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$7 */
    public static final class C116967 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: PhoneLaunchFragmentViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000b\u0010\u0002\u001a\u00070\u0003¢\u0006\u0002\b\u0004H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/bookings/androidcommon/permissions/LocationPermission;", "Lkotlin/jvm/internal/EnhancedNullability;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$7$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$7$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<LocationPermission, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC84103o0 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

            /* compiled from: PhoneLaunchFragmentViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$7$1$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1508}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$7$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894001 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C894001(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super C894001> continuation) {
                    super(2, continuation);
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C894001(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        LocationProvider locationProvider = this.this$0.locationProvider;
                        this.label = 1;
                        if (locationProvider.mo279861fetchLastLocationIoAF18A(this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        ((Result) obj).getValue();
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C894001) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InterfaceC84103o0 interfaceC84103o0, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$launch = interfaceC84103o0;
                this.this$0 = phoneLaunchFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(LocationPermission locationPermission, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(locationPermission, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (((LocationPermission) this.L$0) == LocationPermission.FOREGROUND) {
                    C84086k.m264625d(this.$$this$launch, this.this$0.backgroundCoroutineContext, null, new C894001(this.this$0, null), 2, null);
                }
                return Unit.f159932a;
            }
        }

        public C116967(Continuation<? super C116967> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C116967 c116967 = PhoneLaunchFragmentViewModelImpl.this.new C116967(continuation);
            c116967.L$0 = obj;
            return c116967;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(PhoneLaunchFragmentViewModelImpl.this.permissionsCheckSource.observeLocationPermission()));
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(interfaceC84103o0, PhoneLaunchFragmentViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25707t, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116967) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$9", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1529}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$9 */
    public static final class C116989 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PhoneLaunchFragmentViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$9$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$9$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = phoneLaunchFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.this$0.isOneKeyEnabledSource.isOneKeyEnabled()) {
                    this.this$0.oneKeyLoyaltyBannerRepo.refresh(this.this$0.oneKeyLoyaltyBannerQueryParams, true);
                }
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C116989(Continuation<? super C116989> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C116989(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<Boolean> interfaceC5597e0IsSignedIn = PhoneLaunchFragmentViewModelImpl.this.isSignedIn();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PhoneLaunchFragmentViewModelImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5597e0IsSignedIn, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116989) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$closeAbandonedCheckoutAction$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1691, 1693}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$closeAbandonedCheckoutAction$1 */
    public static final class C116991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C116991(Continuation<? super C116991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C116991(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
        
            if (r13.emit(r1, r12) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r13)
                goto L67
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.ResultKt.m122984b(r13)
                goto L3c
            L1e:
                kotlin.ResultKt.m122984b(r13)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r13 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepo r13 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getAbandonedCheckoutRepo$p(r13)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserId$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                r12.label = r3
                java.lang.Object r13 = r13.clear(r1, r12)
                if (r13 != r0) goto L3c
                goto L66
            L3c:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 != 0) goto L67
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r13 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                aw3.d0 r13 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$get_effect$p(r13)
                com.expedia.bookings.storefront.effect.ShowSnackbar r1 = new com.expedia.bookings.storefront.effect.ShowSnackbar
                com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel r3 = new com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel
                r10 = 62
                r11 = 0
                java.lang.String r4 = "Not closed"
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                r1.<init>(r3)
                r12.label = r2
                java.lang.Object r12 = r13.emit(r1, r12)
                if (r12 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.C116991.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$deleteRecentSearchItem$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1950}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$deleteRecentSearchItem$1 */
    public static final class C117001 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $recentSearchId;
        int label;
        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117001(String str, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super C117001> continuation) {
            super(2, continuation);
            this.$recentSearchId = str;
            this.this$0 = phoneLaunchFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C117001(this.$recentSearchId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = this.$recentSearchId;
                if (str != null && str.length() != 0) {
                    DeleteRecentSearchRepo deleteRecentSearchRepo = this.this$0.deleteRecentSearchRepo;
                    String str2 = this.$recentSearchId;
                    this.label = 1;
                    if (deleteRecentSearchRepo.deleteRecentSearchMutation(str2, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117001) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$displayToastErrorMessage$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1957}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$displayToastErrorMessage$1 */
    public static final class C117011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117011(String str, Continuation<? super C117011> continuation) {
            super(2, continuation);
            this.$message = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117011(this.$message, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = PhoneLaunchFragmentViewModelImpl.this._effect;
                ShowSnackbar showSnackbar = new ShowSnackbar(new SnackbarViewModel(this.$message, null, 0, null, null, null, 62, null));
                this.label = 1;
                if (interfaceC5595d0.emit(showSnackbar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$displayWishlistToast$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {2001}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$displayWishlistToast$1 */
    public static final class C117021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WishlistToast $toast;
        final /* synthetic */ Function0<Unit> $toastAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117021(WishlistToast wishlistToast, Function0<Unit> function0, Continuation<? super C117021> continuation) {
            super(2, continuation);
            this.$toast = wishlistToast;
            this.$toastAction = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117021(this.$toast, this.$toastAction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WishlistToastButton wishlistToastButton;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = PhoneLaunchFragmentViewModelImpl.this._effect;
                String text = this.$toast.getText();
                WishlistToast.Button button = this.$toast.getButton();
                ShowSnackbar showSnackbar = new ShowSnackbar(new SnackbarViewModel(text, null, 2000, null, (button == null || (wishlistToastButton = button.getWishlistToastButton()) == null) ? null : wishlistToastButton.getPrimary(), this.$toastAction, 10, null));
                this.label = 1;
                if (interfaceC5595d0.emit(showSnackbar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$fetchFinishBookingPriceDetails$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1938}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$fetchFinishBookingPriceDetails$1 */
    public static final class C117031 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $abandonedCheckoutId;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117031(String str, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super C117031> continuation) {
            super(2, continuation);
            this.$abandonedCheckoutId = str;
            this.this$0 = phoneLaunchFragmentViewModelImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, boolean z14) {
            phoneLaunchFragmentViewModelImpl.isFybPriceDetailedErrorState.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C117031(this.$abandonedCheckoutId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            final PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str2 = this.$abandonedCheckoutId;
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl2 = this.this$0;
                AbandonedCheckoutPriceDetailsRepo abandonedCheckoutPriceDetailsRepo = phoneLaunchFragmentViewModelImpl2.abandonedCheckoutPriceDetailRepo;
                this.L$0 = phoneLaunchFragmentViewModelImpl2;
                this.L$1 = str2;
                this.label = 1;
                if (abandonedCheckoutPriceDetailsRepo.clearDetailPrice(str2, this) == objM68194g) {
                    return objM68194g;
                }
                str = str2;
                phoneLaunchFragmentViewModelImpl = phoneLaunchFragmentViewModelImpl2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                phoneLaunchFragmentViewModelImpl = (PhoneLaunchFragmentViewModelImpl) this.L$0;
                ResultKt.m122984b(obj);
            }
            phoneLaunchFragmentViewModelImpl.abandonedCheckoutPriceDetailRepo.refreshData(str, new Function1() { // from class: com.expedia.bookings.launch.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PhoneLaunchFragmentViewModelImpl.C117031.invokeSuspend$lambda$1$lambda$0(phoneLaunchFragmentViewModelImpl, ((Boolean) obj2).booleanValue());
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117031) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lre/cc0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForRaf$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1797}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForRaf$1 */
    public static final class C117041 extends SuspendLambda implements Function2<InterfaceC5606j<? super ReferAFriendTile>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C117041(Continuation<? super C117041> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C117041 c117041 = new C117041(continuation);
            c117041.L$0 = obj;
            return c117041;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super ReferAFriendTile> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C117041) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                this.label = 1;
                if (interfaceC5606j.emit(null, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "", "Lbg/a$j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForRafUsingSurface$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1791}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForRafUsingSurface$1 */
    public static final class C117051 extends SuspendLambda implements Function2<InterfaceC5606j<? super List<? extends InlineNotification.SubBody>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C117051(Continuation<? super C117051> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C117051 c117051 = new C117051(continuation);
            c117051.L$0 = obj;
            return c117051;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super List<InlineNotification.SubBody>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C117051) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                List listM123527n = C41063f.m123527n();
                this.label = 1;
                if (interfaceC5606j.emit(listM123527n, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super List<? extends InlineNotification.SubBody>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super List<InlineNotification.SubBody>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$handleMojoAction$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1963}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$handleMojoAction$1 */
    public static final class C117061 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MojoAction $action;
        final /* synthetic */ Function1<StorefrontAction, Unit> $handleAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C117061(MojoAction mojoAction, Function1<? super StorefrontAction, Unit> function1, Continuation<? super C117061> continuation) {
            super(2, continuation);
            this.$action = mojoAction;
            this.$handleAction = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117061(this.$action, this.$handleAction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                MojoActionHandler mojoActionHandler = PhoneLaunchFragmentViewModelImpl.this.mojoActionHandler;
                MojoAction mojoAction = this.$action;
                Function1<StorefrontAction, Unit> function1 = this.$handleAction;
                this.label = 1;
                if (mojoActionHandler.handleMojoAction(mojoAction, function1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117061) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$prepareCheckoutAction$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1971}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$prepareCheckoutAction$1 */
    public static final class C117081 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomePrepareCheckoutAction $prepareCheckout;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117081(HomePrepareCheckoutAction homePrepareCheckoutAction, Continuation<? super C117081> continuation) {
            super(2, continuation);
            this.$prepareCheckout = homePrepareCheckoutAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117081(this.$prepareCheckout, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo279912prepareCheckoutMutationgIAlus;
            String strFetch;
            List<Error> list;
            HomePrepareCheckoutMutation.Data data;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            boolean z14 = true;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PhoneLaunchFragmentViewModelImpl.this.resetPrepareCheckoutState();
                if (this.$prepareCheckout == null) {
                    PhoneLaunchFragmentViewModelImpl.this.prepareCheckoutState.setValue(new PrepareCheckoutState(null, true));
                    PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = PhoneLaunchFragmentViewModelImpl.this;
                    phoneLaunchFragmentViewModelImpl.displayToastErrorMessage(phoneLaunchFragmentViewModelImpl.stringSource.fetch(C13193R.string.failure_generic_error_message));
                    return Unit.f159932a;
                }
                PrepareCheckoutRepo prepareCheckoutRepo = PhoneLaunchFragmentViewModelImpl.this.prepareCheckoutRepo;
                HomePrepareCheckoutAction homePrepareCheckoutAction = this.$prepareCheckout;
                this.label = 1;
                objMo279912prepareCheckoutMutationgIAlus = prepareCheckoutRepo.mo279912prepareCheckoutMutationgIAlus(homePrepareCheckoutAction, this);
                if (objMo279912prepareCheckoutMutationgIAlus == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                objMo279912prepareCheckoutMutationgIAlus = ((Result) obj).getValue();
            }
            C46469e c46469e = (C46469e) (Result.m122979g(objMo279912prepareCheckoutMutationgIAlus) ? null : objMo279912prepareCheckoutMutationgIAlus);
            HomePrepareCheckoutMutation.PrepareCheckout prepareCheckout = (c46469e == null || (data = (HomePrepareCheckoutMutation.Data) c46469e.data) == null) ? null : data.getPrepareCheckout();
            if (Result.m122979g(objMo279912prepareCheckoutMutationgIAlus)) {
                objMo279912prepareCheckoutMutationgIAlus = null;
            }
            C46469e c46469e2 = (C46469e) objMo279912prepareCheckoutMutationgIAlus;
            List<Error> list2 = c46469e2 != null ? c46469e2.errors : null;
            HomePrepareCheckoutMutation.FailureReason failureReason = prepareCheckout != null ? prepareCheckout.getFailureReason() : null;
            if ((prepareCheckout != null ? prepareCheckout.getCheckoutUrl() : null) != null && (((list = list2) == null || list.isEmpty()) && failureReason == null)) {
                z14 = false;
            }
            if (z14) {
                if (failureReason != null) {
                    strFetch = failureReason.getMessage() + ". " + failureReason.getDescription();
                } else {
                    strFetch = PhoneLaunchFragmentViewModelImpl.this.stringSource.fetch(C13193R.string.failure_network_error_message);
                }
                PhoneLaunchFragmentViewModelImpl.this.displayToastErrorMessage(strFetch);
            }
            PhoneLaunchFragmentViewModelImpl.this.prepareCheckoutState.setValue(new PrepareCheckoutState(prepareCheckout, z14));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117081) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$refresh$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1567}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$refresh$2 */
    public static final class C117092 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C117092(Continuation<? super C117092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117092(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl = PhoneLaunchFragmentViewModelImpl.this;
                this.label = 1;
                if (phoneLaunchFragmentViewModelImpl.updateTemplate(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117092) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$refresh$3", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1576, 1578}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$refresh$3 */
    public static final class C117103 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C117103(Continuation<? super C117103> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117103(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        
            if (r5.refreshSignal(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
        
            if (r5.refreshNewSignal(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L5c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                boolean r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUseNewLastActivitySignal$p(r5)
                if (r5 != 0) goto L41
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getLastActivitySignalRepo$p(r5)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserId$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                r4.label = r3
                java.lang.Object r4 = r5.refreshSignal(r1, r4)
                if (r4 != r0) goto L5c
                goto L5b
            L41:
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getLastActivitySignalRepo$p(r5)
                com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.this
                aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserId$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                r4.label = r2
                java.lang.Object r4 = r5.refreshNewSignal(r1, r4)
                if (r4 != r0) goto L5c
            L5b:
                return r0
            L5c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.C117103.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117103) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$refreshMessagingCard$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1780}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$refreshMessagingCard$1 */
    public static final class C117111 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C117111(Continuation<? super C117111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoneLaunchFragmentViewModelImpl.this.new C117111(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC5597e0 interfaceC5597e0;
            CouponCardItem couponCardItem;
            InterfaceC5597e0 interfaceC5597e02;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = (String) PhoneLaunchFragmentViewModelImpl.this.userId.getValue();
                interfaceC5597e0 = PhoneLaunchFragmentViewModelImpl.this.couponCard;
                if (!PhoneLaunchFragmentViewModelImpl.this.isSignedIn().getValue().booleanValue() || StringsKt.m130339n0(str)) {
                    couponCardItem = null;
                    interfaceC5597e0.setValue(couponCardItem);
                    return Unit.f159932a;
                }
                CouponCardItemProvider couponCardItemProvider = PhoneLaunchFragmentViewModelImpl.this.couponCardItemProvider;
                this.L$0 = interfaceC5597e0;
                this.label = 1;
                obj = couponCardItemProvider.couponCard(str, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
                interfaceC5597e02 = interfaceC5597e0;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5597e02 = (InterfaceC5597e0) this.L$0;
                ResultKt.m122984b(obj);
            }
            couponCardItem = (CouponCardItem) obj;
            interfaceC5597e0 = interfaceC5597e02;
            interfaceC5597e0.setValue(couponCardItem);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117111) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PhoneLaunchFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {1729}, m123677m = "updateTemplate")
    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$1 */
    public static final class C117131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C117131(Continuation<? super C117131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneLaunchFragmentViewModelImpl.this.updateTemplate(this);
        }
    }

    public PhoneLaunchFragmentViewModelImpl(@NotNull final ChatBotAvailabilityChecker chatBotAvailabilityChecker, @NotNull DeviceTypeSource deviceTypeSource, @NotNull InMemoryItins inMemoryItins, @NotNull LastActivitySignalRepo lastActivitySignalRepo, @NotNull PersonalizedOffersRecommendationBucketingHelper bucketingHelper, @NotNull CategoricalRecommendationsItemFactory categoricalRecommendationsBucketingHelper, @NotNull C83961b compositeDisposable, @NotNull CouponCardItemProvider couponCardItemProvider, @NotNull StorefrontDebounceProvider debounceProvider, @NotNull DestinationTravelGuideItemHelper destinationTravelGuideItemHelper, @NotNull RefreshableEGResultRepo<DestinationTravelGuideQueryParams, DestinationTravelGuideRecommendationQuery.Data> destinationTravelGuideRepo, @NotNull EGResultToSharedUIEGResultMapper egResultToSharedUIEGResultMapper, @NotNull LaunchListLogic launchListLogic, @NotNull LaunchTracking launchTracking, @NotNull LxActivityRecommendationsBucketingHelper lxActivityRecommendationsBucketingHelper, @NotNull ReviewCollectionTracking tripReviewCollectionTracking, @NotNull RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> merchRepo, @NotNull EGNetworkStatusProvider networkStatusProvider, @NotNull RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> oneIdentityBannerRepo, @NotNull RefreshableEGResultRepo<OneKeyLoyaltyBannerQueryParams, AndroidOneKeyLoyaltyBannerQuery.Data> oneKeyLoyaltyBannerRepo, @NotNull RefreshableEGResultRepo<Unit, InsurtechProductCollectionQuery.Data> insurtechProductCollectionRepo, @NotNull RefreshableEGResultRepo<PersonalizedOffersRecommendationRecommendationsQueryParams, OffersRecommendationsModuleQuery.Data> personalizedOffersRecommendationRepo, @NotNull RefreshableEGResultRepo<CategoricalRecommendationsQueryParams, CategoricalRecommendationsModuleQuery.Data> categoricalRecommendationsRepo, @NotNull RefreshableEGResultRepo<LxActivityRecommendationsQueryParams, DiscoveryRecommendationsModuleQuery.Data> lxActivityRecommendationRepo, @NotNull PriceInsightRepoHandler priceInsightRepoHandler, @NotNull RefreshableEGResultRepo<Unit, SDUITripsRecentSearches> recentSearchCarouselRepo, @NotNull AbandonedCheckoutRepo abandonedCheckoutRepo, @NotNull DeleteRecentSearchRepo deleteRecentSearchRepo, @NotNull PrepareCheckoutRepo prepareCheckoutRepo, @NotNull AbandonedCheckoutPriceDetailsRepo abandonedCheckoutPriceDetailRepo, @NotNull RefreshableEGResultRepo<MojoParams, SDUIMojoData> mojoDataRepo, @NotNull RefreshableEGResultRepo<RecentlyViewedV2Params, DiscoveryRecentActivityModuleQuery.Data> recentlyViewedV2Repo, @NotNull RefreshableEGResultRepo<Unit, SavedUpcomingTripCarouselQuery.TripsCollection> savedUpComingRepo, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull StorefrontItemFactory storefrontItemFactory, @NotNull FnFStoreFrontItemFactory fnfStoreFrontItemFactory, @NotNull TnLEvaluator tnLEvaluator, @NotNull SDUITripsToastFactory toastFactory, @NotNull TripFolderOfflineDataSource tripFolderOfflineDataSource, @NotNull TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, @NotNull UISPrimeUserTraceIdFetcher uisPrimeFetcher, @NotNull IUserStateManager userStateManager, @NotNull IRAFGraphqlServiceRepo rafGraphqlServiceRepo, @NotNull TabLayoutEventProducer tabLayoutEventProducer, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull RefreshableEGResultRepo<WarmStartNameQueryParams, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> loyaltyAccountSummaryRepo, @NotNull RefreshableEGResultRepo<GeoLocationQueryParams, GeoLocationQuery.Data> geoLocationRepo, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull StringSource stringSource, @NotNull IWarmStartNameTracking tracking, @NotNull LocationProvider locationProvider, @BexDispatcher(BexDispatchers.DEFAULT) @NotNull CoroutineContext backgroundCoroutineContext, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull FetchStoriesCarouselUseCase fetchStoriesCarouselUseCase, @NotNull RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> tripReviewCollectionRepo, @NotNull ReviewSheetControllerFactory reviewsSheetControllerFactory, @NotNull RefreshableEGResultRepo<List<ChatbotIntentValueInput>, ChatbotConfigQuery.ChatbotConfig> chatBotRepo, @NotNull RefreshableEGResultRepo<Unit, SweepstakesBannerQuery.Data> sweepstakesBannerRepo, @NotNull EngagementBucketingUtil engagementBucketingUtil, @NotNull SearchFormHelper searchFormHelper, @NotNull TemplateOrderingUseCase templateOrderingUseCase, @NotNull OneKeyEnabledSource isOneKeyEnabledSource, @NotNull AppAnalytics appAnalytics, @NotNull OneKeyUser oneKeyUser, @NotNull RefreshableEGResultRepo<qo3, TravelShopCollectionsQuery.Data> destinationCollectionsRepo, @NotNull QualtricsSurvey qualtricsSurvey, @NotNull BuildConfigProvider buildConfigProvider, @NotNull InterfaceC83041d templateDataProvider, @NotNull MojoActionHandler mojoActionHandler, @NotNull C32087a aiAgentHelper, @NotNull AerofoilRepo aerofoil) {
        Continuation continuation;
        InterfaceC5604i<SweepstakesBannerQuery.Data> interfaceC5604iM25661L;
        InterfaceC5604i<InlineNotificationQuery.Data> interfaceC5604iM25683d0;
        Intrinsics.checkNotNullParameter(chatBotAvailabilityChecker, "chatBotAvailabilityChecker");
        Intrinsics.checkNotNullParameter(deviceTypeSource, "deviceTypeSource");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(lastActivitySignalRepo, "lastActivitySignalRepo");
        Intrinsics.checkNotNullParameter(bucketingHelper, "bucketingHelper");
        Intrinsics.checkNotNullParameter(categoricalRecommendationsBucketingHelper, "categoricalRecommendationsBucketingHelper");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(couponCardItemProvider, "couponCardItemProvider");
        Intrinsics.checkNotNullParameter(debounceProvider, "debounceProvider");
        Intrinsics.checkNotNullParameter(destinationTravelGuideItemHelper, "destinationTravelGuideItemHelper");
        Intrinsics.checkNotNullParameter(destinationTravelGuideRepo, "destinationTravelGuideRepo");
        Intrinsics.checkNotNullParameter(egResultToSharedUIEGResultMapper, "egResultToSharedUIEGResultMapper");
        Intrinsics.checkNotNullParameter(launchListLogic, "launchListLogic");
        Intrinsics.checkNotNullParameter(launchTracking, "launchTracking");
        Intrinsics.checkNotNullParameter(lxActivityRecommendationsBucketingHelper, "lxActivityRecommendationsBucketingHelper");
        Intrinsics.checkNotNullParameter(tripReviewCollectionTracking, "tripReviewCollectionTracking");
        Intrinsics.checkNotNullParameter(merchRepo, "merchRepo");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(oneIdentityBannerRepo, "oneIdentityBannerRepo");
        Intrinsics.checkNotNullParameter(oneKeyLoyaltyBannerRepo, "oneKeyLoyaltyBannerRepo");
        Intrinsics.checkNotNullParameter(insurtechProductCollectionRepo, "insurtechProductCollectionRepo");
        Intrinsics.checkNotNullParameter(personalizedOffersRecommendationRepo, "personalizedOffersRecommendationRepo");
        Intrinsics.checkNotNullParameter(categoricalRecommendationsRepo, "categoricalRecommendationsRepo");
        Intrinsics.checkNotNullParameter(lxActivityRecommendationRepo, "lxActivityRecommendationRepo");
        Intrinsics.checkNotNullParameter(priceInsightRepoHandler, "priceInsightRepoHandler");
        Intrinsics.checkNotNullParameter(recentSearchCarouselRepo, "recentSearchCarouselRepo");
        Intrinsics.checkNotNullParameter(abandonedCheckoutRepo, "abandonedCheckoutRepo");
        Intrinsics.checkNotNullParameter(deleteRecentSearchRepo, "deleteRecentSearchRepo");
        Intrinsics.checkNotNullParameter(prepareCheckoutRepo, "prepareCheckoutRepo");
        Intrinsics.checkNotNullParameter(abandonedCheckoutPriceDetailRepo, "abandonedCheckoutPriceDetailRepo");
        Intrinsics.checkNotNullParameter(mojoDataRepo, "mojoDataRepo");
        Intrinsics.checkNotNullParameter(recentlyViewedV2Repo, "recentlyViewedV2Repo");
        Intrinsics.checkNotNullParameter(savedUpComingRepo, "savedUpComingRepo");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(storefrontItemFactory, "storefrontItemFactory");
        Intrinsics.checkNotNullParameter(fnfStoreFrontItemFactory, "fnfStoreFrontItemFactory");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(toastFactory, "toastFactory");
        Intrinsics.checkNotNullParameter(tripFolderOfflineDataSource, "tripFolderOfflineDataSource");
        Intrinsics.checkNotNullParameter(tripsSnackbarViewModelFactory, "tripsSnackbarViewModelFactory");
        Intrinsics.checkNotNullParameter(uisPrimeFetcher, "uisPrimeFetcher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(rafGraphqlServiceRepo, "rafGraphqlServiceRepo");
        Intrinsics.checkNotNullParameter(tabLayoutEventProducer, "tabLayoutEventProducer");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(loyaltyAccountSummaryRepo, "loyaltyAccountSummaryRepo");
        Intrinsics.checkNotNullParameter(geoLocationRepo, "geoLocationRepo");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(backgroundCoroutineContext, "backgroundCoroutineContext");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(fetchStoriesCarouselUseCase, "fetchStoriesCarouselUseCase");
        Intrinsics.checkNotNullParameter(tripReviewCollectionRepo, "tripReviewCollectionRepo");
        Intrinsics.checkNotNullParameter(reviewsSheetControllerFactory, "reviewsSheetControllerFactory");
        Intrinsics.checkNotNullParameter(chatBotRepo, "chatBotRepo");
        Intrinsics.checkNotNullParameter(sweepstakesBannerRepo, "sweepstakesBannerRepo");
        Intrinsics.checkNotNullParameter(engagementBucketingUtil, "engagementBucketingUtil");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(templateOrderingUseCase, "templateOrderingUseCase");
        Intrinsics.checkNotNullParameter(isOneKeyEnabledSource, "isOneKeyEnabledSource");
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(oneKeyUser, "oneKeyUser");
        Intrinsics.checkNotNullParameter(destinationCollectionsRepo, "destinationCollectionsRepo");
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "qualtricsSurvey");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(mojoActionHandler, "mojoActionHandler");
        Intrinsics.checkNotNullParameter(aiAgentHelper, "aiAgentHelper");
        Intrinsics.checkNotNullParameter(aerofoil, "aerofoil");
        this.lastActivitySignalRepo = lastActivitySignalRepo;
        this.bucketingHelper = bucketingHelper;
        this.categoricalRecommendationsBucketingHelper = categoricalRecommendationsBucketingHelper;
        this.compositeDisposable = compositeDisposable;
        this.couponCardItemProvider = couponCardItemProvider;
        this.debounceProvider = debounceProvider;
        this.destinationTravelGuideItemHelper = destinationTravelGuideItemHelper;
        this.destinationTravelGuideRepo = destinationTravelGuideRepo;
        this.egResultToSharedUIEGResultMapper = egResultToSharedUIEGResultMapper;
        this.launchListLogic = launchListLogic;
        this.launchTracking = launchTracking;
        this.lxActivityRecommendationsBucketingHelper = lxActivityRecommendationsBucketingHelper;
        this.tripReviewCollectionTracking = tripReviewCollectionTracking;
        this.merchRepo = merchRepo;
        this.networkStatusProvider = networkStatusProvider;
        this.oneIdentityBannerRepo = oneIdentityBannerRepo;
        this.oneKeyLoyaltyBannerRepo = oneKeyLoyaltyBannerRepo;
        this.insurtechProductCollectionRepo = insurtechProductCollectionRepo;
        this.personalizedOffersRecommendationRepo = personalizedOffersRecommendationRepo;
        this.categoricalRecommendationsRepo = categoricalRecommendationsRepo;
        this.lxActivityRecommendationRepo = lxActivityRecommendationRepo;
        this.priceInsightRepoHandler = priceInsightRepoHandler;
        this.recentSearchCarouselRepo = recentSearchCarouselRepo;
        this.abandonedCheckoutRepo = abandonedCheckoutRepo;
        this.deleteRecentSearchRepo = deleteRecentSearchRepo;
        this.prepareCheckoutRepo = prepareCheckoutRepo;
        this.abandonedCheckoutPriceDetailRepo = abandonedCheckoutPriceDetailRepo;
        this.mojoDataRepo = mojoDataRepo;
        this.recentlyViewedV2Repo = recentlyViewedV2Repo;
        this.savedUpComingRepo = savedUpComingRepo;
        this.rumTrackerProvider = rumTrackerProvider;
        this.storefrontItemFactory = storefrontItemFactory;
        this.fnfStoreFrontItemFactory = fnfStoreFrontItemFactory;
        this.tnLEvaluator = tnLEvaluator;
        this.toastFactory = toastFactory;
        this.tripFolderOfflineDataSource = tripFolderOfflineDataSource;
        this.tripsSnackbarViewModelFactory = tripsSnackbarViewModelFactory;
        this.uisPrimeFetcher = uisPrimeFetcher;
        this.userStateManager = userStateManager;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.loyaltyAccountSummaryRepo = loyaltyAccountSummaryRepo;
        this.geoLocationRepo = geoLocationRepo;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.stringSource = stringSource;
        this.tracking = tracking;
        this.locationProvider = locationProvider;
        this.backgroundCoroutineContext = backgroundCoroutineContext;
        this.permissionsCheckSource = permissionsCheckSource;
        this.fetchStoriesCarouselUseCase = fetchStoriesCarouselUseCase;
        this.tripReviewCollectionRepo = tripReviewCollectionRepo;
        this.chatBotRepo = chatBotRepo;
        this.searchFormHelper = searchFormHelper;
        this.templateOrderingUseCase = templateOrderingUseCase;
        this.isOneKeyEnabledSource = isOneKeyEnabledSource;
        this.appAnalytics = appAnalytics;
        this.oneKeyUser = oneKeyUser;
        this.destinationCollectionsRepo = destinationCollectionsRepo;
        this.qualtricsSurvey = qualtricsSurvey;
        this.buildConfigProvider = buildConfigProvider;
        this.templateDataProvider = templateDataProvider;
        this.mojoActionHandler = mojoActionHandler;
        this.aiAgentHelper = aiAgentHelper;
        this.aerofoil = aerofoil;
        String expediaUserId = userStateManager.getExpediaUserId();
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(expediaUserId == null ? "" : expediaUserId);
        this.userId = interfaceC5597e0M25784a;
        this.isFragmentInitialCreation = true;
        this.warmStartNameString = stringSource.fetch(C9869R.string.warm_welcome_name);
        this.signInTitle = stringSource.fetch(C18794R.string.common_signin_button_text);
        this.pendingActionQueue = new LinkedList();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        this.isSignedIn = interfaceC5597e0M25784a2;
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this.shouldLoadChatbot = interfaceC5597e0M25784a3;
        InterfaceC5597e0<CouponCardItem> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this.couponCard = interfaceC5597e0M25784a4;
        InterfaceC5597e0<StorefrontItem> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this.storiesCarousel = interfaceC5597e0M25784a5;
        this.sharedUiSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneLaunchFragmentViewModelImpl.sharedUiSignalProvider_delegate$lambda$0();
            }
        });
        this.useNewLastActivitySignal = tnLEvaluator.isVariant(TnLMVTValue.NEW_LAST_ACTIVITY_SIGNALS, true);
        this.persOffersRecParams = PersonalizedOffersRecommendationRecommendationsQueryParams.INSTANCE;
        this.categoricalRecommendationsParams = categoricalRecommendationsBucketingHelper.buildQueryParams();
        this.lxActivityRecParams = lxActivityRecommendationsBucketingHelper.buildQueryParams();
        this.travelGuidePersonalizedQueryParams = new DestinationTravelGuideQueryParams(uf0.f202204g, new TravelGuidePageContextInput(bm2.f188622h, null, 2, null));
        zl2 zl2Var = zl2.f207716l;
        xx1 xx1Var = xx1.f206411o;
        this.oneKeyLoyaltyBannerQueryParams = new OneKeyLoyaltyBannerQueryParams(zl2Var, xx1Var, false, null, null, 24, null);
        InlineNotificationQueryParams inlineNotificationQueryParams = new InlineNotificationQueryParams(zl2Var, xx1Var, af2.f187795h, null, "Homepage");
        this.oneIdentityBannerQueryParams = inlineNotificationQueryParams;
        nh0 nh0Var = nh0.f196383q;
        qh0 qh0Var = qh0.f198377g;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.recentlyViewedV2Params = new RecentlyViewedV2Params(nh0Var, qh0Var, companion.m146518b(new DiscoveryRecentActivityContextInput(null, null, xx1.f206408l, companion.m146518b(StorefrontActionHandlerImpl.RAF_HOME_PAGE_LOCATION), 3, null)), companion.m146518b(C41062e.m123518e(p43.f197498j)));
        this.mojoNextUpcomingAndTripParams = getMojoParams(MojoPlacement.NEXT_UPCOMING_STACK_AND_TRIP_ATTACH);
        this.mojoSavedTripsAllLOBsParams = getMojoParams(MojoPlacement.SAVED_TRIPS);
        this.mojoMerchHeroParams = getMojoParams(MojoPlacement.MERCH_HERO);
        this.mojoSlimBrandMessagingParams = getMojoParams(MojoPlacement.SLIM_BRAND_MESSAGING);
        this.mojoMerchTilesParams = getMojoParams(MojoPlacement.MERCH_TILES);
        this.mojoSnowflakeParams = getMojoParams(MojoPlacement.SNOWFLAKE);
        this.mojoRecentSearchesAllLOBsParams = getMojoParams(MojoPlacement.RECENT_SEARCHES_ALL_LOBS);
        this.mojoRecentSearchesStaysParams = getMojoParams(MojoPlacement.RECENT_SEARCHES_STAYS);
        this.mojoRecentSearchesFlightsParams = getMojoParams(MojoPlacement.RECENT_SEARCHES_FLIGHTS);
        this.mojoRecentSearchesCarsParams = getMojoParams(MojoPlacement.RECENT_SEARCHES_CARS);
        this.mojoRecentSearchesPackagesParams = getMojoParams(MojoPlacement.RECENT_SEARCHES_PACKAGES);
        this.mojoRecentSearchesActivitiesParams = getMojoParams(MojoPlacement.RECENT_SEARCHES_ACTIVITIES);
        this.mojoRTBParams = getMojoParams(MojoPlacement.REASONS_TO_BELIEVE);
        this.mojoPromotionsParams = getMojoParams(MojoPlacement.PROMOTIONS);
        this.mojoDealsBannerParams = getMojoParams(MojoPlacement.DEALS_BANNER);
        this.mojoSavingFootnotesParams = getMojoParams(MojoPlacement.SAVING_FOOTNOTES);
        this.merchHeroAerofoilParams = getMojoParams(MojoPlacement.AEROFOILHERO);
        String id4 = productFlavourFeatureConfig.isExpediaBrand() ? TemplateBrandID.TEMPLATE_BRAND_ID_EXPEDIA.getId() : productFlavourFeatureConfig.isHcomBrand() ? TemplateBrandID.TEMPLATE_BRAND_ID_HCOM.getId() : (productFlavourFeatureConfig.isVrBrand() || productFlavourFeatureConfig.isHomeAwayBrand()) ? TemplateBrandID.TEMPLATE_BRAND_ID_VRBO.getId() : TemplateBrandID.TEMPLATE_BRAND_ID_COMET.getId();
        this.templateId = id4;
        this.templateRequestInput = new TemplateRequestInput(id4, null, Integer.valueOf(C9869R.raw.home_default_fallback_response), 2, null);
        final InterfaceC5625s0<? extends LastActivitySignalData> interfaceC5625s0M25683d0 = tnLEvaluator.isVariant(TnLMVTValue.COLD_OR_WARM_SIGNAL, true) ? C5608k.m25683d0(C5608k.m25697k0(interfaceC5597e0M25784a, new C11672x930f0516(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null) : C5629u0.m25784a(null);
        this.lastActivitySignal = interfaceC5625s0M25683d0;
        InterfaceC5604i<Boolean> interfaceC5604i = new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1$2 */
            public static final class C116832<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C116832.this.emit(null, this);
                    }
                }

                public C116832(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1.C116832.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1.C116832.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L6d
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalData r6 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalData) r6
                        boolean r2 = r6 instanceof com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel
                        r4 = 0
                        if (r2 == 0) goto L40
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel r6 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel) r6
                        goto L41
                    L40:
                        r6 = r4
                    L41:
                        if (r6 == 0) goto L47
                        java.lang.String r4 = r6.getSignal()
                    L47:
                        java.lang.String r6 = "WARM"
                        boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r6)
                        if (r6 == 0) goto L5f
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = r5.this$0
                        com.expedia.bookings.tnl.TnLEvaluator r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r5)
                        com.expedia.bookings.data.tnl.TnLMVTValue r6 = com.expedia.bookings.data.tnl.TnLMVTValue.BEX_FAST_N_FURIOUS
                        boolean r5 = r5.isVariant(r6, r3)
                        if (r5 == 0) goto L5f
                        r5 = r3
                        goto L60
                    L5f:
                        r5 = 0
                    L60:
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L6d
                        return r1
                    L6d:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$1.C116832.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5625s0M25683d0.collect(new C116832(interfaceC5606j, this), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        InterfaceC5617o0.Companion companion2 = InterfaceC5617o0.INSTANCE;
        final InterfaceC5625s0<Boolean> interfaceC5625s0M25683d02 = C5608k.m25683d0(interfaceC5604i, interfaceC84103o0M18680a, InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), bool);
        this.fastNFuriousExperience = interfaceC5625s0M25683d02;
        InterfaceC5625s0<Boolean> interfaceC5625s0M25683d03 = C5608k.m25683d0(new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2$2 */
            public static final class C116842<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C116842.this.emit(null, this);
                    }
                }

                public C116842(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2.C116842.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2$2$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2.C116842.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r10)
                        goto L6b
                    L29:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L31:
                        kotlin.ResultKt.m122984b(r10)
                        aw3.j r10 = r8.$this_unsafeFlow
                        java.lang.Boolean r9 = (java.lang.Boolean) r9
                        boolean r9 = r9.booleanValue()
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r2 = r8.this$0
                        com.expedia.bookings.tnl.TnLEvaluator r2 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r2)
                        com.expedia.bookings.data.tnl.TnLMVTValue r4 = com.expedia.bookings.data.tnl.TnLMVTValue.VRBEX_APP_HOME_RECENT_SEARCHES_ANDROID
                        r5 = 2
                        r6 = 0
                        r7 = 0
                        boolean r2 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariant$default(r2, r4, r7, r5, r6)
                        if (r2 != 0) goto L5d
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r8 = r8.this$0
                        com.expedia.bookings.tnl.TnLEvaluator r8 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r8)
                        com.expedia.bookings.data.tnl.TnLMVTValue r2 = com.expedia.bookings.data.tnl.TnLMVTValue.MOJO_RECENT_SEARCHES
                        boolean r8 = r8.isControl(r2, r3)
                        if (r8 == 0) goto L5e
                        if (r9 != 0) goto L5e
                    L5d:
                        r7 = r3
                    L5e:
                        java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r7)
                        r0.label = r3
                        java.lang.Object r8 = r10.emit(r8, r0)
                        if (r8 != r1) goto L6b
                        return r1
                    L6b:
                        kotlin.Unit r8 = kotlin.Unit.f159932a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$2.C116842.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5625s0M25683d02.collect(new C116842(interfaceC5606j, this), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), Boolean.valueOf(TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.VRBEX_APP_HOME_RECENT_SEARCHES_ANDROID, false, 2, null) || tnLEvaluator.isControl(TnLMVTValue.MOJO_RECENT_SEARCHES, true)));
        this.showRecentSearches = interfaceC5625s0M25683d03;
        InterfaceC5625s0<RecentSearchCarouselItem> interfaceC5625s0M25683d04 = C5608k.m25683d0(C5608k.m25697k0(interfaceC5625s0M25683d03, new C11675x930f0517(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), new RecentSearchCarouselItem(null, null, null, null, false, 14, null));
        this.recentSearchesCarousel = interfaceC5625s0M25683d04;
        InterfaceC5604i<AbandonedCheckoutQuery.Data> interfaceC5604iM25697k0 = C5608k.m25697k0(interfaceC5597e0M25784a2, new C11676x930f0518(null, this));
        this.abandonedCheckout = interfaceC5604iM25697k0;
        InterfaceC5597e0<String> interfaceC5597e0M25784a6 = C5629u0.m25784a(null);
        this.abandonedCheckoutId = interfaceC5597e0M25784a6;
        InterfaceC5604i<AbandonedCheckoutPriceDetailsQuery.Data> interfaceC5604iM25697k02 = C5608k.m25697k0(interfaceC5597e0M25784a6, new C11677x930f0519(null, this));
        this.fybPriceDetails = interfaceC5604iM25697k02;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a7 = C5629u0.m25784a(bool);
        this.isFybPriceDetailedErrorState = interfaceC5597e0M25784a7;
        InterfaceC5597e0<PrepareCheckoutState> interfaceC5597e0M25784a8 = C5629u0.m25784a(null);
        this.prepareCheckoutState = interfaceC5597e0M25784a8;
        InterfaceC5597e0<Map<String, Element>> interfaceC5597e0M25784a9 = C5629u0.m25784a(new LinkedHashMap());
        this.mojoBottomSheets = interfaceC5597e0M25784a9;
        InterfaceC5597e0<Set<StateProperty>> interfaceC5597e0M25784a10 = C5629u0.m25784a(C41081x.m123629e());
        this.mojoLocalStateProperties = interfaceC5597e0M25784a10;
        InterfaceC5604i<RecentlyViewedPropertiesV2Item> interfaceC5604iM25697k03 = C5608k.m25697k0(interfaceC5597e0M25784a2, new C11678x930f051a(null, this));
        this.recentlyViewedV2 = interfaceC5604iM25697k03;
        InterfaceC5604i<SavedUpcomingTripCarouselQuery.TripsCollection> interfaceC5604iM25697k04 = C5608k.m25697k0(interfaceC5597e0M25784a2, new C11679x930f051b(null, this));
        this.savedUpcomingTrip = interfaceC5604iM25697k04;
        InterfaceC5625s0<TripsReviewCollectionQuery.TripsReviewCollection> interfaceC5625s0M25683d05 = C5608k.m25683d0(C5608k.m25697k0(interfaceC5597e0M25784a2, new C11680x930f051c(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), null);
        this.tripsReviewCollectionStateFlow = interfaceC5625s0M25683d05;
        InterfaceC5625s0<EGResult<ChatbotConfigQuery.ChatbotConfig>> interfaceC5625s0M25683d06 = C5608k.m25683d0(C5608k.m25697k0(interfaceC5597e0M25784a3, new C11681x930f051d(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), null);
        this.chatBotConfig = interfaceC5625s0M25683d06;
        final InterfaceC5604i<EGResult<List<MerchandisingCampaign>>> interfaceC5604iLoad = merchRepo.load(new CampaignRecommendationsQueryParams(2, null, null, 4, null));
        InterfaceC5625s0 interfaceC5625s0M25683d07 = C5608k.m25683d0(new InterfaceC5604i<List<? extends MerchandisingCampaign>>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3$2 */
            public static final class C116852<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C116852.this.emit(null, this);
                    }
                }

                public C116852(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3.C116852.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3$2$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3.C116852.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4d
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        java.lang.Object r5 = r5.getData()
                        java.util.List r5 = (java.util.List) r5
                        if (r5 != 0) goto L44
                        java.util.List r5 = kotlin.collections.C41063f.m123527n()
                    L44:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4d
                        return r1
                    L4d:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$3.C116852.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends MerchandisingCampaign>> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5604iLoad.collect(new C116852(interfaceC5606j), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), C41063f.m123527n());
        this.merchCampaigns = interfaceC5625s0M25683d07;
        final InterfaceC5604i<EGResult<List<MerchandisingCampaign>>> interfaceC5604iLoad2 = merchRepo.load(new CampaignRecommendationsQueryParams(null, "hero", null, 4, null));
        InterfaceC5625s0 interfaceC5625s0M25683d08 = C5608k.m25683d0(new InterfaceC5604i<MerchandisingCampaign>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4$2 */
            public static final class C116862<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C116862.this.emit(null, this);
                    }
                }

                public C116862(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4.C116862.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4$2$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4.C116862.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L51
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        java.lang.Object r5 = r5.getData()
                        java.util.List r5 = (java.util.List) r5
                        if (r5 == 0) goto L47
                        java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
                        com.expedia.bookings.merchandising.data.MerchandisingCampaign r5 = (com.expedia.bookings.merchandising.data.MerchandisingCampaign) r5
                        goto L48
                    L47:
                        r5 = 0
                    L48:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L51
                        return r1
                    L51:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$4.C116862.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super MerchandisingCampaign> interfaceC5606j, Continuation continuation2) {
                Object objCollect = interfaceC5604iLoad2.collect(new C116862(interfaceC5606j), continuation2);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), null);
        this.merchHero = interfaceC5625s0M25683d08;
        InterfaceC5604i<LxActivityRecommendationsItem> interfaceC5604iM25697k05 = C5608k.m25697k0(interfaceC5597e0M25784a2, new C11682x930f051e(null, this));
        this.lxActivityRecommendation = interfaceC5604iM25697k05;
        InterfaceC5604i<HomeFYBState> interfaceC5604iM25701n = C5608k.m25701n(interfaceC5604iM25697k02, interfaceC5597e0M25784a7, interfaceC5597e0M25784a8, new PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1(null));
        this.homeFYBV2State = interfaceC5604iM25701n;
        InterfaceC5604i<HomeCollectionsAndRecommendations> interfaceC5604iM25701n2 = C5608k.m25701n(getPersonalizedOffersRecommendation(), interfaceC5604iM25697k05, getCategoricalRecommendations(), new C11707xc5012616(null));
        this.homeCollectionsAndRecommendationsState = interfaceC5604iM25701n2;
        InterfaceC5604i<UpcomingSavedTripsAndReviewCollection> interfaceC5604iM25701n3 = C5608k.m25701n(interfaceC5604iM25697k04, interfaceC5625s0M25683d05, insurtechProductCollectionCarousel(), new C11712xdcefb525(null));
        this.upcomingSavedTripsAndReviewCollectionState = interfaceC5604iM25701n3;
        InterfaceC5604i<HomeContinueUserStateModules> interfaceC5604iM25700m = C5608k.m25700m(interfaceC5625s0M25683d04, interfaceC5604iM25697k0, interfaceC5604iM25697k03, this.lastActivitySignal, new PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1(null));
        this.homeContinueUserStateModules = interfaceC5604iM25700m;
        InterfaceC5604i<MojoCollection> interfaceC5604iCombine = FlowExtKt.combine(mojoNextUpcomingAndTripsData(), mojoSavedTripsData(), mojoMerchHeroData(), mojoSlimBrandMessagingData(), mojoMerchTilesData(), mojoSnowflakeData(), mojoRecentSearchesData(), mojoRTBData(), mojoPromotionsData(), mojoDealsBannerData(), mojoSavingFootnotesData(), merchHeroAerofoilData(), new PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1(null));
        this.mojoCollectionState = interfaceC5604iCombine;
        if (engagementBucketingUtil.shouldShowSweepstakesBanner()) {
            final InterfaceC5604i<EGResult<SweepstakesBannerQuery.Data>> interfaceC5604iLoad3 = sweepstakesBannerRepo.load(Unit.f159932a);
            continuation = null;
            interfaceC5604iM25661L = C5608k.m25683d0(new InterfaceC5604i<SweepstakesBannerQuery.Data>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5$2 */
                public static final class C116872<T> implements InterfaceC5606j {
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C116872.this.emit(null, this);
                        }
                    }

                    public C116872(InterfaceC5606j interfaceC5606j) {
                        this.$this_unsafeFlow = interfaceC5606j;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5.C116872.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5$2$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5.C116872.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L45
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r4 = r4.$this_unsafeFlow
                            com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                            java.lang.Object r5 = r5.getData()
                            r0.label = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L45
                            return r1
                        L45:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$5.C116872.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super SweepstakesBannerQuery.Data> interfaceC5606j, Continuation continuation2) {
                    Object objCollect = interfaceC5604iLoad3.collect(new C116872(interfaceC5606j), continuation2);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), null);
        } else {
            continuation = null;
            interfaceC5604iM25661L = C5608k.m25661L(null);
        }
        this.sweepstakesBannerQueryData = interfaceC5604iM25661L;
        InterfaceC5604i<ReferralCollectionState> interfaceC5604iM25701n4 = C5608k.m25701n(getFlowForRafUsingSurface(rafGraphqlServiceRepo), getFlowForRaf(rafGraphqlServiceRepo), interfaceC5604iM25661L, new PhoneLaunchFragmentViewModelImpl$referralCollectionState$1(continuation));
        this.referralCollectionState = interfaceC5604iM25701n4;
        InterfaceC5604i<DestinationDiscoveryModules> interfaceC5604iM25702o = C5608k.m25702o(getDestinationTravelGuideItem(), getDestinationTravelCollections(), new PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1(continuation));
        this.destinationDiscoveryState = interfaceC5604iM25702o;
        InterfaceC5604i<OneKeyLoyaltyBannerItem> interfaceC5604iM25697k06 = C5608k.m25697k0(C5608k.m25707t(C5608k.m25697k0(interfaceC5597e0M25784a2, new C11673xced19dda(continuation, this))), new C11674xced19ddb(continuation, this));
        this.oneKeyBanner = interfaceC5604iM25697k06;
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, false, 2, continuation) || TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER_WITH_DATES, false, 2, continuation) || TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, TnLMVTValue.SURFACE_AFTER_WIZARD_BANNER_NATIVE_TOGGLE, false, 2, continuation)) {
            final InterfaceC5604i<EGResult<InlineNotificationQuery.Data>> interfaceC5604iLoad4 = oneIdentityBannerRepo.load(inlineNotificationQueryParams);
            interfaceC5604iM25683d0 = C5608k.m25683d0(new InterfaceC5604i<InlineNotificationQuery.Data>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6$2 */
                public static final class C116882<T> implements InterfaceC5606j {
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C116882.this.emit(null, this);
                        }
                    }

                    public C116882(InterfaceC5606j interfaceC5606j) {
                        this.$this_unsafeFlow = interfaceC5606j;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6.C116882.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6$2$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6.C116882.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L45
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r4 = r4.$this_unsafeFlow
                            com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                            java.lang.Object r5 = r5.getData()
                            r0.label = r3
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L45
                            return r1
                        L45:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$map$6.C116882.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super InlineNotificationQuery.Data> interfaceC5606j, Continuation continuation2) {
                    Object objCollect = interfaceC5604iLoad4.collect(new C116882(interfaceC5606j), continuation2);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), null);
        } else {
            interfaceC5604iM25683d0 = C5608k.m25661L(continuation);
        }
        this.oneIdentityBanner = interfaceC5604iM25683d0;
        InterfaceC5604i<InlineNotificationQuery.Data> interfaceC5604i2 = interfaceC5604iM25683d0;
        InterfaceC5625s0<com.expedia.bookings.launch.template.TemplateState> interfaceC5625s0M25683d09 = C5608k.m25683d0(templateOrderingUseCase.getOrder(), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(companion2, 5000L, 0L, 2, null), new com.expedia.bookings.launch.template.TemplateState(null, true, null, null, null, false, false, false, 253, null));
        this.templateState = interfaceC5625s0M25683d09;
        this.templateComponentAttempts = new LinkedHashMap();
        InterfaceC5625s0<PriceInsightItem> priceInsight = priceInsightRepoHandler.getPriceInsight();
        this.priceInsight = priceInsight;
        InterfaceC5625s0<List<PriceInsightLivePriceItem>> priceInsightLivePrices = priceInsightRepoHandler.getPriceInsightLivePrices();
        this.priceInsightLivePrices = priceInsightLivePrices;
        InterfaceC5597e0<TemplateState> interfaceC5597e0M25784a11 = C5629u0.m25784a(TemplateState.Loading.INSTANCE);
        this._templateStateCore = interfaceC5597e0M25784a11;
        this.templateStateCore = interfaceC5597e0M25784a11;
        InterfaceC5604i<List<StorefrontItem>> interfaceC5604iM25706s = C5608k.m25706s(FlowExtKt.combineWithFactorySelector(interfaceC5597e0M25784a2, interfaceC5604iM25701n, tripFolderOfflineDataSource.getTripFolders(), priceInsight, priceInsightLivePrices, interfaceC5597e0M25784a4, interfaceC5604iM25700m, interfaceC5604iCombine, interfaceC5625s0M25683d08, interfaceC5625s0M25683d07, interfaceC5604iM25702o, interfaceC5604iM25701n4, interfaceC5604iM25697k06, interfaceC5604i2, getUserProfileDetails(), interfaceC5604iM25701n3, interfaceC5597e0M25784a5, getGeoLocationDetails(), interfaceC5604iM25701n2, tnLEvaluator.isVariant(TnLMVTValue.HOME_TEMPLATE_API_SCREEN, true) ? interfaceC5597e0M25784a11 : interfaceC5625s0M25683d09, interfaceC5625s0M25683d02, new PhoneLaunchFragmentViewModelImpl$storefrontItems$1(fnfStoreFrontItemFactory), new PhoneLaunchFragmentViewModelImpl$storefrontItems$2(storefrontItemFactory)), new PhoneLaunchFragmentViewModelImpl$storefrontItems$3(debounceProvider));
        this.storefrontItems = interfaceC5604iM25706s;
        ReviewSheetController reviewSheetControllerCreate = reviewsSheetControllerFactory.create(C4089e1.m18680a(this), interfaceC5625s0M25683d05);
        this.reviewSheetController = reviewSheetControllerCreate;
        InterfaceC5604i<List<StorefrontSheetItem>> interfaceC5604iM25702o2 = C5608k.m25702o(reviewSheetControllerCreate.getReviewSheetFlow(), interfaceC5625s0M25683d06, new PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1(this, null));
        this.storeFrontSheets = interfaceC5604iM25702o2;
        this.isTablet = deviceTypeSource.isTablet();
        C4103j0<Event<Integer>> c4103j0 = new C4103j0<>();
        this._smoothScrollToPosition = c4103j0;
        this.smoothScrollToPosition = c4103j0;
        this.isFabVisible = chatBotAvailabilityChecker.getChatBotAvailabilityFlow();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a12 = C5629u0.m25784a(bool);
        this.isBottomLoaderVisible = interfaceC5597e0M25784a12;
        InterfaceC5595d0<StorefrontEffect> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._effect = interfaceC5595d0M25715b;
        this.effect = interfaceC5595d0M25715b;
        this.state = FlowExtKt.combine(interfaceC5604iM25706s, interfaceC5604iM25702o2, interfaceC5597e0M25784a9, interfaceC5597e0M25784a10, isFabVisible(), interfaceC5597e0M25784a12, new PhoneLaunchFragmentViewModelImpl$state$1(this, null));
        this.beaconUrls = new LinkedHashSet();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116901(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116912(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116923(null), 3, null);
        refreshMessagingCard();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116934(inMemoryItins, this, null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116945(tabLayoutEventProducer, this, null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116956(tabLayoutEventProducer, this, null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116967(null), 3, null);
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.8
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PhoneLaunchFragmentViewModelImpl.this.tripFolderOfflineDataSource.reloadFromDisk();
                PhoneLaunchFragmentViewModelImpl.this.uisPrimeFetcher.getUserTraceId();
                chatBotAvailabilityChecker.checkChatBotAvailability();
                PhoneLaunchFragmentViewModelImpl.this.isSignedIn().setValue(it);
                PhoneLaunchFragmentViewModelImpl.this.getUserProfileDetails();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, compositeDisposable);
        priceInsightRepoHandler.providePISubscriptions(C4089e1.m18680a(this));
        fetchStoriesCarouselUseCase.invoke(C4089e1.m18680a(this), interfaceC5597e0M25784a5);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116989(null), 3, null);
    }

    private final boolean canSendAdaptexAttempt() {
        List<TemplateID> order;
        return (this.templateState.getValue().isLoading() || (order = this.templateState.getValue().getTemplateOrder().getOrder()) == null || order.isEmpty() || this.templateState.getValue().isAttemptSent()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayToastErrorMessage(String message) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117011(message, null), 3, null);
    }

    private final boolean enableMojoFeaturesOnVrbo() {
        return true;
    }

    private final InterfaceC5625s0<TemplateState> fetchTemplateState() {
        return C5608k.m25683d0(InterfaceC83041d.a.m262182a(this.templateDataProvider, null, this.templateRequestInput, C41077t.m123594n(TuplesKt.m122991a("client-platform", "ANDROID"), TuplesKt.m122991a("FileName", "PhoneLaunchFragmentViewModel"), TuplesKt.m122991a("TemplateId", String.valueOf(this.templateId)), TuplesKt.m122991a("X-EXTRAS", InterfaceC20301b.a.f69438p)), 1, null), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), TemplateState.Loading.INSTANCE);
    }

    private final InterfaceC5604i<CategoricalRecommendationsItem> getCategoricalRecommendations() {
        if (!this.categoricalRecommendationsBucketingHelper.showCategoricalRecommendations(true)) {
            return C5608k.m25661L(new CategoricalRecommendationsItem(null, new AbstractC76863d.Success(new CategoricalRecommendationsModuleQuery.Data(new CategoricalRecommendationsModuleQuery.CategoricalRecommendationsTabs(null, null)), false, null, null, C41077t.m123590j(), 14, null), 1, null));
        }
        final InterfaceC5604i<EGResult<CategoricalRecommendationsModuleQuery.Data>> interfaceC5604iLoad = this.categoricalRecommendationsRepo.load(this.categoricalRecommendationsParams);
        return C5608k.m25683d0(new InterfaceC5604i<CategoricalRecommendationsItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.launch.C11651x91bbbdb1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.C11651x91bbbdb1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getCategoricalRecommendations$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L51
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        com.expedia.bookings.androidcommon.uilistitem.CategoricalRecommendationsItem r2 = new com.expedia.bookings.androidcommon.uilistitem.CategoricalRecommendationsItem
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r4 = r4.this$0
                        com.expedia.util.EGResultToSharedUIEGResultMapper r4 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getEgResultToSharedUIEGResultMapper$p(r4)
                        uz2.d r4 = r4.map(r5)
                        r5 = 0
                        r2.<init>(r5, r4, r3, r5)
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r2, r0)
                        if (r4 != r1) goto L51
                        return r1
                    L51:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11651x91bbbdb1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super CategoricalRecommendationsItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new CategoricalRecommendationsItem(null, null, 3, null));
    }

    private final InterfaceC5604i<DestinationTravelShopItem> getDestinationTravelCollections() {
        final boolean zIsVariant = this.tnLEvaluator.isVariant(TnLMVTValue.TRAVEL_SHOP_LINK, true);
        if (!this.tnLEvaluator.isVariant(TnLMVTValue.TRAVEL_SHOP_PREVIEW_MODULE, true)) {
            return C5608k.m25661L(null);
        }
        final InterfaceC5604i<EGResult<TravelShopCollectionsQuery.Data>> interfaceC5604iLoad = this.destinationCollectionsRepo.load(qo3.f198520h);
        return C5608k.m25683d0(new InterfaceC5604i<DestinationTravelShopItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ boolean $canShowLink$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, boolean z14) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.$canShowLink$inlined = z14;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.expedia.bookings.launch.C11652xac13fe7e.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.C11652xac13fe7e.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelCollections$$inlined$map$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r12)
                        goto L4f
                    L29:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L31:
                        kotlin.ResultKt.m122984b(r12)
                        aw3.j r12 = r10.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r11 = (com.expedia.bookings.platformfeatures.result.EGResult) r11
                        com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem r4 = new com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem
                        uz2.d r6 = com.expedia.bookings.utils.EGResultExtensionsKt.toSharedUIEGResult(r11)
                        boolean r7 = r10.$canShowLink$inlined
                        r8 = 1
                        r9 = 0
                        r5 = 0
                        r4.<init>(r5, r6, r7, r8, r9)
                        r0.label = r3
                        java.lang.Object r10 = r12.emit(r4, r0)
                        if (r10 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11652xac13fe7e.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super DestinationTravelShopItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j, zIsVariant), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new DestinationTravelShopItem(null, new AbstractC76863d.Loading(null, null, 2, null), false, 5, null));
    }

    private final InterfaceC5604i<DestinationTravelGuideItem> getDestinationTravelGuideItem() {
        if (!this.destinationTravelGuideItemHelper.showDestinationTravelGuideItem()) {
            return C5608k.m25661L(null);
        }
        final InterfaceC5604i<EGResult<DestinationTravelGuideRecommendationQuery.Data>> interfaceC5604iLoad = this.destinationTravelGuideRepo.load(this.travelGuidePersonalizedQueryParams);
        return C5608k.m25683d0(new InterfaceC5604i<DestinationTravelGuideItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /* JADX WARN: Type inference failed for: r2v1, types: [com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem] */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.launch.C11653x607a8564.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.C11653x607a8564.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getDestinationTravelGuideItem$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L58
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r5 = r5.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                        java.lang.Object r6 = r6.getData()
                        wm.i$j r6 = (p709wm.DestinationTravelGuideRecommendationQuery.Data) r6
                        r7 = 0
                        if (r6 == 0) goto L4f
                        wm.i$p r6 = r6.getTravelGuideRecommendation()
                        if (r6 != 0) goto L48
                        goto L4f
                    L48:
                        com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem r2 = new com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem
                        r4 = 2
                        r2.<init>(r6, r7, r4, r7)
                        r7 = r2
                    L4f:
                        r0.label = r3
                        java.lang.Object r5 = r5.emit(r7, r0)
                        if (r5 != r1) goto L58
                        return r1
                    L58:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11653x607a8564.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super DestinationTravelGuideItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
    }

    private final InterfaceC5625s0<MojoItem> getFlowForAerofoil(final MojoParams params) {
        final InterfaceC5604i<SDUIMojoData> interfaceC5604iLoadPlacement = this.aerofoil.loadPlacement(params.getMojoContext().getPlacementId());
        return C5608k.m25683d0(new InterfaceC5604i<MojoItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ MojoParams $params$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, MojoParams mojoParams, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.$params$inlined = mojoParams;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r21, kotlin.coroutines.Continuation r22) {
                    /*
                        r20 = this;
                        r0 = r20
                        r1 = r22
                        boolean r2 = r1 instanceof com.expedia.bookings.launch.C11654xdfb1cd.AnonymousClass2.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1$2$1 r2 = (com.expedia.bookings.launch.C11654xdfb1cd.AnonymousClass2.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1$2$1 r2 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForAerofoil$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto Lce
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r21
                        com.expedia.bookings.storefront.mojo.SDUIMojoData r4 = (com.expedia.bookings.storefront.mojo.SDUIMojoData) r4
                        if (r4 != 0) goto L5c
                        com.expedia.bookings.services.mojo.MojoParams r0 = r0.$params$inlined
                        md0.rc2 r0 = r0.getMojoContext()
                        java.lang.String r8 = r0.getPlacementId()
                        com.expedia.bookings.androidcommon.uilistitem.MojoItem r6 = new com.expedia.bookings.androidcommon.uilistitem.MojoItem
                        r15 = 236(0xec, float:3.31E-43)
                        r16 = 0
                        r7 = 0
                        r9 = 0
                        r10 = 0
                        r11 = 0
                        r12 = 0
                        r13 = 0
                        r14 = 0
                        r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                        goto Lc5
                    L5c:
                        com.expediagroup.ui.platform.mojo.protocol.model.Element r6 = r4.getExtractedBottomSheet()
                        if (r6 == 0) goto L87
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r7 = r0.this$0
                        aw3.e0 r7 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getMojoBottomSheets$p(r7)
                    L68:
                        java.lang.Object r8 = r7.getValue()
                        r9 = r8
                        java.util.Map r9 = (java.util.Map) r9
                        com.expedia.bookings.services.mojo.MojoParams r10 = r0.$params$inlined
                        md0.rc2 r10 = r10.getMojoContext()
                        java.lang.String r10 = r10.getPlacementId()
                        kotlin.Pair r10 = kotlin.TuplesKt.m122991a(r10, r6)
                        java.util.Map r9 = kotlin.collections.C41077t.m123598r(r9, r10)
                        boolean r8 = r7.compareAndSet(r8, r9)
                        if (r8 == 0) goto L68
                    L87:
                        java.util.List r6 = r4.getExtractedLocalStateProperties()
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r7 = r0.this$0
                        aw3.e0 r7 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getMojoLocalStateProperties$p(r7)
                    L91:
                        java.lang.Object r8 = r7.getValue()
                        r9 = r8
                        java.util.Set r9 = (java.util.Set) r9
                        r10 = r6
                        java.lang.Iterable r10 = (java.lang.Iterable) r10
                        java.util.Set r9 = kotlin.collections.C41082y.m123637m(r9, r10)
                        boolean r8 = r7.compareAndSet(r8, r9)
                        if (r8 == 0) goto L91
                        com.expediagroup.ui.platform.mojo.protocol.model.Element r10 = r4.getElement()
                        com.expedia.bookings.services.mojo.MojoParams r0 = r0.$params$inlined
                        md0.rc2 r0 = r0.getMojoContext()
                        java.lang.String r11 = r0.getPlacementId()
                        com.expedia.bookings.androidcommon.uilistitem.MojoItem r9 = new com.expedia.bookings.androidcommon.uilistitem.MojoItem
                        r18 = 236(0xec, float:3.31E-43)
                        r19 = 0
                        r12 = 0
                        r13 = 0
                        r14 = 0
                        r15 = 0
                        r16 = 0
                        r17 = 0
                        r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
                        r6 = r9
                    Lc5:
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r6, r2)
                        if (r0 != r3) goto Lce
                        return r3
                    Lce:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11654xdfb1cd.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super MojoItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoadPlacement.collect(new AnonymousClass2(interfaceC5606j, params, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new MojoItem(null, params.getMojoContext().getPlacementId(), null, null, true, false, null, null, 236, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5625s0<MojoItem> getFlowForMojo(final MojoParams params, final boolean isFnFVersion, final s73 lob) {
        final InterfaceC5604i<EGResult<SDUIMojoData>> interfaceC5604iLoad = this.mojoDataRepo.load(params);
        return C5608k.m25683d0(new InterfaceC5604i<MojoItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1$2 */
            public static final class C116552<T> implements InterfaceC5606j {
                final /* synthetic */ boolean $isFnFVersion$inlined;
                final /* synthetic */ s73 $lob$inlined;
                final /* synthetic */ MojoParams $params$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C116552.this.emit(null, this);
                    }
                }

                public C116552(InterfaceC5606j interfaceC5606j, MojoParams mojoParams, boolean z14, s73 s73Var, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.$params$inlined = mojoParams;
                    this.$isFnFVersion$inlined = z14;
                    this.$lob$inlined = s73Var;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                    /*
                        r18 = this;
                        r0 = r18
                        r1 = r20
                        boolean r2 = r1 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1.C116552.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1$2$1 r2 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1.C116552.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1$2$1 r2 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L36
                        if (r4 != r5) goto L2e
                        kotlin.ResultKt.m122984b(r1)
                        goto Lcf
                    L2e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L36:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r19
                        com.expedia.bookings.platformfeatures.result.EGResult r4 = (com.expedia.bookings.platformfeatures.result.EGResult) r4
                        java.lang.Object r6 = r4.getData()
                        com.expedia.bookings.storefront.mojo.SDUIMojoData r6 = (com.expedia.bookings.storefront.mojo.SDUIMojoData) r6
                        if (r6 == 0) goto L72
                        com.expediagroup.ui.platform.mojo.protocol.model.Element r6 = r6.getExtractedBottomSheet()
                        if (r6 == 0) goto L72
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r7 = r0.this$0
                        aw3.e0 r7 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getMojoBottomSheets$p(r7)
                    L53:
                        java.lang.Object r8 = r7.getValue()
                        r9 = r8
                        java.util.Map r9 = (java.util.Map) r9
                        com.expedia.bookings.services.mojo.MojoParams r10 = r0.$params$inlined
                        md0.rc2 r10 = r10.getMojoContext()
                        java.lang.String r10 = r10.getPlacementId()
                        kotlin.Pair r10 = kotlin.TuplesKt.m122991a(r10, r6)
                        java.util.Map r9 = kotlin.collections.C41077t.m123598r(r9, r10)
                        boolean r8 = r7.compareAndSet(r8, r9)
                        if (r8 == 0) goto L53
                    L72:
                        java.lang.Object r6 = r4.getData()
                        com.expedia.bookings.storefront.mojo.SDUIMojoData r6 = (com.expedia.bookings.storefront.mojo.SDUIMojoData) r6
                        if (r6 == 0) goto L9a
                        java.util.List r6 = r6.getExtractedLocalStateProperties()
                        if (r6 == 0) goto L9a
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r7 = r0.this$0
                        aw3.e0 r7 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getMojoLocalStateProperties$p(r7)
                    L86:
                        java.lang.Object r8 = r7.getValue()
                        r9 = r8
                        java.util.Set r9 = (java.util.Set) r9
                        r10 = r6
                        java.lang.Iterable r10 = (java.lang.Iterable) r10
                        java.util.Set r9 = kotlin.collections.C41082y.m123637m(r9, r10)
                        boolean r8 = r7.compareAndSet(r8, r9)
                        if (r8 == 0) goto L86
                    L9a:
                        java.lang.Object r6 = r4.getData()
                        com.expedia.bookings.storefront.mojo.SDUIMojoData r6 = (com.expedia.bookings.storefront.mojo.SDUIMojoData) r6
                        if (r6 == 0) goto La8
                        com.expediagroup.ui.platform.mojo.protocol.model.Element r6 = r6.getElement()
                    La6:
                        r8 = r6
                        goto Laa
                    La8:
                        r6 = 0
                        goto La6
                    Laa:
                        boolean r12 = r4 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                        com.expedia.bookings.services.mojo.MojoParams r4 = r0.$params$inlined
                        md0.rc2 r4 = r4.getMojoContext()
                        java.lang.String r9 = r4.getPlacementId()
                        com.expedia.bookings.androidcommon.uilistitem.MojoItem r7 = new com.expedia.bookings.androidcommon.uilistitem.MojoItem
                        boolean r13 = r0.$isFnFVersion$inlined
                        md0.s73 r14 = r0.$lob$inlined
                        r16 = 140(0x8c, float:1.96E-43)
                        r17 = 0
                        r10 = 0
                        r11 = 0
                        r15 = 0
                        r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r7, r2)
                        if (r0 != r3) goto Lcf
                        return r3
                    Lcf:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getFlowForMojo$$inlined$map$1.C116552.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super MojoItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C116552(interfaceC5606j, params, isFnFVersion, lob, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new MojoItem(null, params.getMojoContext().getPlacementId(), null, null, true, false, null, null, 236, null));
    }

    public static /* synthetic */ InterfaceC5625s0 getFlowForMojo$default(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, MojoParams mojoParams, boolean z14, s73 s73Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            s73Var = null;
        }
        return phoneLaunchFragmentViewModelImpl.getFlowForMojo(mojoParams, z14, s73Var);
    }

    private final InterfaceC5604i<ReferAFriendTile> getFlowForRaf(IRAFGraphqlServiceRepo rafGraphqlServiceRepo) {
        return this.launchListLogic.showRAFCardFromTripsEndpoint() ? C5608k.m25671V(rafGraphqlServiceRepo.getReferralProgramParts(), new C117041(null)) : C5608k.m25661L(null);
    }

    private final InterfaceC5604i<List<InlineNotification.SubBody>> getFlowForRafUsingSurface(IRAFGraphqlServiceRepo rafGraphqlServiceRepo) {
        return this.launchListLogic.shouldShowFriendReferralCardUsingSurface() ? C5608k.m25671V(rafGraphqlServiceRepo.getSurfaceReferralProgramParts(), new C117051(null)) : C5608k.m25661L(null);
    }

    private final InterfaceC5604i<LocationInfoItem> getGeoLocationDetails() {
        return this.productFlavourFeatureConfig.shouldShowWarmStartGeoLocation() ? C5608k.m25697k0(this.locationProvider.getLastLocation(), new C11656x477d8afd(null, this)) : C5608k.m25661L(null);
    }

    private final MojoParams getMojoParams(MojoPlacement placement) {
        return new MojoParams(new MojoContextInput("", placement.getValue()));
    }

    private final InterfaceC5604i<PersonalizedOffersRecommendationItem> getPersonalizedOffersRecommendation() {
        if (!this.bucketingHelper.showPersonalizedOffersRecommendationCarousel()) {
            return C5608k.m25661L(new PersonalizedOffersRecommendationItem(new AbstractC76863d.Success(new OffersRecommendationsModuleQuery.Data(null), false, null, null, C41077t.m123590j(), 14, null), false, null, null, null, false, false, 94, null));
        }
        final InterfaceC5604i<EGResult<OffersRecommendationsModuleQuery.Data>> interfaceC5604iLoad = this.personalizedOffersRecommendationRepo.load(this.persOffersRecParams);
        return C5608k.m25683d0(new InterfaceC5604i<PersonalizedOffersRecommendationItem>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
                    /*
                        r16 = this;
                        r0 = r16
                        r1 = r18
                        boolean r2 = r1 instanceof com.expedia.bookings.launch.C11658x4bc38b2b.AnonymousClass2.AnonymousClass1
                        if (r2 == 0) goto L17
                        r2 = r1
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1$2$1 r2 = (com.expedia.bookings.launch.C11658x4bc38b2b.AnonymousClass2.AnonymousClass1) r2
                        int r3 = r2.label
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        r5 = r3 & r4
                        if (r5 == 0) goto L17
                        int r3 = r3 - r4
                        r2.label = r3
                        goto L1c
                    L17:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1$2$1 r2 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$getPersonalizedOffersRecommendation$$inlined$map$1$2$1
                        r2.<init>(r1)
                    L1c:
                        java.lang.Object r1 = r2.result
                        java.lang.Object r3 = du3.C23268a.m68194g()
                        int r4 = r2.label
                        r5 = 1
                        if (r4 == 0) goto L35
                        if (r4 != r5) goto L2d
                        kotlin.ResultKt.m122984b(r1)
                        goto L60
                    L2d:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                        r0.<init>(r1)
                        throw r0
                    L35:
                        kotlin.ResultKt.m122984b(r1)
                        aw3.j r1 = r0.$this_unsafeFlow
                        r4 = r17
                        com.expedia.bookings.platformfeatures.result.EGResult r4 = (com.expedia.bookings.platformfeatures.result.EGResult) r4
                        com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem r6 = new com.expedia.bookings.androidcommon.uilistitem.PersonalizedOffersRecommendationItem
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r0 = r0.this$0
                        com.expedia.util.EGResultToSharedUIEGResultMapper r0 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getEgResultToSharedUIEGResultMapper$p(r0)
                        uz2.d r7 = r0.map(r4)
                        boolean r12 = r4 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                        r14 = 92
                        r15 = 0
                        r8 = 0
                        r9 = 0
                        r10 = 0
                        r11 = 0
                        r13 = 0
                        r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
                        r2.label = r5
                        java.lang.Object r0 = r1.emit(r6, r2)
                        if (r0 != r3) goto L60
                        return r3
                    L60:
                        kotlin.Unit r0 = kotlin.Unit.f159932a
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11658x4bc38b2b.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super PersonalizedOffersRecommendationItem> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new PersonalizedOffersRecommendationItem(null, false, null, null, null, true, false, 95, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5604i<WarmStartNameItem> getUserProfileDetails() {
        return this.productFlavourFeatureConfig.isLoyaltyInfoEnabled() ? C5608k.m25697k0(this.isSignedIn, new C11659x99476435(null, this)) : C5608k.m25661L(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WarmStartNameQueryParams getWarmStartNameQueryParams() {
        t52 t52Var = t52.f201332h;
        String expediaUserId = this.userStateManager.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "";
        }
        return new WarmStartNameQueryParams(t52Var, expediaUserId, this.productFlavourFeatureConfig.isLoyaltyInfoEnabled() ? AbstractC46506w0.INSTANCE.m146518b("HomeLoyaltyView") : AbstractC46506w0.INSTANCE.m146517a());
    }

    private final InterfaceC5604i<InsuranceProductCollectionCarousel> insurtechProductCollectionCarousel() {
        if (!this.tnLEvaluator.isVariant(TnLMVTValue.INSURANCE_PRODUCT_COLLECTION_TNL, true) || !this.isSignedIn.getValue().booleanValue()) {
            return C5608k.m25661L(null);
        }
        final InterfaceC5604i<EGResult<InsurtechProductCollectionQuery.Data>> interfaceC5604iLoad = this.insurtechProductCollectionRepo.load(Unit.f159932a);
        return C5608k.m25683d0(new InterfaceC5604i<InsuranceProductCollectionCarousel>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1$2", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = phoneLaunchFragmentViewModelImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.launch.C11661xa5154873.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1$2$1 r0 = (com.expedia.bookings.launch.C11661xa5154873.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1$2$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$insurtechProductCollectionCarousel$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L56
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                        com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel r2 = new com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel
                        com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = r5.this$0
                        com.expedia.util.EGResultToSharedUIEGResultMapper r5 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getEgResultToSharedUIEGResultMapper$p(r5)
                        uz2.d r5 = r5.map(r6)
                        r6 = 0
                        r4 = 2
                        n0.i1 r5 = kotlin.C53493s2.m167624k(r5, r6, r4, r6)
                        r2.<init>(r5, r6, r4, r6)
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r2, r0)
                        if (r5 != r1) goto L56
                        return r1
                    L56:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11661xa5154873.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super InsuranceProductCollectionCarousel> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
    }

    private final boolean isAdaptexMetadataValid() {
        String banditId;
        String payloadId;
        String campaignId = this.templateState.getValue().getCampaignId();
        return (campaignId == null || campaignId.length() == 0 || (banditId = this.templateState.getValue().getBanditId()) == null || banditId.length() == 0 || (payloadId = this.templateState.getValue().getPayloadId()) == null || payloadId.length() == 0) ? false : true;
    }

    private final InterfaceC5604i<MojoItem> merchHeroAerofoilData() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.AEROFOIL_HERO, true) ? getFlowForAerofoil(this.merchHeroAerofoilParams) : C5608k.m25661L(new MojoItem(null, this.merchHeroAerofoilParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null));
    }

    private final InterfaceC5604i<MojoItem> mojoDealsBannerData() {
        return mojoFastNFuriousComponent(this.mojoDealsBannerParams);
    }

    private final InterfaceC5604i<MojoItem> mojoFastNFuriousComponent(MojoParams params) {
        return C5608k.m25697k0(this.fastNFuriousExperience, new C11663xabe72ae(null, this, params));
    }

    private final InterfaceC5604i<MojoItem> mojoMerchHeroData() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MOJO_MERCH_HERO, true) ? getFlowForMojo$default(this, this.mojoMerchHeroParams, false, null, 6, null) : C5608k.m25661L(new MojoItem(null, this.mojoMerchHeroParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null));
    }

    private final InterfaceC5604i<MojoItem> mojoMerchTilesData() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MOJO_MERCH_TILES, true) ? getFlowForMojo$default(this, this.mojoMerchTilesParams, false, null, 6, null) : C5608k.m25661L(new MojoItem(null, this.mojoMerchTilesParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null));
    }

    private final InterfaceC5604i<MojoItem> mojoNextUpcomingAndTripsData() {
        return C5608k.m25697k0(this.isSignedIn, new C11664xa015396(null, this));
    }

    private final InterfaceC5604i<MojoItem> mojoPromotionsData() {
        return mojoFastNFuriousComponent(this.mojoPromotionsParams);
    }

    private final InterfaceC5604i<MojoItem> mojoRTBData() {
        return mojoFastNFuriousComponent(this.mojoRTBParams);
    }

    private final InterfaceC5604i<List<MojoItem>> mojoRecentSearchesData() {
        return C5608k.m25697k0(this.fastNFuriousExperience, new C11665xc6eb8d4b(null, this));
    }

    private final InterfaceC5604i<MojoItem> mojoSavedTripsData() {
        return (this.isSignedIn.getValue().booleanValue() && shouldLoadMojoData(TnLMVTValue.MOJO_SAVED_TRIPS)) ? getFlowForMojo$default(this, this.mojoSavedTripsAllLOBsParams, false, null, 6, null) : C5608k.m25661L(new MojoItem(null, this.mojoSavedTripsAllLOBsParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null));
    }

    private final InterfaceC5604i<MojoItem> mojoSavingFootnotesData() {
        return mojoFastNFuriousComponent(this.mojoSavingFootnotesParams);
    }

    private final InterfaceC5604i<MojoItem> mojoSlimBrandMessagingData() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MOJO_SLIM_BRAND_MESSAGING, true) ? getFlowForMojo$default(this, this.mojoSlimBrandMessagingParams, false, null, 6, null) : C5608k.m25661L(new MojoItem(null, this.mojoSlimBrandMessagingParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null));
    }

    private final InterfaceC5604i<MojoItem> mojoSnowflakeData() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.MOJO_SNOWFLAKE, true) ? getFlowForMojo$default(this, this.mojoSnowflakeParams, false, null, 6, null) : C5608k.m25661L(new MojoItem(null, this.mojoSnowflakeParams.getMojoContext().getPlacementId(), null, null, false, false, null, null, 236, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refresh$lambda$52(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        Map<String, Boolean> map = phoneLaunchFragmentViewModelImpl.templateComponentAttempts;
        TemplateID templateID = TemplateID.PROPERTY_THEMES;
        Boolean boolRemove = map.remove(templateID.getId());
        Map<String, Boolean> map2 = phoneLaunchFragmentViewModelImpl.templateComponentAttempts;
        TemplateID templateID2 = TemplateID.DEALS_COLLECTIONS;
        Boolean boolRemove2 = map2.remove(templateID2.getId());
        phoneLaunchFragmentViewModelImpl.templateComponentAttempts.clear();
        phoneLaunchFragmentViewModelImpl.templateComponentAttempts.put(templateID.getId(), Boolean.valueOf(boolRemove != null ? boolRemove.booleanValue() : false));
        phoneLaunchFragmentViewModelImpl.templateComponentAttempts.put(templateID2.getId(), Boolean.valueOf(boolRemove2 != null ? boolRemove2.booleanValue() : false));
        phoneLaunchFragmentViewModelImpl.templateState.getValue().setInvalidated(false);
        return Unit.f159932a;
    }

    private final void refreshMessagingCard() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117111(null), 3, null);
    }

    private final void sendTemplateAdaptexAttemptEvent() {
        Collection collectionM123527n;
        List<TemplateID> order = this.templateState.getValue().getTemplateOrder().getOrder();
        int i14 = 0;
        if (order != null) {
            collectionM123527n = new ArrayList();
            for (Object obj : order) {
                Boolean bool = this.templateComponentAttempts.get(((TemplateID) obj).getId());
                if (bool != null ? bool.booleanValue() : false) {
                    collectionM123527n.add(obj);
                }
            }
        } else {
            collectionM123527n = C41063f.m123527n();
        }
        String campaignId = this.templateState.getValue().getCampaignId();
        if (campaignId == null) {
            campaignId = "";
        }
        String payloadId = this.templateState.getValue().getPayloadId();
        if (payloadId == null) {
            payloadId = "";
        }
        List listM123518e = C41062e.m123518e(new UISPrimeData.UISPrimeAdaptExEventData(payloadId, "LOAD", "HOME_PAGE", true, null, 16, null));
        String banditId = this.templateState.getValue().getBanditId();
        String str = banditId == null ? "" : banditId;
        String payloadId2 = this.templateState.getValue().getPayloadId();
        String str2 = payloadId2 == null ? "" : payloadId2;
        Collection collection = collectionM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        for (Object obj2 : collection) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(new UISPrimeData.UISPrimeAdaptExEventBanditLevel(String.valueOf(i14), ((TemplateID) obj2).getId()));
            i14 = i15;
        }
        UISPrimeData.UISPrimeAdaptExEvent uISPrimeAdaptExEvent = new UISPrimeData.UISPrimeAdaptExEvent(campaignId, listM123518e, C41062e.m123518e(new UISPrimeData.UISPrimeAdaptExEventBanditPayload(str, str2, arrayList, null, false, 8, null)));
        this.appAnalytics.trackCustomMicroMessages(C41062e.m123518e(new AnalyticsMicroMessage(uISPrimeAdaptExEvent.getSchemaName(), uISPrimeAdaptExEvent)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d sharedUiSignalProvider_delegate$lambda$0() {
        return C33416e.f126056a.m99023f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldLoadMojoData(TnLMVTValue tnl) {
        return this.productFlavourFeatureConfig.isVrBrand() ? enableMojoFeaturesOnVrbo() : this.tnLEvaluator.isVariant(tnl, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldLoadRecentlyViewedV2(boolean isSignedIn) {
        return isSignedIn || this.productFlavourFeatureConfig.isVrBrand();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateTemplate(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.C117131
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$1 r0 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.C117131) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$1 r0 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = (com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl) r5
            kotlin.ResultKt.m122984b(r6)
            goto L57
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.tnl.TnLEvaluator r6 = r5.tnLEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r2 = com.expedia.bookings.data.tnl.TnLMVTValue.HOME_TEMPLATE_API_SCREEN
            boolean r6 = r6.isVariant(r2, r3)
            if (r6 == 0) goto L6c
            aw3.s0 r6 = r5.fetchTemplateState()
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1 r2 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$updateTemplate$updateTemplate$1
            r4 = 0
            r2.<init>(r4)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = aw3.C5608k.m25654E(r6, r2, r0)
            if (r6 != r1) goto L57
            return r1
        L57:
            com.eg.android.core.template.models.TemplateState r6 = (com.p063eg.android.core.template.models.TemplateState) r6
            boolean r0 = r6 instanceof com.p063eg.android.core.template.models.TemplateState.Loaded
            if (r0 == 0) goto L6c
            aw3.e0<com.eg.android.core.template.models.TemplateState> r5 = r5._templateStateCore
        L5f:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.eg.android.core.template.models.TemplateState r1 = (com.p063eg.android.core.template.models.TemplateState) r1
            boolean r0 = r5.compareAndSet(r0, r6)
            if (r0 == 0) goto L5f
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.updateTemplate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void addPendingAction(@NotNull StorefrontAction storefrontAction) {
        Intrinsics.checkNotNullParameter(storefrontAction, "storefrontAction");
        this.pendingActionQueue.offer(storefrontAction);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void closeAbandonedCheckoutAction() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C116991(null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void closeReviewsSheet() {
        this.reviewSheetController.closeSheet();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void deleteRecentSearchItem(String recentSearchId) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117001(recentSearchId, this, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void displayWishlistToast(@NotNull WishlistToast toast, Function0<Unit> toastAction) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117021(toast, toastAction, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void fetchFinishBookingPriceDetails(String abandonedCheckoutId) {
        if (!TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.FINISH_YOUR_BOOKING_V2, false, 2, null) || abandonedCheckoutId == null) {
            return;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117031(abandonedCheckoutId, this, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void fireBeacon(List<String> urls) {
        if (urls != null) {
            for (String str : urls) {
                if (!this.beaconUrls.contains(str)) {
                    this.beaconUrls.add(str);
                    this.mesoEventCollectorDataSource.fireBeacon(str);
                }
            }
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    @NotNull
    public InterfaceC5604i<StorefrontEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final GeoLocationQueryParams getGeoLocationQueryParams(Location location) {
        if (location != null) {
            this.coordinatesInput = new CoordinatesInput(location.getLatitude(), location.getLongitude());
        }
        return new GeoLocationQueryParams(this.coordinatesInput, this.userId.getValue());
    }

    @NotNull
    public final InterfaceC77835d getSharedUiSignalProvider() {
        return (InterfaceC77835d) this.sharedUiSignalProvider.getValue();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public boolean getShouldRefreshTemplate() {
        return this.templateState.getValue().getShouldRefresh();
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getShowRecentSearches() {
        return this.showRecentSearches;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    @NotNull
    public AbstractC4088e0<Event<Integer>> getSmoothScrollToPosition() {
        return this.smoothScrollToPosition;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    @NotNull
    public InterfaceC5604i<StorefrontState> getState() {
        return this.state;
    }

    @NotNull
    public final InterfaceC5625s0<TripsReviewCollectionQuery.TripsReviewCollection> getTripsReviewCollectionStateFlow$project_travelocityRelease() {
        return this.tripsReviewCollectionStateFlow;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void handle(@NotNull InterfaceC6297a interaction) {
        SDUIToast sDUIToastCreate;
        SnackbarViewModel snackbarViewModelCreate;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof InterfaceC6298b) {
            this.isBottomLoaderVisible.setValue(Boolean.valueOf(((InterfaceC6298b) interaction).getIsLoading()));
            return;
        }
        if (interaction instanceof InterfaceC6299c) {
            InterfaceC6299c interfaceC6299c = (InterfaceC6299c) interaction;
            TripsToast toast = interfaceC6299c.getTripsViewData().getToast();
            if (toast == null || (sDUIToastCreate = this.toastFactory.create(toast)) == null || (snackbarViewModelCreate = this.tripsSnackbarViewModelFactory.create(sDUIToastCreate, null, interfaceC6299c.getTripsViewData().m116740c())) == null) {
                return;
            }
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new PhoneLaunchFragmentViewModelImpl$handle$3$1(this, snackbarViewModelCreate, null), 3, null);
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void handleDuetSurveyLaunch(@NotNull Context context) {
        String signal;
        Intrinsics.checkNotNullParameter(context, "context");
        DuetSurveyData homeExpedia = this.tnLEvaluator.isVariant(TnLMVTValue.DUET_IMPLEMENTATION_ON_HOME_EXPEDIA, true) ? new DuetSurveyData.HomeExpedia() : this.tnLEvaluator.isVariant(TnLMVTValue.DUET_IMPLEMENTATION_ON_HOME_HCOM, true) ? new DuetSurveyData.HomeHcom() : this.tnLEvaluator.isVariant(TnLMVTValue.DUET_IMPLEMENTATION_ON_HOME_VRBO, true) ? new DuetSurveyData.HomeVrBo() : null;
        if (homeExpedia != null) {
            QualtricsSurvey qualtricsSurvey = this.qualtricsSurvey;
            String key = QualtricsProperty.LOYALTY.getKey();
            String loyaltyTierApiValue = this.userStateManager.getLoyaltyTierApiValue();
            String str = "";
            if (loyaltyTierApiValue == null) {
                loyaltyTierApiValue = "";
            }
            Pair pair = new Pair(key, loyaltyTierApiValue);
            String key2 = QualtricsProperty.USER_STATE.getKey();
            LastActivitySignalData value = this.lastActivitySignal.getValue();
            LastActivitySignalDataModel lastActivitySignalDataModel = value instanceof LastActivitySignalDataModel ? (LastActivitySignalDataModel) value : null;
            if (lastActivitySignalDataModel != null && (signal = lastActivitySignalDataModel.getSignal()) != null) {
                str = signal;
            }
            qualtricsSurvey.addQualtricsProperties(context, C41063f.m123530q(pair, new Pair(key2, str), new Pair(QualtricsProperty.VIEW.getKey(), "home"), new Pair(QualtricsProperty.APP.getKey(), this.buildConfigProvider.getFlavor()), new Pair(QualtricsProperty.SURVEY.getKey(), homeExpedia.getSurveyId()), new Pair(QualtricsProperty.ZONE_ID.getKey(), homeExpedia.getZoneId())));
            this.qualtricsSurvey.changeInitializationDelay(5000L);
            this.qualtricsSurvey.showSurvey(context, homeExpedia.getSurveyId(), homeExpedia.getInterceptId());
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void handleMojoAction(@NotNull MojoAction action, @NotNull Function1<? super StorefrontAction, Unit> handleAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117061(action, handleAction, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void handleTemplateComponentAdaptexAttempt(@NotNull TemplateComponentAdaptexAttemptAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.templateComponentAttempts.put(action.getTemplateComponentId(), Boolean.valueOf(action.isQualified()));
        if (isAdaptexMetadataValid() && canSendAdaptexAttempt()) {
            List<TemplateID> order = this.templateState.getValue().getTemplateOrder().getOrder();
            if (order == null) {
                order = C41063f.m123527n();
            }
            List<TemplateID> list = order;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TemplateID) it.next()).getId());
            }
            if (!arrayList.isEmpty()) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if (!this.templateComponentAttempts.containsKey((String) it4.next())) {
                        return;
                    }
                }
            }
            this.templateState.getValue().setAttemptSent(true);
            sendTemplateAdaptexAttemptEvent();
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void handleTemplateComponentAdaptexSuccess(@NotNull TemplateComponentAdaptexSuccessAction action) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(action, "action");
        if (isAdaptexMetadataValid() && this.templateState.getValue().isAttemptSent() && !this.templateState.getValue().isInvalidated()) {
            List<TemplateID> order = this.templateState.getValue().getTemplateOrder().getOrder();
            if (order != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : order) {
                    Boolean bool = this.templateComponentAttempts.get(((TemplateID) obj).getId());
                    if (bool != null ? bool.booleanValue() : false) {
                        arrayList.add(obj);
                    }
                }
                listM123527n = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((TemplateID) it.next()).getId());
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            String campaignId = this.templateState.getValue().getCampaignId();
            if (campaignId == null) {
                campaignId = "";
            }
            String payloadId = this.templateState.getValue().getPayloadId();
            if (payloadId == null) {
                payloadId = "";
            }
            UISPrimeData.UISPrimeAdaptExEvent uISPrimeAdaptExEvent = new UISPrimeData.UISPrimeAdaptExEvent(campaignId, C41062e.m123518e(new UISPrimeData.UISPrimeAdaptExEventData(payloadId, MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, "HOME_COMPONENT", true, C41062e.m123518e(new UISPrimeData.UISPrimeAdaptExEventProperty("rank", String.valueOf(listM123527n.indexOf(action.getTemplateComponentId())))))), null, 4, null);
            this.appAnalytics.trackCustomMicroMessages(C41062e.m123518e(new AnalyticsMicroMessage(uISPrimeAdaptExEvent.getSchemaName(), uISPrimeAdaptExEvent)));
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void invalidateAdaptexAttempt() {
        if (this.templateState.getValue().isAttemptSent()) {
            this.templateState.getValue().setInvalidated(true);
        }
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    /* renamed from: isFragmentInitialCreation, reason: from getter */
    public boolean getIsFragmentInitialCreation() {
        return this.isFragmentInitialCreation;
    }

    /* renamed from: isHomeViewUsable, reason: from getter */
    public final boolean getIsHomeViewUsable() {
        return this.isHomeViewUsable;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> isSignedIn() {
        return this.isSignedIn;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void navigateToMarquee() {
        this.isMarqueeAdClicked = true;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void navigateToSponsoredContent() {
        this.isSponsoredContentClicked = true;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void onStart() {
        refreshMarquee();
        refreshSponsoredContent();
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void openChatbot() {
        this.shouldLoadChatbot.setValue(Boolean.TRUE);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void prepareCheckoutAction(HomePrepareCheckoutAction prepareCheckout) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117081(prepareCheckout, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void refresh() {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.refresh():void");
    }

    public final void refreshMarquee() {
        if (!this.isMarqueeAdClicked) {
            getSharedUiSignalProvider().publish(new C30621a());
        }
        this.isMarqueeAdClicked = false;
    }

    public final void refreshSponsoredContent() {
        if (!this.isSponsoredContentClicked) {
            getSharedUiSignalProvider().publish(new C30627g());
        }
        this.isSponsoredContentClicked = false;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void resetPrepareCheckoutState() {
        this.prepareCheckoutState.setValue(null);
    }

    public final void setHomeViewUsable(boolean z14) {
        this.isHomeViewUsable = z14;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void setIsFragmentInitialCreation(boolean created) {
        this.isFragmentInitialCreation = created;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void setShouldRefreshTemplate(boolean value) {
        this.templateState.getValue().setShouldRefresh(value);
    }

    public final boolean shouldLoadSavedUpcomingTrip() {
        return this.productFlavourFeatureConfig.isVrBrand() ? !enableMojoFeaturesOnVrbo() : TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.MOJO_NEXT_UPCOMING_AND_TRIP_ATTACH, false, 2, null) && TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.MOJO_SAVED_TRIPS, false, 2, null) && TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.MOJO_ATTACH_LOB_ON_HOME, false, 2, null);
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void smoothScrollToTop() {
        this._smoothScrollToPosition.mo18675p(new Event<>(0));
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    public void stopHomePerformanceTracker() {
        if (this.isHomeViewUsable) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.HOME.getId(), null, 2, null));
        this.isHomeViewUsable = true;
    }

    @Override // com.expedia.bookings.launch.PhoneLaunchFragmentViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> isFabVisible() {
        return this.isFabVisible;
    }

    private static /* synthetic */ void getAbandonedCheckout$annotations() {
    }

    public static /* synthetic */ void isSignedIn$annotations() {
    }
}
