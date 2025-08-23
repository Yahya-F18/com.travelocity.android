package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.view.AbstractC4086d1;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.AnalyticsFactoryImpl;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.helpers.TrackingBuilder;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.dagger.PackageModuleV2;
import com.expedia.bookings.dagger.tags.PackageScopeV2;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.growth.p077vm.GrowthShareViewModelImpl;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import com.expedia.bookings.growth.utils.ShareUtils;
import com.expedia.bookings.itin.utils.PhoneCallUtilImpl;
import com.expedia.bookings.packages.tracking.PackageTrackingInterface;
import com.expedia.bookings.packages.tracking.PackagesTracking;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.PackagesFilterTracker;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import com.expedia.hotels.infosite.gallery.util.HotelDetailGalleryTrackingImpl;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.sortAndFilter.HotelSearchSuggestionViewModel;
import com.expedia.hotels.search.sortAndFilter.HotelUniversalSortAndFilterVM;
import com.expedia.hotels.search.sortAndFilter.sharedui.HotelSortAndFilterSharedUIViewModel;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.searchresults.sortfilter.tracking.FilterTracker;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTracking;
import com.expedia.hotels.searchresults.tracking.PackagesHotelTrackingImpl;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import com.expedia.legacy.tracking.PackagesSearchTracking;
import com.expedia.p148vm.WebViewConfirmationUtils;
import com.expedia.packages.details.PackagesDetailsDataHandler;
import com.expedia.packages.details.PackagesDetailsDataHandlerImpl;
import com.expedia.packages.flights.shared.PackagesNearbyAirportSessionInfoHandler;
import com.expedia.packages.hotels.tracking.PackagesHotelResultsExtensionProviderImpl;
import com.expedia.packages.logger.telemetry.PackagesTelemetryLogger;
import com.expedia.packages.logger.telemetry.PackagesTelemetryLoggerImpl;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductNetworkDataSource;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepositoryImpl;
import com.expedia.packages.network.initiate.PackagesSessionInitiateNetworkDataSource;
import com.expedia.packages.network.initiate.PackagesSessionInitiateRepository;
import com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl;
import com.expedia.packages.network.primers.PackagesPrimersNetworkDataSource;
import com.expedia.packages.network.primers.PackagesPrimersRepository;
import com.expedia.packages.network.primers.PackagesPrimersRepositoryImpl;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsNetworkDataSource;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsRepository;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsRepositoryImpl;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLoggerImpl;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepositoryImpl;
import com.expedia.packages.search.PackagesSuggestionV4ServicesImpl;
import com.expedia.packages.shared.PackagesPageNameProvider;
import com.expedia.packages.shared.PackagesPageNameProviderImpl;
import com.expedia.packages.shared.PackagesSharedSessionInfoHandler;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PackagesSharedViewModelImpl;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.statemanagers.PackagesErrorDetailsImpl;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.packages.tracking.PackagesPageIdentityProviderImpl;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.util.AppShareableLink;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SocialShareSheetActionHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import md0.NotificationOptionalContextInput;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78331a;
import ws3.AbstractC80857y;

