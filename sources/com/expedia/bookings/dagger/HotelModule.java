package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.analytics.tracking.HotelTravelerSelectorTracker;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.AnalyticsFactoryImpl;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.helpers.TrackingBuilder;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.dagger.ViewInjector;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.error.legacy.BaseErrorViewModel;
import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.location.CurrentLocationObservable;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.growth.p077vm.GrowthShareViewModelImpl;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import com.expedia.bookings.growth.utils.ShareUtils;
import com.expedia.bookings.hotel.dagger.HotelViewInjectorImpl;
import com.expedia.bookings.itin.utils.PhoneCallUtilImpl;
import com.expedia.bookings.packages.tracking.PackageTrackingInterface;
import com.expedia.bookings.packages.tracking.PackagesTracking;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GraphQLHotelServices;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.utils.ExposureInputs;
import com.expedia.bookings.utils.LoyaltyUtil;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.dagger.HotelViewInjector;
import com.expedia.hotels.error.HotelErrorViewModel;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepositoryImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.map.HotelMapViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import com.expedia.hotels.infosite.gallery.util.HotelDetailGalleryTrackingImpl;
import com.expedia.hotels.infosite.widgetManager.HotelInfoSiteWidgetManager;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.onekey.OneKeyDataSource;
import com.expedia.hotels.onekey.OneKeyDataSourceImpl;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.calendar.HotelCustomDateTitleProvider;
import com.expedia.hotels.search.sortAndFilter.HotelSearchHandler;
import com.expedia.hotels.search.sortAndFilter.HotelSearchSuggestionViewModel;
import com.expedia.hotels.search.sortAndFilter.HotelUniversalSortAndFilterVM;
import com.expedia.hotels.search.sortAndFilter.sharedui.HotelSortAndFilterSharedUIViewModel;
import com.expedia.hotels.search.suggestion.HotelMapSuggestionAdapterViewModel;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.search.thematicsearch.HotelThematicSearchCriteriaHandler;
import com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler;
import com.expedia.hotels.search.tracking.HotelSearchTrackingDataBuilder;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviourImpl;
import com.expedia.hotels.searchresults.sortfilter.tracking.FilterTracker;
import com.expedia.hotels.searchresults.sortfilter.tracking.HotelFilterTracker;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTracking;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTrackingImpl;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandlerImpl;
import com.expedia.hotels.searchresults.widget.HotelMapSuggestionAdapter;
import com.expedia.hotels.tracking.DefaultHotelsPageIdentityProvider;
import com.expedia.hotels.tracking.HotelCalendarTracking;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelErrorTrackingImpl;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.hotels.utils.HotelInfoManager;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.HotelSearchPrefillDateProvider;
import com.expedia.hotels.utils.HotelSearchPrefillDateProviderImpl;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import com.expedia.hotels.utils.LoyaltyUtilImpl;
import com.expedia.p148vm.WebViewConfirmationUtils;
import com.expedia.packages.hotels.tracking.PackagesHotelResultsExtensionProviderImpl;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.packages.tracking.PackagesPageIdentityProviderImpl;
import com.expedia.tempGraphQLDataConverters.CommonGraphQLMapperKt;
import com.expedia.util.AppShareableLink;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SocialShareSheetActionHelper;
import com.google.maps.android.p156ui.C19453a;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.NotificationOptionalContextInput;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import p43.StepIndicatorData;
import ut3.C76443a;
import uz2.C76871l;
import uz2.C76874o;
import uz2.InterfaceC76870k;
import uz2.InterfaceC76873n;
import vj0.InterfaceC77835d;
import vs3.C78305b;
import vt3.C78331a;
import wb2.C79137q;
import wb2.InterfaceC79132l;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: HotelModule.kt */
@Metadata(m122959d1 = {"\u0000ê\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u0012JA\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u0012JA\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u0012J7\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020.2\u0006\u0010$\u001a\u00020#2\u0006\u0010-\u001a\u00020,2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0002012\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0007¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b=\u0010>J%\u0010D\u001a\u00020!2\u0006\u0010@\u001a\u00020?2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0007¢\u0006\u0004\bD\u0010EJ)\u0010H\u001a\u00020G2\b\b\u0001\u0010F\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\bH\u0010IJW\u0010Y\u001a\u00020X2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\u0006\u0010-\u001a\u00020,2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\u0006\u0010U\u001a\u00020T2\u0006\u0010W\u001a\u00020VH\u0007¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H\u0007¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020_2\u0006\u0010\u0018\u001a\u00020^H\u0007¢\u0006\u0004\b`\u0010aJ\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010b\u001a\u00020\u0013H\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020g2\u0006\u0010b\u001a\u00020\u0013H\u0007¢\u0006\u0004\bh\u0010iJ\u0017\u0010m\u001a\u00020l2\u0006\u0010k\u001a\u00020jH\u0007¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020o2\u0006\u0010k\u001a\u00020jH\u0007¢\u0006\u0004\bp\u0010qJ\u000f\u0010s\u001a\u00020rH\u0007¢\u0006\u0004\bs\u0010tJ\u000f\u0010v\u001a\u00020uH\u0007¢\u0006\u0004\bv\u0010wJ\u0017\u0010z\u001a\u00020y2\u0006\u0010\u0018\u001a\u00020xH\u0007¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020}2\u0006\u0010$\u001a\u00020|H\u0007¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0018\u001a\u00030\u0080\u0001H\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0018\u001a\u00030\u0084\u0001H\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010\u0018\u001a\u00020gH\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u0018\u001a\u00030\u008b\u0001H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J'\u0010\u0094\u0001\u001a\u00030\u0093\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020uH\u0007¢\u0006\u0005\b\u0096\u0001\u0010wJ\u0013\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0007\u0010\u0018\u001a\u00030\u009a\u0001H\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010\u009e\u0001\u001a\u00020%H\u0007¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0013\u0010£\u0001\u001a\u00030¢\u0001H\u0007¢\u0006\u0006\b£\u0001\u0010¤\u0001J;\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010¦\u0001\u001a\u00030¥\u00012\b\u0010¨\u0001\u001a\u00030§\u00012\b\u0010ª\u0001\u001a\u00030©\u00012\b\u0010¬\u0001\u001a\u00030«\u0001H\u0007¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001c\u0010±\u0001\u001a\u00030§\u00012\u0007\u0010\u0018\u001a\u00030°\u0001H\u0007¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001c\u0010´\u0001\u001a\u00030©\u00012\u0007\u0010\u0018\u001a\u00030³\u0001H\u0007¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001d\u0010»\u0001\u001a\u00030¸\u00012\b\u0010·\u0001\u001a\u00030¶\u0001H\u0001¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001d\u0010À\u0001\u001a\u00030¶\u00012\b\u0010½\u0001\u001a\u00030¼\u0001H\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0013\u0010Ä\u0001\u001a\u00030Á\u0001H\u0001¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001d\u0010Ç\u0001\u001a\u00030³\u00012\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0007¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001c\u0010Ê\u0001\u001a\u00030«\u00012\u0007\u0010\u0018\u001a\u00030É\u0001H\u0007¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001d\u0010Ï\u0001\u001a\u00030Î\u00012\b\u0010Í\u0001\u001a\u00030Ì\u0001H\u0007¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0013\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0007¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001c\u0010Õ\u0001\u001a\u00030Ô\u00012\u0007\u0010\u009e\u0001\u001a\u00020%H\u0007¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001d\u0010Ú\u0001\u001a\u00030Ù\u00012\b\u0010Ø\u0001\u001a\u00030×\u0001H\u0007¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u001d\u0010ß\u0001\u001a\u00030Þ\u00012\b\u0010Ý\u0001\u001a\u00030Ü\u0001H\u0007¢\u0006\u0006\bß\u0001\u0010à\u0001J<\u0010á\u0001\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0006\bá\u0001\u0010â\u0001J\u001c\u0010å\u0001\u001a\u00030ä\u00012\u0007\u0010\u0018\u001a\u00030ã\u0001H\u0007¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001c\u0010é\u0001\u001a\u00030è\u00012\u0007\u0010\u0018\u001a\u00030ç\u0001H\u0007¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u001c\u0010í\u0001\u001a\u00030ì\u00012\u0007\u0010\u0018\u001a\u00030ë\u0001H\u0007¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0013\u0010ð\u0001\u001a\u00030ï\u0001H\u0007¢\u0006\u0006\bð\u0001\u0010ñ\u0001J1\u0010õ\u0001\u001a!\u0012\u0005\u0012\u00030ó\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020u\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010ô\u00010ò\u0001H\u0007¢\u0006\u0006\bõ\u0001\u0010ö\u0001J\u0015\u0010ø\u0001\u001a\u0005\u0018\u00010÷\u0001H\u0007¢\u0006\u0006\bø\u0001\u0010ù\u0001J\u0013\u0010û\u0001\u001a\u00030ú\u0001H\u0007¢\u0006\u0006\bû\u0001\u0010ü\u0001J.\u0010\u0081\u0002\u001a\u00030\u0080\u00022\u0007\u0010\u0007\u001a\u00030ý\u00012\b\u0010ÿ\u0001\u001a\u00030þ\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u001c\u0010\u0085\u0002\u001a\u00030\u0084\u00022\u0007\u0010\u0018\u001a\u00030\u0083\u0002H\u0007¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J/\u0010\u008c\u0002\u001a\u00030\u008b\u00022\b\u0010\u0088\u0002\u001a\u00030\u0087\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u008a\u0002\u001a\u00030\u0089\u0002H\u0007¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u001d\u0010\u0090\u0002\u001a\u00030\u0087\u00022\b\u0010\u008f\u0002\u001a\u00030\u008e\u0002H\u0007¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J\u001d\u0010\u0095\u0002\u001a\u00030\u0094\u00022\b\u0010\u0093\u0002\u001a\u00030\u0092\u0002H\u0007¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002¨\u0006\u0097\u0002"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HotelModule;", "", "<init>", "()V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "uisPrimeMergeTraceIdInterceptor", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "exposureInputUtil", "Lcom/expedia/bookings/services/IHotelServices;", "provideIHotelServices", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/hotels/utils/HotelExposureInputs;)Lcom/expedia/bookings/services/IHotelServices;", "Landroid/content/Context;", "applicationContext", "Lcom/google/maps/android/ui/a;", "provideIconGenerator", "(Landroid/content/Context;)Lcom/google/maps/android/ui/a;", "impl", "Lcom/expedia/bookings/utils/ExposureInputs;", "provideHotelExposureInputs", "(Lcom/expedia/hotels/utils/HotelExposureInputs;)Lcom/expedia/bookings/utils/ExposureInputs;", "provideIHotelOfferServices", "provideIHotelSearchServices", "provideIHotelCreateTripServices", "Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;", "shoppingCompositeFilterAdapter", "Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelSearchManager", "Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;", "vm", "Lcom/expedia/hotels/tracking/HotelTracking;", "tracking", "Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;", "hotelSearchHandler", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "provideHotelFilterActivityViewModel", "(Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;Lcom/expedia/hotels/utils/HotelSearchManager;Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideHotelSearchSuggestionViewModel", "(Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/hotels/utils/HotelSearchManager;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "provideHotelSortAndFilterManager", "(Lcom/expedia/hotels/utils/HotelSearchManager;)Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "provideHotelThematicSearchCriteriaHandler", "()Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "Lcom/expedia/hotels/search/sortAndFilter/sharedui/HotelSortAndFilterSharedUIViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "provideSortAndFilterSharedUIViewModel", "(Lcom/expedia/hotels/search/sortAndFilter/sharedui/HotelSortAndFilterSharedUIViewModel;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/hotels/search/tracking/HotelSearchTrackingDataBuilder;", "provideHotelTrackingBuilder", "()Lcom/expedia/hotels/search/tracking/HotelSearchTrackingDataBuilder;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "provideHotelSearchManager", "(Lcom/expedia/bookings/services/NotificationSpinnerService;Lvt3/a;)Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelServices", "Lcom/expedia/hotels/utils/HotelInfoManager;", "provideHotelInfoManager", "(Lcom/expedia/bookings/services/IHotelServices;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/hotels/utils/HotelInfoManager;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/GrowthShareInterface;", "growthSharingService", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "screenshotUtil", "Lcom/expedia/util/AppShareableLink;", "appShareableLink", "Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;", "shareLogHelper", "Lcom/expedia/util/SaveOnShareHelper;", "saveOnShareHelper", "Lcom/expedia/util/SocialShareSheetActionHelper;", "socialShareSheetActionHelper", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "provideGrowthShareViewModel", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/GrowthShareInterface;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;Lcom/expedia/util/AppShareableLink;Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;Lcom/expedia/util/SaveOnShareHelper;Lcom/expedia/util/SocialShareSheetActionHelper;)Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "providePackagesTracking", "()Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandlerImpl;", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "provideRecentActivitiesAnalyticsHandler", "(Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandlerImpl;)Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "context", "Lws3/q;", "Landroid/location/Location;", "provideLocationObservable", "(Landroid/content/Context;)Lws3/q;", "Lcom/expedia/bookings/itin/utils/PhoneCallUtilImpl;", "providePhoneCallUtils", "(Landroid/content/Context;)Lcom/expedia/bookings/itin/utils/PhoneCallUtilImpl;", "Lcom/expedia/bookings/hotel/dagger/HotelViewInjectorImpl;", "injector", "Lcom/expedia/bookings/androidcommon/dagger/ViewInjector;", "provideViewInjector", "(Lcom/expedia/bookings/hotel/dagger/HotelViewInjectorImpl;)Lcom/expedia/bookings/androidcommon/dagger/ViewInjector;", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "provideHotelViewInjector", "(Lcom/expedia/bookings/hotel/dagger/HotelViewInjectorImpl;)Lcom/expedia/hotels/dagger/HotelViewInjector;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "provideErrorTracking", "()Lcom/expedia/hotels/tracking/HotelErrorTracking;", "", "provideBuildModel", "()Ljava/lang/String;", "Lcom/expedia/hotels/infosite/details/map/HotelMapViewModel;", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "provideHotelMapViewModel", "(Lcom/expedia/hotels/infosite/details/map/HotelMapViewModel;)Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "Lcom/expedia/hotels/search/suggestion/HotelMapSuggestionAdapterViewModel;", "Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "provideMapSuggestionAdapterViewModel", "(Lcom/expedia/hotels/search/suggestion/HotelMapSuggestionAdapterViewModel;)Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "Lcom/expedia/hotels/error/HotelErrorViewModel;", "Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", "provideHotelErrorViewModel", "(Lcom/expedia/hotels/error/HotelErrorViewModel;)Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", "Lcom/expedia/hotels/searchresults/sortfilter/tracking/HotelFilterTracker;", "Lcom/expedia/hotels/searchresults/sortfilter/tracking/FilterTracker;", "provideHotelFilterTracking", "(Lcom/expedia/hotels/searchresults/sortfilter/tracking/HotelFilterTracker;)Lcom/expedia/hotels/searchresults/sortfilter/tracking/FilterTracker;", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "providePhoneCallUtil", "(Lcom/expedia/bookings/itin/utils/PhoneCallUtilImpl;)Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "Lcom/expedia/vm/WebViewConfirmationUtils;", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "provideWebViewConfirmationUtils", "(Lcom/expedia/vm/WebViewConfirmationUtils;)Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "productFeatureConfiguration", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "provideLoyaltyUtil", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)Lcom/expedia/bookings/utils/LoyaltyUtil;", "provideDeviceIdString", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "provideStepIndicatorResponseAdapter", "()Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "provideHotelDetailViewModel", "(Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;)Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "hotelTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "provideHotelTracking", "(Lcom/expedia/hotels/tracking/HotelTracking;)Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lcom/expedia/hotels/tracking/DefaultHotelsPageIdentityProvider;", "provideHotelsPageIdentityProvider", "()Lcom/expedia/hotels/tracking/DefaultHotelsPageIdentityProvider;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "packageHotelTracking", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;", "providePackageHotelTracker", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;)Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "providePackageHotelPageIdentity", "(Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "analyticsFactory", "Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "provideTrackingBuilder$project_travelocityRelease", "(Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;)Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "provideTrackingBuilder", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeService", "provideAnalyticsFactory$project_travelocityRelease", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "provideAnalyticsFactory", "Lcom/expedia/bookings/data/abacus/AbacusResponse;", "provideAbacusResponse$project_travelocityRelease", "()Lcom/expedia/bookings/data/abacus/AbacusResponse;", "provideAbacusResponse", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesSharedViewModel", "providePageIdentityProvider", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "Lcom/expedia/packages/hotels/tracking/PackagesHotelResultsExtensionProviderImpl;", "provideExtensionProvider", "(Lcom/expedia/packages/hotels/tracking/PackagesHotelResultsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/hotels/infosite/widgetManager/HotelInfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "provideInfoSiteWidgetManager", "(Lcom/expedia/hotels/infosite/widgetManager/HotelInfoSiteWidgetManager;)Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "provideHotelResultsFunctionalityBehaviour", "()Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "provideDetailGalleryTracking", "(Lcom/expedia/hotels/tracking/HotelTracking;)Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "Lcom/expedia/hotels/search/calendar/HotelCustomDateTitleProvider;", "hotelCustomDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "provideHotelCustomDateTitleProvider", "(Lcom/expedia/hotels/search/calendar/HotelCustomDateTitleProvider;)Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "Lcom/expedia/hotels/tracking/HotelCalendarTracking;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "provideHotelCalendarTracking", "(Lcom/expedia/hotels/tracking/HotelCalendarTracking;)Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "provideIHotelLaunchServices", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/hotels/utils/HotelExposureInputs;)Lcom/expedia/bookings/services/IHotelServices;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "provideHotelTravelerSelectorFactory", "(Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;)Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "Lcom/expedia/hotels/utils/HotelSearchPrefillDateProviderImpl;", "Lcom/expedia/hotels/utils/HotelSearchPrefillDateProvider;", "provideHotelSearchPrefillDate", "(Lcom/expedia/hotels/utils/HotelSearchPrefillDateProviderImpl;)Lcom/expedia/hotels/utils/HotelSearchPrefillDateProvider;", "Lcom/expedia/analytics/tracking/HotelTravelerSelectorTracker;", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "provideTravelerSelectorTracker", "(Lcom/expedia/analytics/tracking/HotelTravelerSelectorTracker;)Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "provideHotelsTrackingConstants", "()Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "provideExtensionsDataMap", "()Ljava/util/Map;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "provideStepIndicatorTracking", "()Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "provideFlightsStepIndicatorRepository", "()Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "apolloSource", "Lcom/expedia/hotels/onekey/OneKeyDataSource;", "provideOneKeyDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/hotels/onekey/OneKeyDataSource;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepositoryImpl;", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "provideFullScreenGalleryRepository", "(Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepositoryImpl;)Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "Luz2/n;", "sharedUIRepo", "Lvj0/d;", "signalProvider", "Lwb2/l;", "provideLodgingPriceAlertsViewModel", "(Luz2/n;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lvj0/d;)Lwb2/l;", "Luz2/o;", "repo", "provideSharedUIRepo", "(Luz2/o;)Luz2/n;", "Luz2/l;", "dataSource", "Luz2/k;", "provideSharedUIRemoteDataSource", "(Luz2/l;)Luz2/k;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response provideIHotelLaunchServices$lambda$1(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.proceed(chain.request());
    }

    private final IHotelServices provideIHotelServices(EndpointProviderInterface endpointProvider, OkHttpClient client, Interceptor interceptor, UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, BexApiContextInputProvider contextInputProvider, HotelExposureInputs exposureInputUtil) {
        String graphQLEndpointUrl = endpointProvider.getGraphQLEndpointUrl();
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        List<ExposureInput> exposureInputs = exposureInputUtil.getExposureInputs();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(exposureInputs, 10));
        Iterator<T> it = exposureInputs.iterator();
        while (it.hasNext()) {
            arrayList.add(CommonGraphQLMapperKt.toMapped((ExposureInput) it.next()));
        }
        return new GraphQLHotelServices(graphQLEndpointUrl, client, interceptor, uisPrimeMergeTraceIdInterceptor, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider.createContextInput(arrayList));
    }

    @HotelScope
    @NotNull
    public final PackagesHotelTracking packageHotelTracking(@NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new PackagesHotelTrackingImpl(parentViewProvider, uisPrimeTracking, pageIdentity, extensionProvider);
    }

    @HotelScope
    @NotNull
    public final AbacusResponse provideAbacusResponse$project_travelocityRelease() {
        AbacusResponse abacusResponse = C10185Db.sharedInstance.getAbacusResponse();
        Intrinsics.checkNotNullExpressionValue(abacusResponse, "getAbacusResponse(...)");
        return abacusResponse;
    }

    @HotelScope
    @NotNull
    public final AnalyticsFactory provideAnalyticsFactory$project_travelocityRelease(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        return new AnalyticsFactoryImpl(uisPrimeService);
    }

    @HotelScope
    @NotNull
    public final String provideBuildModel() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @HotelScope
    @NotNull
    public final DetailGalleryTracking provideDetailGalleryTracking(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        return new HotelDetailGalleryTrackingImpl(hotelTracking);
    }

    @HotelScope
    @NotNull
    public final String provideDeviceIdString() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @HotelScope
    @NotNull
    public final HotelErrorTracking provideErrorTracking() {
        return new HotelErrorTrackingImpl();
    }

    @HotelScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull PackagesHotelResultsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final Map<Component, Map<String, Object>> provideExtensionsDataMap() {
        return new LinkedHashMap();
    }

    @HotelScope
    @NotNull
    public final StepIndicatorRepository provideFlightsStepIndicatorRepository() {
        return new StepIndicatorRepository() { // from class: com.expedia.bookings.dagger.HotelModule.provideFlightsStepIndicatorRepository.1
            @Override // com.expedia.bookings.services.stepIndicator.StepIndicatorRepository
            public AbstractC80849q<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> stepIndicator(int legNumber, String pageHeader, AbstractC46506w0<String> jcid, AbstractC46506w0<String> multiItemSessionId, AbstractC46506w0<String> multiItemPriceToken, AbstractC46506w0<String> originalBookingId) {
                Intrinsics.checkNotNullParameter(pageHeader, "pageHeader");
                Intrinsics.checkNotNullParameter(jcid, "jcid");
                Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
                Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
                Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }
        };
    }

    @HotelScope
    @NotNull
    public final FullScreenGalleryRepository provideFullScreenGalleryRepository(@NotNull FullScreenGalleryRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final GrowthShareViewModel provideGrowthShareViewModel(@NotNull EndpointProviderInterface endpointProvider, @NotNull IPOSInfoProvider posInfoProvider, @NotNull GrowthShareInterface growthSharingService, @NotNull StringSource stringSource, @NotNull IScreenshotUtil screenshotUtil, @NotNull AppShareableLink appShareableLink, @NotNull ShareLogHelperImpl shareLogHelper, @NotNull SaveOnShareHelper saveOnShareHelper, @NotNull SocialShareSheetActionHelper socialShareSheetActionHelper) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(growthSharingService, "growthSharingService");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(screenshotUtil, "screenshotUtil");
        Intrinsics.checkNotNullParameter(appShareableLink, "appShareableLink");
        Intrinsics.checkNotNullParameter(shareLogHelper, "shareLogHelper");
        Intrinsics.checkNotNullParameter(saveOnShareHelper, "saveOnShareHelper");
        Intrinsics.checkNotNullParameter(socialShareSheetActionHelper, "socialShareSheetActionHelper");
        return new GrowthShareViewModelImpl(endpointProvider, posInfoProvider.getLocaleIdentifier(), String.valueOf(posInfoProvider.getSiteId()), posInfoProvider.getTwoLetterCountryCode(), growthSharingService, ShareScreenState.HOTEL_INFO, new GrowthTracking(), stringSource, screenshotUtil, new ShareUtils(), appShareableLink, shareLogHelper, saveOnShareHelper, socialShareSheetActionHelper);
    }

    @HotelScope
    @NotNull
    public final CalendarTracking provideHotelCalendarTracking(@NotNull HotelCalendarTracking calendarTracking) {
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        return calendarTracking;
    }

    @HotelScope
    @NotNull
    public final CustomDateTitleProvider provideHotelCustomDateTitleProvider(@NotNull HotelCustomDateTitleProvider hotelCustomDateTitleProvider) {
        Intrinsics.checkNotNullParameter(hotelCustomDateTitleProvider, "hotelCustomDateTitleProvider");
        return hotelCustomDateTitleProvider;
    }

    @HotelScope
    @NotNull
    public final BaseHotelDetailViewModel provideHotelDetailViewModel(@NotNull HotelDetailViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final BaseErrorViewModel provideHotelErrorViewModel(@NotNull HotelErrorViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final ExposureInputs provideHotelExposureInputs(@NotNull HotelExposureInputs impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final FilterViewModel provideHotelFilterActivityViewModel(@NotNull ShoppingCompositeFilterAdapter shoppingCompositeFilterAdapter, @NotNull HotelSearchManager hotelSearchManager, @NotNull HotelNameSuggestionAdapterViewModel vm4, @NotNull HotelTracking tracking, @NotNull HotelSearchHandler hotelSearchHandler) {
        Intrinsics.checkNotNullParameter(shoppingCompositeFilterAdapter, "shoppingCompositeFilterAdapter");
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        Intrinsics.checkNotNullParameter(vm4, "vm");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(hotelSearchHandler, "hotelSearchHandler");
        return new HotelUniversalSortAndFilterVM(shoppingCompositeFilterAdapter, hotelSearchManager, vm4, tracking, hotelSearchHandler);
    }

    @HotelScope
    @NotNull
    public final FilterTracker provideHotelFilterTracking(@NotNull HotelFilterTracker impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelInfoManager provideHotelInfoManager(@NotNull IHotelServices hotelServices, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(hotelServices, "hotelServices");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new HotelInfoManager(hotelServices, uisPrimeMergeTraceIdInterceptor, contextInputProvider);
    }

    @HotelScope
    @NotNull
    public final BaseHotelMapViewModel provideHotelMapViewModel(@NotNull HotelMapViewModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelResultsFunctionalityBehaviour provideHotelResultsFunctionalityBehaviour() {
        return new HotelResultsFunctionalityBehaviourImpl();
    }

    @HotelScope
    @NotNull
    public final HotelSearchManager provideHotelSearchManager(@NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject) {
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        return new HotelSearchManager(notificationSpinnerService, notificationOptionalContextSubject);
    }

    @NotNull
    public final HotelSearchPrefillDateProvider provideHotelSearchPrefillDate(@NotNull HotelSearchPrefillDateProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final FilterSearchSuggestionViewModel provideHotelSearchSuggestionViewModel(@NotNull HotelNameSuggestionAdapterViewModel vm4, @NotNull StringSource stringSource, @NotNull HotelSearchManager hotelSearchManager) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        return new HotelSearchSuggestionViewModel(vm4, hotelSearchManager, stringSource);
    }

    @HotelScope
    @NotNull
    public final HotelSortAndFilterManager provideHotelSortAndFilterManager(@NotNull HotelSearchManager hotelSearchManager) {
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        return hotelSearchManager;
    }

    @HotelScope
    @NotNull
    public final IHotelThematicSearchCriteriaHandler provideHotelThematicSearchCriteriaHandler() {
        return new HotelThematicSearchCriteriaHandler();
    }

    @HotelScope
    @NotNull
    public final IHotelTracking provideHotelTracking(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        return hotelTracking;
    }

    @HotelScope
    @NotNull
    public final HotelSearchTrackingDataBuilder provideHotelTrackingBuilder() {
        return new HotelSearchTrackingDataBuilder();
    }

    @HotelScope
    @NotNull
    public final TravelerSelectorFactory provideHotelTravelerSelectorFactory(@NotNull TravelerSelectorFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final HotelViewInjector provideHotelViewInjector(@NotNull HotelViewInjectorImpl injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        return injector;
    }

    @HotelScope
    @NotNull
    public final DefaultHotelsPageIdentityProvider provideHotelsPageIdentityProvider() {
        return new DefaultHotelsPageIdentityProvider();
    }

    @HotelScope
    @NotNull
    public final HotelsSharedTrackingConstants provideHotelsTrackingConstants() {
        return new HotelsSharedTrackingConstants(true, null, 2, null);
    }

    @HotelScope
    @NotNull
    public final IHotelServices provideIHotelCreateTripServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs exposureInputUtil) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(exposureInputUtil, "exposureInputUtil");
        return provideIHotelServices(endpointProvider, client, interceptor, uisPrimeMergeTraceIdInterceptor, contextInputProvider, exposureInputUtil);
    }

    @HotelScope
    @NotNull
    public final IHotelServices provideIHotelLaunchServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs exposureInputUtil) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(exposureInputUtil, "exposureInputUtil");
        String graphQLEndpointUrl = endpointProvider.getGraphQLEndpointUrl();
        Interceptor interceptor2 = new Interceptor() { // from class: com.expedia.bookings.dagger.d
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return HotelModule.provideIHotelLaunchServices$lambda$1(chain);
            }
        };
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        List<ExposureInput> exposureInputs = exposureInputUtil.getExposureInputs();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(exposureInputs, 10));
        Iterator<T> it = exposureInputs.iterator();
        while (it.hasNext()) {
            arrayList.add(CommonGraphQLMapperKt.toMapped((ExposureInput) it.next()));
        }
        return new GraphQLHotelServices(graphQLEndpointUrl, client, interceptor, interceptor2, abstractC80857yM245982b, abstractC80857yM239500d, contextInputProvider.createContextInput(arrayList));
    }

    @HotelScope
    @NotNull
    public final IHotelServices provideIHotelOfferServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs exposureInputUtil) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(exposureInputUtil, "exposureInputUtil");
        return provideIHotelServices(endpointProvider, client, interceptor, uisPrimeMergeTraceIdInterceptor, contextInputProvider, exposureInputUtil);
    }

    @HotelScope
    @NotNull
    public final IHotelServices provideIHotelSearchServices(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @NotNull UISPrimeMergeInterceptor uisPrimeMergeTraceIdInterceptor, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs exposureInputUtil) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeMergeTraceIdInterceptor, "uisPrimeMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(exposureInputUtil, "exposureInputUtil");
        return provideIHotelServices(endpointProvider, client, interceptor, uisPrimeMergeTraceIdInterceptor, contextInputProvider, exposureInputUtil);
    }

    @HotelScope
    @NotNull
    public final C19453a provideIconGenerator(@NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return new C19453a(applicationContext);
    }

    @HotelScope
    @NotNull
    public final InfoSiteWidgetManager provideInfoSiteWidgetManager(@NotNull HotelInfoSiteWidgetManager infoSiteWidgetManager) {
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        return infoSiteWidgetManager;
    }

    @HotelScope
    @NotNull
    public final AbstractC80849q<Location> provideLocationObservable(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC80849q<Location> abstractC80849qCreate = CurrentLocationObservable.create(context);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return abstractC80849qCreate;
    }

    @NotNull
    public final InterfaceC79132l provideLodgingPriceAlertsViewModel(@NotNull InterfaceC76873n sharedUIRepo, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        return new C79137q(sharedUIRepo, contextInputProvider.getContextInput(), signalProvider, null, 8, null);
    }

    @HotelScope
    @NotNull
    public final LoyaltyUtil provideLoyaltyUtil(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull BaseFeatureConfiguration productFeatureConfiguration) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(productFeatureConfiguration, "productFeatureConfiguration");
        return new LoyaltyUtilImpl(false, pointOfSaleSource, productFeatureConfiguration);
    }

    @HotelScope
    @NotNull
    public final HotelMapSuggestionAdapter provideMapSuggestionAdapterViewModel(@NotNull HotelMapSuggestionAdapterViewModel vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        return new HotelMapSuggestionAdapter(vm4);
    }

    @HotelScope
    @NotNull
    public final OneKeyDataSource provideOneKeyDataSource(@NotNull C43325c client, @NotNull Rx3ApolloSource apolloSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(apolloSource, "apolloSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new OneKeyDataSourceImpl(client, apolloSource, contextInputProvider);
    }

    @HotelScope
    @NotNull
    public final UISPrimeData.PageIdentity providePackageHotelPageIdentity(@NotNull PackagesPageIdentityProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl.getHSRPageIdentity();
    }

    @HotelScope
    @NotNull
    public final UISPrimeTracking providePackageHotelTracker(@NotNull UISPrimeTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final PackageTrackingInterface providePackagesTracking() {
        return new PackagesTracking();
    }

    @HotelScope
    @NotNull
    public final PackagesPageIdentityProvider providePageIdentityProvider(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        return new PackagesPageIdentityProviderImpl(packagesSharedViewModel);
    }

    @HotelScope
    @NotNull
    public final PhoneCallUtil providePhoneCallUtil(@NotNull PhoneCallUtilImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final PhoneCallUtilImpl providePhoneCallUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return new PhoneCallUtilImpl(packageManager);
    }

    @NotNull
    public final RecentActivitiesAnalyticsHandler provideRecentActivitiesAnalyticsHandler(@NotNull RecentActivitiesAnalyticsHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC76870k provideSharedUIRemoteDataSource(@NotNull C76871l dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return dataSource;
    }

    @NotNull
    public final InterfaceC76873n provideSharedUIRepo(@NotNull C76874o repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @HotelScope
    @NotNull
    public final SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel(@NotNull HotelSortAndFilterSharedUIViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @HotelScope
    @NotNull
    public final StepIndicatorResponseAdapter provideStepIndicatorResponseAdapter() {
        return new StepIndicatorResponseAdapter() { // from class: com.expedia.bookings.dagger.HotelModule.provideStepIndicatorResponseAdapter.1
            @Override // com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter
            public DrawableResource.ResIdHolder getIconDrawable(AndroidMultiItemStepIndicatorQuery.Label label) {
                Intrinsics.checkNotNullParameter(label, "label");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            @Override // com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter
            public ResultsTemplateActions mapAction(int legNumber, AndroidMultiItemStepIndicatorQuery.ChangeSelection changeSelection, Map<String, ? extends Object> extensions) {
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            @Override // com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter
            public StepIndicatorData toMapped(C46469e<? extends AndroidMultiItemStepIndicatorQuery.Data> c46469e, Map<String, ? extends Object> map, boolean z14) {
                return StepIndicatorResponseAdapter.DefaultImpls.toMapped(this, c46469e, map, z14);
            }
        };
    }

    @HotelScope
    public final StepIndicatorTracking provideStepIndicatorTracking() {
        return null;
    }

    @HotelScope
    @NotNull
    public final TrackingProviders provideTrackingBuilder$project_travelocityRelease(@NotNull AnalyticsFactory analyticsFactory) {
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        return TrackingBuilder.INSTANCE.getInstance(analyticsFactory);
    }

    @HotelScope
    @NotNull
    public final TravelerSelectorTracker provideTravelerSelectorTracker(@NotNull HotelTravelerSelectorTracker impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @HotelScope
    @NotNull
    public final ViewInjector provideViewInjector(@NotNull HotelViewInjectorImpl injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        return injector;
    }

    @HotelScope
    @NotNull
    public final WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(@NotNull WebViewConfirmationUtils impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
