package com.expedia.packages.search;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import com.expedia.flights.network.search.FlightSearchRepository;
import com.expedia.flights.network.search.builder.FlightsSearchParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilderType;
import com.expedia.flights.results.LegNumberKt;
import com.expedia.flights.results.Pagination;
import com.expedia.flights.results.PaginationConfig;
import com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import com.expedia.flights.search.FlightSearchParamsGraphQLParser;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.NearbyAirportSuggestionAction;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.sortAndFilter.LegSearchParams;
import com.expedia.legacy.data.FlightResultsMapper;
import com.expedia.packages.flights.shared.PackagesNearbyAirportSessionInfoHandler;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import com.expedia.packages.network.initiate.PackagesSessionInitiateRepository;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsRepository;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.search.data.NearbyAirportCacheHandler;
import com.expedia.packages.shared.PackagesPageNameProvider;
import com.expedia.packages.shared.PackagesSharedSessionInfoHandler;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.utils.NetworkResult;
import com.expedia.util.Optional;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.C19427e;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.CarNaturalKeyInput;
import md0.FlightNaturalKeyInput;
import md0.MultiItemContextInput;
import md0.NotificationOptionalContextInput;
import md0.PropertyNaturalKeyInput;
import md0.ShoppingContextInput;
import md0.ak2;
import md0.rd2;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;
import p699wb.AndroidPackageSearchSelectPackagesMutation;
import p749xq.PackagesNearbyAirportsQuery;
import p813zj.ShoppingContext;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84107p0;
import zs3.InterfaceC88517g;

