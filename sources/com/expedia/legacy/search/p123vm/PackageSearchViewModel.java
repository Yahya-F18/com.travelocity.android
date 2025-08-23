package com.expedia.legacy.search.p123vm;

import android.content.SharedPreferences;
import android.location.Location;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.search.BaseSearchViewModel;
import com.expedia.bookings.androidcommon.tooltip.TooltipViewModel;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.utils.PackageConfig;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.flights.RecentSearch;
import com.expedia.bookings.data.packages.PackageRecentSearch;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.services.LocalDateTypeAdapter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.search.params.FlightServiceClassType;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.tracking.GoogleSuggestionTracking;
import com.expedia.hotels.utils.HotelTravelerParamsUtilsKt;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.legacy.tracking.PackageSearchClickStreamTracking;
import com.expedia.legacy.tracking.PackagesSearchTracking;
import com.expedia.legacy.utils.PackageCalendarRulesProvider;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.C16389R;
import com.expedia.packages.data.PackagesConstants;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.gson.C19428f;
import com.google.gson.JsonSyntaxException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: PackageSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\be\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BÑ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000205H\u0002¢\u0006\u0004\b:\u0010;J#\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020>0=2\u0006\u0010<\u001a\u000205H\u0002¢\u0006\u0004\b?\u0010@J)\u0010C\u001a\u0014\u0012\u0004\u0012\u00020>\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0B0=2\u0006\u0010A\u001a\u000205H\u0002¢\u0006\u0004\bC\u0010@J\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020FH\u0002¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020FH\u0002¢\u0006\u0004\bL\u0010JJ\u000f\u0010M\u001a\u00020FH\u0002¢\u0006\u0004\bM\u0010JJ\u000f\u0010N\u001a\u00020FH\u0002¢\u0006\u0004\bN\u0010JJ%\u0010R\u001a\u0004\u0018\u00010O2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010Q\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bR\u0010SJ+\u0010V\u001a\u00020F2\u0006\u0010U\u001a\u00020T2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010Q\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u0002052\u0006\u0010X\u001a\u00020DH\u0002¢\u0006\u0004\bY\u0010ZJ#\u0010]\u001a\u00020F2\b\u0010[\u001a\u0004\u0018\u00010O2\b\u0010\\\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020F2\u0006\u0010_\u001a\u00020DH\u0002¢\u0006\u0004\b`\u0010HJ\u000f\u0010a\u001a\u00020FH\u0002¢\u0006\u0004\ba\u0010JJ\u000f\u0010b\u001a\u00020FH\u0002¢\u0006\u0004\bb\u0010JJ\u000f\u0010c\u001a\u00020FH\u0002¢\u0006\u0004\bc\u0010JJ\u000f\u0010d\u001a\u00020FH\u0002¢\u0006\u0004\bd\u0010JJ\u000f\u0010e\u001a\u00020FH\u0002¢\u0006\u0004\be\u0010JJ\u0017\u0010f\u001a\u00020F2\u0006\u0010_\u001a\u00020DH\u0002¢\u0006\u0004\bf\u0010HJ\u0017\u0010g\u001a\u00020F2\u0006\u0010_\u001a\u00020DH\u0002¢\u0006\u0004\bg\u0010HJ\u000f\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020k2\u0006\u0010X\u001a\u00020DH\u0002¢\u0006\u0004\bl\u0010mJ\u0019\u0010o\u001a\u00020F2\b\u0010n\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bo\u0010pJ\u001d\u0010r\u001a\u00020k*\u00020k2\b\u0010q\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020F2\u0006\u0010t\u001a\u000205H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020F2\u0006\u0010t\u001a\u000205H\u0002¢\u0006\u0004\bw\u0010vJ\u000f\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020FH\u0016¢\u0006\u0004\b{\u0010JJ\u0015\u0010~\u001a\u00020D2\u0006\u0010}\u001a\u00020|¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0081\u0001\u001a\u0002052\u0007\u0010\u0080\u0001\u001a\u000205¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00020D2\n\b\u0002\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J,\u0010\u008c\u0001\u001a\u00020F2\u0018\u0010\u008b\u0001\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010O\u0012\u0006\u0012\u0004\u0018\u00010O0\u008a\u0001H\u0014¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001c\u0010\u008f\u0001\u001a\u0002052\b\u0010\u008e\u0001\u001a\u00030\u0083\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0091\u0001\u001a\u0002052\b\u0010\u008e\u0001\u001a\u00030\u0083\u0001H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0090\u0001J\u001a\u0010\u0093\u0001\u001a\u00020F2\b\u0010\u0092\u0001\u001a\u00030\u0087\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0097\u0001\u001a\u00020F2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020F¢\u0006\u0005\b\u0099\u0001\u0010JJ\u000f\u0010\u009a\u0001\u001a\u000205¢\u0006\u0005\b\u009a\u0001\u00107J\u000f\u0010\u009b\u0001\u001a\u000205¢\u0006\u0005\b\u009b\u0001\u00107J\u000f\u0010\u009c\u0001\u001a\u00020F¢\u0006\u0005\b\u009c\u0001\u0010JJ\u0011\u0010\u009d\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u009f\u0001\u0010\u009e\u0001J\u0011\u0010 \u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b \u0001\u0010\u009e\u0001J\u0011\u0010¡\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b¡\u0001\u0010\u009e\u0001J\u0019\u0010¢\u0001\u001a\u0004\u0018\u0001052\u0006\u0010X\u001a\u00020D¢\u0006\u0005\b¢\u0001\u0010ZJ\u000f\u0010£\u0001\u001a\u000205¢\u0006\u0005\b£\u0001\u00107J\u0019\u0010¤\u0001\u001a\u0004\u0018\u0001052\u0006\u0010X\u001a\u00020D¢\u0006\u0005\b¤\u0001\u0010ZJ\u0019\u0010¥\u0001\u001a\u0004\u0018\u0001052\u0006\u0010X\u001a\u00020D¢\u0006\u0005\b¥\u0001\u0010ZJ\u0011\u0010¦\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b¦\u0001\u0010\u009e\u0001J\u001a\u0010¨\u0001\u001a\u00020F2\b\u0010§\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0018\u0010«\u0001\u001a\u00020F2\u0007\u0010ª\u0001\u001a\u000205¢\u0006\u0005\b«\u0001\u0010vJ\u0010\u0010¬\u0001\u001a\u00020>¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001a\u0010¯\u0001\u001a\u00030\u0095\u00012\u0007\u0010®\u0001\u001a\u00020>¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0011\u0010±\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b±\u0001\u0010\u009e\u0001J\u0011\u0010²\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b²\u0001\u0010\u009e\u0001J\u0011\u0010³\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b³\u0001\u0010\u009e\u0001J\u000f\u0010´\u0001\u001a\u00020F¢\u0006\u0005\b´\u0001\u0010JJ\u0011\u0010µ\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\bµ\u0001\u0010\u009e\u0001J\u000f\u0010¶\u0001\u001a\u00020F¢\u0006\u0005\b¶\u0001\u0010JR\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\t\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0005\b\u000f\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R\u001a\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\u000f\n\u0005\b\u0011\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u000f\n\u0005\b\u0014\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u001a\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\u000f\n\u0005\b\u0016\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\u000f\n\u0005\b\u0018\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\u000f\n\u0005\b\u001a\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\u000f\n\u0005\b\u001c\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\u000f\n\u0005\b\u001e\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001R\u001a\u0010 \u001a\u00020\u001f8\u0006¢\u0006\u000f\n\u0005\b \u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010\"\u001a\u00020!8\u0006¢\u0006\u000f\n\u0005\b\"\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R\u001a\u0010$\u001a\u00020#8\u0006¢\u0006\u000f\n\u0005\b$\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001R\u001a\u0010&\u001a\u00020%8\u0006¢\u0006\u000f\n\u0005\b&\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001a\u0010(\u001a\u00020'8\u0006¢\u0006\u000f\n\u0005\b(\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R\u001a\u0010*\u001a\u00020)8\u0006¢\u0006\u000f\n\u0005\b*\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001R\u001a\u0010,\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\b,\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R\u0015\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010ö\u0001R\u0015\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010÷\u0001R\u0015\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010ø\u0001R\u0017\u0010ù\u0001\u001a\u00020>8\u0002X\u0082D¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R0\u0010ü\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002050\u008a\u00010û\u00018\u0006¢\u0006\u0010\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001d\u0010\u0081\u0002\u001a\u00030\u0080\u00028\u0006¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002R\u001a\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001a\u0010\u0088\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0087\u0002R\u001a\u0010\u0089\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u0087\u0002R\u001a\u0010\u008a\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0087\u0002R\u001a\u0010\u008b\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u0087\u0002R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R!\u0010\u0094\u0002\u001a\u00030\u008f\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R!\u0010\u0099\u0002\u001a\u00030\u0095\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0002\u0010\u0091\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R!\u0010\u009e\u0002\u001a\u00030\u009a\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010\u0091\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R.\u0010 \u0002\u001a\u0014\u0012\u000f\u0012\r \u009f\u0002*\u0005\u0018\u00010\u0083\u00010\u0083\u00010û\u00018\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010ý\u0001\u001a\u0006\b¡\u0002\u0010ÿ\u0001R$\u0010£\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¢\u00028\u0006¢\u0006\u0010\n\u0006\b£\u0002\u0010¤\u0002\u001a\u0006\b£\u0002\u0010¥\u0002R$\u0010§\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\b§\u0002\u0010¨\u0002\u001a\u0006\b©\u0002\u0010ª\u0002R.\u0010«\u0002\u001a\u0014\u0012\u000f\u0012\r \u009f\u0002*\u0005\u0018\u00010\u0083\u00010\u0083\u00010û\u00018\u0006¢\u0006\u0010\n\u0006\b«\u0002\u0010ý\u0001\u001a\u0006\b¬\u0002\u0010ÿ\u0001R,\u0010\u00ad\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010D0D0û\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010ý\u0001\u001a\u0006\b®\u0002\u0010ÿ\u0001R*\u0010¯\u0002\u001a\u00030\u0083\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0002\u0010°\u0002\u001a\u0006\b¯\u0002\u0010\u009e\u0001\"\u0006\b±\u0002\u0010©\u0001R*\u0010²\u0002\u001a\u00030\u0083\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b²\u0002\u0010°\u0002\u001a\u0006\b³\u0002\u0010\u009e\u0001\"\u0006\b´\u0002\u0010©\u0001R*\u0010µ\u0002\u001a\u00030\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0002\u0010¶\u0002\u001a\u0006\b·\u0002\u0010\u0089\u0001\"\u0006\b¸\u0002\u0010\u0094\u0001R,\u0010¹\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010D0D0û\u00018\u0006¢\u0006\u0010\n\u0006\b¹\u0002\u0010ý\u0001\u001a\u0006\bº\u0002\u0010ÿ\u0001R,\u0010»\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010D0D0û\u00018\u0006¢\u0006\u0010\n\u0006\b»\u0002\u0010ý\u0001\u001a\u0006\b¼\u0002\u0010ÿ\u0001R,\u0010½\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010F0F0û\u00018\u0006¢\u0006\u0010\n\u0006\b½\u0002\u0010ý\u0001\u001a\u0006\b¾\u0002\u0010ÿ\u0001R,\u0010¿\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010F0F0û\u00018\u0006¢\u0006\u0010\n\u0006\b¿\u0002\u0010ý\u0001\u001a\u0006\bÀ\u0002\u0010ÿ\u0001R,\u0010Á\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010D0D0û\u00018\u0006¢\u0006\u0010\n\u0006\bÁ\u0002\u0010ý\u0001\u001a\u0006\bÂ\u0002\u0010ÿ\u0001R$\u0010Ä\u0002\u001a\n\u0012\u0005\u0012\u00030Ã\u00020¢\u00028\u0006¢\u0006\u0010\n\u0006\bÄ\u0002\u0010¤\u0002\u001a\u0006\bÅ\u0002\u0010¥\u0002R/\u0010Æ\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020>0=0¢\u00028\u0006¢\u0006\u0010\n\u0006\bÆ\u0002\u0010¤\u0002\u001a\u0006\bÇ\u0002\u0010¥\u0002R5\u0010È\u0002\u001a\u001b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020>\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0B0=0¢\u00028\u0006¢\u0006\u0010\n\u0006\bÈ\u0002\u0010¤\u0002\u001a\u0006\bÉ\u0002\u0010¥\u0002R#\u0010Ê\u0002\u001a\t\u0012\u0004\u0012\u00020D0¢\u00028\u0006¢\u0006\u0010\n\u0006\bÊ\u0002\u0010¤\u0002\u001a\u0006\bË\u0002\u0010¥\u0002R!\u0010Ð\u0002\u001a\u00030Ì\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0002\u0010\u0091\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002R!\u0010Ó\u0002\u001a\u00030Ì\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0002\u0010\u0091\u0002\u001a\u0006\bÒ\u0002\u0010Ï\u0002R!\u0010Ø\u0002\u001a\u00030Ô\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0002\u0010\u0091\u0002\u001a\u0006\bÖ\u0002\u0010×\u0002R$\u0010Ù\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\bÙ\u0002\u0010¨\u0002\u001a\u0006\bÚ\u0002\u0010ª\u0002R$\u0010Û\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\bÛ\u0002\u0010¨\u0002\u001a\u0006\bÜ\u0002\u0010ª\u0002R$\u0010Ý\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\bÝ\u0002\u0010¨\u0002\u001a\u0006\bÞ\u0002\u0010ª\u0002R$\u0010ß\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\bß\u0002\u0010¨\u0002\u001a\u0006\bà\u0002\u0010ª\u0002R$\u0010á\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\bá\u0002\u0010¨\u0002\u001a\u0006\bâ\u0002\u0010ª\u0002R#\u0010ã\u0002\u001a\t\u0012\u0004\u0012\u00020D0¦\u00028\u0006¢\u0006\u0010\n\u0006\bã\u0002\u0010¨\u0002\u001a\u0006\bä\u0002\u0010ª\u0002R*\u0010å\u0002\u001a\u00030\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bå\u0002\u0010æ\u0002\u001a\u0006\bç\u0002\u0010è\u0002\"\u0006\bé\u0002\u0010\u0098\u0001R0\u0010ê\u0002\u001a\t\u0012\u0004\u0012\u00020D0¦\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bê\u0002\u0010¨\u0002\u001a\u0006\bë\u0002\u0010ª\u0002\"\u0006\bì\u0002\u0010í\u0002R0\u0010î\u0002\u001a\t\u0012\u0004\u0012\u00020D0¦\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0002\u0010¨\u0002\u001a\u0006\bï\u0002\u0010ª\u0002\"\u0006\bð\u0002\u0010í\u0002R0\u0010ñ\u0002\u001a\t\u0012\u0004\u0012\u00020D0¦\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bñ\u0002\u0010¨\u0002\u001a\u0006\bò\u0002\u0010ª\u0002\"\u0006\bó\u0002\u0010í\u0002R,\u0010ô\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u00010F0F0û\u00018\u0006¢\u0006\u0010\n\u0006\bô\u0002\u0010ý\u0001\u001a\u0006\bõ\u0002\u0010ÿ\u0001R,\u0010ö\u0002\u001a\u0012\u0012\r\u0012\u000b \u009f\u0002*\u0004\u0018\u000105050û\u00018\u0006¢\u0006\u0010\n\u0006\bö\u0002\u0010ý\u0001\u001a\u0006\b÷\u0002\u0010ÿ\u0001R$\u0010ø\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010¦\u00028\u0006¢\u0006\u0010\n\u0006\bø\u0002\u0010¨\u0002\u001a\u0006\bù\u0002\u0010ª\u0002R#\u0010ú\u0002\u001a\t\u0012\u0004\u0012\u00020>0¦\u00028\u0006¢\u0006\u0010\n\u0006\bú\u0002\u0010¨\u0002\u001a\u0006\bû\u0002\u0010ª\u0002R\u001a\u0010ü\u0002\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0002\u0010¶\u0002R\u001a\u0010ý\u0002\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0002\u0010¶\u0002R\u001a\u0010þ\u0002\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0002\u0010¶\u0002R\u001a\u0010ÿ\u0002\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0002\u0010°\u0002R\u001a\u0010\u0080\u0003\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0003\u0010°\u0002R\u001a\u0010\u0081\u0003\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0003\u0010°\u0002R!\u0010\u0086\u0003\u001a\u00030\u0082\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0003\u0010\u0091\u0002\u001a\u0006\b\u0084\u0003\u0010\u0085\u0003R\u001f\u0010\u0089\u0003\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0087\u0003\u0010\u0091\u0002\u001a\u0005\b\u0088\u0003\u00107R\u001f\u0010\u008c\u0003\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u008a\u0003\u0010\u0091\u0002\u001a\u0005\b\u008b\u0003\u00107R#\u0010\u008d\u0003\u001a\t\u0012\u0004\u0012\u00020F0¢\u00028\u0006¢\u0006\u0010\n\u0006\b\u008d\u0003\u0010¤\u0002\u001a\u0006\b\u008e\u0003\u0010¥\u0002R&\u0010\u008f\u0003\u001a\t\u0012\u0004\u0012\u0002090¢\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008f\u0003\u0010¤\u0002\u001a\u0006\b\u0090\u0003\u0010¥\u0002R&\u0010\u0091\u0003\u001a\t\u0012\u0004\u0012\u0002090¢\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0091\u0003\u0010¤\u0002\u001a\u0006\b\u0092\u0003\u0010¥\u0002R$\u0010\u0093\u0003\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010û\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0003\u0010ý\u0001\u001a\u0006\b\u0094\u0003\u0010ÿ\u0001R\u001b\u0010\u0095\u0003\u001a\u00020x8\u0006¢\u0006\u000f\n\u0006\b\u0095\u0003\u0010\u0096\u0003\u001a\u0005\b\u0097\u0003\u0010z¨\u0006\u0098\u0003"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "dao", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "packageTracking", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lws3/q;", "Landroid/location/Location;", "locationObservable", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionUtils", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "e3EndpointProviderInterface", "Lcom/expedia/bookings/features/FeatureSource;", "featureProvider", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "searchSuggestionRepository", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "packagesWebViewNavUtils", "Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "packagesSearchParamsHistoryUtil", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "packageSearchClickStreamTracking", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;", "packageConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Landroid/content/SharedPreferences;Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/legacy/tracking/PackagesSearchTracking;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lws3/q;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;)V", "", "getSelectedTabsPackageType", "()Ljava/lang/String;", TypeaheadConstants.RESPONSE_FORMAT, "Lcom/expedia/bookings/data/SuggestionV4;", "getObjectFromJSON", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "adultsString", "", "", "getMultiRoomAdults", "(Ljava/lang/String;)Ljava/util/Map;", "childrenString", "", "getMultiRoomChildren", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "pastSearchParams", "", "setupViewModelFromPastSearch", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", "validateFieldsForPackageFHorFHC", "()V", "performSearchForFHAndFHC", "validateFieldsForPackageFC", "validateFieldsForHC", "validateDriverAgeForEMEAPOS", "Lorg/joda/time/LocalDate;", "start", "end", "adjustEndDate", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lorg/joda/time/LocalDate;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "calendarViewModel", "updateCalendar", "(Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "searchParams", "getODPairIDsTag", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Ljava/lang/String;", "startDate", "endDate", "hotelPartialDatesUpdated", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "setUpViewsForDeepLink", "updateViewsForFHorFHC", "onTabSwitchToFH", "onTabSwitchToFHC", "onTabSwitchToFC", "onTabSwitchToHC", "showPartialDates", "showDriverAgeFormField", "", "getCalendarBottomText", "()Ljava/lang/CharSequence;", "Lokhttp3/HttpUrl$Builder;", "getPackageWebViewUrlBuilderForHCAndFHC", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lokhttp3/HttpUrl$Builder;", "age", "setDriverAgeValue", "(Ljava/lang/Integer;)V", "flightCabinClass", "addCabinClassQueryParameter", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;", "fullName", "trackSearchFormOriginInteraction", "(Ljava/lang/String;)V", "trackSearchFormDestinationInteraction", "Lcom/expedia/legacy/search/vm/PackageCalendarViewModel;", "createCalendarViewModel", "()Lcom/expedia/legacy/search/vm/PackageCalendarViewModel;", "validateDateChangedAndShowError", "Lcom/expedia/bookings/data/packages/PackageRecentSearch;", Navigation.NAV_RECENT_SEARCH_KEY, "convertRecentSearchToSearchParams", "(Lcom/expedia/bookings/data/packages/PackageRecentSearch;)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "roomAndTravelerString", "getMultiRoomSelectionCardContDescription", "(Ljava/lang/String;)Ljava/lang/String;", "", "crossSellParam", "buildPackageSearchParams", "(Z)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;", "getParamsBuilder", "()Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;", "Lkotlin/Pair;", "dates", "onDatesChanged", "(Lkotlin/Pair;)V", "isOrigin", "getClearSearchButtonContentDescription", "(Z)Ljava/lang/String;", "getContentDescriptionOnClickOfClearSearchButton", Navigation.CAR_SEARCH_PARAMS, "handleParamsViaDeepLink", "(Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;)V", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "pType", "selectPackageType", "(Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;)V", "updateDatesOnTabChanged", "getDestinationText", "getOriginText", "onMultiRoomCardClick", "isPackageFCEnabled", "()Z", "multipleTabsEnabled", "isPackageFCNativeEnabled", "isPackageHCandFHCEnabled", "getFCPackageWebViewUrlByParams", "webViewTitleForFC", "getHCPackageWebViewUrlByParams", "getFHCPackageWebViewUrlByParams", "shouldShowDriverAgeCheckbox", "flag", "setDriverCheckboxEnabledFlagValue", "(Z)V", "driverAge", "verifyAndUpdateCarDriverAge", "getTabMode", "()I", "pos", "getPackageTypeForCurrentPOS", "(I)Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "isHotelPlusCarEnabled", "isFlightPlusHotelPlusCarEnabled", "isHCAndFHCBothEnabled", "trackDriverAgeCheckboxUnChecked", "isUserBucketedToRecentSearchesTest", "updateRoomsAndTravelers", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getResourceSource", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "getDao", "()Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "getPackageTracking", "()Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lws3/q;", "getLocationObservable", "()Lws3/q;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "getSuggestionServices", "()Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "getSuggestionUtils", "()Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getE3EndpointProviderInterface", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureProvider", "()Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "getSearchSuggestionRepository", "()Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "getAppTestingStateSource", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "getPackagesWebViewNavUtils", "()Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "getPackagesSearchParamsHistoryUtil", "()Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "getUdsDatePickerFactory", "()Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "getCalendarTracking", "()Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "getPackageSearchClickStreamTracking", "()Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/PackageConfig;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "singleRoomCount", "I", "Lvt3/b;", "travelersAndRoomsTextInfo", "Lvt3/b;", "getTravelersAndRoomsTextInfo", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelerSelectionHFInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelerSelectionHCInfo", "travelerSelectionHFCInfo", "travelerSelectionFCInfo", "currentTravelerSelectorInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "currentConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", "tooltipViewModel$delegate", "Lkotlin/Lazy;", "getTooltipViewModel", "()Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", "tooltipViewModel", "Lcom/expedia/legacy/search/vm/PackagesRecentSearchViewModel;", "recentSearchViewModel$delegate", "getRecentSearchViewModel", "()Lcom/expedia/legacy/search/vm/PackagesRecentSearchViewModel;", "recentSearchViewModel", "Lcom/expedia/legacy/search/vm/PackageMultiRoomTravelerWidgetViewModel;", "packageMultiRoomTravelerWidgetViewModel$delegate", "getPackageMultiRoomTravelerWidgetViewModel", "()Lcom/expedia/legacy/search/vm/PackageMultiRoomTravelerWidgetViewModel;", "packageMultiRoomTravelerWidgetViewModel", "kotlin.jvm.PlatformType", "hotelPartialDateCheckbox", "getHotelPartialDateCheckbox", "Lws3/x;", "isInfantInLapObserver", "Lws3/x;", "()Lws3/x;", "Lvt3/e;", "hotelPartialDateCheckboxUpdate", "Lvt3/e;", "getHotelPartialDateCheckboxUpdate", "()Lvt3/e;", "hotelPartialDateChecboxFocusUpdate", "getHotelPartialDateChecboxFocusUpdate", "searchParamsObservable", "getSearchParamsObservable", "isSearchDateExpired", "Z", "setSearchDateExpired", "hasSearchSucceedFromDeepLink", "getHasSearchSucceedFromDeepLink", "setHasSearchSucceedFromDeepLink", "packageParamsBuilder", "Lcom/expedia/bookings/data/packages/PackageSearchParams$Builder;", "getPackageParamsBuilder", "setPackageParamsBuilder", "previousSearchParamsObservable", "getPreviousSearchParamsObservable", "searchResultsSuccessObservable", "getSearchResultsSuccessObservable", "errorUnfilledHotelPartialDatesObservable", "getErrorUnfilledHotelPartialDatesObservable", "errorInDeepLinkPath", "getErrorInDeepLinkPath", "savePackageParamsObservable", "getSavePackageParamsObservable", "Lcom/expedia/flights/search/params/FlightServiceClassType$CabinCode;", "flightCabinClassObserver", "getFlightCabinClassObserver", "multiRoomAdultTravelerObserver", "getMultiRoomAdultTravelerObserver", "multiRoomChildrenAgesTravelerObserver", "getMultiRoomChildrenAgesTravelerObserver", "performSearchObserver", "getPerformSearchObserver", "Lcom/expedia/legacy/search/vm/PackageSuggestionAdapterViewModel;", "originSuggestionAdapterViewModel$delegate", "getOriginSuggestionAdapterViewModel", "()Lcom/expedia/legacy/search/vm/PackageSuggestionAdapterViewModel;", "originSuggestionAdapterViewModel", "destinationSuggestionAdapterViewModel$delegate", "getDestinationSuggestionAdapterViewModel", "destinationSuggestionAdapterViewModel", "Lcom/expedia/legacy/search/vm/PackagesHCSuggestionAdapterViewModel;", "packagesHCSuggestionAdapterViewModel$delegate", "getPackagesHCSuggestionAdapterViewModel", "()Lcom/expedia/legacy/search/vm/PackagesHCSuggestionAdapterViewModel;", "packagesHCSuggestionAdapterViewModel", "cabinClassWidgetVisibilityObserver", "getCabinClassWidgetVisibilityObserver", "partialStayVisibilityObserver", "getPartialStayVisibilityObserver", "driverAgeVisibilityObserver", "getDriverAgeVisibilityObserver", "showMultipleRoomsObserver", "getShowMultipleRoomsObserver", "originCardViewVisibilityObserver", "getOriginCardViewVisibilityObserver", "updateMultiRoomObservable", "getUpdateMultiRoomObservable", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "getPackageType", "()Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "setPackageType", "packageFCWebViewObservable", "getPackageFCWebViewObservable", "setPackageFCWebViewObservable", "(Lvt3/e;)V", "packageHCWebViewObservable", "getPackageHCWebViewObservable", "setPackageHCWebViewObservable", "packageFHCWebViewObservable", "getPackageFHCWebViewObservable", "setPackageFHCWebViewObservable", "resetErrorViewsObservable", "getResetErrorViewsObservable", "errorDriverAgeObservable", "getErrorDriverAgeObservable", "driverAgeCheckboxUpdateSubject", "getDriverAgeCheckboxUpdateSubject", "driverAgeUpdateSubject", "getDriverAgeUpdateSubject", "fhAndFCPackageSearchParamsBuilder", "hcPackageSearchParamsBuilder", "fhcPackageSearchParamsBuilder", "isValidateForFHAndFCCalled", "isValidateForHCCalled", "isValidateForFHCCalled", "Lokhttp3/HttpUrl;", "e3EndpointHttpUrl$delegate", "getE3EndpointHttpUrl", "()Lokhttp3/HttpUrl;", "e3EndpointHttpUrl", "carDriverAgeInfoMessage$delegate", "getCarDriverAgeInfoMessage", "carDriverAgeInfoMessage", "carDriverAgeInfoTitle$delegate", "getCarDriverAgeInfoTitle", "carDriverAgeInfoTitle", "searchObserver", "getSearchObserver", "originLocationObserver", "getOriginLocationObserver", "destinationLocationObserver", "getDestinationLocationObserver", "hasValidHotelPartialDatesObservable", "getHasValidHotelPartialDatesObservable", "hotelPartialDateCalendarViewModel", "Lcom/expedia/legacy/search/vm/PackageCalendarViewModel;", "getHotelPartialDateCalendarViewModel", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PackageSearchViewModel extends BaseSearchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final AbstractC78335e<Boolean> cabinClassWidgetVisibilityObserver;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final CalendarTracking calendarTracking;

    /* renamed from: carDriverAgeInfoMessage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carDriverAgeInfoMessage;

    /* renamed from: carDriverAgeInfoTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carDriverAgeInfoTitle;

    @NotNull
    private final CoroutineNetworkErrorHandler coroutineErrorHandler;

    @NotNull
    private TravelerSelectorInputConfig currentConfig;

    @NotNull
    private TravelerSelectionInfo currentTravelerSelectorInfo;

    @NotNull
    private final PackageRecentSearchDAO dao;

    @NotNull
    private final InterfaceC80856x<SuggestionV4> destinationLocationObserver;

    /* renamed from: destinationSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy destinationSuggestionAdapterViewModel;

    @NotNull
    private final AbstractC78335e<Boolean> driverAgeCheckboxUpdateSubject;

    @NotNull
    private final AbstractC78335e<Integer> driverAgeUpdateSubject;

    @NotNull
    private final AbstractC78335e<Boolean> driverAgeVisibilityObserver;

    /* renamed from: e3EndpointHttpUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy e3EndpointHttpUrl;

    @NotNull
    private final EndpointProviderInterface e3EndpointProviderInterface;

    @NotNull
    private final C78332b<String> errorDriverAgeObservable;

    @NotNull
    private final C78332b<Unit> errorInDeepLinkPath;

    @NotNull
    private final C78332b<Unit> errorUnfilledHotelPartialDatesObservable;

    @NotNull
    private final FeatureSource featureProvider;

    @NotNull
    private PackageSearchParams.Builder fhAndFCPackageSearchParamsBuilder;

    @NotNull
    private PackageSearchParams.Builder fhcPackageSearchParamsBuilder;

    @NotNull
    private final InterfaceC80856x<FlightServiceClassType.CabinCode> flightCabinClassObserver;
    private boolean hasSearchSucceedFromDeepLink;

    @NotNull
    private final C78332b<Boolean> hasValidHotelPartialDatesObservable;

    @NotNull
    private PackageSearchParams.Builder hcPackageSearchParamsBuilder;

    @NotNull
    private final PackageCalendarViewModel hotelPartialDateCalendarViewModel;

    @NotNull
    private final C78332b<Boolean> hotelPartialDateChecboxFocusUpdate;

    @NotNull
    private final C78332b<Boolean> hotelPartialDateCheckbox;

    @NotNull
    private final AbstractC78335e<Boolean> hotelPartialDateCheckboxUpdate;

    @NotNull
    private final InterfaceC80856x<Boolean> isInfantInLapObserver;
    private boolean isSearchDateExpired;
    private boolean isValidateForFHAndFCCalled;
    private boolean isValidateForFHCCalled;
    private boolean isValidateForHCCalled;

    @NotNull
    private final AbstractC80849q<Location> locationObservable;

    @NotNull
    private final InterfaceC80856x<Map<Integer, Integer>> multiRoomAdultTravelerObserver;

    @NotNull
    private final InterfaceC80856x<Map<Integer, List<Integer>>> multiRoomChildrenAgesTravelerObserver;

    @NotNull
    private final AbstractC78335e<Boolean> originCardViewVisibilityObserver;

    @NotNull
    private final InterfaceC80856x<SuggestionV4> originLocationObserver;

    /* renamed from: originSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy originSuggestionAdapterViewModel;

    @NotNull
    private final PackageConfig packageConfig;

    @NotNull
    private AbstractC78335e<PackageSearchParams> packageFCWebViewObservable;

    @NotNull
    private AbstractC78335e<PackageSearchParams> packageFHCWebViewObservable;

    @NotNull
    private AbstractC78335e<PackageSearchParams> packageHCWebViewObservable;

    /* renamed from: packageMultiRoomTravelerWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy packageMultiRoomTravelerWidgetViewModel;

    @NotNull
    private PackageSearchParams.Builder packageParamsBuilder;

    @NotNull
    private final PackageSearchClickStreamTracking packageSearchClickStreamTracking;

    @NotNull
    private final PackagesSearchTracking packageTracking;

    @NotNull
    private PackageSearchParams.PackageType packageType;

    /* renamed from: packagesHCSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy packagesHCSuggestionAdapterViewModel;

    @NotNull
    private final PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil;

    @NotNull
    private final PackagesWebViewNavUtils packagesWebViewNavUtils;

    @NotNull
    private final AbstractC78335e<Boolean> partialStayVisibilityObserver;

    @NotNull
    private final InterfaceC80856x<PackageSearchParams> performSearchObserver;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final C78332b<PackageSearchParams> previousSearchParamsObservable;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    /* renamed from: recentSearchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy recentSearchViewModel;

    @NotNull
    private final C78332b<Unit> resetErrorViewsObservable;

    @NotNull
    private final IFetchResources resourceSource;

    @NotNull
    private final C78332b<PackageSearchParams> savePackageParamsObservable;

    @NotNull
    private final InterfaceC80856x<Unit> searchObserver;

    @NotNull
    private final C78332b<PackageSearchParams> searchParamsObservable;

    @NotNull
    private final C78332b<PackageSearchParams> searchResultsSuccessObservable;

    @NotNull
    private final SearchSuggestionRepository searchSuggestionRepository;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final AbstractC78335e<Boolean> showMultipleRoomsObserver;
    private final int singleRoomCount;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final ISuggestionV4Services suggestionServices;

    @NotNull
    private final ISuggestionV4Utils suggestionUtils;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    /* renamed from: tooltipViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tooltipViewModel;

    @NotNull
    private TravelerSelectionInfo travelerSelectionFCInfo;

    @NotNull
    private TravelerSelectionInfo travelerSelectionHCInfo;

    @NotNull
    private TravelerSelectionInfo travelerSelectionHFCInfo;

    @NotNull
    private TravelerSelectionInfo travelerSelectionHFInfo;

    @NotNull
    private final C78332b<Pair<String, String>> travelersAndRoomsTextInfo;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    @NotNull
    private final AbstractC78335e<PackageSearchParams> updateMultiRoomObservable;

    /* compiled from: PackageSearchViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackageSearchParams.PackageType.values().length];
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_CAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageSearchParams.PackageType.HOTEL_CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageSearchParams.PackageType.FLIGHT_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageSearchViewModel(@NotNull StringSource stringSource, @NotNull IFetchResources resourceSource, @NotNull SharedPreferences sharedPreferences, @NotNull PackageRecentSearchDAO dao, @NotNull IPOSInfoProvider posInfoProvider, @NotNull PackagesSearchTracking packageTracking, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnlEvaluator, @NotNull AbstractC80849q<Location> locationObservable, @NotNull ISuggestionV4Services suggestionServices, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull EndpointProviderInterface e3EndpointProviderInterface, @NotNull FeatureSource featureProvider, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull AppTestingStateSource appTestingStateSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull PackagesWebViewNavUtils packagesWebViewNavUtils, @NotNull PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, @NotNull PackageSearchClickStreamTracking packageSearchClickStreamTracking, @NotNull PackageConfig packageConfig, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull CoroutineNetworkErrorHandler coroutineErrorHandler) {
        super(stringSource);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(packageTracking, "packageTracking");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(locationObservable, "locationObservable");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(e3EndpointProviderInterface, "e3EndpointProviderInterface");
        Intrinsics.checkNotNullParameter(featureProvider, "featureProvider");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(packagesWebViewNavUtils, "packagesWebViewNavUtils");
        Intrinsics.checkNotNullParameter(packagesSearchParamsHistoryUtil, "packagesSearchParamsHistoryUtil");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(packageSearchClickStreamTracking, "packageSearchClickStreamTracking");
        Intrinsics.checkNotNullParameter(packageConfig, "packageConfig");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(coroutineErrorHandler, "coroutineErrorHandler");
        this.stringSource = stringSource;
        this.resourceSource = resourceSource;
        this.sharedPreferences = sharedPreferences;
        this.dao = dao;
        this.posInfoProvider = posInfoProvider;
        this.packageTracking = packageTracking;
        this.abTestEvaluator = abTestEvaluator;
        this.tnlEvaluator = tnlEvaluator;
        this.locationObservable = locationObservable;
        this.suggestionServices = suggestionServices;
        this.suggestionUtils = suggestionUtils;
        this.e3EndpointProviderInterface = e3EndpointProviderInterface;
        this.featureProvider = featureProvider;
        this.searchSuggestionRepository = searchSuggestionRepository;
        this.appTestingStateSource = appTestingStateSource;
        this.pointOfSaleSource = pointOfSaleSource;
        this.packagesWebViewNavUtils = packagesWebViewNavUtils;
        this.packagesSearchParamsHistoryUtil = packagesSearchParamsHistoryUtil;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.calendarTracking = calendarTracking;
        this.packageSearchClickStreamTracking = packageSearchClickStreamTracking;
        this.packageConfig = packageConfig;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.coroutineErrorHandler = coroutineErrorHandler;
        this.singleRoomCount = 1;
        C78332b<Pair<String, String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.travelersAndRoomsTextInfo = c78332bM246056c;
        CalendarRules rules$default = CalendarRulesProvider.DefaultImpls.getRules$default(new PackageCalendarRulesProvider(resourceSource, featureProvider), null, 1, null);
        this.calendarRules = rules$default;
        this.travelerSelectionHFInfo = packageConfig.getPackageHFdefaultInfo();
        this.travelerSelectionHCInfo = packageConfig.getPackageHCdefaultInfo();
        this.travelerSelectionHFCInfo = packageConfig.getPackageHFCdefaultInfo();
        this.travelerSelectionFCInfo = packageConfig.getPackageFCdefaultInfo();
        this.currentTravelerSelectorInfo = this.travelerSelectionHFInfo;
        this.currentConfig = packageConfig.getPackageHFconfig();
        this.tooltipViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.tooltipViewModel_delegate$lambda$0(this.f53158d);
            }
        });
        this.recentSearchViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.recentSearchViewModel_delegate$lambda$1(this.f53173d);
            }
        });
        this.packageMultiRoomTravelerWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.packageMultiRoomTravelerWidgetViewModel_delegate$lambda$2(this.f53174d);
            }
        });
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hotelPartialDateCheckbox = c78332bM246056c2;
        this.isInfantInLapObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.isInfantInLapObserver$lambda$3(this.f53159d, ((Boolean) obj).booleanValue());
            }
        });
        C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.hotelPartialDateCheckboxUpdate = c78331aM246046c;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.hotelPartialDateChecboxFocusUpdate = c78332bM246056c3;
        C78332b<PackageSearchParams> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.searchParamsObservable = c78332bM246056c4;
        this.packageParamsBuilder = new PackageSearchParams.Builder(rules$default.getMaxDuration(), rules$default.getMaxRangeFromToday());
        C78332b<PackageSearchParams> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.previousSearchParamsObservable = c78332bM246056c5;
        C78332b<PackageSearchParams> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.searchResultsSuccessObservable = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.errorUnfilledHotelPartialDatesObservable = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.errorInDeepLinkPath = c78332bM246056c8;
        C78332b<PackageSearchParams> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.savePackageParamsObservable = c78332bM246056c9;
        this.flightCabinClassObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.flightCabinClassObserver$lambda$4(this.f53160d, (FlightServiceClassType.CabinCode) obj);
            }
        });
        this.multiRoomAdultTravelerObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.multiRoomAdultTravelerObserver$lambda$5(this.f53161d, (Map) obj);
            }
        });
        this.multiRoomChildrenAgesTravelerObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.multiRoomChildrenAgesTravelerObserver$lambda$6(this.f53162d, (Map) obj);
            }
        });
        this.performSearchObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.performSearchObserver$lambda$7(this.f53163d, (PackageSearchParams) obj);
            }
        });
        this.originSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.originSuggestionAdapterViewModel_delegate$lambda$8(this.f53164d);
            }
        });
        this.destinationSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.destinationSuggestionAdapterViewModel_delegate$lambda$9(this.f53165d);
            }
        });
        this.packagesHCSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.packagesHCSuggestionAdapterViewModel_delegate$lambda$10(this.f53166d);
            }
        });
        C78332b c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.cabinClassWidgetVisibilityObserver = c78332bM246056c10;
        C78332b c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.partialStayVisibilityObserver = c78332bM246056c11;
        C78332b c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.driverAgeVisibilityObserver = c78332bM246056c12;
        C78332b c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.showMultipleRoomsObserver = c78332bM246056c13;
        C78332b c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.originCardViewVisibilityObserver = c78332bM246056c14;
        C78332b c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.updateMultiRoomObservable = c78332bM246056c15;
        this.packageType = PackageSearchParams.PackageType.FLIGHT_HOTEL;
        C78332b c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.packageFCWebViewObservable = c78332bM246056c16;
        C78332b c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.packageHCWebViewObservable = c78332bM246056c17;
        C78332b c78332bM246056c18 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c18, "create(...)");
        this.packageFHCWebViewObservable = c78332bM246056c18;
        C78332b<Unit> c78332bM246056c19 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c19, "create(...)");
        this.resetErrorViewsObservable = c78332bM246056c19;
        C78332b<String> c78332bM246056c20 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c20, "create(...)");
        this.errorDriverAgeObservable = c78332bM246056c20;
        C78331a c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.driverAgeCheckboxUpdateSubject = c78331aM246046c2;
        C78331a c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.driverAgeUpdateSubject = c78331aM246046c3;
        this.fhAndFCPackageSearchParamsBuilder = this.packageParamsBuilder;
        this.hcPackageSearchParamsBuilder = new PackageSearchParams.Builder(rules$default.getMaxDuration(), rules$default.getMaxRangeFromToday());
        this.fhcPackageSearchParamsBuilder = new PackageSearchParams.Builder(rules$default.getMaxDuration(), rules$default.getMaxRangeFromToday());
        this.e3EndpointHttpUrl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.e3EndpointHttpUrl_delegate$lambda$11(this.f53167d);
            }
        });
        c78332bM246056c5.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PackageSearchParams packageSearchParams) {
                if (packageSearchParams.getIsFromDeepLink()) {
                    PackageSearchViewModel packageSearchViewModel = PackageSearchViewModel.this;
                    Intrinsics.m123812g(packageSearchParams);
                    packageSearchViewModel.setUpViewsForDeepLink(packageSearchParams);
                } else {
                    PackageSearchViewModel packageSearchViewModel2 = PackageSearchViewModel.this;
                    Intrinsics.m123812g(packageSearchParams);
                    packageSearchViewModel2.setupViewModelFromPastSearch(packageSearchParams);
                }
            }
        });
        getCalendarViewModel().getDateSelectionChanged().filter(new InterfaceC88527q() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.2
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean bool) {
                Intrinsics.m123812g(bool);
                return bool.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                PackageSearchViewModel.this.getHotelPartialDateCalendarViewModel().getDatesUpdated().onNext(new CalendarViewModel.TripDates(null, null));
            }
        });
        c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                PackageSearchParams.Builder paramsBuilder = PackageSearchViewModel.this.getParamsBuilder();
                Intrinsics.m123812g(bool);
                paramsBuilder.setHotelPartialDatesEnabled(bool.booleanValue());
                PackageSearchViewModel.this.getRequiredSearchParamsObserver().onNext(Unit.f159932a);
                PackageSearchViewModel.this.getPackageTracking().trackPackagesPartialHotelDatesSelection(bool.booleanValue());
            }
        });
        if (isUserBucketedToRecentSearchesTest()) {
            getRecentSearchViewModel().getFetchRecentSearchesObservable().onNext(Unit.f159932a);
            getRecentSearchViewModel().getSelectedRecentSearch().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.5
                @Override // zs3.InterfaceC88517g
                public final void accept(RecentSearch recentSearch) {
                    if (recentSearch instanceof PackageRecentSearch) {
                        PackageRecentSearch packageRecentSearch = (PackageRecentSearch) recentSearch;
                        PackageSearchViewModel.this.getRecentSearchViewModel().setPackageTypeForTracking(packageRecentSearch.getPackageType());
                        PackageSearchViewModel.this.getHotelPartialDateCheckboxUpdate().onNext(Boolean.FALSE);
                        PackageSearchViewModel.this.getPreviousSearchParamsObservable().onNext(PackageSearchViewModel.this.convertRecentSearchToSearchParams(packageRecentSearch));
                        PackageSearchViewModel.this.getSearchObserver().onNext(Unit.f159932a);
                    }
                }
            });
            c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.6
                @Override // zs3.InterfaceC88517g
                public final void accept(PackageSearchParams packageSearchParams) {
                    PackageSearchViewModel.this.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(packageSearchParams);
                }
            });
        }
        this.carDriverAgeInfoMessage = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.carDriverAgeInfoMessage_delegate$lambda$12(this.f53168d);
            }
        });
        this.carDriverAgeInfoTitle = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageSearchViewModel.carDriverAgeInfoTitle_delegate$lambda$13(this.f53169d);
            }
        });
        this.searchObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.searchObserver$lambda$20(this.f53170d, (Unit) obj);
            }
        });
        this.originLocationObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.originLocationObserver$lambda$21(this.f53171d, (SuggestionV4) obj);
            }
        });
        this.destinationLocationObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.legacy.search.vm.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageSearchViewModel.destinationLocationObserver$lambda$22(this.f53172d, (SuggestionV4) obj);
            }
        });
        C78332b<Boolean> c78332bM246056c21 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c21, "create(...)");
        this.hasValidHotelPartialDatesObservable = c78332bM246056c21;
        PackageCalendarViewModel packageCalendarViewModel = new PackageCalendarViewModel(true, stringSource, CalendarRulesProvider.DefaultImpls.getRules$default(new PackageCalendarRulesProvider(resourceSource, featureProvider), null, 1, null), abTestEvaluator, udsDatePickerFactory, calendarTracking);
        this.hotelPartialDateCalendarViewModel = packageCalendarViewModel;
        packageCalendarViewModel.getDatesUpdated().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel.7
            @Override // zs3.InterfaceC88517g
            public final void accept(CalendarViewModel.TripDates tripDates) {
                PackageSearchViewModel.this.hotelPartialDatesUpdated(tripDates.getStartDate(), tripDates.getEndDate());
            }
        });
    }

    private final HttpUrl.Builder addCabinClassQueryParameter(HttpUrl.Builder builder, String str) {
        String trackCode = (str != null ? FlightServiceClassType.getCabinCodeForFlights(str) : FlightServiceClassType.CabinCode.COACH).getTrackCode();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = trackCode.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return builder.addQueryParameter("cabinClass", lowerCase);
    }

    private final LocalDate adjustEndDate(LocalDate start, LocalDate end) {
        return (start == null || !(end == null || end.isEqual(start))) ? end : start.plusDays(1);
    }

    public static /* synthetic */ PackageSearchParams buildPackageSearchParams$default(PackageSearchViewModel packageSearchViewModel, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return packageSearchViewModel.buildPackageSearchParams(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String carDriverAgeInfoMessage_delegate$lambda$12(PackageSearchViewModel packageSearchViewModel) {
        return packageSearchViewModel.stringSource.fetch(C10001R.string.car_driver_age_info_msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String carDriverAgeInfoTitle_delegate$lambda$13(PackageSearchViewModel packageSearchViewModel) {
        return packageSearchViewModel.stringSource.fetch(C16389R.string.package_driver_age_info_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destinationLocationObserver$lambda$22(PackageSearchViewModel packageSearchViewModel, SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        packageSearchViewModel.getParamsBuilder().destination(suggestion);
        C78332b<String> formattedDestinationObservable = packageSearchViewModel.getFormattedDestinationObservable();
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        formattedDestinationObservable.onNext(htmlCompat.stripHtml(displayNameOrAnyAvailable));
        InterfaceC80856x<Unit> requiredSearchParamsObserver = packageSearchViewModel.getRequiredSearchParamsObserver();
        Unit unit = Unit.f159932a;
        requiredSearchParamsObserver.onNext(unit);
        if (packageSearchViewModel.getParamsBuilder().hasDestinationLocation()) {
            String displayNameOrAnyAvailable2 = suggestion.regionNames.getDisplayNameOrAnyAvailable();
            Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable2, "getDisplayNameOrAnyAvailable(...)");
            packageSearchViewModel.trackSearchFormDestinationInteraction(displayNameOrAnyAvailable2);
        }
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.legacy.search.vm.PackageSearchViewModel$destinationSuggestionAdapterViewModel$2$packageSuggestionAdapterViewModel$1] */
    public static final C15980x45124e4f destinationSuggestionAdapterViewModel_delegate$lambda$9(final PackageSearchViewModel packageSearchViewModel) {
        final StringSource stringSource = packageSearchViewModel.stringSource;
        final ISuggestionV4Utils iSuggestionV4Utils = packageSearchViewModel.suggestionUtils;
        final ISuggestionV4Services iSuggestionV4Services = packageSearchViewModel.suggestionServices;
        final IPOSInfoProvider iPOSInfoProvider = packageSearchViewModel.posInfoProvider;
        final AppTestingStateSource appTestingStateSource = packageSearchViewModel.appTestingStateSource;
        final ABTestEvaluator aBTestEvaluator = packageSearchViewModel.abTestEvaluator;
        return new PackageSuggestionAdapterViewModel(stringSource, iSuggestionV4Utils, iSuggestionV4Services, iPOSInfoProvider, appTestingStateSource, aBTestEvaluator) { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel$destinationSuggestionAdapterViewModel$2$packageSuggestionAdapterViewModel$1
            @Override // com.expedia.legacy.search.p123vm.PackageSuggestionAdapterViewModel
            public String getPackageType() {
                return this.this$0.getSelectedTabsPackageType();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpUrl e3EndpointHttpUrl_delegate$lambda$11(PackageSearchViewModel packageSearchViewModel) {
        return packageSearchViewModel.e3EndpointProviderInterface.getE3EndpointAsHttpUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightCabinClassObserver$lambda$4(PackageSearchViewModel packageSearchViewModel, FlightServiceClassType.CabinCode cabinCode) {
        Intrinsics.checkNotNullParameter(cabinCode, "cabinCode");
        packageSearchViewModel.getParamsBuilder().flightCabinClass(FlightServiceClassType.getMIDCabinClassRequestName(cabinCode));
        return Unit.f159932a;
    }

    private final CharSequence getCalendarBottomText() {
        if (!(getCalendarViewModel() instanceof PackageCalendarViewModel)) {
            return "";
        }
        CalendarViewModel calendarViewModel = getCalendarViewModel();
        Intrinsics.m123813h(calendarViewModel, "null cannot be cast to non-null type com.expedia.legacy.search.vm.PackageCalendarViewModel");
        return ((PackageCalendarViewModel) calendarViewModel).getBottomNoteText();
    }

    private final HttpUrl getE3EndpointHttpUrl() {
        return (HttpUrl) this.e3EndpointHttpUrl.getValue();
    }

    private final Map<Integer, Integer> getMultiRoomAdults(String adultsString) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (StringsKt.m130352t1(adultsString).toString().length() == 0) {
            return linkedHashMap;
        }
        int i14 = 0;
        for (Object obj : StringsKt.split$default(adultsString, new String[]{","}, false, 0, 6, null)) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            linkedHashMap.put(Integer.valueOf(i15), Integer.valueOf(Integer.parseInt((String) obj)));
            i14 = i15;
        }
        return linkedHashMap;
    }

    private final Map<Integer, List<Integer>> getMultiRoomChildren(String childrenString) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (StringsKt.m130352t1(childrenString).toString().length() == 0) {
            return linkedHashMap;
        }
        int i14 = 0;
        for (Object obj : StringsKt.split$default(childrenString, new String[]{"_"}, false, 0, 6, null)) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            String str = (String) obj;
            if (StringsKt.m130352t1(str).toString().length() != 0) {
                Integer numValueOf = Integer.valueOf(i15);
                List listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((String) it.next()));
                }
                linkedHashMap.put(numValueOf, arrayList);
            }
            i14 = i15;
        }
        return linkedHashMap;
    }

    private final String getODPairIDsTag(PackageSearchParams searchParams) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        SuggestionV4.HierarchyInfo hierarchyInfo3;
        SuggestionV4.Airport airport3;
        SuggestionV4.HierarchyInfo hierarchyInfo4;
        SuggestionV4.Airport airport4;
        SuggestionV4 origin = searchParams.getOrigin();
        String str7 = "";
        if (origin == null || (hierarchyInfo4 = origin.hierarchyInfo) == null || (airport4 = hierarchyInfo4.airport) == null || (str = airport4.multicity) == null) {
            str = "";
        }
        SuggestionV4 destination = searchParams.getDestination();
        if (destination == null || (hierarchyInfo3 = destination.hierarchyInfo) == null || (airport3 = hierarchyInfo3.airport) == null || (str2 = airport3.multicity) == null) {
            str2 = "";
        }
        SuggestionV4 origin2 = searchParams.getOrigin();
        if (origin2 == null || (hierarchyInfo2 = origin2.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null || (str3 = airport2.airportCode) == null) {
            str3 = "";
        }
        SuggestionV4 destination2 = searchParams.getDestination();
        if (destination2 == null || (hierarchyInfo = destination2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null || (str4 = airport.airportCode) == null) {
            str4 = "";
        }
        SuggestionV4 origin3 = searchParams.getOrigin();
        if (origin3 == null || (str5 = origin3.gaiaId) == null) {
            str5 = "";
        }
        SuggestionV4 destination3 = searchParams.getDestination();
        if (destination3 != null && (str6 = destination3.gaiaId) != null) {
            str7 = str6;
        }
        return str + "|" + str2 + "|" + str3 + "|" + str4 + "|" + str5 + "|" + str7;
    }

    private final SuggestionV4 getObjectFromJSON(String json) throws JsonSyntaxException {
        Object objM53906l = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53935c().m53906l(json, SuggestionV4.class);
        Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
        return (SuggestionV4) objM53906l;
    }

    private final HttpUrl.Builder getPackageWebViewUrlBuilderForHCAndFHC(PackageSearchParams searchParams) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.RegionNames regionNames;
        DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern("yyyy-MM-dd");
        SuggestionV4 destination = searchParams.getDestination();
        String str = (destination == null || (regionNames = destination.regionNames) == null) ? null : regionNames.fullName;
        String destinationId = searchParams.getDestinationId();
        SuggestionV4 destination2 = searchParams.getDestination();
        String str2 = (destination2 == null || (hierarchyInfo = destination2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode;
        LocalDate startDate = searchParams.getStartDate();
        String string = startDate != null ? startDate.toString(dateTimeFormatterForPattern) : null;
        LocalDate endDate = searchParams.getEndDate();
        HttpUrl.Builder builderAddQueryParameter = new HttpUrl.Builder().scheme(getE3EndpointHttpUrl().scheme()).host(getE3EndpointHttpUrl().host()).addPathSegments("flexibleshopping").addQueryParameter("destination", str).addQueryParameter("destinationId", destinationId).addQueryParameter("ttla", str2).addQueryParameter("fromDate", string).addQueryParameter("toDate", endDate != null ? endDate.toString(dateTimeFormatterForPattern) : null).addQueryParameter("numberOfRooms", String.valueOf(searchParams.getMultiRoomAdults().size()));
        int size = searchParams.getMultiRoomAdults().size();
        if (1 <= size) {
            int i14 = 1;
            while (true) {
                builderAddQueryParameter.addQueryParameter("adultsPerRoom[" + i14 + "]", String.valueOf(searchParams.getMultiRoomAdults().get(Integer.valueOf(i14))));
                if (i14 == size) {
                    break;
                }
                i14++;
            }
        }
        int size2 = searchParams.getMultiRoomChildren().size();
        if (1 <= size2) {
            int i15 = 1;
            while (true) {
                String str3 = "childrenPerRoom[" + i15 + "]";
                List<Integer> list = searchParams.getMultiRoomChildren().get(Integer.valueOf(i15));
                builderAddQueryParameter.addQueryParameter(str3, String.valueOf(list != null ? Integer.valueOf(list.size()) : null));
                if (i15 == size2) {
                    break;
                }
                i15++;
            }
        }
        int size3 = searchParams.getMultiRoomChildren().size();
        if (1 <= size3) {
            int i16 = 1;
            while (true) {
                List<Integer> list2 = searchParams.getMultiRoomChildren().get(Integer.valueOf(i16));
                int size4 = list2 != null ? list2.size() : 0;
                if (1 <= size4) {
                    int i17 = 1;
                    while (true) {
                        String str4 = "childAges[" + i16 + "][" + i17 + "]";
                        List<Integer> list3 = searchParams.getMultiRoomChildren().get(Integer.valueOf(i16));
                        builderAddQueryParameter.addQueryParameter(str4, String.valueOf(list3 != null ? list3.get(i17 - 1) : null));
                        if (i17 == size4) {
                            break;
                        }
                        i17++;
                    }
                }
                if (i16 == size3) {
                    break;
                }
                i16++;
            }
        }
        builderAddQueryParameter.addQueryParameter("infantsInSeats", Intrinsics.m123810e(searchParams.getInfantsInSeats(), Boolean.TRUE) ? "1" : "0");
        builderAddQueryParameter.addQueryParameter(CarSearchUrlQueryParams.PARAM_MICID, "App.Package.WebView");
        if (Intrinsics.m123810e(searchParams.getDriverCheckboxEnabled(), Boolean.FALSE)) {
            builderAddQueryParameter.addQueryParameter("driverAge", String.valueOf(searchParams.getDriverAge()));
        }
        return builderAddQueryParameter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSelectedTabsPackageType() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.packageType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? "FH" : PackagesConstants.UDP_PAGE_ID : "FHC" : "FC";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hotelPartialDatesUpdated(LocalDate startDate, LocalDate endDate) {
        updateCalendar(this.hotelPartialDateCalendarViewModel, startDate, endDate);
        LocalDate localDateAdjustEndDate = adjustEndDate(startDate, endDate);
        this.hotelPartialDateCalendarViewModel.setTripDates(new CalendarViewModel.TripDates(startDate, localDateAdjustEndDate));
        getParamsBuilder().hotelPartialStayDates(startDate, localDateAdjustEndDate);
        this.hasValidHotelPartialDatesObservable.onNext(Boolean.valueOf(getParamsBuilder().hasPartialDatesIfRequired()));
        getRequiredSearchParamsObserver().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit isInfantInLapObserver$lambda$3(PackageSearchViewModel packageSearchViewModel, boolean z14) {
        packageSearchViewModel.getParamsBuilder().infantSeatingInLap(z14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit multiRoomAdultTravelerObserver$lambda$5(PackageSearchViewModel packageSearchViewModel, Map adults) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(adults);
        packageSearchViewModel.getParamsBuilder().multiRoomAdults(linkedHashMap);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit multiRoomChildrenAgesTravelerObserver$lambda$6(PackageSearchViewModel packageSearchViewModel, Map children) {
        Intrinsics.checkNotNullParameter(children, "children");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(children);
        packageSearchViewModel.getParamsBuilder().multiRoomChildren(linkedHashMap);
        return Unit.f159932a;
    }

    private final void onTabSwitchToFC() {
        AbstractC78335e<Boolean> abstractC78335e = this.cabinClassWidgetVisibilityObserver;
        Boolean bool = Boolean.FALSE;
        abstractC78335e.onNext(bool);
        this.partialStayVisibilityObserver.onNext(bool);
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        if (shouldShowDriverAgeCheckbox()) {
            this.driverAgeVisibilityObserver.onNext(Boolean.TRUE);
            showDriverAgeFormField(currentParamsForTabSwitch);
        } else {
            this.driverAgeVisibilityObserver.onNext(bool);
        }
        PackageSearchParams.Builder builder = this.packageParamsBuilder;
        Integer num = currentParamsForTabSwitch.getMultiRoomAdults().get(1);
        builder.multiRoomAdults(C41076s.m123584f(TuplesKt.m122991a(1, Integer.valueOf(num != null ? num.intValue() : 1))));
        PackageSearchParams.Builder builder2 = this.packageParamsBuilder;
        List<Integer> listM123527n = currentParamsForTabSwitch.getMultiRoomChildren().get(1);
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        builder2.multiRoomChildren(C41076s.m123584f(TuplesKt.m122991a(1, listM123527n)));
        this.updateMultiRoomObservable.onNext(this.packageParamsBuilder.getCurrentParamsForTabSwitch());
        this.showMultipleRoomsObserver.onNext(bool);
        getCalendarViewModel().getBottomNoteTextObservable().onNext("");
        this.originCardViewVisibilityObserver.onNext(Boolean.TRUE);
        if (!this.isValidateForFHAndFCCalled || this.packageParamsBuilder.areRequiredParamsFilledForPackageFC()) {
            this.resetErrorViewsObservable.onNext(Unit.f159932a);
        } else {
            validateFieldsForPackageFC();
        }
    }

    private final void onTabSwitchToFH() {
        this.driverAgeVisibilityObserver.onNext(Boolean.FALSE);
        if (!this.isValidateForFHAndFCCalled || this.packageParamsBuilder.areRequiredParamsFilled()) {
            this.resetErrorViewsObservable.onNext(Unit.f159932a);
        } else {
            validateFieldsForPackageFHorFHC();
        }
    }

    private final void onTabSwitchToFHC() {
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        if (shouldShowDriverAgeCheckbox()) {
            this.driverAgeVisibilityObserver.onNext(Boolean.TRUE);
            showDriverAgeFormField(currentParamsForTabSwitch);
        } else {
            this.driverAgeVisibilityObserver.onNext(Boolean.FALSE);
        }
        this.resetErrorViewsObservable.onNext(Unit.f159932a);
        if (!this.isValidateForFHCCalled || this.packageParamsBuilder.areRequiredParamsFilled()) {
            return;
        }
        validateFieldsForPackageFHorFHC();
    }

    private final void onTabSwitchToHC() {
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        this.updateMultiRoomObservable.onNext(this.packageParamsBuilder.getCurrentParamsForTabSwitch());
        AbstractC78335e<Boolean> abstractC78335e = this.cabinClassWidgetVisibilityObserver;
        Boolean bool = Boolean.FALSE;
        abstractC78335e.onNext(bool);
        this.partialStayVisibilityObserver.onNext(bool);
        AbstractC78335e<Boolean> abstractC78335e2 = this.showMultipleRoomsObserver;
        Boolean bool2 = Boolean.TRUE;
        abstractC78335e2.onNext(bool2);
        if (shouldShowDriverAgeCheckbox()) {
            this.driverAgeVisibilityObserver.onNext(bool2);
            showDriverAgeFormField(currentParamsForTabSwitch);
        } else {
            this.driverAgeVisibilityObserver.onNext(bool);
        }
        getCalendarViewModel().getBottomNoteTextObservable().onNext("");
        this.originCardViewVisibilityObserver.onNext(bool);
        this.resetErrorViewsObservable.onNext(Unit.f159932a);
        if (!this.isValidateForHCCalled || this.packageParamsBuilder.areRequiredParamsFilledForPackageHC()) {
            return;
        }
        validateFieldsForHC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit originLocationObserver$lambda$21(PackageSearchViewModel packageSearchViewModel, SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        packageSearchViewModel.setOriginText(suggestion);
        if (packageSearchViewModel.getParamsBuilder().hasOriginLocation()) {
            String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
            Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
            packageSearchViewModel.trackSearchFormOriginInteraction(displayNameOrAnyAvailable);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.legacy.search.vm.PackageSearchViewModel$originSuggestionAdapterViewModel$2$packageSuggestionAdapterViewModel$1] */
    public static final C15981xf7a59203 originSuggestionAdapterViewModel_delegate$lambda$8(final PackageSearchViewModel packageSearchViewModel) {
        final StringSource stringSource = packageSearchViewModel.stringSource;
        final ISuggestionV4Utils iSuggestionV4Utils = packageSearchViewModel.suggestionUtils;
        final ISuggestionV4Services iSuggestionV4Services = packageSearchViewModel.suggestionServices;
        final IPOSInfoProvider iPOSInfoProvider = packageSearchViewModel.posInfoProvider;
        final AppTestingStateSource appTestingStateSource = packageSearchViewModel.appTestingStateSource;
        final AbstractC80849q<Location> abstractC80849q = packageSearchViewModel.locationObservable;
        final ABTestEvaluator aBTestEvaluator = packageSearchViewModel.abTestEvaluator;
        return new PackageSuggestionAdapterViewModel(stringSource, iSuggestionV4Utils, iSuggestionV4Services, iPOSInfoProvider, appTestingStateSource, abstractC80849q, aBTestEvaluator) { // from class: com.expedia.legacy.search.vm.PackageSearchViewModel$originSuggestionAdapterViewModel$2$packageSuggestionAdapterViewModel$1
            @Override // com.expedia.legacy.search.p123vm.PackageSuggestionAdapterViewModel
            public String getPackageType() {
                return this.this$0.getSelectedTabsPackageType();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageMultiRoomTravelerWidgetViewModel packageMultiRoomTravelerWidgetViewModel_delegate$lambda$2(PackageSearchViewModel packageSearchViewModel) {
        return new PackageMultiRoomTravelerWidgetViewModel(packageSearchViewModel.stringSource, packageSearchViewModel.abTestEvaluator, packageSearchViewModel.packageTracking, packageSearchViewModel.productFlavourFeatureConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesHCSuggestionAdapterViewModel packagesHCSuggestionAdapterViewModel_delegate$lambda$10(PackageSearchViewModel packageSearchViewModel) {
        String strFetch = packageSearchViewModel.stringSource.fetch(C10001R.string.mapsv2_key);
        AutocompleteSessionToken autocompleteSessionTokenNewInstance = AutocompleteSessionToken.newInstance();
        Intrinsics.checkNotNullExpressionValue(autocompleteSessionTokenNewInstance, "newInstance(...)");
        return new PackagesHCSuggestionAdapterViewModel(packageSearchViewModel.suggestionServices, packageSearchViewModel.locationObservable, packageSearchViewModel.suggestionUtils, packageSearchViewModel.stringSource, packageSearchViewModel.searchSuggestionRepository, new GooglePlacesApiQueryParams(strFetch, autocompleteSessionTokenNewInstance, null, null), new GoogleSuggestionTracking(), packageSearchViewModel.posInfoProvider, packageSearchViewModel.appTestingStateSource, packageSearchViewModel.abTestEvaluator);
    }

    private final void performSearchForFHAndFHC() {
        if (getParamsBuilder().build().getIsFromDeepLink()) {
            this.hasSearchSucceedFromDeepLink = true;
        }
        PackageSearchParams.PackageType packageType = this.packageType;
        if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL) {
            this.isValidateForFHAndFCCalled = false;
        } else if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR) {
            this.isValidateForFHCCalled = false;
        }
        this.performSearchObserver.onNext(buildPackageSearchParams$default(this, false, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit performSearchObserver$lambda$7(PackageSearchViewModel packageSearchViewModel, PackageSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        packageSearchViewModel.packageTracking.trackPackageSearchBasedOnPackageType(packageSearchViewModel.packageType);
        packageSearchViewModel.savePackageParamsObservable.onNext(params);
        PackageSearchParams.PackageType packageType = packageSearchViewModel.packageType;
        if (packageType == PackageSearchParams.PackageType.FLIGHT_CAR) {
            if (packageSearchViewModel.isPackageFCNativeEnabled()) {
                packageSearchViewModel.searchParamsObservable.onNext(params);
            } else {
                packageSearchViewModel.packageFCWebViewObservable.onNext(params);
            }
            if (packageSearchViewModel.shouldShowDriverAgeCheckbox() && Intrinsics.m123810e(params.getDriverCheckboxEnabled(), Boolean.FALSE)) {
                packageSearchViewModel.trackDriverAgeCheckboxUnChecked();
            }
            if (packageSearchViewModel.isUserBucketedToRecentSearchesTest()) {
                packageSearchViewModel.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(params);
            }
        } else if (packageType == PackageSearchParams.PackageType.HOTEL_CAR) {
            if (packageSearchViewModel.isPackageHCandFHCEnabled()) {
                packageSearchViewModel.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(params);
                packageSearchViewModel.searchParamsObservable.onNext(params);
            } else {
                packageSearchViewModel.packageHCWebViewObservable.onNext(params);
            }
            if (packageSearchViewModel.shouldShowDriverAgeCheckbox() && Intrinsics.m123810e(params.getDriverCheckboxEnabled(), Boolean.FALSE)) {
                packageSearchViewModel.trackDriverAgeCheckboxUnChecked();
            }
        } else if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR) {
            if (packageSearchViewModel.isPackageHCandFHCEnabled()) {
                packageSearchViewModel.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(params);
                packageSearchViewModel.searchParamsObservable.onNext(params);
            } else {
                packageSearchViewModel.packageFHCWebViewObservable.onNext(params);
            }
            if (packageSearchViewModel.shouldShowDriverAgeCheckbox() && Intrinsics.m123810e(params.getDriverCheckboxEnabled(), Boolean.FALSE)) {
                packageSearchViewModel.trackDriverAgeCheckboxUnChecked();
            }
        } else {
            packageSearchViewModel.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(params);
            packageSearchViewModel.searchParamsObservable.onNext(params);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesRecentSearchViewModel recentSearchViewModel_delegate$lambda$1(PackageSearchViewModel packageSearchViewModel) {
        return new PackagesRecentSearchViewModel(packageSearchViewModel.coroutineErrorHandler, packageSearchViewModel.dao, packageSearchViewModel.packageTracking);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit searchObserver$lambda$20(PackageSearchViewModel packageSearchViewModel, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (packageSearchViewModel.isPackageFCEnabled() && packageSearchViewModel.packageType == PackageSearchParams.PackageType.FLIGHT_CAR) {
            packageSearchViewModel.validateFieldsForPackageFC();
        } else if (packageSearchViewModel.packageType == PackageSearchParams.PackageType.HOTEL_CAR) {
            packageSearchViewModel.validateFieldsForHC();
        } else {
            packageSearchViewModel.validateFieldsForPackageFHorFHC();
        }
        return Unit.f159932a;
    }

    private final void setDriverAgeValue(Integer age) {
        getParamsBuilder().setDriverAge(age);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpViewsForDeepLink(PackageSearchParams packageSearchParams) {
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2;
        LocalDate startDate = packageSearchParams.getStartDate();
        if (startDate == null || !startDate.isEqual(Constants.PACKAGE_DEEPLINK_INVALID_DATE)) {
            datesUpdated(packageSearchParams.getStartDate(), packageSearchParams.getEndDate());
        } else {
            getParamsBuilder().startDate(null);
            getParamsBuilder().endDate(null);
            datesUpdated(null, null);
        }
        boolean z14 = (packageSearchParams.getHotelCheckInDate() == null || packageSearchParams.getHotelCheckOutDate() == null) ? false : true;
        getParamsBuilder().setHotelPartialDatesEnabled(z14);
        this.hotelPartialDateCheckboxUpdate.onNext(Boolean.valueOf(z14));
        this.hotelPartialDateCalendarViewModel.getDatesUpdated().onNext(new CalendarViewModel.TripDates(packageSearchParams.getHotelCheckInDate(), packageSearchParams.getHotelCheckOutDate()));
        SuggestionV4 origin = packageSearchParams.getOrigin();
        if (origin != null) {
            SuggestionV4 origin2 = packageSearchParams.getOrigin();
            String str = (origin2 == null || (regionNames2 = origin2.regionNames) == null) ? null : regionNames2.displayName;
            if (str == null || str.length() == 0) {
                getParamsBuilder().origin(null);
            } else {
                getOriginLocationObserver().onNext(origin);
            }
        }
        SuggestionV4 destination = packageSearchParams.getDestination();
        if (destination != null) {
            SuggestionV4 destination2 = packageSearchParams.getDestination();
            String str2 = (destination2 == null || (regionNames = destination2.regionNames) == null) ? null : regionNames.displayName;
            if (str2 == null || str2.length() == 0) {
                getParamsBuilder().destination(null);
            } else {
                getDestinationLocationObserver().onNext(destination);
            }
        }
        if (packageSearchParams.getMultiRoomAdults().isEmpty()) {
            return;
        }
        this.multiRoomAdultTravelerObserver.onNext(packageSearchParams.getMultiRoomAdults());
        this.multiRoomChildrenAgesTravelerObserver.onNext(packageSearchParams.getMultiRoomChildren());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupViewModelFromPastSearch(PackageSearchParams pastSearchParams) {
        LocalDate localDateNow = LocalDate.now();
        LocalDate startDate = pastSearchParams.getStartDate();
        boolean z14 = startDate != null && startDate.isBefore(localDateNow);
        this.isSearchDateExpired = z14;
        if (!z14) {
            datesUpdated(pastSearchParams.getStartDate(), pastSearchParams.getEndDate());
            LocalDate hotelCheckInDate = pastSearchParams.getHotelCheckInDate();
            LocalDate hotelCheckOutDate = pastSearchParams.getHotelCheckOutDate();
            if (hotelCheckInDate != null && hotelCheckOutDate != null) {
                getParamsBuilder().setHotelPartialDatesEnabled(true);
                this.hotelPartialDateCheckboxUpdate.onNext(Boolean.TRUE);
                this.hotelPartialDateCalendarViewModel.getDatesUpdated().onNext(new CalendarViewModel.TripDates(hotelCheckInDate, hotelCheckOutDate));
            }
        }
        SuggestionV4 origin = pastSearchParams.getOrigin();
        if (origin != null) {
            getOriginLocationObserver().onNext(origin);
        }
        SuggestionV4 destination = pastSearchParams.getDestination();
        if (destination != null) {
            getDestinationLocationObserver().onNext(destination);
        }
        if (!pastSearchParams.getMultiRoomAdults().isEmpty()) {
            this.multiRoomAdultTravelerObserver.onNext(pastSearchParams.getMultiRoomAdults());
            this.multiRoomChildrenAgesTravelerObserver.onNext(pastSearchParams.getMultiRoomChildren());
        }
        if (shouldShowDriverAgeCheckbox()) {
            Boolean driverCheckboxEnabled = pastSearchParams.getDriverCheckboxEnabled();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.m123810e(driverCheckboxEnabled, bool) || pastSearchParams.getDriverAge() == null) {
                this.driverAgeCheckboxUpdateSubject.onNext(Boolean.TRUE);
            } else {
                this.driverAgeCheckboxUpdateSubject.onNext(bool);
                AbstractC78335e<Integer> abstractC78335e = this.driverAgeUpdateSubject;
                Integer driverAge = pastSearchParams.getDriverAge();
                abstractC78335e.onNext(Integer.valueOf(driverAge != null ? driverAge.intValue() : 0));
            }
        }
        getParamsBuilder().setPackageType(pastSearchParams.getPackageType());
        this.packageType = pastSearchParams.getPackageType();
    }

    private final void showDriverAgeFormField(PackageSearchParams packageSearchParams) {
        Integer driverAge = packageSearchParams.getDriverAge();
        int iIntValue = driverAge != null ? driverAge.intValue() : 0;
        Boolean driverCheckboxEnabled = packageSearchParams.getDriverCheckboxEnabled();
        this.driverAgeCheckboxUpdateSubject.onNext(Boolean.valueOf(driverCheckboxEnabled != null ? driverCheckboxEnabled.booleanValue() : true));
        if (iIntValue > 0) {
            this.driverAgeUpdateSubject.onNext(Integer.valueOf(iIntValue));
        } else {
            this.driverAgeUpdateSubject.onNext(-1);
        }
    }

    private final void showPartialDates(PackageSearchParams packageSearchParams) {
        AbstractC78335e<Boolean> abstractC78335e = this.hotelPartialDateCheckboxUpdate;
        Boolean isHotelPartialDatesEnabled = packageSearchParams.getIsHotelPartialDatesEnabled();
        abstractC78335e.onNext(Boolean.valueOf(isHotelPartialDatesEnabled != null ? isHotelPartialDatesEnabled.booleanValue() : false));
        this.hotelPartialDateCalendarViewModel.getDatesUpdated().onNext(new CalendarViewModel.TripDates(packageSearchParams.getHotelCheckInDate(), packageSearchParams.getHotelCheckOutDate()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FCTooltipViewModel tooltipViewModel_delegate$lambda$0(PackageSearchViewModel packageSearchViewModel) {
        return new FCTooltipViewModel(packageSearchViewModel.stringSource, packageSearchViewModel.sharedPreferences);
    }

    private final void trackSearchFormDestinationInteraction(String fullName) {
        this.packageSearchClickStreamTracking.trackPackageSearchFormInteractionTypeahead(this.packageType, "Destination", fullName);
    }

    private final void trackSearchFormOriginInteraction(String fullName) {
        this.packageSearchClickStreamTracking.trackPackageSearchFormInteractionTypeahead(this.packageType, "Origin", fullName);
    }

    private final void updateCalendar(CalendarViewModel calendarViewModel, LocalDate start, LocalDate end) {
        String calendarCardDateText = calendarViewModel.getCalendarCardDateText(start, end, false);
        if (start == null && end == null) {
            calendarViewModel.getLabelTextObservable().onNext(calendarCardDateText);
            calendarViewModel.getDateTextObservable().onNext("");
        } else {
            calendarViewModel.getDateTextObservable().onNext(calendarCardDateText);
        }
        calendarViewModel.getDateAccessibilityObservable().onNext(calendarViewModel.getCalendarCardDateText(start, end, true));
        calendarViewModel.getDateInstructionObservable().onNext(calendarViewModel.getDateInstructionText(start, end));
        calendarViewModel.getCalendarTooltipContDescObservable().onNext(CalendarViewModel.getToolTipContentDescription$default(calendarViewModel, start, end, false, 4, null));
    }

    private final void updateViewsForFHorFHC() {
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        AbstractC78335e<Boolean> abstractC78335e = this.cabinClassWidgetVisibilityObserver;
        Boolean bool = Boolean.TRUE;
        abstractC78335e.onNext(bool);
        this.updateMultiRoomObservable.onNext(currentParamsForTabSwitch);
        this.showMultipleRoomsObserver.onNext(bool);
        getCalendarViewModel().getBottomNoteTextObservable().onNext(getCalendarBottomText());
        this.originCardViewVisibilityObserver.onNext(bool);
        showPartialDates(currentParamsForTabSwitch);
        this.partialStayVisibilityObserver.onNext(bool);
    }

    private final void validateDriverAgeForEMEAPOS() {
        if (!shouldShowDriverAgeCheckbox() || getParamsBuilder().isDriverCheckboxEnabled()) {
            return;
        }
        if (!getParamsBuilder().hasDriverAge()) {
            this.errorDriverAgeObservable.onNext(this.stringSource.fetch(C10001R.string.car_driver_age_text_box_empty_error));
        } else {
            if (getParamsBuilder().hasValidAgeRange()) {
                return;
            }
            this.errorDriverAgeObservable.onNext(this.stringSource.fetch(C10001R.string.car_driver_age_validation_error));
        }
    }

    private final void validateFieldsForHC() {
        this.isValidateForHCCalled = true;
        if (!getParamsBuilder().areRequiredParamsFilledForPackageHC()) {
            if (!getParamsBuilder().hasDestinationLocation()) {
                getErrorNoDestinationObservable().onNext(Unit.f159932a);
            }
            if (!getParamsBuilder().hasStartAndEndDates()) {
                getErrorNoDatesObservable().onNext(Unit.f159932a);
            }
            validateDriverAgeForEMEAPOS();
            return;
        }
        if (!getParamsBuilder().hasValidDateDuration()) {
            getErrorMaxDurationObservable().onNext(this.stringSource.fetchWithFormat(C10001R.string.hotel_search_range_error_TEMPLATE, Integer.valueOf(this.calendarRules.getMaxDuration())));
        } else if (!getParamsBuilder().isWithinDateRange()) {
            getErrorMaxRangeObservable().onNext(this.stringSource.fetch(C15181R.string.error_date_too_far));
        } else {
            this.isValidateForHCCalled = false;
            this.performSearchObserver.onNext(buildPackageSearchParams$default(this, false, 1, null));
        }
    }

    private final void validateFieldsForPackageFC() {
        this.isValidateForFHAndFCCalled = true;
        if (!getParamsBuilder().areRequiredParamsFilledForPackageFC()) {
            if (!getParamsBuilder().hasOriginLocation()) {
                getErrorNoOriginObservable().onNext(Unit.f159932a);
            }
            if (!getParamsBuilder().hasDestinationLocation()) {
                getErrorNoDestinationObservable().onNext(Unit.f159932a);
            }
            if (!getParamsBuilder().hasStartAndEndDates()) {
                getErrorNoDatesObservable().onNext(Unit.f159932a);
            }
            validateDriverAgeForEMEAPOS();
            return;
        }
        if (getParamsBuilder().isOriginSameAsDestination()) {
            getErrorOriginSameAsDestinationObservable().onNext(this.stringSource.fetch(C16389R.string.error_same_or_close_origin_destination));
            return;
        }
        if (!getParamsBuilder().hasValidDateDuration()) {
            getErrorMaxDurationObservable().onNext(this.stringSource.fetchWithFormat(C10001R.string.hotel_search_range_error_TEMPLATE, Integer.valueOf(this.calendarRules.getMaxDuration())));
            return;
        }
        if (!getParamsBuilder().isWithinDateRange()) {
            getErrorMaxRangeObservable().onNext(this.stringSource.fetch(C15181R.string.error_date_too_far));
            return;
        }
        if (getParamsBuilder().build().getIsFromDeepLink()) {
            this.hasSearchSucceedFromDeepLink = true;
        }
        this.isValidateForFHAndFCCalled = false;
        this.performSearchObserver.onNext(buildPackageSearchParams$default(this, false, 1, null));
    }

    private final void validateFieldsForPackageFHorFHC() {
        boolean zAreRequiredParamsFilled = getParamsBuilder().areRequiredParamsFilled();
        PackageSearchParams.PackageType packageType = this.packageType;
        if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL) {
            this.isValidateForFHAndFCCalled = true;
        } else if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR) {
            this.isValidateForFHCCalled = true;
            zAreRequiredParamsFilled = getParamsBuilder().areRequiredParamsFilledForPackageFHC();
        }
        if (zAreRequiredParamsFilled) {
            if (getParamsBuilder().isOriginSameAsDestination()) {
                this.packageTracking.trackSearchValidationError(getODPairIDsTag(getParamsBuilder().build()));
                getErrorOriginSameAsDestinationObservable().onNext(this.stringSource.fetch(C16389R.string.error_same_or_close_origin_destination));
                return;
            } else if (!getParamsBuilder().hasValidDateDuration()) {
                getErrorMaxDurationObservable().onNext(this.stringSource.fetchWithFormat(C10001R.string.hotel_search_range_error_TEMPLATE, Integer.valueOf(this.calendarRules.getMaxDuration())));
                return;
            } else if (getParamsBuilder().isWithinDateRange()) {
                performSearchForFHAndFHC();
                return;
            } else {
                getErrorMaxRangeObservable().onNext(this.stringSource.fetch(C15181R.string.error_date_too_far));
                return;
            }
        }
        if (!getParamsBuilder().hasOriginLocation()) {
            getErrorNoOriginObservable().onNext(Unit.f159932a);
        }
        if (!getParamsBuilder().hasDestinationLocation()) {
            getErrorNoDestinationObservable().onNext(Unit.f159932a);
        }
        if (!getParamsBuilder().hasStartAndEndDates()) {
            getErrorNoDatesObservable().onNext(Unit.f159932a);
        }
        if (!getParamsBuilder().hasPartialDatesIfRequired()) {
            if (getParamsBuilder().getIsFromDeepLink()) {
                this.hotelPartialDateCheckboxUpdate.onNext(Boolean.TRUE);
            }
            this.errorUnfilledHotelPartialDatesObservable.onNext(Unit.f159932a);
        }
        if (this.packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR) {
            validateDriverAgeForEMEAPOS();
        }
    }

    @NotNull
    public final PackageSearchParams buildPackageSearchParams(boolean crossSellParam) {
        return getParamsBuilder().isCrossSellParam(crossSellParam).paging(0, 200).setPackageType(this.packageType).build();
    }

    @NotNull
    public final PackageSearchParams convertRecentSearchToSearchParams(@NotNull PackageRecentSearch recentSearch) {
        Intrinsics.checkNotNullParameter(recentSearch, "recentSearch");
        byte[] sourceSuggestion = recentSearch.getSourceSuggestion();
        Charset charset = Charsets.UTF_8;
        return new PackageSearchParams(getObjectFromJSON(new String(sourceSuggestion, charset)), getObjectFromJSON(new String(recentSearch.getDestinationSuggestion(), charset)), new LocalDate(recentSearch.getStartDate()), new LocalDate(recentSearch.getEndDate()), recentSearch.getAdultTravelerCount(), C41063f.m123527n(), recentSearch.getIsInfantInLap(), false, false, null, null, recentSearch.getFlightClass(), getMultiRoomAdults(recentSearch.getMultiRoomAdults()), getMultiRoomChildren(recentSearch.getMultiRoomChildren()), false, PackageSearchParams.PackageType.valueOf(recentSearch.getPackageType()), null, null, null, 475520, null);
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
    public final AbstractC78335e<Boolean> getCabinClassWidgetVisibilityObserver() {
        return this.cabinClassWidgetVisibilityObserver;
    }

    @NotNull
    public final CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @NotNull
    public final CalendarTracking getCalendarTracking() {
        return this.calendarTracking;
    }

    @NotNull
    public final String getCarDriverAgeInfoMessage() {
        return (String) this.carDriverAgeInfoMessage.getValue();
    }

    @NotNull
    public final String getCarDriverAgeInfoTitle() {
        return (String) this.carDriverAgeInfoTitle.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public String getClearSearchButtonContentDescription(boolean isOrigin) {
        return this.stringSource.fetch(isOrigin ? C16389R.string.clear_origin_content_description : C10001R.string.clear_destination_content_description);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public String getContentDescriptionOnClickOfClearSearchButton(boolean isOrigin) {
        return this.stringSource.fetch(isOrigin ? C16389R.string.origin_cleared_content_description : C10001R.string.destination_cleared_content_description);
    }

    @NotNull
    public final PackageRecentSearchDAO getDao() {
        return this.dao;
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public InterfaceC80856x<SuggestionV4> getDestinationLocationObserver() {
        return this.destinationLocationObserver;
    }

    @NotNull
    public final PackageSuggestionAdapterViewModel getDestinationSuggestionAdapterViewModel() {
        return (PackageSuggestionAdapterViewModel) this.destinationSuggestionAdapterViewModel.getValue();
    }

    @NotNull
    public final String getDestinationText() {
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        if (currentParamsForTabSwitch.getDestination() == null) {
            return "";
        }
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        SuggestionV4 destination = currentParamsForTabSwitch.getDestination();
        Intrinsics.m123813h(destination, "null cannot be cast to non-null type com.expedia.bookings.data.SuggestionV4");
        String displayNameOrAnyAvailable = destination.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        String airportName = SuggestionStrUtils.formatAirportName(htmlCompat.stripHtml(displayNameOrAnyAvailable));
        Intrinsics.checkNotNullExpressionValue(airportName, "formatAirportName(...)");
        return airportName;
    }

    @NotNull
    public final AbstractC78335e<Boolean> getDriverAgeCheckboxUpdateSubject() {
        return this.driverAgeCheckboxUpdateSubject;
    }

    @NotNull
    public final AbstractC78335e<Integer> getDriverAgeUpdateSubject() {
        return this.driverAgeUpdateSubject;
    }

    @NotNull
    public final AbstractC78335e<Boolean> getDriverAgeVisibilityObserver() {
        return this.driverAgeVisibilityObserver;
    }

    @NotNull
    public final EndpointProviderInterface getE3EndpointProviderInterface() {
        return this.e3EndpointProviderInterface;
    }

    @NotNull
    public final C78332b<String> getErrorDriverAgeObservable() {
        return this.errorDriverAgeObservable;
    }

    @NotNull
    public final C78332b<Unit> getErrorInDeepLinkPath() {
        return this.errorInDeepLinkPath;
    }

    @NotNull
    public final C78332b<Unit> getErrorUnfilledHotelPartialDatesObservable() {
        return this.errorUnfilledHotelPartialDatesObservable;
    }

    public final String getFCPackageWebViewUrlByParams(@NotNull PackageSearchParams searchParams) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        SuggestionV4.RegionNames regionNames2;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern("yyyy-MM-dd");
        SuggestionV4 origin = searchParams.getOrigin();
        String str = (origin == null || (regionNames2 = origin.regionNames) == null) ? null : regionNames2.fullName;
        String originId = searchParams.getOriginId();
        SuggestionV4 origin2 = searchParams.getOrigin();
        String str2 = (origin2 == null || (hierarchyInfo2 = origin2.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null) ? null : airport2.airportCode;
        SuggestionV4 destination = searchParams.getDestination();
        String str3 = (destination == null || (regionNames = destination.regionNames) == null) ? null : regionNames.fullName;
        String destinationId = searchParams.getDestinationId();
        SuggestionV4 destination2 = searchParams.getDestination();
        String str4 = (destination2 == null || (hierarchyInfo = destination2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode;
        LocalDate startDate = searchParams.getStartDate();
        String string = startDate != null ? startDate.toString(dateTimeFormatterForPattern) : null;
        LocalDate endDate = searchParams.getEndDate();
        String string2 = endDate != null ? endDate.toString(dateTimeFormatterForPattern) : null;
        Integer num = searchParams.getMultiRoomAdults().get(1);
        List<Integer> list = searchParams.getMultiRoomChildren().get(1);
        int size = list != null ? list.size() : 0;
        HttpUrl.Builder builderAddQueryParameter = new HttpUrl.Builder().scheme(getE3EndpointHttpUrl().scheme()).host(getE3EndpointHttpUrl().host()).addPathSegments("flexibleshopping").addQueryParameter("packageType", "fc").addQueryParameter("origin", str).addQueryParameter("originId", originId).addQueryParameter("ftla", str2).addQueryParameter("destination", str3).addQueryParameter("destinationId", destinationId).addQueryParameter("ttla", str4).addQueryParameter("fromDate", string).addQueryParameter("toDate", string2).addQueryParameter("adultsPerRoom[1]", String.valueOf(num)).addQueryParameter("childrenPerRoom[1]", String.valueOf(size));
        for (int i14 = 0; i14 < size; i14++) {
            String str5 = "childAges[1][" + i14 + "]";
            List<Integer> list2 = searchParams.getMultiRoomChildren().get(1);
            builderAddQueryParameter.addQueryParameter(str5, String.valueOf(list2 != null ? list2.get(i14) : null));
        }
        builderAddQueryParameter.addQueryParameter("infantsInSeats", Intrinsics.m123810e(searchParams.getInfantsInSeats(), Boolean.TRUE) ? "1" : "0");
        builderAddQueryParameter.addQueryParameter(CarSearchUrlQueryParams.PARAM_MICID, "App.Package.WebView");
        if (Intrinsics.m123810e(searchParams.getDriverCheckboxEnabled(), Boolean.FALSE)) {
            builderAddQueryParameter.addQueryParameter("driverAge", String.valueOf(searchParams.getDriverAge()));
        }
        if (this.tnlEvaluator.isVariant(TnLMVTValue.SHARED_UI_PACKAGES_SEARCH_FORM, true) || this.tnlEvaluator.isVariant(TnLMVTValue.SHARED_UI_PACKAGES_SEARCH_FORM_ROW, true)) {
            addCabinClassQueryParameter(builderAddQueryParameter, searchParams.getFlightCabinClass());
        }
        return builderAddQueryParameter.build().url().toString();
    }

    public final String getFHCPackageWebViewUrlByParams(@NotNull PackageSearchParams searchParams) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.RegionNames regionNames;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        HttpUrl.Builder packageWebViewUrlBuilderForHCAndFHC = getPackageWebViewUrlBuilderForHCAndFHC(searchParams);
        DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern("yyyy-MM-dd");
        SuggestionV4 origin = searchParams.getOrigin();
        String str = (origin == null || (regionNames = origin.regionNames) == null) ? null : regionNames.fullName;
        String originId = searchParams.getOriginId();
        SuggestionV4 origin2 = searchParams.getOrigin();
        String str2 = (origin2 == null || (hierarchyInfo = origin2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode;
        LocalDate hotelCheckInDate = searchParams.getHotelCheckInDate();
        String string = hotelCheckInDate != null ? hotelCheckInDate.toString(dateTimeFormatterForPattern) : null;
        LocalDate hotelCheckOutDate = searchParams.getHotelCheckOutDate();
        addCabinClassQueryParameter(packageWebViewUrlBuilderForHCAndFHC.addQueryParameter("origin", str).addQueryParameter("originId", originId).addQueryParameter("ftla", str2).addQueryParameter("packageType", "fhc").addQueryParameter("checkInDate", string).addQueryParameter("checkOutDate", hotelCheckOutDate != null ? hotelCheckOutDate.toString(dateTimeFormatterForPattern) : null).addQueryParameter("isPartialStay", String.valueOf(Intrinsics.m123810e(searchParams.getIsHotelPartialDatesEnabled(), Boolean.TRUE) ? 1 : 0)), searchParams.getFlightCabinClass());
        return packageWebViewUrlBuilderForHCAndFHC.build().url().toString();
    }

    @NotNull
    public final FeatureSource getFeatureProvider() {
        return this.featureProvider;
    }

    @NotNull
    public final InterfaceC80856x<FlightServiceClassType.CabinCode> getFlightCabinClassObserver() {
        return this.flightCabinClassObserver;
    }

    public final String getHCPackageWebViewUrlByParams(@NotNull PackageSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return getPackageWebViewUrlBuilderForHCAndFHC(searchParams).addQueryParameter("packageType", "hc").build().url().toString();
    }

    public final boolean getHasSearchSucceedFromDeepLink() {
        return this.hasSearchSucceedFromDeepLink;
    }

    @NotNull
    public final C78332b<Boolean> getHasValidHotelPartialDatesObservable() {
        return this.hasValidHotelPartialDatesObservable;
    }

    @NotNull
    public final PackageCalendarViewModel getHotelPartialDateCalendarViewModel() {
        return this.hotelPartialDateCalendarViewModel;
    }

    @NotNull
    public final C78332b<Boolean> getHotelPartialDateChecboxFocusUpdate() {
        return this.hotelPartialDateChecboxFocusUpdate;
    }

    @NotNull
    public final C78332b<Boolean> getHotelPartialDateCheckbox() {
        return this.hotelPartialDateCheckbox;
    }

    @NotNull
    public final AbstractC78335e<Boolean> getHotelPartialDateCheckboxUpdate() {
        return this.hotelPartialDateCheckboxUpdate;
    }

    @NotNull
    public final AbstractC80849q<Location> getLocationObservable() {
        return this.locationObservable;
    }

    @NotNull
    public final InterfaceC80856x<Map<Integer, Integer>> getMultiRoomAdultTravelerObserver() {
        return this.multiRoomAdultTravelerObserver;
    }

    @NotNull
    public final InterfaceC80856x<Map<Integer, List<Integer>>> getMultiRoomChildrenAgesTravelerObserver() {
        return this.multiRoomChildrenAgesTravelerObserver;
    }

    @NotNull
    public final String getMultiRoomSelectionCardContDescription(@NotNull String roomAndTravelerString) {
        Intrinsics.checkNotNullParameter(roomAndTravelerString, "roomAndTravelerString");
        return this.stringSource.template(C10001R.string.hotel_package_multiroom_button_cont_desc_TEMPLATE).put("room_and_traveler", roomAndTravelerString).format().toString();
    }

    @NotNull
    public final AbstractC78335e<Boolean> getOriginCardViewVisibilityObserver() {
        return this.originCardViewVisibilityObserver;
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public InterfaceC80856x<SuggestionV4> getOriginLocationObserver() {
        return this.originLocationObserver;
    }

    @NotNull
    public final PackageSuggestionAdapterViewModel getOriginSuggestionAdapterViewModel() {
        return (PackageSuggestionAdapterViewModel) this.originSuggestionAdapterViewModel.getValue();
    }

    @NotNull
    public final String getOriginText() {
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        if (currentParamsForTabSwitch.getOrigin() == null) {
            return "";
        }
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        SuggestionV4 origin = currentParamsForTabSwitch.getOrigin();
        Intrinsics.m123813h(origin, "null cannot be cast to non-null type com.expedia.bookings.data.SuggestionV4");
        String displayNameOrAnyAvailable = origin.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        String airportName = SuggestionStrUtils.formatAirportName(htmlCompat.stripHtml(displayNameOrAnyAvailable));
        Intrinsics.checkNotNullExpressionValue(airportName, "formatAirportName(...)");
        return airportName;
    }

    @NotNull
    public final AbstractC78335e<PackageSearchParams> getPackageFCWebViewObservable() {
        return this.packageFCWebViewObservable;
    }

    @NotNull
    public final AbstractC78335e<PackageSearchParams> getPackageFHCWebViewObservable() {
        return this.packageFHCWebViewObservable;
    }

    @NotNull
    public final AbstractC78335e<PackageSearchParams> getPackageHCWebViewObservable() {
        return this.packageHCWebViewObservable;
    }

    @NotNull
    public final PackageMultiRoomTravelerWidgetViewModel getPackageMultiRoomTravelerWidgetViewModel() {
        return (PackageMultiRoomTravelerWidgetViewModel) this.packageMultiRoomTravelerWidgetViewModel.getValue();
    }

    @NotNull
    public final PackageSearchParams.Builder getPackageParamsBuilder() {
        return this.packageParamsBuilder;
    }

    @NotNull
    public final PackageSearchClickStreamTracking getPackageSearchClickStreamTracking() {
        return this.packageSearchClickStreamTracking;
    }

    @NotNull
    public final PackagesSearchTracking getPackageTracking() {
        return this.packageTracking;
    }

    @NotNull
    public final PackageSearchParams.PackageType getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final PackageSearchParams.PackageType getPackageTypeForCurrentPOS(int pos) {
        return pos != 1 ? pos != 2 ? pos != 3 ? PackageSearchParams.PackageType.FLIGHT_HOTEL : PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR : isPackageFCEnabled() ? (isHCAndFHCBothEnabled() || isHotelPlusCarEnabled()) ? PackageSearchParams.PackageType.HOTEL_CAR : PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR : PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR : isPackageFCEnabled() ? PackageSearchParams.PackageType.FLIGHT_CAR : (isHCAndFHCBothEnabled() || isHotelPlusCarEnabled()) ? PackageSearchParams.PackageType.HOTEL_CAR : PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR;
    }

    @NotNull
    public final PackagesHCSuggestionAdapterViewModel getPackagesHCSuggestionAdapterViewModel() {
        return (PackagesHCSuggestionAdapterViewModel) this.packagesHCSuggestionAdapterViewModel.getValue();
    }

    @NotNull
    public final PackagesSearchParamsHistoryUtil getPackagesSearchParamsHistoryUtil() {
        return this.packagesSearchParamsHistoryUtil;
    }

    @NotNull
    public final PackagesWebViewNavUtils getPackagesWebViewNavUtils() {
        return this.packagesWebViewNavUtils;
    }

    @NotNull
    public final AbstractC78335e<Boolean> getPartialStayVisibilityObserver() {
        return this.partialStayVisibilityObserver;
    }

    @NotNull
    public final InterfaceC80856x<PackageSearchParams> getPerformSearchObserver() {
        return this.performSearchObserver;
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
    public final C78332b<PackageSearchParams> getPreviousSearchParamsObservable() {
        return this.previousSearchParamsObservable;
    }

    @NotNull
    public final PackagesRecentSearchViewModel getRecentSearchViewModel() {
        return (PackagesRecentSearchViewModel) this.recentSearchViewModel.getValue();
    }

    @NotNull
    public final C78332b<Unit> getResetErrorViewsObservable() {
        return this.resetErrorViewsObservable;
    }

    @NotNull
    public final IFetchResources getResourceSource() {
        return this.resourceSource;
    }

    @NotNull
    public final C78332b<PackageSearchParams> getSavePackageParamsObservable() {
        return this.savePackageParamsObservable;
    }

    @NotNull
    public final InterfaceC80856x<Unit> getSearchObserver() {
        return this.searchObserver;
    }

    @NotNull
    public final C78332b<PackageSearchParams> getSearchParamsObservable() {
        return this.searchParamsObservable;
    }

    @NotNull
    public final C78332b<PackageSearchParams> getSearchResultsSuccessObservable() {
        return this.searchResultsSuccessObservable;
    }

    @NotNull
    public final SearchSuggestionRepository getSearchSuggestionRepository() {
        return this.searchSuggestionRepository;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final AbstractC78335e<Boolean> getShowMultipleRoomsObserver() {
        return this.showMultipleRoomsObserver;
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

    public final int getTabMode() {
        int i14 = isPackageFCEnabled() ? 2 : 1;
        if (isHCAndFHCBothEnabled()) {
            i14 += 2;
        } else if (isHotelPlusCarEnabled() || isFlightPlusHotelPlusCarEnabled()) {
            i14++;
        }
        if (i14 != 4) {
            return (i14 == 3 && isFlightPlusHotelPlusCarEnabled()) ? 0 : 1;
        }
        return 0;
    }

    @NotNull
    public final TnLEvaluator getTnlEvaluator() {
        return this.tnlEvaluator;
    }

    @NotNull
    public final TooltipViewModel getTooltipViewModel() {
        return (TooltipViewModel) this.tooltipViewModel.getValue();
    }

    @NotNull
    public final C78332b<Pair<String, String>> getTravelersAndRoomsTextInfo() {
        return this.travelersAndRoomsTextInfo;
    }

    @NotNull
    public final UDSDatePickerFactory getUdsDatePickerFactory() {
        return this.udsDatePickerFactory;
    }

    @NotNull
    public final AbstractC78335e<PackageSearchParams> getUpdateMultiRoomObservable() {
        return this.updateMultiRoomObservable;
    }

    public final void handleParamsViaDeepLink(@NotNull PackageSearchParams.Builder params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.packageParamsBuilder = params;
        this.fhAndFCPackageSearchParamsBuilder = params;
        PackageSearchParams packageSearchParamsBuild = params.build();
        this.previousSearchParamsObservable.onNext(packageSearchParamsBuild);
        if (!packageSearchParamsBuild.getIsSearchPossibleFromDeepLink()) {
            this.errorInDeepLinkPath.onNext(Unit.f159932a);
            return;
        }
        InterfaceC80856x<Unit> interfaceC80856x = this.searchObserver;
        Unit unit = Unit.f159932a;
        interfaceC80856x.onNext(unit);
        if (this.hasSearchSucceedFromDeepLink) {
            return;
        }
        this.errorInDeepLinkPath.onNext(unit);
    }

    public final boolean isFlightPlusHotelPlusCarEnabled() {
        return this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_FHC, true);
    }

    public final boolean isHCAndFHCBothEnabled() {
        return this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_HC, true) && this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_FHC, true);
    }

    public final boolean isHotelPlusCarEnabled() {
        return this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_HC, true);
    }

    @NotNull
    public final InterfaceC80856x<Boolean> isInfantInLapObserver() {
        return this.isInfantInLapObserver;
    }

    public final boolean isPackageFCEnabled() {
        return this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_FC, true);
    }

    public final boolean isPackageFCNativeEnabled() {
        return this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_ENABLE_FC_NATIVE, true);
    }

    public final boolean isPackageHCandFHCEnabled() {
        return this.tnlEvaluator.isVariantOne(TnLMVTValue.PACKAGES_ENABLE_HC_AND_FHC_ON_NATIVE, true);
    }

    /* renamed from: isSearchDateExpired, reason: from getter */
    public final boolean getIsSearchDateExpired() {
        return this.isSearchDateExpired;
    }

    public final boolean isUserBucketedToRecentSearchesTest() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest PackagesRecentSearches = AbacusUtils.PackagesRecentSearches;
        Intrinsics.checkNotNullExpressionValue(PackagesRecentSearches, "PackagesRecentSearches");
        if (aBTestEvaluator.isVariant1(PackagesRecentSearches)) {
            return true;
        }
        ABTestEvaluator aBTestEvaluator2 = this.abTestEvaluator;
        Intrinsics.checkNotNullExpressionValue(PackagesRecentSearches, "PackagesRecentSearches");
        return aBTestEvaluator2.isVariant2(PackagesRecentSearches);
    }

    public final boolean multipleTabsEnabled() {
        return isPackageFCEnabled() || isFlightPlusHotelPlusCarEnabled() || isHotelPlusCarEnabled();
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    public void onDatesChanged(@NotNull Pair<LocalDate, LocalDate> dates) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        LocalDate localDateM122967a = dates.m122967a();
        LocalDate localDateM122968b = dates.m122968b();
        updateCalendar(getCalendarViewModel(), localDateM122967a, localDateM122968b);
        if (localDateM122967a != null && localDateM122968b != null) {
            this.hotelPartialDateCalendarViewModel.getCalendarRules().setDateRangeForSelection(localDateM122967a, localDateM122968b);
        }
        super.onDatesChanged(new Pair<>(localDateM122967a, localDateM122968b));
        getHasValidDatesObservable().onNext(Boolean.valueOf(getParamsBuilder().hasStartAndEndDates()));
        this.hotelPartialDateChecboxFocusUpdate.onNext(Boolean.valueOf(getParamsBuilder().hasStartAndEndDates()));
    }

    public final void onMultiRoomCardClick() {
        getPackageMultiRoomTravelerWidgetViewModel().getUpdateOldTravelerParams().onNext(Unit.f159932a);
        if (isPackageFCEnabled()) {
            PackageSearchParams.PackageType packageType = this.packageType;
            if (packageType == PackageSearchParams.PackageType.FLIGHT_CAR) {
                this.showMultipleRoomsObserver.onNext(Boolean.FALSE);
            } else if (packageType == PackageSearchParams.PackageType.FLIGHT_HOTEL) {
                this.showMultipleRoomsObserver.onNext(Boolean.TRUE);
            }
        }
    }

    public final void selectPackageType(@NotNull PackageSearchParams.PackageType pType) {
        Intrinsics.checkNotNullParameter(pType, "pType");
        this.packageType = pType;
        getPackageMultiRoomTravelerWidgetViewModel().setPackageType(pType);
        int i14 = WhenMappings.$EnumSwitchMapping$0[pType.ordinal()];
        if (i14 == 1) {
            this.packageParamsBuilder = this.fhAndFCPackageSearchParamsBuilder;
            onTabSwitchToFC();
            this.currentConfig = this.packageConfig.getPackageFCconfig();
            this.currentTravelerSelectorInfo = this.travelerSelectionFCInfo;
        } else if (i14 == 2) {
            this.packageParamsBuilder = this.fhcPackageSearchParamsBuilder;
            updateViewsForFHorFHC();
            onTabSwitchToFHC();
            this.currentConfig = this.packageConfig.getPackageHFCconfig();
            this.currentTravelerSelectorInfo = this.travelerSelectionHFCInfo;
        } else if (i14 == 3) {
            this.packageParamsBuilder = this.hcPackageSearchParamsBuilder;
            onTabSwitchToHC();
            this.currentConfig = this.packageConfig.getPackageHCconfig();
            this.currentTravelerSelectorInfo = this.travelerSelectionHCInfo;
        } else if (i14 == 4) {
            this.packageParamsBuilder = this.fhAndFCPackageSearchParamsBuilder;
            updateViewsForFHorFHC();
            onTabSwitchToFH();
            this.currentConfig = this.packageConfig.getPackageHFconfig();
            this.currentTravelerSelectorInfo = this.travelerSelectionHFInfo;
        }
        this.packageParamsBuilder.setPackageType(pType);
    }

    public final void setDriverCheckboxEnabledFlagValue(boolean flag) {
        getParamsBuilder().setDriverCheckboxEnabled(flag);
    }

    public final void setHasSearchSucceedFromDeepLink(boolean z14) {
        this.hasSearchSucceedFromDeepLink = z14;
    }

    public final void setPackageFCWebViewObservable(@NotNull AbstractC78335e<PackageSearchParams> abstractC78335e) {
        Intrinsics.checkNotNullParameter(abstractC78335e, "<set-?>");
        this.packageFCWebViewObservable = abstractC78335e;
    }

    public final void setPackageFHCWebViewObservable(@NotNull AbstractC78335e<PackageSearchParams> abstractC78335e) {
        Intrinsics.checkNotNullParameter(abstractC78335e, "<set-?>");
        this.packageFHCWebViewObservable = abstractC78335e;
    }

    public final void setPackageHCWebViewObservable(@NotNull AbstractC78335e<PackageSearchParams> abstractC78335e) {
        Intrinsics.checkNotNullParameter(abstractC78335e, "<set-?>");
        this.packageHCWebViewObservable = abstractC78335e;
    }

    public final void setPackageParamsBuilder(@NotNull PackageSearchParams.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.packageParamsBuilder = builder;
    }

    public final void setPackageType(@NotNull PackageSearchParams.PackageType packageType) {
        Intrinsics.checkNotNullParameter(packageType, "<set-?>");
        this.packageType = packageType;
    }

    public final void setSearchDateExpired(boolean z14) {
        this.isSearchDateExpired = z14;
    }

    public final boolean shouldShowDriverAgeCheckbox() {
        return Intrinsics.m123810e(this.pointOfSaleSource.getPointOfSale().getBusinessRegion(), "EMEA");
    }

    public final void trackDriverAgeCheckboxUnChecked() {
        this.packageTracking.trackDriverAgeCheckboxUnChecked();
    }

    public final void updateDatesOnTabChanged() {
        PackageSearchParams currentParamsForTabSwitch = this.packageParamsBuilder.getCurrentParamsForTabSwitch();
        if (currentParamsForTabSwitch.getEndDate() == null) {
            onDatesChanged(new Pair<>(null, null));
        } else {
            onDatesChanged(new Pair<>(currentParamsForTabSwitch.getStartDate(), currentParamsForTabSwitch.getEndDate()));
        }
    }

    public final void updateRoomsAndTravelers() {
        List<Room> rooms = this.currentTravelerSelectorInfo.getRooms();
        if (rooms != null) {
            String travelerString = (this.currentConfig.getValidations().getMaxRooms() <= this.singleRoomCount || this.productFlavourFeatureConfig.shouldRemoveRoomsTexts()) ? StrUtils.INSTANCE.formatTravelerString(this.stringSource, HotelTravelerParamsUtilsKt.toTravelersCount(rooms)) : StrUtils.INSTANCE.formatTravelerAndRoomStringV2(this.stringSource, rooms.size(), HotelTravelerParamsUtilsKt.toTravelersCount(rooms));
            this.travelersAndRoomsTextInfo.onNext(new Pair<>(travelerString, getMultiRoomSelectionCardContDescription(travelerString)));
            getParamsBuilder().multiRoomAdults(HotelTravelerParamsUtilsKt.toMultiRoomAdults(rooms));
            getParamsBuilder().multiRoomChildren(HotelTravelerParamsUtilsKt.toMultiRoomChildrenAndInfants(rooms));
            this.isInfantInLapObserver.onNext(Boolean.valueOf(!this.currentTravelerSelectorInfo.isInfantInSeat()));
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.packageType.ordinal()];
        if (i14 == 1) {
            this.travelerSelectionFCInfo = this.currentTravelerSelectorInfo;
            return;
        }
        if (i14 == 2) {
            this.travelerSelectionHFCInfo = this.currentTravelerSelectorInfo;
        } else if (i14 == 3) {
            this.travelerSelectionHCInfo = this.currentTravelerSelectorInfo;
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.travelerSelectionHFInfo = this.currentTravelerSelectorInfo;
        }
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    public void validateDateChangedAndShowError() {
        if (getParamsBuilder().hasStartAndEndDates()) {
            return;
        }
        getErrorNoDatesObservable().onNext(Unit.f159932a);
    }

    public final void verifyAndUpdateCarDriverAge(@NotNull String driverAge) {
        Intrinsics.checkNotNullParameter(driverAge, "driverAge");
        try {
            setDriverAgeValue(Integer.valueOf(Integer.parseInt(driverAge)));
        } catch (NumberFormatException unused) {
            if (Strings.isEmpty(driverAge)) {
                setDriverAgeValue(null);
            } else {
                setDriverAgeValue(0);
            }
        }
    }

    @NotNull
    public final String webViewTitleForFC() {
        return this.stringSource.fetch(C16389R.string.nav_packages);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public PackageCalendarViewModel createCalendarViewModel() {
        return new PackageCalendarViewModel(false, this.stringSource, this.calendarRules, this.abTestEvaluator, this.udsDatePickerFactory, this.calendarTracking);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public PackageSearchParams.Builder getParamsBuilder() {
        return this.packageParamsBuilder;
    }
}
