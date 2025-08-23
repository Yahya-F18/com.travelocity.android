package com.expedia.bookings.packages.dependency;

import android.content.Context;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.packages.MultiItemSearchContext;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.packages.dependency.PackagesNavigationProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.C14424R;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.NearbyAirportSuggestionAction;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationProvider;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.packages.C16389R;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.psr.network.selectPackages.SelectPackageExtensionKt;
import com.expedia.packages.search.PackagesSearchHandler;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.utils.NetworkResult;
import com.expedia.util.Optional;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import du3.C23268a;
import java.util.Iterator;
import kotlin.C33724d;
import kotlin.C33725d0;
import kotlin.C33727e0;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C90413f0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p415lq.FlightsAction;
import p415lq.FlightsJourneySearchCriteria;
import p43.EnumC59477f;
import p699wb.AndroidPackageSearchSelectPackagesMutation;
import sw3.AbstractC70099b;
import uz2.AbstractC76863d;
import vt3.C78332b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: PackagesNavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000 ¦\u00012\u00020\u00012\u00020\u0002:\u0002¦\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b'\u0010%J+\u0010,\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J/\u00101\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00172\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J+\u0010:\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b:\u0010;J=\u0010>\u001a\u00020\u00122\b\u0010<\u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010=\u001a\u0004\u0018\u00010!2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b>\u0010?J=\u0010G\u001a\u00020\u00122\u0006\u00103\u001a\u00020!2\u0006\u0010@\u001a\u00020!2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00122\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bN\u00105J\u0019\u0010O\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bO\u00105J!\u0010T\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020P2\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0012H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0012H\u0016¢\u0006\u0004\bX\u0010WJ\u000f\u0010Y\u001a\u00020\u0012H\u0016¢\u0006\u0004\bY\u0010WJ\u000f\u0010Z\u001a\u00020\u0012H\u0016¢\u0006\u0004\bZ\u0010WJ\u000f\u0010[\u001a\u00020\u0012H\u0016¢\u0006\u0004\b[\u0010WJ\u0019\u0010\\\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0012H\u0016¢\u0006\u0004\b^\u0010WJ\u000f\u0010_\u001a\u00020\u0012H\u0016¢\u0006\u0004\b_\u0010WJ\u000f\u0010`\u001a\u00020\u0012H\u0016¢\u0006\u0004\b`\u0010WJ7\u0010e\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010!2\b\u0010b\u001a\u0004\u0018\u00010!2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00122\u0006\u0010g\u001a\u00020!H\u0016¢\u0006\u0004\bh\u00105J\u0017\u0010i\u001a\u00020\u00122\u0006\u0010g\u001a\u00020!H\u0016¢\u0006\u0004\bi\u00105J\u0017\u0010k\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\u00122\u0006\u0010m\u001a\u00020!H\u0007¢\u0006\u0004\bn\u00105J\u000f\u0010o\u001a\u00020\nH\u0016¢\u0006\u0004\bo\u0010 J)\u0010u\u001a\u00020\u00122\u0006\u0010q\u001a\u00020p2\b\u0010r\u001a\u0004\u0018\u00010!2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010x\u001a\u00020\nH\u0001¢\u0006\u0004\bw\u0010 J\u000f\u0010z\u001a\u00020\nH\u0001¢\u0006\u0004\by\u0010 J\u000f\u0010|\u001a\u00020\nH\u0001¢\u0006\u0004\b{\u0010 J \u0010\u007f\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0005\b\u0081\u0001\u00105J\"\u0010\u0083\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0005\b\u0083\u0001\u0010%J-\u0010\u0087\u0001\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0086\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\"\u0010\u0089\u0001\u001a\u00020\u00122\u0007\u0010\u0082\u0001\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0005\b\u0089\u0001\u0010%J0\u0010\u008d\u0001\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0007\u0010\u0086\u0001\u001a\u00020\n2\u000b\b\u0002\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J7\u0010\u008f\u0001\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0091\u0001\u0010 J\u0012\u0010\u0092\u0001\u001a\u00020\u0017H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001e\u0010\u0094\u0001\u001a\u00020\u00122\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001d\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0004\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001d\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0006\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u009c\u0001R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R+\u0010 \u0001\u001a\u0004\u0018\u00010/8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, m122960d2 = {"Lcom/expedia/bookings/packages/dependency/PackagesNavigationProvider;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationProvider;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "Landroid/content/Context;", "applicationContext", "Li7/p;", "navController", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesSharedViewModel", "Lvt3/b;", "", "floatingLoaderSubject", "<init>", "(Landroid/content/Context;Li7/p;Lcom/expedia/packages/shared/PackagesSharedViewModel;Lvt3/b;)V", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "sessionData", "Li7/d0;", "navOptions", "", "openHotelSearchResultsOnTopOfUdp", "(Lcom/expedia/bookings/data/packages/MultiItemSessionData;Li7/d0;)V", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "action", "", FlightsConstants.LEG_NUMBER, "openFlightResultsOnTopOfUdp", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;ILi7/d0;)V", "openFlightsResultsOutboundInStack", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;)V", "openHotelSearchResultsInStack", "(Lcom/expedia/bookings/data/packages/MultiItemSessionData;)V", "isUdpFragmentPresent", "()Z", "", "sessionId", "priceToken", "navigateFromHotelDetailToUDP", "(Ljava/lang/String;Ljava/lang/String;)V", "journeyContinuationId", "navigateFromHotelDetailsToFlightResults", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "errorData", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectedProducts", "navigateFromHotelDetailsToErrorScreenOnSelectProductFailure", "(Lcom/expedia/bookings/data/packages/PackagesErrorData;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", "actionId", "Landroid/os/Bundle;", "bundle", "navigateSafe", "(ILandroid/os/Bundle;Li7/d0;)V", "hotelId", "searchAndNavigateToHotelResults", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "navigateToHotelResultsFromErrorScreen", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", "navigateToFlightResultsFromErrorScreen", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", "dealMarker", "packageOfferID", "navigateToNextScreen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", Constants.HOTEL_FILTER_HOTEL_NAME, "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "travelAdTrackingInfo", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "navigateToHotelDetails", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "Lcom/expedia/packages/data/PricePresentationDialogData;", "pricePresentationDialogData", "navigateToPriceSummary", "(Lcom/expedia/packages/data/PricePresentationDialogData;)V", "sessionIdFromRetryAction", "navigateToRateDetailsFromErrorScreen", "navigateFromResultsToRateDetails", "Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "searchContext", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "sessionInfo", "navigateFromHotelDetailsToCarResults", "(Lcom/expedia/bookings/data/packages/MultiItemSearchContext;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "navigateToSearch", "()V", "navigateFromHotelResultsToErrorScreen", "navigateFromHotelDetailsToErrorScreen", "navigateFromResultsToError", "navigateFromResultsToErrorSafe", "navigateToErrorScreenForSelectProductsFailure", "(Lcom/expedia/bookings/data/packages/PackagesErrorData;)V", "navigateToErrorScreenFromDeeplink", "navigateToErrorScreenForPrepareCKoFailure", "navigateToUDPFromErrorScreenForPrimersFailure", "ancillaryId", "errorString", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "navigateToUDPForPriceSummaryRefresh", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;Ljava/lang/String;)V", "checkoutButtonURI", "navigateToWebCKO", "navigateToWebCKOFromDetailsPage", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "handleChangeAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "screenName", "popBackStacksUptoScreen", "isPackagesSearchResultsFragmentPresent", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "selectedFareData", "selectedId", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "navigateFromUDPToFlightJourneySummaryDetailsFragment", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;Ljava/lang/String;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;)V", "isPackagesHotelResultsFragmentPresent$project_travelocityRelease", "isPackagesHotelResultsFragmentPresent", "isPackagesFlightResultsFragmentPresent$project_travelocityRelease", "isPackagesFlightResultsFragmentPresent", "isPackagesHotelSearchFragmentPresent$project_travelocityRelease", "isPackagesHotelSearchFragmentPresent", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "packageDeepLink", "navigateFromPackageSearchToPackageDetails", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Lcom/expedia/bookings/deeplink/PackageDeepLink;)V", "navigateFromPackageSearchResultsToHotelResults", "propertyId", "navigateFromPackageSearchResultsToHotelDetails", "Llq/p1;", "flightsAction", "isInbound", "navigateFromPackageSearchResultsToFlightResults", "(Ljava/lang/String;Llq/p1;Z)V", "navigateFromUdpToPdp", "navigationOptions", "navigateToFlightsDestination$project_travelocityRelease", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;ZLi7/d0;)V", "navigateToFlightsDestination", UrlParamsAndKeys.jcidParam, "searchAndNavigateToFlightResults", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "navigateUp", "getStartDestinationID", "()I", "navigateFromRateDetailsToResults", "(Llq/p1;)V", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Li7/p;", "getNavController", "()Li7/p;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lvt3/b;", "getFloatingLoaderSubject", "()Lvt3/b;", "fragmentArguments", "Landroid/os/Bundle;", "getFragmentArguments", "()Landroid/os/Bundle;", "setFragmentArguments", "(Landroid/os/Bundle;)V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagesNavigationProvider extends FlightsNavigationProvider implements PackagesNavigationSource {

    @NotNull
    private final Context applicationContext;
    private final C78332b<Boolean> floatingLoaderSubject;
    private Bundle fragmentArguments;

    @NotNull
    private final C33747p navController;

    @NotNull
    private final PackagesSharedViewModel packagesSharedViewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final C33725d0 NAV_OPTIONS_UP_TO_SF = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_SF$lambda$39((C33727e0) obj);
        }
    });

    @NotNull
    private static final C33725d0 NAV_OPTIONS_UP_TO_HSR = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_HSR$lambda$41((C33727e0) obj);
        }
    });

    @NotNull
    private static final C33725d0 NAV_OPTIONS_UP_TO_FSR = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_FSR$lambda$44((C33727e0) obj);
        }
    });

    @NotNull
    private static final C33725d0 NAV_OPTIONS_UP_TO_UDP = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.g
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_UDP$lambda$46((C33727e0) obj);
        }
    });

    @NotNull
    private static final C33725d0 NAV_OPTIONS_UP_TO_UDP_INCLUSIVE = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.h
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_UDP_INCLUSIVE$lambda$48((C33727e0) obj);
        }
    });

    @NotNull
    private static final C33725d0 NAV_OPTIONS_UP_TO_PSR = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.i
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_PSR$lambda$50((C33727e0) obj);
        }
    });

    /* compiled from: PackagesNavigationProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/packages/dependency/PackagesNavigationProvider$Companion;", "", "<init>", "()V", "", "isBackButtonEnabled", "Li7/d0;", "getNavOptionsForUDP", "(Z)Li7/d0;", "NAV_OPTIONS_UP_TO_SF", "Li7/d0;", "NAV_OPTIONS_UP_TO_HSR", "NAV_OPTIONS_UP_TO_FSR", "NAV_OPTIONS_UP_TO_UDP", "NAV_OPTIONS_UP_TO_UDP_INCLUSIVE", "NAV_OPTIONS_UP_TO_PSR", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C33725d0 getNavOptionsForUDP(boolean isBackButtonEnabled) {
            return isBackButtonEnabled ? PackagesNavigationProvider.NAV_OPTIONS_UP_TO_FSR : PackagesNavigationProvider.NAV_OPTIONS_UP_TO_SF;
        }

        private Companion() {
        }
    }

    /* compiled from: PackagesNavigationProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackageSearchParams.PackageType.values().length];
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_CAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageSearchParams.PackageType.HOTEL_CAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PackagesNavigationProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateFromResultsToRateDetails$1", m123675f = "PackagesNavigationProvider.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateFromResultsToRateDetails$1 */
    public static final class C120731 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $packageOfferID;
        final /* synthetic */ String $sessionId;
        int label;

        /* compiled from: PackagesNavigationProvider.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/expedia/packages/utils/NetworkResult;", "Lwb/e$c;", "it", "", "<anonymous>", "(Lcom/expedia/packages/utils/NetworkResult;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateFromResultsToRateDetails$1$1", m123675f = "PackagesNavigationProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateFromResultsToRateDetails$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PackagesNavigationProvider this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PackagesNavigationProvider packagesNavigationProvider, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = packagesNavigationProvider;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data> networkResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AndroidPackageSearchSelectPackagesMutation.Data data;
                AndroidPackageSearchSelectPackagesMutation.MultiItemShopping multiItemShopping;
                AndroidPackageSearchSelectPackagesMutation.SelectPackage selectPackage;
                Pair<String, String> pairExtractSessionIDAndPriceToken;
                C78332b<Boolean> floatingLoaderSubject;
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                NetworkResult networkResult = (NetworkResult) this.L$0;
                if (!(networkResult.getData() instanceof AbstractC76863d.Loading) && (floatingLoaderSubject = this.this$0.getFloatingLoaderSubject()) != null) {
                    floatingLoaderSubject.onNext(Boxing.m123669a(false));
                }
                if ((networkResult.getData() instanceof AbstractC76863d.Success) && (data = (AndroidPackageSearchSelectPackagesMutation.Data) networkResult.getData().mo240752a()) != null && (multiItemShopping = data.getMultiItemShopping()) != null && (selectPackage = multiItemShopping.getSelectPackage()) != null && (pairExtractSessionIDAndPriceToken = SelectPackageExtensionKt.extractSessionIDAndPriceToken(selectPackage)) != null) {
                    PackagesNavigationProvider packagesNavigationProvider = this.this$0;
                    packagesNavigationProvider.packagesSharedViewModel.getSessionIDAndPriceTokenSubscription().onNext(pairExtractSessionIDAndPriceToken);
                    packagesNavigationProvider.getNavController().m100284g0(C9869R.id.packageSearchResults, false);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data> networkResult, Continuation<? super Unit> continuation) {
                return invoke2((NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>) networkResult, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C120731(String str, String str2, Continuation<? super C120731> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$packageOfferID = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesNavigationProvider.this.new C120731(this.$sessionId, this.$packageOfferID, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PackagesSearchHandler searchHandler = PackagesNavigationProvider.this.packagesSharedViewModel.getSearchHandler();
                String str = this.$sessionId;
                String str2 = this.$packageOfferID;
                this.label = 1;
                obj = searchHandler.selectPackages(str, str2, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C5608k.m25664O(C5608k.m25669T((InterfaceC5604i) obj, new AnonymousClass1(PackagesNavigationProvider.this, null)), C4089e1.m18680a(PackagesNavigationProvider.this.packagesSharedViewModel));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C120731) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesNavigationProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateFromResultsToRateDetails$2 */
    public static final class C120742<T> implements InterfaceC88517g {
        public C120742() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$3(C33727e0 navOptions) {
            Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
            navOptions.m100082a(new Function1() { // from class: com.expedia.bookings.packages.dependency.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesNavigationProvider.C120742.accept$lambda$3$lambda$2((C33724d) obj);
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$3$lambda$2(C33724d anim) {
            Intrinsics.checkNotNullParameter(anim, "$this$anim");
            anim.m100057e(C9869R.anim.fragment_slide_in_right);
            anim.m100058f(C9869R.anim.fragment_slide_out_left);
            anim.m100060h(C9869R.anim.fragment_slide_out_right);
            return Unit.f159932a;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(EGResult<MultiItemSessionData> it) {
            MultiItemSearchContext multiItemSearchContext;
            MultiItemSessionInfo sessionInfo;
            Intrinsics.checkNotNullParameter(it, "it");
            C78332b<Boolean> floatingLoaderSubject = PackagesNavigationProvider.this.getFloatingLoaderSubject();
            if (floatingLoaderSubject != null) {
                floatingLoaderSubject.onNext(Boolean.FALSE);
            }
            MultiItemSessionData data = it.getData();
            if ((data != null ? data.getSessionInfo() : null) == null) {
                PackagesNavigationProvider packagesNavigationProvider = PackagesNavigationProvider.this;
                MultiItemSessionData data2 = it.getData();
                packagesNavigationProvider.navigateToErrorScreenForSelectProductsFailure(data2 != null ? data2.getErrorData() : null);
                return;
            }
            MultiItemSessionData data3 = it.getData();
            String screen = data3 != null ? data3.getScreen() : null;
            if (screen != null) {
                int iHashCode = screen.hashCode();
                if (iHashCode != 67042) {
                    if (iHashCode != 71847) {
                        if (iHashCode == 83873 && screen.equals("UDP")) {
                            if (PackagesNavigationProvider.this.isUdpFragmentPresent()) {
                                PackagesNavigationProvider packagesNavigationProvider2 = PackagesNavigationProvider.this;
                                String string = packagesNavigationProvider2.getApplicationContext().getString(C16389R.string.packagesUDPFragmentLabel);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                packagesNavigationProvider2.popBackStacksUptoScreen(string);
                            } else {
                                C33747p navController = PackagesNavigationProvider.this.getNavController();
                                Uri uri = Uri.parse(PackagesConstants.PACKAGES_UDP_SCREEN_DEEPLINK);
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                navController.m100272T(uri, PackagesNavigationProvider.INSTANCE.getNavOptionsForUDP(PackagesNavigationProvider.this.packagesSharedViewModel.getIsPackageUDPBackButtonEnabled()));
                            }
                            FlightsSearchHandler.handleNearbyAirportSuggestionsAction$default(PackagesNavigationProvider.this.packagesSharedViewModel.getSearchHandler(), NearbyAirportSuggestionAction.UPDATE_PARAMS, null, 2, null);
                            return;
                        }
                    } else if (screen.equals("HSR")) {
                        MultiItemSessionData data4 = it.getData();
                        if (data4 == null || (sessionInfo = data4.getSessionInfo()) == null) {
                            return;
                        }
                        PackagesNavigationProvider packagesNavigationProvider3 = PackagesNavigationProvider.this;
                        packagesNavigationProvider3.openHotelSearchResultsInStack(new MultiItemSessionData(new MultiItemSessionInfo(sessionInfo.getSessionId(), sessionInfo.getPackageType()), null, null, null, false, null, null, Constants.SWIPE_MIN_DISTANCE, null));
                        packagesNavigationProvider3.packagesSharedViewModel.setNavigateFromFlightsToHotels(false);
                        return;
                    }
                } else if (screen.equals("CSR")) {
                    MultiItemSessionData data5 = it.getData();
                    if (data5 != null && (multiItemSearchContext = data5.getMultiItemSearchContext()) != null) {
                        PackagesNavigationProvider.this.packagesSharedViewModel.setSearchContext(multiItemSearchContext);
                    }
                    C33725d0 c33725d0M100093a = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.s
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesNavigationProvider.C120742.accept$lambda$3((C33727e0) obj);
                        }
                    });
                    C33747p navController2 = PackagesNavigationProvider.this.getNavController();
                    int i14 = C9869R.id.packagesCarResults;
                    Bundle bundle = new Bundle();
                    MultiItemSessionData data6 = it.getData();
                    bundle.putSerializable("sessionInfo", data6 != null ? data6.getSessionInfo() : null);
                    Unit unit = Unit.f159932a;
                    navController2.m100269Q(i14, bundle, c33725d0M100093a);
                    return;
                }
            }
            PackagesNavigationProvider packagesNavigationProvider4 = PackagesNavigationProvider.this;
            MultiItemSessionData data7 = it.getData();
            packagesNavigationProvider4.navigateToErrorScreenForSelectProductsFailure(data7 != null ? data7.getErrorData() : null);
        }
    }

    /* compiled from: PackagesNavigationProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateToNextScreen$1", m123675f = "PackagesNavigationProvider.kt", m123676l = {119}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateToNextScreen$1 */
    public static final class C120751 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $packageOfferID;
        final /* synthetic */ String $sessionId;
        int label;

        /* compiled from: PackagesNavigationProvider.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/expedia/packages/utils/NetworkResult;", "Lwb/e$c;", "it", "", "<anonymous>", "(Lcom/expedia/packages/utils/NetworkResult;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateToNextScreen$1$1", m123675f = "PackagesNavigationProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.packages.dependency.PackagesNavigationProvider$navigateToNextScreen$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PackagesNavigationProvider this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PackagesNavigationProvider packagesNavigationProvider, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = packagesNavigationProvider;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data> networkResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(networkResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AndroidPackageSearchSelectPackagesMutation.Data data;
                AndroidPackageSearchSelectPackagesMutation.MultiItemShopping multiItemShopping;
                AndroidPackageSearchSelectPackagesMutation.SelectPackage selectPackage;
                Pair<String, String> pairExtractSessionIDAndPriceToken;
                C78332b<Boolean> floatingLoaderSubject;
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                NetworkResult networkResult = (NetworkResult) this.L$0;
                if (!(networkResult.getData() instanceof AbstractC76863d.Loading) && (floatingLoaderSubject = this.this$0.getFloatingLoaderSubject()) != null) {
                    floatingLoaderSubject.onNext(Boxing.m123669a(false));
                }
                if ((networkResult.getData() instanceof AbstractC76863d.Success) && (data = (AndroidPackageSearchSelectPackagesMutation.Data) networkResult.getData().mo240752a()) != null && (multiItemShopping = data.getMultiItemShopping()) != null && (selectPackage = multiItemShopping.getSelectPackage()) != null && (pairExtractSessionIDAndPriceToken = SelectPackageExtensionKt.extractSessionIDAndPriceToken(selectPackage)) != null) {
                    PackagesNavigationProvider packagesNavigationProvider = this.this$0;
                    packagesNavigationProvider.packagesSharedViewModel.getSessionIDAndPriceTokenSubscription().onNext(pairExtractSessionIDAndPriceToken);
                    packagesNavigationProvider.getNavController().m100284g0(C9869R.id.packageSearchResults, false);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(NetworkResult<? extends AndroidPackageSearchSelectPackagesMutation.Data> networkResult, Continuation<? super Unit> continuation) {
                return invoke2((NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>) networkResult, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C120751(String str, String str2, Continuation<? super C120751> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$packageOfferID = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesNavigationProvider.this.new C120751(this.$sessionId, this.$packageOfferID, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PackagesSearchHandler searchHandler = PackagesNavigationProvider.this.packagesSharedViewModel.getSearchHandler();
                String str = this.$sessionId;
                String str2 = this.$packageOfferID;
                this.label = 1;
                obj = searchHandler.selectPackages(str, str2, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C5608k.m25664O(C5608k.m25669T((InterfaceC5604i) obj, new AnonymousClass1(PackagesNavigationProvider.this, null)), C4089e1.m18680a(PackagesNavigationProvider.this.packagesSharedViewModel));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C120751) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesNavigationProvider(@NotNull Context applicationContext, @NotNull C33747p navController, @NotNull PackagesSharedViewModel packagesSharedViewModel, C78332b<Boolean> c78332b) {
        super(applicationContext, navController);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        this.applicationContext = applicationContext;
        this.navController = navController;
        this.packagesSharedViewModel = packagesSharedViewModel;
        this.floatingLoaderSubject = c78332b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_FSR$lambda$44(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C14424R.id.flightResultsFragment, new Function1() { // from class: com.expedia.bookings.packages.dependency.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_FSR$lambda$44$lambda$42((C33743m0) obj);
            }
        });
        navOptions.m100082a(new Function1() { // from class: com.expedia.bookings.packages.dependency.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_FSR$lambda$44$lambda$43((C33724d) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_FSR$lambda$44$lambda$42(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_FSR$lambda$44$lambda$43(C33724d anim) {
        Intrinsics.checkNotNullParameter(anim, "$this$anim");
        anim.m100057e(C9869R.anim.fragment_slide_in_right);
        anim.m100058f(C9869R.anim.fragment_slide_out_left);
        anim.m100060h(C9869R.anim.fragment_slide_out_right);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_HSR$lambda$41(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C9869R.id.packageHotelResultsFragment, new Function1() { // from class: com.expedia.bookings.packages.dependency.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_HSR$lambda$41$lambda$40((C33743m0) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_HSR$lambda$41$lambda$40(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_PSR$lambda$50(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C9869R.id.packageSearchResults, new Function1() { // from class: com.expedia.bookings.packages.dependency.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_PSR$lambda$50$lambda$49((C33743m0) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_PSR$lambda$50$lambda$49(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_SF$lambda$39(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C9869R.id.packagesSearchFragment, new Function1() { // from class: com.expedia.bookings.packages.dependency.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_SF$lambda$39$lambda$37((C33743m0) obj);
            }
        });
        navOptions.m100082a(new Function1() { // from class: com.expedia.bookings.packages.dependency.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_SF$lambda$39$lambda$38((C33724d) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_SF$lambda$39$lambda$37(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_SF$lambda$39$lambda$38(C33724d anim) {
        Intrinsics.checkNotNullParameter(anim, "$this$anim");
        anim.m100057e(C9869R.anim.fragment_slide_in_right);
        anim.m100058f(C9869R.anim.fragment_slide_out_left);
        anim.m100060h(C9869R.anim.fragment_slide_out_right);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_UDP$lambda$46(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C9869R.id.packagesUdpFragment, new Function1() { // from class: com.expedia.bookings.packages.dependency.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_UDP$lambda$46$lambda$45((C33743m0) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_UDP$lambda$46$lambda$45(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_UDP_INCLUSIVE$lambda$48(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C9869R.id.packagesUdpFragment, new Function1() { // from class: com.expedia.bookings.packages.dependency.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.NAV_OPTIONS_UP_TO_UDP_INCLUSIVE$lambda$48$lambda$47((C33743m0) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NAV_OPTIONS_UP_TO_UDP_INCLUSIVE$lambda$48$lambda$47(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUdpFragmentPresent() {
        ArrayDeque<C33744n> arrayDequeM100304w = getNavController().m100304w();
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return false;
        }
        Iterator<C33744n> it = arrayDequeM100304w.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next().getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C16389R.string.packagesUDPFragmentLabel))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateFromHotelDetailToUDP(String sessionId, String priceToken) {
        PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
        PackagesSharedViewModel.setSession$default(packagesSharedViewModel, new MultiItemSessionInfo(sessionId, packagesSharedViewModel.getPackageType().getRawValue()), PkgScreen.UDP, false, 4, null);
        if (isUdpFragmentPresent() && this.packagesSharedViewModel.getIsPackageUDPBackButtonEnabled()) {
            String string = getApplicationContext().getString(C16389R.string.packagesUDPFragmentLabel);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            popBackStacksUptoScreen(string);
        } else {
            C33747p navController = getNavController();
            Uri uri = Uri.parse(PackagesConstants.PACKAGES_UDP_SCREEN_DEEPLINK);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            navController.m100272T(uri, INSTANCE.getNavOptionsForUDP(this.packagesSharedViewModel.getIsPackageUDPBackButtonEnabled()));
        }
        this.packagesSharedViewModel.primers(sessionId, priceToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateFromHotelDetailsToCarResults$lambda$5(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100082a(new Function1() { // from class: com.expedia.bookings.packages.dependency.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.navigateFromHotelDetailsToCarResults$lambda$5$lambda$4((C33724d) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateFromHotelDetailsToCarResults$lambda$5$lambda$4(C33724d anim) {
        Intrinsics.checkNotNullParameter(anim, "$this$anim");
        anim.m100057e(C9869R.anim.fragment_slide_in_right);
        anim.m100058f(C9869R.anim.fragment_slide_out_left);
        anim.m100060h(C9869R.anim.fragment_slide_out_right);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateFromHotelDetailsToErrorScreenOnSelectProductFailure(PackagesErrorData errorData, String priceToken, SelectedProducts selectedProducts) {
        PackagesErrorDetails packageErrorDetails = this.packagesSharedViewModel.getPackageErrorDetails();
        if (packageErrorDetails != null) {
            PackagesErrorDetails.DefaultImpls.setErrorData$default(packageErrorDetails, PkgScreen.HIS, null, null, errorData, 6, null);
        }
        this.packagesSharedViewModel.getSearchHandler().setSelectedProducts(selectedProducts);
        this.packagesSharedViewModel.getSearchHandler().setPriceToken(priceToken);
        try {
            C33747p navController = getNavController();
            int i14 = C9869R.id.f46947x6fb8baee;
            Bundle bundle = new Bundle();
            bundle.putInt(PackagesConstants.PACKAGES_SCREEN, PkgScreen.HIS.ordinal());
            Unit unit = Unit.f159932a;
            navController.m100268P(i14, bundle);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateFromHotelDetailsToFlightResults(String sessionId, String journeyContinuationId) {
        this.packagesSharedViewModel.setChangeFlightAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(0, journeyContinuationId, sessionId, null, EnumC59477f.f236303e, C41081x.m123629e()));
        this.packagesSharedViewModel.getSearchHandler().getSearchResponseSubject().onNext(new Pair<>(0, Result.Loading.INSTANCE));
        C33752u c33752uM100252C = getNavController().m100252C();
        if (Intrinsics.m123810e(c33752uM100252C != null ? NavigationProviderExtensionKt.getLabel(c33752uM100252C) : null, getApplicationContext().getString(C16389R.string.packagesHotelDetailsFragmentLabel))) {
            try {
                C33747p navController = getNavController();
                int i14 = C9869R.id.action_packagesHotelDetailsFragment_to_flights_module_navigation;
                Bundle bundle = new Bundle();
                bundle.putInt(FlightsConstants.LEG_NUMBER, 0);
                Unit unit = Unit.f159932a;
                navController.m100268P(i14, bundle);
            } catch (IllegalArgumentException e14) {
                e14.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateFromPackageSearchToPackageDetails$lambda$28(PackagesNavigationProvider packagesNavigationProvider, C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(packagesNavigationProvider.getStartDestinationID(), new Function1() { // from class: com.expedia.bookings.packages.dependency.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.navigateFromPackageSearchToPackageDetails$lambda$28$lambda$27((C33743m0) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateFromPackageSearchToPackageDetails$lambda$28$lambda$27(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(false);
        return Unit.f159932a;
    }

    private final void navigateSafe(int actionId, Bundle bundle, C33725d0 navOptions) {
        C33752u c33752uM100252C = getNavController().m100252C();
        if (c33752uM100252C == null || c33752uM100252C.m100392q(actionId) == null) {
            return;
        }
        getNavController().m100269Q(actionId, bundle, navOptions);
    }

    public static /* synthetic */ void navigateSafe$default(PackagesNavigationProvider packagesNavigationProvider, int i14, Bundle bundle, C33725d0 c33725d0, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            bundle = null;
        }
        if ((i15 & 4) != 0) {
            c33725d0 = null;
        }
        packagesNavigationProvider.navigateSafe(i14, bundle, c33725d0);
    }

    public static /* synthetic */ void navigateToFlightsDestination$project_travelocityRelease$default(PackagesNavigationProvider packagesNavigationProvider, ResultsTemplateActions.PackagesStepIndicatorItemAction packagesStepIndicatorItemAction, boolean z14, C33725d0 c33725d0, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            c33725d0 = null;
        }
        packagesNavigationProvider.navigateToFlightsDestination$project_travelocityRelease(packagesStepIndicatorItemAction, z14, c33725d0);
    }

    private final void openFlightResultsOnTopOfUdp(ResultsTemplateActions.PackagesStepIndicatorItemAction action, int legNumber, C33725d0 navOptions) {
        C33752u destination;
        C33752u destination2;
        C33752u destination3;
        this.packagesSharedViewModel.setChangeFlightAction(action);
        int i14 = C9869R.id.action_packagesUDPFragment_to_flights_module_navigation;
        C33744n c33744nM100249A = getNavController().m100249A();
        if (c33744nM100249A == null || (destination3 = c33744nM100249A.getDestination()) == null || destination3.getId() != C9869R.id.packageHotelResultsFragment) {
            C33744n c33744nM100249A2 = getNavController().m100249A();
            if (c33744nM100249A2 == null || (destination2 = c33744nM100249A2.getDestination()) == null || destination2.getId() != C9869R.id.packagesHotelDetailsFragment) {
                C33744n c33744nM100249A3 = getNavController().m100249A();
                if (c33744nM100249A3 != null && (destination = c33744nM100249A3.getDestination()) != null && destination.getId() == C14424R.id.flightResultsFragment) {
                    i14 = C14424R.id.action_flightResultsFragment_to_flightsResultsFragment;
                }
            } else {
                i14 = C9869R.id.action_packagesHotelDetailsFragment_to_flights_module_navigation;
            }
        } else {
            i14 = C9869R.id.action_packageHotelResultsFragment_to_flights_module_navigation;
        }
        C33747p navController = getNavController();
        Bundle bundle = new Bundle();
        bundle.putInt(FlightsConstants.LEG_NUMBER, legNumber);
        Unit unit = Unit.f159932a;
        navController.m100269Q(i14, bundle, navOptions);
    }

    private final void openFlightsResultsOutboundInStack(ResultsTemplateActions.PackagesStepIndicatorItemAction action) {
        String string = getApplicationContext().getString(C9869R.string.flightResultsFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        popBackStacksUptoScreen(string);
        getNavController().m100281d0();
        C33747p navController = getNavController();
        int i14 = C9869R.id.action_packagesHotelDetailsFragment_to_flights_module_navigation;
        Bundle bundle = new Bundle();
        bundle.putInt(FlightsConstants.LEG_NUMBER, 0);
        Unit unit = Unit.f159932a;
        navController.m100268P(i14, bundle);
        this.packagesSharedViewModel.setChangeFlightAction(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openHotelSearchResultsInStack(MultiItemSessionData sessionData) {
        C33752u c33752uM100252C = getNavController().m100252C();
        if (Intrinsics.m123810e(c33752uM100252C != null ? NavigationProviderExtensionKt.getLabel(c33752uM100252C) : null, getApplicationContext().getString(C16389R.string.packagesHotelResultsFragmentLabel))) {
            return;
        }
        this.packagesSharedViewModel.getSearchHandler().getSessionIdResponseSubject().onNext(new Optional<>(sessionData));
        String string = getApplicationContext().getString(C16389R.string.packagesHotelResultsFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        popBackStacksUptoScreen(string);
    }

    private final void openHotelSearchResultsOnTopOfUdp(MultiItemSessionData sessionData, C33725d0 navOptions) {
        C33752u destination;
        this.packagesSharedViewModel.setChangeHotelSessionInfo(sessionData.getSessionInfo());
        C33744n c33744nM100249A = getNavController().m100249A();
        if (c33744nM100249A == null || (destination = c33744nM100249A.getDestination()) == null || destination.getId() != C14424R.id.flightResultsFragment) {
            getNavController().m100269Q(C9869R.id.action_packagesUdpFragment_to_packagesHotelResultsFragment, null, navOptions);
            return;
        }
        C33747p navController = getNavController();
        Uri uri = Uri.parse(PackagesConstants.PACKAGES_HOTEL_RESULTS_DEEPLINK_URL);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100272T(uri, navOptions);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider
    @NotNull
    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public final C78332b<Boolean> getFloatingLoaderSubject() {
        return this.floatingLoaderSubject;
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.bookings.androidcommon.navigation.NavigationSource
    public Bundle getFragmentArguments() {
        return this.fragmentArguments;
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider
    @NotNull
    public C33747p getNavController() {
        return this.navController;
    }

    public final int getStartDestinationID() {
        return getNavController().m100256E().getStartDestId();
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void handleChangeAction(@NotNull ResultsTemplateActions action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ResultsTemplateActions.PackagesStepIndicatorItemAction packagesStepIndicatorItemAction = (ResultsTemplateActions.PackagesStepIndicatorItemAction) action;
        if (packagesStepIndicatorItemAction.getSessionId() == null) {
            return;
        }
        String sessionId = packagesStepIndicatorItemAction.getSessionId();
        Intrinsics.m123813h(sessionId, "null cannot be cast to non-null type kotlin.String");
        MultiItemSessionData multiItemSessionData = new MultiItemSessionData(new MultiItemSessionInfo(sessionId, this.packagesSharedViewModel.getPackageType().getRawValue()), null, null, null, false, null, null, Constants.SWIPE_MIN_DISTANCE, null);
        if (isUdpFragmentPresent()) {
            if (packagesStepIndicatorItemAction.getStepScreen() == EnumC59477f.f236302d) {
                openHotelSearchResultsOnTopOfUdp(multiItemSessionData, NAV_OPTIONS_UP_TO_UDP);
                return;
            } else {
                openFlightResultsOnTopOfUdp(packagesStepIndicatorItemAction, packagesStepIndicatorItemAction.getLegNumber(), NAV_OPTIONS_UP_TO_UDP);
                return;
            }
        }
        if (packagesStepIndicatorItemAction.getStepScreen() == EnumC59477f.f236302d) {
            if (isPackagesSearchResultsFragmentPresent()) {
                getNavController().m100284g0(C9869R.id.packageSearchResults, false);
                return;
            } else {
                openHotelSearchResultsInStack(multiItemSessionData);
                return;
            }
        }
        if (isPackagesSearchResultsFragmentPresent()) {
            navigateToFlightsDestination$project_travelocityRelease$default(this, packagesStepIndicatorItemAction, true, null, 4, null);
            return;
        }
        if (!isPackagesHotelResultsFragmentPresent$project_travelocityRelease() || packagesStepIndicatorItemAction.getStepScreen() != EnumC59477f.f236303e) {
            openFlightsResultsOutboundInStack(packagesStepIndicatorItemAction);
            return;
        }
        String sessionId2 = packagesStepIndicatorItemAction.getSessionId();
        if (sessionId2 != null) {
            PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
            PackagesSharedViewModel.setSession$default(packagesSharedViewModel, new MultiItemSessionInfo(sessionId2, packagesSharedViewModel.getPackageType().getRawValue()), PkgScreen.FSR1, false, 4, null);
        }
        navigateToFlightsDestination$project_travelocityRelease(packagesStepIndicatorItemAction, true, NAV_OPTIONS_UP_TO_HSR);
    }

    /* renamed from: isPackagesFlightResultsFragmentPresent$project_travelocityRelease */
    public final boolean m41482x9a0c9715() {
        ArrayDeque<C33744n> arrayDequeM100304w = getNavController().m100304w();
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return false;
        }
        Iterator<C33744n> it = arrayDequeM100304w.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next().getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C16389R.string.packagesFlightResultsFragmentLabel))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPackagesHotelResultsFragmentPresent$project_travelocityRelease() {
        ArrayDeque<C33744n> arrayDequeM100304w = getNavController().m100304w();
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return false;
        }
        Iterator<C33744n> it = arrayDequeM100304w.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next().getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C16389R.string.packagesHotelResultsFragmentLabel))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPackagesHotelSearchFragmentPresent$project_travelocityRelease() {
        ArrayDeque<C33744n> arrayDequeM100304w = getNavController().m100304w();
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return false;
        }
        Iterator<C33744n> it = arrayDequeM100304w.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next().getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C16389R.string.packagesSearchFragmentLabel))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public boolean isPackagesSearchResultsFragmentPresent() {
        ArrayDeque<C33744n> arrayDequeM100304w = getNavController().m100304w();
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return false;
        }
        Iterator<C33744n> it = arrayDequeM100304w.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(it.next().getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C16389R.string.packagesSearchResultsFragmentLabel))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromHotelDetailsToCarResults(@NotNull MultiItemSearchContext searchContext, MultiItemSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        this.packagesSharedViewModel.setSearchContext(searchContext);
        C33725d0 c33725d0M100093a = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.navigateFromHotelDetailsToCarResults$lambda$5((C33727e0) obj);
            }
        });
        C33747p navController = getNavController();
        int i14 = C9869R.id.packagesCarResults;
        Bundle bundle = new Bundle();
        bundle.putSerializable("sessionInfo", sessionInfo);
        Unit unit = Unit.f159932a;
        navController.m100269Q(i14, bundle, c33725d0M100093a);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromHotelDetailsToErrorScreen() {
        try {
            C33747p navController = getNavController();
            int i14 = C9869R.id.action_packagesHotelDetailsFragment_to_errorFragment;
            Bundle bundle = new Bundle();
            bundle.putInt(PackagesConstants.PACKAGES_SCREEN, PkgScreen.HIS.ordinal());
            Unit unit = Unit.f159932a;
            navController.m100268P(i14, bundle);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromHotelResultsToErrorScreen() {
        try {
            C33747p navController = getNavController();
            int i14 = C9869R.id.action_packageHotelResultsFragment_to_errorFragment;
            Bundle bundle = new Bundle();
            bundle.putInt(PackagesConstants.PACKAGES_SCREEN, PkgScreen.HSR.ordinal());
            Unit unit = Unit.f159932a;
            navController.m100268P(i14, bundle);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromPackageSearchResultsToFlightResults(@NotNull String sessionId, @NotNull FlightsAction flightsAction, boolean isInbound) {
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
        int i14 = !isInbound ? 1 : 0;
        FlightsAction.JourneySearchCriteria journeySearchCriteria = flightsAction.getJourneySearchCriteria();
        navigateToFlightsDestination$project_travelocityRelease$default(this, new ResultsTemplateActions.PackagesStepIndicatorItemAction(i14, (journeySearchCriteria == null || (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) == null || (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) == null) ? null : flightsSearchContext.getJourneysContinuationId(), sessionId, null, EnumC59477f.f236303e, C41081x.m123629e()), isInbound, null, 4, null);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromPackageSearchResultsToHotelDetails(@NotNull String propertyId, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
        PackagesSharedViewModel.setSession$default(packagesSharedViewModel, new MultiItemSessionInfo(sessionId, packagesSharedViewModel.getPackageType().getRawValue()), PkgScreen.HIS, false, 4, null);
        Bundle bundle = new Bundle();
        bundle.putString("hotelId", propertyId);
        navigateSafe(C9869R.id.action_packageSearchResults_to_packagesHotelDetailsFragment, bundle, NAV_OPTIONS_UP_TO_PSR);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromPackageSearchResultsToHotelResults(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
        packagesSharedViewModel.setChangeHotelSessionInfo(new MultiItemSessionInfo(sessionId, packagesSharedViewModel.getPackageType().getRawValue()));
        navigateSafe(C9869R.id.action_packageSearchResults_to_packagesHotelResultsFragment, C33545c.m99648b(TuplesKt.m122991a("isFromPreBundles", Boolean.TRUE)), NAV_OPTIONS_UP_TO_PSR);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromPackageSearchToPackageDetails(@NotNull PackageSearchParams packageSearchParams, @NotNull PackageDeepLink packageDeepLink) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        Intrinsics.checkNotNullParameter(packageDeepLink, "packageDeepLink");
        String strValueOf = String.valueOf(packageDeepLink.getMultiItemPriceToken());
        C33725d0 c33725d0M100093a = C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.packages.dependency.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesNavigationProvider.navigateFromPackageSearchToPackageDetails$lambda$28(this.f48936d, (C33727e0) obj);
            }
        });
        C33747p navController = getNavController();
        Uri uri = Uri.parse(PackagesConstants.PACKAGES_UDP_SCREEN_DEEPLINK);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100272T(uri, c33725d0M100093a);
        this.packagesSharedViewModel.getMultiItemSessionInitializer().initiateSearchSession(packageSearchParams, true);
        this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().setSelectedFare(strValueOf);
        this.packagesSharedViewModel.primers(String.valueOf(packageDeepLink.getMisID()), strValueOf);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromRateDetailsToResults(FlightsAction flightsAction) {
        FlightsAction.RelativeURI relativeURI;
        String str;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        if (flightsAction == null || (relativeURI = flightsAction.getRelativeURI()) == null) {
            return;
        }
        String journeysContinuationId = null;
        String orDefault = new UriParameterExtractor(relativeURI.getRelativePath()).extractParameters().getOrDefault("misId", null);
        if (orDefault != null) {
            str = orDefault;
        } else {
            MultiItemSessionInfo session = this.packagesSharedViewModel.getSession(PkgScreen.UDP);
            if (session != null) {
                orDefault = session.getSessionId();
                str = orDefault;
            } else {
                str = null;
            }
        }
        if (str != null) {
            FlightsAction.JourneySearchCriteria journeySearchCriteria = flightsAction.getJourneySearchCriteria();
            if (journeySearchCriteria != null && (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) != null && (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) != null) {
                journeysContinuationId = flightsSearchContext.getJourneysContinuationId();
            }
            handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(0, journeysContinuationId, str, null, EnumC59477f.f236303e, C41081x.m123629e()));
        }
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToError() {
        Bundle fragmentArguments = getFragmentArguments();
        if (fragmentArguments == null) {
            throw new IllegalStateException("LegNumber not passed");
        }
        int i14 = fragmentArguments.getInt(FlightsConstants.LEG_NUMBER);
        Bundle fragmentArguments2 = getFragmentArguments();
        if (fragmentArguments2 != null) {
            fragmentArguments2.putInt(PackagesConstants.PACKAGES_SCREEN, (i14 == 0 ? PkgScreen.FSR1 : PkgScreen.FSR2).ordinal());
        }
        super.navigateFromResultsToError();
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToErrorSafe() {
        navigateFromResultsToError();
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToRateDetails(String sessionIdFromRetryAction) {
        C78332b<Boolean> c78332b = this.floatingLoaderSubject;
        if (c78332b != null) {
            c78332b.onNext(Boolean.TRUE);
        }
        String packageOfferId = this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getPackageOfferId();
        PkgScreen pkgScreen = this.packagesSharedViewModel.getNavigateFromFlightsToHotels() ? PkgScreen.FSR2 : PkgScreen.UDP;
        if (sessionIdFromRetryAction == null) {
            MultiItemSessionInfo session = this.packagesSharedViewModel.getSession(pkgScreen);
            sessionIdFromRetryAction = session != null ? session.getSessionId() : null;
            if (sessionIdFromRetryAction == null) {
                sessionIdFromRetryAction = "";
            }
        }
        String flightsPriceToken = this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken();
        if (isPackagesSearchResultsFragmentPresent() && packageOfferId != null) {
            C78332b<Boolean> c78332b2 = this.floatingLoaderSubject;
            if (c78332b2 != null) {
                c78332b2.onNext(Boolean.FALSE);
            }
            C84086k.m264625d(C4089e1.m18680a(this.packagesSharedViewModel), null, null, new C120731(sessionIdFromRetryAction, packageOfferId, null), 3, null);
            return;
        }
        if (this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getSelectedProducts() == null) {
            return;
        }
        PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
        SelectedProducts selectedProducts = packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getSelectedProducts();
        Intrinsics.m123813h(selectedProducts, "null cannot be cast to non-null type com.expedia.packages.shared.data.SelectedProducts");
        packagesSharedViewModel.selectProducts(null, sessionIdFromRetryAction, flightsPriceToken, selectedProducts).subscribe(new C120742());
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromUDPToFlightJourneySummaryDetailsFragment(@NotNull SelectedFareData selectedFareData, String selectedId, @NotNull Toolbar toolbar) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(selectedFareData, "selectedFareData");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Bundle fragmentArguments = getFragmentArguments();
        if (fragmentArguments == null || (bundle = fragmentArguments.deepCopy()) == null) {
            bundle = new Bundle();
        }
        C33747p navController = getNavController();
        int i14 = C9869R.id.f46948x545ccdfc;
        bundle.putParcelable("FLIGHT_SELECTED_FARE", selectedFareData);
        bundle.putParcelable("toolbar", toolbar);
        bundle.putString("selectedId", selectedId);
        bundle.putString("tripType", selectedFareData.getTripType());
        Unit unit = Unit.f159932a;
        navController.m100268P(i14, bundle);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateFromUdpToPdp(@NotNull String propertyId, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
        PackagesSharedViewModel.setSession$default(packagesSharedViewModel, new MultiItemSessionInfo(sessionId, packagesSharedViewModel.getPackageType().getRawValue()), PkgScreen.HIS, false, 4, null);
        Bundle bundle = new Bundle();
        bundle.putString("hotelId", propertyId);
        getNavController().m100269Q(C9869R.id.action_packagesUdpFragment_to_packagesHotelDetailsFragment, bundle, NAV_OPTIONS_UP_TO_UDP);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToErrorScreenForPrepareCKoFailure() {
        try {
            getNavController().m100267O(C9869R.id.action_packagesUdpFragment_to_errorFragment_prepareCKo_failure);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToErrorScreenForSelectProductsFailure(PackagesErrorData errorData) {
        PackagesErrorDetails packageErrorDetails = this.packagesSharedViewModel.getPackageErrorDetails();
        if (packageErrorDetails != null) {
            PackagesErrorDetails.DefaultImpls.setErrorData$default(packageErrorDetails, PkgScreen.FSR2, null, null, errorData, 6, null);
        }
        C33747p navController = getNavController();
        Uri uri = Uri.parse(PackagesConstants.PACKAGES_ERROR_SCREEN_DEEPLINK_FLIGHTS_FLOATING_LOADER);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100272T(uri, NAV_OPTIONS_UP_TO_FSR);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToErrorScreenFromDeeplink() {
        C33747p navController = getNavController();
        Uri uri = Uri.parse(PackagesConstants.PACKAGES_ERROR_SCREEN_DEEPLINK);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100272T(uri, NAV_OPTIONS_UP_TO_SF);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToFlightResultsFromErrorScreen(@NotNull String sessionId, String priceToken, SelectedProducts selectedProducts) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (selectedProducts == null) {
            return;
        }
        getNavController().m100281d0();
        PackagesNavigationSource.DefaultImpls.navigateToNextScreen$default(this, null, sessionId, priceToken, null, selectedProducts, 9, null);
    }

    public final void navigateToFlightsDestination$project_travelocityRelease(@NotNull ResultsTemplateActions.PackagesStepIndicatorItemAction action, boolean isInbound, C33725d0 navigationOptions) {
        int i14;
        C33752u destination;
        Intrinsics.checkNotNullParameter(action, "action");
        int i15 = !isInbound ? 1 : 0;
        this.packagesSharedViewModel.getSearchHandler().setPrebundleDetailsPageShown(true);
        this.packagesSharedViewModel.setChangeFlightAction(action);
        if (navigationOptions == null) {
            navigationOptions = NAV_OPTIONS_UP_TO_PSR;
        }
        C33744n c33744nM100249A = getNavController().m100249A();
        Integer numValueOf = (c33744nM100249A == null || (destination = c33744nM100249A.getDestination()) == null) ? null : Integer.valueOf(destination.getId());
        int i16 = C9869R.id.packageHotelResultsFragment;
        if (numValueOf != null && numValueOf.intValue() == i16) {
            i14 = C9869R.id.action_packageHotelResultsFragment_to_flights_module_navigation;
        } else {
            int i17 = C9869R.id.packagesHotelDetailsFragment;
            if (numValueOf != null && numValueOf.intValue() == i17) {
                i14 = C9869R.id.action_packagesHotelDetailsFragment_to_flights_module_navigation;
            } else {
                i14 = (numValueOf != null && numValueOf.intValue() == C14424R.id.flightResultsFragment) ? C14424R.id.action_flightResultsFragment_to_flightsResultsFragment : C9869R.id.action_packageSearchResults_to_packagesFlightResultsFragment;
            }
        }
        try {
            C33747p navController = getNavController();
            Bundle bundle = new Bundle();
            bundle.putInt(FlightsConstants.LEG_NUMBER, i15);
            Unit unit = Unit.f159932a;
            navController.m100269Q(i14, bundle, navigationOptions);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToHotelDetails(@NotNull String hotelId, @NotNull String hotelName, HotelFeeType hotelFeeType, HotelTrackingInfo travelAdTrackingInfo, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        try {
            C33747p navController = getNavController();
            int i14 = C9869R.id.f46946x2163a4df;
            Bundle bundle = new Bundle();
            bundle.putString("hotelId", hotelId);
            bundle.putString(Constants.HOTEL_FILTER_HOTEL_NAME, hotelName);
            bundle.putSerializable("HotelFeeType", hotelFeeType);
            if (travelAdTrackingInfo != null) {
                bundle.putSerializable("TravelAdTrackingInfo", travelAdTrackingInfo);
            }
            if (searchOfferData != null) {
                bundle.putSerializable("SearchOfferData", searchOfferData);
            }
            Unit unit = Unit.f159932a;
            navController.m100268P(i14, bundle);
        } catch (BadParcelableException e14) {
            e14.printStackTrace();
        } catch (IllegalArgumentException e15) {
            e15.printStackTrace();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToHotelResultsFromErrorScreen(@NotNull PackageSearchParams packageSearchParams) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        this.packagesSharedViewModel.getMultiItemSessionInitializer().initiateSearchSession(packageSearchParams, true);
        getNavController().m100267O(C9869R.id.action_errorFragment_to_packageHotelResultsFragment);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToNextScreen(String dealMarker, @NotNull String sessionId, final String priceToken, String packageOfferID, @NotNull final SelectedProducts selectedProducts) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(selectedProducts, "selectedProducts");
        C78332b<Boolean> c78332b = this.floatingLoaderSubject;
        if (c78332b != null) {
            c78332b.onNext(Boolean.TRUE);
        }
        if (packageOfferID == null || packageOfferID.length() == 0 || !isPackagesSearchResultsFragmentPresent()) {
            Intrinsics.m123812g(this.packagesSharedViewModel.getSearchHandler().selectProducts(dealMarker, sessionId, priceToken, selectedProducts).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.packages.dependency.PackagesNavigationProvider.navigateToNextScreen.2
                @Override // zs3.InterfaceC88517g
                public final void accept(EGResult<MultiItemSessionData> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    C78332b<Boolean> floatingLoaderSubject = PackagesNavigationProvider.this.getFloatingLoaderSubject();
                    if (floatingLoaderSubject != null) {
                        floatingLoaderSubject.onNext(Boolean.FALSE);
                    }
                    if (!(response instanceof EGResult.Success)) {
                        PackagesNavigationProvider packagesNavigationProvider = PackagesNavigationProvider.this;
                        MultiItemSessionData data = response.getData();
                        packagesNavigationProvider.navigateFromHotelDetailsToErrorScreenOnSelectProductFailure(data != null ? data.getErrorData() : null, priceToken, selectedProducts);
                        return;
                    }
                    EGResult.Success success = (EGResult.Success) response;
                    if (((MultiItemSessionData) success.getData()).getSessionInfo() != null && Intrinsics.m123810e(((MultiItemSessionData) success.getData()).getScreen(), "UDP") && priceToken != null) {
                        PackagesNavigationProvider packagesNavigationProvider2 = PackagesNavigationProvider.this;
                        MultiItemSessionInfo sessionInfo = ((MultiItemSessionData) success.getData()).getSessionInfo();
                        String sessionId2 = sessionInfo != null ? sessionInfo.getSessionId() : null;
                        Intrinsics.m123813h(sessionId2, "null cannot be cast to non-null type kotlin.String");
                        packagesNavigationProvider2.navigateFromHotelDetailToUDP(sessionId2, priceToken);
                        return;
                    }
                    if (((MultiItemSessionData) success.getData()).getSessionInfo() != null && Intrinsics.m123810e(((MultiItemSessionData) success.getData()).getScreen(), "CSR") && priceToken != null) {
                        MultiItemSearchContext multiItemSearchContext = ((MultiItemSessionData) success.getData()).getMultiItemSearchContext();
                        if (multiItemSearchContext != null) {
                            PackagesNavigationProvider.this.navigateFromHotelDetailsToCarResults(multiItemSearchContext, ((MultiItemSessionData) success.getData()).getSessionInfo());
                            return;
                        }
                        return;
                    }
                    if (((MultiItemSessionData) success.getData()).getErrorData() != null) {
                        PackagesNavigationProvider.this.navigateFromHotelDetailsToErrorScreenOnSelectProductFailure(((MultiItemSessionData) success.getData()).getErrorData(), priceToken, selectedProducts);
                        return;
                    }
                    PackagesNavigationProvider packagesNavigationProvider3 = PackagesNavigationProvider.this;
                    MultiItemSessionInfo sessionInfo2 = ((MultiItemSessionData) success.getData()).getSessionInfo();
                    packagesNavigationProvider3.navigateFromHotelDetailsToFlightResults(sessionInfo2 != null ? sessionInfo2.getSessionId() : null, ((MultiItemSessionData) success.getData()).getJourneyContinuationID());
                }
            }));
        } else {
            C84086k.m264625d(C4089e1.m18680a(this.packagesSharedViewModel), null, null, new C120751(sessionId, packageOfferID, null), 3, null);
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToPriceSummary(@NotNull PricePresentationDialogData pricePresentationDialogData) {
        Intrinsics.checkNotNullParameter(pricePresentationDialogData, "pricePresentationDialogData");
        C33747p navController = getNavController();
        int i14 = C9869R.id.action_packagesUdpFragment_to_priceSummary;
        Bundle bundle = new Bundle();
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        bundle.putString(PackagesConstants.PACKAGES_PRICE_SUMMARY_DATA, companion.mo175549c(PricePresentationDialogData.INSTANCE.serializer(), pricePresentationDialogData));
        Unit unit = Unit.f159932a;
        navController.m100268P(i14, bundle);
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToRateDetailsFromErrorScreen(String sessionIdFromRetryAction) {
        getNavController().m100281d0();
        navigateFromResultsToRateDetails(sessionIdFromRetryAction);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource, com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToSearch() {
        Boolean boolValueOf;
        if (isPackagesSearchResultsFragmentPresent()) {
            getNavController().m100281d0();
            return;
        }
        if (!isPackagesHotelSearchFragmentPresent$project_travelocityRelease()) {
            AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(getNavController().getContext());
            if (appCompatActivityFindActivity != null) {
                appCompatActivityFindActivity.finish();
                return;
            }
            return;
        }
        String string = getApplicationContext().getString(C16389R.string.packagesSearchFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        do {
            getNavController().m100281d0();
            C33744n c33744nM100249A = getNavController().m100249A();
            Intrinsics.m123812g(c33744nM100249A);
            CharSequence charSequence = c33744nM100249A.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String();
            boolValueOf = charSequence != null ? Boolean.valueOf(charSequence.equals(string)) : null;
            Intrinsics.m123812g(boolValueOf);
        } while (!boolValueOf.booleanValue());
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToUDPForPriceSummaryRefresh(String ancillaryId, String errorString, FlightsConstants.FlightsAncillaryType type, String sessionId) {
        String flightsPriceToken = this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken();
        C33747p navController = getNavController();
        int i14 = C9869R.id.action_packagesUdpFragment_self;
        Bundle bundle = new Bundle();
        bundle.putString(FlightsConstants.FLIGHTS_ANCILLARY_ID, ancillaryId);
        bundle.putString(FlightsConstants.FLIGHTS_ANCILLARY_ERROR, errorString);
        bundle.putSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE, type);
        Unit unit = Unit.f159932a;
        navController.m100269Q(i14, bundle, NAV_OPTIONS_UP_TO_UDP_INCLUSIVE);
        if (sessionId != null) {
            this.packagesSharedViewModel.primers(sessionId, flightsPriceToken);
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToUDPFromErrorScreenForPrimersFailure() {
        String sessionId;
        MultiItemSessionInfo primersCallSessionInfo = this.packagesSharedViewModel.getPrimersCallSessionInfo();
        if (primersCallSessionInfo == null || (sessionId = primersCallSessionInfo.getSessionId()) == null) {
            sessionId = "";
        }
        String flightsPriceToken = this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken();
        C33747p navController = getNavController();
        Uri uri = Uri.parse(PackagesConstants.PACKAGES_UDP_SCREEN_DEEPLINK);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100272T(uri, NAV_OPTIONS_UP_TO_UDP_INCLUSIVE);
        this.packagesSharedViewModel.primers(sessionId, flightsPriceToken);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource, com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToWebCKO(@NotNull String checkoutButtonURI) {
        Intrinsics.checkNotNullParameter(checkoutButtonURI, "checkoutButtonURI");
        try {
            int i14 = WhenMappings.$EnumSwitchMapping$0[this.packagesSharedViewModel.getPackageSearchParams().getPackageType().ordinal()];
            if (i14 == 1) {
                C33747p navController = getNavController();
                int i15 = C9869R.id.action_packagesUdpFragment_to_packagesWebCheckoutFragment;
                Bundle bundle = new Bundle();
                bundle.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, checkoutButtonURI);
                Unit unit = Unit.f159932a;
                navController.m100268P(i15, bundle);
                return;
            }
            if (i14 == 2) {
                C33747p navController2 = getNavController();
                int i16 = C9869R.id.action_packagesCarResults_to_packagesWebCheckoutFragment;
                Bundle bundle2 = new Bundle();
                bundle2.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, checkoutButtonURI);
                Unit unit2 = Unit.f159932a;
                navController2.m100268P(i16, bundle2);
                return;
            }
            if (i14 == 3) {
                int i17 = C9869R.id.action_packagesCarResults_to_packagesWebCheckoutFragment;
                Bundle bundle3 = new Bundle();
                bundle3.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, checkoutButtonURI);
                Unit unit3 = Unit.f159932a;
                navigateSafe$default(this, i17, bundle3, null, 4, null);
                return;
            }
            if (i14 != 4) {
                return;
            }
            int i18 = C9869R.id.action_packagesCarResults_to_packagesWebCheckoutFragment;
            Bundle bundle4 = new Bundle();
            bundle4.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, checkoutButtonURI);
            Unit unit4 = Unit.f159932a;
            navigateSafe$default(this, i18, bundle4, null, 4, null);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToWebCKOFromDetailsPage(@NotNull String checkoutButtonURI) {
        Intrinsics.checkNotNullParameter(checkoutButtonURI, "checkoutButtonURI");
        try {
            C33747p navController = getNavController();
            int i14 = C9869R.id.action_packageSearchResults_to_packagesWebCheckoutFragment;
            Bundle bundle = new Bundle();
            bundle.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, checkoutButtonURI);
            Unit unit = Unit.f159932a;
            navController.m100268P(i14, bundle);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.flights.shared.navigation.FlightsNavigationSource
    public boolean navigateUp() {
        if (getStartDestinationID() != C9869R.id.packageHotelResultsFragment) {
            return super.navigateUp();
        }
        AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(getNavController().getContext());
        if (appCompatActivityFindActivity == null) {
            return true;
        }
        appCompatActivityFindActivity.finish();
        return true;
    }

    public final void popBackStacksUptoScreen(@NotNull String screenName) {
        C33752u destination;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        C33744n c33744nM100249A = getNavController().m100249A();
        if (Intrinsics.m123810e((c33744nM100249A == null || (destination = c33744nM100249A.getDestination()) == null) ? null : destination.getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), screenName)) {
            return;
        }
        while (c33744nM100249A != null && !Intrinsics.m123810e(c33744nM100249A.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), screenName) && getNavController().m100281d0()) {
            c33744nM100249A = getNavController().m100249A();
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void searchAndNavigateToFlightResults(@NotNull String sessionId, int legNumber, String journeysContinuationId, String priceToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.packagesSharedViewModel.setChangeFlightAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(legNumber, journeysContinuationId, sessionId, priceToken, EnumC59477f.f236303e, C41081x.m123629e()));
        if (m41482x9a0c9715()) {
            C33725d0 c33725d0M100072a = C33725d0.a.m100070i(new C33725d0.a(), C14424R.id.flights_module_navigation, true, false, 4, null).m100072a();
            int i14 = C14424R.id.action_flightResultsFragment_to_flightsResultsFragment;
            Bundle bundle = new Bundle();
            bundle.putInt(FlightsConstants.LEG_NUMBER, 0);
            Unit unit = Unit.f159932a;
            navigateSafe(i14, bundle, c33725d0M100072a);
            return;
        }
        if (isPackagesHotelSearchFragmentPresent$project_travelocityRelease()) {
            try {
                C33747p navController = getNavController();
                int i15 = C9869R.id.action_packagesSearchFragment_to_flights_module_navigation;
                Bundle bundle2 = new Bundle();
                bundle2.putInt(FlightsConstants.LEG_NUMBER, legNumber);
                Unit unit2 = Unit.f159932a;
                navController.m100268P(i15, bundle2);
            } catch (IllegalArgumentException e14) {
                e14.printStackTrace();
            }
        }
    }

    @Override // com.expedia.packages.shared.PackagesNavigationSource
    public void searchAndNavigateToHotelResults(String hotelId) {
        Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a("hotelId", hotelId));
        if (isPackagesHotelResultsFragmentPresent$project_travelocityRelease()) {
            navigateSafe(C9869R.id.action_packageHotelResultsFragment_self, bundleM99648b, C33725d0.a.m100070i(new C33725d0.a(), C9869R.id.packageHotelResultsFragment, true, false, 4, null).m100072a());
        } else if (isPackagesHotelSearchFragmentPresent$project_travelocityRelease()) {
            navigateSafe$default(this, C9869R.id.action_packagesSearchFragment_to_packageHotelResultsFragment, bundleM99648b, null, 4, null);
        }
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationProvider, com.expedia.bookings.androidcommon.navigation.NavigationSource
    public void setFragmentArguments(Bundle bundle) {
        this.fragmentArguments = bundle;
    }
}
