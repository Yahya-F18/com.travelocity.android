package com.expedia.hotels.main;

import android.content.res.AssetManager;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.hotels.checkout.HotelCreateTripViewModel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.map.HomeAwayMapCircleOptions;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.CameraUpdateSource;
import com.expedia.hotels.utils.HotelCalendarDirections;
import com.expedia.hotels.utils.HotelInfoManager;
import com.expedia.hotels.utils.HotelSearchManager;
import com.google.gson.C19427e;
import gs2.C30625e;
import hz2.C33416e;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;

/* compiled from: HotelPresenterViewModel.kt */
@Metadata(m122959d1 = {"\u0000÷\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0003\b \u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u009d\u0002\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\b\b\u0001\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\b\b\u0001\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020H¢\u0006\u0004\bK\u0010JJ\r\u0010L\u001a\u00020H¢\u0006\u0004\bL\u0010JJ\r\u0010M\u001a\u00020H¢\u0006\u0004\bM\u0010JJ\r\u0010N\u001a\u00020H¢\u0006\u0004\bN\u0010JR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R#\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b\u0015\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0017\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R'\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0019\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R'\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R'\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001d\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R'\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001f\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R'\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b!\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R'\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b#\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R'\u0010%\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b%\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R'\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b'\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b)\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R'\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b+\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R'\u0010-\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b-\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R'\u0010/\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b/\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R'\u00101\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b1\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R'\u00103\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b3\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R'\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b5\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R'\u00107\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b7\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R\u001a\u00109\u001a\u0002088\u0006¢\u0006\u000f\n\u0005\b9\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u001a\u0010;\u001a\u00020:8\u0006¢\u0006\u000f\n\u0005\b;\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u001a\u0010=\u001a\u00020<8\u0006¢\u0006\u000f\n\u0005\b=\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u0015\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010ß\u0001R\u001a\u0010A\u001a\u00020@8\u0006¢\u0006\u000f\n\u0005\bA\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R\u001a\u0010C\u001a\u00020B8\u0006¢\u0006\u000f\n\u0005\bC\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u001a\u0010E\u001a\u00020D8\u0006¢\u0006\u000f\n\u0005\bE\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R*\u0010ê\u0001\u001a\u00030é\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R\u001d\u0010ñ\u0001\u001a\u00030ð\u00018\u0006¢\u0006\u0010\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bñ\u0001\u0010ó\u0001R!\u0010ù\u0001\u001a\u00030ô\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001¨\u0006ú\u0001"}, m122960d2 = {"Lcom/expedia/hotels/main/HotelPresenterViewModel;", "", "Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelSearchManager", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "carnivalTracking", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "searchSuggestionRepository", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/google/gson/e;", "gson", "Lcom/expedia/analytics/legacy/AdImpressionTracking;", "adImpressionTracking", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/hotels/utils/HotelInfoManager;", "hotelInfoManager", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "localDateTimeSource", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "hotelCalendarDirections", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "permissionsCheckSource", "Lcom/expedia/hotels/utils/CameraUpdateSource;", "cameraUpdateSource", "Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "homeAwayMapCircleOptions", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "vectorToBitmapDescriptorSource", "Landroid/content/res/AssetManager;", "assetManager", "Lcom/expedia/bookings/services/IHotelServices;", "hotelServices", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "noOpAccountRefresher", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "hotelInfoToolbarViewModel", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "errorTracking", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "testingState", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Ltz2/w;", "trackingProvider", "<init>", "(Lcom/expedia/hotels/utils/HotelSearchManager;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/google/gson/e;Lcom/expedia/analytics/legacy/AdImpressionTracking;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/hotels/utils/HotelInfoManager;Lcom/expedia/bookings/utils/LocalDateTimeSource;Lcom/expedia/hotels/utils/HotelCalendarDirections;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/hotels/utils/CameraUpdateSource;Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;Landroid/content/res/AssetManager;Lcom/expedia/bookings/services/IHotelServices;Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/hotels/tracking/HotelErrorTracking;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Ltz2/w;)V", "", "initCreateTripViewModel", "()V", "trackHisWithPinnedResult", "trackPinnedSearch", "trackCreateTripError", "resumeLodgingSRPVideoAdPlayback", "Lcom/expedia/hotels/utils/HotelSearchManager;", "getHotelSearchManager", "()Lcom/expedia/hotels/utils/HotelSearchManager;", "setHotelSearchManager", "(Lcom/expedia/hotels/utils/HotelSearchManager;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "getCarnivalTracking", "()Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "setCarnivalTracking", "(Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;)V", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "getSearchSuggestionRepository", "()Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "setSearchSuggestionRepository", "(Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;)V", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "getSuggestionServices", "()Lcom/expedia/bookings/services/ISuggestionV4Services;", "setSuggestionServices", "(Lcom/expedia/bookings/services/ISuggestionV4Services;)V", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "setBrandNameSource", "(Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFetchResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "setFetchResources", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "setPointOfSaleSource", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "setSystemEventLogger", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lcom/google/gson/e;", "getGson", "()Lcom/google/gson/e;", "setGson", "(Lcom/google/gson/e;)V", "Lcom/expedia/analytics/legacy/AdImpressionTracking;", "getAdImpressionTracking", "()Lcom/expedia/analytics/legacy/AdImpressionTracking;", "setAdImpressionTracking", "(Lcom/expedia/analytics/legacy/AdImpressionTracking;)V", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Lcom/expedia/hotels/utils/HotelInfoManager;", "getHotelInfoManager", "()Lcom/expedia/hotels/utils/HotelInfoManager;", "setHotelInfoManager", "(Lcom/expedia/hotels/utils/HotelInfoManager;)V", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "getLocalDateTimeSource", "()Lcom/expedia/bookings/utils/LocalDateTimeSource;", "setLocalDateTimeSource", "(Lcom/expedia/bookings/utils/LocalDateTimeSource;)V", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "getHotelCalendarDirections", "()Lcom/expedia/hotels/utils/HotelCalendarDirections;", "setHotelCalendarDirections", "(Lcom/expedia/hotels/utils/HotelCalendarDirections;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "setPosInfoProvider", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "setNamedDrawableFinder", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "getPermissionsCheckSource", "()Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "setPermissionsCheckSource", "(Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)V", "Lcom/expedia/hotels/utils/CameraUpdateSource;", "getCameraUpdateSource", "()Lcom/expedia/hotels/utils/CameraUpdateSource;", "setCameraUpdateSource", "(Lcom/expedia/hotels/utils/CameraUpdateSource;)V", "Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "getHomeAwayMapCircleOptions", "()Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "setHomeAwayMapCircleOptions", "(Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;)V", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "getVectorToBitmapDescriptorSource", "()Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "setVectorToBitmapDescriptorSource", "(Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;)V", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "Lcom/expedia/bookings/services/IHotelServices;", "getHotelServices", "()Lcom/expedia/bookings/services/IHotelServices;", "setHotelServices", "(Lcom/expedia/bookings/services/IHotelServices;)V", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "getNoOpAccountRefresher", "()Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "setNoOpAccountRefresher", "(Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;)V", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "getHotelInfoToolbarViewModel", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "getTestingState", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "getNavUtils", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Ltz2/w;", "getTrackingProvider", "()Ltz2/w;", "Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "createTripViewModel", "Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "getCreateTripViewModel", "()Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "setCreateTripViewModel", "(Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;)V", "", "isSRPToPDPExperienceVariant", "Z", "()Z", "Lvj0/d;", "egSignalProvider$delegate", "Lkotlin/Lazy;", "getEgSignalProvider", "()Lvj0/d;", "egSignalProvider", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelPresenterViewModel {
    public static final int $stable = 8;

    @NotNull
    private ABTestEvaluator abTestEvaluator;

    @NotNull
    private AdImpressionTracking adImpressionTracking;

    @NotNull
    private AssetManager assetManager;

    @NotNull
    private BrandNameSource brandNameSource;

    @NotNull
    private CameraUpdateSource cameraUpdateSource;

    @NotNull
    private CarnivalTracking carnivalTracking;
    public HotelCreateTripViewModel createTripViewModel;

    /* renamed from: egSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy egSignalProvider;

    @NotNull
    private final HotelErrorTracking errorTracking;

    @NotNull
    private IFetchResources fetchResources;

    @NotNull
    private C19427e gson;

    @NotNull
    private HomeAwayMapCircleOptions homeAwayMapCircleOptions;

    @NotNull
    private HotelCalendarDirections hotelCalendarDirections;

    @NotNull
    private HotelInfoManager hotelInfoManager;

    @NotNull
    private final HotelInfoToolbarViewModel hotelInfoToolbarViewModel;

    @NotNull
    private final HotelLauncher hotelLauncher;

    @NotNull
    private HotelSearchManager hotelSearchManager;

    @NotNull
    private IHotelServices hotelServices;

    @NotNull
    private final HotelTracking hotelTracking;
    private final boolean isSRPToPDPExperienceVariant;

    @NotNull
    private LocalDateTimeSource localDateTimeSource;

    @NotNull
    private NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private INoOpAccountRefresher noOpAccountRefresher;

    @NotNull
    private PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private PointOfSaleSource pointOfSaleSource;

    @NotNull
    private IPOSInfoProvider posInfoProvider;

    @NotNull
    private SearchSuggestionRepository searchSuggestionRepository;

    @NotNull
    private StringSource stringSource;

    @NotNull
    private ISuggestionV4Services suggestionServices;

    @NotNull
    private SystemEventLogger systemEventLogger;

    @NotNull
    private final AppTestingStateSource testingState;

    @NotNull
    private TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC74591w trackingProvider;

    @NotNull
    private UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private IUserStateManager userStateManager;

    @NotNull
    private VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource;

    public HotelPresenterViewModel(@NotNull HotelSearchManager hotelSearchManager, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator, @NotNull CarnivalTracking carnivalTracking, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull ISuggestionV4Services suggestionServices, @NotNull BrandNameSource brandNameSource, @NotNull StringSource stringSource, @NotNull IFetchResources fetchResources, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull SystemEventLogger systemEventLogger, @NotNull C19427e gson, @NotNull AdImpressionTracking adImpressionTracking, @NotNull IUserStateManager userStateManager, @NotNull HotelInfoManager hotelInfoManager, @NotNull LocalDateTimeSource localDateTimeSource, @NotNull HotelCalendarDirections hotelCalendarDirections, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IPOSInfoProvider posInfoProvider, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull CameraUpdateSource cameraUpdateSource, @NotNull HomeAwayMapCircleOptions homeAwayMapCircleOptions, @NotNull VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, @NotNull AssetManager assetManager, @NotNull IHotelServices hotelServices, @NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull HotelTracking hotelTracking, @NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel, @NotNull HotelLauncher hotelLauncher, @NotNull HotelErrorTracking errorTracking, @NotNull AppTestingStateSource testingState, @NotNull INavUtilsWrapper navUtils, @NotNull InterfaceC74591w trackingProvider) {
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(adImpressionTracking, "adImpressionTracking");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(hotelInfoManager, "hotelInfoManager");
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        Intrinsics.checkNotNullParameter(hotelCalendarDirections, "hotelCalendarDirections");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(cameraUpdateSource, "cameraUpdateSource");
        Intrinsics.checkNotNullParameter(homeAwayMapCircleOptions, "homeAwayMapCircleOptions");
        Intrinsics.checkNotNullParameter(vectorToBitmapDescriptorSource, "vectorToBitmapDescriptorSource");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(hotelServices, "hotelServices");
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "hotelInfoToolbarViewModel");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        Intrinsics.checkNotNullParameter(testingState, "testingState");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        this.hotelSearchManager = hotelSearchManager;
        this.abTestEvaluator = abTestEvaluator;
        this.tnLEvaluator = tnLEvaluator;
        this.carnivalTracking = carnivalTracking;
        this.searchSuggestionRepository = searchSuggestionRepository;
        this.suggestionServices = suggestionServices;
        this.brandNameSource = brandNameSource;
        this.stringSource = stringSource;
        this.fetchResources = fetchResources;
        this.pointOfSaleSource = pointOfSaleSource;
        this.systemEventLogger = systemEventLogger;
        this.gson = gson;
        this.adImpressionTracking = adImpressionTracking;
        this.userStateManager = userStateManager;
        this.hotelInfoManager = hotelInfoManager;
        this.localDateTimeSource = localDateTimeSource;
        this.hotelCalendarDirections = hotelCalendarDirections;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.posInfoProvider = posInfoProvider;
        this.namedDrawableFinder = namedDrawableFinder;
        this.permissionsCheckSource = permissionsCheckSource;
        this.cameraUpdateSource = cameraUpdateSource;
        this.homeAwayMapCircleOptions = homeAwayMapCircleOptions;
        this.vectorToBitmapDescriptorSource = vectorToBitmapDescriptorSource;
        this.assetManager = assetManager;
        this.hotelServices = hotelServices;
        this.noOpAccountRefresher = noOpAccountRefresher;
        this.hotelTracking = hotelTracking;
        this.hotelInfoToolbarViewModel = hotelInfoToolbarViewModel;
        this.hotelLauncher = hotelLauncher;
        this.errorTracking = errorTracking;
        this.testingState = testingState;
        this.navUtils = navUtils;
        this.trackingProvider = trackingProvider;
        this.isSRPToPDPExperienceVariant = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.SRP_TO_PDP_NAVIGATION_EXPERIENCE, false, 2, null);
        this.egSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.main.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelPresenterViewModel.egSignalProvider_delegate$lambda$0();
            }
        });
        initCreateTripViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d egSignalProvider_delegate$lambda$0() {
        return C33416e.f126056a.m99023f();
    }

    private final InterfaceC77835d getEgSignalProvider() {
        return (InterfaceC77835d) this.egSignalProvider.getValue();
    }

    private final void initCreateTripViewModel() {
        setCreateTripViewModel(new HotelCreateTripViewModel(this.hotelServices));
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final AdImpressionTracking getAdImpressionTracking() {
        return this.adImpressionTracking;
    }

    @NotNull
    public final AssetManager getAssetManager() {
        return this.assetManager;
    }

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        return this.brandNameSource;
    }

    @NotNull
    public final CameraUpdateSource getCameraUpdateSource() {
        return this.cameraUpdateSource;
    }

    @NotNull
    public final CarnivalTracking getCarnivalTracking() {
        return this.carnivalTracking;
    }

    @NotNull
    public final HotelCreateTripViewModel getCreateTripViewModel() {
        HotelCreateTripViewModel hotelCreateTripViewModel = this.createTripViewModel;
        if (hotelCreateTripViewModel != null) {
            return hotelCreateTripViewModel;
        }
        Intrinsics.m123828w("createTripViewModel");
        return null;
    }

    @NotNull
    public final IFetchResources getFetchResources() {
        return this.fetchResources;
    }

    @NotNull
    public final C19427e getGson() {
        return this.gson;
    }

    @NotNull
    public final HomeAwayMapCircleOptions getHomeAwayMapCircleOptions() {
        return this.homeAwayMapCircleOptions;
    }

    @NotNull
    public final HotelCalendarDirections getHotelCalendarDirections() {
        return this.hotelCalendarDirections;
    }

    @NotNull
    public final HotelInfoManager getHotelInfoManager() {
        return this.hotelInfoManager;
    }

    @NotNull
    public final HotelInfoToolbarViewModel getHotelInfoToolbarViewModel() {
        return this.hotelInfoToolbarViewModel;
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        return this.hotelLauncher;
    }

    @NotNull
    public final HotelSearchManager getHotelSearchManager() {
        return this.hotelSearchManager;
    }

    @NotNull
    public final IHotelServices getHotelServices() {
        return this.hotelServices;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @NotNull
    public final LocalDateTimeSource getLocalDateTimeSource() {
        return this.localDateTimeSource;
    }

    @NotNull
    public final NamedDrawableFinder getNamedDrawableFinder() {
        return this.namedDrawableFinder;
    }

    @NotNull
    public final INavUtilsWrapper getNavUtils() {
        return this.navUtils;
    }

    @NotNull
    public final INoOpAccountRefresher getNoOpAccountRefresher() {
        return this.noOpAccountRefresher;
    }

    @NotNull
    public final PermissionsCheckSource getPermissionsCheckSource() {
        return this.permissionsCheckSource;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoProvider() {
        return this.posInfoProvider;
    }

    @NotNull
    public final SearchSuggestionRepository getSearchSuggestionRepository() {
        return this.searchSuggestionRepository;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final ISuggestionV4Services getSuggestionServices() {
        return this.suggestionServices;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @NotNull
    public final AppTestingStateSource getTestingState() {
        return this.testingState;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final InterfaceC74591w getTrackingProvider() {
        return this.trackingProvider;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @NotNull
    public final IUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    public final VectorToBitmapDescriptorSource getVectorToBitmapDescriptorSource() {
        return this.vectorToBitmapDescriptorSource;
    }

    /* renamed from: isSRPToPDPExperienceVariant, reason: from getter */
    public final boolean getIsSRPToPDPExperienceVariant() {
        return this.isSRPToPDPExperienceVariant;
    }

    public final void resumeLodgingSRPVideoAdPlayback() {
        getEgSignalProvider().publish(new C30625e());
    }

    public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
        Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
        this.abTestEvaluator = aBTestEvaluator;
    }

    public final void setAdImpressionTracking(@NotNull AdImpressionTracking adImpressionTracking) {
        Intrinsics.checkNotNullParameter(adImpressionTracking, "<set-?>");
        this.adImpressionTracking = adImpressionTracking;
    }

    public final void setAssetManager(@NotNull AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }

    public final void setBrandNameSource(@NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(brandNameSource, "<set-?>");
        this.brandNameSource = brandNameSource;
    }

    public final void setCameraUpdateSource(@NotNull CameraUpdateSource cameraUpdateSource) {
        Intrinsics.checkNotNullParameter(cameraUpdateSource, "<set-?>");
        this.cameraUpdateSource = cameraUpdateSource;
    }

    public final void setCarnivalTracking(@NotNull CarnivalTracking carnivalTracking) {
        Intrinsics.checkNotNullParameter(carnivalTracking, "<set-?>");
        this.carnivalTracking = carnivalTracking;
    }

    public final void setCreateTripViewModel(@NotNull HotelCreateTripViewModel hotelCreateTripViewModel) {
        Intrinsics.checkNotNullParameter(hotelCreateTripViewModel, "<set-?>");
        this.createTripViewModel = hotelCreateTripViewModel;
    }

    public final void setFetchResources(@NotNull IFetchResources iFetchResources) {
        Intrinsics.checkNotNullParameter(iFetchResources, "<set-?>");
        this.fetchResources = iFetchResources;
    }

    public final void setGson(@NotNull C19427e c19427e) {
        Intrinsics.checkNotNullParameter(c19427e, "<set-?>");
        this.gson = c19427e;
    }

    public final void setHomeAwayMapCircleOptions(@NotNull HomeAwayMapCircleOptions homeAwayMapCircleOptions) {
        Intrinsics.checkNotNullParameter(homeAwayMapCircleOptions, "<set-?>");
        this.homeAwayMapCircleOptions = homeAwayMapCircleOptions;
    }

    public final void setHotelCalendarDirections(@NotNull HotelCalendarDirections hotelCalendarDirections) {
        Intrinsics.checkNotNullParameter(hotelCalendarDirections, "<set-?>");
        this.hotelCalendarDirections = hotelCalendarDirections;
    }

    public final void setHotelInfoManager(@NotNull HotelInfoManager hotelInfoManager) {
        Intrinsics.checkNotNullParameter(hotelInfoManager, "<set-?>");
        this.hotelInfoManager = hotelInfoManager;
    }

    public final void setHotelSearchManager(@NotNull HotelSearchManager hotelSearchManager) {
        Intrinsics.checkNotNullParameter(hotelSearchManager, "<set-?>");
        this.hotelSearchManager = hotelSearchManager;
    }

    public final void setHotelServices(@NotNull IHotelServices iHotelServices) {
        Intrinsics.checkNotNullParameter(iHotelServices, "<set-?>");
        this.hotelServices = iHotelServices;
    }

    public final void setLocalDateTimeSource(@NotNull LocalDateTimeSource localDateTimeSource) {
        Intrinsics.checkNotNullParameter(localDateTimeSource, "<set-?>");
        this.localDateTimeSource = localDateTimeSource;
    }

    public final void setNamedDrawableFinder(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "<set-?>");
        this.namedDrawableFinder = namedDrawableFinder;
    }

    public final void setNoOpAccountRefresher(@NotNull INoOpAccountRefresher iNoOpAccountRefresher) {
        Intrinsics.checkNotNullParameter(iNoOpAccountRefresher, "<set-?>");
        this.noOpAccountRefresher = iNoOpAccountRefresher;
    }

    public final void setPermissionsCheckSource(@NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "<set-?>");
        this.permissionsCheckSource = permissionsCheckSource;
    }

    public final void setPointOfSaleSource(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "<set-?>");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    public final void setPosInfoProvider(@NotNull IPOSInfoProvider iPOSInfoProvider) {
        Intrinsics.checkNotNullParameter(iPOSInfoProvider, "<set-?>");
        this.posInfoProvider = iPOSInfoProvider;
    }

    public final void setSearchSuggestionRepository(@NotNull SearchSuggestionRepository searchSuggestionRepository) {
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "<set-?>");
        this.searchSuggestionRepository = searchSuggestionRepository;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setSuggestionServices(@NotNull ISuggestionV4Services iSuggestionV4Services) {
        Intrinsics.checkNotNullParameter(iSuggestionV4Services, "<set-?>");
        this.suggestionServices = iSuggestionV4Services;
    }

    public final void setSystemEventLogger(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "<set-?>");
        this.systemEventLogger = systemEventLogger;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setUserLoginStateChangeListener(@NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "<set-?>");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public final void setUserStateManager(@NotNull IUserStateManager iUserStateManager) {
        Intrinsics.checkNotNullParameter(iUserStateManager, "<set-?>");
        this.userStateManager = iUserStateManager;
    }

    public final void setVectorToBitmapDescriptorSource(@NotNull VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource) {
        Intrinsics.checkNotNullParameter(vectorToBitmapDescriptorSource, "<set-?>");
        this.vectorToBitmapDescriptorSource = vectorToBitmapDescriptorSource;
    }

    public final void trackCreateTripError() {
        this.errorTracking.trackHotelDetailError(HotelErrorTrackingConstantsKt.CREATE_TRIP_ERROR_LINK_NAME);
    }

    public final void trackHisWithPinnedResult() {
        this.hotelTracking.trackHisWithPinnedResult();
    }

    public final void trackPinnedSearch() {
        this.hotelTracking.trackPinnedSearch();
    }
}