/* compiled from: PackageModuleV2.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/PackageModuleV2;", "", "<init>", "()V", "Lcom/expedia/packages/shared/PackagesSharedViewModelImpl;", "viewModel", "Landroidx/lifecycle/d1;", "bindsPackagesSharedViewModel", "(Lcom/expedia/packages/shared/PackagesSharedViewModelImpl;)Landroidx/lifecycle/d1;", "packagesSharedViewModelImpl", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "bindsPackagesSharedViewModelImp", "(Lcom/expedia/packages/shared/PackagesSharedViewModelImpl;)Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class PackageModuleV2 {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final PackagesSharedSessionInfoHandler packagesSharedSessionInfoHandler = new PackagesSharedSessionInfoHandler();

    @NotNull
    private static final PackagesNearbyAirportSessionInfoHandler pkgsNearbyAirportSessionInfoHandler = new PackagesNearbyAirportSessionInfoHandler();

    /* compiled from: PackageModuleV2.kt */
    @Metadata(m122959d1 = {"\u0000ä\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010 \u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J;\u00102\u001a\u00020/2\u0006\u0010'\u001a\u00020\u00192\b\b\u0001\u0010)\u001a\u00020(2\b\b\u0001\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020#2\u0006\u0010.\u001a\u00020-H\u0001¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020*2\u0006\u0010\"\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002062\u0006\u0010'\u001a\u00020\u001dH\u0001¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010'\u001a\u00020:H\u0007¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020:2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b>\u0010?JW\u0010T\u001a\u00020S2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020W2\u0006\u0010\"\u001a\u00020VH\u0007¢\u0006\u0004\bX\u0010YJ\u000f\u0010[\u001a\u00020ZH\u0007¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020_2\u0006\u0010^\u001a\u00020]H\u0007¢\u0006\u0004\b^\u0010`J/\u0010j\u001a\u00020i2\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020gH\u0007¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020e2\u0006\u0010\"\u001a\u00020lH\u0007¢\u0006\u0004\bm\u0010nJ\u0017\u0010t\u001a\u00020q2\u0006\u0010p\u001a\u00020oH\u0001¢\u0006\u0004\br\u0010sJ\u0017\u0010y\u001a\u00020o2\u0006\u0010v\u001a\u00020uH\u0001¢\u0006\u0004\bw\u0010xJ\u0017\u0010{\u001a\u00020g2\u0006\u0010\"\u001a\u00020zH\u0007¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u00020}2\u0006\u0010^\u001a\u00020]H\u0007¢\u0006\u0004\b~\u0010\u007fJ\u0013\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0007¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0013\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0007¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0007\u0010'\u001a\u00030\u0089\u0001H\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J+\u0010\u008f\u0001\u001a\u00030\u0089\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0007\u0010\"\u001a\u00030\u0090\u0001H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001d\u0010\u0097\u0001\u001a\u00030\u0096\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J/\u0010\u009e\u0001\u001a\u00030\u009d\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\u0006\u0010H\u001a\u00020G2\b\u0010\u009c\u0001\u001a\u00030\u009b\u0001H\u0007¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001d\u0010¡\u0001\u001a\u00030 \u00012\b\u0010\u009c\u0001\u001a\u00030\u009b\u0001H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001J.\u0010¨\u0001\u001a\u00030\u009b\u00012\b\u0010¤\u0001\u001a\u00030£\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030¦\u00010¥\u0001H\u0007¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001c\u0010¬\u0001\u001a\u00020l2\b\u0010«\u0001\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001c\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010\"\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0013\u0010²\u0001\u001a\u00030±\u0001H\u0007¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001d\u0010·\u0001\u001a\u00030¶\u00012\b\u0010µ\u0001\u001a\u00030´\u0001H\u0007¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001c\u0010½\u0001\u001a\u00030º\u00012\u0007\u0010'\u001a\u00030¹\u0001H\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J#\u0010À\u0001\u001a\u00030¹\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Á\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Ã\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Å\u0001"}, m122960d2 = {"Lcom/expedia/bookings/dagger/PackageModuleV2$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "providePhoneCallUtil", "(Landroid/content/Context;)Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "provideErrorHandler$project_travelocityRelease", "()Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "provideErrorHandler", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "providePackagesTracking", "()Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "providePackagesTrackingInterface", "()Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "Lla/c;", "client", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInput", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;", "provideSessionInitiateNetworkDataSource$project_travelocityRelease", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;", "provideSessionInitiateNetworkDataSource", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;", "provideSelectProductsNetworkDataSource$project_travelocityRelease", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;", "provideSelectProductsNetworkDataSource", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;", "impl", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "providePackageSearchResultsTelemetryLogger$project_travelocityRelease", "(Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;)Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "providePackageSearchResultsTelemetryLogger", "networkDataSource", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "hotelCalendarRules", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionsService", "psrTelemetryLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;", "providePkgSessionInitiateRepository$project_travelocityRelease", "(Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;", "providePkgSessionInitiateRepository", "Lcom/expedia/packages/search/PackagesSuggestionV4ServicesImpl;", "providePackageSuggestionV4Services", "(Lcom/expedia/packages/search/PackagesSuggestionV4ServicesImpl;)Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "providePkgSelectProductsRepository$project_travelocityRelease", "(Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;)Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "providePkgSelectProductsRepository", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "provideUDPMishopUIChangeSelectedProductRepository", "(Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;)Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "provideUDPMishopUIChangeSelectedProductNetworkDataSource$project_travelocityRelease", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;", "provideUDPMishopUIChangeSelectedProductNetworkDataSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/GrowthShareInterface;", "growthSharingService", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "screenshotUtil", "Lcom/expedia/util/AppShareableLink;", "appShareableLink", "Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;", "shareLogHelper", "Lcom/expedia/util/SaveOnShareHelper;", "saveOnShareHelper", "Lcom/expedia/util/SocialShareSheetActionHelper;", "socialShareSheetActionHelper", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "provideGrowthShareViewModel", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/GrowthShareInterface;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;Lcom/expedia/util/AppShareableLink;Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;Lcom/expedia/util/SaveOnShareHelper;Lcom/expedia/util/SocialShareSheetActionHelper;)Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "Lcom/expedia/vm/WebViewConfirmationUtils;", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "provideWebViewConfirmationUtils", "(Lcom/expedia/vm/WebViewConfirmationUtils;)Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lcom/expedia/hotels/searchresults/sortfilter/tracking/FilterTracker;", "provideFilterTracking", "()Lcom/expedia/hotels/searchresults/sortfilter/tracking/FilterTracker;", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "(Lcom/expedia/hotels/tracking/HotelTracking;)Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "packageHotelTracking", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "providePackageHotelPageIdentity", "(Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "analyticsFactory", "Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "provideTrackingBuilder$project_travelocityRelease", "(Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;)Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "provideTrackingBuilder", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeService", "provideAnalyticsFactory$project_travelocityRelease", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "provideAnalyticsFactory", "Lcom/expedia/packages/hotels/tracking/PackagesHotelResultsExtensionProviderImpl;", "provideExtensionProvider", "(Lcom/expedia/packages/hotels/tracking/PackagesHotelResultsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "provideDetailGalleryTracking", "(Lcom/expedia/hotels/tracking/HotelTracking;)Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "providePackagesSharedSessionInfoHandler", "()Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "providePackagesNearbyAirportSuggestionSessionInfoHandler", "()Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "providePackagesDetailsDataHandler", "()Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;", "Lcom/expedia/packages/network/primers/PackagesPrimersRepository;", "providePackagesSelectProductsPrimersRepository", "(Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;)Lcom/expedia/packages/network/primers/PackagesPrimersRepository;", "providePackagesPrimersNetworkDataSource$project_travelocityRelease", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/primers/PackagesPrimersNetworkDataSource;", "providePackagesPrimersNetworkDataSource", "Lcom/expedia/hotels/search/sortAndFilter/HotelUniversalSortAndFilterVM;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "provideHotelFilterViewModel", "(Lcom/expedia/hotels/search/sortAndFilter/HotelUniversalSortAndFilterVM;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Lcom/expedia/hotels/search/sortAndFilter/sharedui/HotelSortAndFilterSharedUIViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "provideSortAndFilterSharedUIViewModel", "(Lcom/expedia/hotels/search/sortAndFilter/sharedui/HotelSortAndFilterSharedUIViewModel;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;", "vm", "Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelSearchManager", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideFilterSearchSuggestionViewModel", "(Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/hotels/utils/HotelSearchManager;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "provideHotelSortAndFilterManager", "(Lcom/expedia/hotels/utils/HotelSearchManager;)Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lvt3/a;", "Lmd0/ef2;", "customerNotificationOptionalContextSubject", "provideHotelSearchManager", "(Lcom/expedia/bookings/services/NotificationSpinnerService;Lvt3/a;)Lcom/expedia/hotels/utils/HotelSearchManager;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesSharedViewModel", "providePackagesPageIdentityProvider", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "provideHotelsTrackingConstants", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "Lcom/expedia/packages/shared/PackagesPageNameProvider;", "providePackagesPageNameProvider", "()Lcom/expedia/packages/shared/PackagesPageNameProvider;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/packages/logger/telemetry/PackagesTelemetryLogger;", "providePackagesTelemetryLogger", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Lcom/expedia/packages/logger/telemetry/PackagesTelemetryLogger;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "providePSRSelectPackagesRepository$project_travelocityRelease", "(Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;)Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "providePSRSelectPackagesRepository", "providePSRSelectPackagesNetworkDataSource$project_travelocityRelease", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "providePSRSelectPackagesNetworkDataSource", "packagesSharedSessionInfoHandler", "Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "pkgsNearbyAirportSessionInfoHandler", "Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String provideHotelsTrackingConstants$lambda$0(PackagesSharedViewModel packagesSharedViewModel) {
            PackageSearchParams.PackageType packageType = PackagesSearchUtilsKt.toPackageType(packagesSharedViewModel.getPackageType());
            if (packageType != null) {
                return packageType.getPackageIdentifier();
            }
            return null;
        }

        @PackageScopeV2
        @NotNull
        public final IHotelTracking hotelTracking(@NotNull HotelTracking hotelTracking) {
            Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
            return hotelTracking;
        }

        @PackageScopeV2
        @NotNull
        public final PackagesHotelTracking packageHotelTracking(@NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull ExtensionProvider extensionProvider) {
            Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
            Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
            Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
            Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
            return new PackagesHotelTrackingImpl(parentViewProvider, uisPrimeTracking, pageIdentity, extensionProvider);
        }

        @PackageScopeV2
        @NotNull
        public final AnalyticsFactory provideAnalyticsFactory$project_travelocityRelease(@NotNull UISPrimeService uisPrimeService) {
            Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
            return new AnalyticsFactoryImpl(uisPrimeService);
        }

        @PackageScopeV2
        @NotNull
        public final DetailGalleryTracking provideDetailGalleryTracking(@NotNull HotelTracking hotelTracking) {
            Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
            return new HotelDetailGalleryTrackingImpl(hotelTracking);
        }

        @PackageScopeV2
        @NotNull
        public final PackagesErrorDetails provideErrorHandler$project_travelocityRelease() {
            return new PackagesErrorDetailsImpl();
        }

        @PackageScopeV2
        @NotNull
        public final ExtensionProvider provideExtensionProvider(@NotNull PackagesHotelResultsExtensionProviderImpl impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl;
        }

        @PackageScopeV2
        @NotNull
        public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(@NotNull HotelNameSuggestionAdapterViewModel vm4, @NotNull StringSource stringSource, @NotNull HotelSearchManager hotelSearchManager) {
            Intrinsics.checkNotNullParameter(vm4, "vm");
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
            return new HotelSearchSuggestionViewModel(vm4, hotelSearchManager, stringSource);
        }

        @PackageScopeV2
        @NotNull
        public final FilterTracker provideFilterTracking() {
            return new PackagesFilterTracker();
        }

        @PackageScopeV2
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
            return new GrowthShareViewModelImpl(endpointProvider, posInfoProvider.getLocaleIdentifier(), String.valueOf(posInfoProvider.getSiteId()), posInfoProvider.getTwoLetterCountryCode(), growthSharingService, ShareScreenState.PACKAGE_HF_HOTEL_INFO, new GrowthTracking(), stringSource, screenshotUtil, new ShareUtils(), appShareableLink, shareLogHelper, saveOnShareHelper, socialShareSheetActionHelper);
        }

        @PackageScopeV2
        @NotNull
        public final FilterViewModel provideHotelFilterViewModel(@NotNull HotelUniversalSortAndFilterVM impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl;
        }

        @PackageScopeV2
        @NotNull
        public final HotelSearchManager provideHotelSearchManager(@NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C78331a<NotificationOptionalContextInput> customerNotificationOptionalContextSubject) {
            Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
            Intrinsics.checkNotNullParameter(customerNotificationOptionalContextSubject, "customerNotificationOptionalContextSubject");
            return new HotelSearchManager(notificationSpinnerService, customerNotificationOptionalContextSubject);
        }

        @PackageScopeV2
        @NotNull
        public final HotelSortAndFilterManager provideHotelSortAndFilterManager(@NotNull HotelSearchManager hotelSearchManager) {
            Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
            return hotelSearchManager;
        }

        @PackageScopeV2
        @NotNull
        public final HotelsSharedTrackingConstants provideHotelsTrackingConstants(@NotNull final PackagesSharedViewModel impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return new HotelsSharedTrackingConstants(false, new Function0() { // from class: com.expedia.bookings.dagger.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PackageModuleV2.Companion.provideHotelsTrackingConstants$lambda$0(impl);
                }
            });
        }

        @PackageScopeV2
        @NotNull
        /* renamed from: providePSRSelectPackagesNetworkDataSource$project_travelocityRelease */
        public final PSRSelectPackagesNetworkDataSource m40803x74a0fd15(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            return new PSRSelectPackagesNetworkDataSource(client, contextInput);
        }

        @PackageScopeV2
        @NotNull
        public final PSRSelectPackagesRepository providePSRSelectPackagesRepository$project_travelocityRelease(@NotNull PSRSelectPackagesNetworkDataSource networkDataSource) {
            Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
            return new PSRSelectPackagesRepositoryImpl(networkDataSource);
        }

        @PackageScopeV2
        @NotNull
        public final UISPrimeData.PageIdentity providePackageHotelPageIdentity(@NotNull PackagesPageIdentityProvider impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl.getHSRPageIdentity();
        }

        @PackageScopeV2
        @NotNull
        /* renamed from: providePackageSearchResultsTelemetryLogger$project_travelocityRelease */
        public final PSRTelemetryLogger m40804x80e529d1(@NotNull PSRTelemetryLoggerImpl impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl;
        }

        @PackageScopeV2
        @NotNull
        public final ISuggestionV4Services providePackageSuggestionV4Services(@NotNull PackagesSuggestionV4ServicesImpl impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl;
        }

        @PackageScopeV2
        @NotNull
        public final PackagesDetailsDataHandler providePackagesDetailsDataHandler() {
            return new PackagesDetailsDataHandlerImpl();
        }

        @PackageScopeV2
        @NotNull
        public final PackagesNearbyAirportSessionInfoHandler providePackagesNearbyAirportSuggestionSessionInfoHandler() {
            return PackageModuleV2.pkgsNearbyAirportSessionInfoHandler;
        }

        @PackageScopeV2
        @NotNull
        public final PackagesPageIdentityProvider providePackagesPageIdentityProvider(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
            Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
            return new PackagesPageIdentityProviderImpl(packagesSharedViewModel);
        }

        @PackageScopeV2
        @NotNull
        public final PackagesPageNameProvider providePackagesPageNameProvider() {
            return new PackagesPageNameProviderImpl();
        }

        @PackageScopeV2
        @NotNull
        /* renamed from: providePackagesPrimersNetworkDataSource$project_travelocityRelease */
        public final PackagesPrimersNetworkDataSource m40805xac0bc0f0(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInput) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
            Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
            AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
            Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
            return new PackagesPrimersNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, contextInput.getContextInput());
        }

        @PackageScopeV2
        @NotNull
        public final PackagesPrimersRepository providePackagesSelectProductsPrimersRepository(@NotNull PackagesPrimersNetworkDataSource networkDataSource) {
            Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
            return new PackagesPrimersRepositoryImpl(networkDataSource);
        }

        @PackageScopeV2
        @NotNull
        public final PackagesSharedSessionInfoHandler providePackagesSharedSessionInfoHandler() {
            return PackageModuleV2.packagesSharedSessionInfoHandler;
        }

        @PackageScopeV2
        @NotNull
        public final PackagesTelemetryLogger providePackagesTelemetryLogger(@NotNull SystemEventLogger systemEventLogger) {
            Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
            return new PackagesTelemetryLoggerImpl(systemEventLogger);
        }

        @PackageScopeV2
        @NotNull
        public final PackagesSearchTracking providePackagesTracking() {
            return new PackagesTracking();
        }

        @PackageScopeV2
        @NotNull
        public final PackageTrackingInterface providePackagesTrackingInterface() {
            return new PackagesTracking();
        }

        @PackageScopeV2
        @NotNull
        public final PhoneCallUtil providePhoneCallUtil(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            return new PhoneCallUtilImpl(packageManager);
        }

        @PackageScopeV2
        @NotNull
        public final PackagesSelectProductsRepository providePkgSelectProductsRepository$project_travelocityRelease(@NotNull PackagesSelectProductsNetworkDataSource networkDataSource) {
            Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
            return new PackagesSelectProductsRepositoryImpl(networkDataSource);
        }

        @PackageScopeV2
        @NotNull
        public final PackagesSessionInitiateRepository providePkgSessionInitiateRepository$project_travelocityRelease(@NotNull PackagesSessionInitiateNetworkDataSource networkDataSource, @NotNull CalendarRules hotelCalendarRules, @NotNull ISuggestionV4Services suggestionsService, @NotNull PSRTelemetryLogger psrTelemetryLogger, @NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
            Intrinsics.checkNotNullParameter(hotelCalendarRules, "hotelCalendarRules");
            Intrinsics.checkNotNullParameter(suggestionsService, "suggestionsService");
            Intrinsics.checkNotNullParameter(psrTelemetryLogger, "psrTelemetryLogger");
            Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
            return new PackagesSessionInitiateRepositoryImpl(networkDataSource, hotelCalendarRules, suggestionsService, psrTelemetryLogger, tnLEvaluator);
        }

        @PackageScopeV2
        @NotNull
        /* renamed from: provideSelectProductsNetworkDataSource$project_travelocityRelease */
        public final PackagesSelectProductsNetworkDataSource m40806x4490237f(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInput) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
            Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
            AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
            Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
            return new PackagesSelectProductsNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, contextInput);
        }

        @PackageScopeV2
        @NotNull
        /* renamed from: provideSessionInitiateNetworkDataSource$project_travelocityRelease */
        public final PackagesSessionInitiateNetworkDataSource m40807xa92bceec(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInput) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
            Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
            AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
            Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
            return new PackagesSessionInitiateNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, contextInput.getContextInput());
        }

        @PackageScopeV2
        @NotNull
        public final SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel(@NotNull HotelSortAndFilterSharedUIViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            return viewModel;
        }

        @PackageScopeV2
        @NotNull
        public final TrackingProviders provideTrackingBuilder$project_travelocityRelease(@NotNull AnalyticsFactory analyticsFactory) {
            Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
            return TrackingBuilder.INSTANCE.getInstance(analyticsFactory);
        }

        @PackageScopeV2
        @NotNull
        /* renamed from: provideUDPMishopUIChangeSelectedProductNetworkDataSource$project_travelocityRelease */
        public final MishopUIChangeSelectedProductNetworkDataSource m40808xb80cd9fc(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            return new MishopUIChangeSelectedProductNetworkDataSource(client, contextInput);
        }

        @PackageScopeV2
        @NotNull
        public final MishopUIChangeSelectedProductRepository provideUDPMishopUIChangeSelectedProductRepository(@NotNull MishopUIChangeSelectedProductNetworkDataSource networkDataSource) {
            Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
            return new MishopUIChangeSelectedProductRepositoryImpl(networkDataSource);
        }

        @PackageScopeV2
        @NotNull
        public final WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(@NotNull WebViewConfirmationUtils impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl;
        }

        private Companion() {
        }
    }

    @PackageScopeV2
    @ViewModelKey(PackagesSharedViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindsPackagesSharedViewModel(@NotNull PackagesSharedViewModelImpl viewModel);

    @PackageScopeV2
    @NotNull
    public abstract PackagesSharedViewModel bindsPackagesSharedViewModelImp(@NotNull PackagesSharedViewModelImpl packagesSharedViewModelImpl);
}