/* compiled from: PackagesSearchHandler.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\bU\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bû\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010)\u001a\u00020\f\u0012\b\b\u0001\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\b\b\u0001\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u001b\u0010B\u001a\u00020A2\n\u0010@\u001a\u00060>j\u0002`?H\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010E\u001a\u00020D2\n\u0010@\u001a\u00060>j\u0002`?H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020G2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ\u001d\u0010L\u001a\u0004\u0018\u00010K2\n\u0010@\u001a\u00060>j\u0002`?H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ=\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0X0W2\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010S\u001a\u00020Q2\b\u0010T\u001a\u0004\u0018\u00010Q2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bZ\u0010[J,\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0^0]2\u0006\u0010S\u001a\u00020Q2\u0006\u0010\\\u001a\u00020QH\u0086@¢\u0006\u0004\b`\u0010aJd\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020k0^0]2\u0006\u0010S\u001a\u00020Q2\u0006\u0010T\u001a\u00020Q2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010b2\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010b2\u000e\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010b2\u0006\u0010j\u001a\u00020iH\u0086@¢\u0006\u0004\bl\u0010mJ\u001f\u0010o\u001a\u00020N2\u0006\u0010H\u001a\u00020G2\b\b\u0002\u0010n\u001a\u00020D¢\u0006\u0004\bo\u0010pJ\u001d\u0010q\u001a\u0004\u0018\u00010Q2\n\u0010@\u001a\u00060>j\u0002`?H\u0016¢\u0006\u0004\bq\u0010rJ\u001f\u0010u\u001a\u00020N2\u0006\u0010S\u001a\u00020Q2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u0011\u0010w\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bw\u0010xJ!\u0010}\u001a\u00020N2\u0006\u0010z\u001a\u00020y2\b\u0010|\u001a\u0004\u0018\u00010{H\u0016¢\u0006\u0004\b}\u0010~J\u001b\u0010\u007f\u001a\u00020D2\n\u0010@\u001a\u00060>j\u0002`?H\u0016¢\u0006\u0004\b\u007f\u0010FJ\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010Q¢\u0006\u0005\b\u0080\u0001\u0010xJ\u0012\u0010\u0081\u0001\u001a\u00020DH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0003\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001d\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0005\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001d\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0007\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001d\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\t\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001d\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u000b\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001d\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\r\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u000f\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001d\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0011\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001d\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0013\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001d\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0015\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001d\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0017\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001d\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0019\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001d\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u001b\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010ª\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010«\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010¬\u0001R#\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b$\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010°\u0001R\u001a\u0010(\u001a\u00020'8\u0006¢\u0006\u000f\n\u0005\b(\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001R\u001d\u0010)\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b)\u0010\u0092\u0001\u001a\u0006\b´\u0001\u0010\u0094\u0001R\u001d\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b+\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R\u001d\u0010-\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b-\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001d\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b/\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R\u001d\u00101\u001a\u0002008\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b1\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u00103\u001a\u0002028\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b3\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u001d\u00105\u001a\u0002048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b5\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010Ç\u0001R\u001d\u00109\u001a\u0002088\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b9\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001d\u0010;\u001a\u00020:8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b;\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R \u0010Ð\u0001\u001a\u00020D8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010\u0082\u0001R?\u0010Õ\u0001\u001a\"\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060>j\u0002`?\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ô\u00010Ó\u00010Ò\u00010Ñ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001Rd\u0010Ü\u0001\u001aG\u0012C\u0012A\u0012\u0004\u0012\u00020>\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ú\u00010Ù\u00010X Û\u0001*\u001f\u0012\u0004\u0012\u00020>\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ú\u00010Ù\u00010X\u0018\u00010Ò\u00010Ò\u00010\"8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÜ\u0001\u0010\u00ad\u0001\u001a\u0006\bÝ\u0001\u0010¯\u0001RG\u0010á\u0001\u001a*\u0012%\u0012#\u0012\u001e\u0012\u001c\u0012\b\u0012\u00060>j\u0002`?\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010à\u00010X0Ò\u00010ß\u00010Þ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001RA\u0010ç\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0007\u0012\u0005\u0018\u00010æ\u0001 Û\u0001*\r\u0012\u0007\u0012\u0005\u0018\u00010æ\u0001\u0018\u00010X0X0å\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001R/\u0010ë\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010D0D0å\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bë\u0001\u0010è\u0001\u001a\u0006\bì\u0001\u0010ê\u0001R*\u0010î\u0001\u001a\r\u0012\b\u0012\u00060>j\u0002`?0í\u00018\u0014X\u0094\u0004¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001RH\u0010ò\u0001\u001a+\u0012'\u0012%\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D Û\u0001*\u0011\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D\u0018\u00010Ò\u00010Ò\u00010\"8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bò\u0001\u0010\u00ad\u0001\u001a\u0006\bó\u0001\u0010¯\u0001R,\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R+\u0010ü\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010ô\u0001\u0018\u00010û\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001f\u0010\u0080\u0002\u001a\u00020D8\u0016X\u0096D¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0082\u0001R,\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0006\b\u0088\u0002\u0010\u0089\u0002R2\u0010\u008b\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010b8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002\"\u0006\b\u008f\u0002\u0010\u0090\u0002R/\u0010\u0091\u0002\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010D0D0å\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0091\u0002\u0010è\u0001\u001a\u0006\b\u0092\u0002\u0010ê\u0001R/\u0010\u0093\u0002\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010Q0Q0å\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0093\u0002\u0010è\u0001\u001a\u0006\b\u0094\u0002\u0010ê\u0001R1\u0010\u0097\u0002\u001a\u0014\u0012\b\u0012\u00060>j\u0002`?\u0012\u0005\u0012\u00030\u0096\u00020\u0095\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0097\u0002\u0010\u0098\u0002\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R9\u0010\u009b\u0002\u001a\u001f\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020Y Û\u0001*\u000b\u0012\u0004\u0012\u00020Y\u0018\u00010ß\u00010ß\u00010\"8\u0006¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010\u00ad\u0001\u001a\u0006\b\u009c\u0002\u0010¯\u0001R'\u0010H\u001a\u00020G8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\bH\u0010\u009d\u0002\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002\"\u0006\b \u0002\u0010¡\u0002R)\u0010¢\u0002\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010\u0081\u0002\u001a\u0006\b¢\u0002\u0010\u0082\u0001\"\u0006\b£\u0002\u0010¤\u0002R)\u0010¥\u0002\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0002\u0010\u0081\u0002\u001a\u0006\b¥\u0002\u0010\u0082\u0001\"\u0006\b¦\u0002\u0010¤\u0002R(\u0010T\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bT\u0010§\u0002\u001a\u0005\b¨\u0002\u0010x\"\u0006\b©\u0002\u0010ª\u0002R)\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bV\u0010«\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010¯\u0002R,\u0010±\u0002\u001a\u0005\u0018\u00010°\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0002\u0010²\u0002\u001a\u0006\b³\u0002\u0010´\u0002\"\u0006\bµ\u0002\u0010¶\u0002R*\u0010·\u0002\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b·\u0002\u0010§\u0002\u001a\u0005\b¸\u0002\u0010x\"\u0006\b¹\u0002\u0010ª\u0002R\u001d\u0010»\u0002\u001a\u00030º\u00028\u0006¢\u0006\u0010\n\u0006\b»\u0002\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002¨\u0006¿\u0002"}, m122960d2 = {"Lcom/expedia/packages/search/PackagesSearchHandler;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/network/search/FlightSearchRepository;", "searchRepository", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "flightsCustomerNotificationsRepository", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "journeySearchCriteriaConverter", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProviderOld", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/packages/shared/PackagesPageNameProvider;", "pageNameProvider", "Lcom/expedia/flights/sortAndFilter/LegSearchParams;", "legSearchParams", "Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "flightTrackPricesServiceManager", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "trackPricesUtil", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "flightSearchParamsGraphQLParser", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "pkgSelectProductsRepository", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "pkgChangeSelectedProduct", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;", "pkgSessionInitiateRepository", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "pkgSharedSessionInfoHandler", "Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "pkgNearbyAirportSessionInfoHandler", "bexApiContextInputProvider", "Lws3/y;", "singleScheduler", "Lxv3/k0;", "dispatcher", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/NonFatalLogger;", "loggingProvider", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "psrSelectPackagesRepository", "Lcom/expedia/legacy/data/FlightResultsMapper;", "flightResultsMapper", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "searchQueryParamsBuilder", "<init>", "(Lcom/expedia/flights/network/search/FlightSearchRepository;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;Lcom/expedia/bookings/services/graphql/IContextInputProvider;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/packages/shared/PackagesPageNameProvider;Lcom/expedia/flights/sortAndFilter/LegSearchParams;Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;Lvt3/a;Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lws3/y;Lxv3/k0;Lcom/google/gson/e;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;Lcom/expedia/legacy/data/FlightResultsMapper;Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/packages/shared/PkgScreen;", "legNumberToPkgScreen", "(I)Lcom/expedia/packages/shared/PkgScreen;", "", "isMultiItemPriceTokenAvailable", "(I)Z", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "checkMultiCityFallback", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lmd0/db3;", "getShoppingContextInput", "(I)Lmd0/db3;", "", "dispose", "()V", "", "dealMarker", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectedProducts", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "selectProducts", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)Lws3/q;", "packageOfferID", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/e$c;", "selectPackages", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lmd0/t13;", "properties", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/py0;", "flights", "Lmd0/rd2;", "changeAction", "Lwb/c$c;", "changeSelectedProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/rd2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldSkipRouting", "initiateSession", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Z)V", "getSessionId", "(I)Ljava/lang/String;", "Lmd0/ak2;", "packageType", "setNearByAirportSessionId", "(Ljava/lang/String;Lmd0/ak2;)V", "getNearByAirportSessionId", "()Ljava/lang/String;", "Lcom/expedia/flights/search/NearbyAirportSuggestionAction;", "action", "", "data", "handleNearbyAirportSuggestionsAction", "(Lcom/expedia/flights/search/NearbyAirportSuggestionAction;Ljava/lang/Object;)V", "shouldMakeStepIndicatorCall", "getNearbyAirportSharedSessionId", "isPackagesPath", "()Z", "Lcom/expedia/flights/network/search/FlightSearchRepository;", "getSearchRepository", "()Lcom/expedia/flights/network/search/FlightSearchRepository;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "getStepIndicatorRepository", "()Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "getFlightsCustomerNotificationsRepository", "()Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "getJourneySearchCriteriaConverter", "()Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "getContextInputProviderOld", "()Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/packages/shared/PackagesPageNameProvider;", "getPageNameProvider", "()Lcom/expedia/packages/shared/PackagesPageNameProvider;", "Lcom/expedia/flights/sortAndFilter/LegSearchParams;", "getLegSearchParams", "()Lcom/expedia/flights/sortAndFilter/LegSearchParams;", "Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "getFlightTrackPricesServiceManager", "()Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "getTrackPricesUtil", "()Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "getFlightSearchParamsGraphQLParser", "()Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;", "Lvt3/a;", "getNotificationOptionalContextSubject", "()Lvt3/a;", "Lcom/expedia/packages/shared/PackagesSharedSessionInfoHandler;", "Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "getPkgNearbyAirportSessionInfoHandler", "()Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "getBexApiContextInputProvider", "Lws3/y;", "getSingleScheduler", "()Lws3/y;", "Lxv3/k0;", "getDispatcher", "()Lxv3/k0;", "Lcom/google/gson/e;", "getGson", "()Lcom/google/gson/e;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/services/NonFatalLogger;", "getLoggingProvider", "()Lcom/expedia/bookings/services/NonFatalLogger;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "Lcom/expedia/legacy/data/FlightResultsMapper;", "getFlightResultsMapper", "()Lcom/expedia/legacy/data/FlightResultsMapper;", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "getSearchQueryParamsBuilder", "()Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "isUdpBackButtonEnabled$delegate", "Lkotlin/Lazy;", "isUdpBackButtonEnabled", "Lvt3/e;", "Lkotlin/Pair;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/flights/search/params/FlightSearchResponse;", "searchResponseSubject", "Lvt3/e;", "getSearchResponseSubject", "()Lvt3/e;", "Lma/e;", "Le30/a$e;", "kotlin.jvm.PlatformType", "stepIndicatorResponseSubject", "getStepIndicatorResponseSubject", "Law3/e0;", "Lcom/expedia/util/Optional;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotificationsResponseSubject", "Law3/e0;", "getCustomerNotificationsResponseSubject", "()Law3/e0;", "Lvt3/b;", "Lxq/a$c;", "packagesNearbyAirportsQueryResponseSubject", "Lvt3/b;", "getPackagesNearbyAirportsQueryResponseSubject", "()Lvt3/b;", "searchSuccessful", "getSearchSuccessful", "Ljava/util/concurrent/ConcurrentSkipListSet;", "searchCompletedPerLeg", "Ljava/util/concurrent/ConcurrentSkipListSet;", "getSearchCompletedPerLeg", "()Ljava/util/concurrent/ConcurrentSkipListSet;", "trackPriceStatusSubject", "getTrackPriceStatusSubject", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "setSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "Law3/s0;", "searchParamsStateFlow", "Law3/s0;", "getSearchParamsStateFlow", "()Law3/s0;", "canShowPriceAlertsWidget", "Z", "getCanShowPriceAlertsWidget", "Lcom/expedia/flights/results/Pagination;", "detailConfig", "Lcom/expedia/flights/results/Pagination;", "getDetailConfig", "()Lcom/expedia/flights/results/Pagination;", "setDetailConfig", "(Lcom/expedia/flights/results/Pagination;)V", "Lcom/expedia/flights/results/PaginationConfig;", "paginationConfigs", "Ljava/util/List;", "getPaginationConfigs", "()Ljava/util/List;", "setPaginationConfigs", "(Ljava/util/List;)V", "priceAlertsStatusSubject", "getPriceAlertsStatusSubject", "priceAlertsToastString", "getPriceAlertsToastString", "", "Lxs3/b;", "loadedCallCompositeDisposable", "Ljava/util/Map;", "getLoadedCallCompositeDisposable", "()Ljava/util/Map;", "sessionIdResponseSubject", "getSessionIdResponseSubject", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "getPackageSearchParams", "()Lcom/expedia/bookings/data/packages/PackageSearchParams;", "setPackageSearchParams", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", "isUDPScreenShown", "setUDPScreenShown", "(Z)V", "isPrebundleDetailsPageShown", "setPrebundleDetailsPageShown", "Ljava/lang/String;", "getPriceToken", "setPriceToken", "(Ljava/lang/String;)V", "Lcom/expedia/packages/shared/data/SelectedProducts;", "getSelectedProducts", "()Lcom/expedia/packages/shared/data/SelectedProducts;", "setSelectedProducts", "(Lcom/expedia/packages/shared/data/SelectedProducts;)V", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "cachedNearbyAirportSessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getCachedNearbyAirportSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setCachedNearbyAirportSessionInfo", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "cachedSessionId", "getCachedSessionId", "setCachedSessionId", "Lcom/expedia/packages/search/data/NearbyAirportCacheHandler;", "previousNearbyAirportDataHandler", "Lcom/expedia/packages/search/data/NearbyAirportCacheHandler;", "getPreviousNearbyAirportDataHandler", "()Lcom/expedia/packages/search/data/NearbyAirportCacheHandler;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchHandler extends FlightsSearchHandler {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;
    private MultiItemSessionInfo cachedNearbyAirportSessionInfo;
    private String cachedSessionId;
    private final boolean canShowPriceAlertsWidget;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final IContextInputProvider contextInputProviderOld;

    @NotNull
    private final InterfaceC5597e0<Optional<Pair<Integer, EGResult<CustomerNotificationsData>>>> customerNotificationsResponseSubject;
    private Pagination detailConfig;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final FlightResultsMapper flightResultsMapper;

    @NotNull
    private final FlightSearchParamsGraphQLParser flightSearchParamsGraphQLParser;

    @NotNull
    private final FlightTrackPricesServiceManager flightTrackPricesServiceManager;

    @NotNull
    private final FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository;

    @NotNull
    private final C19427e gson;
    private boolean isPrebundleDetailsPageShown;
    private boolean isUDPScreenShown;

    /* renamed from: isUdpBackButtonEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isUdpBackButtonEnabled;

    @NotNull
    private final JourneySearchCriteriaConverter journeySearchCriteriaConverter;

    @NotNull
    private final LegSearchParams legSearchParams;

    @NotNull
    private final Map<Integer, C83961b> loadedCallCompositeDisposable;

    @NotNull
    private final NonFatalLogger loggingProvider;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject;
    public PackageSearchParams packageSearchParams;

    @NotNull
    private final C78332b<EGResult<PackagesNearbyAirportsQuery.Data>> packagesNearbyAirportsQueryResponseSubject;

    @NotNull
    private final PackagesPageNameProvider pageNameProvider;
    private List<PaginationConfig> paginationConfigs;

    @NotNull
    private final MishopUIChangeSelectedProductRepository pkgChangeSelectedProduct;

    @NotNull
    private final PackagesNearbyAirportSessionInfoHandler pkgNearbyAirportSessionInfoHandler;

    @NotNull
    private final PackagesSelectProductsRepository pkgSelectProductsRepository;

    @NotNull
    private final PackagesSessionInitiateRepository pkgSessionInitiateRepository;

    @NotNull
    private final PackagesSharedSessionInfoHandler pkgSharedSessionInfoHandler;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final NearbyAirportCacheHandler previousNearbyAirportDataHandler;

    @NotNull
    private final C78332b<Boolean> priceAlertsStatusSubject;

    @NotNull
    private final C78332b<String> priceAlertsToastString;
    private String priceToken;

    @NotNull
    private final PSRSelectPackagesRepository psrSelectPackagesRepository;

    @NotNull
    private final ConcurrentSkipListSet<Integer> searchCompletedPerLeg;
    private FlightSearchParams searchParams;
    private final InterfaceC5625s0<FlightSearchParams> searchParamsStateFlow;

    @NotNull
    private final SearchQueryParamsBuilder searchQueryParamsBuilder;

    @NotNull
    private final FlightSearchRepository searchRepository;

    @NotNull
    private final AbstractC78335e<Pair<Integer, Result<FlightSearchResponse>>> searchResponseSubject;

    @NotNull
    private final C78332b<Boolean> searchSuccessful;
    private SelectedProducts selectedProducts;

    @NotNull
    private final C78331a<Optional<MultiItemSessionData>> sessionIdResponseSubject;

    @NotNull
    private final AbstractC80857y singleScheduler;

    @NotNull
    private final StepIndicatorRepository stepIndicatorRepository;

    @NotNull
    private final C78331a<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> stepIndicatorResponseSubject;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final C78331a<Pair<Boolean, Boolean>> trackPriceStatusSubject;

    @NotNull
    private final TrackPricesUtil trackPricesUtil;

    @NotNull
    private final UserState userState;

    /* compiled from: PackagesSearchHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NearbyAirportSuggestionAction.values().length];
            try {
                iArr[NearbyAirportSuggestionAction.UPDATE_PARAMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NearbyAirportSuggestionAction.RESET_PARAMS_TO_DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NearbyAirportSuggestionAction.RESET_PARAMS_TO_PREVIOUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NearbyAirportSuggestionAction.CACHE_PARAMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PackagesSearchHandler(@NotNull FlightSearchRepository searchRepository, @NotNull StepIndicatorRepository stepIndicatorRepository, @NotNull FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository, @NotNull JourneySearchCriteriaConverter journeySearchCriteriaConverter, @NotNull IContextInputProvider contextInputProviderOld, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull PackagesPageNameProvider pageNameProvider, @NotNull LegSearchParams legSearchParams, @NotNull FlightTrackPricesServiceManager flightTrackPricesServiceManager, @NotNull TrackPricesUtil trackPricesUtil, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator, @NotNull FlightSearchParamsGraphQLParser flightSearchParamsGraphQLParser, @NotNull PackagesSelectProductsRepository pkgSelectProductsRepository, @NotNull MishopUIChangeSelectedProductRepository pkgChangeSelectedProduct, @NotNull PackagesSessionInitiateRepository pkgSessionInitiateRepository, @NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject, @NotNull PackagesSharedSessionInfoHandler pkgSharedSessionInfoHandler, @NotNull PackagesNearbyAirportSessionInfoHandler pkgNearbyAirportSessionInfoHandler, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @RxScheduler(RxSchedulers.SINGLE) @NotNull AbstractC80857y singleScheduler, @NotNull AbstractC84087k0 dispatcher, @NotNull C19427e gson, @NotNull IPOSInfoProvider posInfoProvider, @NotNull NonFatalLogger loggingProvider, @NotNull UserState userState, @NotNull PSRSelectPackagesRepository psrSelectPackagesRepository, @NotNull FlightResultsMapper flightResultsMapper, @FlightsSearchParamsBuilder(searchQueryParamsBuilder = SearchQueryParamsBuilderType.FlightsSearch) @NotNull SearchQueryParamsBuilder searchQueryParamsBuilder) {
        Intrinsics.checkNotNullParameter(searchRepository, "searchRepository");
        Intrinsics.checkNotNullParameter(stepIndicatorRepository, "stepIndicatorRepository");
        Intrinsics.checkNotNullParameter(flightsCustomerNotificationsRepository, "flightsCustomerNotificationsRepository");
        Intrinsics.checkNotNullParameter(journeySearchCriteriaConverter, "journeySearchCriteriaConverter");
        Intrinsics.checkNotNullParameter(contextInputProviderOld, "contextInputProviderOld");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(pageNameProvider, "pageNameProvider");
        Intrinsics.checkNotNullParameter(legSearchParams, "legSearchParams");
        Intrinsics.checkNotNullParameter(flightTrackPricesServiceManager, "flightTrackPricesServiceManager");
        Intrinsics.checkNotNullParameter(trackPricesUtil, "trackPricesUtil");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(flightSearchParamsGraphQLParser, "flightSearchParamsGraphQLParser");
        Intrinsics.checkNotNullParameter(pkgSelectProductsRepository, "pkgSelectProductsRepository");
        Intrinsics.checkNotNullParameter(pkgChangeSelectedProduct, "pkgChangeSelectedProduct");
        Intrinsics.checkNotNullParameter(pkgSessionInitiateRepository, "pkgSessionInitiateRepository");
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(pkgSharedSessionInfoHandler, "pkgSharedSessionInfoHandler");
        Intrinsics.checkNotNullParameter(pkgNearbyAirportSessionInfoHandler, "pkgNearbyAirportSessionInfoHandler");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(singleScheduler, "singleScheduler");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(psrSelectPackagesRepository, "psrSelectPackagesRepository");
        Intrinsics.checkNotNullParameter(flightResultsMapper, "flightResultsMapper");
        Intrinsics.checkNotNullParameter(searchQueryParamsBuilder, "searchQueryParamsBuilder");
        this.searchRepository = searchRepository;
        this.stepIndicatorRepository = stepIndicatorRepository;
        this.flightsCustomerNotificationsRepository = flightsCustomerNotificationsRepository;
        this.journeySearchCriteriaConverter = journeySearchCriteriaConverter;
        this.contextInputProviderOld = contextInputProviderOld;
        this.contextInputProvider = contextInputProvider;
        this.pageNameProvider = pageNameProvider;
        this.legSearchParams = legSearchParams;
        this.flightTrackPricesServiceManager = flightTrackPricesServiceManager;
        this.trackPricesUtil = trackPricesUtil;
        this.abTestEvaluator = abTestEvaluator;
        this.tnLEvaluator = tnLEvaluator;
        this.flightSearchParamsGraphQLParser = flightSearchParamsGraphQLParser;
        this.pkgSelectProductsRepository = pkgSelectProductsRepository;
        this.pkgChangeSelectedProduct = pkgChangeSelectedProduct;
        this.pkgSessionInitiateRepository = pkgSessionInitiateRepository;
        this.notificationOptionalContextSubject = notificationOptionalContextSubject;
        this.pkgSharedSessionInfoHandler = pkgSharedSessionInfoHandler;
        this.pkgNearbyAirportSessionInfoHandler = pkgNearbyAirportSessionInfoHandler;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.singleScheduler = singleScheduler;
        this.dispatcher = dispatcher;
        this.gson = gson;
        this.posInfoProvider = posInfoProvider;
        this.loggingProvider = loggingProvider;
        this.userState = userState;
        this.psrSelectPackagesRepository = psrSelectPackagesRepository;
        this.flightResultsMapper = flightResultsMapper;
        this.searchQueryParamsBuilder = searchQueryParamsBuilder;
        this.isUdpBackButtonEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.search.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesSearchHandler.isUdpBackButtonEnabled_delegate$lambda$0(this.f53872d));
            }
        });
        C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.searchResponseSubject = c78331aM246046c;
        C78331a<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.stepIndicatorResponseSubject = c78331aM246046c2;
        this.customerNotificationsResponseSubject = C5629u0.m25784a(new Optional(null));
        C78332b<EGResult<PackagesNearbyAirportsQuery.Data>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.packagesNearbyAirportsQueryResponseSubject = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.searchSuccessful = c78332bM246056c2;
        this.searchCompletedPerLeg = new ConcurrentSkipListSet<>();
        C78331a<Pair<Boolean, Boolean>> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.trackPriceStatusSubject = c78331aM246046c3;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.priceAlertsStatusSubject = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.priceAlertsToastString = c78332bM246056c4;
        this.loadedCallCompositeDisposable = new LinkedHashMap();
        C78331a<Optional<MultiItemSessionData>> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.sessionIdResponseSubject = c78331aM246046c4;
        this.previousNearbyAirportDataHandler = new NearbyAirportCacheHandler();
        InterfaceC83962c interfaceC83962cSubscribe = getSearchResponseSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.PackagesSearchHandler.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, ? extends Result<FlightSearchResponse>> pair) {
                AndroidFlightsResultsFlightsSearchQuery.ShoppingContext shoppingContext;
                ShoppingContext shoppingContext2;
                ShoppingContext.MultiItem multiItem;
                Intrinsics.checkNotNullParameter(pair, "<destruct>");
                int iIntValue = pair.m122967a().intValue();
                Result<FlightSearchResponse> resultM122968b = pair.m122968b();
                if (!(resultM122968b instanceof Result.Success)) {
                    PackagesSearchHandler.this.getLegSearchParams().setSortAndFilterResult(iIntValue, null);
                    return;
                }
                FlightsSearch data = ((FlightSearchResponse) ((Result.Success) resultM122968b).getData()).getData();
                if (data == null || (shoppingContext = data.getShoppingContext()) == null || (shoppingContext2 = shoppingContext.getShoppingContext()) == null || (multiItem = shoppingContext2.getMultiItem()) == null) {
                    return;
                }
                PackagesSearchHandler packagesSearchHandler = PackagesSearchHandler.this;
                packagesSearchHandler.setCachedSessionId(multiItem.getId());
                PackagesSharedSessionInfoHandler.setSessionInfoForCurrentAndNextScreen$default(packagesSearchHandler.pkgSharedSessionInfoHandler, new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue()), packagesSearchHandler.legNumberToPkgScreen(iIntValue), false, 4, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    private final PackageSearchParams checkMultiCityFallback(PackageSearchParams packageSearchParams) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4 destination = packageSearchParams.getDestination();
        SuggestionV4.Airport airport = (destination == null || (hierarchyInfo = destination.hierarchyInfo) == null) ? null : hierarchyInfo.airport;
        if ((destination != null ? destination.type : null) != null) {
            String type = destination.type;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            String lowerCase = type.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, PlaceTypes.AIRPORT) && airport != null) {
                destination.gaiaId = airport.multicity;
            }
        }
        return packageSearchParams;
    }

    public static /* synthetic */ void initiateSession$default(PackagesSearchHandler packagesSearchHandler, PackageSearchParams packageSearchParams, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        packagesSearchHandler.initiateSession(packageSearchParams, z14);
    }

    private final boolean isMultiItemPriceTokenAvailable(int legNumber) {
        return getMultiItemPriceToken(legNumber) != null || this.isUDPScreenShown || this.isPrebundleDetailsPageShown;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isUdpBackButtonEnabled_delegate$lambda$0(PackagesSearchHandler packagesSearchHandler) {
        return packagesSearchHandler.getTnLEvaluator().isVariantOne(TnLMVTValue.PACKAGES_UDP_BACK_BUTTON, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PkgScreen legNumberToPkgScreen(int legNumber) {
        return legNumber == 0 ? PkgScreen.FSR1 : PkgScreen.FSR2;
    }

    public final Object changeSelectedProduct(@NotNull String str, @NotNull String str2, List<PropertyNaturalKeyInput> list, List<CarNaturalKeyInput> list2, List<FlightNaturalKeyInput> list3, @NotNull rd2 rd2Var, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIChangeSelectedProductMutation.Data>>> continuation) {
        return this.pkgChangeSelectedProduct.changeSelectedProduct(str, str2, list, list2, list3, rd2Var, continuation);
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public void dispose() {
        Iterator<T> it = getLoadedCallCompositeDisposable().values().iterator();
        while (it.hasNext()) {
            ((C83961b) it.next()).dispose();
        }
        getCompositeDisposable().dispose();
        C84107p0.m264717d(getCoroutineScope(), null, 1, null);
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public BexApiContextInputProvider getBexApiContextInputProvider() {
        return this.bexApiContextInputProvider;
    }

    public final MultiItemSessionInfo getCachedNearbyAirportSessionInfo() {
        return this.cachedNearbyAirportSessionInfo;
    }

    public final String getCachedSessionId() {
        return this.cachedSessionId;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public boolean getCanShowPriceAlertsWidget() {
        return this.canShowPriceAlertsWidget;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public BexApiContextInputProvider getContextInputProvider() {
        return this.contextInputProvider;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public IContextInputProvider getContextInputProviderOld() {
        return this.contextInputProviderOld;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public InterfaceC5597e0<Optional<Pair<Integer, EGResult<CustomerNotificationsData>>>> getCustomerNotificationsResponseSubject() {
        return this.customerNotificationsResponseSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public Pagination getDetailConfig() {
        return this.detailConfig;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public AbstractC84087k0 getDispatcher() {
        return this.dispatcher;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public FlightResultsMapper getFlightResultsMapper() {
        return this.flightResultsMapper;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public FlightSearchParamsGraphQLParser getFlightSearchParamsGraphQLParser() {
        return this.flightSearchParamsGraphQLParser;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public FlightTrackPricesServiceManager getFlightTrackPricesServiceManager() {
        return this.flightTrackPricesServiceManager;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public FlightsCustomerNotificationsRepository getFlightsCustomerNotificationsRepository() {
        return this.flightsCustomerNotificationsRepository;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C19427e getGson() {
        return this.gson;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public JourneySearchCriteriaConverter getJourneySearchCriteriaConverter() {
        return this.journeySearchCriteriaConverter;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public LegSearchParams getLegSearchParams() {
        return this.legSearchParams;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public Map<Integer, C83961b> getLoadedCallCompositeDisposable() {
        return this.loadedCallCompositeDisposable;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public NonFatalLogger getLoggingProvider() {
        return this.loggingProvider;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public String getNearByAirportSessionId() {
        String sessionId;
        MultiItemSessionInfo multiItemSessionInfo = this.cachedNearbyAirportSessionInfo;
        if (multiItemSessionInfo != null && (sessionId = multiItemSessionInfo.getSessionId()) != null) {
            return sessionId;
        }
        MultiItemSessionInfo nearbyAirportSessionInfo = this.pkgNearbyAirportSessionInfoHandler.getNearbyAirportSessionInfo();
        return nearbyAirportSessionInfo != null ? nearbyAirportSessionInfo.getSessionId() : getNearbyAirportSharedSessionId();
    }

    public final String getNearbyAirportSharedSessionId() {
        MultiItemSessionInfo sessionInfo = this.pkgSharedSessionInfoHandler.getSessionInfo(legNumberToPkgScreen(0));
        if (sessionInfo != null) {
            return sessionInfo.getSessionId();
        }
        return null;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78331a<NotificationOptionalContextInput> getNotificationOptionalContextSubject() {
        return this.notificationOptionalContextSubject;
    }

    @NotNull
    public final PackageSearchParams getPackageSearchParams() {
        PackageSearchParams packageSearchParams = this.packageSearchParams;
        if (packageSearchParams != null) {
            return packageSearchParams;
        }
        Intrinsics.m123828w(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS);
        return null;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78332b<EGResult<PackagesNearbyAirportsQuery.Data>> getPackagesNearbyAirportsQueryResponseSubject() {
        return this.packagesNearbyAirportsQueryResponseSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public List<PaginationConfig> getPaginationConfigs() {
        return this.paginationConfigs;
    }

    @NotNull
    public final PackagesNearbyAirportSessionInfoHandler getPkgNearbyAirportSessionInfoHandler() {
        return this.pkgNearbyAirportSessionInfoHandler;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public IPOSInfoProvider getPosInfoProvider() {
        return this.posInfoProvider;
    }

    @NotNull
    public final NearbyAirportCacheHandler getPreviousNearbyAirportDataHandler() {
        return this.previousNearbyAirportDataHandler;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78332b<Boolean> getPriceAlertsStatusSubject() {
        return this.priceAlertsStatusSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78332b<String> getPriceAlertsToastString() {
        return this.priceAlertsToastString;
    }

    public final String getPriceToken() {
        return this.priceToken;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public ConcurrentSkipListSet<Integer> getSearchCompletedPerLeg() {
        return this.searchCompletedPerLeg;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public FlightSearchParams getSearchParams() {
        return this.searchParams;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public InterfaceC5625s0<FlightSearchParams> getSearchParamsStateFlow() {
        return this.searchParamsStateFlow;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public SearchQueryParamsBuilder getSearchQueryParamsBuilder() {
        return this.searchQueryParamsBuilder;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public FlightSearchRepository getSearchRepository() {
        return this.searchRepository;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public AbstractC78335e<Pair<Integer, Result<FlightSearchResponse>>> getSearchResponseSubject() {
        return this.searchResponseSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78332b<Boolean> getSearchSuccessful() {
        return this.searchSuccessful;
    }

    public final SelectedProducts getSelectedProducts() {
        return this.selectedProducts;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public String getSessionId(int legNumber) {
        String str = this.cachedSessionId;
        if (str != null) {
            return str;
        }
        MultiItemSessionInfo sessionInfo = this.pkgSharedSessionInfoHandler.getSessionInfo(legNumberToPkgScreen(legNumber));
        String sessionId = sessionInfo != null ? sessionInfo.getSessionId() : null;
        this.cachedSessionId = sessionId;
        return sessionId;
    }

    @NotNull
    public final C78331a<Optional<MultiItemSessionData>> getSessionIdResponseSubject() {
        return this.sessionIdResponseSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public ShoppingContextInput getShoppingContextInput(int legNumber) {
        MultiItemSessionInfo sessionInfo = this.pkgSharedSessionInfoHandler.getSessionInfo(legNumberToPkgScreen(legNumber));
        if (sessionInfo == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingContextInput(companion.m146519c(new MultiItemContextInput(sessionInfo.getSessionId(), ak2.valueOf(sessionInfo.getPackageType()), companion.m146519c(getMultiItemPriceToken(legNumber)))));
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public AbstractC80857y getSingleScheduler() {
        return this.singleScheduler;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public StepIndicatorRepository getStepIndicatorRepository() {
        return this.stepIndicatorRepository;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78331a<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> getStepIndicatorResponseSubject() {
        return this.stepIndicatorResponseSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public C78331a<Pair<Boolean, Boolean>> getTrackPriceStatusSubject() {
        return this.trackPriceStatusSubject;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public TrackPricesUtil getTrackPricesUtil() {
        return this.trackPricesUtil;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public UserState getUserState() {
        return this.userState;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public void handleNearbyAirportSuggestionsAction(@NotNull NearbyAirportSuggestionAction action, Object data) {
        PackageSearchParams packageSearchParamsUpdateLocationsFromFlightSearchParams;
        Intrinsics.checkNotNullParameter(action, "action");
        int i14 = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i14 == 1) {
            FlightSearchParams searchParams = getSearchParams();
            if (searchParams != null && (packageSearchParamsUpdateLocationsFromFlightSearchParams = getPackageSearchParams().updateLocationsFromFlightSearchParams(searchParams)) != null) {
                setPackageSearchParams(packageSearchParamsUpdateLocationsFromFlightSearchParams);
            }
            MultiItemSessionInfo multiItemSessionInfo = this.cachedNearbyAirportSessionInfo;
            if (multiItemSessionInfo != null) {
                this.pkgNearbyAirportSessionInfoHandler.setNearbyAirportSessionInfo(multiItemSessionInfo);
                this.previousNearbyAirportDataHandler.resetPreviousNearbyAirportSessionInfo();
                this.previousNearbyAirportDataHandler.resetFlightSearchParams();
                return;
            }
            return;
        }
        if (i14 == 2) {
            setSearchParams(getPackageSearchParams().convertToFlightSearchParams());
            this.cachedNearbyAirportSessionInfo = null;
            this.previousNearbyAirportDataHandler.resetPreviousNearbyAirportSessionInfo();
            this.previousNearbyAirportDataHandler.resetFlightSearchParams();
            return;
        }
        if (i14 == 3) {
            MultiItemSessionInfo previousNearbyAirportSessionInfo = this.previousNearbyAirportDataHandler.getPreviousAirportSessionInfo();
            this.cachedNearbyAirportSessionInfo = previousNearbyAirportSessionInfo;
            if (previousNearbyAirportSessionInfo != null) {
                this.cachedSessionId = previousNearbyAirportSessionInfo.getSessionId();
                PackagesSharedSessionInfoHandler.setSessionInfoForCurrentAndNextScreen$default(this.pkgSharedSessionInfoHandler, previousNearbyAirportSessionInfo, PkgScreen.FSR1, false, 4, null);
            }
            FlightSearchParams previousFlightSearchParams = this.previousNearbyAirportDataHandler.getPreviousFlightSearchParams();
            if (previousFlightSearchParams == null) {
                previousFlightSearchParams = getPackageSearchParams().convertToFlightSearchParams();
            }
            setSearchParams(previousFlightSearchParams);
            return;
        }
        if (i14 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        MultiItemSessionInfo sessionInfo = this.cachedNearbyAirportSessionInfo;
        if (sessionInfo == null) {
            PackagesSharedSessionInfoHandler packagesSharedSessionInfoHandler = this.pkgSharedSessionInfoHandler;
            if (data == null) {
                data = 0;
            }
            sessionInfo = packagesSharedSessionInfoHandler.getSessionInfo(legNumberToPkgScreen(((Integer) data).intValue()));
        }
        FlightSearchParams searchParams2 = getSearchParams();
        if (sessionInfo == null || searchParams2 == null) {
            return;
        }
        this.previousNearbyAirportDataHandler.cacheNearbyAirportSessionInfo(sessionInfo);
        this.previousNearbyAirportDataHandler.cacheFlightSearchParams(searchParams2);
    }

    public final void initiateSession(@NotNull PackageSearchParams packageSearchParams, final boolean shouldSkipRouting) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        setPackageSearchParams(checkMultiCityFallback(packageSearchParams));
        setSearchParams(packageSearchParams.convertToFlightSearchParams());
        this.sessionIdResponseSubject.onNext(new Optional<>(null));
        this.pkgNearbyAirportSessionInfoHandler.resetNearbyAirportSessionInfo();
        this.cachedSessionId = null;
        InterfaceC83962c interfaceC83962cSubscribe = this.pkgSessionInitiateRepository.initiateSession(packageSearchParams).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.PackagesSearchHandler.initiateSession.1
            @Override // zs3.InterfaceC88517g
            public final void accept(MultiItemSessionData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.setSkipRouting(shouldSkipRouting);
                this.getSessionIdResponseSubject().onNext(new Optional<>(it));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public boolean isPackagesPath() {
        return true;
    }

    /* renamed from: isPrebundleDetailsPageShown, reason: from getter */
    public final boolean getIsPrebundleDetailsPageShown() {
        return this.isPrebundleDetailsPageShown;
    }

    /* renamed from: isUDPScreenShown, reason: from getter */
    public final boolean getIsUDPScreenShown() {
        return this.isUDPScreenShown;
    }

    public final boolean isUdpBackButtonEnabled() {
        return ((Boolean) this.isUdpBackButtonEnabled.getValue()).booleanValue();
    }

    public final Object selectPackages(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return this.psrSelectPackagesRepository.selectPackages(str, str2, continuation);
    }

    @NotNull
    public final AbstractC80849q<EGResult<MultiItemSessionData>> selectProducts(String dealMarker, @NotNull String sessionId, String priceToken, @NotNull SelectedProducts selectedProducts) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(selectedProducts, "selectedProducts");
        return this.pkgSelectProductsRepository.selectProducts(dealMarker, sessionId, priceToken, selectedProducts);
    }

    public final void setCachedNearbyAirportSessionInfo(MultiItemSessionInfo multiItemSessionInfo) {
        this.cachedNearbyAirportSessionInfo = multiItemSessionInfo;
    }

    public final void setCachedSessionId(String str) {
        this.cachedSessionId = str;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public void setDetailConfig(Pagination pagination) {
        this.detailConfig = pagination;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public void setNearByAirportSessionId(@NotNull String sessionId, @NotNull ak2 packageType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        MultiItemSessionInfo multiItemSessionInfo = new MultiItemSessionInfo(sessionId, packageType.name());
        this.cachedNearbyAirportSessionInfo = multiItemSessionInfo;
        this.cachedSessionId = sessionId;
        PackagesSharedSessionInfoHandler.setSessionInfoForCurrentAndNextScreen$default(this.pkgSharedSessionInfoHandler, multiItemSessionInfo, legNumberToPkgScreen(0), false, 4, null);
    }

    public final void setPackageSearchParams(@NotNull PackageSearchParams packageSearchParams) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "<set-?>");
        this.packageSearchParams = packageSearchParams;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public void setPaginationConfigs(List<PaginationConfig> list) {
        this.paginationConfigs = list;
    }

    public final void setPrebundleDetailsPageShown(boolean z14) {
        this.isPrebundleDetailsPageShown = z14;
    }

    public final void setPriceToken(String str) {
        this.priceToken = str;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public void setSearchParams(FlightSearchParams flightSearchParams) {
        this.searchParams = flightSearchParams;
    }

    public final void setSelectedProducts(SelectedProducts selectedProducts) {
        this.selectedProducts = selectedProducts;
    }

    public final void setUDPScreenShown(boolean z14) {
        this.isUDPScreenShown = z14;
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    public boolean shouldMakeStepIndicatorCall(int legNumber) {
        String sessionId = getSessionId(legNumber);
        return LegNumberKt.isFirstLeg(legNumber) ? sessionId != null : LegNumberKt.isSecondLeg(legNumber) && getStepIndicatorJourneyContinuationId(legNumber) != null && sessionId != null && isMultiItemPriceTokenAvailable(legNumber);
    }

    @Override // com.expedia.flights.search.FlightsSearchHandler
    @NotNull
    public PackagesPageNameProvider getPageNameProvider() {
        return this.pageNameProvider;
    }
}
