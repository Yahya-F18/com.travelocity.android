package com.expedia.hotels.searchresults;

import a03.C0074a;
import a03.InterfaceC0087n;
import ae2.C0709j1;
import ae2.C0739w0;
import ae2.InterfaceC0701h;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3347v0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import br2.InterfaceC6925j;
import cd2.AbstractC7918j1;
import cd2.C7960t0;
import cd2.C7963u;
import cd2.CardLinkData;
import cd2.InterfaceC7947q;
import cd2.Resource;
import cd2.SponsoredAnalytics;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelFlexibleSearchData;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.bookings.data.hotels.RoomParamsData;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.sdui.TripsModalActivity;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.constants.HotelBatchingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.search.sortAndFilter.HotelFilterActivity;
import com.expedia.hotels.searchresults.BaseHotelResultsPresenter;
import com.expedia.hotels.searchresults.HotelResultsPresenter;
import com.expedia.hotels.searchresults.helpers.EGMapBoundsMapper;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationState;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt;
import com.expedia.hotels.searchresults.map.LodgingSRPMarkerFactory;
import com.expedia.hotels.searchresults.packages.PackagesHotelResultsConfig;
import com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt;
import com.expedia.hotels.searchresults.splitview.SheetState;
import com.expedia.hotels.searchresults.splitview.SheetValue;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.hotels.utils.ReservationDateRangeParser;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.hotels.widget.HotelResultsInfoWebView;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18523h;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import du3.C23268a;
import hq2.C32735n;
import hq2.InterfaceC32732k;
import hq2.InterfaceC32736o;
import hz2.C33416e;
import iq2.EnumC35392w;
import ir1.EnumC35430a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jo.DiscoveryClientSideAnalytics;
import k23.C38631d;
import kb2.TripsViewData;
import ke.HttpURI;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53480p1;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.BooleanValueInput;
import md0.ContextInput;
import md0.DateValueInput;
import md0.DestinationInput;
import md0.NumberValueInput;
import md0.PaginationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import md0.mw2;
import md0.uq4;
import md0.zy4;
import nd3.AbstractC54951c;
import nd3.EGDSToolBarActionElement;
import nw3.C56364y;
import okhttp3.HttpUrl;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p052c3.C7442c;
import p254fz.PropertySearchResultCountQuery;
import p308i3.C33545c;
import p325iv.PropertySearchQuery;
import p325iv.PropertySearchUniversalFiltersQuery;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p43.StepIndicatorData;
import p497oy.LodgingCard;
import p497oy.LodgingGalleryCarousel;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import p723x0.C81225c;
import p813zj.ShoppingSortAndFilterFooter;
import rz2.C66892f0;
import rz2.C66903q;
import s30.TripsChangeSaveItemState;
import s72.UISPrimePageIdentity;
import sw3.AbstractC70099b;
import td2.BannerState;
import td2.C72193c;
import td2.LodgingPropertiesInputState;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uw2.TripLiteEntryPointLodgingFlexibleDatesContext;
import uw2.TripLiteEntryPointLodgingSearchContext;
import uw3.AbstractC76757e;
import vj0.InterfaceC77835d;
import vr2.SponsoredContentAdData;
import vz2.AbstractC78634e;
import wd2.C79306v2;
import ws3.C80845m;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xs3.InterfaceC83962c;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000õ\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0003j\u009c\u0003\b\u0007\u0018\u0000 ¥\u00032\u00020\u0001:\u0002¥\u0003B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00192\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u00020\b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b/\u00100Jl\u0010=\u001a\u00020\b2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u00103\u001a\u00020\u000b2%\b\u0002\u00108\u001a\u001f\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\b\b\u0002\u00109\u001a\u00020\u000b2\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b;\u0010<JM\u0010G\u001a\u00020\b2\u0006\u0010?\u001a\u00020>2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020D0C2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020D0CH\u0003¢\u0006\u0004\bG\u0010HJ\u0015\u0010K\u001a\u00020J*\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJM\u0010M\u001a\u00020\b2\u0006\u0010?\u001a\u00020>2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020D0C2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020D0CH\u0003¢\u0006\u0004\bM\u0010HJ\u0017\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020IH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010\nJ\u000f\u0010U\u001a\u00020\bH\u0002¢\u0006\u0004\bU\u0010\nJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010N\u001a\u00020IH\u0002¢\u0006\u0004\bV\u0010PJ\u000f\u0010W\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010\nJ\u000f\u0010X\u001a\u00020\bH\u0002¢\u0006\u0004\bX\u0010\nJ\u0017\u0010[\u001a\u00020\b2\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020\b2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010fJ\u0019\u0010h\u001a\u00020\b2\b\b\u0002\u0010g\u001a\u00020\u000bH\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u000bH\u0002¢\u0006\u0004\bm\u0010nJ\r\u0010o\u001a\u00020\b¢\u0006\u0004\bo\u0010\nJ\u0017\u0010r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\bp\u0010qJ\u0015\u0010u\u001a\u00020\b2\u0006\u0010t\u001a\u00020s¢\u0006\u0004\bu\u0010vJ\u000f\u0010x\u001a\u00020\bH\u0001¢\u0006\u0004\bw\u0010\u0017J\u000f\u0010z\u001a\u00020\bH\u0001¢\u0006\u0004\by\u0010\u0017J\u000f\u0010|\u001a\u00020\bH\u0001¢\u0006\u0004\b{\u0010\u0017J\u0019\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010~\u001a\u00020}H\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0083\u0001\u001a\u00020\bH\u0000¢\u0006\u0005\b\u0082\u0001\u0010\nJ\u0011\u0010\u0085\u0001\u001a\u00020\bH\u0000¢\u0006\u0005\b\u0084\u0001\u0010\nJ/\u0010\u0089\u0001\u001a\u00020\b2\u0007\u0010$\u001a\u00030\u0086\u00012\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\rH\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J;\u0010\u008d\u0001\u001a\u00020\b2\u0007\u0010Z\u001a\u00030\u008a\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u0093\u0001\u001a\u00020\b2\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J;\u0010\u0099\u0001\u001a\u00020\b2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00012\u0011\b\u0002\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001eH\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001e\u0010\u009e\u0001\u001a\u00020\b2\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001H\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J$\u0010£\u0001\u001a\u00020\b2\u0010\u0010 \u0001\u001a\u000b\u0012\u0005\u0012\u00030\u009f\u0001\u0018\u00010\u001eH\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J$\u0010§\u0001\u001a\u00020\b2\u0010\u0010¥\u0001\u001a\u000b\u0012\u0005\u0012\u00030¤\u0001\u0018\u00010\u001eH\u0001¢\u0006\u0006\b¦\u0001\u0010¢\u0001J$\u0010«\u0001\u001a\u00020\b2\u0010\u0010©\u0001\u001a\u000b\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010\u001eH\u0001¢\u0006\u0006\bª\u0001\u0010¢\u0001J~\u0010¸\u0001\u001a\u00020\b2\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u00192\f\b\u0002\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\u000b\b\u0002\u0010¯\u0001\u001a\u0004\u0018\u00010\u00192\u000b\b\u0002\u0010°\u0001\u001a\u0004\u0018\u00010\u00192\u0012\b\u0002\u0010²\u0001\u001a\u000b\u0012\u0005\u0012\u00030±\u0001\u0018\u00010\u001e2\t\b\u0002\u0010³\u0001\u001a\u00020\u000b2\u000b\b\u0002\u0010´\u0001\u001a\u0004\u0018\u00010\u00192\u000b\b\u0002\u0010µ\u0001\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0006\b¶\u0001\u0010·\u0001J,\u0010»\u0001\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0007\u0010¹\u0001\u001a\u00020\u00192\u0007\u0010º\u0001\u001a\u00020\u0019H\u0007¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u001b\u0010¾\u0001\u001a\u00020\u00192\u0007\u0010½\u0001\u001a\u00020\u0019H\u0007¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0017\u0010À\u0001\u001a\u00020\b2\u0006\u0010,\u001a\u00020+¢\u0006\u0005\bÀ\u0001\u0010.Jr\u0010Ç\u0001\u001a\u00020\b2\b\u0010Â\u0001\u001a\u00030Á\u00012\"\u0010$\u001a\u001e\u0012\u0014\u0012\u00120\u008a\u0001¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\b0\r2%\b\u0002\u0010Ã\u0001\u001a\u001e\u0012\u0014\u0012\u00120\u0086\u0001¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\b0\r2\t\b\u0002\u0010Ä\u0001\u001a\u00020\u000bH\u0001¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001c\u0010Ë\u0001\u001a\u00020\b2\b\u0010È\u0001\u001a\u00030\u008a\u0001H\u0000¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0011\u0010Í\u0001\u001a\u00020\bH\u0001¢\u0006\u0005\bÌ\u0001\u0010\u0017J\u0012\u0010Ð\u0001\u001a\u00020>H\u0000¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0011\u0010Ñ\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÑ\u0001\u0010\nJ\u0082\u0002\u0010\u0080\u0002\u001a\u00020\b2\b\u0010Ó\u0001\u001a\u00030Ò\u00012\b\u0010Õ\u0001\u001a\u00030Ô\u00012\b\u0010×\u0001\u001a\u00030Ö\u00012\b\u0010Ù\u0001\u001a\u00030Ø\u00012\b\u0010Û\u0001\u001a\u00030Ú\u00012\b\u0010Ý\u0001\u001a\u00030Ü\u00012\b\u0010ß\u0001\u001a\u00030Þ\u00012\b\u0010á\u0001\u001a\u00030à\u00012\b\u0010ã\u0001\u001a\u00030â\u00012\b\u0010å\u0001\u001a\u00030ä\u00012\b\u0010ç\u0001\u001a\u00030æ\u00012\b\u0010é\u0001\u001a\u00030è\u00012\b\u0010ë\u0001\u001a\u00030ê\u00012\b\u0010í\u0001\u001a\u00030ì\u00012\b\u0010ï\u0001\u001a\u00030î\u00012\b\u0010ñ\u0001\u001a\u00030ð\u00012\b\u0010ó\u0001\u001a\u00030ò\u00012\b\u0010õ\u0001\u001a\u00030ô\u00012\b\u0010÷\u0001\u001a\u00030ö\u00012\b\u0010ù\u0001\u001a\u00030ø\u00012\b\u0010û\u0001\u001a\u00030ú\u00012\t\u0010ü\u0001\u001a\u0004\u0018\u00010I2\b\u0010þ\u0001\u001a\u00030ý\u00012\u0007\u0010ÿ\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u0011\u0010\u0082\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0082\u0002\u0010\nJ\u0017\u0010\u0083\u0002\u001a\u00020\b2\u0006\u0010N\u001a\u00020I¢\u0006\u0005\b\u0083\u0002\u0010PJ\u0011\u0010\u0084\u0002\u001a\u00020\bH\u0014¢\u0006\u0005\b\u0084\u0002\u0010\nJ\u0011\u0010\u0085\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0085\u0002\u0010\nJ\u0011\u0010\u0086\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0086\u0002\u0010\nJ\u0011\u0010\u0087\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0087\u0002\u0010\nJ\u0011\u0010\u0088\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0088\u0002\u0010\nJ\u0011\u0010\u0089\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0089\u0002\u0010\nJ\u0011\u0010\u008a\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008a\u0002\u0010\nJ\u0013\u0010\u008c\u0002\u001a\u00030\u008b\u0002H\u0016¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J(\u0010\u0094\u0002\u001a\u00020\b2\b\u0010\u008f\u0002\u001a\u00030\u008e\u00022\n\u0010\u0091\u0002\u001a\u0005\u0018\u00010\u0090\u0002H\u0001¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002J\u000f\u0010\u0095\u0002\u001a\u00020\b¢\u0006\u0005\b\u0095\u0002\u0010\nJ\u0011\u0010\u0097\u0002\u001a\u00020\bH\u0000¢\u0006\u0005\b\u0096\u0002\u0010\nJ¡\u0001\u0010¤\u0002\u001a\u00030¡\u00022\b\u0010\u0099\u0002\u001a\u00030\u0098\u00022\u0007\u0010\u009a\u0002\u001a\u00020\u000b2*\u0010\u009d\u0002\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u00190\u009b\u0002¢\u0006\r\b5\u0012\t\b6\u0012\u0005\b\b(\u009c\u0002\u0012\u0004\u0012\u00020d0\r2&\u0010 \u0002\u001a!\u0012\u0015\u0012\u00130\u009e\u0002¢\u0006\r\b5\u0012\t\b6\u0012\u0005\b\b(\u009f\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00190\r2%\b\u0002\u00108\u001a\u001f\u0012\u0013\u0012\u001104¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\b\u0018\u00010\rH\u0001¢\u0006\u0006\b¢\u0002\u0010£\u0002J'\u0010ª\u0002\u001a\u0017\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00190¦\u0002\u0012\u0005\u0012\u00030§\u00020¥\u0002H\u0001¢\u0006\u0006\b¨\u0002\u0010©\u0002J$\u0010®\u0002\u001a\r \u00ad\u0002*\u0005\u0018\u00010¬\u00020¬\u00022\u0007\u0010«\u0002\u001a\u00020\u0019¢\u0006\u0006\b®\u0002\u0010¯\u0002J\u0011\u0010°\u0002\u001a\u00020\u000bH\u0007¢\u0006\u0005\b°\u0002\u0010nJ\u0011\u0010±\u0002\u001a\u00020\u000bH\u0007¢\u0006\u0005\b±\u0002\u0010nR!\u0010·\u0002\u001a\u00030²\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0002\u0010´\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R\u001f\u0010t\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0002\u0010´\u0002\u001a\u0006\b¹\u0002\u0010º\u0002R!\u0010¿\u0002\u001a\u00030»\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¼\u0002\u0010´\u0002\u001a\u0006\b½\u0002\u0010¾\u0002R'\u0010Ã\u0002\u001a\u00020s8@X\u0081\u0084\u0002¢\u0006\u0017\n\u0006\bÀ\u0002\u0010´\u0002\u0012\u0005\bÂ\u0002\u0010\n\u001a\u0006\bÁ\u0002\u0010º\u0002R\u0019\u0010Ä\u0002\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001a\u0010Ó\u0001\u001a\u00030Ò\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Æ\u0002R\u001a\u0010Õ\u0001\u001a\u00030Ô\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010Ç\u0002R*\u0010×\u0001\u001a\u00030Ö\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b×\u0001\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010Ì\u0002R\u001a\u0010Ù\u0001\u001a\u00030Ø\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÙ\u0001\u0010Í\u0002R\u001a\u0010Û\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÛ\u0001\u0010Î\u0002R\u001a\u0010Ý\u0001\u001a\u00030Ü\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÝ\u0001\u0010Ï\u0002R\u001a\u0010ß\u0001\u001a\u00030Þ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bß\u0001\u0010Ð\u0002R\u001a\u0010á\u0001\u001a\u00030à\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bá\u0001\u0010Ñ\u0002R\u001a\u0010ã\u0001\u001a\u00030â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bã\u0001\u0010Ò\u0002R\u001a\u0010å\u0001\u001a\u00030ä\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bå\u0001\u0010Ó\u0002R\u001a\u0010ç\u0001\u001a\u00030æ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bç\u0001\u0010Ô\u0002R\u001a\u0010é\u0001\u001a\u00030è\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bé\u0001\u0010Õ\u0002R\u001a\u0010ë\u0001\u001a\u00030ê\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bë\u0001\u0010Ö\u0002R\u001a\u0010í\u0001\u001a\u00030ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bí\u0001\u0010×\u0002R\u001a\u0010ï\u0001\u001a\u00030î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bï\u0001\u0010Ø\u0002R\u001a\u0010ñ\u0001\u001a\u00030ð\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bñ\u0001\u0010Ù\u0002R\u001a\u0010ó\u0001\u001a\u00030ò\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bó\u0001\u0010Ú\u0002R\u001a\u0010õ\u0001\u001a\u00030ô\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bõ\u0001\u0010Û\u0002R\u001a\u0010÷\u0001\u001a\u00030ö\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b÷\u0001\u0010Ü\u0002R\u001a\u0010ù\u0001\u001a\u00030ø\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bù\u0001\u0010Ý\u0002R*\u0010ß\u0002\u001a\u00030Þ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0002\u0010à\u0002\u001a\u0006\bá\u0002\u0010â\u0002\"\u0006\bã\u0002\u0010ä\u0002R!\u0010ê\u0002\u001a\u00030å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bæ\u0002\u0010ç\u0002\u001a\u0006\bè\u0002\u0010é\u0002R,\u0010ì\u0002\u001a\u0005\u0018\u00010ë\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0002\u0010í\u0002\u001a\u0006\bî\u0002\u0010ï\u0002\"\u0006\bð\u0002\u0010ñ\u0002R*\u0010ó\u0002\u001a\u00030ò\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bó\u0002\u0010ô\u0002\u001a\u0006\bõ\u0002\u0010ö\u0002\"\u0006\b÷\u0002\u0010ø\u0002R*\u0010ú\u0002\u001a\u00030ù\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bú\u0002\u0010û\u0002\u001a\u0006\bü\u0002\u0010ý\u0002\"\u0006\bþ\u0002\u0010ÿ\u0002R1\u0010\u0082\u0003\u001a\n\u0012\u0005\u0012\u00030\u0081\u00030\u0080\u00038\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0082\u0003\u0010\u0083\u0003\u001a\u0006\b\u0084\u0003\u0010\u0085\u0003\"\u0006\b\u0086\u0003\u0010\u0087\u0003R.\u0010\u0088\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0088\u0003\u0010\u0089\u0003\u001a\u0006\b\u008a\u0003\u0010\u008b\u0003\"\u0005\b\u008c\u0003\u0010\u001cR'\u0010\u008d\u0003\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008d\u0003\u0010Å\u0002\u001a\u0005\b\u008d\u0003\u0010n\"\u0005\b\u008e\u0003\u0010iR9\u0010\u0090\u0003\u001a\u000b\u0012\u0005\u0012\u00030\u008f\u0003\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0090\u0003\u0010\u0091\u0003\u0012\u0005\b\u0095\u0003\u0010\n\u001a\u0006\b\u0092\u0003\u0010\u0093\u0003\"\u0006\b\u0094\u0003\u0010¢\u0001R\u001a\u0010û\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bû\u0001\u0010\u0096\u0003R\u001f\u0010\u0098\u0003\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0097\u0003\u0010ç\u0002\u001a\u0005\b\u0098\u0003\u0010nR'\u0010\u0099\u0003\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0099\u0003\u0010Å\u0002\u001a\u0005\b\u009a\u0003\u0010n\"\u0005\b\u009b\u0003\u0010iR\u001f\u0010\u009d\u0003\u001a\u00030\u009c\u00038\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u009d\u0003\u0010\u009e\u0003\u0012\u0005\b\u009f\u0003\u0010\nR\u0016\u0010 \u0003\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b \u0003\u0010nR\u0016\u0010¡\u0003\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¡\u0003\u0010nR\u0016\u0010£\u0003\u001a\u00020\u000b8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¢\u0003\u0010nR\u0013\u0010¤\u0003\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b¤\u0003\u0010n¨\u0006²\u0003²\u0006\u000f\u0010¦\u0003\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010§\u0003\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010¨\u0003\u001a\u00020d8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00102\u001a\u0004\u0018\u0001018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010©\u0003\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010ª\u0003\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010«\u0003\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010\u00ad\u0003\u001a\u0005\u0018\u00010¬\u00038\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010¯\u0003\u001a\u00030®\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010°\u0003\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\r\u0010±\u0003\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020>8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelResultsPresenter;", "Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "initViews", "()V", "", "isAlreadyAttached", "Lkotlin/Function1;", "", "onCompareBottomSheetToggle", "ListContent", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroid/view/View;", "view", "setFocusedSearchToolbarPadding", "(Landroid/view/View;)V", "SetUpFiltersViewModel", "(Landroidx/compose/runtime/a;I)V", "", "", "shortlist", "refreshCacheList", "(Ljava/util/Set;)V", "actionName", "", "Loy/c1$a0;", "keyValueParams", "onInvokeFunction", "(Ljava/lang/String;Ljava/util/List;)V", "Lcd2/j1$r;", "interaction", "handlePropertyLinkClickInteraction", "(Lcd2/j1$r;)V", "", "throwable", "onSearchExceptionError", "(Ljava/lang/Throwable;)V", "Lvr2/a;", "adData", "onSponsoredAdClick", "(Lvr2/a;)V", "SharedUILodgingList", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "bottomPadding", "updateCameraOnPaddingUpdate", "Lcom/expedia/android/maps/api/CameraMoveReason;", "Lkotlin/ParameterName;", "name", "reason", "cameraMoveEnded", "mergeDescendants", "onMapCardToggle", "SharedUIMapView-602bfCM", "(Ll2/h;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "SharedUIMapView", "Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationState;", "tripsIconAnimationState", "Ln0/i1;", "Ll2/n;", "tripsIconOffset", "Lv/a;", "Lv/m;", "tripsIconRotationAnimatable", "tripsIconScaleAnimatable", "TripButton", "(Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationState;Ln0/i1;Lv/a;Lv/a;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Luw2/e;", "toTripLiteEntryPointLodgingSearchContext", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Luw2/e;", "StaticTripButton", Navigation.CAR_SEARCH_PARAMS, "fetchFilters", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "initSubscriptions", "showNoInternetDialog", "moveMapWithNewParams", "handleSearchInProgress", "showLodgingSearchFormDateSelector", "Lcd2/j1$x;", "propertyListInteraction", "fetchNextPage", "(Lcd2/j1$x;)V", "Lvz2/e;", "getSearchBatching", "()Lvz2/e;", "Liv/b$e0;", "searchResult", "updateFlagForUITest", "(Liv/b$e0;)V", "", "getTripsIcon", "()I", "show", "showStepIndicatorAndFilterPill", "(Z)V", "com/expedia/hotels/searchresults/HotelResultsPresenter$getLodgingListingConfig$1", "getLodgingListingConfig", "()Lcom/expedia/hotels/searchresults/HotelResultsPresenter$getLodgingListingConfig$1;", "isFacetCountEnabled", "()Z", "initializeProgressBarAnimation", "SplitViewContent$hotels_release", "(ZLandroidx/compose/runtime/a;I)V", "SplitViewContent", "Landroidx/compose/ui/platform/ComposeView;", "playbackComponent", "generateSharedUIPlaybackComponent", "(Landroidx/compose/ui/platform/ComposeView;)V", "PlaybackComponentContent$hotels_release", "PlaybackComponentContent", "LodgingStayOptionsSegmentedControlsComponent$hotels_release", "LodgingStayOptionsSegmentedControlsComponent", "LodgingPlaybackComponent$hotels_release", "LodgingPlaybackComponent", "Lhq2/k;", "action", "onPlaybackAction$hotels_release", "(Lhq2/k;)V", "onPlaybackAction", "onBackButtonClicked$hotels_release", "onBackButtonClicked", "onTripsButtonClicked$hotels_release", "onTripsButtonClicked", "Lae2/h;", "handleMapInteraction$hotels_release", "(Lae2/h;Lkotlin/jvm/functions/Function1;)V", "handleMapInteraction", "Lcd2/j1;", "Lxv3/o0;", "scope", "handleSRPListInteraction", "(Lcd2/j1;Lxv3/o0;Lkotlin/jvm/functions/Function1;)V", "Ljo/c3;", "discoveryClientSideAnalytics", "onTravelAdsCarouselRenderAndCardShow$hotels_release", "(Ljo/c3;)V", "onTravelAdsCarouselRenderAndCardShow", "Lke/x1;", "httpURI", "clickBeacons", "onAlternateDestinationCardClick$hotels_release", "(Ljo/c3;Lke/x1;Ljava/util/List;)V", "onAlternateDestinationCardClick", "Landroid/net/Uri;", "uri", "onRegionSearchDestinationClick$hotels_release", "(Landroid/net/Uri;)V", "onRegionSearchDestinationClick", "Loy/v7$a;", "attemptEventList", "logHeroImageAttemptEvent$hotels_release", "(Ljava/util/List;)V", "logHeroImageAttemptEvent", "Loy/v7$b;", "successEventList", "logHeroImageSuccessEvent$hotels_release", "logHeroImageSuccessEvent", "Loy/c1$b;", "lodgingCardSuccessEventList", "logPDPClickThroughSuccessEvent$hotels_release", "logPDPClickThroughSuccessEvent", "hotelId", "Lcd2/e3;", "sponsoredAnalytics", "regionName", "propertyName", "Lke/c2;", Constants.HOTEL_IMAGE_LIST, "isMESOAd", "badgeText", "cardLinkUrl", "routeToSelectedProperty$hotels_release", "(Ljava/lang/String;Lcd2/e3;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "routeToSelectedProperty", "title", "url", "handleAdClickNavigation", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "deepLink", "filterSponsoredContentPackageDeepLink", "(Ljava/lang/String;)Ljava/lang/String;", "fireRenderBeacon", "Lae2/j1;", "mapListViewModel", "mapInteraction", "isFromMap", "SharedUIPropertyQuickFilterBar$hotels_release", "(Lae2/j1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "SharedUIPropertyQuickFilterBar", "propertyCardInteraction", "handleSRPMapCardInteraction$hotels_release", "(Lcd2/j1;)V", "handleSRPMapCardInteraction", "SharedUILodgingToolbar$hotels_release", "SharedUILodgingToolbar", "getCompletedTripsAnimationState$hotels_release", "()Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationState;", "getCompletedTripsAnimationState", "onDestroy", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "viewModel", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "hotelExposureInputs", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "recentActivitiesAnalyticsHandler", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/hotels/utils/HotelEventsUtil;", "hotelEventUtil", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lcom/expedia/hotels/searchresults/packages/PackagesHotelResultsConfig;", "packagesHotelResultsConfig", "appOpenedFromDeepLink", "setUp", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;Lcom/expedia/hotels/searchresults/HotelResultsViewModel;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/hotels/utils/HotelExposureInputs;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormLogHelper;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/hotels/utils/HotelEventsUtil;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/hotels/searchresults/packages/PackagesHotelResultsConfig;Z)V", "setUpInfoWebViewModel", "refreshSearch", "onFinishInflate", "inflate", "trackMapLoad", "trackMapLoadFromPill", "trackMapLoadFromSwipe", "trackMapLoadFromWidget", "trackMapToList", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Lcom/expedia/android/maps/api/EGLatLng;", "mapCenter", "Lcom/expedia/android/maps/api/Bounds;", "bounds", "doAreaSearch$hotels_release", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", "doAreaSearch", "showChangeDatesDialog", "startHotelFilterActivity$hotels_release", "startHotelFilterActivity", "Landroid/content/res/Resources;", "resources", "isMapCardLoadingStateEnabled", "", "hotelsId", "hotelsIdInLodgingListCounter", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "mapFeatureContentDescriptor", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "createEGMapConfiguration$hotels_release", "(Landroid/content/res/Resources;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "createEGMapConfiguration", "", "", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "getEGMapClusteringConfiguration$hotels_release", "()Ljava/util/Map;", "getEGMapClusteringConfiguration", "urlString", "Ljava/util/regex/Matcher;", "kotlin.jvm.PlatformType", "createHobHotelMatcherByLink", "(Ljava/lang/String;)Ljava/util/regex/Matcher;", "isValidNewPackageLoaderState", "isInterstitialAdLoaderState", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "tripProgressView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTripProgressView$hotels_release", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "tripProgressView", "playbackComponent$delegate", "getPlaybackComponent", "()Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/android/design/component/UDSLoader;", "progressIndicator$delegate", "getProgressIndicator", "()Lcom/expedia/android/design/component/UDSLoader;", "progressIndicator", "srpSplitView$delegate", "getSrpSplitView$hotels_release", "getSrpSplitView$hotels_release$annotations", "srpSplitView", "swpEnabled", "Z", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "getViewModel", "()Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "setViewModel", "(Lcom/expedia/hotels/searchresults/HotelResultsViewModel;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormLogHelper;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lk23/d;", "progressBarAnimator", "Lk23/d;", "getProgressBarAnimator", "()Lk23/d;", "setProgressBarAnimator", "(Lk23/d;)V", "Lvj0/d;", "sharedUiSignalProvider$delegate", "Lkotlin/Lazy;", "getSharedUiSignalProvider", "()Lvj0/d;", "sharedUiSignalProvider", "Landroidx/appcompat/app/c;", "retryDialog", "Landroidx/appcompat/app/c;", "getRetryDialog", "()Landroidx/appcompat/app/c;", "setRetryDialog", "(Landroidx/appcompat/app/c;)V", "Liv/c;", "filtersQuery", "Liv/c;", "getFiltersQuery", "()Liv/c;", "setFiltersQuery", "(Liv/c;)V", "Lfz/b;", "resultsCountQuery", "Lfz/b;", "getResultsCountQuery", "()Lfz/b;", "setResultsCountQuery", "(Lfz/b;)V", "La03/n;", "Liv/c$c;", "filterViewModel", "La03/n;", "getFilterViewModel", "()La03/n;", "setFilterViewModel", "(La03/n;)V", "cachedShortlist", "Ljava/util/Set;", "getCachedShortlist", "()Ljava/util/Set;", "setCachedShortlist", "isCacheChangeExternal", "setCacheChangeExternal", "Liv/b$c0;", "propertySearchSuccessEvents", "Ljava/util/List;", "getPropertySearchSuccessEvents", "()Ljava/util/List;", "setPropertySearchSuccessEvents", "getPropertySearchSuccessEvents$annotations", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "isFocusedSearchEntryEnabled$delegate", "isFocusedSearchEntryEnabled", "quickFiltersSetOrFailed", "getQuickFiltersSetOrFailed", "setQuickFiltersSetOrFailed", "com/expedia/hotels/searchresults/HotelResultsPresenter$sortAndFilterFooterProvider$1", "sortAndFilterFooterProvider", "Lcom/expedia/hotels/searchresults/HotelResultsPresenter$sortAndFilterFooterProvider$1;", "getSortAndFilterFooterProvider$annotations", "isCustomPlaceEnabled", "isSearchByGuestsEnabled", "isSplitViewEnabled$hotels_release", "isSplitViewEnabled", "isSegmentedControlsEnabled", "Companion", "isCardVisible", "isBottomSheetMeasured", "bottomSheetContentHeight", "updateCameraOnMapPaddingUpdate", "updateCameraOnMapPaddingUpdateNext", "mapFloatingButtonYOffset", "Lmd0/w23;", "searchCriteriaInput", "Lmd0/af0;", "destination", "isMapCardVisible", "enableMergeDescendants", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsPresenter extends BaseHotelResultsPresenter {
    private static int numOfHotels;
    private ABTestEvaluator abTestEvaluator;
    private BuildConfigProvider buildConfigProvider;
    public Set<String> cachedShortlist;
    private BexApiContextInputProvider contextInputProvider;
    private EGMapMemoryLogger egMapMemoryLogger;
    private EGWebViewLauncher egWebViewLauncher;
    private ProductFlavourFeatureConfig featureConfig;
    public InterfaceC0087n<PropertySearchUniversalFiltersQuery.Data> filterViewModel;
    public PropertySearchUniversalFiltersQuery filtersQuery;
    private HotelEventsUtil hotelEventUtil;
    private HotelExposureInputs hotelExposureInputs;
    private HotelLauncher hotelLauncher;
    private boolean isCacheChangeExternal;

    /* renamed from: isFocusedSearchEntryEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFocusedSearchEntryEnabled;
    private FirebaseCrashlyticsLogger logger;
    private NonFatalLogger nonFatalLogger;

    /* renamed from: playbackComponent$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty playbackComponent;
    private IPOSInfoProvider posProvider;

    @NotNull
    private C38631d progressBarAnimator;

    /* renamed from: progressIndicator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressIndicator;
    private List<PropertySearchQuery.PropertyListingAdaptexAnalyticsSuccessEvent> propertySearchSuccessEvents;
    private boolean quickFiltersSetOrFailed;
    private RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler;
    private RemoteLogger remoteLogger;
    public PropertySearchResultCountQuery resultsCountQuery;
    private DialogInterfaceC1561c retryDialog;
    private SearchFormHelper searchFormHelper;
    private SearchFormLogHelper searchFormLogHelper;

    /* renamed from: sharedUiSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUiSignalProvider;

    @NotNull
    private final HotelResultsPresenter$sortAndFilterFooterProvider$1 sortAndFilterFooterProvider;

    /* renamed from: srpSplitView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty srpSplitView;
    private boolean swpEnabled;
    private TnLEvaluator tnlEvaluator;

    /* renamed from: tripProgressView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripProgressView;
    private IUserStateManager userStateManager;
    public HotelResultsViewModel viewModel;
    private WebCheckoutCookieManager webCheckoutCookieManager;
    private WebViewHeaderProvider webViewHeaderProvider;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelResultsPresenter.class, "tripProgressView", "getTripProgressView$hotels_release()Lcom/expedia/android/design/component/UDSFloatingLoader;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelResultsPresenter.class, "playbackComponent", "getPlaybackComponent()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelResultsPresenter.class, "progressIndicator", "getProgressIndicator()Lcom/expedia/android/design/component/UDSLoader;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelResultsPresenter.class, "srpSplitView", "getSrpSplitView$hotels_release()Landroidx/compose/ui/platform/ComposeView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelResultsPresenter$Companion;", "", "<init>", "()V", "numOfHotels", "", "getNumOfHotels", "()I", "setNumOfHotels", "(I)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getNumOfHotels() {
            return HotelResultsPresenter.numOfHotels;
        }

        public final void setNumOfHotels(int i14) {
            HotelResultsPresenter.numOfHotels = i14;
        }

        private Companion() {
        }
    }

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$SetUpFiltersViewModel$1 */
    public static final class C156091 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C156091() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$1$lambda$0() {
            return UUID.randomUUID().toString();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-717490512, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SetUpFiltersViewModel.<anonymous> (HotelResultsPresenter.kt:801)");
            }
            C0074a c0074aM209690o = C66892f0.m209690o(PropertySearchUniversalFiltersQuery.PropertySearch.class, "PropertyQuickFilterViewModel", interfaceC3048a, 48, 0);
            Object[] objArr = new Object[0];
            interfaceC3048a.mo12271u(-25236427);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.hotels.searchresults.d1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelResultsPresenter.C156091.invoke$lambda$1$lambda$0();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
            Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
            String str = (String) objM256795d;
            HotelResultsPresenter hotelResultsPresenter = HotelResultsPresenter.this;
            hotelResultsPresenter.setFilterViewModel(C66892f0.m209701z(hotelResultsPresenter.getSearchBatching(), false, false, str, interfaceC3048a, AbstractC78634e.f322198a, 6));
            Boolean bool = Boolean.TRUE;
            interfaceC3048a.mo12271u(-25229619);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(HotelResultsPresenter.this) | interfaceC3048a.mo12203Q(c0074aM209690o);
            HotelResultsPresenter hotelResultsPresenter2 = HotelResultsPresenter.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new HotelResultsPresenter$SetUpFiltersViewModel$1$1$1(hotelResultsPresenter2, c0074aM209690o, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AbstractC7918j1.i.values().length];
            try {
                iArr[AbstractC7918j1.i.f40606h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC7918j1.i.f40603e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC7918j1.i.f40607i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC7918j1.i.f40602d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC7918j1.i.f40604f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC7918j1.i.f40605g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AbstractC7918j1.e0.values().length];
            try {
                iArr2[AbstractC7918j1.e0.f40589d.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AbstractC7918j1.e0.f40590e.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$handleSRPListInteraction$3", m123675f = "HotelResultsPresenter.kt", m123676l = {943}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$handleSRPListInteraction$3 */
    public static final class C156163 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PropertySearchQuery.PropertyListingsToast $toast;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156163(PropertySearchQuery.PropertyListingsToast propertyListingsToast, Continuation<? super C156163> continuation) {
            super(2, continuation);
            this.$toast = propertyListingsToast;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelResultsPresenter.this.new C156163(this.$toast, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 snackBarHostState = HotelResultsPresenter.this.getFloatingPill().getSnackBarHostState();
                String text = this.$toast.getText();
                this.label = 1;
                if (C2749h3.m10859e(snackBarHostState, text, null, null, this, 6, null) == objM68194g) {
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
            return ((C156163) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.expedia.hotels.searchresults.HotelResultsPresenter$sortAndFilterFooterProvider$1] */
    public HotelResultsPresenter(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.tripProgressView = KotterKnifeKt.bindView(this, C15181R.id.hotel_search_progress_view);
        this.playbackComponent = KotterKnifeKt.bindView(this, C15181R.id.hotel_playback_component);
        this.progressIndicator = KotterKnifeKt.bindView(this, C15181R.id.progress_bar);
        this.srpSplitView = KotterKnifeKt.bindView(this, C15181R.id.srp_split_view);
        this.progressBarAnimator = new C38631d();
        this.sharedUiSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelResultsPresenter.sharedUiSignalProvider_delegate$lambda$0();
            }
        });
        this.isCacheChangeExternal = true;
        this.isFocusedSearchEntryEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsPresenter.isFocusedSearchEntryEnabled_delegate$lambda$1(this.f52758d));
            }
        });
        this.sortAndFilterFooterProvider = new InterfaceC6925j() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$sortAndFilterFooterProvider$1
            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> PropertySearchResultCountQuery.Data extractSortAndFilter(D data) {
                if (data instanceof PropertySearchResultCountQuery.Data) {
                    return (PropertySearchResultCountQuery.Data) data;
                }
                return null;
            }

            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> ShoppingSortAndFilterFooter extractSortAndFilterFooter(D data) {
                PropertySearchResultCountQuery.PropertySearch propertySearch;
                PropertySearchResultCountQuery.UniversalSortAndFilter universalSortAndFilter;
                PropertySearchResultCountQuery.Data data2 = data instanceof PropertySearchResultCountQuery.Data ? (PropertySearchResultCountQuery.Data) data : null;
                if (data2 == null || (propertySearch = data2.getPropertySearch()) == null || (universalSortAndFilter = propertySearch.getUniversalSortAndFilter()) == null) {
                    return null;
                }
                return universalSortAndFilter.getShoppingSortAndFilterFooter();
            }

            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> InterfaceC46510y0<D> updateQuery(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
                Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
                HotelResultsPresenter hotelResultsPresenter = this.this$0;
                PropertySearchResultCountQuery resultsCountQuery = hotelResultsPresenter.getResultsCountQuery();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = this.this$0.getResultsCountQuery().m84997d().m146515a();
                hotelResultsPresenter.setResultsCountQuery(PropertySearchResultCountQuery.m84994b(resultsCountQuery, null, companion.m146519c(propertySearchCriteriaInputM146515a != null ? PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM146515a, null, companion.m146519c(shoppingSearchCriteriaInput), 1, null) : null), null, null, companion.m146518b(Boolean.valueOf(this.this$0.isFacetCountEnabled())), null, 45, null));
                PropertySearchResultCountQuery resultsCountQuery2 = this.this$0.getResultsCountQuery();
                Intrinsics.m123813h(resultsCountQuery2, "null cannot be cast to non-null type com.apollographql.apollo.api.Query<D of com.expedia.hotels.searchresults.HotelResultsPresenter.<no name provided>.updateQuery>");
                return resultsCountQuery2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ListContent(final boolean z14, Function1<? super Float, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        boolean z15;
        int i17;
        int i18;
        HotelResultsPresenter hotelResultsPresenter;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2144943028);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i19 = i15 & 2;
        if (i19 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            hotelResultsPresenter = this;
            z15 = z14;
            i17 = i14;
            i18 = i15;
        } else {
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1374272275);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HotelResultsPresenter.ListContent$lambda$42$lambda$41(((Float) obj).floatValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            final Function1<? super Float, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2144943028, i16, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.ListContent (HotelResultsPresenter.kt:584)");
            }
            if (getViewModel().getFromHotelPDPDeepLink()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.h0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HotelResultsPresenter.ListContent$lambda$43(this.f52767d, z14, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            HotelResultsPresenter hotelResultsPresenter2 = this;
            z15 = z14;
            i17 = i14;
            i18 = i15;
            hotelResultsPresenter2.getViewModel().logSharedUiSrpAATest();
            hotelResultsPresenter2.SetUpFiltersViewModel(interfaceC3048aMo12172C, (i16 >> 6) & 14);
            hotelResultsPresenter2.SharedUILodgingList(function12, interfaceC3048aMo12172C, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1374261102);
            boolean zMo12203Q = ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(hotelResultsPresenter2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new HotelResultsPresenter$ListContent$3$1(hotelResultsPresenter2, z15, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
            hotelResultsPresenter = hotelResultsPresenter2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final boolean z16 = z15;
            final HotelResultsPresenter hotelResultsPresenter3 = hotelResultsPresenter;
            final int i24 = i18;
            final int i25 = i17;
            final Function1<? super Float, Unit> function13 = function1;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.ListContent$lambda$45(this.f52788d, z16, function13, i25, i24, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListContent$lambda$42$lambda$41(float f14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListContent$lambda$43(HotelResultsPresenter hotelResultsPresenter, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelResultsPresenter.ListContent(z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListContent$lambda$45(HotelResultsPresenter hotelResultsPresenter, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelResultsPresenter.ListContent(z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LodgingPlaybackComponent$lambda$51$lambda$50(HotelResultsPresenter hotelResultsPresenter, View view) {
        hotelResultsPresenter.back();
        ViewExtensionsKt.setVisibility(hotelResultsPresenter.getSrpToolbarComposeView(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingPlaybackComponent$lambda$57(HotelResultsPresenter hotelResultsPresenter, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.LodgingPlaybackComponent$hotels_release(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingStayOptionsSegmentedControlsComponent$lambda$49(HotelResultsPresenter hotelResultsPresenter, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.LodgingStayOptionsSegmentedControlsComponent$hotels_release(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlaybackComponentContent$lambda$47(HotelResultsPresenter hotelResultsPresenter, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.PlaybackComponentContent$hotels_release(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void SetUpFiltersViewModel(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1890371958);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1890371958, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SetUpFiltersViewModel (HotelResultsPresenter.kt:799)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(-717490512, true, new C156091(), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            AccessibilityUtil.INSTANCE.setFocusForView(getSrpComposeView());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.SetUpFiltersViewModel$lambda$63(this.f52742d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetUpFiltersViewModel$lambda$63(HotelResultsPresenter hotelResultsPresenter, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.SetUpFiltersViewModel(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void SharedUILodgingList(final Function1<? super Float, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2059547902);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1197492237);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.u0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HotelResultsPresenter.SharedUILodgingList$lambda$98$lambda$97(((Float) obj).floatValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2059547902, i16, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingList (HotelResultsPresenter.kt:1615)");
            }
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            TnLEvaluator tnLEvaluator = this.tnlEvaluator;
            if (tnLEvaluator == null) {
                Intrinsics.m123828w("tnlEvaluator");
                tnLEvaluator = null;
            }
            final boolean zIsVariant = tnLEvaluator.isVariant(TnLMVTValue.APP_SHELL_LODGING_SRP, true);
            kotlin.Function0.m31516e(C76975c.m241308e(-1930551784, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingList.2

                /* compiled from: HotelResultsPresenter.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingList$2$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ Function1<Float, Unit> $onCompareBottomSheetToggle;
                    final /* synthetic */ InterfaceC84103o0 $scope;
                    final /* synthetic */ HotelResultsPresenter this$0;

                    /* compiled from: HotelResultsPresenter.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingList$2$1$3, reason: invalid class name */
                    public static final class AnonymousClass3 implements Function3<C0709j1, InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function1<Float, Unit> $onCompareBottomSheetToggle;
                        final /* synthetic */ InterfaceC84103o0 $scope;
                        final /* synthetic */ HotelResultsPresenter this$0;

                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass3(HotelResultsPresenter hotelResultsPresenter, InterfaceC84103o0 interfaceC84103o0, Function1<? super Float, Unit> function1) {
                            this.this$0 = hotelResultsPresenter;
                            this.$scope = interfaceC84103o0;
                            this.$onCompareBottomSheetToggle = function1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(HotelResultsPresenter hotelResultsPresenter, InterfaceC84103o0 interfaceC84103o0, Function1 function1, AbstractC7918j1 it) throws IllegalArgumentException {
                            Intrinsics.checkNotNullParameter(it, "it");
                            hotelResultsPresenter.handleSRPListInteraction(it, interfaceC84103o0, function1);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(C0709j1 c0709j1, InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(c0709j1, interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(C0709j1 mapListViewModel, InterfaceC3048a interfaceC3048a, int i14) {
                            Intrinsics.checkNotNullParameter(mapListViewModel, "mapListViewModel");
                            if ((i14 & 6) == 0) {
                                i14 |= interfaceC3048a.mo12268t(mapListViewModel) ? 4 : 2;
                            }
                            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-706075310, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingList.<anonymous>.<anonymous>.<anonymous> (HotelResultsPresenter.kt:1645)");
                            }
                            HotelResultsPresenter hotelResultsPresenter = this.this$0;
                            interfaceC3048a.mo12271u(1400123249);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$scope) | interfaceC3048a.mo12268t(this.$onCompareBottomSheetToggle);
                            final HotelResultsPresenter hotelResultsPresenter2 = this.this$0;
                            final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
                            final Function1<Float, Unit> function1 = this.$onCompareBottomSheetToggle;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.g1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HotelResultsPresenter.C156112.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(hotelResultsPresenter2, interfaceC84103o0, function1, (AbstractC7918j1) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            hotelResultsPresenter.SharedUIPropertyQuickFilterBar$hotels_release(mapListViewModel, (Function1) objMo12199O, null, false, interfaceC3048a, (i14 & 14) | 3072, 4);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(HotelResultsPresenter hotelResultsPresenter, InterfaceC84103o0 interfaceC84103o0, Function1<? super Float, Unit> function1) {
                        this.this$0 = hotelResultsPresenter;
                        this.$scope = interfaceC84103o0;
                        this.$onCompareBottomSheetToggle = function1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(HotelResultsPresenter hotelResultsPresenter, InterfaceC84103o0 interfaceC84103o0, Function1 function1, AbstractC7918j1 it) throws IllegalArgumentException {
                        Intrinsics.checkNotNullParameter(it, "it");
                        hotelResultsPresenter.handleSRPListInteraction(it, interfaceC84103o0, function1);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(HotelResultsPresenter hotelResultsPresenter) {
                        hotelResultsPresenter.getProgressBarAnimator().m115512b(hotelResultsPresenter.getProgressIndicator());
                        hotelResultsPresenter.getViewModel().setHasPackagesNewLoaderShown(true);
                        if (hotelResultsPresenter.getViewModel().getFromPackages()) {
                            hotelResultsPresenter.getViewModel().updateToolbarInformation("");
                        }
                        HotelResultsPresenter.showStepIndicatorAndFilterPill$default(hotelResultsPresenter, false, 1, null);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                        ContextInput contextInputM209675E;
                        AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria;
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-887647528, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingList.<anonymous>.<anonymous> (HotelResultsPresenter.kt:1620)");
                        }
                        interfaceC3048a.mo12271u(257827575);
                        boolean z14 = this.this$0.getViewModel().isPrivacyTrackingEnabled() && Intrinsics.m123810e(C66892f0.m209675E(interfaceC3048a, 0).getLocale(), "en_US");
                        interfaceC3048a.mo12262r();
                        if (z14) {
                            interfaceC3048a.mo12271u(257830464);
                            contextInputM209675E = ContextInput.m158957b(C66892f0.m209675E(interfaceC3048a, 0), null, null, null, null, null, null, null, new AbstractC46506w0.Present(mw2.f196037h), 0, null, 895, null);
                            interfaceC3048a.mo12262r();
                        } else {
                            interfaceC3048a.mo12271u(257836155);
                            contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
                            interfaceC3048a.mo12262r();
                        }
                        ContextInput contextInput = contextInputM209675E;
                        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.this$0.getViewModel().getListInputState$hotels_release(), null, null, null, interfaceC3048a, 0, 7);
                        HotelSearchParams cachedParams = this.this$0.getViewModel().getCachedParams();
                        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = (cachedParams == null || (secondaryCriteria = HotelSearchParamsGraphQLExtensionsKt.toSecondaryCriteria(cachedParams, this.this$0.getViewModel().getListPaginationInput())) == null) ? null : secondaryCriteria.m146515a();
                        InterfaceC53449i1<TripsChangeSaveItemState> tripsChangeSaveItemState = this.this$0.getViewModel().getTripsChangeSaveItemState();
                        OneKeyLoyaltyBannerInput oneKeyLoyaltyInputData = this.this$0.getViewModel().getOneKeyLoyaltyInputData();
                        String string = this.this$0.getResources().getString(C15181R.string.searching_stays);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        boolean zShowUSFTCLoadingScreen$hotels_release = this.this$0.getViewModel().showUSFTCLoadingScreen$hotels_release();
                        HotelResultsPresenter$sortAndFilterFooterProvider$1 hotelResultsPresenter$sortAndFilterFooterProvider$1 = this.this$0.sortAndFilterFooterProvider;
                        C156151 lodgingListingConfig = this.this$0.getLodgingListingConfig();
                        UISPrimePageIdentity uISPrimePageIdentity = new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.SEARCH.getValue(), UISConstants.UISPrimeProductType.HOTELS.getValue(), HotelDetailConstants.LODGING_SRP_PAGE_IDENTIFIER);
                        ak2 currentPackageType = this.this$0.getViewModel().getFromPackages() ? this.this$0.getViewModel().getCurrentPackageType() : null;
                        C72193c splitViewSlimBanner = this.this$0.isSplitViewEnabled$hotels_release() ? this.this$0.getViewModel().getSplitViewSlimBanner() : null;
                        interfaceC3048a.mo12271u(257855890);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$scope) | interfaceC3048a.mo12268t(this.$onCompareBottomSheetToggle);
                        final HotelResultsPresenter hotelResultsPresenter = this.this$0;
                        final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
                        final Function1<Float, Unit> function1 = this.$onCompareBottomSheetToggle;
                        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = shoppingSearchCriteriaInputM146515a;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.e1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HotelResultsPresenter.C156112.AnonymousClass1.invoke$lambda$1$lambda$0(hotelResultsPresenter, interfaceC84103o0, function1, (AbstractC7918j1) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function1 function12 = (Function1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(257864161);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                        final HotelResultsPresenter hotelResultsPresenter2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.searchresults.f1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HotelResultsPresenter.C156112.AnonymousClass1.invoke$lambda$3$lambda$2(hotelResultsPresenter2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C7960t0.m32753y(null, contextInput, interfaceC53426d3M242495c, shoppingSearchCriteriaInput, tripsChangeSaveItemState, null, string, zShowUSFTCLoadingScreen$hotels_release, oneKeyLoyaltyInputData, lodgingListingConfig, function12, hotelResultsPresenter$sortAndFilterFooterProvider$1, null, (Function0) objMo12199O2, C76975c.m241308e(-706075310, true, new AnonymousClass3(this.this$0, this.$scope, this.$onCompareBottomSheetToggle), interfaceC3048a, 54), uISPrimePageIdentity, currentPackageType, splitViewSlimBanner, interfaceC3048a, 0, (UISPrimePageIdentity.f272094d << 15) | 24576 | (C72193c.f289519b << 21), 4129);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1930551784, i18, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingList.<anonymous> (HotelResultsPresenter.kt:1619)");
                    }
                    C53482q.m167585a(C66903q.m209716O().m167645d(Boolean.valueOf(zIsVariant)), C76975c.m241308e(-887647528, true, new AnonymousClass1(this, coroutineScope, function1), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.SharedUILodgingList$lambda$99(this.f53024d, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUILodgingList$lambda$98$lambda$97(float f14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUILodgingList$lambda$99(HotelResultsPresenter hotelResultsPresenter, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelResultsPresenter.SharedUILodgingList(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUILodgingToolbar$lambda$111(HotelResultsPresenter hotelResultsPresenter, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.SharedUILodgingToolbar$hotels_release(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012e  */
    /* renamed from: SharedUIMapView-602bfCM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m279997SharedUIMapView602bfCM(p396l2.C42759h r25, boolean r26, kotlin.jvm.functions.Function1<? super com.expedia.android.maps.api.CameraMoveReason, kotlin.Unit> r27, boolean r28, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsPresenter.m279997SharedUIMapView602bfCM(l2.h, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUIMapView_602bfCM$lambda$101$lambda$100(boolean z14) {
        return Unit.f159932a;
    }

    private static final boolean SharedUIMapView_602bfCM$lambda$103(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SharedUIMapView_602bfCM$lambda$104(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SharedUIMapView_602bfCM$lambda$106$lambda$105(boolean z14, InterfaceC53449i1 interfaceC53449i1) {
        return SharedUIMapView_602bfCM$lambda$103(interfaceC53449i1) || z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SharedUIMapView_602bfCM$lambda$107(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUIMapView_602bfCM$lambda$108(HotelResultsPresenter hotelResultsPresenter, C42759h c42759h, boolean z14, Function1 function1, boolean z15, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelResultsPresenter.m279997SharedUIMapView602bfCM(c42759h, z14, function1, z15, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUIMapView_602bfCM$lambda$109(HotelResultsPresenter hotelResultsPresenter, C42759h c42759h, boolean z14, Function1 function1, boolean z15, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelResultsPresenter.m279997SharedUIMapView602bfCM(c42759h, z14, function1, z15, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUIPropertyQuickFilterBar$lambda$95$lambda$94(InterfaceC0701h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUIPropertyQuickFilterBar$lambda$96(HotelResultsPresenter hotelResultsPresenter, C0709j1 c0709j1, Function1 function1, Function1 function12, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        hotelResultsPresenter.SharedUIPropertyQuickFilterBar$hotels_release(c0709j1, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplitViewContent$lambda$12(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SplitViewContent$lambda$13(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplitViewContent$lambda$16(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void SplitViewContent$lambda$17(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C42759h SplitViewContent$lambda$22(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplitViewContent$lambda$25(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SplitViewContent$lambda$26(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplitViewContent$lambda$28(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SplitViewContent$lambda$29(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplitViewContent$lambda$31(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SplitViewContent$lambda$32(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SplitViewContent$lambda$38$lambda$37(InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        SplitViewContent$lambda$17(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()) > 0 && C42769r.m134846g(coordinates.mo14052b()) > 0);
        interfaceC53434f1.setIntValue(C42769r.m134845f(coordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SplitViewContent$lambda$40(HotelResultsPresenter hotelResultsPresenter, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.SplitViewContent$hotels_release(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void StaticTripButton(final TripsIconAnimationState tripsIconAnimationState, final InterfaceC53449i1<C42765n> interfaceC53449i1, final C76878a<Float, C76926m> c76878a, final C76878a<Float, C76926m> c76878a2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1874319758);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripsIconAnimationState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a) : interfaceC3048aMo12172C.mo12203Q(c76878a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a2) : interfaceC3048aMo12172C.mo12203Q(c76878a2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1874319758, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.StaticTripButton (HotelResultsPresenter.kt:1960)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            InterfaceC74590v.a.m234672f(interfaceC74590vM234673a, "App.Hotel.Search.TripsIcon.Presented", "TripsIcon.Presented", null, null, 12, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1317436069);
            Modifier modifierAnimatedBorder = tripsIconAnimationState == TripsIconAnimationState.RING_VARIANT_INITIATED ? TripsIconAnimationUtilKt.animatedBorder(companion, C41063f.m123530q(Color.m13116j(Color.INSTANCE.m13137g()), Color.m13116j(C18516a.f60310a.m47682k3(interfaceC3048aMo12172C, C18516a.f60311b)))) : companion;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = companion.then(modifierAnimatedBorder);
            interfaceC3048aMo12172C.mo12271u(-1317424040);
            boolean z14 = true;
            boolean z15 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelResultsPresenter.StaticTripButton$lambda$118$lambda$117(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14153a = C3347v0.m14153a(modifierThen, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-1317407838);
            boolean z16 = (i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a));
            if ((i15 & 7168) != 2048 && ((i15 & 4096) == 0 || !interfaceC3048aMo12172C.mo12203Q(c76878a2))) {
                z14 = false;
            }
            boolean z17 = z16 | z14;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelResultsPresenter.StaticTripButton$lambda$120$lambda$119(c76878a, c76878a2, (InterfaceC3247z0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C3244y0.m13758a(modifierM14153a, (Function1) objMo12199O2), "menu_trips");
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null);
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(getTripsIcon(), C71330i.m223057b(C15181R.string.trips_page_toolbar_title, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12271u(-1317389492);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.hotels.searchresults.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelResultsPresenter.StaticTripButton$lambda$122$lambda$121(interfaceC74590vM234673a, this);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O3, modifierM15206a, iconOnly, null, null, false, false, false, null, interfaceC3048a2, 6, 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.StaticTripButton$lambda$123(this.f53032d, tripsIconAnimationState, interfaceC53449i1, c76878a, c76878a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StaticTripButton$lambda$118$lambda$117(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C42765n.m134809i(((C42765n) interfaceC53449i1.getValue()).getPackedValue(), C42765n.INSTANCE.m134818a())) {
            interfaceC53449i1.setValue(C42765n.m134802b(C42766o.m134819a(C42765n.m134810j(C42766o.m134822d(C3350x.m14161f(it))) + (C42769r.m134846g(it.mo14052b()) / 2), C42765n.m134811k(C42766o.m134822d(C3350x.m14161f(it))) + (C42769r.m134845f(it.mo14052b()) / 2))));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StaticTripButton$lambda$120$lambda$119(C76878a c76878a, C76878a c76878a2, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13169i(((Number) c76878a.m240822n()).floatValue());
        graphicsLayer.mo13171j(((Number) c76878a2.m240822n()).floatValue());
        graphicsLayer.mo13174l(((Number) c76878a2.m240822n()).floatValue());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StaticTripButton$lambda$122$lambda$121(InterfaceC74590v interfaceC74590v, HotelResultsPresenter hotelResultsPresenter) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "App.Hotel.Search.TripsIcon.Selected", "TripsIcon.Selected", null, null, 12, null);
        hotelResultsPresenter.onTripsButtonClicked$hotels_release();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StaticTripButton$lambda$123(HotelResultsPresenter hotelResultsPresenter, TripsIconAnimationState tripsIconAnimationState, InterfaceC53449i1 interfaceC53449i1, C76878a c76878a, C76878a c76878a2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.StaticTripButton(tripsIconAnimationState, interfaceC53449i1, c76878a, c76878a2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TripButton(final com.expedia.hotels.searchresults.helpers.TripsIconAnimationState r20, final kotlin.InterfaceC53449i1<p396l2.C42765n> r21, final kotlin.C76878a<java.lang.Float, kotlin.C76926m> r22, final kotlin.C76878a<java.lang.Float, kotlin.C76926m> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsPresenter.TripButton(com.expedia.hotels.searchresults.helpers.TripsIconAnimationState, n0.i1, v.a, v.a, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripButton$lambda$115$lambda$114(HotelResultsPresenter hotelResultsPresenter, InterfaceC80868c navigation) {
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        InterfaceC80868c.e eVar = navigation instanceof InterfaceC80868c.e ? (InterfaceC80868c.e) navigation : null;
        if (eVar != null) {
            Intent intent = new Intent();
            intent.setClassName(hotelResultsPresenter.getContext(), "com.expedia.bookings.activity.DeepLinkRouterActivity");
            intent.setData(Uri.parse(eVar.getResource()).buildUpon().appendPath(BottomSheetElement.JSON_PROPERTY_IS_MODAL).build());
            Boolean bool = Boolean.FALSE;
            intent.putExtras(C33545c.m99648b(TuplesKt.m122991a("buildNewTask", bool), TuplesKt.m122991a("isInternalDeepLink", Boolean.TRUE), TuplesKt.m122991a("shouldPlayAnimation", bool), TuplesKt.m122991a(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, bool)));
            hotelResultsPresenter.getContext().startActivity(intent);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripButton$lambda$116(HotelResultsPresenter hotelResultsPresenter, TripsIconAnimationState tripsIconAnimationState, InterfaceC53449i1 interfaceC53449i1, C76878a c76878a, C76878a c76878a2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        hotelResultsPresenter.TripButton(tripsIconAnimationState, interfaceC53449i1, c76878a, c76878a2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static /* synthetic */ EGMapConfiguration createEGMapConfiguration$hotels_release$default(HotelResultsPresenter hotelResultsPresenter, Resources resources, boolean z14, Function1 function1, Function1 function12, Function1 function13, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            function13 = null;
        }
        return hotelResultsPresenter.createEGMapConfiguration$hotels_release(resources, z14, function1, function12, function13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEGMapConfiguration$lambda$128$lambda$127(Function1 function1, EGCameraState eGCameraState, CameraMoveReason reason) {
        Intrinsics.checkNotNullParameter(eGCameraState, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        function1.invoke(reason);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchFilters(HotelSearchParams params) {
        if (getSrpComposeView().isAttachedToWindow()) {
            HotelResultsViewModel viewModel = getViewModel();
            PaginationInput listPaginationInput = !viewModel.getBlockingDividedFetchEnabled() ? viewModel.getListPaginationInput() : null;
            getViewModel().setCachedParams(params);
            getViewModel().getSearchTrackingHelper().trackHotelSearch();
            PropertySearchUniversalFiltersQuery filtersQuery = getFiltersQuery();
            ContextInput contextInput = getContextInput();
            DestinationInput destinationInput$default = HotelGraphQLSearchExtensionsKt.toDestinationInput$default(params.getSuggestion(), false, 1, null);
            AbstractC46506w0<PropertyMarketingInfoInput> marketing = HotelSearchParamsGraphQLExtensionsKt.toMarketing(params);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            setFiltersQuery(PropertySearchUniversalFiltersQuery.m106630b(filtersQuery, contextInput, destinationInput$default, marketing, null, companion.m146519c(HotelSearchParamsGraphQLExtensionsKt.toPropertyShopOptions(params)), companion.m146519c(getViewModel().convertToShoppingContextInput(getViewModel().getSessionState().getValue())), HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(params, listPaginationInput, false, 2, null), null, null, null, null, 1928, null));
            setResultsCountQuery(PropertySearchResultCountQuery.m84994b(getResultsCountQuery(), getContextInput(), HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(params, listPaginationInput, false, 2, null), companion.m146519c(getViewModel().convertToShoppingContextInput(getViewModel().getSessionState().getValue())), HotelGraphQLSearchExtensionsKt.toDestinationInput$default(params.getSuggestion(), false, 1, null), null, null, 48, null));
            if (this.filterViewModel != null) {
                InterfaceC0087n.a.m243a(getFilterViewModel(), getFiltersQuery(), null, null, false, 14, null);
            }
        }
    }

    private final void fetchNextPage(AbstractC7918j1.x propertyListInteraction) {
        Integer numM146515a = getViewModel().getListPaginationInput().m150057b().m146515a();
        if ((numM146515a != null ? numM146515a.intValue() : 0) < propertyListInteraction.getStartingIndex()) {
            getViewModel().fetchNextPage(propertyListInteraction.getStartingIndex());
        }
    }

    private final ContextInput getContextInput() {
        HotelExposureInputs hotelExposureInputs = this.hotelExposureInputs;
        BexApiContextInputProvider bexApiContextInputProvider = null;
        if (hotelExposureInputs == null) {
            Intrinsics.m123828w("hotelExposureInputs");
            hotelExposureInputs = null;
        }
        List<ExposureInput> listT1 = CollectionsKt.m123358t1(hotelExposureInputs.getExposureInputs());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listT1, 10));
        for (ExposureInput exposureInput : listT1) {
            arrayList.add(new md0.ExposureInput(exposureInput.getBucket(), exposureInput.getId()));
        }
        BexApiContextInputProvider bexApiContextInputProvider2 = this.contextInputProvider;
        if (bexApiContextInputProvider2 == null) {
            Intrinsics.m123828w("contextInputProvider");
        } else {
            bexApiContextInputProvider = bexApiContextInputProvider2;
        }
        return bexApiContextInputProvider.createContextInput(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.hotels.searchresults.HotelResultsPresenter$getLodgingListingConfig$1] */
    public final C156151 getLodgingListingConfig() {
        return new InterfaceC7947q() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.getLodgingListingConfig.1
            @Override // cd2.InterfaceC7947q
            public boolean fromPackages() {
                return HotelResultsPresenter.this.getViewModel().getFromPackages();
            }

            @Override // cd2.InterfaceC7947q
            public int fullPageSize() {
                return HotelResultsPresenter.this.getViewModel().hotelSettingProvider().getPrefetchPageSizeConfig().getTotalPageSize();
            }

            @Override // cd2.InterfaceC7947q
            public String getLegacyScreenId() {
                return HotelResultsPresenter.this.getViewModel().getScreenId$hotels_release().getId();
            }

            @Override // cd2.InterfaceC7947q
            public boolean isFromVrboBrand() {
                return HotelResultsPresenter.this.getViewModel().isVrBrand();
            }

            @Override // cd2.InterfaceC7947q
            public boolean isInstallmentPlanEnabled() {
                return true;
            }

            @Override // cd2.InterfaceC7947q
            /* renamed from: isOneKeyEnabled */
            public boolean get$isOneKeyActive() {
                TnLEvaluator tnLEvaluator = HotelResultsPresenter.this.tnlEvaluator;
                if (tnLEvaluator == null) {
                    Intrinsics.m123828w("tnlEvaluator");
                    tnLEvaluator = null;
                }
                return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
            }

            public boolean isPlaybackEnabled() {
                return true;
            }

            @Override // cd2.InterfaceC7947q
            public boolean isPreBundleBannerActive() {
                return false;
            }

            @Override // cd2.InterfaceC7947q
            public boolean isPrefetchingEnabled() {
                return HotelResultsPresenter.this.getViewModel().isPrefetchSearchExperimentEnabled();
            }

            @Override // cd2.InterfaceC7947q
            public boolean isQuickFilterEnabled() {
                return !HotelResultsPresenter.this.isSplitViewEnabled$hotels_release();
            }

            @Override // cd2.InterfaceC7947q
            public boolean shouldShowNewPackageLoading() {
                return HotelResultsPresenter.this.getViewModel().getIsPackagesNewLoaderEnabled();
            }
        };
    }

    private final ComposeView getPlaybackComponent() {
        return (ComposeView) this.playbackComponent.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC78634e getSearchBatching() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.SHARED_UI_BATCHING_SRP, false, 2, null) ? new AbstractC78634e.Key(HotelBatchingConstantsKt.LODGING_SEARCH) : AbstractC78634e.b.f322201b;
    }

    private final InterfaceC77835d getSharedUiSignalProvider() {
        return (InterfaceC77835d) this.sharedUiSignalProvider.getValue();
    }

    private final int getTripsIcon() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return tnLEvaluator.isVariant(TnLMVTValue.NEW_TRIPS_ICON, true) ? C18515R.drawable.icon__trips : C18515R.drawable.icon__work;
    }

    private final void handlePropertyLinkClickInteraction(AbstractC7918j1.r interaction) {
        HotelLauncher hotelLauncher;
        String value = interaction.getLinkAction().getResource().getValue();
        Pattern pattern = Constants.HOTEL_INFO_SITE_PATTERN;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = value.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Matcher matcher = pattern.matcher(lowerCase);
        Matcher matcherCreateHobHotelMatcherByLink = createHobHotelMatcherByLink(value);
        HotelLauncher hotelLauncher2 = null;
        if (StringsKt.m130301U(value, "/createaccount", false, 2, null) || StringsKt.m130301U(value, "/signup", false, 2, null)) {
            HotelLauncher hotelLauncher3 = this.hotelLauncher;
            if (hotelLauncher3 == null) {
                Intrinsics.m123828w("hotelLauncher");
            } else {
                hotelLauncher2 = hotelLauncher3;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hotelLauncher2.showCreateAccount(context);
            return;
        }
        if (StringsKt.m130301U(value, "/signin", false, 2, null) || StringsKt.m130301U(value, "/login", false, 2, null)) {
            HotelLauncher hotelLauncher4 = this.hotelLauncher;
            if (hotelLauncher4 == null) {
                Intrinsics.m123828w("hotelLauncher");
            } else {
                hotelLauncher2 = hotelLauncher4;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            hotelLauncher2.showAccountSignIn(context2, Boolean.TRUE);
            return;
        }
        if (matcher.find()) {
            routeToSelectedProperty$hotels_release$default(this, matcher.group(1), null, null, null, null, false, null, value, WebSocketProtocol.PAYLOAD_SHORT, null);
            return;
        }
        if (matcherCreateHobHotelMatcherByLink.find()) {
            routeToSelectedProperty$hotels_release$default(this, matcherCreateHobHotelMatcherByLink.group(1), null, null, null, null, false, null, value, WebSocketProtocol.PAYLOAD_SHORT, null);
            return;
        }
        if (StringsKt.m130301U(value, "paymentType=FREE_CANCELLATION", false, 2, null)) {
            getViewModel().getFreeCancellationFilterApplied().onNext(Unit.f159932a);
            return;
        }
        boolean zM123810e = Intrinsics.m123810e(interaction.getLinkAction().getTarget(), uq4.f202407h.getRawValue());
        HotelLauncher hotelLauncher5 = this.hotelLauncher;
        if (hotelLauncher5 == null) {
            Intrinsics.m123828w("hotelLauncher");
            hotelLauncher = null;
        } else {
            hotelLauncher = hotelLauncher5;
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        HotelLauncher.DefaultImpls.startActivity$default(hotelLauncher, context3, Uri.parse(value), false, false, false, zM123810e, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleSRPListInteraction$default(HotelResultsPresenter hotelResultsPresenter, AbstractC7918j1 abstractC7918j1, InterfaceC84103o0 interfaceC84103o0, Function1 function1, int i14, Object obj) throws IllegalArgumentException {
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: com.expedia.hotels.searchresults.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HotelResultsPresenter.handleSRPListInteraction$lambda$65(((Float) obj2).floatValue());
                }
            };
        }
        hotelResultsPresenter.handleSRPListInteraction(abstractC7918j1, interfaceC84103o0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSRPListInteraction$lambda$65(float f14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSearchInProgress() {
        if (getPreviousWasList()) {
            showLoading();
        } else {
            getViewModel().showMapLoadingOverlay();
        }
    }

    private final void initSubscriptions() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getStepIndicatorDataObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(StepIndicatorData stepIndicatorData) {
                if (HotelResultsPresenter.this.getBaseViewModel().getFromPreBundlePackages()) {
                    return;
                }
                StepIndicatorWithPriceWidget stepIndicator = HotelResultsPresenter.this.getStepIndicator();
                HotelResultsViewModel viewModel = HotelResultsPresenter.this.getViewModel();
                Intrinsics.m123812g(stepIndicatorData);
                Context context = HotelResultsPresenter.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                stepIndicator.setStepIndicatorWidgetVM(viewModel.stepIndicatorViewModel(stepIndicatorData, context));
                if (HotelResultsPresenter.this.isValidNewPackageLoaderState() || HotelResultsPresenter.this.isInterstitialAdLoaderState()) {
                    HotelResultsPresenter.this.showStepIndicatorAndFilterPill(false);
                } else {
                    HotelResultsPresenter.this.getStepIndicator().setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getParamsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                HotelResultsPresenter hotelResultsPresenter = HotelResultsPresenter.this;
                Intrinsics.m123812g(hotelSearchParams);
                hotelResultsPresenter.moveMapWithNewParams(hotelSearchParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe3 = getViewModel().getFilterPillDisplaySubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.3
            @Override // zs3.InterfaceC88517g
            public final void accept(C80845m<Pair<Integer, String>> c80845m) {
                Throwable thM255819d = c80845m.m255819d();
                if (thM255819d != null) {
                    HotelResultsPresenter hotelResultsPresenter = HotelResultsPresenter.this;
                    NonFatalLogger nonFatalLogger = hotelResultsPresenter.nonFatalLogger;
                    if (nonFatalLogger == null) {
                        Intrinsics.m123828w("nonFatalLogger");
                        nonFatalLogger = null;
                    }
                    nonFatalLogger.logException(thM255819d);
                    hotelResultsPresenter.getFloatingPill().setShowFiltersOnMapMode(true);
                    hotelResultsPresenter.getFloatingPill().setShowFiltersOnListMode(true);
                    hotelResultsPresenter.getFloatingPill().setFiltersSectionVisibility(false);
                }
                Pair<Integer, String> pairM255820e = c80845m.m255820e();
                if (pairM255820e != null) {
                    HotelResultsPresenter hotelResultsPresenter2 = HotelResultsPresenter.this;
                    hotelResultsPresenter2.getFloatingPill().setFilterContent(pairM255820e.m122967a(), pairM255820e.m122968b());
                    SortFilterFloatingActionPill.setFiltersSectionVisibility$default(hotelResultsPresenter2.getFloatingPill(), false, 1, null);
                    if (hotelResultsPresenter2.getPreviousWasList()) {
                        hotelResultsPresenter2.show(new BaseHotelResultsPresenter.ResultsList());
                    } else {
                        hotelResultsPresenter2.show(new BaseHotelResultsPresenter.ResultsMap());
                    }
                    if (hotelResultsPresenter2.isValidNewPackageLoaderState() || hotelResultsPresenter2.isInterstitialAdLoaderState()) {
                        hotelResultsPresenter2.showStepIndicatorAndFilterPill(false);
                    } else {
                        if (hotelResultsPresenter2.isSplitViewEnabled$hotels_release() || !hotelResultsPresenter2.getQuickFiltersSetOrFailed()) {
                            return;
                        }
                        hotelResultsPresenter2.getFloatingPill().setVisibility(0);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe4 = getViewModel().getSearchInProgressSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelResultsPresenter.this.handleSearchInProgress();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe5 = getViewModel().getHotelResultsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.5
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchResponse hotelSearchResponse) {
                boolean z14 = hotelSearchResponse.getTotalPropertiesCount() < HotelResultsViewModel.searchPaginationPageSize$default(HotelResultsPresenter.this.getViewModel(), 0, false, 2, null);
                Integer numM146515a = HotelResultsPresenter.this.getViewModel().getListPaginationInput().m150056a().m146515a();
                HotelResultsPresenter.this.getViewModel().hideMapLoadingOverlay(z14 || ((numM146515a != null ? numM146515a.intValue() : 0) >= HotelResultsPresenter.this.getViewModel().searchPaginationPageSize(0, true)));
                if (HotelResultsPresenter.this.getPreviousWasList()) {
                    HotelResultsPresenter.this.show(new BaseHotelResultsPresenter.ResultsList());
                } else {
                    HotelResultsPresenter.this.show(new BaseHotelResultsPresenter.ResultsMap());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe6 = getViewModel().getNetworkErrorSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelResultsPresenter.this.getViewModel().getListInputState$hotels_release().setValue(new LodgingPropertiesInputState(null, null, null, null, null, null, null, 127, null));
                HotelResultsPresenter.this.showNoInternetDialog();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, getCompositeDisposable());
        ViewOnClickExtensionsKt.setOnClickListenerWithDebounce(getFloatingPill().getFilterContainer(), new Function1() { // from class: com.expedia.hotels.searchresults.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelResultsPresenter.initSubscriptions$lambda$126(this.f52838d, (View) obj);
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe7 = getViewModel().getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.8
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                HotelResultsPresenter hotelResultsPresenter = HotelResultsPresenter.this;
                Intrinsics.m123812g(hotelSearchParams);
                hotelResultsPresenter.refreshSearch(hotelSearchParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe7, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe8 = getTripsViewDataObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initSubscriptions.9
            @Override // zs3.InterfaceC88517g
            public final void accept(TripsViewData tripsViewData) {
                HotelResultsViewModel viewModel = HotelResultsPresenter.this.getViewModel();
                Intrinsics.m123812g(tripsViewData);
                viewModel.handleSaveItemDataChange(tripsViewData);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSubscriptions$lambda$126(HotelResultsPresenter hotelResultsPresenter, View view) {
        hotelResultsPresenter.startHotelFilterActivity$hotels_release();
        return Unit.f159932a;
    }

    private final void initViews() {
        setupToolbar();
        getViewTreeObserver().addOnGlobalLayoutListener(getResultsViewListener());
        Set<String> favorites = getViewModel().getFavoritesCache().getFavorites();
        Intrinsics.m123813h(favorites, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        setCachedShortlist(TypeIntrinsics.m123876e(favorites));
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getFavoritesCache().getCacheChangedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initViews.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Set<String> favorites2) {
                Intrinsics.checkNotNullParameter(favorites2, "favorites");
                HotelResultsPresenter.this.getCachedShortlist().clear();
                HotelResultsPresenter.this.getCachedShortlist().addAll(favorites2);
                if (HotelResultsPresenter.this.getIsCacheChangeExternal()) {
                    HotelResultsPresenter hotelResultsPresenter = HotelResultsPresenter.this;
                    hotelResultsPresenter.refreshCacheList(hotelResultsPresenter.getCachedShortlist());
                } else {
                    if (HotelResultsPresenter.this.getIsCacheChangeExternal()) {
                        return;
                    }
                    HotelResultsPresenter.this.setCacheChangeExternal(true);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        getLoadingOverlay().setContent(C76975c.m241306c(-1299126002, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.initViews.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1299126002, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.initViews.<anonymous> (HotelResultsPresenter.kt:362)");
                }
                C0739w0.m2397b(null, HotelResultsPresenter.this.getViewModel().getMapOverlayLoadingText(), HotelResultsPresenter.this.getViewModel().getMapOverlayVisibility().getValue().booleanValue(), true, interfaceC3048a, 3072, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        Object context = getContext();
        InterfaceC4149x interfaceC4149x = context instanceof InterfaceC4149x ? (InterfaceC4149x) context : null;
        if (interfaceC4149x != null) {
            getViewModel().getNavigateToTrips().m18669j(interfaceC4149x, new InterfaceC4106k0() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$initViews$lambda$4$$inlined$observeEvent$1
                @Override // androidx.view.InterfaceC4106k0
                public final void onChanged(Event<? extends T> event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    T contentIfNotHandled = event.getContentIfNotHandled();
                    if (contentIfNotHandled != null) {
                        TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                        Context context2 = this.this$0.getContext();
                        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                        if (activity != null) {
                            this.this$0.getViewModel().getTripsNavUtils().launchTripsInModalScreen(activity, tripsAction);
                        }
                    }
                }
            });
        }
        if (getViewModel().getFromPackages()) {
            getViewModel().logSharedUiPackagesSrpAATest();
        }
        getViewModel().updateSearchId(true);
        if (isSplitViewEnabled$hotels_release()) {
            getSrpSplitView$hotels_release().setVisibility(0);
            getSrpMapComposeView().setVisibility(8);
            final boolean zIsAttachedToWindow = getSrpSplitView$hotels_release().isAttachedToWindow();
            final ComposeView srpSplitView$hotels_release = getSrpSplitView$hotels_release();
            if (srpSplitView$hotels_release.isAttachedToWindow()) {
                getSrpSplitView$hotels_release().setContent(C76975c.m241306c(-1149796123, true, new HotelResultsPresenter$initViews$4$1(this, zIsAttachedToWindow)));
            } else {
                srpSplitView$hotels_release.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$initViews$$inlined$doOnAttach$1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NotNull View view) {
                        srpSplitView$hotels_release.removeOnAttachStateChangeListener(this);
                        this.getSrpSplitView$hotels_release().setContent(C76975c.m241306c(-1149796123, true, new HotelResultsPresenter$initViews$4$1(this, zIsAttachedToWindow)));
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NotNull View view) {
                    }
                });
            }
        } else {
            final boolean zIsAttachedToWindow2 = getSrpComposeView().isAttachedToWindow();
            final ComposeView srpComposeView = getSrpComposeView();
            if (srpComposeView.isAttachedToWindow()) {
                getSrpComposeView().setContent(C76975c.m241306c(1989160124, true, new HotelResultsPresenter$initViews$5$1(this, zIsAttachedToWindow2)));
            } else {
                srpComposeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$initViews$$inlined$doOnAttach$2
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NotNull View view) {
                        srpComposeView.removeOnAttachStateChangeListener(this);
                        this.getSrpComposeView().setContent(C76975c.m241306c(1989160124, true, new HotelResultsPresenter$initViews$5$1(this, zIsAttachedToWindow2)));
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NotNull View view) {
                    }
                });
            }
            final ComposeView srpMapComposeView = getSrpMapComposeView();
            if (srpMapComposeView.isAttachedToWindow()) {
                getSrpMapComposeView().setContent(C76975c.m241306c(-477447323, true, new HotelResultsPresenter$initViews$6$1(this)));
            } else {
                srpMapComposeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$initViews$$inlined$doOnAttach$3
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NotNull View view) {
                        srpMapComposeView.removeOnAttachStateChangeListener(this);
                        this.getSrpMapComposeView().setContent(C76975c.m241306c(-477447323, true, new HotelResultsPresenter$initViews$6$1(this)));
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NotNull View view) {
                    }
                });
            }
        }
        final ComposeView srpToolbarComposeView = getSrpToolbarComposeView();
        if (srpToolbarComposeView.isAttachedToWindow()) {
            AppThemeKt.setAppContent(getSrpToolbarComposeView(), C76975c.m241306c(-268206036, true, new HotelResultsPresenter$initViews$7$1(this)));
            getSrpToolbarComposeView().setZ(1.0f);
            if (isInterstitialAdLoaderState()) {
                getProgressIndicator().setVisibility(0);
                initializeProgressBarAnimation();
            }
        } else {
            srpToolbarComposeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$initViews$$inlined$doOnAttach$4
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(@NotNull View view) {
                    srpToolbarComposeView.removeOnAttachStateChangeListener(this);
                    AppThemeKt.setAppContent(this.getSrpToolbarComposeView(), C76975c.m241306c(-268206036, true, new HotelResultsPresenter$initViews$7$1(this)));
                    this.getSrpToolbarComposeView().setZ(1.0f);
                    if (this.isInterstitialAdLoaderState()) {
                        this.getProgressIndicator().setVisibility(0);
                        this.initializeProgressBarAnimation();
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(@NotNull View view) {
                }
            });
        }
        if (!getBaseViewModel().getFromPackages()) {
            generateSharedUIPlaybackComponent(getPlaybackComponent());
        }
        if (isSplitViewEnabled$hotels_release() || !isCustomPlaceEnabled()) {
            return;
        }
        getFloatingPill().updateFloatingActionsLayout(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCustomPlaceEnabled() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return tnLEvaluator.isVariant(TnLMVTValue.CUSTOM_PLACE_ON_SRP_MAP, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFacetCountEnabled() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.SORT_AND_FILTER_FACET_COUNT, false, 2, null);
    }

    private final boolean isFocusedSearchEntryEnabled() {
        return ((Boolean) this.isFocusedSearchEntryEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFocusedSearchEntryEnabled_delegate$lambda$1(HotelResultsPresenter hotelResultsPresenter) {
        TnLEvaluator tnLEvaluator = hotelResultsPresenter.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return tnLEvaluator.isVariant(TnLMVTValue.SRP_FOCUSED_SEARCH_ENTRY, true);
    }

    private final boolean isSearchByGuestsEnabled() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return tnLEvaluator.isVariant(TnLMVTValue.SEARCH_BY_NUM_OF_GUESTS, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveMapWithNewParams(HotelSearchParams params) {
        this.swpEnabled = params.getShopWithPoints();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onAlternateDestinationCardClick$hotels_release$default(HotelResultsPresenter hotelResultsPresenter, DiscoveryClientSideAnalytics discoveryClientSideAnalytics, HttpURI httpURI, List list, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            list = null;
        }
        hotelResultsPresenter.onAlternateDestinationCardClick$hotels_release(discoveryClientSideAnalytics, httpURI, list);
    }

    private final void onInvokeFunction(String actionName, List<LodgingCard.KeyValueParam> keyValueParams) throws IllegalArgumentException {
        Collection collectionM123527n;
        List<SelectedValueInput> listM123527n;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M146517a;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M146517a2;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M146517a3;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M146517a4;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        if (getLineOfBusiness() == LineOfBusiness.HOTELS && Intrinsics.m123810e(actionName, OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
            PropertySearchCriteriaInput propertySearchCriteriaInput = getViewModel().getPropertySearchCriteriaInput();
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = (propertySearchCriteriaInput == null || (abstractC46506w0M161537d = propertySearchCriteriaInput.m161537d()) == null) ? null : abstractC46506w0M161537d.m146515a();
            if (keyValueParams != null) {
                List<LodgingCard.KeyValueParam> list = keyValueParams;
                collectionM123527n = new ArrayList(C41064g.m123540y(list, 10));
                for (LodgingCard.KeyValueParam keyValueParam : list) {
                    collectionM123527n.add(new SelectedValueInput(keyValueParam.getShoppingBasicFunctionParamsPair().getKey(), keyValueParam.getShoppingBasicFunctionParamsPair().getValue()));
                }
            } else {
                collectionM123527n = C41063f.m123527n();
            }
            if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null || (listM123527n = abstractC46506w0M150482g.m146515a()) == null) {
                listM123527n = C41063f.m123527n();
            }
            List listV0 = CollectionsKt.m123319V0(listM123527n, collectionM123527n);
            if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M146517a = shoppingSearchCriteriaInputM146515a.m150478c()) == null) {
                abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
            }
            if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M146517a2 = shoppingSearchCriteriaInputM146515a.m150479d()) == null) {
                abstractC46506w0M146517a2 = AbstractC46506w0.INSTANCE.m146517a();
            }
            if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M146517a3 = shoppingSearchCriteriaInputM146515a.m150480e()) == null) {
                abstractC46506w0M146517a3 = AbstractC46506w0.INSTANCE.m146517a();
            }
            if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M146517a4 = shoppingSearchCriteriaInputM146515a.m150481f()) == null) {
                abstractC46506w0M146517a4 = AbstractC46506w0.INSTANCE.m146517a();
            }
            AbstractC46506w0<List<RangeValueInput>> abstractC46506w0 = abstractC46506w0M146517a4;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            HotelResultsViewModel.runFilteredSearch$default(getViewModel(), companion.m146518b(new ShoppingSearchCriteriaInput(abstractC46506w0M146517a, abstractC46506w0M146517a2, abstractC46506w0M146517a3, abstractC46506w0, companion.m146518b(listV0))), null, null, null, 14, null);
        }
    }

    private final void onSearchExceptionError(Throwable throwable) {
        getViewModel().getHotelSearchManager().getSearchResponseObserver().onError(throwable);
        getViewModel().trackErrorForMeSoDeeplink$hotels_release(new ApiError(ApiError.Code.UNMAPPED_ERROR, throwable));
    }

    private final void onSponsoredAdClick(SponsoredContentAdData adData) {
        fireRenderBeacon(adData);
        String adjustedSponsoredClickUrl = MeSoRumUtilsKt.getAdjustedSponsoredClickUrl(adData, getViewModel().getScreenId$hotels_release().getId(), new Function2() { // from class: com.expedia.hotels.searchresults.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HotelResultsPresenter.onSponsoredAdClick$lambda$88(this.f53011d, (String) obj, (Map) obj2);
            }
        }, new Function2() { // from class: com.expedia.hotels.searchresults.e0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HotelResultsPresenter.onSponsoredAdClick$lambda$89(this.f52753d, (String) obj, (Map) obj2);
            }
        });
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String title = adData.getTitle();
        if (title == null) {
            title = "";
        }
        handleAdClickNavigation(context, title, adjustedSponsoredClickUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSponsoredAdClick$lambda$88(HotelResultsPresenter hotelResultsPresenter, String actionName, Map ddAttributes) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        hotelResultsPresenter.getViewModel().sendCustomActionToRum$hotels_release(MeSoRumUtilsKt.MESO_AD_CLICKED, ddAttributes);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSponsoredAdClick$lambda$89(HotelResultsPresenter hotelResultsPresenter, String errorCode, Map ddAttributes) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        HotelResultsViewModel.sendErrorToRum$hotels_release$default(hotelResultsPresenter.getViewModel(), errorCode, ddAttributes, null, 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshCacheList(Set<String> shortlist) {
        setCachedShortlist(shortlist);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void routeToSelectedProperty$hotels_release$default(HotelResultsPresenter hotelResultsPresenter, String str, SponsoredAnalytics sponsoredAnalytics, String str2, String str3, List list, boolean z14, String str4, String str5, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            sponsoredAnalytics = null;
        }
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        if ((i14 & 16) != 0) {
            list = null;
        }
        if ((i14 & 32) != 0) {
            z14 = false;
        }
        if ((i14 & 64) != 0) {
            str4 = null;
        }
        if ((i14 & 128) != 0) {
            str5 = null;
        }
        hotelResultsPresenter.routeToSelectedProperty$hotels_release(str, sponsoredAnalytics, str2, str3, list, z14, str4, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFocusedSearchToolbarPadding(View view) {
        C7442c c7442cM145179g;
        C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
        getPlaybackComponent().setPadding(0, (c46032e2M144965F == null || (c7442cM145179g = c46032e2M144965F.m145179g(C46032e2.l.m145242i())) == null) ? 0 : c7442cM145179g.f38453b, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d sharedUiSignalProvider_delegate$lambda$0() {
        return C33416e.f126056a.m99023f();
    }

    private final void showLodgingSearchFormDateSelector() {
        if (getViewModel().getFromPackages()) {
            showChangeDatesDialog();
        } else {
            getSharedUiSignalProvider().publish(new C32735n(new InterfaceC32736o.b(EnumC35392w.f135198f, null, 2, null), 0, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNoInternetDialog() {
        DialogInterfaceC1561c dialogInterfaceC1561c = this.retryDialog;
        if (dialogInterfaceC1561c == null || !dialogInterfaceC1561c.isShowing()) {
            DialogFactory.Companion companion = DialogFactory.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.retryDialog = companion.showNoInternetRetryDialog(context, getViewModel().getGetRetryFun(), getViewModel().getGetCancelFun());
            getViewModel().getSearchFormParamsManager().updateSrpPlaybackHotelSearchParams(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStepIndicatorAndFilterPill(boolean show) {
        ViewExtensionsKt.setVisibility(getStepIndicator(), show);
        ViewExtensionsKt.setVisibility(getFilterPillView(), show);
    }

    public static /* synthetic */ void showStepIndicatorAndFilterPill$default(HotelResultsPresenter hotelResultsPresenter, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        hotelResultsPresenter.showStepIndicatorAndFilterPill(z14);
    }

    private final TripLiteEntryPointLodgingSearchContext toTripLiteEntryPointLodgingSearchContext(HotelSearchParams hotelSearchParams) {
        if (hotelSearchParams == null) {
            return new TripLiteEntryPointLodgingSearchContext(null, null, null, null, 15, null);
        }
        String strValueOf = String.valueOf(hotelSearchParams.getStartDate());
        String strValueOf2 = String.valueOf(hotelSearchParams.getEndDate());
        SuggestionV4 origin = hotelSearchParams.getOrigin();
        String str = origin != null ? origin.gaiaId : null;
        HotelFlexibleSearchData hotelFlexibleSearchData = hotelSearchParams.getHotelFlexibleSearchData();
        String selectedFlexibleValue = hotelFlexibleSearchData != null ? hotelFlexibleSearchData.getSelectedFlexibleValue() : null;
        HotelFlexibleSearchData hotelFlexibleSearchData2 = hotelSearchParams.getHotelFlexibleSearchData();
        Boolean mustIncludeWeekend = hotelFlexibleSearchData2 != null ? hotelFlexibleSearchData2.getMustIncludeWeekend() : null;
        HotelFlexibleSearchData hotelFlexibleSearchData3 = hotelSearchParams.getHotelFlexibleSearchData();
        List<String> searchRanges = hotelFlexibleSearchData3 != null ? hotelFlexibleSearchData3.getSearchRanges() : null;
        if (searchRanges == null) {
            searchRanges = C41063f.m123527n();
        }
        return new TripLiteEntryPointLodgingSearchContext(strValueOf, strValueOf2, str, new TripLiteEntryPointLodgingFlexibleDatesContext(selectedFlexibleValue, mustIncludeWeekend, searchRanges));
    }

    private final void updateFlagForUITest(PropertySearchQuery.PropertySearch searchResult) {
        numOfHotels = searchResult.m106542i().size();
    }

    public final void LodgingPlaybackComponent$hotels_release(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1929780146);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1929780146, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.LodgingPlaybackComponent (HotelResultsPresenter.kt:695)");
            }
            if (isFocusedSearchEntryEnabled()) {
                interfaceC3048aMo12172C.mo12271u(-883357287);
                ViewExtensionsKt.setVisibility(getSrpToolbarComposeView(), false);
                HotelResultsInfoWebView infoWebView = getInfoWebView();
                interfaceC3048aMo12172C.mo12271u(1495528323);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new View.OnClickListener() { // from class: com.expedia.hotels.searchresults.l0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            HotelResultsPresenter.LodgingPlaybackComponent$lambda$51$lambda$50(this.f52810d, view);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                infoWebView.setExitButtonOnClickListener((View.OnClickListener) objMo12199O);
                Configuration configuration = (Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
                View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
                setFocusedSearchToolbarPadding(view);
                Integer numValueOf = Integer.valueOf(configuration.screenHeightDp);
                interfaceC3048aMo12172C.mo12271u(1495538936);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(view);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new HotelResultsPresenter$LodgingPlaybackComponent$2$1(this, view, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(numValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                HotelResultsViewModel viewModel = getViewModel();
                EGDSToolBarActionElement eGDSToolBarActionElement = new EGDSToolBarActionElement(null, new AbstractC54951c.Icon(getTripsIcon()), null, C71330i.m223057b(C15181R.string.trips_page_toolbar_title, interfaceC3048aMo12172C, 0), null, false, null, 117, null);
                interfaceC3048aMo12172C.mo12271u(1495555404);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new HotelResultsPresenter$LodgingPlaybackComponent$3$1(this);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Function0 function0 = (Function0) ((KFunction) objMo12199O3);
                interfaceC3048aMo12172C.mo12271u(1495557387);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new HotelResultsPresenter$LodgingPlaybackComponent$4$1(this);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                Function0 function02 = (Function0) ((KFunction) objMo12199O4);
                interfaceC3048aMo12172C.mo12271u(1495559240);
                boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new HotelResultsPresenter$LodgingPlaybackComponent$5$1(this);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                LodgingSearchResultsToolbarKt.LodgingSearchResultsToolbarComponent(viewModel, eGDSToolBarActionElement, function0, function02, (Function1) ((KFunction) objMo12199O5), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-882254524);
                HotelResultsViewModel viewModel2 = getViewModel();
                interfaceC3048aMo12172C.mo12271u(1495562152);
                boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new HotelResultsPresenter$LodgingPlaybackComponent$6$1(this);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                LodgingSearchFormPlaybackKt.PlaybackComponent(viewModel2, (Function1) ((KFunction) objMo12199O6), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.LodgingPlaybackComponent$lambda$57(this.f52822d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void LodgingStayOptionsSegmentedControlsComponent$hotels_release(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(99129750);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(99129750, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.LodgingStayOptionsSegmentedControlsComponent (HotelResultsPresenter.kt:654)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            int i16 = i15;
            C2044s c2044s = C2044s.f10280a;
            LodgingPlaybackComponent$hotels_release(interfaceC3048aMo12172C, i16 & 14);
            C1811f.m6364d(c2044s, !isMapVisible(), null, C1836s.m6522o(null, 0.0f, 3, null).m6605c(C1836s.m6520m(null, companion2.m12809l(), false, null, 13, null)), C1836s.m6524q(null, 0.0f, 3, null).m6615c(C1836s.m6487A(null, companion2.m12798a(), false, null, 13, null)), null, C76975c.m241308e(-25777436, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$LodgingStayOptionsSegmentedControlsComponent$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i17) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-25777436, i17, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.LodgingStayOptionsSegmentedControlsComponent.<anonymous>.<anonymous> (HotelResultsPresenter.kt:663)");
                    }
                    Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048a2, C18516a.f60311b), null, 2, null);
                    HotelResultsPresenter hotelResultsPresenter = this.this$0;
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    kotlin.Function0.m31516e(C76975c.m241308e(653765492, true, new C15607x6c8d9610(hotelResultsPresenter), interfaceC3048a2, 54), interfaceC3048a2, 6);
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1600518, 18);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.LodgingStayOptionsSegmentedControlsComponent$lambda$49(this.f52735d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void PlaybackComponentContent$hotels_release(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1923068317);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1923068317, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.PlaybackComponentContent (HotelResultsPresenter.kt:608)");
            }
            if (isSplitViewEnabled$hotels_release()) {
                interfaceC3048aMo12172C.mo12271u(-74439947);
                Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                LodgingPlaybackComponent$hotels_release(interfaceC3048aMo12172C, i15 & 14);
                kotlin.Function0.m31516e(C76975c.m241308e(657856008, true, new HotelResultsPresenter$PlaybackComponentContent$1$1(this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-72517079);
                if (isSegmentedControlsEnabled()) {
                    interfaceC3048aMo12172C.mo12271u(1798777429);
                    LodgingStayOptionsSegmentedControlsComponent$hotels_release(interfaceC3048aMo12172C, i15 & 14);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1798779457);
                    LodgingPlaybackComponent$hotels_release(interfaceC3048aMo12172C, i15 & 14);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.PlaybackComponentContent$lambda$47(this.f53052d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void SharedUILodgingToolbar$hotels_release(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1870946660);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1870946660, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingToolbar (HotelResultsPresenter.kt:1799)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(128639798, true, new HotelResultsPresenter$SharedUILodgingToolbar$1(this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.SharedUILodgingToolbar$lambda$111(this.f52800d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SharedUIPropertyQuickFilterBar$hotels_release(@org.jetbrains.annotations.NotNull final ae2.C0709j1 r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r17, kotlin.jvm.functions.Function1<? super ae2.InterfaceC0701h, kotlin.Unit> r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUIPropertyQuickFilterBar$hotels_release(ae2.j1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    public final void SplitViewContent$hotels_release(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float f14;
        Object hotelResultsPresenter$SplitViewContent$2$1;
        final InterfaceC53449i1 interfaceC53449i1;
        final InterfaceC53434f1 interfaceC53434f1;
        final HotelResultsPresenter hotelResultsPresenter;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1885405150);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            hotelResultsPresenter = this;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1885405150, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SplitViewContent (HotelResultsPresenter.kt:443)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(147788818);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                SheetState sheetState = new SheetState(false, SheetValue.HalfExpanded, null, true, 4, null);
                interfaceC3048aMo12172C.mo12187I(sheetState);
                objMo12199O = sheetState;
            }
            SheetState sheetState2 = (SheetState) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(147797452);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            HotelSearchParams cachedParams = getViewModel().getCachedParams();
            interfaceC3048aMo12172C.mo12271u(147804812);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(sheetState2);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new HotelResultsPresenter$SplitViewContent$1$1(this, coroutineScope, sheetState2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(cachedParams, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(147813100);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(147815499);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(147817520);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(147820235);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O8;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(147822923);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O9;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(147825036);
            Object objMo12199O10 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O10 == companion.m12453a()) {
                objMo12199O10 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O10);
            }
            InterfaceC53449i1 interfaceC53449i17 = (InterfaceC53449i1) objMo12199O10;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48508y4(interfaceC3048aMo12172C, i16) + c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            float fM48484v4 = c18518c.m48484v4(interfaceC3048aMo12172C, i16);
            long jM48587i = C18523h.f60326a.m48587i(interfaceC3048aMo12172C, C18523h.f60327b);
            interfaceC3048aMo12172C.mo12271u(147836647);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(sheetState2) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d) | interfaceC3048aMo12172C.mo12277w(fM134762p) | interfaceC3048aMo12172C.mo12277w(fM48484v4);
            Object objMo12199O11 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O11 == companion.m12453a()) {
                f14 = fM134762p;
                hotelResultsPresenter$SplitViewContent$2$1 = new HotelResultsPresenter$SplitViewContent$2$1(sheetState2, interfaceC42755d, interfaceC53449i17, f14, fM48484v4, interfaceC53449i13, interfaceC53434f12, interfaceC53449i14, interfaceC53449i16, interfaceC53449i15, null);
                interfaceC53449i1 = interfaceC53449i13;
                interfaceC53434f1 = interfaceC53434f12;
                interfaceC3048aMo12172C.mo12187I(hotelResultsPresenter$SplitViewContent$2$1);
            } else {
                f14 = fM134762p;
                interfaceC53434f1 = interfaceC53434f12;
                hotelResultsPresenter$SplitViewContent$2$1 = objMo12199O11;
                interfaceC53449i1 = interfaceC53449i13;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(sheetState2, (Function2) hotelResultsPresenter$SplitViewContent$2$1, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(147876622);
            Object objMo12199O12 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O12 == companion.m12453a()) {
                objMo12199O12 = C53480p1.m167583a(0.0f);
                interfaceC3048aMo12172C.mo12187I(objMo12199O12);
            }
            InterfaceC53429e1 interfaceC53429e1 = (InterfaceC53429e1) objMo12199O12;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(147880764);
            Object objMo12199O13 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O13 == companion.m12453a()) {
                objMo12199O13 = new Function1() { // from class: com.expedia.hotels.searchresults.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelResultsPresenter.SplitViewContent$lambda$38$lambda$37(interfaceC53449i1, interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O13);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(C1882e.m6778d(C3343t0.m14150a(companion2, (Function1) objMo12199O13), C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, c18518c.m48493w5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            float fMo12771a = interfaceC53429e1.mo12771a();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1291803590, true, new HotelResultsPresenter$SplitViewContent$4$1(this, z14, interfaceC53429e1), interfaceC3048aMo12172C, 54);
            final float f15 = f14;
            hotelResultsPresenter = this;
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-1725767271, true, new HotelResultsPresenter$SplitViewContent$4$2(f15, this, sheetState2, coroutineScope, jM48587i, interfaceC53449i14, interfaceC53449i15, interfaceC53449i17, interfaceC53449i12, interfaceC53449i16), interfaceC3048aMo12172C, 54);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            SearchResultsSplitViewKt.SearchResultsSplitView(null, sheetState2, null, fMo12771a, interfaceC76973aM241308e, interfaceC76973aM241308e2, interfaceC3048a2, 221184, 5);
            kotlin.Function0.m31516e(C76975c.m241308e(-1868094334, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$4$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1868094334, i17, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SplitViewContent.<anonymous>.<anonymous> (HotelResultsPresenter.kt:569)");
                    }
                    BannerState value = this.this$0.getViewModel().getSplitViewSlimBanner().m225346a().getValue();
                    BannerState bannerState = value;
                    C79306v2.m249867h1(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C42759h.m134762p(f15 + C18518c.f60317a.m48120B5(interfaceC3048a3, C18518c.f60318b)), 0.0f, 0.0f, 13, null), bannerState.getMessage(), bannerState.getVisible(), interfaceC3048a3, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelResultsPresenter.SplitViewContent$lambda$40(this.f52865d, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final EGMapConfiguration createEGMapConfiguration$hotels_release(@NotNull Resources resources, boolean isMapCardLoadingStateEnabled, @NotNull Function1<? super Iterable<String>, Integer> hotelsIdInLodgingListCounter, @NotNull Function1<? super MapFeature, String> mapFeatureContentDescriptor, final Function1<? super CameraMoveReason, Unit> cameraMoveEnded) {
        EGMapMemoryLogger eGMapMemoryLogger;
        Float fValueOf = Float.valueOf(15.0f);
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(hotelsIdInLodgingListCounter, "hotelsIdInLodgingListCounter");
        Intrinsics.checkNotNullParameter(mapFeatureContentDescriptor, "mapFeatureContentDescriptor");
        LodgingSRPMarkerFactory lodgingSRPMarkerFactory = new LodgingSRPMarkerFactory(resources, isMapCardLoadingStateEnabled, hotelsIdInLodgingListCounter, mapFeatureContentDescriptor);
        boolean zIsSplitViewEnabled$hotels_release = isSplitViewEnabled$hotels_release();
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EGMapMemoryLogger eGMapMemoryLogger2 = this.egMapMemoryLogger;
        if (eGMapMemoryLogger2 == null) {
            Intrinsics.m123828w("egMapMemoryLogger");
            eGMapMemoryLogger = null;
        } else {
            eGMapMemoryLogger = eGMapMemoryLogger2;
        }
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        Map mapM123584f = C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), MapFeature.MarkerType.PRICE));
        Map mapM123584f2 = C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnClick.SELECT)));
        Map mapM123584f3 = C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT)));
        Map mapM123584f4 = C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT)));
        Map mapM123584f5 = C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), 3));
        Map<Set<String>, EGMapClusteringConfiguration> eGMapClusteringConfiguration$hotels_release = getEGMapClusteringConfiguration$hotels_release();
        Pair pairM122991a = TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.HIGHLIGHTED_LABEL), Float.valueOf(20.0f));
        MapIdentifiable.Status.Available available = MapIdentifiable.Status.Available.INSTANCE;
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(available.getLabel()), Float.valueOf(10.0f));
        String label = available.getLabel();
        EnumC35430a enumC35430a2 = EnumC35430a.f135341H;
        return new EGMapConfiguration(0.0f, null, null, false, zIsSplitViewEnabled$hotels_release, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, lodgingSRPMarkerFactory, setM123628d, null, null, null, null, null, null, null, null, null, null, cameraMoveEnded != null ? new C15629x9277fe44(new Function2() { // from class: com.expedia.hotels.searchresults.q0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HotelResultsPresenter.createEGMapConfiguration$lambda$128$lambda$127(cameraMoveEnded, (EGCameraState) obj, (CameraMoveReason) obj2);
            }
        }) : null, null, null, null, null, null, null, eGMapMemoryLogger, new EGMapFeatureConfiguration(null, null, null, null, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135338E.getValue()), fValueOf), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135339F.getValue()), fValueOf)), null, null, null, null, null, null, null, null, null, null, null, 131039, null), new EGMapFeatureConfiguration(mapM123584f, mapM123584f2, mapM123584f3, mapM123584f4, null, C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a(C41081x.m123634j(label, enumC35430a2.getValue()), Float.valueOf(5.0f)), TuplesKt.m122991a(C41081x.m123634j(MapIdentifiable.Status.Unavailable.INSTANCE.getLabel(), enumC35430a2.getValue()), Float.valueOf(2.0f))), null, null, null, null, null, null, null, mapM123584f5, null, eGMapClusteringConfiguration$hotels_release, null, 90064, null), new EGMapGesturesConfiguration(false, false, false, false, 10, null), null, null, null, -134316049, 451, null);
    }

    public final Matcher createHobHotelMatcherByLink(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Pattern pattern = Constants.HOB_HOTEL_INFO_SITE_PATTERN;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = urlString.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return pattern.matcher(lowerCase);
    }

    public final void doAreaSearch$hotels_release(@NotNull EGLatLng mapCenter, Bounds bounds) {
        PrimaryPropertyCriteriaInput primary;
        DestinationInput destination;
        AbstractC46506w0<String> abstractC46506w0M147220h;
        Intrinsics.checkNotNullParameter(mapCenter, "mapCenter");
        PropertySearchCriteriaInput propertySearchCriteriaInput = getViewModel().getPropertySearchCriteriaInput();
        getViewModel().getLocationParamsSubject().onNext(new SuggestionBuilder().isSearchThisArea(Boolean.TRUE).displayName(getContext().getString(C15181R.string.visible_map_area)).shortName(getContext().getString(C15181R.string.visible_map_area)).gaiaId((propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (destination = primary.getDestination()) == null || (abstractC46506w0M147220h = destination.m147220h()) == null) ? null : abstractC46506w0M147220h.m146515a()).lat(Double.valueOf(mapCenter.getLatitude())).lng(Double.valueOf(mapCenter.getLongitude())).bounds(EGMapBoundsMapper.INSTANCE.toBounds(bounds)).build());
    }

    @NotNull
    public final String filterSponsoredContentPackageDeepLink(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = null;
        try {
            if (!StringsKt.m130339n0(deepLink)) {
                HttpUrl.Companion companion = HttpUrl.INSTANCE;
                HttpUrl httpUrl = companion.get(deepLink);
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = deepLink.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                HttpUrl httpUrl2 = companion.get(lowerCase);
                if (StringsKt.m130301U(httpUrl2.encodedPath(), Constants.PRODUCT_HOTEL, false, 2, null) && httpUrl2.queryParameter("packagetype") != null) {
                    HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                    Set<String> setQueryParameterNames = httpUrl.queryParameterNames();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setQueryParameterNames) {
                        if (C41405k.m130398A((String) obj, "mipt", true)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        builderNewBuilder.removeAllQueryParameters((String) it.next());
                    }
                    return builderNewBuilder.build().getUrl();
                }
            }
            return deepLink;
        } catch (Exception e14) {
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger2 = this.logger;
            if (firebaseCrashlyticsLogger2 == null) {
                Intrinsics.m123828w("logger");
            } else {
                firebaseCrashlyticsLogger = firebaseCrashlyticsLogger2;
            }
            firebaseCrashlyticsLogger.logException(e14);
            return deepLink;
        }
    }

    public final void fireRenderBeacon(@NotNull SponsoredContentAdData adData) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        List<String> listM245923b = adData.m245923b();
        if (listM245923b != null) {
            Iterator<T> it = listM245923b.iterator();
            while (it.hasNext()) {
                getViewModel().fireMeSoBeacon((String) it.next());
            }
        }
        String url = adData.getUrl();
        if (url != null) {
            getViewModel().fireMeSoBeacon(url);
        }
    }

    public final void generateSharedUIPlaybackComponent(@NotNull ComposeView playbackComponent) {
        Intrinsics.checkNotNullParameter(playbackComponent, "playbackComponent");
        ViewExtensionsKt.setVisibility(playbackComponent, true);
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ((ComponentActivity) context).getWindow().setSoftInputMode(48);
        playbackComponent.setContent(C76975c.m241306c(-628915885, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter.generateSharedUIPlaybackComponent.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-628915885, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.generateSharedUIPlaybackComponent.<anonymous> (HotelResultsPresenter.kt:603)");
                }
                HotelResultsPresenter.this.PlaybackComponentContent$hotels_release(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    @NotNull
    public final Set<String> getCachedShortlist() {
        Set<String> set = this.cachedShortlist;
        if (set != null) {
            return set;
        }
        Intrinsics.m123828w("cachedShortlist");
        return null;
    }

    @NotNull
    public final TripsIconAnimationState getCompletedTripsAnimationState$hotels_release() {
        return TripsIconAnimationState.COMPLETED;
    }

    @NotNull
    public final Map<Set<String>, EGMapClusteringConfiguration> getEGMapClusteringConfiguration$hotels_release() {
        return getViewModel().mapSettings().isClusteringEnabled() ? C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(C41062e.m123518e(ActionOnClusterClick.ZOOM_TO_EXTENT), ClusterAlgorithm.NON_HIERARCHICAL_DISTANCE_BASED, 0.0f, 15.0f, 11, true, 10.0f, null, 100, C41081x.m123634j(MapIdentifiable.HIGHLIGHTED_LABEL, MapIdentifiable.Status.Unavailable.INSTANCE.getLabel()), 128, null))) : C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(null, null, 0.0f, 0.0f, 0, false, 0.0f, null, 0, null, 1023, null)));
    }

    @NotNull
    public final InterfaceC0087n<PropertySearchUniversalFiltersQuery.Data> getFilterViewModel() {
        InterfaceC0087n<PropertySearchUniversalFiltersQuery.Data> interfaceC0087n = this.filterViewModel;
        if (interfaceC0087n != null) {
            return interfaceC0087n;
        }
        Intrinsics.m123828w("filterViewModel");
        return null;
    }

    @NotNull
    public final PropertySearchUniversalFiltersQuery getFiltersQuery() {
        PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery = this.filtersQuery;
        if (propertySearchUniversalFiltersQuery != null) {
            return propertySearchUniversalFiltersQuery;
        }
        Intrinsics.m123828w("filtersQuery");
        return null;
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    @NotNull
    public LineOfBusiness getLineOfBusiness() {
        return LineOfBusiness.HOTELS;
    }

    @NotNull
    public final C38631d getProgressBarAnimator() {
        return this.progressBarAnimator;
    }

    @NotNull
    public final UDSLoader getProgressIndicator() {
        return (UDSLoader) this.progressIndicator.getValue(this, $$delegatedProperties[2]);
    }

    public final List<PropertySearchQuery.PropertyListingAdaptexAnalyticsSuccessEvent> getPropertySearchSuccessEvents() {
        return this.propertySearchSuccessEvents;
    }

    public final boolean getQuickFiltersSetOrFailed() {
        return this.quickFiltersSetOrFailed;
    }

    @NotNull
    public final PropertySearchResultCountQuery getResultsCountQuery() {
        PropertySearchResultCountQuery propertySearchResultCountQuery = this.resultsCountQuery;
        if (propertySearchResultCountQuery != null) {
            return propertySearchResultCountQuery;
        }
        Intrinsics.m123828w("resultsCountQuery");
        return null;
    }

    public final DialogInterfaceC1561c getRetryDialog() {
        return this.retryDialog;
    }

    @NotNull
    public final ComposeView getSrpSplitView$hotels_release() {
        return (ComposeView) this.srpSplitView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final UDSFloatingLoader getTripProgressView$hotels_release() {
        return (UDSFloatingLoader) this.tripProgressView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final HotelResultsViewModel getViewModel() {
        HotelResultsViewModel hotelResultsViewModel = this.viewModel;
        if (hotelResultsViewModel != null) {
            return hotelResultsViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    public final void handleAdClickNavigation(@NotNull Context context, @NotNull String title, @NotNull String url) {
        EGWebViewLauncher eGWebViewLauncher;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        EGWebViewLauncher eGWebViewLauncher2 = null;
        if (getViewModel().isExpediaBrand()) {
            EGWebViewLauncher eGWebViewLauncher3 = this.egWebViewLauncher;
            if (eGWebViewLauncher3 == null) {
                Intrinsics.m123828w("egWebViewLauncher");
            } else {
                eGWebViewLauncher2 = eGWebViewLauncher3;
            }
            eGWebViewLauncher2.launchMerchWebViewWithInterceptor(context, title, filterSponsoredContentPackageDeepLink(url));
            return;
        }
        EGWebViewLauncher eGWebViewLauncher4 = this.egWebViewLauncher;
        if (eGWebViewLauncher4 == null) {
            Intrinsics.m123828w("egWebViewLauncher");
            eGWebViewLauncher = null;
        } else {
            eGWebViewLauncher = eGWebViewLauncher4;
        }
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(eGWebViewLauncher, context, title, url, null, false, false, false, false, false, false, 1008, null);
    }

    public final void handleMapInteraction$hotels_release(@NotNull InterfaceC0701h interaction, @NotNull Function1<? super Boolean, Unit> onMapCardToggle) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onMapCardToggle, "onMapCardToggle");
        if (interaction instanceof InterfaceC0701h.QuickFilterApplied) {
            InterfaceC0701h.QuickFilterApplied quickFilterApplied = (InterfaceC0701h.QuickFilterApplied) interaction;
            HotelResultsViewModel.runFilteredSearch$default(getViewModel(), quickFilterApplied.m2187c(), quickFilterApplied.getMapCenter(), quickFilterApplied.getMapBounds(), null, 8, null);
            return;
        }
        if (interaction instanceof InterfaceC0701h.f) {
            onMapCardToggle.invoke(Boolean.TRUE);
            return;
        }
        if (interaction instanceof InterfaceC0701h.a) {
            getFloatingPill().setShowFiltersOnMapMode(false);
            SortFilterFloatingActionPill.setFiltersSectionVisibility$default(getFloatingPill(), false, 1, null);
            return;
        }
        if (interaction instanceof InterfaceC0701h.AllFiltersClicked) {
            InterfaceC0701h.AllFiltersClicked allFiltersClicked = (InterfaceC0701h.AllFiltersClicked) interaction;
            EGLatLng mapCenter = allFiltersClicked.getMapCenter();
            Bounds mapBounds = allFiltersClicked.getMapBounds();
            if (mapCenter != null && mapBounds != null) {
                getViewModel().setPendingFilterSearchMapData(TuplesKt.m122991a(mapCenter, mapBounds));
            }
            startHotelFilterActivity$hotels_release();
            return;
        }
        if (interaction instanceof InterfaceC0701h.e) {
            if (getLastVisibleMapCardHeight() != null) {
                animateFab(0.0f);
            }
            setLastVisibleMapCardHeight(null);
            setDetailToResultTransition(false);
            onMapCardToggle.invoke(Boolean.FALSE);
            return;
        }
        if (interaction instanceof InterfaceC0701h.d) {
            onMapCardToggle.invoke(Boolean.FALSE);
            return;
        }
        if (interaction instanceof InterfaceC0701h.CardInteraction) {
            handleSRPMapCardInteraction$hotels_release(((InterfaceC0701h.CardInteraction) interaction).getCardInteraction());
            return;
        }
        if (interaction instanceof InterfaceC0701h.SearchThisAreaClicked) {
            InterfaceC0701h.SearchThisAreaClicked searchThisAreaClicked = (InterfaceC0701h.SearchThisAreaClicked) interaction;
            doAreaSearch$hotels_release(searchThisAreaClicked.getCenter(), searchThisAreaClicked.getBounds());
        } else if (interaction instanceof InterfaceC0701h.MapViewportUpdated) {
            InterfaceC0701h.MapViewportUpdated mapViewportUpdated = (InterfaceC0701h.MapViewportUpdated) interaction;
            getViewModel().setPendingFilterSearchMapData(TuplesKt.m122991a(mapViewportUpdated.getCenter(), mapViewportUpdated.getBounds()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0422  */
    /* JADX WARN: Type inference failed for: r2v64, types: [T, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r3v84, types: [T, kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleSRPListInteraction(@org.jetbrains.annotations.NotNull cd2.AbstractC7918j1 r22, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r24) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsPresenter.handleSRPListInteraction(cd2.j1, xv3.o0, kotlin.jvm.functions.Function1):void");
    }

    public final void handleSRPMapCardInteraction$hotels_release(@NotNull AbstractC7918j1 propertyCardInteraction) {
        Resource resource;
        Intrinsics.checkNotNullParameter(propertyCardInteraction, "propertyCardInteraction");
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = null;
        if (propertyCardInteraction instanceof AbstractC7918j1.e) {
            getViewModel().logSrpToPdpExperience();
            AbstractC7918j1.e eVar = (AbstractC7918j1.e) propertyCardInteraction;
            getViewModel().fireTravelAdClickBeacon$hotels_release(eVar.getData());
            String id4 = eVar.getData().getId();
            SponsoredAnalytics sponsoredAnalytics = eVar.getData().getSponsoredAnalytics();
            String regionName = eVar.getData().getRegionName();
            String propertyName = eVar.getData().getPropertyName();
            List<Image> listM32562s = eVar.getData().m32562s();
            boolean zM32776g = C7963u.m32776g(eVar.getData());
            CardLinkData cardLink = eVar.getData().getCardLink();
            routeToSelectedProperty$hotels_release$default(this, id4, sponsoredAnalytics, regionName, propertyName, listM32562s, zM32776g, null, (cardLink == null || (resource = cardLink.getResource()) == null) ? null : resource.getValue(), 64, null);
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger2 = this.logger;
            if (firebaseCrashlyticsLogger2 == null) {
                Intrinsics.m123828w("logger");
            } else {
                firebaseCrashlyticsLogger = firebaseCrashlyticsLogger2;
            }
            firebaseCrashlyticsLogger.logMessage("Property Card Clicked From Hotel Result");
            return;
        }
        if (propertyCardInteraction instanceof AbstractC7918j1.k0) {
            UDSFloatingLoader tripProgressView$hotels_release = getTripProgressView$hotels_release();
            if (((AbstractC7918j1.k0) propertyCardInteraction).getIsLoading()) {
                tripProgressView$hotels_release.setTranslationY(-getFloatingPill().getHeight());
                tripProgressView$hotels_release.setVisibility(0);
                return;
            } else {
                tripProgressView$hotels_release.setTranslationY(0.0f);
                tripProgressView$hotels_release.setVisibility(8);
                return;
            }
        }
        if (propertyCardInteraction instanceof AbstractC7918j1.l0) {
            getViewModel().getTripsViewDataHandler().handle(this, null, ((AbstractC7918j1.l0) propertyCardInteraction).getTripsViewData());
            return;
        }
        if (propertyCardInteraction instanceof AbstractC7918j1.r) {
            handlePropertyLinkClickInteraction((AbstractC7918j1.r) propertyCardInteraction);
        } else if (propertyCardInteraction instanceof AbstractC7918j1.r0) {
            getViewModel().fireMeSoBeacon(((AbstractC7918j1.r0) propertyCardInteraction).getUrl());
        } else if (propertyCardInteraction instanceof AbstractC7918j1.t) {
            getViewModel().fireTravelAdClickBeacon$hotels_release(((AbstractC7918j1.t) propertyCardInteraction).getData());
        }
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void inflate() {
        View.inflate(getContext(), C15181R.layout.widget_hotel_results, this);
    }

    public final void initializeProgressBarAnimation() {
        this.progressBarAnimator.m115513c(getProgressIndicator(), 12000L, 500.0f, false, Float.valueOf(0.0f), new Function0() { // from class: com.expedia.hotels.searchresults.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        });
    }

    /* renamed from: isCacheChangeExternal, reason: from getter */
    public final boolean getIsCacheChangeExternal() {
        return this.isCacheChangeExternal;
    }

    public final boolean isInterstitialAdLoaderState() {
        return !getViewModel().getHasPackagesNewLoaderShown() && getBaseViewModel().getShouldDisplayInterstitialAd() && getViewModel().getFromPackages();
    }

    public final boolean isSegmentedControlsEnabled() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.LODGING_STAYS_OPTIONS_SEGMENTED_CONTROLS, false, 2, null) && getViewModel().isExpediaBrand();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public boolean isSplitViewEnabled$hotels_release() {
        if (getViewModel().getFromPackages()) {
            return false;
        }
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator == null) {
            Intrinsics.m123828w("tnlEvaluator");
            tnLEvaluator = null;
        }
        return tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_SPLIT_VIEW, true);
    }

    public final boolean isValidNewPackageLoaderState() {
        return !getViewModel().getHasPackagesNewLoaderShown() && getViewModel().getIsPackagesNewLoaderEnabled() && getViewModel().getFromPackages();
    }

    public final void logHeroImageAttemptEvent$hotels_release(List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> attemptEventList) {
        if (attemptEventList != null) {
            Iterator<T> it = attemptEventList.iterator();
            while (it.hasNext()) {
                HotelTracking.trackAdaptExEvent$default(getViewModel().getHotelTracking(), ((LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent) it.next()).getLodgingAdaptExAnalyticsEvent(), null, 2, null);
            }
        }
    }

    public final void logHeroImageSuccessEvent$hotels_release(List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> successEventList) {
        if (successEventList != null) {
            Iterator<T> it = successEventList.iterator();
            while (it.hasNext()) {
                HotelTracking.trackAdaptExEvent$default(getViewModel().getHotelTracking(), ((LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent) it.next()).getLodgingAdaptExAnalyticsEvent(), null, 2, null);
            }
        }
    }

    public final void logPDPClickThroughSuccessEvent$hotels_release(List<LodgingCard.AdaptexSuccessActionTracking> lodgingCardSuccessEventList) {
        Object next;
        List<PropertySearchQuery.PropertyListingAdaptexAnalyticsSuccessEvent> list = this.propertySearchSuccessEvents;
        if (list != null) {
            for (PropertySearchQuery.PropertyListingAdaptexAnalyticsSuccessEvent propertyListingAdaptexAnalyticsSuccessEvent : list) {
                if (lodgingCardSuccessEventList != null) {
                    Iterator<T> it = lodgingCardSuccessEventList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.m123810e(((LodgingCard.AdaptexSuccessActionTracking) next).getCampaignId(), propertyListingAdaptexAnalyticsSuccessEvent.getLodgingAdaptExAnalyticsEvent().getCampaignId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    LodgingCard.AdaptexSuccessActionTracking adaptexSuccessActionTracking = (LodgingCard.AdaptexSuccessActionTracking) next;
                    if (adaptexSuccessActionTracking != null) {
                        getViewModel().getHotelTracking().trackAdaptExEvent(propertyListingAdaptexAnalyticsSuccessEvent.getLodgingAdaptExAnalyticsEvent(), adaptexSuccessActionTracking.getEventTarget());
                    }
                }
            }
        }
    }

    public final void onAlternateDestinationCardClick$hotels_release(@NotNull DiscoveryClientSideAnalytics discoveryClientSideAnalytics, HttpURI httpURI, List<String> clickBeacons) {
        Intrinsics.checkNotNullParameter(discoveryClientSideAnalytics, "discoveryClientSideAnalytics");
        getViewModel().getHotelTracking().trackLink(discoveryClientSideAnalytics.getReferrerId(), discoveryClientSideAnalytics.getLinkName(), EventType.Click.INSTANCE);
        if (clickBeacons != null) {
            HotelResultsViewModel viewModel = getViewModel();
            Iterator<T> it = clickBeacons.iterator();
            while (it.hasNext()) {
                viewModel.fireMeSoBeacon((String) it.next());
            }
        }
        if (httpURI != null) {
            HotelLauncher hotelLauncher = getViewModel().getHotelLauncher();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HotelLauncher.DefaultImpls.startActivity$default(hotelLauncher, context, Uri.parse(httpURI.getValue()), false, false, false, true, 16, null);
        }
    }

    public final void onBackButtonClicked$hotels_release() {
        if (isMapVisible()) {
            switchViews(false);
            return;
        }
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ((ComponentActivity) context).getOnBackPressedDispatcher().m4808l();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void onDestroy() {
        getCompositeDisposable().dispose();
        getViewModel().onDestroy();
        super.onDestroy();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        C46023c1.m145037v0(getLoadingOverlay(), getContext().getResources().getDimensionPixelSize(C15181R.dimen.launch_tile_margin_side));
    }

    public final void onPlaybackAction$hotels_release(@NotNull InterfaceC32732k action) {
        SearchFormHelper searchFormHelper;
        SuggestionV4.LatLng latLng;
        Bounds boundsM122971f;
        EGLatLng eGLatLngM122970e;
        Intrinsics.checkNotNullParameter(action, "action");
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = null;
        try {
            if (action instanceof InterfaceC32732k.OnSearch) {
                boolean z14 = true;
                getViewModel().getLodgingPlaybackMode().setValue(new LodgingPlaybackMode.Collapsed(0L, 1, null));
                LodgingSRPParams searchParams = ((InterfaceC32732k.OnSearch) action).getSearchParams();
                SearchFormHelper searchFormHelper2 = this.searchFormHelper;
                if (searchFormHelper2 == null) {
                    Intrinsics.m123828w("searchFormHelper");
                    searchFormHelper = null;
                } else {
                    searchFormHelper = searchFormHelper2;
                }
                SuggestionV4 destination$default = SearchFormHelper.getDestination$default(searchFormHelper, searchParams, null, null, 6, null);
                HotelSearchParams cachedParams = getViewModel().getCachedParams();
                SuggestionV4 suggestion = cachedParams != null ? cachedParams.getSuggestion() : null;
                if (getFloatingPill().getShowMap() || !Intrinsics.m123810e(destination$default, suggestion)) {
                    z14 = false;
                }
                Pair<EGLatLng, Bounds> pendingFilterSearchMapData = getViewModel().getPendingFilterSearchMapData();
                if (pendingFilterSearchMapData == null || (eGLatLngM122970e = pendingFilterSearchMapData.m122970e()) == null) {
                    latLng = null;
                } else {
                    latLng = new SuggestionV4.LatLng();
                    latLng.lat = eGLatLngM122970e.getLatitude();
                    latLng.lng = eGLatLngM122970e.getLongitude();
                }
                if (!z14) {
                    latLng = null;
                }
                Pair<EGLatLng, Bounds> pendingFilterSearchMapData2 = getViewModel().getPendingFilterSearchMapData();
                SuggestionV4.Bounds bounds = (pendingFilterSearchMapData2 == null || (boundsM122971f = pendingFilterSearchMapData2.m122971f()) == null) ? null : EGMapBoundsMapper.INSTANCE.toBounds(boundsM122971f);
                if (!z14) {
                    bounds = null;
                }
                SearchFormHelper searchFormHelper3 = this.searchFormHelper;
                if (searchFormHelper3 == null) {
                    Intrinsics.m123828w("searchFormHelper");
                    searchFormHelper3 = null;
                }
                HotelSearchParams hotelSearchParamsCreateHotelSearchParams = searchFormHelper3.createHotelSearchParams(searchParams, bounds, latLng);
                if (getViewModel().shouldUpdateSrpPlaybackParams(SearchFormParamsManagerKt.toPropertyCriteriaInput(hotelSearchParamsCreateHotelSearchParams))) {
                    getViewModel().onSearchPlaybackAction(hotelSearchParamsCreateHotelSearchParams);
                    getViewModel().setPendingFilterSearchMapData(null);
                }
            }
        } catch (IllegalArgumentException e14) {
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger2 = this.logger;
            if (firebaseCrashlyticsLogger2 == null) {
                Intrinsics.m123828w("logger");
            } else {
                firebaseCrashlyticsLogger = firebaseCrashlyticsLogger2;
            }
            firebaseCrashlyticsLogger.logException(e14);
        }
    }

    public final void onRegionSearchDestinationClick$hotels_release(Uri uri) {
        if (uri != null) {
            HotelLauncher hotelLauncher = getViewModel().getHotelLauncher();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hotelLauncher.startActivity(context, uri, false, false, true, true);
        }
    }

    public final void onTravelAdsCarouselRenderAndCardShow$hotels_release(@NotNull DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(discoveryClientSideAnalytics, "discoveryClientSideAnalytics");
        if (discoveryClientSideAnalytics.m111748e() != null) {
            List<String> listM111748e = discoveryClientSideAnalytics.m111748e();
            if (listM111748e == null) {
                listM111748e = C41063f.m123527n();
            }
            List<String> list = listM111748e;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                getViewModel().fireMeSoBeacon((String) it.next());
                arrayList.add(Unit.f159932a);
            }
        }
    }

    public final void onTripsButtonClicked$hotels_release() {
        Intent intent = new Intent();
        intent.setClassName(getContext(), "com.expedia.bookings.sdui.TripsModalActivity");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        TripsAction.TripsViewAction tripsViewAction = new TripsAction.TripsViewAction((TripsViewArgs) new TripsViewArgs.Trips((List) null, true, 1, (DefaultConstructorMarker) null), C41063f.m123527n(), false, (zy4) null, 12, (DefaultConstructorMarker) null);
        AbstractC76757e serializersModule = companion.getSerializersModule();
        KType kTypeM123852p = Reflection.m123852p(TripsAction.TripsViewAction.class);
        MagicApiIntrinsics.m123832a("kotlinx.serialization.serializer.withModule");
        intent.putExtra(TripsModalActivity.ARG_TRIPS_VIEW_ACTION, companion.mo175549c(C56364y.m175582c(serializersModule, kTypeM123852p), tripsViewAction));
        getContext().startActivity(intent);
    }

    public final void refreshSearch(@NotNull HotelSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HotelResultsViewModel.updatePropertiesListState$default(getViewModel(), params, false, 2, null);
        fetchFilters(params);
    }

    public final void routeToSelectedProperty$hotels_release(String hotelId, SponsoredAnalytics sponsoredAnalytics, String regionName, String propertyName, List<Image> hotelImageList, boolean isMESOAd, String badgeText, String cardLinkUrl) {
        Map<String, String> mapM123590j;
        RoomParamsData roomParamsDataCardLinkParamsToRoomParams$hotels_release;
        if (getTransitionRunning()) {
            return;
        }
        Hotel hotel = new Hotel();
        hotel.setHotelId(hotelId == null ? "" : hotelId);
        hotel.setHotelImageList(hotelImageList);
        hotel.setNeighborhoodName(regionName);
        hotel.setMESOAd(isMESOAd);
        hotel.setHotelLink(cardLinkUrl);
        if (cardLinkUrl != null) {
            hotel.setReservationDates(new ReservationDateRangeParser(cardLinkUrl).parseDates());
        }
        if (badgeText != null && C41405k.m130398A(badgeText, "VIP Access", true)) {
            hotel.setBadgeText(badgeText);
        }
        if (cardLinkUrl == null || (mapM123590j = new UriParameterExtractor(cardLinkUrl).extractParameters()) == null) {
            mapM123590j = C41077t.m123590j();
        }
        hotel.setSearchOfferData(new SearchOfferData(mapM123590j.getOrDefault(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_TYPE_ID, ""), mapM123590j.getOrDefault(PackageUnrealDealsConstantsKt.CARD_LINK_RATE_PLAN_ID, "")));
        if (propertyName != null) {
            hotel.setLocalizedName(propertyName);
        }
        if (isSearchByGuestsEnabled() && (roomParamsDataCardLinkParamsToRoomParams$hotels_release = getViewModel().cardLinkParamsToRoomParams$hotels_release(mapM123590j)) != null) {
            hotel.setRoomParamsData(roomParamsDataCardLinkParamsToRoomParams$hotels_release);
        }
        if (sponsoredAnalytics != null) {
            hotel.setTrackingInfo(new HotelTrackingInfo(sponsoredAnalytics.getBeaconIssued(), sponsoredAnalytics.getCandidateHmGuid(), sponsoredAnalytics.getPosition(), sponsoredAnalytics.getRank(), sponsoredAnalytics.getSlots(), sponsoredAnalytics.getTestVersionOverride(), sponsoredAnalytics.getTrackingData()));
        }
        getHotelSelectedSubject().onNext(hotel);
    }

    public final void setCacheChangeExternal(boolean z14) {
        this.isCacheChangeExternal = z14;
    }

    public final void setCachedShortlist(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.cachedShortlist = set;
    }

    public final void setFilterViewModel(@NotNull InterfaceC0087n<PropertySearchUniversalFiltersQuery.Data> interfaceC0087n) {
        Intrinsics.checkNotNullParameter(interfaceC0087n, "<set-?>");
        this.filterViewModel = interfaceC0087n;
    }

    public final void setFiltersQuery(@NotNull PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery) {
        Intrinsics.checkNotNullParameter(propertySearchUniversalFiltersQuery, "<set-?>");
        this.filtersQuery = propertySearchUniversalFiltersQuery;
    }

    public final void setProgressBarAnimator(@NotNull C38631d c38631d) {
        Intrinsics.checkNotNullParameter(c38631d, "<set-?>");
        this.progressBarAnimator = c38631d;
    }

    public final void setPropertySearchSuccessEvents(List<PropertySearchQuery.PropertyListingAdaptexAnalyticsSuccessEvent> list) {
        this.propertySearchSuccessEvents = list;
    }

    public final void setQuickFiltersSetOrFailed(boolean z14) {
        this.quickFiltersSetOrFailed = z14;
    }

    public final void setResultsCountQuery(@NotNull PropertySearchResultCountQuery propertySearchResultCountQuery) {
        Intrinsics.checkNotNullParameter(propertySearchResultCountQuery, "<set-?>");
        this.resultsCountQuery = propertySearchResultCountQuery;
    }

    public final void setRetryDialog(DialogInterfaceC1561c dialogInterfaceC1561c) {
        this.retryDialog = dialogInterfaceC1561c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void setUp(@NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager, @NotNull HotelResultsViewModel viewModel, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnlEvaluator, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull HotelExposureInputs hotelExposureInputs, @NotNull HotelLauncher hotelLauncher, @NotNull IUserStateManager userStateManager, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler, @NotNull FirebaseCrashlyticsLogger logger, @NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull BuildConfigProvider buildConfigProvider, @NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormLogHelper searchFormLogHelper, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull IPOSInfoProvider posProvider, @NotNull NonFatalLogger nonFatalLogger, @NotNull ProductFlavourFeatureConfig featureConfig, @NotNull HotelEventsUtil hotelEventUtil, HotelSearchParams hotelSearchParams, @NotNull PackagesHotelResultsConfig packagesHotelResultsConfig, boolean appOpenedFromDeepLink) {
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(hotelExposureInputs, "hotelExposureInputs");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(recentActivitiesAnalyticsHandler, "recentActivitiesAnalyticsHandler");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "searchFormLogHelper");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(hotelEventUtil, "hotelEventUtil");
        Intrinsics.checkNotNullParameter(packagesHotelResultsConfig, "packagesHotelResultsConfig");
        this.remoteLogger = remoteLogger;
        this.webCheckoutCookieManager = webCheckoutCookieManager;
        setViewModel(viewModel);
        this.abTestEvaluator = abTestEvaluator;
        this.tnlEvaluator = tnlEvaluator;
        this.contextInputProvider = contextInputProvider;
        this.hotelExposureInputs = hotelExposureInputs;
        this.hotelLauncher = hotelLauncher;
        this.userStateManager = userStateManager;
        this.egWebViewLauncher = egWebViewLauncher;
        this.recentActivitiesAnalyticsHandler = recentActivitiesAnalyticsHandler;
        this.logger = logger;
        this.egMapMemoryLogger = egMapMemoryLogger;
        this.buildConfigProvider = buildConfigProvider;
        this.searchFormHelper = searchFormHelper;
        this.searchFormLogHelper = searchFormLogHelper;
        this.webViewHeaderProvider = webViewHeaderProvider;
        this.posProvider = posProvider;
        this.nonFatalLogger = nonFatalLogger;
        this.featureConfig = featureConfig;
        this.hotelEventUtil = hotelEventUtil;
        setBaseViewModel(viewModel);
        getBaseViewModel().setFromPackages(packagesHotelResultsConfig.getFromPackages());
        getBaseViewModel().setFromPreBundlePackages(packagesHotelResultsConfig.getFromPreBundlePackages());
        getBaseViewModel().setCachedParams(hotelSearchParams);
        getBaseViewModel().setPackagesNewLoaderEnabled(packagesHotelResultsConfig.getShouldShowNewPackagesLoadingScreen());
        getBaseViewModel().setCurrentPackageType(packagesHotelResultsConfig.getCurrentPackageType());
        getBaseViewModel().setShouldDisplayInterstitialAd(TnLEvaluator.DefaultImpls.isVariant$default(tnlEvaluator, TnLMVTValue.PACKAGES_ENABLE_INTERSTITIAL_ADS, false, 2, null));
        viewModel.setAppOpenedFromDeepLink(appOpenedFromDeepLink);
        viewModel.startSrpPerformanceTracker$hotels_release();
        viewModel.setHasPackagesNewLoaderShown(!packagesHotelResultsConfig.getShouldShowNewPackagesLoadingScreen());
        setUpBase();
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        AbstractC46506w0 abstractC46506w03 = null;
        setFiltersQuery(new PropertySearchUniversalFiltersQuery(getContextInput(), new DestinationInput(null, null, null, null, null, null, null, 127, null), abstractC46506w0, abstractC46506w02, abstractC46506w03, null, null, null, AbstractC46506w0.INSTANCE.m146518b(Boolean.valueOf(viewModel.includeSortAndFilterSignals())), null, null, 1788, null));
        setResultsCountQuery(new PropertySearchResultCountQuery(getContextInput(), 0 == true ? 1 : 0, abstractC46506w0, new DestinationInput(null, null, null, null, null, null, null, 127, null), abstractC46506w02, abstractC46506w03, 54, null));
        if (hotelSearchParams != null) {
            hotelSearchParams.setIncludeSortAndFilterSignals(featureConfig.includeSortAndFilterSignals());
        }
        initViews();
        initSubscriptions();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void setUpInfoWebViewModel() {
        RemoteLogger remoteLogger;
        LineOfBusiness lineOfBusiness;
        WebCheckoutCookieManager webCheckoutCookieManager;
        HotelResultsInfoWebView infoWebView = getInfoWebView();
        WebViewConfirmationUtilsSource webViewConfirmationUtils = getViewModel().getWebViewConfirmationUtils();
        EndpointProviderInterface endPointProvider = getViewModel().getEndPointProvider();
        AppTestingStateSource appTestingStateSource = getViewModel().getAppTestingStateSource();
        WebViewHeaderProvider webViewHeaderProvider = this.webViewHeaderProvider;
        if (webViewHeaderProvider == null) {
            Intrinsics.m123828w("webViewHeaderProvider");
            webViewHeaderProvider = null;
        }
        RemoteLogger remoteLogger2 = this.remoteLogger;
        if (remoteLogger2 == null) {
            Intrinsics.m123828w("remoteLogger");
            remoteLogger2 = null;
        }
        LineOfBusiness lineOfBusiness2 = LineOfBusiness.HOTELS;
        WebCheckoutCookieManager webCheckoutCookieManager2 = this.webCheckoutCookieManager;
        if (webCheckoutCookieManager2 == null) {
            Intrinsics.m123828w("webCheckoutCookieManager");
            webCheckoutCookieManager = null;
            remoteLogger = remoteLogger2;
            lineOfBusiness = lineOfBusiness2;
        } else {
            remoteLogger = remoteLogger2;
            lineOfBusiness = lineOfBusiness2;
            webCheckoutCookieManager = webCheckoutCookieManager2;
        }
        infoWebView.setViewModel(new WebViewViewModelImpl(webViewConfirmationUtils, endPointProvider, appTestingStateSource, webViewHeaderProvider, remoteLogger, lineOfBusiness, webCheckoutCookieManager));
    }

    public final void setViewModel(@NotNull HotelResultsViewModel hotelResultsViewModel) {
        Intrinsics.checkNotNullParameter(hotelResultsViewModel, "<set-?>");
        this.viewModel = hotelResultsViewModel;
    }

    public final void showChangeDatesDialog() {
        UDSDatePicker<? extends Object> newCalendar = getViewModel().getNewCalendar();
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        newCalendar.show(((FragmentActivity) context).getSupportFragmentManager(), Constants.TAG_CALENDAR_DIALOG);
    }

    public final void startHotelFilterActivity$hotels_release() {
        getViewModel().trackFloatingPillFilterClick();
        if (getTransitionRunning()) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) HotelFilterActivity.class);
        intent.putExtra(Codes.ARG_IS_FROM_PACKAGE, getBaseViewModel().getFromPackages());
        getContext().startActivity(intent);
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void trackMapLoad() {
        getViewModel().getMapTrackingHelper().trackHotelMapLoad(this.swpEnabled);
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void trackMapLoadFromPill() {
        getViewModel().getMapTrackingHelper().trackHotelMapOpenPill();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void trackMapLoadFromSwipe() {
        getViewModel().getMapTrackingHelper().trackHotelMapOpenSwipe();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void trackMapLoadFromWidget() {
        getViewModel().getMapTrackingHelper().trackHotelMapOpenWidget();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsPresenter
    public void trackMapToList() {
        getViewModel().getMapTrackingHelper().trackHotelMapToList(this.swpEnabled);
    }

    public static /* synthetic */ void getPropertySearchSuccessEvents$annotations() {
    }

    private static /* synthetic */ void getSortAndFilterFooterProvider$annotations() {
    }

    public static /* synthetic */ void getSrpSplitView$hotels_release$annotations() {
    }
}
