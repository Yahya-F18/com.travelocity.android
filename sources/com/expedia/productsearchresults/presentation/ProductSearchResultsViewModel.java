package com.expedia.productsearchresults.presentation;

import ae2.InterfaceC0701h;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bk0.ViewInfo;
import bk0.ViewMetadata;
import cd2.AbstractC7918j1;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import cd2.Resource;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.socialshare.data.ShareDataKt;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.cars.utils.CarConstants;
import com.expedia.data.CountValue;
import com.expedia.data.SelectedValue;
import com.expedia.data.ShoppingStore;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalFilterParamsKt;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.UniversalSearchParamsKt;
import com.expedia.data.UniversalStateError;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.lodging.LodgingSearchParamsKt;
import com.expedia.data.mappers.productsearch.CarSearchParamsMapperKt;
import com.expedia.deeplink.UniversalDeepLinkParserKt;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.keyComponents.ScreenData;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.productsearchresults.data.OneKeyBannerProviderKt;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.data.UniversalPropertiesState;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expedia.survey.ShoppingSurveyHandler;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import com.expedia.utils.ShoppingGraphqlBatchingKeysKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.android.core.template.models.TemplateState;
import com.p063eg.shareduicomponents.lodging.propertyListing.PropertyListingPrefetchIncompleteException;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import dr2.OnFilterPill;
import du3.C23268a;
import hq2.C32735n;
import hq2.InterfaceC32736o;
import iq2.EnumC35392w;
import iz2.AbstractC35842d;
import iz2.InterfaceC35840b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryStandardLink;
import jo.DiscoveryUILinkAction;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.Image;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import md0.ProductIdentifierInput;
import md0.ShoppingSearchCriteriaInput;
import md0.lr2;
import md0.uq4;
import md0.vr0;
import md0.xh1;
import md0.xx1;
import md0.xz3;
import okhttp3.HttpUrl;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import s30.TripsChangeSaveItemState;
import s30.TripsView;
import s72.C68042r;
import tc2.C72096b;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUsable;
import tz2.InterfaceC74590v;
import uz2.EGError;
import vj0.InterfaceC77835d;
import vr2.SponsoredContentAdData;
import vz2.AbstractC78634e;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: ProductSearchResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ±\u00022\u00020\u0001:\u0002±\u0002B¿\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002002\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J-\u0010=\u001a\u0002002\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u0002002\u0006\u0010?\u001a\u00020;2\b\b\u0002\u0010@\u001a\u000203H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u0002002\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u000200H\u0002¢\u0006\u0004\bG\u00102J\u0017\u0010J\u001a\u0002002\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020CH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u000200H\u0002¢\u0006\u0004\bN\u00102J\u0019\u0010Q\u001a\u0002002\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u0002002\u0006\u0010S\u001a\u000203H\u0002¢\u0006\u0004\bT\u00106J\u0017\u0010V\u001a\u0002002\u0006\u0010U\u001a\u000203H\u0002¢\u0006\u0004\bV\u00106J\u0017\u0010Y\u001a\u0002002\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u000200H\u0002¢\u0006\u0004\b[\u00102J\u0017\u0010^\u001a\u0002002\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010c\u001a\u00020b2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u0002002\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u0002002\u0006\u0010i\u001a\u000203H\u0002¢\u0006\u0004\bj\u00106J\u000f\u0010k\u001a\u000200H\u0002¢\u0006\u0004\bk\u00102J\u0017\u0010m\u001a\u00020b2\u0006\u0010a\u001a\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ\u0019\u0010q\u001a\u00020b2\b\u0010p\u001a\u0004\u0018\u00010oH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010u\u001a\u0002002\u0006\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u0002002\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u000200H\u0002¢\u0006\u0004\b{\u00102J\u0017\u0010|\u001a\u00020b2\u0006\u0010a\u001a\u00020lH\u0002¢\u0006\u0004\b|\u0010nJ\u000f\u0010}\u001a\u000200H\u0002¢\u0006\u0004\b}\u00102J\u001a\u0010\u0080\u0001\u001a\u0002002\u0006\u0010\u007f\u001a\u00020~H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u0002002\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J%\u0010\u0087\u0001\u001a\u00020b2\u0006\u0010p\u001a\u00020o2\t\b\u0002\u0010\u0086\u0001\u001a\u00020oH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J2\u0010\u008d\u0001\u001a\u00020b2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010o2\u0013\b\u0002\u0010\u008c\u0001\u001a\f\u0012\u0005\u0012\u00030\u008b\u0001\u0018\u00010\u008a\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J0\u0010\u0092\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020o0\u0091\u00010\u008a\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001b\u0010\u0095\u0001\u001a\u0002002\u0007\u0010a\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001b\u0010\u0097\u0001\u001a\u0002002\u0007\u0010a\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0096\u0001J\u001b\u0010\u0098\u0001\u001a\u0002002\u0007\u0010a\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0096\u0001J\u001b\u0010\u009a\u0001\u001a\u0002032\u0007\u0010\u0099\u0001\u001a\u00020oH\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J%\u0010\u009e\u0001\u001a\u0002032\u0011\u0010\u009d\u0001\u001a\f\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u008a\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001e\u0010¢\u0001\u001a\u0002002\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0012\u0010¤\u0001\u001a\u000203H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0012\u0010¦\u0001\u001a\u000203H\u0002¢\u0006\u0006\b¦\u0001\u0010¥\u0001J\u0012\u0010§\u0001\u001a\u000203H\u0002¢\u0006\u0006\b§\u0001\u0010¥\u0001J\u0011\u0010¨\u0001\u001a\u000200H\u0002¢\u0006\u0005\b¨\u0001\u00102J2\u0010¬\u0001\u001a\u00020b2\n\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00012\u0012\b\u0002\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u00020o\u0018\u00010\u008a\u0001H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001c\u0010°\u0001\u001a\u0002002\b\u0010¯\u0001\u001a\u00030®\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J$\u0010µ\u0001\u001a\u0002002\b\u0010²\u0001\u001a\u00030\u008f\u00012\b\u0010´\u0001\u001a\u00030³\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001J%\u0010º\u0001\u001a\u0002002\b\u0010¸\u0001\u001a\u00030·\u00012\t\b\u0002\u0010¹\u0001\u001a\u000203¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0010\u0010¼\u0001\u001a\u00020\u001e¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0019\u0010¿\u0001\u001a\u00020b2\u0007\u0010f\u001a\u00030¾\u0001¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001f\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u00012\b\u0010²\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001d\u0010Å\u0001\u001a\u00030Ä\u00012\b\u0010²\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001c\u0010Ç\u0001\u001a\u00020o2\b\u0010²\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001c\u0010É\u0001\u001a\u0004\u0018\u00010b2\u0006\u0010\u007f\u001a\u00020~H\u0007¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0010\u0010Ë\u0001\u001a\u000203¢\u0006\u0006\bË\u0001\u0010¥\u0001J$\u0010Î\u0001\u001a\u00030Í\u00012\u0007\u0010Ì\u0001\u001a\u00020C2\b\u0010²\u0001\u001a\u00030\u008f\u0001¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0011\u0010Ð\u0001\u001a\u000200H\u0014¢\u0006\u0005\bÐ\u0001\u00102R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ñ\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Ò\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ó\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Ô\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Õ\u0001R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\u000f\n\u0005\b\u0012\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\u000f\n\u0005\b\u0015\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010Ü\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010Ý\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010Þ\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010ß\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010à\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010á\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010â\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010ã\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010ä\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010å\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010æ\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010ç\u0001R\u001a\u0010´\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0001\u0010è\u0001R\u001a\u0010²\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010é\u0001R!\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030ê\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u0019\u0010í\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u001f\u0010ñ\u0001\u001a\n\u0012\u0005\u0012\u00030ð\u00010ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001f\u0010ô\u0001\u001a\n\u0012\u0005\u0012\u00030ó\u00010ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010ò\u0001R$\u0010ö\u0001\u001a\n\u0012\u0005\u0012\u00030ó\u00010õ\u00018\u0006¢\u0006\u0010\n\u0006\bö\u0001\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001R\u0019\u0010ú\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010î\u0001R\u001e\u0010û\u0001\u001a\t\u0012\u0004\u0012\u00020H0ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ò\u0001R \u0010ü\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00110ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ò\u0001R\u001f\u0010þ\u0001\u001a\n\u0012\u0005\u0012\u00030ý\u00010ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ò\u0001R\u001f\u0010\u0080\u0002\u001a\n\u0012\u0005\u0012\u00030ÿ\u00010ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010ò\u0001R\u001e\u0010\u0081\u0002\u001a\t\u0012\u0004\u0012\u00020W0ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010ò\u0001R\u001e\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u0002030ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010ò\u0001R\u001e\u0010\u0083\u0002\u001a\t\u0012\u0004\u0012\u0002030ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010ò\u0001R!\u0010\u0084\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010 \u00010ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0002\u0010ò\u0001R\u0018\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001e\u0010\u0088\u0002\u001a\t\u0012\u0004\u0012\u0002030ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010ò\u0001R \u0010\u0089\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010o0ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010ò\u0001R \u0010\u008a\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010o0ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010ò\u0001R\u0019\u0010\u008b\u0002\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010î\u0001R\u001c\u0010\u008d\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0019\u0010\u008f\u0002\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010î\u0001R\u0016\u0010\u0091\u0002\u001a\u00020C8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0002\u0010MR\u0017\u0010\u0094\u0002\u001a\u00020;8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001c\u0010\u0096\u0002\u001a\n\u0012\u0005\u0012\u00030ð\u00010õ\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0002\u0010ù\u0001R\u001b\u0010\u0098\u0002\u001a\t\u0012\u0004\u0012\u00020H0õ\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010ù\u0001R\u001d\u0010\u009a\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00110õ\u00018F¢\u0006\b\u001a\u0006\b\u0099\u0002\u0010ù\u0001R\u001c\u0010\u009c\u0002\u001a\n\u0012\u0005\u0012\u00030ý\u00010õ\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010ù\u0001R\u001c\u0010\u009e\u0002\u001a\n\u0012\u0005\u0012\u00030ÿ\u00010õ\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0002\u0010ù\u0001R\u001b\u0010 \u0002\u001a\t\u0012\u0004\u0012\u00020W0õ\u00018F¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010ù\u0001R\u001b\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u0002030õ\u00018F¢\u0006\b\u001a\u0006\b¡\u0002\u0010ù\u0001R\u001b\u0010¤\u0002\u001a\t\u0012\u0004\u0012\u0002030õ\u00018F¢\u0006\b\u001a\u0006\b£\u0002\u0010ù\u0001R\u001e\u0010¦\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010 \u00010õ\u00018F¢\u0006\b\u001a\u0006\b¥\u0002\u0010ù\u0001R\u001b\u0010¨\u0002\u001a\t\u0012\u0004\u0012\u0002030õ\u00018F¢\u0006\b\u001a\u0006\b§\u0002\u0010ù\u0001R\u001d\u0010ª\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010o0õ\u00018F¢\u0006\b\u001a\u0006\b©\u0002\u0010ù\u0001R\u001d\u0010¬\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010o0õ\u00018F¢\u0006\b\u001a\u0006\b«\u0002\u0010ù\u0001R\u0015\u0010°\u0002\u001a\u00030\u00ad\u00028F¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002¨\u0006²\u0002"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "searchResultsKeyComponentsProvider", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "shoppingDeepLinkHandler", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "templateProvider", "Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "componentManager", "Lcom/expedia/survey/ShoppingSurveyHandler;", "shoppingSurveyHandler", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaidProvider", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "firebaseCrashlyticsLogger", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "privacyTrackingAllowedProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "stringProvider", "Ltz2/v;", "tracker", "Lvj0/d;", "signalProvider", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Ltj0/c0;Lcom/expedia/keyComponents/KeyComponentsProvider;Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/template/ShoppingTemplateProvider;Lcom/expedia/template/ShoppingComponentManager;Lcom/expedia/survey/ShoppingSurveyHandler;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;Ltz2/v;Lvj0/d;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "", "fetchTemplate", "()V", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "toggleShopWithPoints", "(Z)V", "Lcom/expedia/android/maps/api/EGLatLng;", "center", "Lcom/expedia/android/maps/api/Bounds;", "bounds", "Lcom/expedia/data/UniversalFilterParams;", "filterParams", "doSearchArea", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;Lcom/expedia/data/UniversalFilterParams;)V", "newFilterParams", "forceSearch", "updateUniversalFilterParams", "(Lcom/expedia/data/UniversalFilterParams;Z)V", "Lcom/expedia/data/UniversalSearchParams;", "newSearchParams", "updateUniversalSearchParams", "(Lcom/expedia/data/UniversalSearchParams;)V", "updateInputParams", "Ldr2/d;", "onFilterPill", "updateFilterPill", "(Ldr2/d;)V", "getUniversalSearchParamsWithPoints", "()Lcom/expedia/data/UniversalSearchParams;", "initPrivacyTrackingState", "Lcom/expedia/data/UniversalStateError;", "searchResultsError", "setSearchResultsError", "(Lcom/expedia/data/UniversalStateError;)V", "isEmpty", "setEmptySearchResults", "isCollapse", "setLodgingPlaybackMode", "", "startingIndex", "fetchNextPage", "(I)V", "resetPaginationParams", "Lmd0/ge3;", "serverFilterCriteria", "updateServerSentParams", "(Lmd0/ge3;)V", "Lae2/h;", "interaction", "Lcom/expedia/navigation/ShoppingNavAction;", "onMapInteraction", "(Lae2/h;)Lcom/expedia/navigation/ShoppingNavAction;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ErrorEvent;", "action", "handleError", "(Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ErrorEvent;)V", "showMap", "navigateToMapOrList", "trackViewInit", "Lcd2/j1;", "onListInteraction", "(Lcd2/j1;)Lcom/expedia/navigation/ShoppingNavAction;", "", "urlString", "onRegionSearchDestinationClick", "(Ljava/lang/String;)Lcom/expedia/navigation/ShoppingNavAction;", "Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;", "exception", "logPrefetchIncompleteErrorToCrashlytics", "(Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;)V", "Lcd2/j1$e0;", "surveyType", "triggerCarsSurveyIfEligible", "(Lcd2/j1$e0;)V", "trackViewUsable", "handleCardClick", "showLodgingSearchFormDateSelector", "Lvr2/a;", "adData", "fireRenderBeacon", "(Lvr2/a;)V", "Lcd2/k;", "lodgingCardData", "fireTravelAdClickBeacon", "(Lcd2/k;)V", "linkTarget", "getNavigationActionForUri", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/navigation/ShoppingNavAction;", "interactionUrl", "", "Lke/c2;", "hotelImageItems", "handleNavigationToProductDetails", "(Ljava/lang/String;Ljava/util/List;)Lcom/expedia/navigation/ShoppingNavAction;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "lob", "Lkotlin/Pair;", "createSurveyProperties", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ljava/util/List;", "Lcd2/j1$q;", "handleCarInvokeFunction", "(Lcd2/j1$q;)V", "handleHotelInvokeFunction", "onInvokeFunction", "uriString", "isSignInOrSignUp", "(Ljava/lang/String;)Z", "Luz2/b;", "errors", "isSearchResultsEmpty", "(Ljava/util/List;)Z", "Lkb2/k2;", "tripsViewData", "handleTripsSaveItemDataChange", "(Lkb2/k2;)V", "searchIsNotRegionBlocked", "()Z", "searchIsNotDatelessVrbo", "searchIsNotFromRecentSearches", "updateShowUSFTCLoadingScreenState", "Lke/x1;", "httpURI", "clickBeacons", "onAlternateDestinationCardClick", "(Lke/x1;Ljava/util/List;)Lcom/expedia/navigation/ShoppingNavAction;", "Ljo/c3;", "discoveryClientSideAnalytics", "onTravelAdsCarouselRenderAndCardShow", "(Ljo/c3;)V", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/data/ShoppingStore;", "shoppingStore", "init", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lcom/expedia/data/ShoppingStore;)V", "Lokhttp3/HttpUrl;", "url", "isInternalDeepLink", "extractAndStoreParamsFromUrl", "(Lokhttp3/HttpUrl;Z)V", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "onProductSearchResultsAction", "(Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;)Lcom/expedia/navigation/ShoppingNavAction;", "Lcom/expedia/performance/tracker/model/ScreenId;", "getScreenId", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lcom/expedia/performance/tracker/model/ScreenId;", "Lke/l;", "getLandingEvent", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lke/l;", "getLineOfBusinessEventString", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ljava/lang/String;", "onSponsoredAdClick", "(Lvr2/a;)Lcom/expedia/navigation/ShoppingNavAction;", "isOneKeyEnabled", "searchParams", "Ltp1/w0;", "getOneKeyBannerInput", "(Lcom/expedia/data/UniversalSearchParams;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Ltp1/w0;", "onCleared", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ltj0/c0;", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/template/ShoppingTemplateProvider;", "getTemplateProvider", "()Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingComponentManager;", "getComponentManager", "()Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/survey/ShoppingSurveyHandler;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "Ltz2/v;", "Lvj0/d;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/data/ShoppingStore;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Lcom/expedia/data/CountValue;", "paginationParams", "Ljava/util/List;", "isSearchEntryFromRecentSearch", "Z", "Law3/e0;", "Lcom/expedia/productsearchresults/data/UniversalPropertiesInputState;", "_inputParams", "Law3/e0;", "Lcom/expedia/productsearchresults/data/UniversalPropertiesState;", "_propertiesState", "Law3/s0;", "propertiesState", "Law3/s0;", "getPropertiesState", "()Law3/s0;", "isRetry", "_filterButtonAction", "_templateState", "Lcom/expedia/productsearchresults/presentation/ViewType;", "_currentScreen", "Lcom/expedia/productsearchresults/presentation/SortAndFilterState;", "_sortAndFilterState", "_mapCardHeightState", "_collapsePlaybackState", "_saveTripLoadingState", "_tripsViewDataState", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "_userLoginStateChanged", "_title", "_subtitle", "hasInitBeenCalled", "Lcom/expedia/keyComponents/ScreenData;", "screenData", "Lcom/expedia/keyComponents/ScreenData;", "appOpenedFromDeepLink", "getCurrentSearchParams", "currentSearchParams", "getCurrentFilterParams", "()Lcom/expedia/data/UniversalFilterParams;", "currentFilterParams", "getInputParams", "inputParams", "getFilterPillAction", "filterPillAction", "getTemplateState", "templateState", "getCurrentScreen", "currentScreen", "getSortAndFilterState", "sortAndFilterState", "getMapCardHeightState", "mapCardHeightState", "getCollapsePlaybackState", "collapsePlaybackState", "getSaveTripLoadingState", "saveTripLoadingState", "getTripsViewDataState", "tripsViewDataState", "getUserLoginStateChanged", "userLoginStateChanged", "getTitle", "title", "getSubtitle", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lbk0/d;", "getViewMetadata", "()Lbk0/d;", "viewMetadata", "Companion", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductSearchResultsViewModel extends AbstractC4086d1 {

    @NotNull
    public static final String DEEPLINK_VALUE = "deeplink";

    @NotNull
    private final InterfaceC5597e0<Boolean> _collapsePlaybackState;

    @NotNull
    private final InterfaceC5597e0<ViewType> _currentScreen;

    @NotNull
    private final InterfaceC5597e0<OnFilterPill> _filterButtonAction;

    @NotNull
    private final InterfaceC5597e0<UniversalPropertiesInputState> _inputParams;

    @NotNull
    private final InterfaceC5597e0<Integer> _mapCardHeightState;

    @NotNull
    private final InterfaceC5597e0<UniversalPropertiesState> _propertiesState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _saveTripLoadingState;

    @NotNull
    private final InterfaceC5597e0<SortAndFilterState> _sortAndFilterState;

    @NotNull
    private final InterfaceC5597e0<String> _subtitle;

    @NotNull
    private final InterfaceC5597e0<ShoppingScreenTemplateState.SearchResultsTemplateState> _templateState;

    @NotNull
    private final InterfaceC5597e0<String> _title;

    @NotNull
    private final InterfaceC5597e0<TripsViewData> _tripsViewDataState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _userLoginStateChanged;
    private boolean appOpenedFromDeepLink;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final ShoppingComponentManager<SearchResultsComponent> componentManager;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final ProductFlavourFeatureConfig featureConfig;

    @NotNull
    private final FirebaseCrashlyticsLogger firebaseCrashlyticsLogger;
    private boolean hasInitBeenCalled;
    private boolean isRetry;
    private boolean isSearchEntryFromRecentSearch;
    private LineOfBusiness lineOfBusiness;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private List<CountValue> paginationParams;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider;

    @NotNull
    private final InterfaceC5625s0<UniversalPropertiesState> propertiesState;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;
    private ScreenData screenData;

    @NotNull
    private final KeyComponentsProvider searchResultsKeyComponentsProvider;

    @NotNull
    private final ShoppingDeepLinkHandler shoppingDeepLinkHandler;
    private ShoppingStore shoppingStore;

    @NotNull
    private final ShoppingSurveyHandler shoppingSurveyHandler;

    @NotNull
    private final InterfaceC77835d signalProvider;

    @NotNull
    private final StringProvider stringProvider;

    @NotNull
    private final ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> templateProvider;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final InterfaceC74590v tracker;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final UserState userState;
    public static final int $stable = 8;

    /* compiled from: ProductSearchResultsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: ProductSearchResultsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1", m123675f = "ProductSearchResultsViewModel.kt", m123676l = {234}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1 */
    public static final class C174391 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C174391(Continuation<? super C174391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductSearchResultsViewModel.this.new C174391(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> templateProvider = ProductSearchResultsViewModel.this.getTemplateProvider();
                LineOfBusiness lineOfBusiness = ProductSearchResultsViewModel.this.lineOfBusiness;
                if (lineOfBusiness == null) {
                    Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
                    lineOfBusiness = null;
                }
                final InterfaceC5604i<TemplateState> offlineTemplateState = templateProvider.getOfflineTemplateState(lineOfBusiness, new ProductIdentifierInput("", null, null, null, null, xh1.f206135q, 30, null), "");
                final InterfaceC5604i<Object> interfaceC5604i = new InterfaceC5604i<Object>() { // from class: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1$2", m123675f = "ProductSearchResultsViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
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

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.productsearchresults.presentation.C17435x77142d7f.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1$2$1 r0 = (com.expedia.productsearchresults.presentation.C17435x77142d7f.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1$2$1 r0 = new com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$filterIsInstance$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L43
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r4 = r4.$this_unsafeFlow
                                boolean r6 = r5 instanceof com.p063eg.android.core.template.models.TemplateState.Loaded
                                if (r6 == 0) goto L43
                                r0.label = r3
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L43
                                return r1
                            L43:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.productsearchresults.presentation.C17435x77142d7f.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super Object> interfaceC5606j, Continuation continuation) {
                        Object objCollect = offlineTemplateState.collect(new AnonymousClass2(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                final ProductSearchResultsViewModel productSearchResultsViewModel = ProductSearchResultsViewModel.this;
                InterfaceC5604i<ShoppingScreenTemplateState.SearchResultsTemplateState> interfaceC5604i2 = new InterfaceC5604i<ShoppingScreenTemplateState.SearchResultsTemplateState>() { // from class: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                        final /* synthetic */ ProductSearchResultsViewModel this$0;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1$2", m123675f = "ProductSearchResultsViewModel.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j, ProductSearchResultsViewModel productSearchResultsViewModel) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.this$0 = productSearchResultsViewModel;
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
                                boolean r0 = r6 instanceof com.expedia.productsearchresults.presentation.C17436x3f7d21ce.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.productsearchresults.presentation.C17436x3f7d21ce.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel$fetchTemplate$1$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L4f
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r6 = r4.$this_unsafeFlow
                                com.eg.android.core.template.models.TemplateState$Loaded r5 = (com.p063eg.android.core.template.models.TemplateState.Loaded) r5
                                com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel r4 = r4.this$0
                                com.expedia.template.ShoppingTemplateProvider r4 = r4.getTemplateProvider()
                                com.eg.android.core.template.models.TemplateResponse r5 = r5.getResponse()
                                com.expedia.template.ShoppingScreenTemplateState r4 = r4.getScreenTemplateState(r5)
                                r0.label = r3
                                java.lang.Object r4 = r6.emit(r4, r0)
                                if (r4 != r1) goto L4f
                                return r1
                            L4f:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.productsearchresults.presentation.C17436x3f7d21ce.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super ShoppingScreenTemplateState.SearchResultsTemplateState> interfaceC5606j, Continuation continuation) {
                        Object objCollect = interfaceC5604i.collect(new AnonymousClass2(interfaceC5606j, productSearchResultsViewModel), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                InterfaceC5597e0 interfaceC5597e0 = ProductSearchResultsViewModel.this._templateState;
                this.label = 1;
                if (interfaceC5604i2.collect(interfaceC5597e0, this) == objM68194g) {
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
            return ((C174391) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductSearchResultsViewModel(@NotNull TnLEvaluator tnlEvaluator, @NotNull IBaseUserStateManager userStateManager, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull KeyComponentsProvider searchResultsKeyComponentsProvider, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> templateProvider, @NotNull ShoppingComponentManager<SearchResultsComponent> componentManager, @NotNull ShoppingSurveyHandler shoppingSurveyHandler, @NotNull BrandNameSource brandNameSource, @NotNull UserState userState, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, @NotNull StringProvider stringProvider, @NotNull InterfaceC74590v tracker, @NotNull InterfaceC77835d signalProvider, @NotNull ProductFlavourFeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(searchResultsKeyComponentsProvider, "searchResultsKeyComponentsProvider");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(templateProvider, "templateProvider");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        Intrinsics.checkNotNullParameter(shoppingSurveyHandler, "shoppingSurveyHandler");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "firebaseCrashlyticsLogger");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(privacyTrackingAllowedProvider, "privacyTrackingAllowedProvider");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.tnlEvaluator = tnlEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.searchResultsKeyComponentsProvider = searchResultsKeyComponentsProvider;
        this.shoppingDeepLinkHandler = shoppingDeepLinkHandler;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.templateProvider = templateProvider;
        this.componentManager = componentManager;
        this.shoppingSurveyHandler = shoppingSurveyHandler;
        this.brandNameSource = brandNameSource;
        this.userState = userState;
        this.duaidProvider = duaidProvider;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.firebaseCrashlyticsLogger = firebaseCrashlyticsLogger;
        this.pointOfSaleSource = pointOfSaleSource;
        this.privacyTrackingAllowedProvider = privacyTrackingAllowedProvider;
        this.stringProvider = stringProvider;
        this.tracker = tracker;
        this.signalProvider = signalProvider;
        this.featureConfig = featureConfig;
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0M25784a = C5629u0.m25784a(new UniversalPropertiesState(null, false, false, false, null, null, 63, null));
        this._propertiesState = interfaceC5597e0M25784a;
        this.propertiesState = C5608k.m25678b(interfaceC5597e0M25784a);
        this._templateState = C5629u0.m25784a(null);
        this._currentScreen = C5629u0.m25784a(ViewType.SRP);
        this._mapCardHeightState = C5629u0.m25784a(0);
        this._collapsePlaybackState = C5629u0.m25784a(Boolean.TRUE);
        this._saveTripLoadingState = C5629u0.m25784a(Boolean.FALSE);
        this._tripsViewDataState = C5629u0.m25784a(null);
        this._title = C5629u0.m25784a(null);
        this._subtitle = C5629u0.m25784a(null);
        this.paginationParams = C41063f.m123530q(new CountValue(Constants.HOTEL_RESULTS_SIZE_PARAM, 100), new CountValue(Constants.HOTEL_RESULTS_STARTING_INDEX_PARAM, 0));
        Object[] objArr = null == true ? 1 : 0;
        Object[] objArr2 = null == true ? 1 : 0;
        this._inputParams = C5629u0.m25784a(new UniversalPropertiesInputState(new UniversalSearchParams(null, null, objArr, objArr2, 0, null, false, null, SuggestionResultType.REGION, null), this.paginationParams, AbstractC78634e.b.f322201b));
        this._filterButtonAction = C5629u0.m25784a(new OnFilterPill(false, null == true ? 1 : 0, null == true ? 1 : 0, 6, null));
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this._sortAndFilterState = C5629u0.m25784a(new SortAndFilterState(true, false, false));
        this._userLoginStateChanged = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean state) {
                Intrinsics.checkNotNullParameter(state, "state");
                ProductSearchResultsViewModel.this._userLoginStateChanged.setValue(state);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    private final List<Pair<String, String>> createSurveyProperties(LineOfBusiness lob) {
        List listM123527n;
        Pair pairM122991a = TuplesKt.m122991a(QualtricsProperty.DUAID.getKey(), this.duaidProvider.getDuaid());
        String key = QualtricsProperty.LOYALTY.getKey();
        String loyaltyTierName = this.userState.getLoyaltyTierName();
        if (loyaltyTierName == null) {
            loyaltyTierName = "";
        }
        Pair pairM122991a2 = TuplesKt.m122991a(key, loyaltyTierName);
        String key2 = QualtricsProperty.LOB.getKey();
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        List listM123530q = C41063f.m123530q(pairM122991a, pairM122991a2, TuplesKt.m122991a(key2, ShareDataKt.toLineOfBusinessDomain(lineOfBusiness).name()));
        if (lob == LineOfBusiness.CARS) {
            Pair pairM122991a3 = TuplesKt.m122991a(QualtricsProperty.ZONE_ID.getKey(), Constants.CARS_SRP_ZONE_ID);
            String key3 = QualtricsProperty.APP.getKey();
            String brandName = this.brandNameSource.getBrandName();
            Locale locale = Locale.ROOT;
            String lowerCase = brandName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Pair pairM122991a4 = TuplesKt.m122991a(key3, lowerCase);
            Pair pairM122991a5 = TuplesKt.m122991a(QualtricsProperty.VIEW.getKey(), Constants.CARS_SRP_VIEW);
            String key4 = QualtricsProperty.SURVEY.getKey();
            String lowerCase2 = this.brandNameSource.getBrandName().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            listM123527n = C41063f.m123530q(pairM122991a3, pairM122991a4, pairM122991a5, TuplesKt.m122991a(key4, C41405k.m130407J(Constants.CARS_SRP_SURVEY, "{brand}", lowerCase2, false, 4, null)));
        } else {
            listM123527n = C41063f.m123527n();
        }
        return CollectionsKt.m123319V0(listM123530q, listM123527n);
    }

    private final void doSearchArea(EGLatLng center, Bounds bounds, UniversalFilterParams filterParams) {
        UniversalSearchParams currentSearchParams = getCurrentSearchParams();
        if (currentSearchParams instanceof LodgingSearchParams) {
            updateUniversalSearchParams(LodgingSearchParamsKt.updateWithMapBounds((LodgingSearchParams) currentSearchParams, center, bounds, filterParams));
        }
    }

    public static /* synthetic */ void doSearchArea$default(ProductSearchResultsViewModel productSearchResultsViewModel, EGLatLng eGLatLng, Bounds bounds, UniversalFilterParams universalFilterParams, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            universalFilterParams = null;
        }
        productSearchResultsViewModel.doSearchArea(eGLatLng, bounds, universalFilterParams);
    }

    public static /* synthetic */ void extractAndStoreParamsFromUrl$default(ProductSearchResultsViewModel productSearchResultsViewModel, HttpUrl httpUrl, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        productSearchResultsViewModel.extractAndStoreParamsFromUrl(httpUrl, z14);
    }

    private final void fetchNextPage(int startingIndex) {
        this.paginationParams = C41063f.m123530q(new CountValue(Constants.HOTEL_RESULTS_SIZE_PARAM, 100), new CountValue(Constants.HOTEL_RESULTS_STARTING_INDEX_PARAM, startingIndex));
        updateInputParams();
    }

    private final void fetchTemplate() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C174391(null), 3, null);
    }

    private final void fireRenderBeacon(SponsoredContentAdData adData) {
        List<String> listM245923b = adData.m245923b();
        if (listM245923b != null) {
            Iterator<T> it = listM245923b.iterator();
            while (it.hasNext()) {
                this.mesoEventCollectorDataSource.fireBeacon((String) it.next());
            }
        }
        String strM245928g = adData.getUrl();
        if (strM245928g != null) {
            this.mesoEventCollectorDataSource.fireBeacon(strM245928g);
        }
    }

    private final void fireTravelAdClickBeacon(LodgingCardData lodgingCardData) {
        List<String> listM32364c;
        CardLinkData c7886dM32552i = lodgingCardData.getCardLink();
        if (c7886dM32552i == null || (listM32364c = c7886dM32552i.m32364c()) == null) {
            return;
        }
        Iterator<T> it = listM32364c.iterator();
        while (it.hasNext()) {
            this.mesoEventCollectorDataSource.fireBeacon((String) it.next());
        }
    }

    private final UniversalFilterParams getCurrentFilterParams() {
        ShoppingStore shoppingStore = this.shoppingStore;
        if (shoppingStore == null) {
            Intrinsics.m123828w("shoppingStore");
            shoppingStore = null;
        }
        return shoppingStore.get_universalSearchParams().getFilterParams();
    }

    private final UniversalSearchParams getCurrentSearchParams() {
        ShoppingStore shoppingStore = this.shoppingStore;
        if (shoppingStore == null) {
            Intrinsics.m123828w("shoppingStore");
            shoppingStore = null;
        }
        return shoppingStore.get_universalSearchParams();
    }

    private final ShoppingNavAction getNavigationActionForUri(String urlString, String linkTarget) {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = urlString.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean zM123810e = Intrinsics.m123810e(linkTarget, uq4.f202407h.getRawValue());
        if (Intrinsics.m123810e(urlString, "Edit search")) {
            return ShoppingNavAction.NavigateBack.INSTANCE;
        }
        if (isSignInOrSignUp(urlString)) {
            return new ShoppingNavAction.NavigateToSignInSignUp(urlString);
        }
        if (Constants.HOTEL_INFO_SITE_PATTERN.matcher(lowerCase).find() || Constants.HOB_HOTEL_INFO_SITE_PATTERN.matcher(lowerCase).find()) {
            return handleNavigationToProductDetails$default(this, urlString, null, 2, null);
        }
        return new ShoppingNavAction.NavigateToDeeplink(urlString, false, false, false, zM123810e, 14, null);
    }

    public static /* synthetic */ ShoppingNavAction getNavigationActionForUri$default(ProductSearchResultsViewModel productSearchResultsViewModel, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        return productSearchResultsViewModel.getNavigationActionForUri(str, str2);
    }

    private final UniversalSearchParams getUniversalSearchParamsWithPoints() {
        UniversalSearchParams currentSearchParams = getCurrentSearchParams();
        ShoppingStore shoppingStore = null;
        if (currentSearchParams instanceof CarUniversalSearchParams) {
            CarUniversalSearchParams carUniversalSearchParams = (CarUniversalSearchParams) currentSearchParams;
            ShoppingStore shoppingStore2 = this.shoppingStore;
            if (shoppingStore2 == null) {
                Intrinsics.m123828w("shoppingStore");
            } else {
                shoppingStore = shoppingStore2;
            }
            return carUniversalSearchParams.copy((24575 & 1) != 0 ? carUniversalSearchParams.pickUpSearchTerm : null, (24575 & 2) != 0 ? carUniversalSearchParams.pickUpRegionId : null, (24575 & 4) != 0 ? carUniversalSearchParams.dropOffSearchTerm : null, (24575 & 8) != 0 ? carUniversalSearchParams.dropOffRegionId : null, (24575 & 16) != 0 ? carUniversalSearchParams.pickUpDate : null, (24575 & 32) != 0 ? carUniversalSearchParams.dropOffDate : null, (24575 & 64) != 0 ? carUniversalSearchParams.pickUpTime : null, (24575 & 128) != 0 ? carUniversalSearchParams.dropOffTime : null, (24575 & 256) != 0 ? carUniversalSearchParams.driverAge : null, (24575 & 512) != 0 ? carUniversalSearchParams.ageInRange : null, (24575 & 1024) != 0 ? carUniversalSearchParams.carOfferToken : null, (24575 & 2048) != 0 ? carUniversalSearchParams.adults : 0, (24575 & 4096) != 0 ? carUniversalSearchParams.children : null, (24575 & Segment.SIZE) != 0 ? carUniversalSearchParams.shopWithPoints : shoppingStore.getShopWithPoints(), (24575 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? carUniversalSearchParams.filterParams : null);
        }
        if (!(currentSearchParams instanceof LodgingSearchParams)) {
            return currentSearchParams;
        }
        LodgingSearchParams lodgingSearchParams = (LodgingSearchParams) currentSearchParams;
        ShoppingStore shoppingStore3 = this.shoppingStore;
        if (shoppingStore3 == null) {
            Intrinsics.m123828w("shoppingStore");
        } else {
            shoppingStore = shoppingStore3;
        }
        return LodgingSearchParams.copy$default(lodgingSearchParams, null, null, null, null, 0, null, shoppingStore.getShopWithPoints(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388543, null);
    }

    private final void handleCarInvokeFunction(AbstractC7918j1.q interaction) {
        if (Intrinsics.m123810e(interaction.getActionName(), "seeAllCars")) {
            resetPaginationParams();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(getCurrentFilterParams().getSelections());
            List<LodgingCard.KeyValueParam> listM32512b = interaction.m32512b();
            if (listM32512b != null) {
                for (LodgingCard.KeyValueParam a0Var : listM32512b) {
                    CarSearchParamsMapperKt.addSelectedValue(arrayList, a0Var.getShoppingBasicFunctionParamsPair().getKey(), a0Var.getShoppingBasicFunctionParamsPair().getValue());
                }
            }
            updateUniversalFilterParams$default(this, UniversalFilterParams.copy$default(getCurrentFilterParams(), null, null, null, arrayList, 7, null), false, 2, null);
            navigateToMapOrList(false);
        }
    }

    private final ShoppingNavAction handleCardClick(AbstractC7918j1 interaction) {
        LodgingCardData c7921kM32494a;
        Resource c7941o1M32363b;
        C72096b c72096bM32487a;
        List<String> listM32364c;
        boolean z14 = interaction instanceof AbstractC7918j1.e;
        String strM32603a = null;
        AbstractC7918j1.e eVar = z14 ? (AbstractC7918j1.e) interaction : null;
        if (eVar == null || (c7921kM32494a = eVar.getData()) == null) {
            AbstractC7918j1.g0 g0Var = interaction instanceof AbstractC7918j1.g0 ? (AbstractC7918j1.g0) interaction : null;
            if (g0Var == null) {
                return ShoppingNavAction.NavigateNoAction.INSTANCE;
            }
            c7921kM32494a = g0Var.getData();
        }
        CardLinkData c7886dM32552i = c7921kM32494a.getCardLink();
        if (c7886dM32552i != null && (listM32364c = c7886dM32552i.m32364c()) != null) {
            Iterator<T> it = listM32364c.iterator();
            while (it.hasNext()) {
                this.mesoEventCollectorDataSource.fireBeacon((String) it.next());
            }
        }
        AbstractC7918j1.e eVar2 = z14 ? (AbstractC7918j1.e) interaction : null;
        if (eVar2 != null && (c72096bM32487a = eVar2.getAnalyticsData()) != null) {
            c72096bM32487a.m224968d(this.tracker);
        }
        String strM32544J = c7921kM32494a.getUrl();
        if (strM32544J == null) {
            CardLinkData c7886dM32552i2 = c7921kM32494a.getCardLink();
            if (c7886dM32552i2 != null && (c7941o1M32363b = c7886dM32552i2.getResource()) != null) {
                strM32603a = c7941o1M32363b.getValue();
            }
        } else {
            strM32603a = strM32544J;
        }
        return handleNavigationToProductDetails(strM32603a, c7921kM32494a.m32562s());
    }

    private final void handleError(ProductSearchResultsAction.ErrorEvent action) {
        if (isSearchResultsEmpty(action.getErrors())) {
            if (this._propertiesState.getValue().isEmptySearchResults()) {
                setEmptySearchResults(false);
                return;
            } else {
                setEmptySearchResults(true);
                return;
            }
        }
        if (this._propertiesState.getValue().getProductSearchResultsError() == null && !this.isRetry) {
            setSearchResultsError(action.getThrowable() instanceof ApolloHttpException ? UniversalStateError.NoConnectionError.INSTANCE : UniversalStateError.ServerError.INSTANCE);
        }
        this.isRetry = false;
    }

    private final void handleHotelInvokeFunction(AbstractC7918j1.q interaction) {
        if (Intrinsics.m123810e(interaction.getActionName(), OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(getCurrentFilterParams().getSelections());
            List<LodgingCard.KeyValueParam> listM32512b = interaction.m32512b();
            if (listM32512b != null) {
                for (LodgingCard.KeyValueParam a0Var : listM32512b) {
                    arrayList.add(new SelectedValue(a0Var.getShoppingBasicFunctionParamsPair().getKey(), a0Var.getShoppingBasicFunctionParamsPair().getValue()));
                }
            }
            updateUniversalFilterParams$default(this, UniversalFilterParams.copy$default(getCurrentFilterParams(), null, null, null, arrayList, 7, null), false, 2, null);
        }
    }

    private final ShoppingNavAction handleNavigationToProductDetails(String interactionUrl, List<Image> hotelImageItems) {
        Image c40140c2;
        if (interactionUrl == null) {
            return ShoppingNavAction.NavigateNoAction.INSTANCE;
        }
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        String strM120543g = null;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        boolean z14 = lineOfBusiness == LineOfBusiness.HOTELS;
        if (hotelImageItems != null && (c40140c2 = (Image) CollectionsKt.m123365x0(hotelImageItems, 0)) != null) {
            strM120543g = c40140c2.m120543g();
        }
        return new ShoppingNavAction.NavigateToProductDetails(z14, interactionUrl, strM120543g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShoppingNavAction handleNavigationToProductDetails$default(ProductSearchResultsViewModel productSearchResultsViewModel, String str, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        return productSearchResultsViewModel.handleNavigationToProductDetails(str, list);
    }

    private final void handleTripsSaveItemDataChange(TripsViewData tripsViewData) {
        List<TripsView.TripsSideEffect> listM116741d;
        TripsView.TripsSideEffect iVar;
        TripsChangeSaveItemState c67564o4M211558a;
        if ((tripsViewData != null ? tripsViewData.getStatus() : null) != xz3.f206464h || (listM116741d = tripsViewData.m116741d()) == null || (iVar = (TripsView.TripsSideEffect) CollectionsKt.firstOrNull(listM116741d)) == null || (c67564o4M211558a = iVar.getTripsChangeSaveItemState()) == null) {
            return;
        }
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0 = this._propertiesState;
        interfaceC5597e0.setValue(UniversalPropertiesState.copy$default(interfaceC5597e0.getValue(), null, false, false, false, null, c67564o4M211558a, 31, null));
    }

    private final void initPrivacyTrackingState() {
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0 = this._propertiesState;
        UniversalPropertiesState value = interfaceC5597e0.getValue();
        boolean z14 = false;
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlEvaluator, TnLMVTValue.MESO_CONSENT_TRACKING_VARIANT1, false, 2, null) && this.privacyTrackingAllowedProvider.getIsAllowed()) {
            z14 = true;
        }
        interfaceC5597e0.setValue(UniversalPropertiesState.copy$default(value, null, false, z14, false, null, null, 59, null));
    }

    private final boolean isSearchResultsEmpty(List<EGError> errors) {
        if (errors == null) {
            return false;
        }
        List<EGError> list = errors;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object obj = ((EGError) it.next()).m240747a().get(GraphQLAction.JSON_PROPERTY_EXTENSIONS);
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                Object obj2 = map.get("event");
                Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
                if (map2 == null) {
                    continue;
                } else {
                    Object obj3 = map2.get("name");
                    String str = obj3 instanceof String ? (String) obj3 : null;
                    if (Intrinsics.m123810e(str, "PropertySearchOverFilteredForAppsEvent") || Intrinsics.m123810e(str, "PropertySearchNoResultsEvent")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final boolean isSignInOrSignUp(String uriString) {
        return StringsKt.m130301U(uriString, "/signin", false, 2, null) || StringsKt.m130301U(uriString, "/login", false, 2, null) || StringsKt.m130301U(uriString, "/signup", false, 2, null) || StringsKt.m130301U(uriString, "/createaccount", false, 2, null);
    }

    private final void logPrefetchIncompleteErrorToCrashlytics(PropertyListingPrefetchIncompleteException exception) {
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.firebaseCrashlyticsLogger;
        String strM36587a = exception.getAppName();
        if (strM36587a == null) {
            strM36587a = "";
        }
        firebaseCrashlyticsLogger.setCustomKey("appName", strM36587a);
        String strM36588b = exception.getCom.expedia.bookings.utils.Constants.APP_VERSION_COOKIE java.lang.String();
        if (strM36588b == null) {
            strM36588b = "";
        }
        firebaseCrashlyticsLogger.setCustomKey(Constants.APP_VERSION_COOKIE, strM36588b);
        String strM36590d = exception.getDuaid();
        firebaseCrashlyticsLogger.setCustomKey(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, strM36590d != null ? strM36590d : "");
        Throwable thM36589c = exception.getCaused();
        firebaseCrashlyticsLogger.logMessage("PrefetchIncompleteError caused by " + (thM36589c != null ? thM36589c.getMessage() : null));
        firebaseCrashlyticsLogger.logMessage("PrefetchIncompleteError metadata " + exception.getCom.eg.clickstream.serde.Key.METADATA java.lang.String());
        firebaseCrashlyticsLogger.logException(exception);
    }

    private final void navigateToMapOrList(boolean showMap) {
        SortAndFilterState value;
        InterfaceC5597e0<SortAndFilterState> interfaceC5597e0 = this._sortAndFilterState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, SortAndFilterState.copy$default(value, !showMap, false, false, 4, null)));
        this._currentScreen.setValue(showMap ? ViewType.MAP : ViewType.SRP);
        if (showMap) {
            return;
        }
        this._mapCardHeightState.setValue(0);
    }

    private final ShoppingNavAction onAlternateDestinationCardClick(HttpURI httpURI, List<String> clickBeacons) {
        if (clickBeacons != null) {
            Iterator<T> it = clickBeacons.iterator();
            while (it.hasNext()) {
                this.mesoEventCollectorDataSource.fireBeacon((String) it.next());
            }
        }
        if (httpURI == null) {
            return ShoppingNavAction.NavigateNoAction.INSTANCE;
        }
        return new ShoppingNavAction.NavigateToDeeplink(httpURI.toString(), false, false, false, false, 30, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShoppingNavAction onAlternateDestinationCardClick$default(ProductSearchResultsViewModel productSearchResultsViewModel, HttpURI c40261x1, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        return productSearchResultsViewModel.onAlternateDestinationCardClick(c40261x1, list);
    }

    private final void onInvokeFunction(AbstractC7918j1.q interaction) {
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()];
        if (i14 == 1) {
            handleCarInvokeFunction(interaction);
        } else {
            if (i14 != 2) {
                return;
            }
            handleHotelInvokeFunction(interaction);
        }
    }

    private final ShoppingNavAction onListInteraction(AbstractC7918j1 interaction) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        SortAndFilterState value;
        AbstractC35842d abstractC35842dMo104432a;
        ShoppingNavAction.NavigateNoAction navigateNoAction = ShoppingNavAction.NavigateNoAction.INSTANCE;
        if (interaction instanceof AbstractC7918j1.l) {
            AbstractC7918j1.l lVar = (AbstractC7918j1.l) interaction;
            handleError(new ProductSearchResultsAction.ErrorEvent(lVar.getThrowable(), lVar.m32503a()));
            return navigateNoAction;
        }
        if (interaction instanceof AbstractC7918j1.PrefetchIncompleteError) {
            logPrefetchIncompleteErrorToCrashlytics(((AbstractC7918j1.PrefetchIncompleteError) interaction).getException());
            return navigateNoAction;
        }
        if (interaction instanceof AbstractC7918j1.b0) {
            trackViewUsable();
            return navigateNoAction;
        }
        if (interaction instanceof AbstractC7918j1.x) {
            fetchNextPage(((AbstractC7918j1.x) interaction).getStartingIndex());
            return navigateNoAction;
        }
        if (interaction instanceof AbstractC7918j1.e) {
            return handleCardClick(interaction);
        }
        if (interaction instanceof AbstractC7918j1.g0) {
            return handleCardClick(interaction);
        }
        if (interaction instanceof AbstractC7918j1.d) {
            InterfaceC35840b interfaceC35840bM32485a = ((AbstractC7918j1.d) interaction).getButtonAction();
            String strMo107154a = (interfaceC35840bM32485a == null || (abstractC35842dMo104432a = interfaceC35840bM32485a.getResource()) == null) ? null : abstractC35842dMo104432a.getValue();
            if (strMo107154a != null) {
                return getNavigationActionForUri$default(this, strMo107154a, null, 2, null);
            }
        } else {
            if (interaction instanceof AbstractC7918j1.r) {
                InterfaceC35840b interfaceC35840bM32515a = ((AbstractC7918j1.r) interaction).getLinkAction();
                return getNavigationActionForUri(interfaceC35840bM32515a.getResource().getValue(), interfaceC35840bM32515a.getTarget());
            }
            if (interaction instanceof AbstractC7918j1.p0) {
                return ShoppingNavAction.NavigateToProductSearchFilters.INSTANCE;
            }
            if (interaction instanceof AbstractC7918j1.q0) {
                return new ShoppingNavAction.NavigateToLink(((AbstractC7918j1.q0) interaction).getLinkAction().getResource().getValue());
            }
            if (interaction instanceof AbstractC7918j1.t0) {
                toggleShopWithPoints(((AbstractC7918j1.t0) interaction).getPoints() == lr2.f195198h);
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.p) {
                fireRenderBeacon(((AbstractC7918j1.p) interaction).getAdData());
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.r0) {
                this.mesoEventCollectorDataSource.fireBeacon(((AbstractC7918j1.r0) interaction).getUrl());
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.q) {
                onInvokeFunction((AbstractC7918j1.q) interaction);
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.d0) {
                triggerCarsSurveyIfEligible(((AbstractC7918j1.d0) interaction).getSurveyType());
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.c) {
                DiscoveryUILinkAction c37348a9M111657a = ((AbstractC7918j1.c) interaction).getData().getDiscoveryUILinkAction();
                return onAlternateDestinationCardClick(c37348a9M111657a.getResource().getUri().getHttpURI(), c37348a9M111657a.getAnalytics().getDiscoveryClientSideAnalytics().m111748e());
            }
            if (interaction instanceof AbstractC7918j1.u0) {
                DiscoveryUILinkAction c37348a9M111657a2 = ((AbstractC7918j1.u0) interaction).getData().getDiscoveryUILinkAction();
                return onAlternateDestinationCardClick(c37348a9M111657a2.getResource().getUri().getHttpURI(), c37348a9M111657a2.getAnalytics().getDiscoveryClientSideAnalytics().m111748e());
            }
            if (interaction instanceof AbstractC7918j1.u) {
                DiscoveryUILinkAction c37348a9M111657a3 = ((AbstractC7918j1.u) interaction).getData().getDiscoveryUILinkAction();
                return onAlternateDestinationCardClick(c37348a9M111657a3.getResource().getUri().getHttpURI(), c37348a9M111657a3.getAnalytics().getDiscoveryClientSideAnalytics().m111748e());
            }
            if (interaction instanceof AbstractC7918j1.v) {
                DiscoveryStandardLink.Action aVarM32525b = ((AbstractC7918j1.v) interaction).getData();
                return onAlternateDestinationCardClick(aVarM32525b.getResource().getUri().getHttpURI(), aVarM32525b.getAnalytics().getDiscoveryClientSideAnalytics().m111748e());
            }
            if (interaction instanceof AbstractC7918j1.w0) {
                onTravelAdsCarouselRenderAndCardShow(((AbstractC7918j1.w0) interaction).getData());
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.v0) {
                onTravelAdsCarouselRenderAndCardShow(((AbstractC7918j1.v0) interaction).getData());
                return navigateNoAction;
            }
            if (interaction instanceof AbstractC7918j1.a) {
                ShoppingNavAction shoppingNavActionOnSponsoredAdClick = onSponsoredAdClick(((AbstractC7918j1.a) interaction).getAdData());
                if (shoppingNavActionOnSponsoredAdClick != null) {
                    return shoppingNavActionOnSponsoredAdClick;
                }
            } else {
                if (interaction instanceof AbstractC7918j1.i0) {
                    Uri uriM32499a = ((AbstractC7918j1.i0) interaction).getDestinationUri();
                    return onRegionSearchDestinationClick(uriM32499a != null ? uriM32499a.toString() : null);
                }
                if (interaction instanceof AbstractC7918j1.t) {
                    fireTravelAdClickBeacon(((AbstractC7918j1.t) interaction).getData());
                    return navigateNoAction;
                }
                if (interaction instanceof AbstractC7918j1.m) {
                    showLodgingSearchFormDateSelector();
                    return navigateNoAction;
                }
                if (interaction instanceof AbstractC7918j1.b) {
                    InterfaceC5597e0<SortAndFilterState> interfaceC5597e0 = this._sortAndFilterState;
                    do {
                        value = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value, SortAndFilterState.copy$default(value, false, false, false, 3, null)));
                } else if ((interaction instanceof AbstractC7918j1.f0) && (shoppingSearchCriteriaInputM146515a = ((AbstractC7918j1.f0) interaction).m32493a().m146515a()) != null) {
                    updateUniversalFilterParams$default(this, UniversalFilterParamsKt.toUniversalFilterParams(shoppingSearchCriteriaInputM146515a), false, 2, null);
                }
            }
        }
        return navigateNoAction;
    }

    private final ShoppingNavAction onMapInteraction(InterfaceC0701h interaction) {
        SortAndFilterState value;
        ShoppingNavAction.NavigateNoAction navigateNoAction = ShoppingNavAction.NavigateNoAction.INSTANCE;
        if (interaction instanceof InterfaceC0701h.MarkerClicked) {
            this._mapCardHeightState.setValue(Integer.valueOf(((InterfaceC0701h.MarkerClicked) interaction).getHeight()));
            return navigateNoAction;
        }
        if (interaction instanceof InterfaceC0701h.QuickFilterApplied) {
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = ((InterfaceC0701h.QuickFilterApplied) interaction).m2187c().m146515a();
            if (shoppingSearchCriteriaInputM146515a != null) {
                updateUniversalFilterParams$default(this, UniversalFilterParamsKt.toUniversalFilterParams(shoppingSearchCriteriaInputM146515a), false, 2, null);
                return navigateNoAction;
            }
        } else if (interaction instanceof InterfaceC0701h.a) {
            InterfaceC5597e0<SortAndFilterState> interfaceC5597e0 = this._sortAndFilterState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, SortAndFilterState.copy$default(value, false, false, false, 5, null)));
        } else if (!(interaction instanceof InterfaceC0701h.AllFiltersClicked)) {
            if (interaction instanceof InterfaceC0701h.e) {
                this._mapCardHeightState.setValue(0);
                return navigateNoAction;
            }
            if (interaction instanceof InterfaceC0701h.CardInteraction) {
                return onListInteraction(((InterfaceC0701h.CardInteraction) interaction).getCardInteraction());
            }
            if (interaction instanceof InterfaceC0701h.SearchLocationTitle) {
                InterfaceC0701h.SearchLocationTitle jVar = (InterfaceC0701h.SearchLocationTitle) interaction;
                this._title.setValue(jVar.getTitle());
                this._subtitle.setValue(jVar.getSubtitle());
                return navigateNoAction;
            }
            if (interaction instanceof InterfaceC0701h.SearchThisAreaClicked) {
                InterfaceC0701h.SearchThisAreaClicked kVar = (InterfaceC0701h.SearchThisAreaClicked) interaction;
                doSearchArea(kVar.getCenter(), kVar.getBounds(), getCurrentFilterParams());
            }
        }
        return navigateNoAction;
    }

    private final ShoppingNavAction onRegionSearchDestinationClick(String urlString) {
        if (urlString == null) {
            return ShoppingNavAction.NavigateNoAction.INSTANCE;
        }
        return new ShoppingNavAction.NavigateToDeeplink(urlString, false, false, true, true, 6, null);
    }

    private final void onTravelAdsCarouselRenderAndCardShow(DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        if (discoveryClientSideAnalytics.m111748e() != null) {
            List<String> listM111748e = discoveryClientSideAnalytics.m111748e();
            if (listM111748e == null) {
                listM111748e = C41063f.m123527n();
            }
            List<String> list = listM111748e;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.mesoEventCollectorDataSource.fireBeacon((String) it.next());
                arrayList.add(Unit.f159932a);
            }
        }
    }

    private final void resetPaginationParams() {
        this.paginationParams = C41063f.m123530q(new CountValue(Constants.HOTEL_RESULTS_SIZE_PARAM, 100), new CountValue(Constants.HOTEL_RESULTS_STARTING_INDEX_PARAM, 0));
    }

    private final boolean searchIsNotDatelessVrbo() {
        ShoppingStore shoppingStore = this.shoppingStore;
        if (shoppingStore == null) {
            Intrinsics.m123828w("shoppingStore");
            shoppingStore = null;
        }
        return UniversalSearchParamsKt.isDatelessSearch(shoppingStore.get_universalSearchParams()) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.USFTC_VRBO_LOADING_SCREEN, false, 2, null);
    }

    private final boolean searchIsNotFromRecentSearches() {
        return this.isSearchEntryFromRecentSearch && TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.USFTC_NATIVE_LOADING_SCREEN, false, 2, null);
    }

    private final boolean searchIsNotRegionBlocked() {
        ShoppingStore shoppingStore = this.shoppingStore;
        ShoppingStore shoppingStore2 = null;
        if (shoppingStore == null) {
            Intrinsics.m123828w("shoppingStore");
            shoppingStore = null;
        }
        if (shoppingStore.get_universalSearchParams().getDestination().contains(this.stringProvider.fetch(C10001R.string.country_co))) {
            return true;
        }
        ShoppingStore shoppingStore3 = this.shoppingStore;
        if (shoppingStore3 == null) {
            Intrinsics.m123828w("shoppingStore");
        } else {
            shoppingStore2 = shoppingStore3;
        }
        return shoppingStore2.get_universalSearchParams().getDestination().contains(this.stringProvider.fetch(C10001R.string.country_jp));
    }

    private final void setEmptySearchResults(boolean isEmpty) {
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0 = this._propertiesState;
        interfaceC5597e0.setValue(UniversalPropertiesState.copy$default(interfaceC5597e0.getValue(), null, isEmpty, false, false, null, null, 61, null));
    }

    private final void setLodgingPlaybackMode(boolean isCollapse) {
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0 = this._propertiesState;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i14 = 1;
        long j14 = 0;
        interfaceC5597e0.setValue(UniversalPropertiesState.copy$default(interfaceC5597e0.getValue(), null, false, false, false, isCollapse ? new LodgingPlaybackMode.Collapsed(j14, i14, defaultConstructorMarker) : new LodgingPlaybackMode.Expanded(j14, i14, defaultConstructorMarker), null, 47, null));
    }

    private final void setSearchResultsError(UniversalStateError searchResultsError) {
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0 = this._propertiesState;
        interfaceC5597e0.setValue(UniversalPropertiesState.copy$default(interfaceC5597e0.getValue(), searchResultsError, false, false, false, null, null, 62, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLodgingSearchFormDateSelector() {
        int i14 = 2;
        this.signalProvider.publish(new C32735n(new InterfaceC32736o.b(EnumC35392w.f135198f, null, i14, 0 == true ? 1 : 0), 0, i14, 0 == true ? 1 : 0));
    }

    private final void toggleShopWithPoints(boolean shopWithPoints) {
        resetPaginationParams();
        ShoppingStore shoppingStore = this.shoppingStore;
        if (shoppingStore == null) {
            Intrinsics.m123828w("shoppingStore");
            shoppingStore = null;
        }
        shoppingStore.setShopWithPoints(shopWithPoints);
        updateInputParams();
    }

    private final void trackViewInit() {
        KeyComponentsProvider keyComponentsProvider = this.searchResultsKeyComponentsProvider;
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        ScreenData screenDataProvideKeyComponents = keyComponentsProvider.provideKeyComponents(lineOfBusiness, PdpNTTIComponentListTypes.NTTI_LEGACY);
        this.screenData = screenDataProvideKeyComponents;
        if (screenDataProvideKeyComponents != null) {
            EvaluationData evaluationData$default = TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnlEvaluator, TnLMVTValue.LODGING_SRP_ONE_KEY_TMOD, false, 2, null);
            EvaluationData evaluationDataEvaluateAndLog = this.tnlEvaluator.evaluateAndLog(TnLMVTValue.LODGING_SRP_PRE_FETCHING.getExperimentId());
            this.rumTrackerProvider.trackEvent(new ViewInit(screenDataProvideKeyComponents.getScreenId().getId(), screenDataProvideKeyComponents.getScreenId().getId(), screenDataProvideKeyComponents.getKeyComponentIds(), C41077t.m123594n(TuplesKt.m122991a(InterfaceC72669x.a.f293464d, C41076s.m123584f(TuplesKt.m122991a("deeplink", String.valueOf(this.appOpenedFromDeepLink)))), TuplesKt.m122991a(InterfaceC72669x.a.f293465e, C41077t.m123594n(TuplesKt.m122991a("LODGING_SRP_ONE_KEY_TMOD", evaluationData$default.getExperimentId() + FlightsConstants.MINUS_OPERATOR + evaluationData$default.getBucketValue()), TuplesKt.m122991a("LODGING_SRP_PRE_FETCHING", evaluationDataEvaluateAndLog.getExperimentId() + FlightsConstants.MINUS_OPERATOR + evaluationDataEvaluateAndLog.getBucketValue()))))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void trackViewUsable() {
        ScreenIdentifier screenId;
        ScreenData screenData = this.screenData;
        if (screenData == null || (screenId = screenData.getScreenId()) == null) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(screenId.getId(), null, 2, 0 == true ? 1 : 0));
    }

    private final void triggerCarsSurveyIfEligible(AbstractC7918j1.e0 surveyType) {
        LineOfBusiness lineOfBusiness = null;
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlEvaluator, TnLMVTValue.CARS_SRP_DUET, false, 2, null) && surveyType == AbstractC7918j1.e0.f40590e) {
            LineOfBusiness lineOfBusiness2 = this.lineOfBusiness;
            if (lineOfBusiness2 == null) {
                Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
                lineOfBusiness2 = null;
            }
            if (ShareDataKt.toLineOfBusinessDomain(lineOfBusiness2) == xx1.f206404h) {
                ShoppingSurveyHandler shoppingSurveyHandler = this.shoppingSurveyHandler;
                LineOfBusiness lineOfBusiness3 = this.lineOfBusiness;
                if (lineOfBusiness3 == null) {
                    Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
                } else {
                    lineOfBusiness = lineOfBusiness3;
                }
                ShoppingSurveyHandler.DefaultImpls.triggerSurvey$default(shoppingSurveyHandler, "SV_5hVUJyx0VnmpeZM", Constants.CARS_SRP_INTERCEPT_ID, createSurveyProperties(lineOfBusiness), null, 8, null);
            }
        }
    }

    private final void updateFilterPill(OnFilterPill onFilterPill) {
        this._filterButtonAction.setValue(onFilterPill);
    }

    private final void updateInputParams() {
        UniversalSearchParams universalSearchParamsWithPoints = getUniversalSearchParamsWithPoints();
        List<CountValue> list = this.paginationParams;
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        UniversalPropertiesInputState universalPropertiesInputState = new UniversalPropertiesInputState(universalSearchParamsWithPoints, list, ShoppingGraphqlBatchingKeysKt.getSearchBatching(lineOfBusiness, this.tnlEvaluator));
        if (Intrinsics.m123810e(this._inputParams.getValue(), universalPropertiesInputState)) {
            return;
        }
        this._inputParams.setValue(universalPropertiesInputState);
        updateShowUSFTCLoadingScreenState();
    }

    private final void updateServerSentParams(ShoppingSearchCriteriaInput serverFilterCriteria) {
        if (getCurrentSearchParams() instanceof LodgingSearchParams) {
            updateUniversalFilterParams(UniversalFilterParamsKt.toUniversalFilterParams(serverFilterCriteria), false);
        }
    }

    private final void updateShowUSFTCLoadingScreenState() {
        InterfaceC5597e0<UniversalPropertiesState> interfaceC5597e0 = this._propertiesState;
        interfaceC5597e0.setValue(UniversalPropertiesState.copy$default(interfaceC5597e0.getValue(), null, false, false, searchIsNotDatelessVrbo() || searchIsNotRegionBlocked() || searchIsNotFromRecentSearches(), null, null, 55, null));
    }

    private final void updateUniversalFilterParams(UniversalFilterParams newFilterParams, boolean forceSearch) {
        setEmptySearchResults(false);
        UniversalSearchParams universalSearchParamsUpdateFilterParams = UniversalSearchParamsKt.updateFilterParams(getCurrentSearchParams(), newFilterParams);
        ShoppingStore shoppingStore = this.shoppingStore;
        if (shoppingStore == null) {
            Intrinsics.m123828w("shoppingStore");
            shoppingStore = null;
        }
        shoppingStore.updateSearchParams(universalSearchParamsUpdateFilterParams);
        if (forceSearch) {
            resetPaginationParams();
            updateInputParams();
        }
    }

    public static /* synthetic */ void updateUniversalFilterParams$default(ProductSearchResultsViewModel productSearchResultsViewModel, UniversalFilterParams universalFilterParams, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        productSearchResultsViewModel.updateUniversalFilterParams(universalFilterParams, z14);
    }

    private final void updateUniversalSearchParams(UniversalSearchParams newSearchParams) {
        if (Intrinsics.m123810e(getCurrentSearchParams(), newSearchParams)) {
            return;
        }
        setEmptySearchResults(false);
        ShoppingStore shoppingStore = null;
        setSearchResultsError(null);
        ShoppingStore shoppingStore2 = this.shoppingStore;
        if (shoppingStore2 == null) {
            Intrinsics.m123828w("shoppingStore");
        } else {
            shoppingStore = shoppingStore2;
        }
        shoppingStore.updateSearchParams(newSearchParams);
        resetPaginationParams();
        updateInputParams();
    }

    public final void extractAndStoreParamsFromUrl(@NotNull HttpUrl url, boolean isInternalDeepLink) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.appOpenedFromDeepLink = !isInternalDeepLink;
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        ShoppingStore shoppingStore = null;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        ShoppingDeepLinkHandler shoppingDeepLinkHandler = this.shoppingDeepLinkHandler;
        String dateFormat = this.pointOfSaleSource.getPointOfSale().getDateFormat();
        Intrinsics.checkNotNullExpressionValue(dateFormat, "getDateFormat(...)");
        UniversalSearchParams resultSearchParams = UniversalDeepLinkParserKt.parseResultSearchParams(url, lineOfBusiness, shoppingDeepLinkHandler, dateFormat);
        if (resultSearchParams != null) {
            ShoppingStore shoppingStore2 = this.shoppingStore;
            if (shoppingStore2 == null) {
                Intrinsics.m123828w("shoppingStore");
            } else {
                shoppingStore = shoppingStore2;
            }
            shoppingStore.updateSearchParams(resultSearchParams);
            updateInputParams();
        }
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getCollapsePlaybackState() {
        return this._collapsePlaybackState;
    }

    @NotNull
    public final ShoppingComponentManager<SearchResultsComponent> getComponentManager() {
        return this.componentManager;
    }

    @NotNull
    public final InterfaceC5625s0<ViewType> getCurrentScreen() {
        return this._currentScreen;
    }

    @NotNull
    public final InterfaceC5625s0<OnFilterPill> getFilterPillAction() {
        return this._filterButtonAction;
    }

    @NotNull
    public final InterfaceC5625s0<UniversalPropertiesInputState> getInputParams() {
        return this._inputParams;
    }

    @NotNull
    public final ClientSideAnalytics getLandingEvent(@NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        String lineOfBusinessEventString = getLineOfBusinessEventString(lineOfBusiness);
        return new ClientSideAnalytics("search_results.viewed", "App." + lineOfBusinessEventString + ".Search.Results.Viewed", vr0.f205001h);
    }

    @NotNull
    public final String getLineOfBusinessEventString(@NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return lineOfBusiness == LineOfBusiness.CARS ? "Car" : "";
    }

    @NotNull
    public final InterfaceC5625s0<Integer> getMapCardHeightState() {
        return this._mapCardHeightState;
    }

    @NotNull
    public final OneKeyLoyaltyBannerInput getOneKeyBannerInput(@NotNull UniversalSearchParams searchParams, @NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return OneKeyBannerProviderKt.provideOneKeyBannerInput(searchParams, lineOfBusiness);
    }

    @NotNull
    public final InterfaceC5625s0<UniversalPropertiesState> getPropertiesState() {
        return this.propertiesState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getSaveTripLoadingState() {
        return this._saveTripLoadingState;
    }

    public final ScreenId getScreenId(@NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()];
        if (i14 == 1) {
            return ScreenId.CARS_SRP;
        }
        if (i14 != 2) {
            return null;
        }
        return ScreenId.UNIVERSAL_LODGING_SRP;
    }

    @NotNull
    public final InterfaceC5625s0<SortAndFilterState> getSortAndFilterState() {
        return this._sortAndFilterState;
    }

    @NotNull
    public final InterfaceC5625s0<String> getSubtitle() {
        return this._subtitle;
    }

    @NotNull
    public final ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> getTemplateProvider() {
        return this.templateProvider;
    }

    @NotNull
    public final InterfaceC5625s0<ShoppingScreenTemplateState.SearchResultsTemplateState> getTemplateState() {
        return this._templateState;
    }

    @NotNull
    public final InterfaceC5625s0<String> getTitle() {
        return this._title;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    @NotNull
    public final InterfaceC5625s0<TripsViewData> getTripsViewDataState() {
        return this._tripsViewDataState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getUserLoginStateChanged() {
        return this._userLoginStateChanged;
    }

    @NotNull
    public final ViewMetadata getViewMetadata() {
        ScreenIdentifier screenId;
        ScreenData screenData = this.screenData;
        LineOfBusiness lineOfBusiness = null;
        String contentId = (screenData == null || (screenId = screenData.getScreenId()) == null) ? null : screenId.getContentId();
        if (contentId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        LineOfBusiness lineOfBusiness2 = this.lineOfBusiness;
        if (lineOfBusiness2 == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
        } else {
            lineOfBusiness = lineOfBusiness2;
        }
        String lowerCase = lineOfBusiness.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new ViewMetadata(new ViewInfo(contentId, lowerCase + ProductSearchResultsIdentifiers.TEST_TAG_RESULTS_SCREEN, C41063f.m123527n()), null, null, null, 14, null);
    }

    public final void init(@NotNull LineOfBusiness lineOfBusiness, @NotNull ShoppingStore shoppingStore) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(shoppingStore, "shoppingStore");
        this.shoppingStore = shoppingStore;
        this.lineOfBusiness = lineOfBusiness;
        if (this.hasInitBeenCalled) {
            return;
        }
        this.hasInitBeenCalled = true;
        trackViewInit();
        initPrivacyTrackingState();
        updateInputParams();
        fetchTemplate();
    }

    public final boolean isOneKeyEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        ScreenIdentifier screenId;
        this.compositeDisposable.m264282e();
        ScreenData screenData = this.screenData;
        if (screenData != null && (screenId = screenData.getScreenId()) != null) {
            this.rumTrackerProvider.trackEvent(new ViewUnload(screenId.getId(), null, 2, 0 == true ? 1 : 0));
        }
        this.hasInitBeenCalled = false;
        super.onCleared();
    }

    @NotNull
    public final ShoppingNavAction onProductSearchResultsAction(@NotNull ProductSearchResultsAction action) {
        SortAndFilterState value;
        SortAndFilterState value2;
        Intrinsics.checkNotNullParameter(action, "action");
        ShoppingNavAction.NavigateNoAction navigateNoAction = ShoppingNavAction.NavigateNoAction.INSTANCE;
        if (action instanceof ProductSearchResultsAction.ServerUpdatedFilterCriteria) {
            updateServerSentParams(((ProductSearchResultsAction.ServerUpdatedFilterCriteria) action).getServerFilterCriteria());
            return navigateNoAction;
        }
        LineOfBusiness lineOfBusiness = null;
        if (action instanceof ProductSearchResultsAction.UpdateSearchParameters) {
            setSearchResultsError(null);
            updateUniversalSearchParams(((ProductSearchResultsAction.UpdateSearchParameters) action).getParams());
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.UpdateFilterParameters) {
            updateUniversalFilterParams$default(this, ((ProductSearchResultsAction.UpdateFilterParameters) action).getFilters(), false, 2, null);
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.SearchWithAreaBounds) {
            ProductSearchResultsAction.SearchWithAreaBounds searchWithAreaBounds = (ProductSearchResultsAction.SearchWithAreaBounds) action;
            doSearchArea(searchWithAreaBounds.getMapCenter(), searchWithAreaBounds.getMapBounds(), UniversalFilterParamsKt.toUniversalFilterParams(searchWithAreaBounds.getNewFilterCriteria()));
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.ProductMapAction) {
            return onMapInteraction(((ProductSearchResultsAction.ProductMapAction) action).getInteraction());
        }
        if (action instanceof ProductSearchResultsAction.ProductSearchAction) {
            return onListInteraction(((ProductSearchResultsAction.ProductSearchAction) action).getInteraction());
        }
        if (action instanceof ProductSearchResultsAction.NavigateBack) {
            if (this._currentScreen.getValue() != ViewType.MAP) {
                return ShoppingNavAction.NavigateBack.INSTANCE;
            }
            this._currentScreen.setValue(ViewType.SRP);
            InterfaceC5597e0<SortAndFilterState> interfaceC5597e0 = this._sortAndFilterState;
            do {
                value2 = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value2, SortAndFilterState.copy$default(value2, true, false, false, 6, null)));
            this._mapCardHeightState.setValue(0);
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.ErrorEvent) {
            handleError((ProductSearchResultsAction.ErrorEvent) action);
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.RetryQueries) {
            this.isRetry = true;
            setSearchResultsError(null);
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.TrackScreenStart) {
            InterfaceC74590v interfaceC74590v = this.tracker;
            LineOfBusiness lineOfBusiness2 = this.lineOfBusiness;
            if (lineOfBusiness2 == null) {
                Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            } else {
                lineOfBusiness = lineOfBusiness2;
            }
            C68042r.m213549l(interfaceC74590v, getLandingEvent(lineOfBusiness));
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.NavigateToSearchFilters) {
            return ShoppingNavAction.NavigateToProductSearchFilters.INSTANCE;
        }
        if (action instanceof ProductSearchResultsAction.UpdateFilterPill) {
            updateFilterPill(((ProductSearchResultsAction.UpdateFilterPill) action).getOnFilterPill());
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.NavigateMapOrList) {
            navigateToMapOrList(((ProductSearchResultsAction.NavigateMapOrList) action).getShowMap());
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.QuickFilterAvailableForMap) {
            InterfaceC5597e0<SortAndFilterState> interfaceC5597e02 = this._sortAndFilterState;
            do {
                value = interfaceC5597e02.getValue();
            } while (!interfaceC5597e02.compareAndSet(value, SortAndFilterState.copy$default(value, false, false, false, 5, null)));
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.MapPinClicked) {
            this._mapCardHeightState.setValue(Integer.valueOf(((ProductSearchResultsAction.MapPinClicked) action).getMapCardHeight()));
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.DismissMapCardClicked) {
            this._mapCardHeightState.setValue(0);
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.CollapsePlayback) {
            this.isSearchEntryFromRecentSearch = true;
            ProductSearchResultsAction.CollapsePlayback collapsePlayback = (ProductSearchResultsAction.CollapsePlayback) action;
            this._collapsePlaybackState.setValue(Boolean.valueOf(collapsePlayback.getValue()));
            setLodgingPlaybackMode(collapsePlayback.getValue());
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.SaveTripLoading) {
            this._saveTripLoadingState.setValue(Boolean.valueOf(((ProductSearchResultsAction.SaveTripLoading) action).isLoading()));
            return navigateNoAction;
        }
        if (action instanceof ProductSearchResultsAction.SaveTripResponse) {
            ProductSearchResultsAction.SaveTripResponse saveTripResponse = (ProductSearchResultsAction.SaveTripResponse) action;
            this._tripsViewDataState.setValue(saveTripResponse.getTripsViewData());
            handleTripsSaveItemDataChange(saveTripResponse.getTripsViewData());
            return navigateNoAction;
        }
        if (!(action instanceof ProductSearchResultsAction.CleanTripsData)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC5597e0<TripsViewData> interfaceC5597e03 = this._tripsViewDataState;
        TripsViewData value3 = interfaceC5597e03.getValue();
        interfaceC5597e03.setValue(value3 != null ? TripsViewData.m116738b(value3, null, null, null, null, 12, null) : null);
        handleTripsSaveItemDataChange(this._tripsViewDataState.getValue());
        return navigateNoAction;
    }

    public final ShoppingNavAction onSponsoredAdClick(@NotNull SponsoredContentAdData adData) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        LineOfBusiness lineOfBusiness = this.lineOfBusiness;
        if (lineOfBusiness == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness = null;
        }
        ScreenId screenId = getScreenId(lineOfBusiness);
        String id4 = screenId != null ? screenId.getId() : null;
        if (id4 == null) {
            id4 = "";
        }
        String adjustedSponsoredClickUrl = MeSoRumUtilsKt.getAdjustedSponsoredClickUrl(adData, id4, MeSoRumUtilsKt.sendCustomActionToRum(this.rumTrackerProvider, id4), MeSoRumUtilsKt.sendErrorToRum(this.rumTrackerProvider, id4));
        LineOfBusiness lineOfBusiness2 = this.lineOfBusiness;
        if (lineOfBusiness2 == null) {
            Intrinsics.m123828w(CarConstants.KEY_LINE_OF_BUSINESS);
            lineOfBusiness2 = null;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness2.ordinal()];
        if (i14 == 1 || i14 != 2) {
            return null;
        }
        fireRenderBeacon(adData);
        String strM245926e = adData.getTitle();
        String str = strM245926e != null ? strM245926e : "";
        return this.featureConfig.isExpediaBrand() ? new ShoppingNavAction.NavigateToMerchWebView(str, adjustedSponsoredClickUrl) : new ShoppingNavAction.NavigateToWebViewWithStringTitle(str, adjustedSponsoredClickUrl);
    }
}
