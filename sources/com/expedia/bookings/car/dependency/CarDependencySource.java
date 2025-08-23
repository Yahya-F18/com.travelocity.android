package com.expedia.bookings.car.dependency;

import android.location.Location;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.car.tracking.CarTracking;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationActivityLauncher;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.cars.analytics.CarsOmnitureTracking;
import com.expedia.cars.search.recentSearch.RecentCarSearchRepository;
import com.expedia.cars.search.tracking.FareFinderTracking;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: CarDependencySource.kt */
@Metadata(m122959d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bE\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0002\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?\u0012\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0010\u0010M\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\bY\u0010ZJ\u0016\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b]\u0010^J\u0010\u0010_\u001a\u00020\u001dHÆ\u0003¢\u0006\u0004\b_\u0010`J\u0010\u0010a\u001a\u00020\u001fHÆ\u0003¢\u0006\u0004\ba\u0010bJ\u0010\u0010c\u001a\u00020!HÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0010\u0010e\u001a\u00020#HÆ\u0003¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020%HÆ\u0003¢\u0006\u0004\bg\u0010hJ\u0010\u0010i\u001a\u00020'HÆ\u0003¢\u0006\u0004\bi\u0010jJ\u0010\u0010k\u001a\u00020)HÆ\u0003¢\u0006\u0004\bk\u0010lJ\u0010\u0010m\u001a\u00020+HÆ\u0003¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020-HÆ\u0003¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u00020/HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u000201HÆ\u0003¢\u0006\u0004\bs\u0010tJ\u0010\u0010u\u001a\u000203HÆ\u0003¢\u0006\u0004\bu\u0010vJ\u0010\u0010w\u001a\u000205HÆ\u0003¢\u0006\u0004\bw\u0010xJ\u0010\u0010y\u001a\u000207HÆ\u0003¢\u0006\u0004\by\u0010zJ\u0010\u0010{\u001a\u000209HÆ\u0003¢\u0006\u0004\b{\u0010|J\u0010\u0010}\u001a\u00020;HÆ\u0003¢\u0006\u0004\b}\u0010~J\u0011\u0010\u007f\u001a\u00020=HÆ\u0003¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0013\u0010\u0081\u0001\u001a\u00020?HÆ\u0003¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0013\u0010\u0083\u0001\u001a\u00020AHÆ\u0003¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JÙ\u0002\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00108\u001a\u0002072\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010@\u001a\u00020?2\b\b\u0002\u0010B\u001a\u00020AHÆ\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0014\u0010\u0088\u0001\u001a\u00030\u0087\u0001HÖ\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0014\u0010\u008b\u0001\u001a\u00030\u008a\u0001HÖ\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001f\u0010\u008f\u0001\u001a\u00030\u008e\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010FR\u0019\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010HR\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010JR&\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\t\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010L\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u000b\u0010\u009b\u0001\u001a\u0005\b\u009c\u0001\u0010NR\u0019\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000e\n\u0005\b\r\u0010\u009d\u0001\u001a\u0005\b\u009e\u0001\u0010PR\u0019\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u000f\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010RR\u0019\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\u000e\n\u0005\b\u0011\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010TR\u0019\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\u000e\n\u0005\b\u0013\u0010£\u0001\u001a\u0005\b¤\u0001\u0010VR\u0019\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010¥\u0001\u001a\u0005\b¦\u0001\u0010XR\u0019\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010§\u0001\u001a\u0005\b¨\u0001\u0010ZR\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010©\u0001\u001a\u0005\bª\u0001\u0010\\R\u0019\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\u000e\n\u0005\b\u001c\u0010«\u0001\u001a\u0005\b¬\u0001\u0010^R\u0019\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\u000e\n\u0005\b\u001e\u0010\u00ad\u0001\u001a\u0005\b®\u0001\u0010`R\u0019\u0010 \u001a\u00020\u001f8\u0006¢\u0006\u000e\n\u0005\b \u0010¯\u0001\u001a\u0005\b°\u0001\u0010bR\u0019\u0010\"\u001a\u00020!8\u0006¢\u0006\u000e\n\u0005\b\"\u0010±\u0001\u001a\u0005\b²\u0001\u0010dR\u0019\u0010$\u001a\u00020#8\u0006¢\u0006\u000e\n\u0005\b$\u0010³\u0001\u001a\u0005\b´\u0001\u0010fR\u0019\u0010&\u001a\u00020%8\u0006¢\u0006\u000e\n\u0005\b&\u0010µ\u0001\u001a\u0005\b¶\u0001\u0010hR\u0019\u0010(\u001a\u00020'8\u0006¢\u0006\u000e\n\u0005\b(\u0010·\u0001\u001a\u0005\b¸\u0001\u0010jR\u0019\u0010*\u001a\u00020)8\u0006¢\u0006\u000e\n\u0005\b*\u0010¹\u0001\u001a\u0005\bº\u0001\u0010lR\u0019\u0010,\u001a\u00020+8\u0006¢\u0006\u000e\n\u0005\b,\u0010»\u0001\u001a\u0005\b¼\u0001\u0010nR\u0019\u0010.\u001a\u00020-8\u0006¢\u0006\u000e\n\u0005\b.\u0010½\u0001\u001a\u0005\b¾\u0001\u0010pR\u0019\u00100\u001a\u00020/8\u0006¢\u0006\u000e\n\u0005\b0\u0010¿\u0001\u001a\u0005\bÀ\u0001\u0010rR\u0019\u00102\u001a\u0002018\u0006¢\u0006\u000e\n\u0005\b2\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010tR\u0019\u00104\u001a\u0002038\u0006¢\u0006\u000e\n\u0005\b4\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u0010vR\u0019\u00106\u001a\u0002058\u0006¢\u0006\u000e\n\u0005\b6\u0010Å\u0001\u001a\u0005\bÆ\u0001\u0010xR\u0019\u00108\u001a\u0002078\u0006¢\u0006\u000e\n\u0005\b8\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010zR\u0019\u0010:\u001a\u0002098\u0006¢\u0006\u000e\n\u0005\b:\u0010É\u0001\u001a\u0005\bÊ\u0001\u0010|R\u0019\u0010<\u001a\u00020;8\u0006¢\u0006\u000e\n\u0005\b<\u0010Ë\u0001\u001a\u0005\bÌ\u0001\u0010~R\u001a\u0010>\u001a\u00020=8\u0006¢\u0006\u000f\n\u0005\b>\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010\u0080\u0001R\u001a\u0010@\u001a\u00020?8\u0006¢\u0006\u000f\n\u0005\b@\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010\u0082\u0001R\u001a\u0010B\u001a\u00020A8\u0006¢\u0006\u000f\n\u0005\bB\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010\u0084\u0001¨\u0006Ó\u0001"}, m122960d2 = {"Lcom/expedia/bookings/car/dependency/CarDependencySource;", "", "Lcom/expedia/bookings/car/tracking/CarTracking;", "carTracking", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSale", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "noOpAccountRefresher", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/analytics/legacy/LoggingProvider;", "loggingProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "htmlTools", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionUtils", "Lws3/q;", "Landroid/location/Location;", "locationObservable", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "inMemoryItins", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;", "itinConfirmationActivityLauncher", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/vm/WebViewConfirmationUtils;", "webViewConfirmationUtils", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "firebaseLogger", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "carsIntentProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "recentCarSearchRepository", "Lcom/expedia/cars/analytics/CarsOmnitureTracking;", "carsOmnitureTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/cars/search/tracking/FareFinderTracking;", "fareFinderTracking", "<init>", "(Lcom/expedia/bookings/car/tracking/CarTracking;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lws3/q;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/car/utils/CarsIntentProvider;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;Lcom/expedia/cars/analytics/CarsOmnitureTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/cars/search/tracking/FareFinderTracking;)V", "component1", "()Lcom/expedia/bookings/car/tracking/CarTracking;", "component2", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "component3", "()Lcom/expedia/account/user/IUserStateManager;", "component4", "()Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "component5", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "component6", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "component7", "()Lcom/expedia/analytics/legacy/LoggingProvider;", "component8", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "component9", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "component10", "()Lcom/expedia/bookings/services/ISuggestionV4Services;", "component11", "()Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "component12", "()Lws3/q;", "component13", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "component14", "()Lcom/expedia/bookings/utils/DateTimeSource;", "component15", "()Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "component16", "()Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;", "component17", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "component18", "()Lcom/expedia/vm/WebViewConfirmationUtils;", "component19", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "component20", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "component21", "()Lcom/expedia/bookings/features/FeatureSource;", "component22", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "component23", "()Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "component24", "()Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "component25", "()Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "component26", "()Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "component27", "()Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "component28", "()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "component29", "()Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "component30", "()Lcom/expedia/cars/analytics/CarsOmnitureTracking;", "component31", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "component32", "()Lcom/expedia/cars/search/tracking/FareFinderTracking;", "copy", "(Lcom/expedia/bookings/car/tracking/CarTracking;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lws3/q;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/car/utils/CarsIntentProvider;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;Lcom/expedia/cars/analytics/CarsOmnitureTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/cars/search/tracking/FareFinderTracking;)Lcom/expedia/bookings/car/dependency/CarDependencySource;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/car/tracking/CarTracking;", "getCarTracking", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSale", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "getNoOpAccountRefresher", "setNoOpAccountRefresher", "(Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "getWebViewHeaderProvider", "Lcom/expedia/analytics/legacy/LoggingProvider;", "getLoggingProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "getHtmlTools", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "getSuggestionServices", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "getSuggestionUtils", "Lws3/q;", "getLocationObservable", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFetchResources", "Lcom/expedia/bookings/utils/DateTimeSource;", "getDateTimeSource", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "getInMemoryItins", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;", "getItinConfirmationActivityLauncher", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "Lcom/expedia/vm/WebViewConfirmationUtils;", "getWebViewConfirmationUtils", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndpointProviderInterface", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "getAppTestingStateSource", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "getUdsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "getCalendarTracking", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "getFirebaseLogger", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "getCarsIntentProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "getRemoteLogger", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "getWebCheckoutCookieManager", "Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "getRecentCarSearchRepository", "Lcom/expedia/cars/analytics/CarsOmnitureTracking;", "getCarsOmnitureTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "Lcom/expedia/cars/search/tracking/FareFinderTracking;", "getFareFinderTracking", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarDependencySource {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final CalendarTracking calendarTracking;

    @NotNull
    private final CarTracking carTracking;

    @NotNull
    private final CarsIntentProvider carsIntentProvider;

    @NotNull
    private final CarsOmnitureTracking carsOmnitureTracking;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    @NotNull
    private final FareFinderTracking fareFinderTracking;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final FirebaseCrashlyticsLogger firebaseLogger;

    @NotNull
    private final IHtmlCompat htmlTools;

    @NotNull
    private final InMemoryItins inMemoryItins;

    @NotNull
    private final ItinConfirmationActivityLauncher itinConfirmationActivityLauncher;

    @NotNull
    private final AbstractC80849q<Location> locationObservable;

    @NotNull
    private final LoggingProvider loggingProvider;

    @NotNull
    private INoOpAccountRefresher noOpAccountRefresher;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final RecentCarSearchRepository recentCarSearchRepository;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final ISuggestionV4Services suggestionServices;

    @NotNull
    private final ISuggestionV4Utils suggestionUtils;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final WebCheckoutCookieManager webCheckoutCookieManager;

    @NotNull
    private final WebViewConfirmationUtils webViewConfirmationUtils;

    @NotNull
    private final WebViewHeaderProvider webViewHeaderProvider;

    public CarDependencySource(@NotNull CarTracking carTracking, @NotNull PointOfSaleSource pointOfSale, @NotNull IUserStateManager userStateManager, @NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull ABTestEvaluator abTestEvaluator, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull LoggingProvider loggingProvider, @NotNull IHtmlCompat htmlTools, @NotNull StringSource stringSource, @NotNull ISuggestionV4Services suggestionServices, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull AbstractC80849q<Location> locationObservable, @NotNull IFetchResources fetchResources, @NotNull DateTimeSource dateTimeSource, @NotNull InMemoryItins inMemoryItins, @NotNull ItinConfirmationActivityLauncher itinConfirmationActivityLauncher, @NotNull IPOSInfoProvider posInfoProvider, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull FeatureSource featureSource, @NotNull AppTestingStateSource appTestingStateSource, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, @NotNull FirebaseCrashlyticsLogger firebaseLogger, @NotNull CarsIntentProvider carsIntentProvider, @NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager, @NotNull RecentCarSearchRepository recentCarSearchRepository, @NotNull CarsOmnitureTracking carsOmnitureTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull FareFinderTracking fareFinderTracking) {
        Intrinsics.checkNotNullParameter(carTracking, "carTracking");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(htmlTools, "htmlTools");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(locationObservable, "locationObservable");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(itinConfirmationActivityLauncher, "itinConfirmationActivityLauncher");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(firebaseLogger, "firebaseLogger");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        Intrinsics.checkNotNullParameter(recentCarSearchRepository, "recentCarSearchRepository");
        Intrinsics.checkNotNullParameter(carsOmnitureTracking, "carsOmnitureTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(fareFinderTracking, "fareFinderTracking");
        this.carTracking = carTracking;
        this.pointOfSale = pointOfSale;
        this.userStateManager = userStateManager;
        this.noOpAccountRefresher = noOpAccountRefresher;
        this.abTestEvaluator = abTestEvaluator;
        this.webViewHeaderProvider = webViewHeaderProvider;
        this.loggingProvider = loggingProvider;
        this.htmlTools = htmlTools;
        this.stringSource = stringSource;
        this.suggestionServices = suggestionServices;
        this.suggestionUtils = suggestionUtils;
        this.locationObservable = locationObservable;
        this.fetchResources = fetchResources;
        this.dateTimeSource = dateTimeSource;
        this.inMemoryItins = inMemoryItins;
        this.itinConfirmationActivityLauncher = itinConfirmationActivityLauncher;
        this.posInfoProvider = posInfoProvider;
        this.webViewConfirmationUtils = webViewConfirmationUtils;
        this.endpointProviderInterface = endpointProviderInterface;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.featureSource = featureSource;
        this.appTestingStateSource = appTestingStateSource;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.calendarTracking = calendarTracking;
        this.firebaseLogger = firebaseLogger;
        this.carsIntentProvider = carsIntentProvider;
        this.remoteLogger = remoteLogger;
        this.webCheckoutCookieManager = webCheckoutCookieManager;
        this.recentCarSearchRepository = recentCarSearchRepository;
        this.carsOmnitureTracking = carsOmnitureTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.fareFinderTracking = fareFinderTracking;
    }

    public static /* synthetic */ CarDependencySource copy$default(CarDependencySource carDependencySource, CarTracking carTracking, PointOfSaleSource pointOfSaleSource, IUserStateManager iUserStateManager, INoOpAccountRefresher iNoOpAccountRefresher, ABTestEvaluator aBTestEvaluator, WebViewHeaderProvider webViewHeaderProvider, LoggingProvider loggingProvider, IHtmlCompat iHtmlCompat, StringSource stringSource, ISuggestionV4Services iSuggestionV4Services, ISuggestionV4Utils iSuggestionV4Utils, AbstractC80849q abstractC80849q, IFetchResources iFetchResources, DateTimeSource dateTimeSource, InMemoryItins inMemoryItins, ItinConfirmationActivityLauncher itinConfirmationActivityLauncher, IPOSInfoProvider iPOSInfoProvider, WebViewConfirmationUtils webViewConfirmationUtils, EndpointProviderInterface endpointProviderInterface, UserLoginStateChangeListener userLoginStateChangeListener, FeatureSource featureSource, AppTestingStateSource appTestingStateSource, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, CarsIntentProvider carsIntentProvider, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager, RecentCarSearchRepository recentCarSearchRepository, CarsOmnitureTracking carsOmnitureTracking, TnLEvaluator tnLEvaluator, FareFinderTracking fareFinderTracking, int i14, Object obj) {
        FareFinderTracking fareFinderTracking2;
        TnLEvaluator tnLEvaluator2;
        ItinConfirmationActivityLauncher itinConfirmationActivityLauncher2;
        IPOSInfoProvider iPOSInfoProvider2;
        WebViewConfirmationUtils webViewConfirmationUtils2;
        EndpointProviderInterface endpointProviderInterface2;
        UserLoginStateChangeListener userLoginStateChangeListener2;
        FeatureSource featureSource2;
        AppTestingStateSource appTestingStateSource2;
        UDSDatePickerFactory uDSDatePickerFactory2;
        CalendarTracking calendarTracking2;
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger2;
        CarsIntentProvider carsIntentProvider2;
        RemoteLogger remoteLogger2;
        WebCheckoutCookieManager webCheckoutCookieManager2;
        RecentCarSearchRepository recentCarSearchRepository2;
        CarsOmnitureTracking carsOmnitureTracking2;
        InMemoryItins inMemoryItins2;
        PointOfSaleSource pointOfSaleSource2;
        IUserStateManager iUserStateManager2;
        INoOpAccountRefresher iNoOpAccountRefresher2;
        ABTestEvaluator aBTestEvaluator2;
        WebViewHeaderProvider webViewHeaderProvider2;
        LoggingProvider loggingProvider2;
        IHtmlCompat iHtmlCompat2;
        StringSource stringSource2;
        ISuggestionV4Services iSuggestionV4Services2;
        ISuggestionV4Utils iSuggestionV4Utils2;
        AbstractC80849q abstractC80849q2;
        IFetchResources iFetchResources2;
        DateTimeSource dateTimeSource2;
        CarTracking carTracking2 = (i14 & 1) != 0 ? carDependencySource.carTracking : carTracking;
        PointOfSaleSource pointOfSaleSource3 = (i14 & 2) != 0 ? carDependencySource.pointOfSale : pointOfSaleSource;
        IUserStateManager iUserStateManager3 = (i14 & 4) != 0 ? carDependencySource.userStateManager : iUserStateManager;
        INoOpAccountRefresher iNoOpAccountRefresher3 = (i14 & 8) != 0 ? carDependencySource.noOpAccountRefresher : iNoOpAccountRefresher;
        ABTestEvaluator aBTestEvaluator3 = (i14 & 16) != 0 ? carDependencySource.abTestEvaluator : aBTestEvaluator;
        WebViewHeaderProvider webViewHeaderProvider3 = (i14 & 32) != 0 ? carDependencySource.webViewHeaderProvider : webViewHeaderProvider;
        LoggingProvider loggingProvider3 = (i14 & 64) != 0 ? carDependencySource.loggingProvider : loggingProvider;
        IHtmlCompat iHtmlCompat3 = (i14 & 128) != 0 ? carDependencySource.htmlTools : iHtmlCompat;
        StringSource stringSource3 = (i14 & 256) != 0 ? carDependencySource.stringSource : stringSource;
        ISuggestionV4Services iSuggestionV4Services3 = (i14 & 512) != 0 ? carDependencySource.suggestionServices : iSuggestionV4Services;
        ISuggestionV4Utils iSuggestionV4Utils3 = (i14 & 1024) != 0 ? carDependencySource.suggestionUtils : iSuggestionV4Utils;
        AbstractC80849q abstractC80849q3 = (i14 & 2048) != 0 ? carDependencySource.locationObservable : abstractC80849q;
        IFetchResources iFetchResources3 = (i14 & 4096) != 0 ? carDependencySource.fetchResources : iFetchResources;
        DateTimeSource dateTimeSource3 = (i14 & Segment.SIZE) != 0 ? carDependencySource.dateTimeSource : dateTimeSource;
        CarTracking carTracking3 = carTracking2;
        InMemoryItins inMemoryItins3 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? carDependencySource.inMemoryItins : inMemoryItins;
        ItinConfirmationActivityLauncher itinConfirmationActivityLauncher3 = (i14 & 32768) != 0 ? carDependencySource.itinConfirmationActivityLauncher : itinConfirmationActivityLauncher;
        IPOSInfoProvider iPOSInfoProvider3 = (i14 & 65536) != 0 ? carDependencySource.posInfoProvider : iPOSInfoProvider;
        WebViewConfirmationUtils webViewConfirmationUtils3 = (i14 & 131072) != 0 ? carDependencySource.webViewConfirmationUtils : webViewConfirmationUtils;
        EndpointProviderInterface endpointProviderInterface3 = (i14 & 262144) != 0 ? carDependencySource.endpointProviderInterface : endpointProviderInterface;
        UserLoginStateChangeListener userLoginStateChangeListener3 = (i14 & 524288) != 0 ? carDependencySource.userLoginStateChangeListener : userLoginStateChangeListener;
        FeatureSource featureSource3 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? carDependencySource.featureSource : featureSource;
        AppTestingStateSource appTestingStateSource3 = (i14 & 2097152) != 0 ? carDependencySource.appTestingStateSource : appTestingStateSource;
        UDSDatePickerFactory uDSDatePickerFactory3 = (i14 & 4194304) != 0 ? carDependencySource.udsDatePickerFactory : uDSDatePickerFactory;
        CalendarTracking calendarTracking3 = (i14 & 8388608) != 0 ? carDependencySource.calendarTracking : calendarTracking;
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger3 = (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? carDependencySource.firebaseLogger : firebaseCrashlyticsLogger;
        CarsIntentProvider carsIntentProvider3 = (i14 & 33554432) != 0 ? carDependencySource.carsIntentProvider : carsIntentProvider;
        RemoteLogger remoteLogger3 = (i14 & 67108864) != 0 ? carDependencySource.remoteLogger : remoteLogger;
        WebCheckoutCookieManager webCheckoutCookieManager3 = (i14 & 134217728) != 0 ? carDependencySource.webCheckoutCookieManager : webCheckoutCookieManager;
        RecentCarSearchRepository recentCarSearchRepository3 = (i14 & 268435456) != 0 ? carDependencySource.recentCarSearchRepository : recentCarSearchRepository;
        CarsOmnitureTracking carsOmnitureTracking3 = (i14 & 536870912) != 0 ? carDependencySource.carsOmnitureTracking : carsOmnitureTracking;
        TnLEvaluator tnLEvaluator3 = (i14 & 1073741824) != 0 ? carDependencySource.tnLEvaluator : tnLEvaluator;
        if ((i14 & Integer.MIN_VALUE) != 0) {
            tnLEvaluator2 = tnLEvaluator3;
            fareFinderTracking2 = carDependencySource.fareFinderTracking;
            iPOSInfoProvider2 = iPOSInfoProvider3;
            webViewConfirmationUtils2 = webViewConfirmationUtils3;
            endpointProviderInterface2 = endpointProviderInterface3;
            userLoginStateChangeListener2 = userLoginStateChangeListener3;
            featureSource2 = featureSource3;
            appTestingStateSource2 = appTestingStateSource3;
            uDSDatePickerFactory2 = uDSDatePickerFactory3;
            calendarTracking2 = calendarTracking3;
            firebaseCrashlyticsLogger2 = firebaseCrashlyticsLogger3;
            carsIntentProvider2 = carsIntentProvider3;
            remoteLogger2 = remoteLogger3;
            webCheckoutCookieManager2 = webCheckoutCookieManager3;
            recentCarSearchRepository2 = recentCarSearchRepository3;
            carsOmnitureTracking2 = carsOmnitureTracking3;
            inMemoryItins2 = inMemoryItins3;
            pointOfSaleSource2 = pointOfSaleSource3;
            iUserStateManager2 = iUserStateManager3;
            iNoOpAccountRefresher2 = iNoOpAccountRefresher3;
            aBTestEvaluator2 = aBTestEvaluator3;
            webViewHeaderProvider2 = webViewHeaderProvider3;
            loggingProvider2 = loggingProvider3;
            iHtmlCompat2 = iHtmlCompat3;
            stringSource2 = stringSource3;
            iSuggestionV4Services2 = iSuggestionV4Services3;
            iSuggestionV4Utils2 = iSuggestionV4Utils3;
            abstractC80849q2 = abstractC80849q3;
            iFetchResources2 = iFetchResources3;
            dateTimeSource2 = dateTimeSource3;
            itinConfirmationActivityLauncher2 = itinConfirmationActivityLauncher3;
        } else {
            fareFinderTracking2 = fareFinderTracking;
            tnLEvaluator2 = tnLEvaluator3;
            itinConfirmationActivityLauncher2 = itinConfirmationActivityLauncher3;
            iPOSInfoProvider2 = iPOSInfoProvider3;
            webViewConfirmationUtils2 = webViewConfirmationUtils3;
            endpointProviderInterface2 = endpointProviderInterface3;
            userLoginStateChangeListener2 = userLoginStateChangeListener3;
            featureSource2 = featureSource3;
            appTestingStateSource2 = appTestingStateSource3;
            uDSDatePickerFactory2 = uDSDatePickerFactory3;
            calendarTracking2 = calendarTracking3;
            firebaseCrashlyticsLogger2 = firebaseCrashlyticsLogger3;
            carsIntentProvider2 = carsIntentProvider3;
            remoteLogger2 = remoteLogger3;
            webCheckoutCookieManager2 = webCheckoutCookieManager3;
            recentCarSearchRepository2 = recentCarSearchRepository3;
            carsOmnitureTracking2 = carsOmnitureTracking3;
            inMemoryItins2 = inMemoryItins3;
            pointOfSaleSource2 = pointOfSaleSource3;
            iUserStateManager2 = iUserStateManager3;
            iNoOpAccountRefresher2 = iNoOpAccountRefresher3;
            aBTestEvaluator2 = aBTestEvaluator3;
            webViewHeaderProvider2 = webViewHeaderProvider3;
            loggingProvider2 = loggingProvider3;
            iHtmlCompat2 = iHtmlCompat3;
            stringSource2 = stringSource3;
            iSuggestionV4Services2 = iSuggestionV4Services3;
            iSuggestionV4Utils2 = iSuggestionV4Utils3;
            abstractC80849q2 = abstractC80849q3;
            iFetchResources2 = iFetchResources3;
            dateTimeSource2 = dateTimeSource3;
        }
        return carDependencySource.copy(carTracking3, pointOfSaleSource2, iUserStateManager2, iNoOpAccountRefresher2, aBTestEvaluator2, webViewHeaderProvider2, loggingProvider2, iHtmlCompat2, stringSource2, iSuggestionV4Services2, iSuggestionV4Utils2, abstractC80849q2, iFetchResources2, dateTimeSource2, inMemoryItins2, itinConfirmationActivityLauncher2, iPOSInfoProvider2, webViewConfirmationUtils2, endpointProviderInterface2, userLoginStateChangeListener2, featureSource2, appTestingStateSource2, uDSDatePickerFactory2, calendarTracking2, firebaseCrashlyticsLogger2, carsIntentProvider2, remoteLogger2, webCheckoutCookieManager2, recentCarSearchRepository2, carsOmnitureTracking2, tnLEvaluator2, fareFinderTracking2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarTracking getCarTracking() {
        return this.carTracking;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final ISuggestionV4Services getSuggestionServices() {
        return this.suggestionServices;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final ISuggestionV4Utils getSuggestionUtils() {
        return this.suggestionUtils;
    }

    @NotNull
    public final AbstractC80849q<Location> component12() {
        return this.locationObservable;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final IFetchResources getFetchResources() {
        return this.fetchResources;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final DateTimeSource getDateTimeSource() {
        return this.dateTimeSource;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final InMemoryItins getInMemoryItins() {
        return this.inMemoryItins;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final ItinConfirmationActivityLauncher getItinConfirmationActivityLauncher() {
        return this.itinConfirmationActivityLauncher;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final IPOSInfoProvider getPosInfoProvider() {
        return this.posInfoProvider;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final WebViewConfirmationUtils getWebViewConfirmationUtils() {
        return this.webViewConfirmationUtils;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final EndpointProviderInterface getEndpointProviderInterface() {
        return this.endpointProviderInterface;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PointOfSaleSource getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final FeatureSource getFeatureSource() {
        return this.featureSource;
    }

    @NotNull
    /* renamed from: component22, reason: from getter */
    public final AppTestingStateSource getAppTestingStateSource() {
        return this.appTestingStateSource;
    }

    @NotNull
    /* renamed from: component23, reason: from getter */
    public final UDSDatePickerFactory getUdsDatePickerFactory() {
        return this.udsDatePickerFactory;
    }

    @NotNull
    /* renamed from: component24, reason: from getter */
    public final CalendarTracking getCalendarTracking() {
        return this.calendarTracking;
    }

    @NotNull
    /* renamed from: component25, reason: from getter */
    public final FirebaseCrashlyticsLogger getFirebaseLogger() {
        return this.firebaseLogger;
    }

    @NotNull
    /* renamed from: component26, reason: from getter */
    public final CarsIntentProvider getCarsIntentProvider() {
        return this.carsIntentProvider;
    }

    @NotNull
    /* renamed from: component27, reason: from getter */
    public final RemoteLogger getRemoteLogger() {
        return this.remoteLogger;
    }

    @NotNull
    /* renamed from: component28, reason: from getter */
    public final WebCheckoutCookieManager getWebCheckoutCookieManager() {
        return this.webCheckoutCookieManager;
    }

    @NotNull
    /* renamed from: component29, reason: from getter */
    public final RecentCarSearchRepository getRecentCarSearchRepository() {
        return this.recentCarSearchRepository;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final IUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    /* renamed from: component30, reason: from getter */
    public final CarsOmnitureTracking getCarsOmnitureTracking() {
        return this.carsOmnitureTracking;
    }

    @NotNull
    /* renamed from: component31, reason: from getter */
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    /* renamed from: component32, reason: from getter */
    public final FareFinderTracking getFareFinderTracking() {
        return this.fareFinderTracking;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final INoOpAccountRefresher getNoOpAccountRefresher() {
        return this.noOpAccountRefresher;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final WebViewHeaderProvider getWebViewHeaderProvider() {
        return this.webViewHeaderProvider;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final IHtmlCompat getHtmlTools() {
        return this.htmlTools;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final CarDependencySource copy(@NotNull CarTracking carTracking, @NotNull PointOfSaleSource pointOfSale, @NotNull IUserStateManager userStateManager, @NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull ABTestEvaluator abTestEvaluator, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull LoggingProvider loggingProvider, @NotNull IHtmlCompat htmlTools, @NotNull StringSource stringSource, @NotNull ISuggestionV4Services suggestionServices, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull AbstractC80849q<Location> locationObservable, @NotNull IFetchResources fetchResources, @NotNull DateTimeSource dateTimeSource, @NotNull InMemoryItins inMemoryItins, @NotNull ItinConfirmationActivityLauncher itinConfirmationActivityLauncher, @NotNull IPOSInfoProvider posInfoProvider, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull FeatureSource featureSource, @NotNull AppTestingStateSource appTestingStateSource, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, @NotNull FirebaseCrashlyticsLogger firebaseLogger, @NotNull CarsIntentProvider carsIntentProvider, @NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager, @NotNull RecentCarSearchRepository recentCarSearchRepository, @NotNull CarsOmnitureTracking carsOmnitureTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull FareFinderTracking fareFinderTracking) {
        Intrinsics.checkNotNullParameter(carTracking, "carTracking");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(htmlTools, "htmlTools");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(locationObservable, "locationObservable");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(itinConfirmationActivityLauncher, "itinConfirmationActivityLauncher");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(firebaseLogger, "firebaseLogger");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        Intrinsics.checkNotNullParameter(recentCarSearchRepository, "recentCarSearchRepository");
        Intrinsics.checkNotNullParameter(carsOmnitureTracking, "carsOmnitureTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(fareFinderTracking, "fareFinderTracking");
        return new CarDependencySource(carTracking, pointOfSale, userStateManager, noOpAccountRefresher, abTestEvaluator, webViewHeaderProvider, loggingProvider, htmlTools, stringSource, suggestionServices, suggestionUtils, locationObservable, fetchResources, dateTimeSource, inMemoryItins, itinConfirmationActivityLauncher, posInfoProvider, webViewConfirmationUtils, endpointProviderInterface, userLoginStateChangeListener, featureSource, appTestingStateSource, udsDatePickerFactory, calendarTracking, firebaseLogger, carsIntentProvider, remoteLogger, webCheckoutCookieManager, recentCarSearchRepository, carsOmnitureTracking, tnLEvaluator, fareFinderTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDependencySource)) {
            return false;
        }
        CarDependencySource carDependencySource = (CarDependencySource) other;
        return Intrinsics.m123810e(this.carTracking, carDependencySource.carTracking) && Intrinsics.m123810e(this.pointOfSale, carDependencySource.pointOfSale) && Intrinsics.m123810e(this.userStateManager, carDependencySource.userStateManager) && Intrinsics.m123810e(this.noOpAccountRefresher, carDependencySource.noOpAccountRefresher) && Intrinsics.m123810e(this.abTestEvaluator, carDependencySource.abTestEvaluator) && Intrinsics.m123810e(this.webViewHeaderProvider, carDependencySource.webViewHeaderProvider) && Intrinsics.m123810e(this.loggingProvider, carDependencySource.loggingProvider) && Intrinsics.m123810e(this.htmlTools, carDependencySource.htmlTools) && Intrinsics.m123810e(this.stringSource, carDependencySource.stringSource) && Intrinsics.m123810e(this.suggestionServices, carDependencySource.suggestionServices) && Intrinsics.m123810e(this.suggestionUtils, carDependencySource.suggestionUtils) && Intrinsics.m123810e(this.locationObservable, carDependencySource.locationObservable) && Intrinsics.m123810e(this.fetchResources, carDependencySource.fetchResources) && Intrinsics.m123810e(this.dateTimeSource, carDependencySource.dateTimeSource) && Intrinsics.m123810e(this.inMemoryItins, carDependencySource.inMemoryItins) && Intrinsics.m123810e(this.itinConfirmationActivityLauncher, carDependencySource.itinConfirmationActivityLauncher) && Intrinsics.m123810e(this.posInfoProvider, carDependencySource.posInfoProvider) && Intrinsics.m123810e(this.webViewConfirmationUtils, carDependencySource.webViewConfirmationUtils) && Intrinsics.m123810e(this.endpointProviderInterface, carDependencySource.endpointProviderInterface) && Intrinsics.m123810e(this.userLoginStateChangeListener, carDependencySource.userLoginStateChangeListener) && Intrinsics.m123810e(this.featureSource, carDependencySource.featureSource) && Intrinsics.m123810e(this.appTestingStateSource, carDependencySource.appTestingStateSource) && Intrinsics.m123810e(this.udsDatePickerFactory, carDependencySource.udsDatePickerFactory) && Intrinsics.m123810e(this.calendarTracking, carDependencySource.calendarTracking) && Intrinsics.m123810e(this.firebaseLogger, carDependencySource.firebaseLogger) && Intrinsics.m123810e(this.carsIntentProvider, carDependencySource.carsIntentProvider) && Intrinsics.m123810e(this.remoteLogger, carDependencySource.remoteLogger) && Intrinsics.m123810e(this.webCheckoutCookieManager, carDependencySource.webCheckoutCookieManager) && Intrinsics.m123810e(this.recentCarSearchRepository, carDependencySource.recentCarSearchRepository) && Intrinsics.m123810e(this.carsOmnitureTracking, carDependencySource.carsOmnitureTracking) && Intrinsics.m123810e(this.tnLEvaluator, carDependencySource.tnLEvaluator) && Intrinsics.m123810e(this.fareFinderTracking, carDependencySource.fareFinderTracking);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final AppTestingStateSource getAppTestingStateSource() {
        return this.appTestingStateSource;
    }

    @NotNull
    public final CalendarTracking getCalendarTracking() {
        return this.calendarTracking;
    }

    @NotNull
    public final CarTracking getCarTracking() {
        return this.carTracking;
    }

    @NotNull
    public final CarsIntentProvider getCarsIntentProvider() {
        return this.carsIntentProvider;
    }

    @NotNull
    public final CarsOmnitureTracking getCarsOmnitureTracking() {
        return this.carsOmnitureTracking;
    }

    @NotNull
    public final DateTimeSource getDateTimeSource() {
        return this.dateTimeSource;
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProviderInterface() {
        return this.endpointProviderInterface;
    }

    @NotNull
    public final FareFinderTracking getFareFinderTracking() {
        return this.fareFinderTracking;
    }

    @NotNull
    public final FeatureSource getFeatureSource() {
        return this.featureSource;
    }

    @NotNull
    public final IFetchResources getFetchResources() {
        return this.fetchResources;
    }

    @NotNull
    public final FirebaseCrashlyticsLogger getFirebaseLogger() {
        return this.firebaseLogger;
    }

    @NotNull
    public final IHtmlCompat getHtmlTools() {
        return this.htmlTools;
    }

    @NotNull
    public final InMemoryItins getInMemoryItins() {
        return this.inMemoryItins;
    }

    @NotNull
    public final ItinConfirmationActivityLauncher getItinConfirmationActivityLauncher() {
        return this.itinConfirmationActivityLauncher;
    }

    @NotNull
    public final AbstractC80849q<Location> getLocationObservable() {
        return this.locationObservable;
    }

    @NotNull
    public final LoggingProvider getLoggingProvider() {
        return this.loggingProvider;
    }

    @NotNull
    public final INoOpAccountRefresher getNoOpAccountRefresher() {
        return this.noOpAccountRefresher;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoProvider() {
        return this.posInfoProvider;
    }

    @NotNull
    public final RecentCarSearchRepository getRecentCarSearchRepository() {
        return this.recentCarSearchRepository;
    }

    @NotNull
    public final RemoteLogger getRemoteLogger() {
        return this.remoteLogger;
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
    public final ISuggestionV4Utils getSuggestionUtils() {
        return this.suggestionUtils;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final UDSDatePickerFactory getUdsDatePickerFactory() {
        return this.udsDatePickerFactory;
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
    public final WebCheckoutCookieManager getWebCheckoutCookieManager() {
        return this.webCheckoutCookieManager;
    }

    @NotNull
    public final WebViewConfirmationUtils getWebViewConfirmationUtils() {
        return this.webViewConfirmationUtils;
    }

    @NotNull
    public final WebViewHeaderProvider getWebViewHeaderProvider() {
        return this.webViewHeaderProvider;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.carTracking.hashCode() * 31) + this.pointOfSale.hashCode()) * 31) + this.userStateManager.hashCode()) * 31) + this.noOpAccountRefresher.hashCode()) * 31) + this.abTestEvaluator.hashCode()) * 31) + this.webViewHeaderProvider.hashCode()) * 31) + this.loggingProvider.hashCode()) * 31) + this.htmlTools.hashCode()) * 31) + this.stringSource.hashCode()) * 31) + this.suggestionServices.hashCode()) * 31) + this.suggestionUtils.hashCode()) * 31) + this.locationObservable.hashCode()) * 31) + this.fetchResources.hashCode()) * 31) + this.dateTimeSource.hashCode()) * 31) + this.inMemoryItins.hashCode()) * 31) + this.itinConfirmationActivityLauncher.hashCode()) * 31) + this.posInfoProvider.hashCode()) * 31) + this.webViewConfirmationUtils.hashCode()) * 31) + this.endpointProviderInterface.hashCode()) * 31) + this.userLoginStateChangeListener.hashCode()) * 31) + this.featureSource.hashCode()) * 31) + this.appTestingStateSource.hashCode()) * 31) + this.udsDatePickerFactory.hashCode()) * 31) + this.calendarTracking.hashCode()) * 31) + this.firebaseLogger.hashCode()) * 31) + this.carsIntentProvider.hashCode()) * 31) + this.remoteLogger.hashCode()) * 31) + this.webCheckoutCookieManager.hashCode()) * 31) + this.recentCarSearchRepository.hashCode()) * 31) + this.carsOmnitureTracking.hashCode()) * 31) + this.tnLEvaluator.hashCode()) * 31) + this.fareFinderTracking.hashCode();
    }

    public final void setNoOpAccountRefresher(@NotNull INoOpAccountRefresher iNoOpAccountRefresher) {
        Intrinsics.checkNotNullParameter(iNoOpAccountRefresher, "<set-?>");
        this.noOpAccountRefresher = iNoOpAccountRefresher;
    }

    @NotNull
    public String toString() {
        return "CarDependencySource(carTracking=" + this.carTracking + ", pointOfSale=" + this.pointOfSale + ", userStateManager=" + this.userStateManager + ", noOpAccountRefresher=" + this.noOpAccountRefresher + ", abTestEvaluator=" + this.abTestEvaluator + ", webViewHeaderProvider=" + this.webViewHeaderProvider + ", loggingProvider=" + this.loggingProvider + ", htmlTools=" + this.htmlTools + ", stringSource=" + this.stringSource + ", suggestionServices=" + this.suggestionServices + ", suggestionUtils=" + this.suggestionUtils + ", locationObservable=" + this.locationObservable + ", fetchResources=" + this.fetchResources + ", dateTimeSource=" + this.dateTimeSource + ", inMemoryItins=" + this.inMemoryItins + ", itinConfirmationActivityLauncher=" + this.itinConfirmationActivityLauncher + ", posInfoProvider=" + this.posInfoProvider + ", webViewConfirmationUtils=" + this.webViewConfirmationUtils + ", endpointProviderInterface=" + this.endpointProviderInterface + ", userLoginStateChangeListener=" + this.userLoginStateChangeListener + ", featureSource=" + this.featureSource + ", appTestingStateSource=" + this.appTestingStateSource + ", udsDatePickerFactory=" + this.udsDatePickerFactory + ", calendarTracking=" + this.calendarTracking + ", firebaseLogger=" + this.firebaseLogger + ", carsIntentProvider=" + this.carsIntentProvider + ", remoteLogger=" + this.remoteLogger + ", webCheckoutCookieManager=" + this.webCheckoutCookieManager + ", recentCarSearchRepository=" + this.recentCarSearchRepository + ", carsOmnitureTracking=" + this.carsOmnitureTracking + ", tnLEvaluator=" + this.tnLEvaluator + ", fareFinderTracking=" + this.fareFinderTracking + ")";
    }
}
