package com.expedia.bookings.deeplink;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.navigation.DeepLinkParserConstants;
import com.expedia.bookings.apollographql.DestinationTravelGuideQuery;
import com.expedia.bookings.apollographql.Property.fragment.PropertyData;
import com.expedia.bookings.creditcard.utils.OKCCConstants;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.FlightDeepLink;
import com.expedia.bookings.deeplink.helper.AppGrowthParserHelper;
import com.expedia.bookings.deeplink.hob.HobDeeplinkParser;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.extensions.StringExtensionsKt;
import com.expedia.bookings.extensions.TryExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.storefront.loyalty.OneKeyLoyaltyBannerActionHandlerImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.util.AgentHeaderCreator;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md0.cy0;
import md0.hy0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: UniversalDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0001\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u000e\b\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0018\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020lH\u0016J\u0010\u0010m\u001a\u00020j2\u0006\u0010n\u001a\u00020jH\u0002J\u0010\u0010o\u001a\u00020h2\u0006\u0010n\u001a\u00020jH\u0002J\u0010\u0010p\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0002J\u0010\u0010r\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0002J \u0010s\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020lH\u0002J(\u0010s\u001a\u00020h2\u0006\u0010t\u001a\u00020\u00172\u0006\u0010q\u001a\u00020j2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020lH\u0002J\u0010\u0010u\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002J\u0010\u0010v\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002J\u000e\u0010w\u001a\u00020h2\u0006\u0010q\u001a\u00020jJ\u000e\u0010x\u001a\u00020h2\u0006\u0010q\u001a\u00020jJ\u0018\u0010y\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0006\u0010t\u001a\u00020\u0017H\u0002J\b\u0010z\u001a\u00020hH\u0002J\u0010\u0010{\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0002J\u0012\u0010|\u001a\u0004\u0018\u00010j2\u0006\u0010q\u001a\u00020jH\u0002J\u0010\u0010}\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0002J\b\u0010~\u001a\u00020\u007fH\u0002J\u0010\u00104\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0002J\u001a\u0010\u0080\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0007\u0010\u0081\u0001\u001a\u00020lH\u0002J\"\u0010\u0082\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u00172\u0006\u0010k\u001a\u00020lH\u0002J\u0019\u0010\u0084\u0001\u001a\u00020h2\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017J\u001c\u0010\u0086\u0001\u001a\u0004\u0018\u00010l2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0003\u0010\u0088\u0001J\u001f\u0010\u0089\u0001\u001a\u00030\u008a\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0002J\u001f\u0010\u008e\u0001\u001a\u00030\u008a\u00012\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0002J\u0012\u0010\u0090\u0001\u001a\u00020l2\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u0011\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0085\u0001\u001a\u00020jJ\u001f\u0010\u0093\u0001\u001a\u00030\u008a\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0002J\u0011\u0010\u0095\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0012\u0010\u0096\u0001\u001a\u00020l2\u0007\u0010\u0097\u0001\u001a\u00020jH\u0002J\u0012\u0010\u0098\u0001\u001a\u00020l2\u0007\u0010\u0097\u0001\u001a\u00020jH\u0002J\u0012\u0010\u0099\u0001\u001a\u00020l2\u0007\u0010\u0097\u0001\u001a\u00020jH\u0002J\u0012\u0010\u009a\u0001\u001a\u00020l2\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\t\u0010\u009c\u0001\u001a\u00020lH\u0002J\u0012\u0010\u009d\u0001\u001a\u00020l2\u0007\u0010\u0097\u0001\u001a\u00020jH\u0002J\u0012\u0010\u009e\u0001\u001a\u00020l2\u0007\u0010\u0097\u0001\u001a\u00020jH\u0002J\u0012\u0010\u009f\u0001\u001a\u00020l2\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u0012\u0010 \u0001\u001a\u00020l2\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u0012\u0010¡\u0001\u001a\u00020j2\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u0012\u0010¢\u0001\u001a\u00020h2\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u0010\u0010£\u0001\u001a\u00020\u00172\u0007\u0010\u0085\u0001\u001a\u00020jJ\u0012\u0010¤\u0001\u001a\u00020\u00172\u0007\u0010\u008b\u0001\u001a\u00020\u0017H\u0002J\u001c\u0010¥\u0001\u001a\u00030¦\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002J\u001c\u0010§\u0001\u001a\u00030¦\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002J\u0012\u0010¨\u0001\u001a\u00020h2\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u001c\u0010©\u0001\u001a\u00030¦\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002J%\u0010ª\u0001\u001a\u00030¦\u00012\u0007\u0010n\u001a\u00030¦\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002J\u001d\u0010«\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010¬\u0001\u001a\u00030¦\u0001H\u0002J\u001d\u0010\u00ad\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010¬\u0001\u001a\u00030¦\u0001H\u0002J\u001d\u0010®\u0001\u001a\u00030\u008a\u00012\u0007\u0010¯\u0001\u001a\u00020j2\b\u0010¬\u0001\u001a\u00030¦\u0001H\u0002J\u001d\u0010°\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010¬\u0001\u001a\u00030¦\u0001H\u0002J\u001d\u0010±\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010¬\u0001\u001a\u00030¦\u0001H\u0002J\u001b\u0010²\u0001\u001a\u00020h2\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002J\u0019\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\b\u0010´\u0001\u001a\u00030µ\u0001H\u0002J\u0013\u0010¶\u0001\u001a\u00030·\u00012\u0007\u0010\u0085\u0001\u001a\u00020jH\u0002J\u001c\u0010¸\u0001\u001a\u00030¹\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002J1\u0010º\u0001\u001a\u0005\u0018\u00010»\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\u0007\u0010¼\u0001\u001a\u00020\u00172\u0007\u0010½\u0001\u001a\u00020\u00172\b\u0010¾\u0001\u001a\u00030¿\u0001H\u0002J\u0012\u0010À\u0001\u001a\u00020l2\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0012\u0010Á\u0001\u001a\u00020l2\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0012\u0010Â\u0001\u001a\u00020l2\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0011\u0010Ã\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010Ä\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010Å\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010Æ\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010Ç\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010È\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0012\u0010É\u0001\u001a\u00020l2\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0011\u0010Ê\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010Ë\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002J\u0011\u0010Ì\u0001\u001a\u00020l2\u0006\u0010q\u001a\u00020jH\u0002J!\u0010Í\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020lH\u0002J\u0017\u0010Î\u0001\u001a\u00020l2\u0006\u0010q\u001a\u00020jH\u0000¢\u0006\u0003\bÏ\u0001J\u0013\u0010Ð\u0001\u001a\u00030Ñ\u00012\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0013\u0010Ò\u0001\u001a\u00030Ñ\u00012\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\n\u0010Ó\u0001\u001a\u00030Ñ\u0001H\u0002J\u0013\u0010Ô\u0001\u001a\u00030Ñ\u00012\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0013\u0010Õ\u0001\u001a\u00030Ñ\u00012\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0013\u0010Ö\u0001\u001a\u00030Ñ\u00012\u0007\u0010\u009b\u0001\u001a\u00020jH\u0002J\u0011\u0010×\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0002J\u0011\u0010Ø\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002J\u0019\u0010Ù\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0006\u0010t\u001a\u00020\u0017H\u0002J\u0019\u0010Ú\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020j2\u0006\u0010t\u001a\u00020\u0017H\u0002J\u001d\u0010Û\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010Ý\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010Þ\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010ß\u0001\u001a\u00030\u008a\u00012\u0007\u0010¯\u0001\u001a\u00020j2\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010à\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010á\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0085\u0001\u001a\u00020j2\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010â\u0001\u001a\u00030\u008a\u00012\u0007\u0010ã\u0001\u001a\u00020\u00172\b\u0010Ü\u0001\u001a\u00030\u008d\u0001H\u0002J\u0011\u0010ä\u0001\u001a\u00020h2\u0006\u0010q\u001a\u00020jH\u0007J\u0011\u0010å\u0001\u001a\u00020l2\u0006\u0010q\u001a\u00020jH\u0002J\u0012\u0010æ\u0001\u001a\u00020l2\u0007\u0010ç\u0001\u001a\u00020\u0017H\u0002J\u0011\u0010è\u0001\u001a\u00020l2\u0006\u0010i\u001a\u00020jH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010*\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u0010.\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u0010/\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u00100\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u00101\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u00102\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u00103\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u00104\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u000e\u00105\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010<\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u0010=\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u000e\u0010>\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010@\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u0010A\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0018\u0010B\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bE\u0010FR\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bI\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bK\u0010FR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bM\u0010FR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bO\u0010FR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bQ\u0010FR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bS\u0010FR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bU\u0010FR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00170DX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\bW\u0010FR\u000e\u0010X\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010_\u001a\n ,*\u0004\u0018\u00010+0+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u000e\u0010`\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010c\u001a\u0012\u0012\u0004\u0012\u00020\u00170dj\b\u0012\u0004\u0012\u00020\u0017`eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000¨\u0006é\u0001"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "pointOfSaleDateFormatSource", "Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "tripsDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/TripsDeepLinkParserHelper;", "appGrowthParserHelper", "Lcom/expedia/bookings/deeplink/helper/AppGrowthParserHelper;", "legParser", "Lcom/expedia/bookings/deeplink/LegParser;", "homeDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelper;", "activityDeepLinkParser", "landingDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/LandingDeepLinkParserHelper;", "flightsMetaDeepLinkParser", "Lcom/expedia/bookings/deeplink/FlightsMetaDeepLinkParser;", "tripsDeepLinkParser", "merchandisingCampaignDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkParserHelper;", "currentPOSUrl", "", "configDomainsSet", "", "deepLinkIntentExtra", "Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;", "vrboDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/VrboDeepLinkParserHelper;", "deepLinkLogger", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "couponDeepLinkData", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "communicationCenterDeepLinkParserHelper", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "affiliateShopDeeplinkParser", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParser;", "<init>", "(Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/deeplink/TripsDeepLinkParserHelper;Lcom/expedia/bookings/deeplink/helper/AppGrowthParserHelper;Lcom/expedia/bookings/deeplink/LegParser;Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelper;Lcom/expedia/bookings/deeplink/DeepLinkParser;Lcom/expedia/bookings/deeplink/LandingDeepLinkParserHelper;Lcom/expedia/bookings/deeplink/FlightsMetaDeepLinkParser;Lcom/expedia/bookings/deeplink/DeepLinkParser;Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkParserHelper;Ljava/lang/String;Ljava/util/Set;Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;Lcom/expedia/bookings/deeplink/VrboDeepLinkParserHelper;Lcom/expedia/bookings/deeplink/DeepLinkLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParser;)V", "AIRPORT_CODE", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "CHILDREN", "NUM_ADULTS", "NUM_SENIORS", "INFANT_IN_LAP", "CABIN_CLASS", "TIME", "flightSEOSearchHandling", "RFFRID", "HCOM", "TRIP", "legRegex", "Lkotlin/text/Regex;", "vrboPdpRegex", "vrboSearchRegex", "travelGuideSEOHandling", OneKeyLoyaltyFragment.SIGN_IN, "tuneLinkRegex", "HOTEL_REVIEW", "bttnDomain", "bttnlpDomain", "bttnCtDomain", "HOTEL_ROUTING_DESTINATION", "", "getHOTEL_ROUTING_DESTINATION$annotations", "()V", "EDIT_PROFILE", "HOTEL_INFOSITE", "getHOTEL_INFOSITE$annotations", "FLIGHT_META_DEEPLINK", "getFLIGHT_META_DEEPLINK$annotations", "FLIGHT_ROUTING_DESTINATIONS", "getFLIGHT_ROUTING_DESTINATIONS$annotations", "CARS_ROUTING_DESTINATION", "getCARS_ROUTING_DESTINATION$annotations", "LX_ROUTING_DESTINATION", "getLX_ROUTING_DESTINATION$annotations", "HELP_CENTER_ROUTING_DESTINATION", "getHELP_CENTER_ROUTING_DESTINATION$annotations", "MERCHANDISING_DESTINATIONS", "getMERCHANDISING_DESTINATIONS$annotations", "DEAL_DISCOVERY_DEEPLINK", "getDEAL_DISCOVERY_DEEPLINK$annotations", DestinationTravelGuideQuery.OPERATION_NAME, "discoverDestinationsTravelGuide", "destinationCategoryTravelGuide", "destinationWishlistWizard", "destinationScreenWishlist", "wishlistSeeAllDestinations", "compareProperties", "VRBO_LEGACY_CHECKOUT", "TICKET_NETWORK_HOST", "TICKET_NETWORK_BOOKING_PATH", "BABYQUIP_HOST", "TRIP_PACKAGE_INTERCEPT_WHITELIST", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "WEBVIEW_PARAMETER_KEY", "parseDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "Lokhttp3/HttpUrl;", "isFromSEODeepLink", "", "getMutableUrl", "deeplink", "parseLandingDeepLink", "parseSignUpDeepLink", "mutableUrl", "parseSignInDeepLink", "parseOtherDeepLinks", "routingDestination", "parseFDBDeepLink", "parseC2CDeepLink", "parseChatGptDeeplink", "parseTripCollaborationDeeplink", "parseWalletDeeplink", "handleInboxDeeplink", "handleOneInboxDeeplink", "parseTuneLink", "travelGuideSEO", "emptySearchActivityLink", "Lcom/expedia/bookings/deeplink/ActivityDeepLink;", "flightInformationPageHandling", "enableFISDeeplinkWithJourneyContinuationId", "infositeHandling", "dateFormat", "parsePackageUniversalDeepLink", "data", "parseBooleanOrNull", "value", "(Ljava/lang/String;)Ljava/lang/Boolean;", "setDestinationsToPackagesDeepLink", "", "destination", "packageDeepLink", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "setDatesToPackagesDeepLink", "dates", "shouldUseWebView", "parsePackageSearchUniversalDeepLink", "Lcom/expedia/bookings/deeplink/PackageSearchDeepLink;", "parseHotelRating", "rating", "shouldOpenInBrowser", "shouldSupportNativePDPDeeplinkSupport", "deepLink", "shouldSupportNativeFSRDeeplinkSupport", "shouldForceOpenInWebView", "isAffiliateTraffic", "httpUrl", "shouldShowNativeForAffiliateTraffic", "isHotelEdgeCasesShouldOpenInWebView", ShoppingDeeplinkValues.PARAMS_CURRENT_SEARCH, "shouldTransformDeeplink", "uriHasDeeplinkParameter", "transformDeeplinkUsingParameter", "parseReviewSubmissionDeepLink", "getRoutingDestination", "doPartialMatchForDestination", "parseHotelInfoSiteUniversalDeepLink", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "parsePdpUniversalDeepLink", "parseWebUniversalDeepLink", "parseHotelUniversalDeepLink", "parseCommonHotelDeeplinkFields", "parseAdTrackingInfo", "hotelDeepLink", "parseNumberOfAdultsAndChildren", "parseNumberOfAdultsAndChildrenWithCommaSeparatedValues", "lowerCaseUrl", "parseNumberOfAdultsAndChildrenWithRmType", "parseNumberOfAdultsAndChildrenWithNumType", "parseFlightUniversalDeepLink", "getKnownParamsMap", "flightDeepLink", "Lcom/expedia/bookings/deeplink/FlightDeepLink;", "getTripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "parseCarUniversalDeepLink", "Lcom/expedia/bookings/deeplink/CarDeepLink;", "getCarParsedDateTimeQueryParameterIfExists", "Lorg/joda/time/DateTime;", "dateParamName", "timeParamName", "dateTimeFormatter", "Lorg/joda/time/format/DateTimeFormatter;", "isAffiliateTrafficForButtonMerchant", "isButtonDeepLink", "isButtonLPDeepLink", "isDestinationTravelGuideDeepLink", "isWishlistWizardDeepLink", "isWishlistDestinationDeepLink", "isWishlistSeeAllDestinationsDeepLink", "isDestinationCategoryTravelGuideDeepLink", "isDiscoverDestinationsDeepLink", "isButtonCtDeepLink", "isTravelerChatDeepLink", "isComparePropertiesDeepLink", "isBttnHome", "parseBttnDeepLink", "isMobileDeeplinkWithAffcid", "isMobileDeeplinkWithAffcid$ExpediaBookings_release", "parseDestinationTravelGuideDeepLink", "Lcom/expedia/bookings/deeplink/DestinationDeepLink;", "parseDestinationCategoryTravelGuideDeepLink", "parseDiscoverDestinationsDeepLink", "parseWishlistDestinationScreenDeepLink", "parseWishlistWizardDeeplink", "parseWishlistSeeAllDestinationsDeeplink", "getBttnDeepLinkForLpPath", "handleHcomDeeplinks", "handleOtherDeeplinks", "parseWebDeepLink", "parseNumberOfAdultsAndChildrenForPackagesPDP", "packagesDeepLink", "parseNumberOfAdultsAndChildrenForPackagesFSR", "parseCabinClassForPackagesPDP", "parseNumberOfAdultsAndChildrenWithCommaSeparatedValuesForPackagesPDP", "parseNumberOfAdultsAndChildrenWithRmTypeForPackagesPDP", "parseNumberOfAdultsAndChildrenWithNumTypeForPackagesPDP", "getChildrenAges", "ages", "parseAffiliateDeeplink", "isHelpCenterDeepLink", "isLodgingHost", "host", "isOnlyHost", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class UniversalDeepLinkParser implements DeepLinkParser {
    private final Pattern AIRPORT_CODE;

    @NotNull
    private final String BABYQUIP_HOST;
    private final Pattern CABIN_CLASS;

    @NotNull
    private final List<String> CARS_ROUTING_DESTINATION;
    private final Pattern CHILDREN;

    @NotNull
    private final List<String> DEAL_DISCOVERY_DEEPLINK;

    @NotNull
    private final Set<String> EDIT_PROFILE;

    @NotNull
    private final List<String> FLIGHT_META_DEEPLINK;

    @NotNull
    private final List<String> FLIGHT_ROUTING_DESTINATIONS;

    @NotNull
    private final String HCOM;

    @NotNull
    private final List<String> HELP_CENTER_ROUTING_DESTINATION;

    @NotNull
    private final Set<String> HOTEL_INFOSITE;

    @NotNull
    private final String HOTEL_REVIEW;

    @NotNull
    private final List<String> HOTEL_ROUTING_DESTINATION;
    private final Pattern INFANT_IN_LAP;

    @NotNull
    private final List<String> LX_ROUTING_DESTINATION;

    @NotNull
    private final List<String> MERCHANDISING_DESTINATIONS;
    private final Pattern NUM_ADULTS;
    private final Pattern NUM_SENIORS;

    @NotNull
    private final String RFFRID;
    private final Pattern SIGN_IN;

    @NotNull
    private final String TICKET_NETWORK_BOOKING_PATH;

    @NotNull
    private final String TICKET_NETWORK_HOST;
    private final Pattern TIME;

    @NotNull
    private final String TRIP;

    @NotNull
    private final ArrayList<String> TRIP_PACKAGE_INTERCEPT_WHITELIST;
    private final Pattern VRBO_LEGACY_CHECKOUT;

    @NotNull
    private final String WEBVIEW_PARAMETER_KEY;

    @NotNull
    private final DeepLinkParser activityDeepLinkParser;

    @NotNull
    private final AffiliateShopDeeplinkParser affiliateShopDeeplinkParser;

    @NotNull
    private final AppGrowthParserHelper appGrowthParserHelper;
    private final Pattern bttnCtDomain;
    private final Pattern bttnDomain;
    private final Pattern bttnlpDomain;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper;

    @NotNull
    private final String compareProperties;

    @NotNull
    private final Set<String> configDomainsSet;

    @NotNull
    private final MarketingDeepLinkData couponDeepLinkData;

    @NotNull
    private final String currentPOSUrl;

    @NotNull
    private final DeepLinkIntentExtra deepLinkIntentExtra;

    @NotNull
    private final DeepLinkLogger deepLinkLogger;

    @NotNull
    private final String destinationCategoryTravelGuide;

    @NotNull
    private final String destinationScreenWishlist;

    @NotNull
    private final String destinationTravelGuide;

    @NotNull
    private final String destinationWishlistWizard;

    @NotNull
    private final String discoverDestinationsTravelGuide;

    @NotNull
    private final FeatureSource featureSource;
    private final Pattern flightSEOSearchHandling;

    @NotNull
    private final FlightsMetaDeepLinkParser flightsMetaDeepLinkParser;

    @NotNull
    private final HomeDeepLinkParserHelper homeDeepLinkParserHelper;

    @NotNull
    private final LandingDeepLinkParserHelper landingDeepLinkParserHelper;

    @NotNull
    private final LegParser legParser;

    @NotNull
    private final Regex legRegex;

    @NotNull
    private final MerchandisingCampaignDeepLinkParserHelper merchandisingCampaignDeepLinkParserHelper;

    @NotNull
    private final PointOfSaleDateFormatSource pointOfSaleDateFormatSource;
    private final Pattern travelGuideSEOHandling;

    @NotNull
    private final DeepLinkParser tripsDeepLinkParser;

    @NotNull
    private final TripsDeepLinkParserHelper tripsDeepLinkParserHelper;

    @NotNull
    private final Regex tuneLinkRegex;

    @NotNull
    private final VrboDeepLinkParserHelper vrboDeepLinkParserHelper;

    @NotNull
    private final Regex vrboPdpRegex;

    @NotNull
    private final Regex vrboSearchRegex;

    @NotNull
    private final String wishlistSeeAllDestinations;

    public UniversalDeepLinkParser(@NotNull PointOfSaleDateFormatSource pointOfSaleDateFormatSource, @NotNull FeatureSource featureSource, @NotNull TripsDeepLinkParserHelper tripsDeepLinkParserHelper, @NotNull AppGrowthParserHelper appGrowthParserHelper, @NotNull LegParser legParser, @NotNull HomeDeepLinkParserHelper homeDeepLinkParserHelper, @NotNull DeepLinkParser activityDeepLinkParser, @NotNull LandingDeepLinkParserHelper landingDeepLinkParserHelper, @NotNull FlightsMetaDeepLinkParser flightsMetaDeepLinkParser, @NotNull DeepLinkParser tripsDeepLinkParser, @NotNull MerchandisingCampaignDeepLinkParserHelper merchandisingCampaignDeepLinkParserHelper, @NotNull String currentPOSUrl, @NotNull Set<String> configDomainsSet, @NotNull DeepLinkIntentExtra deepLinkIntentExtra, @NotNull VrboDeepLinkParserHelper vrboDeepLinkParserHelper, @NotNull DeepLinkLogger deepLinkLogger, @NotNull BuildConfigProvider buildConfigProvider, @NotNull MarketingDeepLinkData couponDeepLinkData, @NotNull CommunicationCenterDeepLinkParserHelper communicationCenterDeepLinkParserHelper, @NotNull AffiliateShopDeeplinkParser affiliateShopDeeplinkParser) {
        Intrinsics.checkNotNullParameter(pointOfSaleDateFormatSource, "pointOfSaleDateFormatSource");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(tripsDeepLinkParserHelper, "tripsDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(appGrowthParserHelper, "appGrowthParserHelper");
        Intrinsics.checkNotNullParameter(legParser, "legParser");
        Intrinsics.checkNotNullParameter(homeDeepLinkParserHelper, "homeDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(activityDeepLinkParser, "activityDeepLinkParser");
        Intrinsics.checkNotNullParameter(landingDeepLinkParserHelper, "landingDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(flightsMetaDeepLinkParser, "flightsMetaDeepLinkParser");
        Intrinsics.checkNotNullParameter(tripsDeepLinkParser, "tripsDeepLinkParser");
        Intrinsics.checkNotNullParameter(merchandisingCampaignDeepLinkParserHelper, "merchandisingCampaignDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(currentPOSUrl, "currentPOSUrl");
        Intrinsics.checkNotNullParameter(configDomainsSet, "configDomainsSet");
        Intrinsics.checkNotNullParameter(deepLinkIntentExtra, "deepLinkIntentExtra");
        Intrinsics.checkNotNullParameter(vrboDeepLinkParserHelper, "vrboDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(couponDeepLinkData, "couponDeepLinkData");
        Intrinsics.checkNotNullParameter(communicationCenterDeepLinkParserHelper, "communicationCenterDeepLinkParserHelper");
        Intrinsics.checkNotNullParameter(affiliateShopDeeplinkParser, "affiliateShopDeeplinkParser");
        this.pointOfSaleDateFormatSource = pointOfSaleDateFormatSource;
        this.featureSource = featureSource;
        this.tripsDeepLinkParserHelper = tripsDeepLinkParserHelper;
        this.appGrowthParserHelper = appGrowthParserHelper;
        this.legParser = legParser;
        this.homeDeepLinkParserHelper = homeDeepLinkParserHelper;
        this.activityDeepLinkParser = activityDeepLinkParser;
        this.landingDeepLinkParserHelper = landingDeepLinkParserHelper;
        this.flightsMetaDeepLinkParser = flightsMetaDeepLinkParser;
        this.tripsDeepLinkParser = tripsDeepLinkParser;
        this.merchandisingCampaignDeepLinkParserHelper = merchandisingCampaignDeepLinkParserHelper;
        this.currentPOSUrl = currentPOSUrl;
        this.configDomainsSet = configDomainsSet;
        this.deepLinkIntentExtra = deepLinkIntentExtra;
        this.vrboDeepLinkParserHelper = vrboDeepLinkParserHelper;
        this.deepLinkLogger = deepLinkLogger;
        this.buildConfigProvider = buildConfigProvider;
        this.couponDeepLinkData = couponDeepLinkData;
        this.communicationCenterDeepLinkParserHelper = communicationCenterDeepLinkParserHelper;
        this.affiliateShopDeeplinkParser = affiliateShopDeeplinkParser;
        this.AIRPORT_CODE = Pattern.compile("[^A-Z]?([A-Z]{3})[^A-Z]?");
        this.CHILDREN = Pattern.compile("children:[0-9]+\\[(([0-9]+;*)+)]");
        this.NUM_ADULTS = Pattern.compile("adults:([0-9]+)");
        this.NUM_SENIORS = Pattern.compile("seniors:([0-9]+)");
        this.INFANT_IN_LAP = Pattern.compile("infantinlap:([Y|N])");
        this.CABIN_CLASS = Pattern.compile("cabinclass:([a-z|A-Z]+[_]{0,1}[a-z|A-Z]+)");
        this.TIME = Pattern.compile("([0-9]{1,2})([0-9]{2})(AM|PM)");
        this.flightSEOSearchHandling = Pattern.compile("/(lp)/+[a-z]+/[a-z]+/[a-z]+/[a-z-]+$");
        this.RFFRID = "rffrid";
        this.HCOM = "hcom";
        this.TRIP = UrlParamsAndKeys.tripParam;
        this.legRegex = new Regex("(?i)^leg\\d$");
        this.vrboPdpRegex = new Regex("^/pdp$|^/\\d+$");
        this.vrboSearchRegex = new Regex("^/search$|^/[a-zA-Z]{2}-[a-zA-Z]{2}/search$");
        this.travelGuideSEOHandling = Pattern.compile("/[^\\.]+\\.d(\\d+)\\.(travel-guide-hotels|reise-guide-hoteller|guida-viaggi-hotel|rejse-guide-hoteller|reseguide-hotell|reizen-gids-hotels|travel-guide-hotels-hk|matkaoppaat-hotellit|guia-viajes-hoteles|reise-angebote-hotels|guide-voyage-hotels|guia-de-hoteis|reisgids-hotels|voyage-guide-hotels|guia-de-hoteles|huong-dan-du-lich-khach-san)");
        this.SIGN_IN = Pattern.compile(".+(?=\\/signin/?$).+");
        this.tuneLinkRegex = new Regex(".*.tlnk.io");
        this.HOTEL_REVIEW = "/reviewsubmission";
        this.bttnDomain = Pattern.compile(Constants.buttonRegex);
        this.bttnlpDomain = Pattern.compile(Constants.bttnlpUrlRegex);
        this.bttnCtDomain = Pattern.compile(Constants.buttonCtRegex);
        this.HOTEL_ROUTING_DESTINATION = C41063f.m123530q("/hoteis", "/hotel", "/hotel-search", WebViewConstants.PHS_URL, "/hoteles", "/hotell", "/hoteller", "/hotellit", "/hotels-hk", "/hotelsearch", "/lp/b/hotel-deals/perfect-somewhere");
        this.EDIT_PROFILE = C41081x.m123634j(Scopes.PROFILE, "/profile", "profile-image", "/profile-image", "/account/profile", "/account/profile");
        this.HOTEL_INFOSITE = C41081x.m123634j("hotel-infosite", "/hotel-infosite");
        this.FLIGHT_META_DEEPLINK = C41063f.m123530q("/details", "/Details");
        this.FLIGHT_ROUTING_DESTINATIONS = C41063f.m123530q("/air", "/billiga-flyg", "/flights", "/flights-hk", "/flights-search", "/flightssearch", "/fluege", "/flybilletter", "/halvat-lennot", "/passagens-aereas", "/vliegtickets", "/vluchten", "/voli", "/vols", "/vuelos", "/vuelos-baratos");
        this.CARS_ROUTING_DESTINATION = C41063f.m123530q("/alquiler-coches", "/aluguel-de-carros", "/autohuren", "/autonvuokraus", "/autoverhuur", "/biludlejning", "/car-hire", "/car-rental", "/car-search", "/cars", "/carsearch", "/hyrbil", "/leiebil", "/location-voiture", "/mietwagen", "/noleggio-auto", "/rent-a-car", "/renta-de-autos", "/renta-de-autos-economicos", "/carsearch/details");
        this.LX_ROUTING_DESTINATION = C41063f.m123530q("/a-voir-a-faire", "/actividades", "/activiteiten", "/activity-search", "/activitysearch", "/aktivitaeten", "/aktiviteter", "/atividades", "/cose-da-fare", "/events-tickets", "/tekemista", "/things-to-do", "/things-to-do/fr/search", "/things-to-do/search");
        this.HELP_CENTER_ROUTING_DESTINATION = C41063f.m123530q(com.expedia.profile.utils.Constants.HELP_CENTER_EXPEDIA, "/service");
        this.MERCHANDISING_DESTINATIONS = C41063f.m123530q("/lp/b/nearby-holidays", "/lp/b/deals", "/deals", "/lp/b/lastminutedeals", "/lastminutedeals", "/lp/b/go-vip");
        this.DEAL_DISCOVERY_DEEPLINK = C41063f.m123530q("/discover-flight-deals", "/deals-destination");
        this.destinationTravelGuide = "/native-travel-guide-poc/";
        this.discoverDestinationsTravelGuide = "/discover-destinations";
        this.destinationCategoryTravelGuide = "/destination-category/";
        this.destinationWishlistWizard = "/wishlist/wizard-page";
        this.destinationScreenWishlist = "/wishlist/destination-page";
        this.wishlistSeeAllDestinations = "/wishlist/saved-destinations-page";
        this.compareProperties = "/compare-properties";
        this.VRBO_LEGACY_CHECKOUT = Pattern.compile("(?:\\/[a-z]{2}-[a-z]{2})?\\/td\\/tc(?:(?:\\/a)?\\/checkout\\/\\d+\\.\\d+\\.\\d+|\\/paymentrequest)");
        this.TICKET_NETWORK_HOST = "mtt.tickettransaction";
        this.TICKET_NETWORK_BOOKING_PATH = "/event-tickets/";
        this.BABYQUIP_HOST = "babyquip.com";
        this.TRIP_PACKAGE_INTERCEPT_WHITELIST = C41063f.m123521h("/trips");
        this.WEBVIEW_PARAMETER_KEY = "webview";
    }

    private final String doPartialMatchForDestination(String destination) {
        if (Constants.HOTEL_INFO_SITE_PATTERN.matcher(destination).find()) {
            return "hotel-infosite";
        }
        if (this.SIGN_IN.matcher(destination).find()) {
            return "/signin";
        }
        if (StringsKt.m130301U(destination, this.HOTEL_REVIEW, false, 2, null)) {
            return "/review-submission";
        }
        if (StringsKt.m130297S(destination, "/activities", true)) {
            return "/activities";
        }
        List<String> list = this.LX_ROUTING_DESTINATION;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.m130301U(destination, (String) it.next(), false, 2, null)) {
                    return "/things-to-do";
                }
            }
        }
        return this.flightSEOSearchHandling.matcher(destination).find() ? "/flight-seo-search" : this.travelGuideSEOHandling.matcher(destination).find() ? "/travel-guide-seo" : this.VRBO_LEGACY_CHECKOUT.matcher(destination).find() ? "/checkout" : destination;
    }

    private final ActivityDeepLink emptySearchActivityLink() {
        ActivityDeepLink activityDeepLink = new ActivityDeepLink();
        activityDeepLink.setShouldDeeplinkSearchForm(true);
        return activityDeepLink;
    }

    private final DeepLink flightInformationPageHandling(HttpUrl mutableUrl, boolean enableFISDeeplinkWithJourneyContinuationId) {
        String strQueryParameter = mutableUrl.queryParameter("journeyContinuationId");
        if (!enableFISDeeplinkWithJourneyContinuationId || strQueryParameter == null || strQueryParameter.length() == 0) {
            return new WebDeepLink(mutableUrl.getUrl(), null, 2, null);
        }
        FlightsMetaDeepLink flightsMetaDeepLink = new FlightsMetaDeepLink();
        flightsMetaDeepLink.setJourneyIdentifier(strQueryParameter);
        return flightsMetaDeepLink;
    }

    private final DeepLink flightSEOSearchHandling(HttpUrl mutableUrl) {
        return new FlightSearchResultSEOWebDeepLink(mutableUrl.getUrl());
    }

    private final DeepLink getBttnDeepLinkForLpPath(HttpUrl mutableUrl) {
        if (!Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia")) {
            return new HomeDeepLink(false, C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, mutableUrl.getUrl()), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, "Bttn deeplink for lp path failed")));
        }
        return new WebDeepLink(Constants.HTTPS_PREFIX + this.currentPOSUrl + HttpUrl.INSTANCE.get(mutableUrl.getUrl()).encodedPath(), null, 2, null);
    }

    private final DateTime getCarParsedDateTimeQueryParameterIfExists(HttpUrl data, String dateParamName, String timeParamName, DateTimeFormatter dateTimeFormatter) throws NumberFormatException {
        if (!data.queryParameterNames().contains(dateParamName) || !data.queryParameterNames().contains(timeParamName)) {
            return null;
        }
        try {
            LocalDate localDate = LocalDate.parse(URLDecoder.decode(data.queryParameter(dateParamName), "UTF-8"), dateTimeFormatter);
            Matcher matcher = this.TIME.matcher(data.queryParameter(timeParamName));
            if (!matcher.find()) {
                return null;
            }
            int i14 = Integer.parseInt(matcher.group(1));
            int i15 = Integer.parseInt(matcher.group(2));
            if (matcher.group(3).equals("PM")) {
                i14 += 12;
            }
            return new DateTime(localDate.getYear(), localDate.getMonthOfYear(), localDate.getDayOfMonth(), i14, i15);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void getChildrenAges(java.lang.String r8, com.expedia.bookings.deeplink.PackageDeepLink r9) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            java.lang.String r7 = ","
            java.lang.String r0 = "|"
            java.lang.String[] r2 = new java.lang.String[]{r7, r0}
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            java.util.List r7 = kotlin.text.StringsKt.split$default(r1, r2, r3, r4, r5, r6)
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto Ld4
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L1e
            goto Ld4
        L1e:
            java.util.Iterator r7 = r7.iterator()
        L22:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Ld4
            java.lang.Object r8 = r7.next()
            r0 = r8
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r8 = ":"
            java.lang.String[] r1 = new java.lang.String[]{r8}
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            java.util.List r8 = kotlin.text.StringsKt.split$default(r0, r1, r2, r3, r4, r5)
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L48
            java.lang.Object r2 = kotlin.collections.CollectionsKt.m123365x0(r8, r1)
            java.lang.String r2 = (java.lang.String) r2
            goto L49
        L48:
            r2 = r0
        L49:
            r3 = 1
            if (r2 == 0) goto L78
            boolean r2 = kotlin.text.StringsKt.m130339n0(r2)
            if (r2 == 0) goto L53
            goto L78
        L53:
            java.lang.Object r2 = r8.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.length()
            r4 = 2
            if (r2 < r4) goto L78
            java.lang.Object r2 = kotlin.collections.CollectionsKt.m123365x0(r8, r1)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L78
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            if (r2 == 0) goto L78
            int r2 = java.lang.Integer.parseInt(r2)
            goto L79
        L78:
            r2 = r3
        L79:
            if (r8 == 0) goto L81
            java.lang.Object r0 = kotlin.collections.CollectionsKt.m123365x0(r8, r3)
            java.lang.String r0 = (java.lang.String) r0
        L81:
            if (r0 == 0) goto L94
            boolean r0 = kotlin.text.StringsKt.m130339n0(r0)
            if (r0 == 0) goto L8a
            goto L94
        L8a:
            java.lang.Object r8 = r8.get(r3)
            java.lang.String r8 = (java.lang.String) r8
            int r1 = java.lang.Integer.parseInt(r8)
        L94:
            java.util.Map r8 = r9.getMultiRoomChildren()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r8 = r8.containsKey(r0)
            if (r8 == 0) goto Lbb
            java.util.Map r8 = r9.getMultiRoomChildren()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r8 = r8.get(r0)
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L22
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r8.add(r0)
            goto L22
        Lbb:
            java.util.Map r8 = r9.getMultiRoomChildren()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1}
            java.util.List r1 = kotlin.collections.C41063f.m123533t(r1)
            r8.put(r0, r1)
            goto L22
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.deeplink.UniversalDeepLinkParser.getChildrenAges(java.lang.String, com.expedia.bookings.deeplink.PackageDeepLink):void");
    }

    private final Set<String> getKnownParamsMap(FlightDeepLink flightDeepLink) {
        HashSet hashSetM123630f = C41081x.m123630f(UrlParamsAndKeys.passengersParam, UrlParamsAndKeys.optionsParam, "sortby", CarSearchUrlQueryParams.PARAM_LANGID, UrlParamsAndKeys.tripParam, UrlParamsAndKeys.jcidParam);
        if (flightDeepLink.getTripType() != FlightSearchParams.TripType.MULTI_DEST) {
            C41068k.m123545F(hashSetM123630f, new String[]{UrlParamsAndKeys.legOneParam, UrlParamsAndKeys.legTwoParam});
        }
        return hashSetM123630f;
    }

    private final HttpUrl getMutableUrl(HttpUrl deeplink) {
        return shouldTransformDeeplink(deeplink) ? transformDeeplinkUsingParameter(deeplink) : deeplink;
    }

    private final FlightSearchParams.TripType getTripType(HttpUrl data) {
        String lowerCase;
        String strQueryParameter = data.queryParameter(this.TRIP);
        if (strQueryParameter != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = strQueryParameter.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1012417847) {
                if (iHashCode != -4084045) {
                    if (iHashCode == 104256825 && lowerCase.equals("multi")) {
                        return FlightSearchParams.TripType.MULTI_DEST;
                    }
                } else if (lowerCase.equals("roundtrip")) {
                    return FlightSearchParams.TripType.RETURN;
                }
            } else if (lowerCase.equals("oneway")) {
                return FlightSearchParams.TripType.ONE_WAY;
            }
        }
        return FlightSearchParams.TripType.UNKNOWN;
    }

    private final DeepLink handleHcomDeeplinks(HttpUrl url) {
        if (HobDeeplinkParser.INSTANCE.getCREDIT_CARD().m130253h(url.getUrl())) {
            return new CreditCardPageDeeplink();
        }
        if (Intrinsics.m123810e(url.encodedPath(), AgentHeaderCreator.AGENT_DIVIDER) && url.encodedQuery() == null) {
            return new HomeDeepLink(false, C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, url.getUrl()), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, "Hcom encodedQuery is null")));
        }
        if (url.queryParameterNames().contains(this.RFFRID)) {
            this.couponDeepLinkData.setReferrerQueryParams("&" + url.query());
        }
        return parseWebUniversalDeepLink(url);
    }

    private final DeepLink handleInboxDeeplink() {
        return InboxDeepLink.INSTANCE;
    }

    private final DeepLink handleOneInboxDeeplink(HttpUrl mutableUrl) {
        String str = (String) CollectionsKt.m123306I0(mutableUrl.pathSegments());
        String strQueryParameter = mutableUrl.queryParameter("isFromApp");
        Boolean boolValueOf = strQueryParameter != null ? Boolean.valueOf(Boolean.parseBoolean(strQueryParameter)) : null;
        if (Intrinsics.m123810e(str, C20312i.f69494e)) {
            str = null;
        }
        return new OneInboxDeeplink(str, boolValueOf != null ? boolValueOf.booleanValue() : false);
    }

    private final DeepLink handleOtherDeeplinks(HttpUrl mutableUrl, String routingDestination) {
        if (HobDeeplinkParser.INSTANCE.getAFFILIATE_LINK().m130253h(mutableUrl.getUrl())) {
            return parseAffiliateDeeplink(mutableUrl);
        }
        if (this.affiliateShopDeeplinkParser.isAffiliateShopDeeplink(mutableUrl)) {
            return this.affiliateShopDeeplinkParser.parseAffiliateShopDeeplink(mutableUrl);
        }
        if (Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), this.HCOM) && CollectionsKt.m123339k0(this.configDomainsSet, mutableUrl.topPrivateDomain())) {
            return handleHcomDeeplinks(mutableUrl);
        }
        if (isAffiliateTraffic(mutableUrl) && shouldShowNativeForAffiliateTraffic()) {
            return new HomeDeepLink(false, null, 3, null);
        }
        String strHost = mutableUrl.host();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strHost.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.m130301U(lowerCase, this.TICKET_NETWORK_HOST, false, 2, null) || StringsKt.m130301U(mutableUrl.encodedPath(), this.TICKET_NETWORK_BOOKING_PATH, false, 2, null)) {
            return new TicketNetworkDeeplink(mutableUrl.getUrl());
        }
        String strHost2 = mutableUrl.host();
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase2 = strHost2.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.m130301U(lowerCase2, this.BABYQUIP_HOST, false, 2, null)) {
            return new BabyQuipDeeplink(mutableUrl.getUrl());
        }
        if (CollectionsKt.m123339k0(this.configDomainsSet, mutableUrl.topPrivateDomain())) {
            return parseWebDeepLink(mutableUrl, routingDestination);
        }
        String url = mutableUrl.getUrl();
        String str = "getRoutingDestination returned " + routingDestination;
        DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, url, null, str, 2, null);
        return new HomeDeepLink(false, C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, url), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, str)));
    }

    private final DeepLink infositeHandling(HttpUrl mutableUrl, String dateFormat, boolean isFromSEODeepLink) {
        return StringsKt.m130301U(mutableUrl.getUrl(), "/mobile/deeplink", false, 2, null) ? parseHotelInfoSiteUniversalDeepLink(mutableUrl, dateFormat) : isFromSEODeepLink ? new HotelInfositeSEONativeDeeplink(parseHotelInfoSiteUniversalDeepLink(mutableUrl, dateFormat)) : parseHotelInfoSiteUniversalDeepLink(mutableUrl, dateFormat);
    }

    private final boolean isAffiliateTraffic(HttpUrl httpUrl) {
        boolean z14;
        String strQueryParameter;
        String url = httpUrl.getUrl();
        LinkedHashSet<String> DEEP_LINK_AFFILIATE_ID_KEYS = Constants.DEEP_LINK_AFFILIATE_ID_KEYS;
        Intrinsics.checkNotNullExpressionValue(DEEP_LINK_AFFILIATE_ID_KEYS, "DEEP_LINK_AFFILIATE_ID_KEYS");
        LinkedHashSet<String> DEEP_LINK_AFFILIATE_VANITY_URL_KEYS = Constants.DEEP_LINK_AFFILIATE_VANITY_URL_KEYS;
        Intrinsics.checkNotNullExpressionValue(DEEP_LINK_AFFILIATE_VANITY_URL_KEYS, "DEEP_LINK_AFFILIATE_VANITY_URL_KEYS");
        if (StringsKt.m130319d0(url, C41082y.m123637m(DEEP_LINK_AFFILIATE_ID_KEYS, DEEP_LINK_AFFILIATE_VANITY_URL_KEYS), 0, true, 2, null) == null) {
            return false;
        }
        Set<String> setQueryParameterNames = httpUrl.queryParameterNames();
        if ((setQueryParameterNames instanceof Collection) && setQueryParameterNames.isEmpty()) {
            z14 = false;
        } else {
            Iterator<T> it = setQueryParameterNames.iterator();
            while (it.hasNext()) {
                if (C41405k.m130398A((String) it.next(), Constants.AFFILIATE_MDPCID_PARAM, true)) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
        }
        return !z14 || ((strQueryParameter = httpUrl.queryParameter(Constants.AFFILIATE_MDPCID_PARAM)) != null && StringsKt.m130297S(strQueryParameter, "direct", true));
    }

    private final boolean isAffiliateTrafficForButtonMerchant(HttpUrl httpUrl) {
        return isAffiliateTraffic(httpUrl) && this.bttnDomain.matcher(httpUrl.host()).matches();
    }

    private final boolean isBttnHome(HttpUrl mutableUrl) {
        return Intrinsics.m123810e(mutableUrl.encodedPath(), AgentHeaderCreator.AGENT_DIVIDER);
    }

    private final boolean isButtonCtDeepLink(HttpUrl httpUrl) {
        return this.bttnCtDomain.matcher(httpUrl.getUrl()).find();
    }

    private final boolean isButtonDeepLink(HttpUrl httpUrl) {
        return this.bttnDomain.matcher(httpUrl.host()).find();
    }

    private final boolean isButtonLPDeepLink(HttpUrl httpUrl) {
        return this.bttnlpDomain.matcher(httpUrl.getUrl()).find();
    }

    private final boolean isComparePropertiesDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.compareProperties, false, 2, null);
    }

    private final boolean isCurrentSearch(HttpUrl deepLink) {
        String strQueryParameter = deepLink.queryParameter(ShoppingDeeplinkValues.PARAMS_CURRENT_SEARCH);
        if (strQueryParameter != null) {
            return Intrinsics.m123810e(StringsKt.m130350s1(strQueryParameter), Boolean.TRUE);
        }
        return false;
    }

    private final boolean isDestinationCategoryTravelGuideDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.destinationCategoryTravelGuide, false, 2, null);
    }

    private final boolean isDestinationTravelGuideDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.destinationTravelGuide, false, 2, null);
    }

    private final boolean isDiscoverDestinationsDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.discoverDestinationsTravelGuide, false, 2, null);
    }

    private final boolean isHelpCenterDeepLink(HttpUrl mutableUrl) {
        List<String> list = this.HELP_CENTER_ROUTING_DESTINATION;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m130362y1((String) it.next(), '/'));
        }
        return arrayList.contains(CollectionsKt.m123361v0(mutableUrl.pathSegments()));
    }

    private final boolean isHotelEdgeCasesShouldOpenInWebView(HttpUrl deepLink) {
        String strQueryParameter;
        String strQueryParameter2;
        String strQueryParameter3;
        String strQueryParameter4 = deepLink.queryParameter("regionId");
        return ((strQueryParameter4 == null || StringsKt.m130339n0(strQueryParameter4)) && (((strQueryParameter = deepLink.queryParameter("hotelId")) == null || StringsKt.m130339n0(strQueryParameter)) && (((strQueryParameter2 = deepLink.queryParameter("location")) == null || StringsKt.m130339n0(strQueryParameter2)) && (((strQueryParameter3 = deepLink.queryParameter("selected")) == null || StringsKt.m130339n0(strQueryParameter3)) && !isCurrentSearch(deepLink))))) || C41405k.m130398A(deepLink.queryParameter(Constants.HOTEL_FILTER_SORT_KEY), "vacationRental", true) || deepLink.encodedPathSegments().contains("hotel-deals");
    }

    private final boolean isLodgingHost(String host) {
        return Intrinsics.m123810e(host, "hotelsearch");
    }

    private final boolean isOnlyHost(HttpUrl url) {
        return url.querySize() == 0 && Intrinsics.m123810e(url.pathSegments(), C41062e.m123518e(""));
    }

    private final boolean isTravelerChatDeepLink(HttpUrl url) {
        return C41405k.m130420y(url.getUrl(), "virtualAgentControl", true);
    }

    private final boolean isWishlistDestinationDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.destinationScreenWishlist, false, 2, null);
    }

    private final boolean isWishlistSeeAllDestinationsDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.wishlistSeeAllDestinations, false, 2, null);
    }

    private final boolean isWishlistWizardDeepLink(HttpUrl url) {
        return StringsKt.m130301U(url.encodedPath(), this.destinationWishlistWizard, false, 2, null);
    }

    private final void parseAdTrackingInfo(HttpUrl data, HotelDeepLink hotelDeepLink) {
        String strQueryParameter = data.queryParameter("trackingData");
        hotelDeepLink.setAdTrackingInfo(strQueryParameter != null ? new PropertyData.TrackingInfo(data.queryParameter("beaconIssued"), data.queryParameter("candidateHmGuid"), data.queryParameter("position"), data.queryParameter("rank"), data.queryParameter("slots"), data.queryParameter("testVersionOverride"), strQueryParameter) : null);
    }

    private final Boolean parseBooleanOrNull(String value) {
        String lowerCase;
        if (value != null) {
            lowerCase = value.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.m123810e(lowerCase, InterfaceC20301b.a.f69438p)) {
            return Boolean.TRUE;
        }
        if (Intrinsics.m123810e(lowerCase, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    private final DeepLink parseBttnDeepLink(HttpUrl mutableUrl, HttpUrl url, boolean isFromSEODeepLink) {
        return isMobileDeeplinkWithAffcid$ExpediaBookings_release(mutableUrl) ? parseOtherDeepLinks(mutableUrl, url, isFromSEODeepLink) : isButtonCtDeepLink(mutableUrl) ? getBttnDeepLinkForLpPath(mutableUrl) : isAffiliateTraffic(mutableUrl) ? parseOtherDeepLinks(mutableUrl, url, isFromSEODeepLink) : isBttnHome(mutableUrl) ? new HomeDeepLink(false, null, 3, null) : isButtonLPDeepLink(mutableUrl) ? getBttnDeepLinkForLpPath(mutableUrl) : parseOtherDeepLinks(mutableUrl, url, isFromSEODeepLink);
    }

    private final DeepLink parseC2CDeepLink(HttpUrl url) {
        String strQueryParameter = url.queryParameter("offerCode");
        if (strQueryParameter == null) {
            strQueryParameter = "";
        }
        return new C2CDeepLink(strQueryParameter);
    }

    private final void parseCabinClassForPackagesPDP(HttpUrl data, PackageDeepLink packagesDeepLink) {
        String strQueryParameter;
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url = data.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        if (httpUrl.queryParameter(UrlParamsAndKeys.cabinKey) == null || (strQueryParameter = httpUrl.queryParameter(UrlParamsAndKeys.cabinKey)) == null) {
            return;
        }
        int iHashCode = strQueryParameter.hashCode();
        if (iHashCode == 98) {
            if (strQueryParameter.equals("b")) {
                packagesDeepLink.setFlightCabinClass("BUSINESS");
            }
        } else if (iHashCode == 112) {
            if (strQueryParameter.equals("p")) {
                packagesDeepLink.setFlightCabinClass("PREMIUM_COACH");
            }
        } else if (iHashCode == 101) {
            if (strQueryParameter.equals("e")) {
                packagesDeepLink.setFlightCabinClass(Constants.DEFAULT_CABIN_CLASS);
            }
        } else if (iHashCode == 102 && strQueryParameter.equals(PhoneLaunchActivity.TAG)) {
            packagesDeepLink.setFlightCabinClass("FIRST");
        }
    }

    private final CarDeepLink parseCarUniversalDeepLink(HttpUrl data, String dateFormat) {
        CarDeepLink carDeepLink = new CarDeepLink();
        DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern(dateFormat);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterForPattern, "forPattern(...)");
        carDeepLink.setPickupDateTime(getCarParsedDateTimeQueryParameterIfExists(data, "date1", "time1", dateTimeFormatterForPattern));
        DateTimeFormatter dateTimeFormatterForPattern2 = DateTimeFormat.forPattern(dateFormat);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterForPattern2, "forPattern(...)");
        carDeepLink.setDropoffDateTime(getCarParsedDateTimeQueryParameterIfExists(data, "date2", "time2", dateTimeFormatterForPattern2));
        carDeepLink.setCarKind(data.queryParameter("kind"));
        carDeepLink.setUrl(data.getUrl());
        String strQueryParameter = data.queryParameter("locn");
        if (strQueryParameter != null) {
            Matcher matcher = this.AIRPORT_CODE.matcher(strQueryParameter);
            if (matcher.find()) {
                carDeepLink.setPickupLocation(matcher.group(1));
            }
        }
        return carDeepLink;
    }

    private final HotelDeepLink parseCommonHotelDeeplinkFields(HotelDeepLink deeplink, final HttpUrl data, String dateFormat) throws NumberFormatException {
        LocalDate localDate;
        LocalDate localDate2;
        deeplink.setSearchId(data.queryParameter("searchId"));
        deeplink.setRegionId(data.queryParameter("regionId"));
        String strQueryParameter = data.queryParameter("chkin");
        if (strQueryParameter == null && (strQueryParameter = data.queryParameter("startDate")) == null && (strQueryParameter = data.queryParameter("arrival")) == null) {
            strQueryParameter = data.queryParameter("arrivalDate");
        }
        if (strQueryParameter == null || (localDate = StringExtensionsKt.toLocalDate(strQueryParameter, dateFormat)) == null) {
            String strQueryParameter2 = data.queryParameter("checkInDate");
            localDate = strQueryParameter2 != null ? StringExtensionsKt.toLocalDate(strQueryParameter2, "yyyy-MM-dd") : null;
        }
        deeplink.setCheckInDate(localDate);
        String strQueryParameter3 = data.queryParameter("chkout");
        if (strQueryParameter3 == null && (strQueryParameter3 = data.queryParameter("endDate")) == null && (strQueryParameter3 = data.queryParameter("departure")) == null) {
            strQueryParameter3 = data.queryParameter("departureDate");
        }
        if (strQueryParameter3 == null || (localDate2 = StringExtensionsKt.toLocalDate(strQueryParameter3, dateFormat)) == null) {
            String strQueryParameter4 = data.queryParameter("checkOutDate");
            localDate2 = strQueryParameter4 != null ? StringExtensionsKt.toLocalDate(strQueryParameter4, "yyyy-MM-dd") : null;
        }
        deeplink.setCheckOutDate(localDate2);
        deeplink.setMctc((Integer) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.deeplink.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UniversalDeepLinkParser.parseCommonHotelDeeplinkFields$lambda$43(data);
            }
        }));
        String strQueryParameter5 = data.queryParameter("mdpdtl");
        if (strQueryParameter5 == null) {
            strQueryParameter5 = data.queryParameter("MDPDTL");
        }
        deeplink.setMetaDistributionPartnersDetails(strQueryParameter5);
        String strQueryParameter6 = data.queryParameter("icmdtl");
        if (strQueryParameter6 == null) {
            strQueryParameter6 = data.queryParameter("ICMDTL");
        }
        deeplink.setTripAdvisorMarketingDetails(strQueryParameter6);
        deeplink.setSearchEngineMarketingCodeId(data.queryParameter("semcid"));
        deeplink.setSearchEngineMarketingDetail(data.queryParameter("semdtl"));
        deeplink.setHeroImageId(data.queryParameter(Constants.HERO_IMAGE_ID));
        String strQueryParameter7 = data.queryParameter(ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS);
        deeplink.setShopWithPoints(strQueryParameter7 != null ? StringsKt.m130350s1(strQueryParameter7) : null);
        List<String> listQueryParameterValues = data.queryParameterValues("house_rules_group");
        ArrayList arrayList = new ArrayList();
        for (String str : listQueryParameterValues) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        deeplink.setHouseRulesGroup(arrayList);
        deeplink.setTurnPriceAlerts((Boolean) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.deeplink.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UniversalDeepLinkParser.parseCommonHotelDeeplinkFields$lambda$45(data);
            }
        }));
        parseNumberOfAdultsAndChildren(data, deeplink);
        parseAdTrackingInfo(data, deeplink);
        if (data.queryParameterNames().contains(DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO)) {
            String strQueryParameter8 = data.queryParameter(DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO);
            deeplink.setDeeplinkSourceInfo(strQueryParameter8 != null ? DeeplinkSourceInfoKt.toDeeplinkSourceInfo(strQueryParameter8) : null);
        }
        deeplink.setSort(data.queryParameter(Constants.HOTEL_FILTER_SORT_KEY));
        String strQueryParameter9 = data.queryParameter(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_TYPE_ID);
        if (strQueryParameter9 == null) {
            strQueryParameter9 = "";
        }
        String strQueryParameter10 = data.queryParameter(PackageUnrealDealsConstantsKt.CARD_LINK_RATE_PLAN_ID);
        deeplink.setSearchOfferData(new SearchOfferData(strQueryParameter9, strQueryParameter10 != null ? strQueryParameter10 : ""));
        List<String> listQueryParameterValues2 = data.queryParameterValues(Constants.HOTEL_FILTER_AMENITIES_KEY);
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : listQueryParameterValues2) {
            String validPropertyFilterAmenity = str2 != null ? HotelGraphQLSearchExtensionsKt.getValidPropertyFilterAmenity(str2) : null;
            if (validPropertyFilterAmenity != null) {
                arrayList2.add(validPropertyFilterAmenity);
            }
        }
        deeplink.setAmenitiesFilter(arrayList2);
        List<String> listQueryParameterValues3 = data.queryParameterValues(Constants.HOTEL_FILTER_MEAL_PLAN_KEY);
        ArrayList arrayList3 = new ArrayList();
        for (String str3 : listQueryParameterValues3) {
            if (str3 != null) {
                arrayList3.add(str3);
            }
        }
        deeplink.setMealPlan(arrayList3);
        List<String> listQueryParameterValues4 = data.queryParameterValues(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY);
        ArrayList arrayList4 = new ArrayList();
        for (String str4 : listQueryParameterValues4) {
            if (str4 != null) {
                arrayList4.add(str4);
            }
        }
        deeplink.setPaymentType(arrayList4);
        List<String> listQueryParameterValues5 = data.queryParameterValues(Constants.HOTEL_FILTER_FREE_CANCELLATION_GROUP_KEY);
        ArrayList arrayList5 = new ArrayList();
        for (String str5 : listQueryParameterValues5) {
            if (str5 != null) {
                arrayList5.add(str5);
            }
        }
        deeplink.setFreeCancellationGroup(arrayList5);
        deeplink.setSelectedHotelId(data.queryParameter("selected"));
        deeplink.setFlexibleDates(CollectionsKt.m123302E0(CollectionsKt.m123355s0(data.queryParameterValues(ShoppingDeeplinkValues.PARAMS_FLEXIBILITY)), ",", null, null, 0, null, null, 62, null));
        deeplink.setFlexibleSearchRequirement(data.queryParameter(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT));
        List<String> listQueryParameterValues6 = data.queryParameterValues(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES);
        ArrayList arrayList6 = new ArrayList();
        for (String str6 : listQueryParameterValues6) {
            if (str6 != null) {
                arrayList6.add(str6);
            }
        }
        deeplink.setFlexibleSearchRanges(arrayList6);
        deeplink.setSort(data.queryParameter(Constants.HOTEL_FILTER_SORT_KEY));
        return deeplink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer parseCommonHotelDeeplinkFields$lambda$43(HttpUrl httpUrl) {
        String strQueryParameter = httpUrl.queryParameter(ShoppingDeeplinkValues.PARAMS_MCTC);
        if (strQueryParameter != null) {
            return Integer.valueOf(Integer.parseInt(strQueryParameter));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean parseCommonHotelDeeplinkFields$lambda$45(HttpUrl httpUrl) {
        String strQueryParameter = httpUrl.queryParameter("turnoffalerts");
        if (strQueryParameter != null) {
            return Boolean.valueOf(Boolean.parseBoolean(strQueryParameter));
        }
        return null;
    }

    private final DestinationDeepLink parseDestinationCategoryTravelGuideDeepLink(HttpUrl httpUrl) {
        return new DestinationDeepLink(null, new Regex("/.*").replace((CharSequence) CollectionsKt.m123304G0(StringsKt.split$default(httpUrl.encodedPath(), new String[]{this.destinationCategoryTravelGuide}, false, 0, 6, null)), ""));
    }

    private final DestinationDeepLink parseDestinationTravelGuideDeepLink(HttpUrl httpUrl) {
        return new DestinationDeepLink(new Regex("/.*").replace((CharSequence) CollectionsKt.m123304G0(StringsKt.split$default(httpUrl.encodedPath(), new String[]{this.destinationTravelGuide}, false, 0, 6, null)), ""), null);
    }

    private final DestinationDeepLink parseDiscoverDestinationsDeepLink() {
        return new DestinationDeepLink(null, null);
    }

    private final DeepLink parseFDBDeepLink(HttpUrl url) {
        String strQueryParameter = url.queryParameter("flightRegistrationId");
        String strQueryParameter2 = url.queryParameter("orderId");
        String strQueryParameter3 = url.queryParameter("pageOrigin");
        hy0 hy0VarM151324a = strQueryParameter3 != null ? hy0.INSTANCE.m151324a(strQueryParameter3) : null;
        String strQueryParameter4 = url.queryParameter("redirectUrl");
        String strQueryParameter5 = url.queryParameter("source");
        return new FlightDelayBenefitDeepLink(strQueryParameter, strQueryParameter2, hy0VarM151324a, strQueryParameter4, strQueryParameter5 != null ? cy0.INSTANCE.m148579a(strQueryParameter5) : null);
    }

    private final DeepLink parseFlightUniversalDeepLink(HttpUrl data, String dateFormat) {
        FlightDeepLink flightDeepLink = new FlightDeepLink();
        String strQueryParameter = data.queryParameter(UrlParamsAndKeys.legOneParam);
        ArrayList arrayList = null;
        ParsedLeg parsedLeg = strQueryParameter != null ? this.legParser.parse(strQueryParameter, dateFormat) : null;
        String strQueryParameter2 = data.queryParameter(UrlParamsAndKeys.legTwoParam);
        ParsedLeg parsedLeg2 = strQueryParameter2 != null ? this.legParser.parse(strQueryParameter2, dateFormat) : null;
        flightDeepLink.setOrigin(parsedLeg != null ? parsedLeg.getOriginAirport() : null);
        flightDeepLink.setDestination(parsedLeg != null ? parsedLeg.getDestinationAirport() : null);
        flightDeepLink.setTripType(getTripType(data));
        Set<String> knownParamsMap = getKnownParamsMap(flightDeepLink);
        flightDeepLink.setDepartureDate(parsedLeg != null ? parsedLeg.getDepartureDate() : null);
        flightDeepLink.setReturnDate(parsedLeg2 != null ? parsedLeg2.getDepartureDate() : null);
        flightDeepLink.setQueryParams(FlightsMetaDeepLinkParser.INSTANCE.getQueryParams(data, knownParamsMap));
        List<Pair<String, String>> queryParams = flightDeepLink.getQueryParams();
        if (queryParams != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : queryParams) {
                if (this.legRegex.m130253h((CharSequence) ((Pair) obj).m122970e())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ParsedLeg parsedLeg3 = this.legParser.parse((String) ((Pair) it.next()).m122971f(), dateFormat);
                arrayList3.add(new FlightDeepLink.QueryLeg(parsedLeg3.getOriginAirport(), parsedLeg3.getDestinationAirport(), parsedLeg3.getDepartureDate()));
            }
            arrayList = arrayList3;
        }
        flightDeepLink.setQueryLegs(arrayList);
        String strQueryParameter3 = data.queryParameter(UrlParamsAndKeys.passengersParam);
        if (strQueryParameter3 != null) {
            Matcher matcher = this.CHILDREN.matcher(strQueryParameter3);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                List listSplit$default = StringsKt.split$default(strGroup, new String[]{";"}, false, 0, 6, null);
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = listSplit$default.iterator();
                while (it4.hasNext()) {
                    Integer intOrNull = StringsKt.toIntOrNull((String) it4.next());
                    if (intOrNull != null) {
                        arrayList4.add(intOrNull);
                    }
                }
                flightDeepLink.setChildren(arrayList4);
            }
            Matcher matcher2 = this.NUM_ADULTS.matcher(strQueryParameter3);
            if (matcher2.find()) {
                String strGroup2 = matcher2.group(1);
                Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
                Integer intOrNull2 = StringsKt.toIntOrNull(strGroup2);
                flightDeepLink.setNumAdults(intOrNull2 != null ? intOrNull2.intValue() : 0);
            }
            Matcher matcher3 = this.NUM_SENIORS.matcher(strQueryParameter3);
            if (matcher3.find()) {
                String strGroup3 = matcher3.group(1);
                Intrinsics.checkNotNullExpressionValue(strGroup3, "group(...)");
                Integer intOrNull3 = StringsKt.toIntOrNull(strGroup3);
                flightDeepLink.setNumSeniors(intOrNull3 != null ? intOrNull3.intValue() : 0);
            }
            Matcher matcher4 = this.INFANT_IN_LAP.matcher(strQueryParameter3);
            if (matcher4.find()) {
                flightDeepLink.setInfantSeatingInLap(Intrinsics.m123810e(matcher4.group(1), "Y"));
            }
        }
        String strQueryParameter4 = data.queryParameter(UrlParamsAndKeys.optionsParam);
        if (strQueryParameter4 != null) {
            Matcher matcher5 = this.CABIN_CLASS.matcher(strQueryParameter4);
            if (matcher5.find()) {
                flightDeepLink.setCabinClass(matcher5.group(1));
            }
        }
        if (data.queryParameterNames().isEmpty()) {
            flightDeepLink.setBaseURL(true);
        }
        return flightDeepLink;
    }

    private final HotelDeepLink parseHotelInfoSiteUniversalDeepLink(HttpUrl data, String dateFormat) throws NumberFormatException {
        HotelDeepLink commonHotelDeeplinkFields = parseCommonHotelDeeplinkFields(new HotelDeepLink(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, data, null, null, null, null, null, null, -1, Integer.MAX_VALUE, 63, null), data, dateFormat);
        Pattern pattern = Constants.HOTEL_INFO_SITE_PATTERN;
        String strEncodedPath = data.encodedPath();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strEncodedPath.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Matcher matcher = pattern.matcher(lowerCase);
        if (matcher.find()) {
            commonHotelDeeplinkFields.setHotelId(matcher.group(1));
        }
        commonHotelDeeplinkFields.setRfrr(data.queryParameter("rfrr"));
        commonHotelDeeplinkFields.setLatLong(data.queryParameter(ShoppingDeeplinkValues.PARAMS_COORDINATES));
        return commonHotelDeeplinkFields;
    }

    private final void parseHotelRating(final String rating, PackageDeepLink packageDeepLink) {
        int iIntValue;
        int iIntValue2;
        Pair pair = (Pair) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.deeplink.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UniversalDeepLinkParser.parseHotelRating$lambda$12(rating);
            }
        });
        ArrayList arrayList = new ArrayList();
        if (pair != null && (iIntValue = ((Number) pair.m122970e()).intValue()) <= (iIntValue2 = ((Number) pair.m122971f()).intValue())) {
            while (true) {
                arrayList.add(Integer.valueOf(iIntValue));
                if (iIntValue == iIntValue2) {
                    break;
                } else {
                    iIntValue++;
                }
            }
        }
        packageDeepLink.setHotelStarRating(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parseHotelRating$lambda$12(String str) {
        List listSplit$default;
        if (str == null || (listSplit$default = StringsKt.split$default(str, new String[]{FlightsConstants.MINUS_OPERATOR}, false, 0, 6, null)) == null) {
            return null;
        }
        return new Pair(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0)) / 10), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)) / 10));
    }

    private final HotelDeepLink parseHotelUniversalDeepLink(final HttpUrl data, String dateFormat) throws NumberFormatException {
        String lowerCase;
        if (Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), this.HCOM) && CollectionsKt.m123339k0(this.configDomainsSet, data.topPrivateDomain()) && data.queryParameterNames().contains(this.RFFRID)) {
            this.couponDeepLinkData.setReferrerQueryParams("&" + data.query());
        }
        HotelDeepLink commonHotelDeeplinkFields = parseCommonHotelDeeplinkFields(new HotelDeepLink(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, data, null, null, null, null, null, null, -1, Integer.MAX_VALUE, 63, null), data, dateFormat);
        String strQueryParameter = data.queryParameter("destination");
        if (strQueryParameter == null) {
            strQueryParameter = data.queryParameter("location");
        }
        commonHotelDeeplinkFields.setLocation(strQueryParameter);
        commonHotelDeeplinkFields.setLatLong(data.queryParameter(ShoppingDeeplinkValues.PARAMS_COORDINATES));
        Integer num = (Integer) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.deeplink.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UniversalDeepLinkParser.parseHotelUniversalDeepLink$lambda$16(data);
            }
        });
        commonHotelDeeplinkFields.setNumAdults(num != null ? num.intValue() : 0);
        commonHotelDeeplinkFields.setSortType(data.queryParameter(Constants.HOTEL_FILTER_SORT_KEY));
        commonHotelDeeplinkFields.setRegionId(data.queryParameter("regionId"));
        commonHotelDeeplinkFields.setHotelId(data.queryParameter("hotelId"));
        commonHotelDeeplinkFields.setHotelName(data.queryParameter(Constants.HOTEL_FILTER_HOTEL_NAME));
        commonHotelDeeplinkFields.setChainId(data.queryParameter(Constants.HOTEL_FILTER_CHAIN));
        commonHotelDeeplinkFields.setGroupId(data.queryParameter("group"));
        Boolean bool = (Boolean) TryExtensionsKt.tryOrNull(new Function0() { // from class: com.expedia.bookings.deeplink.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UniversalDeepLinkParser.parseHotelUniversalDeepLink$lambda$17(data);
            }
        });
        commonHotelDeeplinkFields.setShowFilterNotification(bool != null ? bool.booleanValue() : false);
        parseNumberOfAdultsAndChildren(data, commonHotelDeeplinkFields);
        String url = data.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase2 = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.m130301U(lowerCase2, "/hotels", false, 2, null) && data.queryParameterNames().size() == 1) {
            String sortType = commonHotelDeeplinkFields.getSortType();
            if (sortType != null) {
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = sortType.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.m123810e(lowerCase, "discounts")) {
                commonHotelDeeplinkFields.setMemberOnlyDealSearch(true);
            }
        }
        String url2 = data.getUrl();
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase3 = url2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (StringsKt.m130301U(lowerCase3, "/hotels", false, 2, null) && data.queryParameterNames().size() == 0) {
            commonHotelDeeplinkFields.setBaseURL(true);
        }
        List<String> listQueryParameterValues = data.queryParameterValues(Constants.HOTEL_FILTER_RATING_KEY);
        ArrayList arrayList = new ArrayList();
        for (String str : listQueryParameterValues) {
            Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        commonHotelDeeplinkFields.setStarRatingFilter(arrayList);
        String strQueryParameter2 = data.queryParameter("lodging");
        commonHotelDeeplinkFields.setVipFilter(strQueryParameter2 != null ? Boolean.valueOf(strQueryParameter2.equals("vip")) : null);
        List<String> listQueryParameterValues2 = data.queryParameterValues("lodging");
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : listQueryParameterValues2) {
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        commonHotelDeeplinkFields.setLodgingTypes(arrayList2);
        List<String> listQueryParameterValues3 = data.queryParameterValues(Constants.HOTEL_FILTER_PROPERTY_TYPE_GROUP);
        ArrayList arrayList3 = new ArrayList();
        for (String str3 : listQueryParameterValues3) {
            if (str3 != null) {
                arrayList3.add(str3);
            }
        }
        commonHotelDeeplinkFields.setPropertyTypeGroup(arrayList3);
        List<String> listQueryParameterValues4 = data.queryParameterValues(Constants.HOTEL_FILTER_ROOMS_SPACES_GROUP);
        ArrayList arrayList4 = new ArrayList();
        for (String str4 : listQueryParameterValues4) {
            if (str4 != null) {
                arrayList4.add(str4);
            }
        }
        commonHotelDeeplinkFields.setRoomsSpacesGroup(arrayList4);
        List<String> listQueryParameterValues5 = data.queryParameterValues(Constants.HOTEL_FILTER_AMENITIES_FACILITIES_GROUP);
        ArrayList arrayList5 = new ArrayList();
        for (String str5 : listQueryParameterValues5) {
            if (str5 != null) {
                arrayList5.add(str5);
            }
        }
        commonHotelDeeplinkFields.setAmenitiesFacilitiesGroup(arrayList5);
        List<String> listQueryParameterValues6 = data.queryParameterValues(Constants.HOTEL_FILTER_PROPERTY_REVIEWS_GROUP);
        ArrayList arrayList6 = new ArrayList();
        for (String str6 : listQueryParameterValues6) {
            if (str6 != null) {
                arrayList6.add(str6);
            }
        }
        commonHotelDeeplinkFields.setPropertyReviewsGroup(arrayList6);
        List<String> listQueryParameterValues7 = data.queryParameterValues("house_rules_group");
        ArrayList arrayList7 = new ArrayList();
        for (String str7 : listQueryParameterValues7) {
            if (str7 != null) {
                arrayList7.add(str7);
            }
        }
        commonHotelDeeplinkFields.setHouseRulesGroup(arrayList7);
        List<String> listQueryParameterValues8 = data.queryParameterValues(Constants.HOTEL_FILTER_PROPERTIES_GOOD_FOR_GROUP);
        ArrayList arrayList8 = new ArrayList();
        for (String str8 : listQueryParameterValues8) {
            if (str8 != null) {
                arrayList8.add(str8);
            }
        }
        commonHotelDeeplinkFields.setPropertiesGoodForGroup(arrayList8);
        List<String> listQueryParameterValues9 = data.queryParameterValues(Constants.HOTEL_FILTER_NEIGHBORHOOD_GROUP);
        ArrayList arrayList9 = new ArrayList();
        for (String str9 : listQueryParameterValues9) {
            if (str9 != null) {
                arrayList9.add(str9);
            }
        }
        commonHotelDeeplinkFields.setNeighborhoodGroup(arrayList9);
        List<String> listQueryParameterValues10 = data.queryParameterValues(Constants.HOTEL_FILTER_LOCATION_GROUP);
        ArrayList arrayList10 = new ArrayList();
        for (String str10 : listQueryParameterValues10) {
            if (str10 != null) {
                arrayList10.add(str10);
            }
        }
        commonHotelDeeplinkFields.setLocationGroup(arrayList10);
        List<String> listQueryParameterValues11 = data.queryParameterValues(Constants.HOTEL_FILTER_NEARBY_ACTIVITIES_GROUP);
        ArrayList arrayList11 = new ArrayList();
        for (String str11 : listQueryParameterValues11) {
            if (str11 != null) {
                arrayList11.add(str11);
            }
        }
        commonHotelDeeplinkFields.setNearbyActivitiesGroup(arrayList11);
        List<String> listQueryParameterValues12 = data.queryParameterValues(Constants.HOTEL_FILTER_PREMIER_HOST_GROUP);
        ArrayList arrayList12 = new ArrayList();
        for (String str12 : listQueryParameterValues12) {
            if (str12 != null) {
                arrayList12.add(str12);
            }
        }
        commonHotelDeeplinkFields.setPremierHostGroup(arrayList12);
        List<String> listQueryParameterValues13 = data.queryParameterValues(Constants.HOTEL_FILTER_SAFETY_GROUP);
        ArrayList arrayList13 = new ArrayList();
        for (String str13 : listQueryParameterValues13) {
            if (str13 != null) {
                arrayList13.add(str13);
            }
        }
        commonHotelDeeplinkFields.setSafetyGroup(arrayList13);
        List<String> listQueryParameterValues14 = data.queryParameterValues(Constants.HOTEL_FILTER_ACCESSIBILITY_FEATURE_GROUP);
        ArrayList arrayList14 = new ArrayList();
        for (String str14 : listQueryParameterValues14) {
            if (str14 != null) {
                arrayList14.add(str14);
            }
        }
        commonHotelDeeplinkFields.setAccessibilityFeaturesGroup(arrayList14);
        List<String> listQueryParameterValues15 = data.queryParameterValues(Constants.HOTEL_FILTER_BOOKING_OPTIONS_GROUP);
        ArrayList arrayList15 = new ArrayList();
        for (String str15 : listQueryParameterValues15) {
            if (str15 != null) {
                arrayList15.add(str15);
            }
        }
        commonHotelDeeplinkFields.setBookingOptionsGroup(arrayList15);
        List<String> listQueryParameterValues16 = data.queryParameterValues(Constants.HOTEL_FILTER_DISCOUNTS_GROUP);
        ArrayList arrayList16 = new ArrayList();
        for (String str16 : listQueryParameterValues16) {
            if (str16 != null) {
                arrayList16.add(str16);
            }
        }
        commonHotelDeeplinkFields.setDiscountsGroup(arrayList16);
        List<String> listQueryParameterValues17 = data.queryParameterValues(Constants.HOTEL_FILTER_VIRTUAL_TOUR_GROUP);
        ArrayList arrayList17 = new ArrayList();
        for (String str17 : listQueryParameterValues17) {
            if (str17 != null) {
                arrayList17.add(str17);
            }
        }
        commonHotelDeeplinkFields.setVirtualTourGroup(arrayList17);
        commonHotelDeeplinkFields.setBedroomCountGt(data.queryParameter(Constants.HOTEL_FILTER_BEDROOM_COUNT));
        commonHotelDeeplinkFields.setUsBathroomCountGt(data.queryParameter(Constants.HOTEL_FILTER_US_BATHROOM_COUNT));
        commonHotelDeeplinkFields.setFlexibleDates(CollectionsKt.m123302E0(CollectionsKt.m123355s0(data.queryParameterValues(ShoppingDeeplinkValues.PARAMS_FLEXIBILITY)), ",", null, null, 0, null, null, 62, null));
        commonHotelDeeplinkFields.setFlexibleSearchRequirement(data.queryParameter(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT));
        List<String> listQueryParameterValues18 = data.queryParameterValues(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES);
        ArrayList arrayList18 = new ArrayList();
        for (String str18 : listQueryParameterValues18) {
            if (str18 != null) {
                arrayList18.add(str18);
            }
        }
        commonHotelDeeplinkFields.setFlexibleSearchRanges(arrayList18);
        String str19 = AppsFlyerConstants.PRICE;
        List<String> listQueryParameterValues19 = data.queryParameterValues(AppsFlyerConstants.PRICE);
        ArrayList arrayList19 = new ArrayList();
        for (String str20 : listQueryParameterValues19) {
            if (str20 != null) {
                arrayList19.add(str20);
            }
        }
        commonHotelDeeplinkFields.setPriceRange(arrayList19);
        commonHotelDeeplinkFields.setGuestRating(data.queryParameter("guestRating"));
        commonHotelDeeplinkFields.setStayOptionsGroup(data.queryParameter(Constants.HOTEL_FILTER_STAY_OPTIONS_GROUP));
        List<String> listQueryParameterValues20 = data.queryParameterValues("rewards");
        ArrayList arrayList20 = new ArrayList();
        for (String str21 : listQueryParameterValues20) {
            if (str21 != null) {
                arrayList20.add(str21);
            }
        }
        commonHotelDeeplinkFields.setRewards(arrayList20);
        List<String> listQueryParameterValues21 = data.queryParameterValues(Constants.HOTEL_FILTER_ACCESSIBILITY);
        ArrayList arrayList21 = new ArrayList();
        for (String str22 : listQueryParameterValues21) {
            if (str22 != null) {
                arrayList21.add(str22);
            }
        }
        commonHotelDeeplinkFields.setAccessibility(arrayList21);
        List<String> listQueryParameterValues22 = data.queryParameterValues(Constants.HOTEL_FILTER_TRAVELER_TYPE);
        ArrayList arrayList22 = new ArrayList();
        for (String str23 : listQueryParameterValues22) {
            if (str23 != null) {
                arrayList22.add(str23);
            }
        }
        commonHotelDeeplinkFields.setTravelerType(arrayList22);
        List<String> listQueryParameterValues23 = data.queryParameterValues(Constants.HOTEL_FILTER_HOTEL_BRAND);
        ArrayList arrayList23 = new ArrayList();
        for (String str24 : listQueryParameterValues23) {
            if (str24 != null) {
                arrayList23.add(str24);
            }
        }
        commonHotelDeeplinkFields.setHotelBrand(arrayList23);
        List<String> listQueryParameterValues24 = data.queryParameterValues(Constants.HOTEL_FILTER_BEDROOM);
        ArrayList arrayList24 = new ArrayList();
        for (String str25 : listQueryParameterValues24) {
            if (str25 != null) {
                arrayList24.add(str25);
            }
        }
        commonHotelDeeplinkFields.setBedroomFilter(arrayList24);
        String strQueryParameter3 = data.queryParameter(Constants.HOTEL_FILTER_PRICING_GROUP);
        commonHotelDeeplinkFields.setPricingGroup(strQueryParameter3);
        if (strQueryParameter3 != null) {
            str19 = strQueryParameter3;
        }
        List<String> listQueryParameterValues25 = data.queryParameterValues(str19);
        ArrayList arrayList25 = new ArrayList();
        for (String str26 : listQueryParameterValues25) {
            if (str26 != null) {
                arrayList25.add(str26);
            }
        }
        commonHotelDeeplinkFields.setPriceRange(arrayList25);
        return commonHotelDeeplinkFields;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer parseHotelUniversalDeepLink$lambda$16(HttpUrl httpUrl) {
        String strQueryParameter = httpUrl.queryParameter("adults");
        if (strQueryParameter != null) {
            return Integer.valueOf(Integer.parseInt(strQueryParameter));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean parseHotelUniversalDeepLink$lambda$17(HttpUrl httpUrl) {
        String strQueryParameter = httpUrl.queryParameter(Constants.HOTEL_SEARCH_FLAG_SHOW_FILTER_NOTIFICATION);
        if (strQueryParameter != null) {
            return Boolean.valueOf(Boolean.parseBoolean(strQueryParameter));
        }
        return null;
    }

    private final DeepLink parseLandingDeepLink(HttpUrl deeplink) {
        return new WebDeepLink(deeplink.getUrl(), null, 2, null);
    }

    private final void parseNumberOfAdultsAndChildren(HttpUrl data, HotelDeepLink hotelDeepLink) throws NumberFormatException {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url = data.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        if (httpUrl.queryParameter("rm1") != null) {
            parseNumberOfAdultsAndChildrenWithRmType(httpUrl, hotelDeepLink);
            return;
        }
        if (httpUrl.queryParameter("adults") != null) {
            parseNumberOfAdultsAndChildrenWithCommaSeparatedValues(httpUrl, hotelDeepLink);
        } else if (httpUrl.queryParameter("numadult1") != null) {
            parseNumberOfAdultsAndChildrenWithNumType(httpUrl, hotelDeepLink);
        } else {
            hotelDeepLink.getMultiRoomAdults().put(1, 1);
        }
    }

    private final void parseNumberOfAdultsAndChildrenForPackagesFSR(HttpUrl data, PackageDeepLink packagesDeepLink) {
        Integer intOrNull;
        ArrayList arrayList;
        List listSplit$default;
        String strQueryParameter = data.queryParameter(UrlParamsAndKeys.passengersParam);
        if (strQueryParameter == null || strQueryParameter.length() == 0) {
            packagesDeepLink.getMultiRoomAdults().put(1, 1);
            return;
        }
        Matcher matcher = this.CHILDREN.matcher(strQueryParameter);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null || (listSplit$default = StringsKt.split$default(strGroup, new String[]{";"}, false, 0, 6, null)) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull2 != null) {
                        arrayList.add(intOrNull2);
                    }
                }
            }
            if (arrayList != null) {
                packagesDeepLink.setMultiRoomChildren(C41077t.m123595o(TuplesKt.m122991a(1, CollectionsKt.m123358t1(arrayList))));
            }
        }
        Matcher matcher2 = this.NUM_ADULTS.matcher(strQueryParameter);
        if (matcher2.find()) {
            String strGroup2 = matcher2.group(1);
            packagesDeepLink.setMultiRoomAdults(C41077t.m123595o(TuplesKt.m122991a(1, Integer.valueOf((strGroup2 == null || (intOrNull = StringsKt.toIntOrNull(strGroup2)) == null) ? 1 : intOrNull.intValue()))));
        }
        Matcher matcher3 = this.INFANT_IN_LAP.matcher(strQueryParameter);
        if (matcher3.find()) {
            packagesDeepLink.setInfantSeatingInLap(Boolean.valueOf(Intrinsics.m123810e(matcher3.group(1), "Y")));
        }
    }

    private final void parseNumberOfAdultsAndChildrenForPackagesPDP(HttpUrl data, PackageDeepLink packagesDeepLink) throws NumberFormatException {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url = data.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        if (httpUrl.queryParameter("rm1") != null) {
            parseNumberOfAdultsAndChildrenWithRmTypeForPackagesPDP(httpUrl, packagesDeepLink);
            return;
        }
        if (httpUrl.queryParameter("adults") != null) {
            m40942x7238124(httpUrl, packagesDeepLink);
            return;
        }
        if (httpUrl.queryParameter("numadult1") != null) {
            parseNumberOfAdultsAndChildrenWithNumTypeForPackagesPDP(httpUrl, packagesDeepLink);
        } else if (httpUrl.queryParameter("cadt") != null) {
            parseNumberOfAdultsAndChildrenWithNumTypeForPackagesPDP(httpUrl, packagesDeepLink);
        } else {
            packagesDeepLink.getMultiRoomAdults().put(1, 1);
        }
    }

    private final void parseNumberOfAdultsAndChildrenWithCommaSeparatedValues(HttpUrl lowerCaseUrl, HotelDeepLink hotelDeepLink) throws NumberFormatException {
        List listM123527n;
        String str;
        List list;
        try {
            String strQueryParameter = lowerCaseUrl.queryParameter("adults");
            List listSplit$default = strQueryParameter != null ? StringsKt.split$default(strQueryParameter, new String[]{","}, false, 0, 6, null) : null;
            String strQueryParameter2 = lowerCaseUrl.queryParameter("children");
            if (strQueryParameter2 == null || (listM123527n = StringsKt.split$default(strQueryParameter2, new String[]{","}, false, 0, 6, null)) == null) {
                listM123527n = C41063f.m123527n();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = listM123527n.iterator();
            while (true) {
                boolean z14 = false;
                if (!it.hasNext()) {
                    break;
                }
                List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{"_"}, false, 0, 6, null);
                if (listSplit$default2.size() > 1) {
                    String str2 = (String) listSplit$default2.get(0);
                    String str3 = (String) listSplit$default2.get(1);
                    if (Integer.parseInt(str2) <= 8) {
                        if (!linkedHashMap.containsKey(Integer.valueOf(Integer.parseInt(str2)))) {
                            linkedHashMap.put(Integer.valueOf(Integer.parseInt(str2)), new ArrayList());
                        }
                        List list2 = (List) linkedHashMap.get(Integer.valueOf(Integer.parseInt(str2)));
                        if ((list2 != null ? list2.size() : 0) < 6) {
                            int i14 = Integer.parseInt(str3);
                            if (i14 >= 0 && i14 < 18) {
                                z14 = true;
                            }
                            if (z14 && (list = (List) linkedHashMap.get(Integer.valueOf(Integer.parseInt(str2)))) != null) {
                                list.add(Integer.valueOf(i14));
                            }
                        }
                    }
                }
            }
            List list3 = listSplit$default;
            int iM123974l = C41123b.m123974l(list3 == null || list3.isEmpty() ? 1 : listSplit$default.size(), 8);
            int i15 = 0;
            while (i15 < iM123974l) {
                int i16 = (listSplit$default == null || (str = (String) listSplit$default.get(i15)) == null) ? 1 : Integer.parseInt(str);
                i15++;
                hotelDeepLink.getMultiRoomAdults().put(Integer.valueOf(i15), Integer.valueOf(C41123b.m123969g(C41123b.m123974l(i16, 14), 1)));
            }
            Iterator it4 = linkedHashMap.keySet().iterator();
            while (it4.hasNext()) {
                int iIntValue = ((Number) it4.next()).intValue();
                Integer num = hotelDeepLink.getMultiRoomAdults().get(Integer.valueOf(iIntValue));
                if ((num != null ? num.intValue() : 0) > 0) {
                    Map<Integer, List<Integer>> multiRoomChildren = hotelDeepLink.getMultiRoomChildren();
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    Object obj = linkedHashMap.get(Integer.valueOf(iIntValue));
                    Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
                    multiRoomChildren.put(numValueOf, (List) obj);
                }
            }
        } catch (NumberFormatException unused) {
            hotelDeepLink.getMultiRoomAdults().clear();
            hotelDeepLink.getMultiRoomChildren().clear();
            hotelDeepLink.getMultiRoomAdults().put(1, 1);
        }
    }

    /* renamed from: parseNumberOfAdultsAndChildrenWithCommaSeparatedValuesForPackagesPDP */
    private final void m40942x7238124(HttpUrl lowerCaseUrl, PackageDeepLink packagesDeepLink) throws NumberFormatException {
        List listM123527n;
        String str;
        List list;
        try {
            String strQueryParameter = lowerCaseUrl.queryParameter("adults");
            List listSplit$default = strQueryParameter != null ? StringsKt.split$default(strQueryParameter, new String[]{","}, false, 0, 6, null) : null;
            String strQueryParameter2 = lowerCaseUrl.queryParameter("children");
            if (strQueryParameter2 == null || (listM123527n = StringsKt.split$default(strQueryParameter2, new String[]{","}, false, 0, 6, null)) == null) {
                listM123527n = C41063f.m123527n();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = listM123527n.iterator();
            while (true) {
                boolean z14 = false;
                if (!it.hasNext()) {
                    break;
                }
                List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{"_"}, false, 0, 6, null);
                if (listSplit$default2.size() > 1) {
                    String str2 = (String) listSplit$default2.get(0);
                    String str3 = (String) listSplit$default2.get(1);
                    if (Integer.parseInt(str2) <= 8) {
                        if (!linkedHashMap.containsKey(Integer.valueOf(Integer.parseInt(str2)))) {
                            linkedHashMap.put(Integer.valueOf(Integer.parseInt(str2)), new ArrayList());
                        }
                        List list2 = (List) linkedHashMap.get(Integer.valueOf(Integer.parseInt(str2)));
                        if ((list2 != null ? list2.size() : 0) < 6) {
                            int i14 = Integer.parseInt(str3);
                            if (i14 >= 0 && i14 < 18) {
                                z14 = true;
                            }
                            if (z14 && (list = (List) linkedHashMap.get(Integer.valueOf(Integer.parseInt(str2)))) != null) {
                                list.add(Integer.valueOf(i14));
                            }
                        }
                    }
                }
            }
            List list3 = listSplit$default;
            int iM123974l = C41123b.m123974l(list3 == null || list3.isEmpty() ? 1 : listSplit$default.size(), 8);
            int i15 = 0;
            while (i15 < iM123974l) {
                int i16 = (listSplit$default == null || (str = (String) listSplit$default.get(i15)) == null) ? 1 : Integer.parseInt(str);
                i15++;
                packagesDeepLink.getMultiRoomAdults().put(Integer.valueOf(i15), Integer.valueOf(C41123b.m123969g(C41123b.m123974l(i16, 14), 1)));
            }
            Iterator it4 = linkedHashMap.keySet().iterator();
            while (it4.hasNext()) {
                int iIntValue = ((Number) it4.next()).intValue();
                Integer num = packagesDeepLink.getMultiRoomAdults().get(Integer.valueOf(iIntValue));
                if ((num != null ? num.intValue() : 0) > 0) {
                    Map<Integer, List<Integer>> multiRoomChildren = packagesDeepLink.getMultiRoomChildren();
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    Object obj = linkedHashMap.get(Integer.valueOf(iIntValue));
                    Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Int>");
                    multiRoomChildren.put(numValueOf, TypeIntrinsics.m123874c(obj));
                }
            }
        } catch (NumberFormatException unused) {
            packagesDeepLink.getMultiRoomAdults().clear();
            packagesDeepLink.getMultiRoomChildren().clear();
            packagesDeepLink.getMultiRoomAdults().put(1, 1);
        }
    }

    private final void parseNumberOfAdultsAndChildrenWithNumType(HttpUrl data, HotelDeepLink hotelDeepLink) {
        int i14;
        int i15;
        try {
            String strQueryParameter = data.queryParameter("numroom");
            int iM123974l = strQueryParameter != null ? C41123b.m123974l(Integer.parseInt(strQueryParameter), 8) : 1;
            if (1 > iM123974l) {
                return;
            }
            int i16 = 1;
            while (true) {
                String strQueryParameter2 = data.queryParameter("numadult" + i16);
                if (strQueryParameter2 != null) {
                    hotelDeepLink.getMultiRoomAdults().put(Integer.valueOf(i16), Integer.valueOf(C41123b.m123969g(C41123b.m123974l(Integer.parseInt(strQueryParameter2), 14), 1)));
                } else {
                    hotelDeepLink.getMultiRoomAdults().put(Integer.valueOf(i16), 1);
                }
                String strQueryParameter3 = data.queryParameter("numchild" + i16);
                if (strQueryParameter3 != null && (i14 = Integer.parseInt(strQueryParameter3)) > 0) {
                    ArrayList arrayList = new ArrayList();
                    int iM123974l2 = C41123b.m123974l(i14, 6);
                    if (1 <= iM123974l2) {
                        int i17 = 1;
                        while (true) {
                            String strQueryParameter4 = data.queryParameter(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + i16 + "child" + i17 + "age");
                            if (strQueryParameter4 != null && (i15 = Integer.parseInt(strQueryParameter4)) >= 0 && i15 <= 17) {
                                arrayList.add(Integer.valueOf(i15));
                            }
                            if (i17 == iM123974l2) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                    }
                    hotelDeepLink.getMultiRoomChildren().put(Integer.valueOf(i16), arrayList);
                }
                if (i16 == iM123974l) {
                    return;
                } else {
                    i16++;
                }
            }
        } catch (NumberFormatException unused) {
            hotelDeepLink.getMultiRoomAdults().clear();
            hotelDeepLink.getMultiRoomChildren().clear();
            hotelDeepLink.getMultiRoomAdults().put(1, 1);
        }
    }

    private final void parseNumberOfAdultsAndChildrenWithNumTypeForPackagesPDP(HttpUrl data, PackageDeepLink packagesDeepLink) {
        int iM123974l;
        int i14;
        int i15;
        List listSplit$default;
        String str;
        List listSplit$default2;
        try {
            String strQueryParameter = data.queryParameter("numroom");
            if (strQueryParameter != null) {
                iM123974l = C41123b.m123974l(Integer.parseInt(strQueryParameter), 8);
            } else {
                String strQueryParameter2 = data.queryParameter("crom");
                iM123974l = strQueryParameter2 != null ? C41123b.m123974l(Integer.parseInt(strQueryParameter2), 8) : 1;
            }
            if (1 <= iM123974l) {
                int i16 = 1;
                while (true) {
                    String strQueryParameter3 = data.queryParameter("numadult" + i16);
                    if (strQueryParameter3 == null) {
                        String strQueryParameter4 = data.queryParameter("cadt");
                        strQueryParameter3 = (strQueryParameter4 == null || (listSplit$default = StringsKt.split$default(strQueryParameter4, new String[]{","}, false, 0, 6, null)) == null || (str = (String) listSplit$default.get(i16 + (-1))) == null || (listSplit$default2 = StringsKt.split$default(str, new String[]{":"}, false, 0, 6, null)) == null) ? null : (String) listSplit$default2.get(1);
                    }
                    if (strQueryParameter3 != null) {
                        packagesDeepLink.getMultiRoomAdults().put(Integer.valueOf(i16), Integer.valueOf(C41123b.m123969g(C41123b.m123974l(Integer.parseInt(strQueryParameter3), 14), 1)));
                    } else {
                        packagesDeepLink.getMultiRoomAdults().put(Integer.valueOf(i16), 1);
                    }
                    String strQueryParameter5 = data.queryParameter("numchild" + i16);
                    if (strQueryParameter5 != null && (i14 = Integer.parseInt(strQueryParameter5)) > 0) {
                        ArrayList arrayList = new ArrayList();
                        int iM123974l2 = C41123b.m123974l(i14, 6);
                        if (1 <= iM123974l2) {
                            int i17 = 1;
                            while (true) {
                                String strQueryParameter6 = data.queryParameter(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + i16 + "child" + i17 + "age");
                                if (strQueryParameter6 != null && (i15 = Integer.parseInt(strQueryParameter6)) >= 0 && i15 <= 17) {
                                    arrayList.add(Integer.valueOf(i15));
                                }
                                if (i17 == iM123974l2) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                        }
                        packagesDeepLink.getMultiRoomChildren().put(Integer.valueOf(i16), arrayList);
                    }
                    if (i16 == iM123974l) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            String strQueryParameter7 = data.queryParameter("ages");
            if (strQueryParameter7 != null) {
                getChildrenAges(strQueryParameter7, packagesDeepLink);
            }
        } catch (NumberFormatException unused) {
            packagesDeepLink.getMultiRoomAdults().clear();
            packagesDeepLink.getMultiRoomChildren().clear();
            packagesDeepLink.getMultiRoomAdults().put(1, 1);
        }
    }

    private final void parseNumberOfAdultsAndChildrenWithRmType(HttpUrl data, HotelDeepLink hotelDeepLink) {
        int i14;
        for (int i15 = 1; i15 < 9; i15++) {
            try {
                String strQueryParameter = data.queryParameter(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + i15);
                if (strQueryParameter != null && strQueryParameter.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    int iM123969g = 1;
                    for (String str : StringsKt.split$default(strQueryParameter, new String[]{":"}, false, 0, 6, null)) {
                        if (C41405k.m130413P(str, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, false, 2, null)) {
                            iM123969g = C41123b.m123969g(C41123b.m123974l(Integer.parseInt(StringsKt.m130322e1(str, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, null, 2, null)), 14), 1);
                        } else if (C41405k.m130413P(str, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, false, 2, null) && arrayList.size() < 6 && (i14 = Integer.parseInt(StringsKt.m130322e1(str, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, null, 2, null))) >= 0 && i14 < 18) {
                            arrayList.add(Integer.valueOf(i14));
                        }
                    }
                    hotelDeepLink.getMultiRoomAdults().put(Integer.valueOf(i15), Integer.valueOf(iM123969g));
                    if (!arrayList.isEmpty()) {
                        hotelDeepLink.getMultiRoomChildren().put(Integer.valueOf(i15), arrayList);
                    }
                }
            } catch (NumberFormatException unused) {
                hotelDeepLink.getMultiRoomAdults().clear();
                hotelDeepLink.getMultiRoomChildren().clear();
                hotelDeepLink.getMultiRoomAdults().put(1, 1);
                return;
            }
        }
    }

    private final void parseNumberOfAdultsAndChildrenWithRmTypeForPackagesPDP(HttpUrl data, PackageDeepLink packagesDeepLink) {
        int i14;
        for (int i15 = 1; i15 < 9; i15++) {
            try {
                String strQueryParameter = data.queryParameter(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + i15);
                if (strQueryParameter != null && strQueryParameter.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    int iM123969g = 1;
                    for (String str : StringsKt.split$default(strQueryParameter, new String[]{":"}, false, 0, 6, null)) {
                        if (C41405k.m130413P(str, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, false, 2, null)) {
                            iM123969g = C41123b.m123969g(C41123b.m123974l(Integer.parseInt(StringsKt.m130322e1(str, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, null, 2, null)), 14), 1);
                        } else if (C41405k.m130413P(str, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, false, 2, null) && arrayList.size() < 6 && (i14 = Integer.parseInt(StringsKt.m130322e1(str, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, null, 2, null))) >= 0 && i14 < 18) {
                            arrayList.add(Integer.valueOf(i14));
                        }
                    }
                    packagesDeepLink.getMultiRoomAdults().put(Integer.valueOf(i15), Integer.valueOf(iM123969g));
                    if (!arrayList.isEmpty()) {
                        packagesDeepLink.getMultiRoomChildren().put(Integer.valueOf(i15), arrayList);
                    }
                }
            } catch (NumberFormatException unused) {
                packagesDeepLink.getMultiRoomAdults().clear();
                packagesDeepLink.getMultiRoomChildren().clear();
                packagesDeepLink.getMultiRoomAdults().put(1, 1);
                return;
            }
        }
    }

    private final DeepLink parseOtherDeepLinks(HttpUrl mutableUrl, HttpUrl url, boolean isFromSEODeepLink) {
        String routingDestination = getRoutingDestination(mutableUrl);
        return (new Regex(Constants.INBOX_ENDPOINT).m130253h(routingDestination) || new Regex(Constants.INBOX_ENDPOINT_LOCALE).m130253h(routingDestination)) ? handleInboxDeeplink() : (new Regex(Constants.ONE_INBOX_PREVIEW_ENDPOINT).m130253h(routingDestination) || new Regex(Constants.ONE_INBOX_PREVIEW_ENDPOINT_LOCALE).m130253h(routingDestination) || new Regex(Constants.ONE_INBOX_CONVERSATION_ENDPOINT).m130253h(routingDestination) || new Regex(Constants.ONE_INBOX_CONVERSATION_ENDPOINT_LOCALE).m130253h(routingDestination)) ? handleOneInboxDeeplink(mutableUrl) : new Regex(Constants.DEALS_CAMPAIGN_PATTERN).m130253h(routingDestination) ? new MerchandisingDeeplink(mutableUrl.getUrl(), mutableUrl.pathSegments().get(mutableUrl.pathSegments().size() - 1)) : parseOtherDeepLinks(routingDestination, mutableUrl, url, isFromSEODeepLink);
    }

    private final HotelDeepLink parsePdpUniversalDeepLink(HttpUrl data, String dateFormat) throws NumberFormatException {
        String lowerCase;
        HotelDeepLink commonHotelDeeplinkFields = parseCommonHotelDeeplinkFields(new HotelDeepLink(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, data, null, null, null, null, null, null, -1, Integer.MAX_VALUE, 63, null), data, dateFormat);
        if (data.queryParameter("expediaPropertyId") != null) {
            lowerCase = data.queryParameter("expediaPropertyId");
        } else if (StringsKt.m130301U(data.encodedPath(), "/pdp/lo/", false, 2, null)) {
            lowerCase = (String) CollectionsKt.m123304G0(data.pathSegments());
        } else {
            String strEncodedPath = data.encodedPath();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = strEncodedPath.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        commonHotelDeeplinkFields.setHotelId(lowerCase);
        commonHotelDeeplinkFields.setRfrr(data.queryParameter("rfrr"));
        commonHotelDeeplinkFields.setLatLong(data.queryParameter(ShoppingDeeplinkValues.PARAMS_COORDINATES));
        String strQueryParameter = data.queryParameter("destination");
        if (strQueryParameter == null) {
            strQueryParameter = data.queryParameter("location");
        }
        commonHotelDeeplinkFields.setLocation(strQueryParameter);
        commonHotelDeeplinkFields.setPrivacyTrackingState(data.queryParameter("privacyTrackingState"));
        return commonHotelDeeplinkFields;
    }

    private final DeepLink parseReviewSubmissionDeepLink(HttpUrl data) {
        return new ReviewSubmissionDeepLink(data.getUrl());
    }

    private final DeepLink parseSignInDeepLink(HttpUrl mutableUrl) {
        SignInDeepLink signInDeepLink = new SignInDeepLink();
        String strQueryParameter = mutableUrl.queryParameter("launchScreenOnBack");
        if (strQueryParameter != null) {
            signInDeepLink.setOpenLaunchScreenOnBack(Intrinsics.m123810e(strQueryParameter, "1"));
        } else {
            signInDeepLink.setOpenLaunchScreenOnBack(this.deepLinkIntentExtra.getOpenLaunchScreenOnBack());
        }
        String strQueryParameter2 = mutableUrl.queryParameter("pageLocation");
        if (strQueryParameter2 != null) {
            signInDeepLink.setPageLocation(strQueryParameter2);
        }
        String strQueryParameter3 = mutableUrl.queryParameter("redirectTo");
        if (strQueryParameter3 != null) {
            HttpUrl httpUrlResolve = mutableUrl.resolve(strQueryParameter3);
            signInDeepLink.setRedirectUrl(httpUrlResolve != null ? httpUrlResolve.getUrl() : null);
        }
        return signInDeepLink;
    }

    private final DeepLink parseSignUpDeepLink(HttpUrl mutableUrl) {
        CreateAccountDeepLink createAccountDeepLink = new CreateAccountDeepLink();
        String strQueryParameter = mutableUrl.queryParameter("pageLocation");
        if (strQueryParameter != null) {
            createAccountDeepLink.setPageLocation(strQueryParameter);
        }
        return createAccountDeepLink;
    }

    private final HttpUrl parseTuneLink(HttpUrl mutableUrl) {
        String strQueryParameter = mutableUrl.queryParameter("invoke_url");
        if (strQueryParameter != null) {
            return HttpUrl.INSTANCE.get(strQueryParameter);
        }
        return null;
    }

    private final DeepLink parseWalletDeeplink(HttpUrl mutableUrl, String routingDestination) {
        return this.buildConfigProvider.getIsDebug() ? new TravellerWalletDeeplink() : handleOtherDeeplinks(mutableUrl, routingDestination);
    }

    private final DeepLink parseWebDeepLink(HttpUrl mutableUrl, String routingDestination) {
        if (!new Regex(Constants.CONVERSATION_TRAVELER_INBOX).m130253h(routingDestination)) {
            return parseWebUniversalDeepLink(mutableUrl);
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.split$default(mutableUrl.getUrl(), new String[]{"?"}, false, 0, 6, null).get(0) + Constants.VRBEX_NATIVE_TRUE);
        if (httpUrl == null) {
            return parseWebUniversalDeepLink(mutableUrl);
        }
        ConversationDeeplink conversationDeeplink = new ConversationDeeplink(httpUrl);
        conversationDeeplink.setUrlValid(true);
        return conversationDeeplink;
    }

    private final DeepLink parseWebUniversalDeepLink(HttpUrl data) {
        return new WebDeepLink(data.getUrl(), null, 2, null);
    }

    private final DestinationDeepLink parseWishlistDestinationScreenDeepLink(HttpUrl httpUrl) {
        return new DestinationDeepLink(httpUrl.queryParameter("placeID"), "destination-page");
    }

    private final DestinationDeepLink parseWishlistSeeAllDestinationsDeeplink(HttpUrl httpUrl) {
        return new DestinationDeepLink("", (String) CollectionsKt.m123304G0(StringsKt.split$default(httpUrl.encodedPath(), new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null)));
    }

    private final DestinationDeepLink parseWishlistWizardDeeplink(HttpUrl httpUrl) {
        return new DestinationDeepLink("", (String) CollectionsKt.m123304G0(StringsKt.split$default(httpUrl.encodedPath(), new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null)));
    }

    private final void setDatesToPackagesDeepLink(String dates, PackageDeepLink packageDeepLink) {
        List listSplit$default;
        List listSplit$default2;
        if (dates != null) {
            try {
                if (StringsKt.m130339n0(dates)) {
                    return;
                }
                String str = null;
                List listSplit$default3 = (StringsKt.m130301U(dates, "|", false, 2, null) || StringsKt.m130301U(dates, ",", false, 2, null)) ? StringsKt.split$default(dates, new String[]{"|", ","}, false, 0, 6, null) : C41062e.m123518e(dates);
                String str2 = (String) CollectionsKt.m123365x0(listSplit$default3, 0);
                packageDeepLink.setStartDate(LocalDate.parse((str2 == null || (listSplit$default2 = StringsKt.split$default(str2, new String[]{":"}, false, 0, 6, null)) == null) ? null : (String) CollectionsKt.m123365x0(listSplit$default2, 1)));
                String str3 = (String) CollectionsKt.m123365x0(listSplit$default3, 1);
                if (str3 != null && (listSplit$default = StringsKt.split$default(str3, new String[]{":"}, false, 0, 6, null)) != null) {
                    str = (String) CollectionsKt.m123365x0(listSplit$default, 1);
                }
                packageDeepLink.setEndDate(LocalDate.parse(str));
            } catch (Exception e14) {
                Log.m41489e("Error while parsing dates to packages deeplink: " + e14);
            }
        }
    }

    private final void setDestinationsToPackagesDeepLink(String destination, PackageDeepLink packageDeepLink) {
        List listSplit$default;
        List listSplit$default2;
        if (destination != null) {
            try {
                if (StringsKt.m130339n0(destination)) {
                    return;
                }
                String str = null;
                List listSplit$default3 = (StringsKt.m130301U(destination, "|", false, 2, null) || StringsKt.m130301U(destination, ",", false, 2, null)) ? StringsKt.split$default(destination, new String[]{"|", ","}, false, 0, 6, null) : C41062e.m123518e(destination);
                String str2 = (String) CollectionsKt.m123365x0(listSplit$default3, 0);
                packageDeepLink.setOrigin((str2 == null || (listSplit$default2 = StringsKt.split$default(str2, new String[]{":"}, false, 0, 6, null)) == null) ? null : (String) CollectionsKt.m123365x0(listSplit$default2, 1));
                String str3 = (String) CollectionsKt.m123365x0(listSplit$default3, 1);
                if (str3 != null && (listSplit$default = StringsKt.split$default(str3, new String[]{":"}, false, 0, 6, null)) != null) {
                    str = (String) CollectionsKt.m123365x0(listSplit$default, 1);
                }
                packageDeepLink.setDestination(str);
            } catch (Exception e14) {
                Log.m41489e("Error while parsing destinations to packages deeplink: " + e14);
            }
        }
    }

    private final boolean shouldForceOpenInWebView(HttpUrl deepLink) {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url = deepLink.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        if (httpUrl.queryParameter("packagetype") != null) {
            return true;
        }
        if (C41405k.m130413P(httpUrl.encodedPath(), "/mobile/deeplink", false, 2, null) || isAffiliateTrafficForButtonMerchant(deepLink)) {
            return false;
        }
        if (isAffiliateTraffic(deepLink)) {
            return !shouldShowNativeForAffiliateTraffic();
        }
        String strQueryParameter = httpUrl.queryParameter("brandcid");
        if (strQueryParameter != null ? new Regex("^brand\\.[a-z]*\\.ola\\.").m130249b(strQueryParameter) : false) {
            return true;
        }
        if (Intrinsics.m123810e(httpUrl.queryParameter(Constants.AFFILIATE_MDPCID_PARAM), "jp.direct.costco")) {
            return false;
        }
        String strQueryParameter2 = httpUrl.queryParameter(Constants.AFFILIATE_MDPCID_PARAM);
        if (strQueryParameter2 != null ? new Regex("^[a-z]*\\.direct\\.").m130249b(strQueryParameter2) : false) {
            return true;
        }
        return new Regex(Constants.AFFILIATE_VIDEO_UPLOAD_REGEX).m130249b(httpUrl.getUrl());
    }

    private final boolean shouldOpenInBrowser(HttpUrl url) {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url2 = url.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        String strQueryParameter = httpUrl.queryParameter(Constants.AFFILIATE_MDPCID_PARAM);
        String strQueryParameter2 = url.queryParameter("affcid");
        return C41405k.m130413P(httpUrl.encodedPath(), "/nh_card", false, 2, null) || (strQueryParameter != null && StringsKt.m130301U(strQueryParameter, ".hotelscombined", false, 2, null)) || (Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), this.HCOM) && strQueryParameter2 != null && StringsKt.m130301U(strQueryParameter2, "NETWORK.LINKPRICE", false, 2, null));
    }

    private final boolean shouldShowNativeForAffiliateTraffic() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getAllowNativeAffiliatedTraffic());
    }

    private final boolean shouldSupportNativeFSRDeeplinkSupport(HttpUrl deepLink) {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url = deepLink.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        return StringsKt.m130297S(httpUrl.encodedPath(), "flights", true) && httpUrl.queryParameter("packagetype") != null;
    }

    private final boolean shouldSupportNativePDPDeeplinkSupport(HttpUrl deepLink) {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String url = deepLink.getUrl();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = url.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        HttpUrl httpUrl = companion.get(lowerCase);
        if (!StringsKt.m130297S(httpUrl.encodedPath(), Constants.PRODUCT_HOTEL, true) || httpUrl.queryParameter("packagetype") == null) {
            return StringsKt.m130297S(httpUrl.encodedPath(), "details", true) && httpUrl.queryParameter("packagetype") != null;
        }
        return true;
    }

    private final boolean shouldTransformDeeplink(HttpUrl data) {
        return uriHasDeeplinkParameter(data);
    }

    private final boolean shouldUseWebView(HttpUrl data) {
        return Intrinsics.m123810e(data.queryParameter(this.WEBVIEW_PARAMETER_KEY), InterfaceC20301b.a.f69438p);
    }

    private final HttpUrl transformDeeplinkUsingParameter(HttpUrl data) {
        String strUrlDecode;
        String strQueryParameter = data.queryParameter("deeplink");
        if (strQueryParameter != null && (strUrlDecode = StringExtensionsKt.urlDecode(strQueryParameter)) != null) {
            if (C41405k.m130413P(strUrlDecode, "http", false, 2, null)) {
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(strUrlDecode);
                if (httpUrl != null) {
                    return httpUrl;
                }
            } else {
                HttpUrl httpUrl2 = HttpUrl.INSTANCE.parse(data.scheme() + "://" + data.host() + "/mobile/deeplink/" + strUrlDecode);
                if (httpUrl2 != null) {
                    return httpUrl2;
                }
            }
        }
        return data;
    }

    private final DeepLink travelGuideSEO(HttpUrl mutableUrl) {
        return new TravelGuideSEOWebDeepLink(mutableUrl.getUrl());
    }

    private final boolean uriHasDeeplinkParameter(HttpUrl data) {
        return data.queryParameter("deeplink") != null;
    }

    @NotNull
    public final String getRoutingDestination(@NotNull HttpUrl data) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(data, "data");
        String strEncodedPath = data.encodedPath();
        if (StringsKt.m130301U(strEncodedPath, "mobile/deeplink", false, 2, null)) {
            String strSubstring = strEncodedPath.substring(StringsKt.m130335l0(strEncodedPath, "mobile/deeplink", 0, false, 6, null) + 15);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            lowerCase = strSubstring.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            Locale US2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US2, "US");
            lowerCase = strEncodedPath.toLowerCase(US2);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String strDoPartialMatchForDestination = doPartialMatchForDestination(lowerCase);
        if (StringsKt.m130311Z(strDoPartialMatchForDestination, '/', false, 2, null)) {
            strDoPartialMatchForDestination = StringsKt.m130358w1(strDoPartialMatchForDestination, '/');
        }
        Locale US3 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US3, "US");
        String lowerCase2 = strDoPartialMatchForDestination.toLowerCase(US3);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    public final boolean isMobileDeeplinkWithAffcid$ExpediaBookings_release(@NotNull HttpUrl mutableUrl) {
        Intrinsics.checkNotNullParameter(mutableUrl, "mutableUrl");
        List<String> listEncodedPathSegments = mutableUrl.encodedPathSegments();
        return listEncodedPathSegments.size() > 2 && Intrinsics.m123810e(listEncodedPathSegments.get(0), "mobile") && Intrinsics.m123810e(listEncodedPathSegments.get(1), "deeplink") && StringsKt.m130301U(mutableUrl.getUrl(), "affcid", false, 2, null);
    }

    @NotNull
    public final DeepLink parseAffiliateDeeplink(@NotNull HttpUrl mutableUrl) {
        Intrinsics.checkNotNullParameter(mutableUrl, "mutableUrl");
        String strQueryParameter = mutableUrl.queryParameter("affiliate_token");
        if (strQueryParameter == null) {
            strQueryParameter = "";
        }
        return new AffiliateDeepLink(strQueryParameter);
    }

    @NotNull
    public final DeepLink parseChatGptDeeplink(@NotNull HttpUrl mutableUrl) {
        Intrinsics.checkNotNullParameter(mutableUrl, "mutableUrl");
        String strQueryParameter = mutableUrl.queryParameter(Constants.INITIAL_PROMPT_FOR_CHAT);
        if (strQueryParameter == null) {
            strQueryParameter = "";
        }
        String strQueryParameter2 = mutableUrl.queryParameter("tripId");
        if (strQueryParameter2 == null) {
            strQueryParameter2 = "";
        }
        String strQueryParameter3 = mutableUrl.queryParameter(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG);
        if (strQueryParameter3 == null) {
            strQueryParameter3 = "";
        }
        return new ChatGPTDeepLink(strQueryParameter, strQueryParameter2, strQueryParameter3, null, Boolean.parseBoolean(mutableUrl.queryParameter(DeepLinkParserConstants.LAUNCH_VIA_VAC_ACTIVITY)), null, 8, null);
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkParser
    @NotNull
    public DeepLink parseDeepLink(@NotNull HttpUrl url, boolean isFromSEODeepLink) {
        HttpUrl tuneLink;
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.tuneLinkRegex.m130253h(url.host())) {
            tuneLink = parseTuneLink(url);
            if (tuneLink == null) {
                String url2 = url.getUrl();
                DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, url2, null, "parseTuneLink(deeplink) returned null", 2, null);
                return new HomeDeepLink(false, C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, url2), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, "parseTuneLink(deeplink) returned null")));
            }
        } else {
            tuneLink = url;
        }
        if (this.appGrowthParserHelper.isRafDeeplink(tuneLink)) {
            return DeepLinkParser.DefaultImpls.parseDeepLink$default(this.appGrowthParserHelper, tuneLink, false, 2, null);
        }
        if (shouldOpenInBrowser(tuneLink)) {
            return new ExternalDeepLink(tuneLink.getUrl());
        }
        if (shouldSupportNativePDPDeeplinkSupport(tuneLink)) {
            return parsePackageUniversalDeepLink(url, this.pointOfSaleDateFormatSource.getDateFormatForPOS(url.host()));
        }
        if (shouldSupportNativeFSRDeeplinkSupport(tuneLink)) {
            return parsePackageUniversalDeepLink(url, this.pointOfSaleDateFormatSource.getDateFormatForPOS(url.host()));
        }
        if (this.landingDeepLinkParserHelper.isLandingDeepLink(url)) {
            return parseLandingDeepLink(tuneLink);
        }
        if (url.pathSegments().contains("flight-add-ons")) {
            return this.tripsDeepLinkParser.parseDeepLink(url, isFromSEODeepLink);
        }
        if (this.communicationCenterDeepLinkParserHelper.isCommunicationCenterDeepLink(tuneLink)) {
            return this.communicationCenterDeepLinkParserHelper.parseFromHttpUrl(tuneLink);
        }
        if (shouldForceOpenInWebView(tuneLink)) {
            return parseWebUniversalDeepLink(tuneLink);
        }
        if (this.tripsDeepLinkParserHelper.isUpgradesUrl(tuneLink)) {
            return parseWebUniversalDeepLink(tuneLink);
        }
        if (this.tripsDeepLinkParserHelper.isUniversalTripsUrl(tuneLink)) {
            return this.tripsDeepLinkParser.parseDeepLink(url, isFromSEODeepLink);
        }
        if (this.homeDeepLinkParserHelper.isHomeUniversalUrl(tuneLink)) {
            return new HomeDeepLink(false, null, 3, null);
        }
        if (this.tripsDeepLinkParserHelper.isTripManagementUrl(tuneLink)) {
            return this.tripsDeepLinkParser.parseDeepLink(url, isFromSEODeepLink);
        }
        if (this.merchandisingCampaignDeepLinkParserHelper.isMerchandisingCampaignUrl(tuneLink)) {
            return new MerchandisingCampaignDeepLink(tuneLink.pathSegments().get(1));
        }
        if (isButtonDeepLink(tuneLink)) {
            return parseBttnDeepLink(getMutableUrl(tuneLink), tuneLink, isFromSEODeepLink);
        }
        if (isDestinationTravelGuideDeepLink(tuneLink)) {
            return parseDestinationTravelGuideDeepLink(tuneLink);
        }
        if (isDestinationCategoryTravelGuideDeepLink(tuneLink)) {
            return parseDestinationCategoryTravelGuideDeepLink(tuneLink);
        }
        if (isDiscoverDestinationsDeepLink(tuneLink)) {
            return parseDiscoverDestinationsDeepLink();
        }
        if (isWishlistDestinationDeepLink(tuneLink)) {
            return parseWishlistDestinationScreenDeepLink(tuneLink);
        }
        if (isWishlistWizardDeepLink(tuneLink)) {
            return parseWishlistWizardDeeplink(tuneLink);
        }
        if (isWishlistSeeAllDestinationsDeepLink(tuneLink)) {
            return parseWishlistSeeAllDestinationsDeeplink(tuneLink);
        }
        if (isTravelerChatDeepLink(tuneLink)) {
            return new TravelerChatDeeplink();
        }
        if (isComparePropertiesDeepLink(tuneLink)) {
            return new ComparePropertiesDeepLink(tuneLink.getUrl());
        }
        if (this.vrboDeepLinkParserHelper.isVrboPdpDeeplink(tuneLink)) {
            return parsePdpUniversalDeepLink(getMutableUrl(tuneLink), this.pointOfSaleDateFormatSource.getDateFormatForPOS(getMutableUrl(tuneLink).host()));
        }
        if (this.vrboDeepLinkParserHelper.isVrboSearchDeeplink(tuneLink)) {
            return parseHotelUniversalDeepLink(tuneLink, this.pointOfSaleDateFormatSource.getDateFormatForPOS(getMutableUrl(tuneLink).host()));
        }
        if (this.vrboDeepLinkParserHelper.isVrboDeeplink(tuneLink)) {
            return this.tripsDeepLinkParser.parseDeepLink(this.vrboDeepLinkParserHelper.convertVrboDeeplink(tuneLink), isFromSEODeepLink);
        }
        if (isLodgingHost(url.host())) {
            return isOnlyHost(url) ? new HotelEmptyDeeplink() : parseHotelUniversalDeepLink(url, this.pointOfSaleDateFormatSource.getDateFormatForPOS(getMutableUrl(tuneLink).host()));
        }
        return isHelpCenterDeepLink(tuneLink) ? new HelpCenterDeepLink(tuneLink) : parseOtherDeepLinks(getMutableUrl(tuneLink), tuneLink, isFromSEODeepLink);
    }

    @NotNull
    public final PackageSearchDeepLink parsePackageSearchUniversalDeepLink(@NotNull HttpUrl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new PackageSearchDeepLink(data.getUrl());
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01de  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.bookings.deeplink.DeepLink parsePackageUniversalDeepLink(@org.jetbrains.annotations.NotNull okhttp3.HttpUrl r17, @org.jetbrains.annotations.NotNull java.lang.String r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.deeplink.UniversalDeepLinkParser.parsePackageUniversalDeepLink(okhttp3.HttpUrl, java.lang.String):com.expedia.bookings.deeplink.DeepLink");
    }

    @NotNull
    public final DeepLink parseTripCollaborationDeeplink(@NotNull HttpUrl mutableUrl) {
        Intrinsics.checkNotNullParameter(mutableUrl, "mutableUrl");
        String strQueryParameter = mutableUrl.queryParameter(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG);
        String str = strQueryParameter == null ? "" : strQueryParameter;
        String strQueryParameter2 = mutableUrl.queryParameter("conversationMode");
        String str2 = strQueryParameter2 == null ? "" : strQueryParameter2;
        String strQueryParameter3 = mutableUrl.queryParameter("conversationType");
        String str3 = strQueryParameter3 == null ? "" : strQueryParameter3;
        String strQueryParameter4 = mutableUrl.queryParameter("participantId");
        String str4 = strQueryParameter4 == null ? "" : strQueryParameter4;
        String strQueryParameter5 = mutableUrl.queryParameter("tripId");
        return new TripCollaborationDeepLink(str2, str4, str, str3, strQueryParameter5 == null ? "" : strQueryParameter5);
    }

    private static /* synthetic */ void getCARS_ROUTING_DESTINATION$annotations() {
    }

    private static /* synthetic */ void getDEAL_DISCOVERY_DEEPLINK$annotations() {
    }

    private static /* synthetic */ void getFLIGHT_META_DEEPLINK$annotations() {
    }

    private static /* synthetic */ void getFLIGHT_ROUTING_DESTINATIONS$annotations() {
    }

    private static /* synthetic */ void getHELP_CENTER_ROUTING_DESTINATION$annotations() {
    }

    private static /* synthetic */ void getHOTEL_INFOSITE$annotations() {
    }

    private static /* synthetic */ void getHOTEL_ROUTING_DESTINATION$annotations() {
    }

    private static /* synthetic */ void getLX_ROUTING_DESTINATION$annotations() {
    }

    private static /* synthetic */ void getMERCHANDISING_DESTINATIONS$annotations() {
    }

    private final DeepLink parseOtherDeepLinks(String routingDestination, HttpUrl mutableUrl, HttpUrl url, boolean isFromSEODeepLink) {
        String dateFormatForPOS = this.pointOfSaleDateFormatSource.getDateFormatForPOS(mutableUrl.host());
        if (this.HOTEL_ROUTING_DESTINATION.contains(routingDestination)) {
            if (isHotelEdgeCasesShouldOpenInWebView(url)) {
                return parseWebUniversalDeepLink(url);
            }
            return parseHotelUniversalDeepLink(mutableUrl, dateFormatForPOS);
        }
        if (this.EDIT_PROFILE.contains(routingDestination)) {
            return new EditProfileDeepLink(url);
        }
        if (this.HOTEL_INFOSITE.contains(routingDestination)) {
            return infositeHandling(mutableUrl, dateFormatForPOS, isFromSEODeepLink);
        }
        if (this.FLIGHT_ROUTING_DESTINATIONS.contains(routingDestination)) {
            return parseFlightUniversalDeepLink(mutableUrl, dateFormatForPOS);
        }
        if (this.FLIGHT_META_DEEPLINK.contains(routingDestination)) {
            return this.flightsMetaDeepLinkParser.parseFlightMetaDeepLink(mutableUrl);
        }
        if (this.CARS_ROUTING_DESTINATION.contains(routingDestination)) {
            return parseCarUniversalDeepLink(mutableUrl, dateFormatForPOS);
        }
        if (Intrinsics.m123810e(routingDestination, "/rewards/targetoffer")) {
            return parseC2CDeepLink(mutableUrl);
        }
        if (Intrinsics.m123810e(routingDestination, "/activities")) {
            return emptySearchActivityLink();
        }
        if (Intrinsics.m123810e(routingDestination, "/things-to-do")) {
            return DeepLinkParser.DefaultImpls.parseDeepLink$default(this.activityDeepLinkParser, mutableUrl, false, 2, null);
        }
        if (!Intrinsics.m123810e(routingDestination, "/signin") && !Intrinsics.m123810e(routingDestination, "/login")) {
            if (!Intrinsics.m123810e(routingDestination, "/signup") && !Intrinsics.m123810e(routingDestination, "/user/createaccount")) {
                if (Intrinsics.m123810e(routingDestination, "/review-submission")) {
                    return parseReviewSubmissionDeepLink(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, "packageSearch")) {
                    return parsePackageUniversalDeepLink(mutableUrl, dateFormatForPOS);
                }
                if (Intrinsics.m123810e(routingDestination, "/package-search")) {
                    return parsePackageSearchUniversalDeepLink(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, "/user/finditin")) {
                    return new AddGuestItinDeepLink(mutableUrl.getUrl());
                }
                if (Intrinsics.m123810e(routingDestination, "/user/account")) {
                    return new AccountDeepLink();
                }
                if (Intrinsics.m123810e(routingDestination, "/ground-transfers/search")) {
                    return new GroundTransfersDeepLink(mutableUrl.getUrl());
                }
                if (Intrinsics.m123810e(routingDestination, "/flight-seo-search")) {
                    return flightSEOSearchHandling(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, "/flight-information")) {
                    return flightInformationPageHandling(mutableUrl, true);
                }
                if (Intrinsics.m123810e(routingDestination, "/aiagent")) {
                    return parseChatGptDeeplink(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, "/mpc")) {
                    return parseTripCollaborationDeeplink(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, "/travel-guide-seo")) {
                    return travelGuideSEO(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, "/referafriend")) {
                    return new InviteFriendDeepLink();
                }
                if (Intrinsics.m123810e(routingDestination, "/hotels")) {
                    return new HotelEmptyDeeplink();
                }
                if (Intrinsics.m123810e(routingDestination, "/hotel-cancel-details")) {
                    return parseWebUniversalDeepLink(mutableUrl);
                }
                if (Intrinsics.m123810e(routingDestination, OneKeyLoyaltyBannerActionHandlerImpl.REWARDS)) {
                    return new RewardsDeeplink();
                }
                if (Intrinsics.m123810e(routingDestination, "/checkout")) {
                    return new WebCheckoutDeepLink(mutableUrl.getUrl());
                }
                if (Intrinsics.m123810e(routingDestination, "/sweepstakes")) {
                    return new SweepstakesDeeplink();
                }
                if (Intrinsics.m123810e(routingDestination, OKCCConstants.OKCC_APPLICATION_FORM_PATH)) {
                    return new OneKeyCreditCardApplicationDeeplink(mutableUrl.getUrl());
                }
                if (Intrinsics.m123810e(routingDestination, "/one-key-cards")) {
                    return new OneKeyCreditCardPillarPageDeeplink(mutableUrl.getUrl());
                }
                if (this.DEAL_DISCOVERY_DEEPLINK.contains(routingDestination)) {
                    return new DealDiscoveryDeeplink(mutableUrl.getUrl());
                }
                if (Intrinsics.m123810e(routingDestination, "/account/wallet")) {
                    return parseWalletDeeplink(mutableUrl, routingDestination);
                }
                if (this.HELP_CENTER_ROUTING_DESTINATION.contains(routingDestination)) {
                    return new HelpCenterDeepLink(null, 1, null);
                }
                if (this.MERCHANDISING_DESTINATIONS.contains(routingDestination)) {
                    return new MerchandisingDeeplink(mutableUrl.getUrl(), null, 2, null);
                }
                if (!Intrinsics.m123810e(routingDestination, "/v2/insurance/universal-post-purchase") && !Intrinsics.m123810e(routingDestination, "/insurance/universal-post-purchase")) {
                    if (Intrinsics.m123810e(routingDestination, "/flight-delay-benefit")) {
                        return parseFDBDeepLink(mutableUrl);
                    }
                    if (this.vrboPdpRegex.m130253h(routingDestination)) {
                        return parsePdpUniversalDeepLink(mutableUrl, dateFormatForPOS);
                    }
                    if (this.vrboSearchRegex.m130253h(routingDestination)) {
                        return parseHotelUniversalDeepLink(mutableUrl, dateFormatForPOS);
                    }
                    return handleOtherDeeplinks(mutableUrl, routingDestination);
                }
                return new InsurtechPostPurchaseDeeplink(mutableUrl.getUrl());
            }
            return parseSignUpDeepLink(mutableUrl);
        }
        return parseSignInDeepLink(mutableUrl);
    }
}
