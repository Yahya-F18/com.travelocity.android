package ly1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.gson.C19427e;
import ge.EgdsGraphicText;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import hn.DestinationHeadingGallery;
import hn.DestinationHeadingImage;
import hn.DestinationUiSecondaryButton;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.EGDSBasicPillFragment;
import ke.HttpURI;
import ke.Image;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import md0.EnumC46996bm;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p183dn.BestTimeToGoMessagingCard;
import p183dn.BestTimeToGoMonthlyHistoricalForecast;
import p183dn.BestTimeToGoMonthlyHotelPricingCard;
import p183dn.DestinationGuidanceCarouselFragment;
import p183dn.DestinationGuidanceCarouselItemFragment;
import p183dn.DestinationMapMarker;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCard;
import p183dn.DestinationRecommendationCardContent;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationRecommendationCardMedia;
import p183dn.DestinationRecommendationHeading;
import p183dn.DestinationRecommendationIcon;
import p183dn.DestinationRecommendationMap;
import p183dn.DestinationRecommendationMapButton;
import p183dn.DestinationRecommendationMessaging;
import p183dn.DestinationUILinkAction;
import p183dn.ExploreAllGuidesHeading;
import p183dn.PropertyRecommendationsCard;
import p183dn.PropertyRecommendationsCardAction;
import p183dn.PropertyRecommendationsCardMedia;
import p183dn.PropertyRecommendationsCardRating;
import p183dn.PropertyRecommendationsFooter;
import p183dn.PropertyRecommendationsFooterAction;
import p183dn.PropertyRecommendationsHeading;
import p183dn.WishlistToggle;
import p244fn.DestinationGuideHeadingQuery;
import p415lq.UIGraphicFragment;
import p497oy.LodgingEnrichedMessage;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p709wm.DestinationCategoryQuery;
import p709wm.DestinationRecommendationGuidanceQuery;
import p709wm.DestinationRecommendationNeighborhoodQuery;
import p709wm.DestinationTravelGuideRecommendationQuery;
import p709wm.DestinationsGalleryQuery;
import p709wm.DiscoverDestinationsGalleryQuery;
import p709wm.ExploreGuidesByFiltersQuery;
import p709wm.PropertyRecommendationsQuery;
import qr1.C62963h;
import s30.TripsSaveItem;
import sy.PropertyPrice;
import tz2.InterfaceC74590v;
import uy1.DestinationHeroData;
import xy1.WishlistButton;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0001*\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\b*\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\f*\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\f*\u00020\u0013H\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\f*\u00020\u0013H\u0000¢\u0006\u0004\b\u001f\u0010\u0017\u001a\u0015\u0010!\u001a\u0004\u0018\u00010\f*\u00020 H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010$\u001a\u0004\u0018\u00010\f*\u00020#H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010&\u001a\u0004\u0018\u00010\f*\u00020#H\u0000¢\u0006\u0004\b&\u0010%\u001a\u0015\u0010(\u001a\u0004\u0018\u00010'*\u00020#H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010+\u001a\u00020**\u00020#H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020\f*\u00020#H\u0000¢\u0006\u0004\b-\u0010%\u001a\u0013\u0010.\u001a\u00020\f*\u00020#H\u0000¢\u0006\u0004\b.\u0010%\u001a3\u00102\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000100\"\u0004\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u000000H\u0000¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\b*\u00020 H\u0000¢\u0006\u0004\b4\u00105\u001a\u0013\u00106\u001a\u00020\b*\u00020 H\u0000¢\u0006\u0004\b6\u00105\u001a\u0013\u00107\u001a\u00020\u0001*\u00020#H\u0000¢\u0006\u0004\b7\u00108\u001a\u0013\u00109\u001a\u00020\u0001*\u00020*H\u0000¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010<\u001a\u00020\b*\u00020;H\u0000¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010>\u001a\u00020\b*\u00020;H\u0000¢\u0006\u0004\b>\u0010=\u001a\u0013\u0010@\u001a\u00020\b*\u00020?H\u0000¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010B\u001a\u00020\b*\u00020?H\u0000¢\u0006\u0004\bB\u0010A\u001a\u0013\u0010C\u001a\u00020\f*\u00020?H\u0000¢\u0006\u0004\bC\u0010D\u001a\u0013\u0010E\u001a\u00020\f*\u00020?H\u0000¢\u0006\u0004\bE\u0010D\u001a\u0013\u0010F\u001a\u00020\f*\u00020?H\u0000¢\u0006\u0004\bF\u0010D\u001a\u0013\u0010G\u001a\u00020\f*\u00020?H\u0000¢\u0006\u0004\bG\u0010D\u001a\u0015\u0010J\u001a\u0004\u0018\u00010I*\u00020HH\u0000¢\u0006\u0004\bJ\u0010K\u001a\u0015\u0010L\u001a\u0004\u0018\u00010\f*\u00020HH\u0000¢\u0006\u0004\bL\u0010M\u001a\u0013\u0010O\u001a\u00020\b*\u00020NH\u0000¢\u0006\u0004\bO\u0010P\u001a\u0013\u0010Q\u001a\u00020\b*\u00020NH\u0000¢\u0006\u0004\bQ\u0010P\u001a\u0015\u0010R\u001a\u0004\u0018\u00010\b*\u00020HH\u0000¢\u0006\u0004\bR\u0010S\u001a\u0015\u0010V\u001a\u0004\u0018\u00010U*\u00020TH\u0000¢\u0006\u0004\bV\u0010W\u001a\u001b\u0010Z\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u000100*\u00020XH\u0000¢\u0006\u0004\bZ\u0010[\u001a\u0015\u0010\\\u001a\u0004\u0018\u00010\f*\u00020XH\u0000¢\u0006\u0004\b\\\u0010]\u001a\u0013\u0010^\u001a\u00020\f*\u00020XH\u0000¢\u0006\u0004\b^\u0010]\u001a\u0015\u0010`\u001a\u0004\u0018\u00010\b*\u00020_H\u0000¢\u0006\u0004\b`\u0010a\u001a\u0013\u0010c\u001a\u00020\b*\u00020bH\u0000¢\u0006\u0004\bc\u0010d\u001a\u0015\u0010g\u001a\u0004\u0018\u00010f*\u00020eH\u0000¢\u0006\u0004\bg\u0010h\u001a\u0015\u0010i\u001a\u0004\u0018\u00010\u0001*\u00020eH\u0000¢\u0006\u0004\bi\u0010j\u001a\u0015\u0010l\u001a\u0004\u0018\u00010f*\u00020kH\u0000¢\u0006\u0004\bl\u0010m\u001a\u0015\u0010n\u001a\u0004\u0018\u00010\u0001*\u00020kH\u0000¢\u0006\u0004\bn\u0010o\u001a\u0013\u0010q\u001a\u00020\b*\u00020pH\u0000¢\u0006\u0004\bq\u0010r\u001a\u0019\u0010u\u001a\b\u0012\u0004\u0012\u00020t00*\u00020sH\u0000¢\u0006\u0004\bu\u0010v\u001a\u0015\u0010x\u001a\u0004\u0018\u00010\f*\u00020wH\u0000¢\u0006\u0004\bx\u0010y\u001a\u0013\u0010{\u001a\u00020\f*\u00020zH\u0000¢\u0006\u0004\b{\u0010|\u001a\u0015\u0010}\u001a\u0004\u0018\u00010\f*\u00020tH\u0000¢\u0006\u0004\b}\u0010~\u001a\u0015\u0010\u007f\u001a\u0004\u0018\u00010\f*\u00020tH\u0000¢\u0006\u0004\b\u007f\u0010~\u001a\u0017\u0010\u0080\u0001\u001a\u0004\u0018\u00010\f*\u00020tH\u0000¢\u0006\u0005\b\u0080\u0001\u0010~\u001a\u0017\u0010\u0081\u0001\u001a\u0004\u0018\u00010\f*\u00020tH\u0000¢\u0006\u0005\b\u0081\u0001\u0010~\u001a\u0019\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u0001*\u00020tH\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u0001*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0018\u0010\u008a\u0001\u001a\u00030\u0089\u0001*\u00030\u0088\u0001H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0019\u0010\u008c\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u008e\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u0090\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u0091\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u0092\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u0093\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u0094\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u008d\u0001\u001a\u0019\u0010\u0095\u0001\u001a\u0004\u0018\u00010\f*\u00030\u0082\u0001H\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u008d\u0001\u001a\u0018\u0010\u0096\u0001\u001a\u0004\u0018\u00010\b*\u00020tH\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0018\u0010\u0098\u0001\u001a\u0004\u0018\u00010\b*\u00020tH\u0000¢\u0006\u0006\b\u0098\u0001\u0010\u0097\u0001\u001a\u0018\u0010\u0099\u0001\u001a\u0004\u0018\u00010\b*\u00020sH\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0018\u0010\u009b\u0001\u001a\u0004\u0018\u00010\b*\u00020wH\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0019\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u0001*\u00020tH\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0019\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001*\u00020wH\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a\u0017\u0010£\u0001\u001a\u0004\u0018\u00010\f*\u00020tH\u0000¢\u0006\u0005\b£\u0001\u0010~\u001a\u001e\u0010¦\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u000100*\u00030¤\u0001H\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001\u001a\u0019\u0010¨\u0001\u001a\u0004\u0018\u00010\f*\u00030¥\u0001H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001\u001a\u0019\u0010ª\u0001\u001a\u0004\u0018\u00010\f*\u00030¥\u0001H\u0000¢\u0006\u0006\bª\u0001\u0010©\u0001\u001a\u0019\u0010«\u0001\u001a\u0004\u0018\u00010\b*\u00030¥\u0001H\u0000¢\u0006\u0006\b«\u0001\u0010¬\u0001\u001a\u0019\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\f*\u00030¥\u0001H\u0000¢\u0006\u0006\b\u00ad\u0001\u0010©\u0001\u001a\u001a\u0010¯\u0001\u001a\u0005\u0018\u00010®\u0001*\u00030¥\u0001H\u0000¢\u0006\u0006\b¯\u0001\u0010°\u0001\u001a\u0017\u0010±\u0001\u001a\u00020\b*\u00030®\u0001H\u0000¢\u0006\u0006\b±\u0001\u0010²\u0001\u001a\u0019\u0010³\u0001\u001a\u0004\u0018\u00010\f*\u00030®\u0001H\u0000¢\u0006\u0006\b³\u0001\u0010´\u0001\u001a\u001a\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001*\u00030µ\u0001H\u0000¢\u0006\u0006\b·\u0001\u0010¸\u0001\u001a\u0017\u0010¹\u0001\u001a\u00020\u0001*\u00030µ\u0001H\u0000¢\u0006\u0006\b¹\u0001\u0010º\u0001\u001a\u0019\u0010»\u0001\u001a\u0004\u0018\u00010\f*\u00030µ\u0001H\u0000¢\u0006\u0006\b»\u0001\u0010¼\u0001\u001a\u001e\u0010¾\u0001\u001a\t\u0012\u0005\u0012\u00030½\u000100*\u00030µ\u0001H\u0000¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001a\u0019\u0010Á\u0001\u001a\u0004\u0018\u00010\u0019*\u00030À\u0001H\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001\u001a\u001a\u0010Å\u0001\u001a\u0005\u0018\u00010Ä\u0001*\u00030Ã\u0001H\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u001a\u0010Ç\u0001\u001a\u0005\u0018\u00010Ä\u0001*\u00030Ã\u0001H\u0000¢\u0006\u0006\bÇ\u0001\u0010Æ\u0001\u001a\u0019\u0010È\u0001\u001a\u0004\u0018\u00010\u0001*\u00030Ã\u0001H\u0000¢\u0006\u0006\bÈ\u0001\u0010É\u0001\u001a\u0019\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0001*\u00030Ã\u0001H\u0000¢\u0006\u0006\bÊ\u0001\u0010É\u0001\u001a\u0019\u0010Ë\u0001\u001a\u0004\u0018\u00010\f*\u00030Ã\u0001H\u0000¢\u0006\u0006\bË\u0001\u0010Ì\u0001\u001a%\u0010Ð\u0001\u001a\u0005\u0018\u00010Ï\u0001*\u0005\u0018\u00010Í\u00012\u0007\u0010Î\u0001\u001a\u00020\fH\u0000¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u001a\u0010Ò\u0001\u001a\u0005\u0018\u00010Ã\u0001*\u00030µ\u0001H\u0000¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u001b\u0010Õ\u0001\u001a\u0004\u0018\u00010\f*\u0005\u0018\u00010Ô\u0001H\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u001b\u0010×\u0001\u001a\u0004\u0018\u00010\f*\u0005\u0018\u00010Ô\u0001H\u0000¢\u0006\u0006\b×\u0001\u0010Ö\u0001\u001a\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010\f*\u0005\u0018\u00010Ô\u0001H\u0000¢\u0006\u0006\bØ\u0001\u0010Ö\u0001\u001a\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010\b*\u0005\u0018\u00010Ô\u0001H\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u001b\u0010Û\u0001\u001a\u0004\u0018\u00010\f*\u0005\u0018\u00010Ô\u0001H\u0000¢\u0006\u0006\bÛ\u0001\u0010Ö\u0001\u001a\u0019\u0010Ü\u0001\u001a\u00020\f*\u0005\u0018\u00010Ô\u0001H\u0000¢\u0006\u0006\bÜ\u0001\u0010Ö\u0001\u001a\u0019\u0010Þ\u0001\u001a\u00020N*\u0005\u0018\u00010Ý\u0001H\u0000¢\u0006\u0006\bÞ\u0001\u0010ß\u0001\u001a\"\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020H00*\t\u0012\u0005\u0012\u00030à\u000100H\u0000¢\u0006\u0005\bá\u0001\u00103\u001a\u0017\u0010ã\u0001\u001a\u00020?*\u00030â\u0001H\u0000¢\u0006\u0006\bã\u0001\u0010ä\u0001\u001a\u001a\u0010ç\u0001\u001a\u0005\u0018\u00010æ\u0001*\u00030å\u0001H\u0000¢\u0006\u0006\bç\u0001\u0010è\u0001\u001a\u0019\u0010ê\u0001\u001a\u0004\u0018\u00010\f*\u00030é\u0001H\u0000¢\u0006\u0006\bê\u0001\u0010ë\u0001\u001a \u0010í\u0001\u001a\u000b\u0012\u0005\u0012\u00030ì\u0001\u0018\u000100*\u00030é\u0001H\u0000¢\u0006\u0006\bí\u0001\u0010î\u0001\u001a\u001e\u0010/\u001a\u000b\u0012\u0005\u0012\u00030ï\u0001\u0018\u000100*\u00030é\u0001H\u0000¢\u0006\u0005\b/\u0010î\u0001\u001a\u0017\u0010ð\u0001\u001a\u00020\f*\u00030é\u0001H\u0000¢\u0006\u0006\bð\u0001\u0010ë\u0001\u001a\u0017\u0010ñ\u0001\u001a\u00020\f*\u00030ï\u0001H\u0000¢\u0006\u0006\bñ\u0001\u0010ò\u0001\u001a\u001b\u0010ó\u0001\u001a\u0004\u0018\u00010\f*\u0005\u0018\u00010ï\u0001H\u0000¢\u0006\u0006\bó\u0001\u0010ò\u0001\u001a\u0019\u0010ô\u0001\u001a\u0004\u0018\u00010\b*\u00030ï\u0001H\u0000¢\u0006\u0006\bô\u0001\u0010õ\u0001\u001a\u0019\u0010ö\u0001\u001a\u0004\u0018\u00010\b*\u00030ï\u0001H\u0000¢\u0006\u0006\bö\u0001\u0010õ\u0001\u001a\u0017\u0010÷\u0001\u001a\u00020\b*\u00030é\u0001H\u0000¢\u0006\u0006\b÷\u0001\u0010ø\u0001\u001a\u0017\u0010ú\u0001\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\bú\u0001\u0010û\u0001\u001a\u0017\u0010ü\u0001\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\bü\u0001\u0010û\u0001\u001a\u0017\u0010ý\u0001\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\bý\u0001\u0010û\u0001\u001a\u0017\u0010þ\u0001\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\bþ\u0001\u0010û\u0001\u001a\u0017\u0010ÿ\u0001\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\bÿ\u0001\u0010û\u0001\u001a\u0017\u0010\u0080\u0002\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\b\u0080\u0002\u0010û\u0001\u001a\u0017\u0010\u0081\u0002\u001a\u00020\b*\u00030ù\u0001H\u0000¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0019\u0010\u0083\u0002\u001a\u0004\u0018\u00010\b*\u00030ù\u0001H\u0000¢\u0006\u0006\b\u0083\u0002\u0010\u0082\u0002\u001a\u0019\u0010\u0085\u0002\u001a\u00020N*\u0005\u0018\u00010\u0084\u0002H\u0000¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002\u001a\"\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020H00*\t\u0012\u0005\u0012\u00030\u0087\u000200H\u0000¢\u0006\u0005\b\u0088\u0002\u00103\u001a\u0017\u0010\u008a\u0002\u001a\u00020\f*\u00030\u0089\u0002H\u0000¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0017\u0010\u008c\u0002\u001a\u00020\u0019*\u00030\u0089\u0002H\u0001¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0017\u0010\u008e\u0002\u001a\u00020\f*\u00030\u0089\u0002H\u0000¢\u0006\u0006\b\u008e\u0002\u0010\u008b\u0002\u001a\u0017\u0010\u008f\u0002\u001a\u00020\b*\u00030\u0089\u0002H\u0000¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a\u0017\u0010\u0091\u0002\u001a\u00020\f*\u00030\u0089\u0002H\u0000¢\u0006\u0006\b\u0091\u0002\u0010\u008b\u0002\u001a\u0017\u0010\u0092\u0002\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\b\u0092\u0002\u0010û\u0001\u001a\u0017\u0010\u0093\u0002\u001a\u00020\f*\u00030ù\u0001H\u0000¢\u0006\u0006\b\u0093\u0002\u0010û\u0001\u001a\u0018\u0010\u0095\u0002\u001a\u00030\u0094\u0002*\u00030ù\u0001H\u0000¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0017\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u0002*\u00020?¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002¨\u0006\u009a\u0002"}, m122960d2 = {"Ltz2/v;", "Ldn/k2;", "analytics", "Lly1/f0;", "externalAnalyticsData", "", "A1", "(Ltz2/v;Ldn/k2;Lly1/f0;)V", "Lke/l;", "B1", "(Ltz2/v;Lke/l;)V", "", "", "p1", "(Ldn/k2;Lly1/f0;)Ljava/util/Map;", "q1", "(Lke/l;)Ldn/k2;", "m", "(Lly1/f0;)Ljava/lang/String;", "Lwm/i$d;", "e", "(Lwm/i$d;)Lke/l;", "n1", "(Lwm/i$d;)Ljava/lang/String;", "b", "", "X0", "(Lwm/i$d;Landroidx/compose/runtime/a;I)I", "Lmd0/uq4;", "m1", "(Lwm/i$d;)Lmd0/uq4;", "C1", "Lwm/d$e;", "V0", "(Lwm/d$e;)Ljava/lang/String;", "Lwm/d$b;", "o1", "(Lwm/d$b;)Ljava/lang/String;", "l1", "Ldn/t2$b;", "Y0", "(Lwm/d$b;)Ldn/t2$b;", "Ldn/o4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwm/d$b;)Ldn/o4;", "h1", "Z0", "T", "", "Lkotlin/Pair;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/List;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Lwm/d$e;)Lke/l;", "i1", "c1", "(Lwm/d$b;)Ldn/k2;", "d", "(Ldn/o4;)Ldn/k2;", "Lwm/k$k;", "g1", "(Lwm/k$k;)Lke/l;", "k1", "Lwm/k$e;", "e1", "(Lwm/k$e;)Lke/l;", "k", "W0", "(Lwm/k$e;)Ljava/lang/String;", "h", "b1", "a1", "Lwm/k$u;", "Lwm/k$p;", "i", "(Lwm/k$u;)Lwm/k$p;", "j", "(Lwm/k$u;)Ljava/lang/String;", "Lwm/k$j;", "f1", "(Lwm/k$j;)Lke/l;", "j1", "l", "(Lwm/k$u;)Lke/l;", "Ldn/w$e;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "a0", "(Ldn/w$e;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Ldn/w$c;", "Lge/n7$b;", "r0", "(Ldn/w$c;)Ljava/util/List;", "s0", "(Ldn/w$c;)Ljava/lang/String;", "L0", "Ldn/q$b;", "o0", "(Ldn/q$b;)Lke/l;", "Ldn/w$h;", "P", "(Ldn/w$h;)Lke/l;", "Ldn/q$a;", "Ldn/a$a;", "S0", "(Ldn/q$a;)Ldn/a$a;", "Q", "(Ldn/q$a;)Ldn/k2;", "Ldn/w$a;", "T0", "(Ldn/w$a;)Ldn/a$a;", "O", "(Ldn/w$a;)Ldn/k2;", "Ldn/w$g;", "I", "(Ldn/w$g;)Lke/l;", "Lwm/o$c;", "Lwm/o$a;", "C0", "(Lwm/o$c;)Ljava/util/List;", "Lwm/o$d;", "X", "(Lwm/o$d;)Ljava/lang/String;", "Lwm/o$e;", "D0", "(Lwm/o$e;)Ljava/lang/String;", "w", "(Lwm/o$a;)Ljava/lang/String;", "A", "C", Defaults.ABLY_VERSION_PARAM, "Ldn/o7$d;", "z", "(Lwm/o$a;)Ldn/o7$d;", "", "U0", "(Ldn/o7$d;)Z", "Ldn/o7$g;", "Ls30/zj;", "x1", "(Ldn/o7$g;)Ls30/zj;", "B0", "(Ldn/o7$d;)Ljava/lang/String;", "x0", "K0", "L", "R", "H", "y0", "A0", "z0", "x", "(Lwm/o$a;)Lke/l;", "y", "v0", "(Lwm/o$c;)Lke/l;", "W", "(Lwm/o$d;)Lke/l;", "Ldn/p7;", "u", "(Lwm/o$a;)Ldn/p7;", "Ldn/k8$a;", "V", "(Lwm/o$d;)Ldn/k8$a;", "B", "Lwm/e$e;", "Ldn/q1$b;", "D", "(Lwm/e$e;)Ljava/util/List;", "g0", "(Ldn/q1$b;)Ljava/lang/String;", "j0", "e0", "(Ldn/q1$b;)Lke/l;", "d0", "Ldn/u1$a;", "o", "(Ldn/q1$b;)Ldn/u1$a;", "q", "(Ldn/u1$a;)Lke/l;", "Z", "(Ldn/u1$a;)Ljava/lang/String;", "Lwm/g$a;", "Ldn/o2;", "J", "(Lwm/g$a;)Ldn/o2;", "I0", "(Lwm/g$a;)Ldn/k2;", "J0", "(Lwm/g$a;)Ljava/lang/String;", "Ldn/t2;", "E", "(Lwm/g$a;)Ljava/util/List;", "Ldn/x3;", "b0", "(Ldn/x3;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", "Ldn/f4;", "Ldn/p3;", "i0", "(Ldn/f4;)Ldn/p3;", "h0", "t0", "(Ldn/f4;)Ldn/k2;", "p", "n", "(Ldn/f4;)Ljava/lang/String;", "Ldn/w3$a;", "action", "Ldn/d2$a;", "w0", "(Ldn/w3$a;Ljava/lang/String;)Ldn/d2$a;", "t", "(Lwm/g$a;)Ldn/f4;", "Lwm/d$d;", "O0", "(Lwm/d$d;)Ljava/lang/String;", "N0", "E0", "r", "(Lwm/d$d;)Lke/l;", "l0", "n0", "Lwm/m$f;", "s1", "(Lwm/m$f;)Lwm/k$j;", "Lwm/m$p;", "t1", "Lwm/m$a;", "r1", "(Lwm/m$a;)Lwm/k$e;", "Ldn/n2;", "Lwm/k$c0;", "y1", "(Ldn/n2;)Lwm/k$c0;", "Lwm/m$g;", "U", "(Lwm/m$g;)Ljava/lang/String;", "Lwm/m$i;", "Y", "(Lwm/m$g;)Ljava/util/List;", "Lwm/m$h;", "Q0", "u0", "(Lwm/m$h;)Ljava/lang/String;", "k0", "N", "(Lwm/m$h;)Lke/l;", "F0", "q0", "(Lwm/m$g;)Lke/l;", "Lfn/a$e;", "s", "(Lfn/a$e;)Ljava/lang/String;", "H0", "G0", "P0", "c0", "R0", "p0", "(Lfn/a$e;)Lke/l;", "F", "Lwm/l$f;", "v1", "(Lwm/l$f;)Lwm/k$j;", "Lwm/l$k;", "w1", "Lwm/l$a;", "M0", "(Lwm/l$a;)Ljava/lang/String;", "S", "(Lwm/l$a;Landroidx/compose/runtime/a;I)I", "K", "G", "(Lwm/l$a;)Lke/l;", "M", "m0", "f0", "Luy1/e;", "u1", "(Lfn/a$e;)Luy1/e;", "Lxy1/i1;", "z1", "(Lwm/k$e;)Lxy1/i1;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly1.e0 */
/* loaded from: classes18.dex */
public final class C45622e0 {
    /* renamed from: A */
    public static final String m143638A(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.Rating rating;
        PropertyRecommendationsCardRating propertyRecommendationsCardRating;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (rating = propertyRecommendationsCard.getRating()) == null || (propertyRecommendationsCardRating = rating.getPropertyRecommendationsCardRating()) == null) {
            return null;
        }
        return propertyRecommendationsCardRating.getPrimary();
    }

    /* renamed from: A0 */
    public static final String m143639A0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        DisplayPrice displayPrice;
        DisplayPrice.Price price;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.firstOrNull(listM208341b)) == null || (displayPrice = lineItem.getDisplayPrice()) == null || (price = displayPrice.getPrice()) == null) {
            return null;
        }
        return price.getFormatted();
    }

    /* renamed from: A1 */
    public static final void m143640A1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DestinationRecommendationAnalytics analytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String referrerId = analytics.getReferrerId();
        String linkName = analytics.getLinkName();
        vr0 eventType = analytics.getEventType();
        interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, m143740p1(analytics, externalDestinationAnalyticsData));
    }

    /* renamed from: B */
    public static final String m143641B(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.Rating rating;
        PropertyRecommendationsCardRating propertyRecommendationsCardRating;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (rating = propertyRecommendationsCard.getRating()) == null || (propertyRecommendationsCardRating = rating.getPropertyRecommendationsCardRating()) == null) {
            return null;
        }
        return propertyRecommendationsCardRating.getAccessibilityLabel();
    }

    /* renamed from: B0 */
    public static final String m143642B0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.m123365x0(listM221057c, 2)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.m123361v0(listM208341b)) == null || (lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage()) == null) {
            return null;
        }
        return lodgingEnrichedMessage.getValue();
    }

    /* renamed from: B1 */
    public static final void m143643B1(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String referrerId = analytics.getReferrerId();
        String linkName = analytics.getLinkName();
        vr0 eventType = analytics.getEventType();
        InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
    }

    /* renamed from: C */
    public static final String m143644C(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.Rating rating;
        PropertyRecommendationsCardRating propertyRecommendationsCardRating;
        List<PropertyRecommendationsCardRating.SupportingMessage> listM65913c;
        PropertyRecommendationsCardRating.SupportingMessage supportingMessage;
        PropertyRecommendationsCardRating.OnEGDSPlainText onEGDSPlainText;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (rating = propertyRecommendationsCard.getRating()) == null || (propertyRecommendationsCardRating = rating.getPropertyRecommendationsCardRating()) == null || (listM65913c = propertyRecommendationsCardRating.m65913c()) == null || (supportingMessage = (PropertyRecommendationsCardRating.SupportingMessage) CollectionsKt.firstOrNull(listM65913c)) == null || (onEGDSPlainText = supportingMessage.getOnEGDSPlainText()) == null) {
            return null;
        }
        return onEGDSPlainText.getText();
    }

    @NotNull
    /* renamed from: C0 */
    public static final List<PropertyRecommendationsQuery.Card> m143645C0(@NotNull PropertyRecommendationsQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        PropertyRecommendationsQuery.RecommendationsModule recommendationsModule = data.getRecommendationsModule();
        List<PropertyRecommendationsQuery.Card> listM252821a = recommendationsModule != null ? recommendationsModule.m252821a() : null;
        return listM252821a == null ? C41063f.m123527n() : listM252821a;
    }

    @NotNull
    /* renamed from: C1 */
    public static final String m143646C1(@NotNull DestinationTravelGuideRecommendationQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getValue();
    }

    @NotNull
    /* renamed from: D */
    public static final List<DestinationGuidanceCarouselFragment.Item> m143647D(@NotNull DestinationRecommendationGuidanceQuery.RecommendationCarousel recommendationCarousel) {
        Intrinsics.checkNotNullParameter(recommendationCarousel, "<this>");
        return recommendationCarousel.getDestinationGuidanceCarouselFragment().getCarousel().m66367a();
    }

    @NotNull
    /* renamed from: D0 */
    public static final String m143648D0(@NotNull PropertyRecommendationsQuery.Heading heading) {
        Intrinsics.checkNotNullParameter(heading, "<this>");
        return heading.getPropertyRecommendationsHeading().getTitle();
    }

    @NotNull
    /* renamed from: E */
    public static final List<DestinationRecommendationCardImage> m143649E(@NotNull DestinationRecommendationNeighborhoodQuery.Card card) {
        List<DestinationRecommendationCardMedia.Image> listM66078a;
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCardMedia destinationRecommendationCardMedia = card.getDestinationRecommendationCard().getMedia().getDestinationRecommendationCardMedia();
        DestinationRecommendationCardImage destinationRecommendationCardImage = destinationRecommendationCardMedia.getDestinationRecommendationCardImage();
        if (destinationRecommendationCardImage != null) {
            return C41062e.m123518e(destinationRecommendationCardImage);
        }
        DestinationRecommendationCardMedia.OnDestinationRecommendationCardImages onDestinationRecommendationCardImages = destinationRecommendationCardMedia.getOnDestinationRecommendationCardImages();
        if (onDestinationRecommendationCardImages == null || (listM66078a = onDestinationRecommendationCardImages.m66078a()) == null) {
            return C41063f.m123527n();
        }
        List<DestinationRecommendationCardMedia.Image> list = listM66078a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DestinationRecommendationCardMedia.Image) it.next()).getDestinationRecommendationCardImage());
        }
        return arrayList;
    }

    /* renamed from: E0 */
    public static final String m143650E0(DestinationCategoryQuery.Data data) {
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        DestinationCategoryQuery.BackgroundImage backgroundImage;
        Image image;
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        if (data == null || (destinationCategory = data.getDestinationCategory()) == null || (backgroundImage = destinationCategory.getBackgroundImage()) == null || (image = backgroundImage.getImage()) == null || (thumbnailClickAnalytics = image.getThumbnailClickAnalytics()) == null || (clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return clientSideAnalytics.getReferrerId();
    }

    /* renamed from: F */
    public static final ClientSideAnalytics m143651F(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        DestinationUiSecondaryButton destinationUiSecondaryButton;
        DestinationUiSecondaryButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationGuideHeadingQuery.Button button = destinationHeading.getButton();
        if (button == null || (destinationUiSecondaryButton = button.getDestinationUiSecondaryButton()) == null || (action = destinationUiSecondaryButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: F0 */
    public static final ClientSideAnalytics m143652F0(@NotNull ExploreGuidesByFiltersQuery.Filter filter) {
        Intrinsics.checkNotNullParameter(filter, "<this>");
        EGDSBasicPillFragment.SelectAnalytics selectAnalytics = filter.getEGDSBasicPillFragment().getSelectAnalytics();
        if (selectAnalytics != null) {
            return selectAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: G */
    public static final ClientSideAnalytics m143653G(@NotNull DiscoverDestinationsGalleryQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: G0 */
    public static final String m143654G0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        String description = destinationHeading.getDescription();
        return description == null ? "" : description;
    }

    /* renamed from: H */
    public static final String m143655H(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        DisplayPrice displayPrice;
        DisplayPrice.Disclaimer disclaimer;
        DisplayPrice.PrimaryUIButton primaryUIButton;
        UiPrimaryButton uiPrimaryButton;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.firstOrNull(listM208341b)) == null || (displayPrice = lineItem.getDisplayPrice()) == null || (disclaimer = displayPrice.getDisclaimer()) == null || (primaryUIButton = disclaimer.getPrimaryUIButton()) == null || (uiPrimaryButton = primaryUIButton.getUiPrimaryButton()) == null) {
            return null;
        }
        return uiPrimaryButton.getPrimary();
    }

    @NotNull
    /* renamed from: H0 */
    public static final String m143656H0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        return destinationHeading.getTitle();
    }

    @NotNull
    /* renamed from: I */
    public static final ClientSideAnalytics m143657I(@NotNull BestTimeToGoMonthlyHotelPricingCard.LegalSheet legalSheet) {
        Intrinsics.checkNotNullParameter(legalSheet, "<this>");
        return legalSheet.getCloseAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: I0 */
    public static final DestinationRecommendationAnalytics m143658I0(@NotNull DestinationRecommendationNeighborhoodQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAction().getDestinationUILinkAction().getAnalytics().getDestinationRecommendationAnalytics();
    }

    /* renamed from: J */
    public static final DestinationRecommendationCardContent m143659J(@NotNull DestinationRecommendationNeighborhoodQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCard.Detail detail = (DestinationRecommendationCard.Detail) CollectionsKt.firstOrNull(card.getDestinationRecommendationCard().m66192g());
        if (detail != null) {
            return detail.getDestinationRecommendationCardContent();
        }
        return null;
    }

    /* renamed from: J0 */
    public static final String m143660J0(@NotNull DestinationRecommendationNeighborhoodQuery.Card card) {
        DestinationRecommendationHeading destinationRecommendationHeading;
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCard.Heading heading = card.getDestinationRecommendationCard().getHeading();
        if (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
            return null;
        }
        return destinationRecommendationHeading.getTitle();
    }

    @NotNull
    /* renamed from: K */
    public static final String m143661K(@NotNull DiscoverDestinationsGalleryQuery.BottomLink bottomLink) {
        Icon icon;
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        EgdsStandardLink.LinkIcon linkIcon = bottomLink.getEgdsStandardLink().getLinkIcon();
        String description = (linkIcon == null || (icon = linkIcon.getIcon()) == null) ? null : icon.getDescription();
        return description == null ? "" : description;
    }

    /* renamed from: K0 */
    public static final String m143662K0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.m123365x0(listM221057c, 3)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.m123361v0(listM208341b)) == null || (lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage()) == null) {
            return null;
        }
        return lodgingEnrichedMessage.getValue();
    }

    /* renamed from: L */
    public static final String m143663L(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.m123306I0(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.m123361v0(listM208341b)) == null || (lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage()) == null) {
            return null;
        }
        return lodgingEnrichedMessage.getValue();
    }

    @NotNull
    /* renamed from: L0 */
    public static final String m143664L0(@NotNull BestTimeToGoMonthlyHotelPricingCard.Body body) {
        String text;
        Intrinsics.checkNotNullParameter(body, "<this>");
        EgdsSpannableText egdsSpannableText = body.getEgdsSpannableText();
        return (egdsSpannableText == null || (text = egdsSpannableText.getText()) == null) ? "" : text;
    }

    @NotNull
    /* renamed from: M */
    public static final String m143665M(@NotNull DiscoverDestinationsGalleryQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getValue();
    }

    @NotNull
    /* renamed from: M0 */
    public static final String m143666M0(@NotNull DiscoverDestinationsGalleryQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getText();
    }

    /* renamed from: N */
    public static final ClientSideAnalytics m143667N(@NotNull ExploreGuidesByFiltersQuery.Filter filter) {
        Intrinsics.checkNotNullParameter(filter, "<this>");
        EGDSBasicPillFragment.DeselectAnalytics deselectAnalytics = filter.getEGDSBasicPillFragment().getDeselectAnalytics();
        if (deselectAnalytics != null) {
            return deselectAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: N0 */
    public static final String m143668N0(DestinationCategoryQuery.Data data) {
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        DestinationCategoryQuery.Heading heading;
        DestinationRecommendationHeading destinationRecommendationHeading;
        if (data == null || (destinationCategory = data.getDestinationCategory()) == null || (heading = destinationCategory.getHeading()) == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
            return null;
        }
        return destinationRecommendationHeading.getSuperTitle();
    }

    /* renamed from: O */
    public static final DestinationRecommendationAnalytics m143669O(@NotNull BestTimeToGoMonthlyHotelPricingCard.ActionSection actionSection) {
        BestTimeToGoMessagingCard.Link link;
        BestTimeToGoMessagingCard.Action action;
        BestTimeToGoMessagingCard.Analytics analytics;
        Intrinsics.checkNotNullParameter(actionSection, "<this>");
        List<BestTimeToGoMessagingCard.Link> listM65706b = actionSection.getBestTimeToGoMessagingCard().m65706b();
        if (listM65706b == null || (link = (BestTimeToGoMessagingCard.Link) CollectionsKt.firstOrNull(listM65706b)) == null || (action = link.getAction()) == null || (analytics = action.getAnalytics()) == null) {
            return null;
        }
        return analytics.getDestinationRecommendationAnalytics();
    }

    /* renamed from: O0 */
    public static final String m143670O0(DestinationCategoryQuery.Data data) {
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        DestinationCategoryQuery.Heading heading;
        DestinationRecommendationHeading destinationRecommendationHeading;
        if (data == null || (destinationCategory = data.getDestinationCategory()) == null || (heading = destinationCategory.getHeading()) == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
            return null;
        }
        return destinationRecommendationHeading.getSubTitle();
    }

    @NotNull
    /* renamed from: P */
    public static final ClientSideAnalytics m143671P(@NotNull BestTimeToGoMonthlyHotelPricingCard.PriceSection priceSection) {
        Intrinsics.checkNotNullParameter(priceSection, "<this>");
        return priceSection.getInteraction().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: P0 */
    public static final String m143672P0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        String subtitle = destinationHeading.getSubtitle();
        return subtitle == null ? "" : subtitle;
    }

    /* renamed from: Q */
    public static final DestinationRecommendationAnalytics m143673Q(@NotNull BestTimeToGoMonthlyHistoricalForecast.Action action) {
        BestTimeToGoMessagingCard.Link link;
        BestTimeToGoMessagingCard.Action action2;
        BestTimeToGoMessagingCard.Analytics analytics;
        Intrinsics.checkNotNullParameter(action, "<this>");
        List<BestTimeToGoMessagingCard.Link> listM65706b = action.getBestTimeToGoMessagingCard().m65706b();
        if (listM65706b == null || (link = (BestTimeToGoMessagingCard.Link) CollectionsKt.firstOrNull(listM65706b)) == null || (action2 = link.getAction()) == null || (analytics = action2.getAnalytics()) == null) {
            return null;
        }
        return analytics.getDestinationRecommendationAnalytics();
    }

    @NotNull
    /* renamed from: Q0 */
    public static final String m143674Q0(@NotNull ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides) {
        Intrinsics.checkNotNullParameter(exploreGuides, "<this>");
        return exploreGuides.getTitle();
    }

    /* renamed from: R */
    public static final String m143675R(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        DisplayPrice displayPrice;
        DisplayPrice.Disclaimer disclaimer;
        List<String> listM207980a;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.firstOrNull(listM208341b)) == null || (displayPrice = lineItem.getDisplayPrice()) == null || (disclaimer = displayPrice.getDisclaimer()) == null || (listM207980a = disclaimer.m207980a()) == null) {
            return null;
        }
        return (String) CollectionsKt.m123361v0(listM207980a);
    }

    @NotNull
    /* renamed from: R0 */
    public static final String m143676R0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        DestinationUiSecondaryButton destinationUiSecondaryButton;
        DestinationUiSecondaryButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationGuideHeadingQuery.Button button = destinationHeading.getButton();
        String value = (button == null || (destinationUiSecondaryButton = button.getDestinationUiSecondaryButton()) == null || (action = destinationUiSecondaryButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        return value == null ? "" : value;
    }

    /* renamed from: S */
    public static final int m143677S(@NotNull DiscoverDestinationsGalleryQuery.BottomLink bottomLink, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        interfaceC3048a.mo12271u(2092693901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2092693901, i14, -1, "com.eg.shareduicomponents.destination.common.getDrawableRes (Extensions.kt:772)");
        }
        EgdsStandardLink.LinkIcon linkIcon = bottomLink.getEgdsStandardLink().getLinkIcon();
        String token = (linkIcon == null || (icon = linkIcon.getIcon()) == null) ? null : icon.getToken();
        Integer numM195972m = token != null ? C62963h.m195972m(token, "", interfaceC3048a, 48, 0) : null;
        int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__arrow_forward;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iIntValue;
    }

    /* renamed from: S0 */
    public static final BestTimeToGoMessagingCard.Action m143678S0(@NotNull BestTimeToGoMonthlyHistoricalForecast.Action action) {
        BestTimeToGoMessagingCard.Link link;
        Intrinsics.checkNotNullParameter(action, "<this>");
        List<BestTimeToGoMessagingCard.Link> listM65706b = action.getBestTimeToGoMessagingCard().m65706b();
        if (listM65706b == null || (link = (BestTimeToGoMessagingCard.Link) CollectionsKt.firstOrNull(listM65706b)) == null) {
            return null;
        }
        return link.getAction();
    }

    /* renamed from: T */
    public static final List<ExploreGuidesByFiltersQuery.Filter> m143679T(@NotNull ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides) {
        Intrinsics.checkNotNullParameter(exploreGuides, "<this>");
        ExploreGuidesByFiltersQuery.OnExploreGuidesByFilter onExploreGuidesByFilter = exploreGuides.getGuidesResponse().getOnExploreGuidesByFilter();
        if (onExploreGuidesByFilter != null) {
            return onExploreGuidesByFilter.m252783a();
        }
        return null;
    }

    /* renamed from: T0 */
    public static final BestTimeToGoMessagingCard.Action m143680T0(@NotNull BestTimeToGoMonthlyHotelPricingCard.ActionSection actionSection) {
        BestTimeToGoMessagingCard.Link link;
        Intrinsics.checkNotNullParameter(actionSection, "<this>");
        List<BestTimeToGoMessagingCard.Link> listM65706b = actionSection.getBestTimeToGoMessagingCard().m65706b();
        if (listM65706b == null || (link = (BestTimeToGoMessagingCard.Link) CollectionsKt.firstOrNull(listM65706b)) == null) {
            return null;
        }
        return link.getAction();
    }

    /* renamed from: U */
    public static final String m143681U(@NotNull ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides) {
        List<ExploreGuidesByFiltersQuery.Filter> listM252783a;
        ExploreGuidesByFiltersQuery.Filter filter;
        EGDSBasicPillFragment eGDSBasicPillFragment;
        Intrinsics.checkNotNullParameter(exploreGuides, "<this>");
        ExploreGuidesByFiltersQuery.OnExploreGuidesByFilter onExploreGuidesByFilter = exploreGuides.getGuidesResponse().getOnExploreGuidesByFilter();
        if (onExploreGuidesByFilter == null || (listM252783a = onExploreGuidesByFilter.m252783a()) == null || (filter = (ExploreGuidesByFiltersQuery.Filter) CollectionsKt.firstOrNull(listM252783a)) == null || (eGDSBasicPillFragment = filter.getEGDSBasicPillFragment()) == null) {
            return null;
        }
        return eGDSBasicPillFragment.getId();
    }

    /* renamed from: U0 */
    public static final boolean m143682U0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        return ((listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null) ? 0 : listM208341b.size()) > 1;
    }

    /* renamed from: V */
    public static final PropertyRecommendationsFooterAction.Action m143683V(@NotNull PropertyRecommendationsQuery.Footer footer) {
        PropertyRecommendationsFooter.Action action;
        PropertyRecommendationsFooterAction propertyRecommendationsFooterAction;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        PropertyRecommendationsFooter propertyRecommendationsFooter = footer.getPropertyRecommendationsFooter();
        if (propertyRecommendationsFooter == null || (action = propertyRecommendationsFooter.getAction()) == null || (propertyRecommendationsFooterAction = action.getPropertyRecommendationsFooterAction()) == null) {
            return null;
        }
        return propertyRecommendationsFooterAction.getAction();
    }

    /* renamed from: V0 */
    public static final String m143684V0(@NotNull DestinationCategoryQuery.DestinationCategory destinationCategory) {
        Intrinsics.checkNotNullParameter(destinationCategory, "<this>");
        return destinationCategory.getHeading().getDestinationRecommendationHeading().getSubTitle();
    }

    /* renamed from: W */
    public static final ClientSideAnalytics m143685W(@NotNull PropertyRecommendationsQuery.Footer footer) {
        PropertyRecommendationsFooter.Action action;
        PropertyRecommendationsFooterAction propertyRecommendationsFooterAction;
        PropertyRecommendationsFooterAction.Action action2;
        PropertyRecommendationsFooterAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        PropertyRecommendationsFooter propertyRecommendationsFooter = footer.getPropertyRecommendationsFooter();
        if (propertyRecommendationsFooter == null || (action = propertyRecommendationsFooter.getAction()) == null || (propertyRecommendationsFooterAction = action.getPropertyRecommendationsFooterAction()) == null || (action2 = propertyRecommendationsFooterAction.getAction()) == null || (analytics = action2.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: W0 */
    public static final String m143686W0(@NotNull DestinationsGalleryQuery.Card1 card1) {
        ExploreAllGuidesHeading exploreAllGuidesHeading;
        Intrinsics.checkNotNullParameter(card1, "<this>");
        DestinationsGalleryQuery.Heading2 heading = card1.getHeading();
        String title = (heading == null || (exploreAllGuidesHeading = heading.getExploreAllGuidesHeading()) == null) ? null : exploreAllGuidesHeading.getTitle();
        return title == null ? "" : title;
    }

    /* renamed from: X */
    public static final String m143687X(@NotNull PropertyRecommendationsQuery.Footer footer) {
        PropertyRecommendationsFooter.Action action;
        PropertyRecommendationsFooterAction propertyRecommendationsFooterAction;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        PropertyRecommendationsFooter propertyRecommendationsFooter = footer.getPropertyRecommendationsFooter();
        if (propertyRecommendationsFooter == null || (action = propertyRecommendationsFooter.getAction()) == null || (propertyRecommendationsFooterAction = action.getPropertyRecommendationsFooterAction()) == null) {
            return null;
        }
        return propertyRecommendationsFooterAction.getText();
    }

    /* renamed from: X0 */
    public static final int m143688X0(@NotNull DestinationTravelGuideRecommendationQuery.BottomLink bottomLink, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        interfaceC3048a.mo12271u(1513944621);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1513944621, i14, -1, "com.eg.shareduicomponents.destination.common.iconResId (Extensions.kt:127)");
        }
        EgdsStandardLink.LinkIcon linkIcon = bottomLink.getEgdsStandardLink().getLinkIcon();
        Integer numM195972m = linkIcon == null ? null : C62963h.m195972m(linkIcon.getIcon().getToken(), "icon__", interfaceC3048a, 48, 0);
        int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__arrow_forward;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iIntValue;
    }

    /* renamed from: Y */
    public static final List<ExploreGuidesByFiltersQuery.Guide> m143689Y(@NotNull ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides) {
        Intrinsics.checkNotNullParameter(exploreGuides, "<this>");
        ExploreGuidesByFiltersQuery.OnExploreGuidesByFilter onExploreGuidesByFilter = exploreGuides.getGuidesResponse().getOnExploreGuidesByFilter();
        if (onExploreGuidesByFilter != null) {
            return onExploreGuidesByFilter.m252784b();
        }
        return null;
    }

    /* renamed from: Y0 */
    public static final DestinationRecommendationCardImage.Image m143690Y0(@NotNull DestinationCategoryQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCardImage destinationRecommendationCardImage = card.getDestinationRecommendationCard().getMedia().getDestinationRecommendationCardMedia().getDestinationRecommendationCardImage();
        if (destinationRecommendationCardImage != null) {
            return destinationRecommendationCardImage.getImage();
        }
        return null;
    }

    /* renamed from: Z */
    public static final String m143691Z(@NotNull DestinationGuidanceCarouselItemFragment.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        HttpURI httpURI = action.getUiLinkAction().getResource().getUri().getHttpURI();
        if (httpURI != null) {
            return httpURI.getValue();
        }
        return null;
    }

    @NotNull
    /* renamed from: Z0 */
    public static final String m143692Z0(@NotNull DestinationCategoryQuery.Card card) {
        DestinationRecommendationCardImage.Image image;
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCardImage destinationRecommendationCardImage = card.getDestinationRecommendationCard().getMedia().getDestinationRecommendationCardMedia().getDestinationRecommendationCardImage();
        String description = (destinationRecommendationCardImage == null || (image = destinationRecommendationCardImage.getImage()) == null) ? null : image.getDescription();
        return description == null ? "" : description;
    }

    /* renamed from: a0 */
    public static final Icon m143694a0(@NotNull BestTimeToGoMonthlyHotelPricingCard.Header header) {
        EgdsGraphicText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(header, "<this>");
        EgdsGraphicText egdsGraphicText = header.getEgdsGraphicText();
        if (egdsGraphicText == null || (graphic = egdsGraphicText.getGraphic()) == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIcon();
    }

    @NotNull
    /* renamed from: a1 */
    public static final String m143695a1(@NotNull DestinationsGalleryQuery.Card1 card1) {
        DestinationsGalleryQuery.Image1 image;
        Intrinsics.checkNotNullParameter(card1, "<this>");
        DestinationsGalleryQuery.OnDestinationRecommendationCardImage onDestinationRecommendationCardImage = card1.getMedia().getOnDestinationRecommendationCardImage();
        String description = (onDestinationRecommendationCardImage == null || (image = onDestinationRecommendationCardImage.getImage()) == null) ? null : image.getDescription();
        return description == null ? "" : description;
    }

    /* renamed from: b */
    public static final String m143696b(@NotNull DestinationTravelGuideRecommendationQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getAccessibility();
    }

    /* renamed from: b0 */
    public static final Integer m143697b0(@NotNull DestinationRecommendationMapButton destinationRecommendationMapButton, InterfaceC3048a interfaceC3048a, int i14) {
        DestinationRecommendationIcon destinationRecommendationIcon;
        Intrinsics.checkNotNullParameter(destinationRecommendationMapButton, "<this>");
        interfaceC3048a.mo12271u(-160910722);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-160910722, i14, -1, "com.eg.shareduicomponents.destination.common.getIcon (Extensions.kt:416)");
        }
        DestinationRecommendationMapButton.Icon icon = destinationRecommendationMapButton.getButton().getIcon();
        String id4 = (icon == null || (destinationRecommendationIcon = icon.getDestinationRecommendationIcon()) == null) ? null : destinationRecommendationIcon.getId();
        Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048a, 48, 0) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return numM195972m;
    }

    @NotNull
    /* renamed from: b1 */
    public static final String m143698b1(@NotNull DestinationsGalleryQuery.Card1 card1) {
        DestinationsGalleryQuery.Image1 image;
        Intrinsics.checkNotNullParameter(card1, "<this>");
        DestinationsGalleryQuery.OnDestinationRecommendationCardImage onDestinationRecommendationCardImage = card1.getMedia().getOnDestinationRecommendationCardImage();
        String url = (onDestinationRecommendationCardImage == null || (image = onDestinationRecommendationCardImage.getImage()) == null) ? null : image.getUrl();
        return url == null ? "" : url;
    }

    @NotNull
    /* renamed from: c */
    public static final DestinationUILinkAction m143699c(@NotNull DestinationCategoryQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAction().getDestinationUILinkAction();
    }

    @NotNull
    /* renamed from: c0 */
    public static final String m143700c0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        DestinationUiSecondaryButton destinationUiSecondaryButton;
        DestinationUiSecondaryButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationGuideHeadingQuery.Button button = destinationHeading.getButton();
        String token = (button == null || (destinationUiSecondaryButton = button.getDestinationUiSecondaryButton()) == null || (icon = destinationUiSecondaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
        return token == null ? "" : token;
    }

    @NotNull
    /* renamed from: c1 */
    public static final DestinationRecommendationAnalytics m143701c1(@NotNull DestinationCategoryQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAnalytics().getDestinationRecommendationAnalytics();
    }

    @NotNull
    /* renamed from: d */
    public static final DestinationRecommendationAnalytics m143702d(@NotNull DestinationUILinkAction destinationUILinkAction) {
        Intrinsics.checkNotNullParameter(destinationUILinkAction, "<this>");
        return destinationUILinkAction.getAnalytics().getDestinationRecommendationAnalytics();
    }

    /* renamed from: d0 */
    public static final String m143703d0(@NotNull DestinationGuidanceCarouselFragment.Item item) {
        DestinationGuidanceCarouselItemFragment.Button button;
        UiPrimaryButton uiPrimaryButton;
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationGuidanceCarouselItemFragment.OnCarouselIcon onCarouselIcon = item.getDestinationGuidanceCarouselItemFragment().getOnCarouselIcon();
        if (onCarouselIcon == null || (button = onCarouselIcon.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) {
            return null;
        }
        return uiPrimaryButton.getAccessibility();
    }

    @NotNull
    /* renamed from: d1 */
    public static final ClientSideAnalytics m143704d1(@NotNull DestinationCategoryQuery.DestinationCategory destinationCategory) {
        Intrinsics.checkNotNullParameter(destinationCategory, "<this>");
        return destinationCategory.getImpression().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: e */
    public static final ClientSideAnalytics m143705e(@NotNull DestinationTravelGuideRecommendationQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: e0 */
    public static final ClientSideAnalytics m143706e0(@NotNull DestinationGuidanceCarouselFragment.Item item) {
        DestinationGuidanceCarouselItemFragment.Button button;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Analytics1 analytics;
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationGuidanceCarouselItemFragment.OnCarouselIcon onCarouselIcon = item.getDestinationGuidanceCarouselItemFragment().getOnCarouselIcon();
        if (onCarouselIcon == null || (button = onCarouselIcon.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null || (analytics = uiPrimaryButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: e1 */
    public static final ClientSideAnalytics m143707e1(@NotNull DestinationsGalleryQuery.Card1 card1) {
        Intrinsics.checkNotNullParameter(card1, "<this>");
        return card1.getAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: f */
    public static final <T> List<Pair<T, T>> m143708f(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return CollectionsKt.m123337j0(list, 2, new Function1() { // from class: ly1.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45622e0.m143711g((List) obj);
            }
        });
    }

    @NotNull
    /* renamed from: f0 */
    public static final String m143709f0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        DestinationUiSecondaryButton destinationUiSecondaryButton;
        DestinationUiSecondaryButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationGuideHeadingQuery.Button button = destinationHeading.getButton();
        String description = (button == null || (destinationUiSecondaryButton = button.getDestinationUiSecondaryButton()) == null || (icon = destinationUiSecondaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getDescription();
        return description == null ? "" : description;
    }

    @NotNull
    /* renamed from: f1 */
    public static final ClientSideAnalytics m143710f1(@NotNull DestinationsGalleryQuery.DiscoverDestinations discoverDestinations) {
        Intrinsics.checkNotNullParameter(discoverDestinations, "<this>");
        return discoverDestinations.getImpression().getClientSideAnalytics();
    }

    /* renamed from: g */
    public static final Pair m143711g(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.size() == 1 ? new Pair(it.get(0), null) : new Pair(it.get(0), it.get(1));
    }

    /* renamed from: g0 */
    public static final String m143712g0(@NotNull DestinationGuidanceCarouselFragment.Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationGuidanceCarouselItemFragment.OnCarouselIcon onCarouselIcon = item.getDestinationGuidanceCarouselItemFragment().getOnCarouselIcon();
        if (onCarouselIcon != null) {
            return onCarouselIcon.getId();
        }
        return null;
    }

    @NotNull
    /* renamed from: g1 */
    public static final ClientSideAnalytics m143713g1(@NotNull DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides) {
        Intrinsics.checkNotNullParameter(exploreAllGuides, "<this>");
        return exploreAllGuides.getImpression().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: h */
    public static final String m143714h(@NotNull DestinationsGalleryQuery.Card1 card1) {
        ExploreAllGuidesHeading exploreAllGuidesHeading;
        Intrinsics.checkNotNullParameter(card1, "<this>");
        DestinationsGalleryQuery.Heading2 heading = card1.getHeading();
        String subTitle = (heading == null || (exploreAllGuidesHeading = heading.getExploreAllGuidesHeading()) == null) ? null : exploreAllGuidesHeading.getSubTitle();
        return subTitle == null ? "" : subTitle;
    }

    /* renamed from: h0 */
    public static final DestinationRecommendationIcon m143715h0(@NotNull DestinationRecommendationMessaging destinationRecommendationMessaging) {
        Intrinsics.checkNotNullParameter(destinationRecommendationMessaging, "<this>");
        DestinationRecommendationMessaging.Graphic graphic = destinationRecommendationMessaging.getGraphic();
        if (graphic != null) {
            return graphic.getDestinationRecommendationIcon();
        }
        return null;
    }

    @NotNull
    /* renamed from: h1 */
    public static final String m143716h1(@NotNull DestinationCategoryQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        return card.getDestinationRecommendationCard().getAction().getDestinationUILinkAction().getResource().getValue();
    }

    /* renamed from: i */
    public static final DestinationsGalleryQuery.Image m143717i(@NotNull DestinationsGalleryQuery.Item item) {
        DestinationsGalleryQuery.Card card;
        DestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard;
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem = item.getOnEGDSCardCarouselItem();
        if (onEGDSCardCarouselItem == null || (card = onEGDSCardCarouselItem.getCard()) == null || (onEGDSImageCard = card.getOnEGDSImageCard()) == null) {
            return null;
        }
        return onEGDSImageCard.getImage();
    }

    /* renamed from: i0 */
    public static final DestinationRecommendationIcon m143718i0(@NotNull DestinationRecommendationMessaging destinationRecommendationMessaging) {
        Intrinsics.checkNotNullParameter(destinationRecommendationMessaging, "<this>");
        DestinationRecommendationMessaging.RightIcon rightIcon = destinationRecommendationMessaging.getRightIcon();
        if (rightIcon != null) {
            return rightIcon.getDestinationRecommendationIcon();
        }
        return null;
    }

    @NotNull
    /* renamed from: i1 */
    public static final ClientSideAnalytics m143719i1(@NotNull DestinationCategoryQuery.DestinationCategory destinationCategory) {
        Intrinsics.checkNotNullParameter(destinationCategory, "<this>");
        return destinationCategory.getInteraction().getClientSideAnalytics();
    }

    /* renamed from: j */
    public static final String m143720j(@NotNull DestinationsGalleryQuery.Item item) {
        DestinationsGalleryQuery.Card card;
        DestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard;
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem = item.getOnEGDSCardCarouselItem();
        if (onEGDSCardCarouselItem == null || (card = onEGDSCardCarouselItem.getCard()) == null || (onEGDSImageCard = card.getOnEGDSImageCard()) == null) {
            return null;
        }
        return onEGDSImageCard.getTitle();
    }

    /* renamed from: j0 */
    public static final String m143721j0(@NotNull DestinationGuidanceCarouselFragment.Item item) {
        DestinationGuidanceCarouselItemFragment.Button button;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationGuidanceCarouselItemFragment.OnCarouselIcon onCarouselIcon = item.getDestinationGuidanceCarouselItemFragment().getOnCarouselIcon();
        if (onCarouselIcon == null || (button = onCarouselIcon.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null || (icon = uiPrimaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) {
            return null;
        }
        return icon2.getToken();
    }

    @NotNull
    /* renamed from: j1 */
    public static final ClientSideAnalytics m143722j1(@NotNull DestinationsGalleryQuery.DiscoverDestinations discoverDestinations) {
        Intrinsics.checkNotNullParameter(discoverDestinations, "<this>");
        return discoverDestinations.getInteraction().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: k */
    public static final ClientSideAnalytics m143723k(@NotNull DestinationsGalleryQuery.Card1 card1) {
        Intrinsics.checkNotNullParameter(card1, "<this>");
        return card1.getAction().getOnUILinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: k0 */
    public static final String m143724k0(ExploreGuidesByFiltersQuery.Filter filter) {
        EGDSBasicPillFragment eGDSBasicPillFragment;
        if (filter == null || (eGDSBasicPillFragment = filter.getEGDSBasicPillFragment()) == null) {
            return null;
        }
        return eGDSBasicPillFragment.getId();
    }

    @NotNull
    /* renamed from: k1 */
    public static final ClientSideAnalytics m143725k1(@NotNull DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides) {
        Intrinsics.checkNotNullParameter(exploreAllGuides, "<this>");
        return exploreAllGuides.getInteraction().getClientSideAnalytics();
    }

    /* renamed from: l */
    public static final ClientSideAnalytics m143726l(@NotNull DestinationsGalleryQuery.Item item) {
        DestinationsGalleryQuery.Card card;
        DestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard;
        DestinationsGalleryQuery.Image image;
        DestinationsGalleryQuery.ThumbnailClickAnalytics thumbnailClickAnalytics;
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem = item.getOnEGDSCardCarouselItem();
        if (onEGDSCardCarouselItem == null || (card = onEGDSCardCarouselItem.getCard()) == null || (onEGDSImageCard = card.getOnEGDSImageCard()) == null || (image = onEGDSImageCard.getImage()) == null || (thumbnailClickAnalytics = image.getThumbnailClickAnalytics()) == null) {
            return null;
        }
        return thumbnailClickAnalytics.getClientSideAnalytics();
    }

    /* renamed from: l0 */
    public static final String m143727l0(DestinationCategoryQuery.Data data) {
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        DestinationCategoryQuery.BackgroundImage backgroundImage;
        Image image;
        if (data == null || (destinationCategory = data.getDestinationCategory()) == null || (backgroundImage = destinationCategory.getBackgroundImage()) == null || (image = backgroundImage.getImage()) == null) {
            return null;
        }
        return image.m120543g();
    }

    /* renamed from: l1 */
    public static final String m143728l1(@NotNull DestinationCategoryQuery.Card card) {
        DestinationRecommendationHeading destinationRecommendationHeading;
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCard.Heading heading = card.getDestinationRecommendationCard().getHeading();
        if (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
            return null;
        }
        return destinationRecommendationHeading.getSubTitle();
    }

    /* renamed from: m */
    public static final String m143729m(ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        if (externalDestinationAnalyticsData == null) {
            return null;
        }
        return new C19427e().m53917x(externalDestinationAnalyticsData);
    }

    @NotNull
    /* renamed from: m0 */
    public static final String m143730m0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        DestinationHeadingGallery.OnDestinationImageGalleryItem onDestinationImageGalleryItem;
        DestinationHeadingGallery.Image image;
        DestinationHeadingImage destinationHeadingImage;
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationHeadingGallery.Item item = (DestinationHeadingGallery.Item) CollectionsKt.firstOrNull(destinationHeading.getGallery().getDestinationHeadingGallery().m95982a());
        String description = (item == null || (onDestinationImageGalleryItem = item.getOnDestinationImageGalleryItem()) == null || (image = onDestinationImageGalleryItem.getImage()) == null || (destinationHeadingImage = image.getDestinationHeadingImage()) == null) ? null : destinationHeadingImage.getDescription();
        return description == null ? "" : description;
    }

    @NotNull
    /* renamed from: m1 */
    public static final uq4 m143731m1(@NotNull DestinationTravelGuideRecommendationQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getTarget();
    }

    /* renamed from: n */
    public static final String m143732n(@NotNull DestinationRecommendationMessaging destinationRecommendationMessaging) {
        DestinationRecommendationMessaging.Link link;
        DestinationRecommendationMessaging.Action action;
        Intrinsics.checkNotNullParameter(destinationRecommendationMessaging, "<this>");
        List<DestinationRecommendationMessaging.Link> listM65885c = destinationRecommendationMessaging.m65885c();
        if (listM65885c == null || (link = (DestinationRecommendationMessaging.Link) CollectionsKt.m123361v0(listM65885c)) == null || (action = link.getAction()) == null) {
            return null;
        }
        return action.getAccessibility();
    }

    @NotNull
    /* renamed from: n0 */
    public static final String m143733n0(DestinationCategoryQuery.Data data) {
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        DestinationCategoryQuery.BackgroundImage backgroundImage;
        Image image;
        String strM120541e = (data == null || (destinationCategory = data.getDestinationCategory()) == null || (backgroundImage = destinationCategory.getBackgroundImage()) == null || (image = backgroundImage.getImage()) == null) ? null : image.m120541e();
        return strM120541e == null ? "" : strM120541e;
    }

    @NotNull
    /* renamed from: n1 */
    public static final String m143734n1(@NotNull DestinationTravelGuideRecommendationQuery.BottomLink bottomLink) {
        Intrinsics.checkNotNullParameter(bottomLink, "<this>");
        return bottomLink.getEgdsStandardLink().getText();
    }

    /* renamed from: o */
    public static final DestinationGuidanceCarouselItemFragment.Action m143735o(@NotNull DestinationGuidanceCarouselFragment.Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        DestinationGuidanceCarouselItemFragment.OnCarouselIcon onCarouselIcon = item.getDestinationGuidanceCarouselItemFragment().getOnCarouselIcon();
        if (onCarouselIcon != null) {
            return onCarouselIcon.getAction();
        }
        return null;
    }

    /* renamed from: o0 */
    public static final ClientSideAnalytics m143736o0(@NotNull BestTimeToGoMonthlyHistoricalForecast.MonthlyHotelCard monthlyHotelCard) {
        BestTimeToGoMonthlyHotelPricingCard.Analytics analytics;
        Intrinsics.checkNotNullParameter(monthlyHotelCard, "<this>");
        BestTimeToGoMonthlyHotelPricingCard.PriceSection priceSection = monthlyHotelCard.getBestTimeToGoMonthlyHotelPricingCard().getPriceSection();
        if (priceSection == null || (analytics = priceSection.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: o1 */
    public static final String m143737o1(@NotNull DestinationCategoryQuery.Card card) {
        DestinationRecommendationHeading destinationRecommendationHeading;
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCard.Heading heading = card.getDestinationRecommendationCard().getHeading();
        if (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
            return null;
        }
        return destinationRecommendationHeading.getTitle();
    }

    /* renamed from: p */
    public static final DestinationRecommendationAnalytics m143738p(@NotNull DestinationRecommendationMessaging destinationRecommendationMessaging) {
        Intrinsics.checkNotNullParameter(destinationRecommendationMessaging, "<this>");
        DestinationRecommendationMessaging.ImpressionTracking impressionTracking = destinationRecommendationMessaging.getImpressionTracking();
        if (impressionTracking != null) {
            return impressionTracking.getDestinationRecommendationAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: p0 */
    public static final ClientSideAnalytics m143739p0(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = destinationHeading.getImpression().getDestinationRecommendationAnalytics();
        return new ClientSideAnalytics(destinationRecommendationAnalytics.getLinkName(), destinationRecommendationAnalytics.getReferrerId(), destinationRecommendationAnalytics.getEventType());
    }

    /* renamed from: p1 */
    public static final Map<String, String> m143740p1(DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        List<DestinationRecommendationAnalytics.UisPrimeMessage> listM66101d = destinationRecommendationAnalytics.m66101d();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM66101d, 10)), 16));
        for (DestinationRecommendationAnalytics.UisPrimeMessage uisPrimeMessage : listM66101d) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        Map<String, String> mapM123598r = C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
        String strM143729m = m143729m(externalDestinationAnalyticsData);
        return (strM143729m == null || strM143729m.length() == 0) ? mapM123598r : C41077t.m123598r(mapM123598r, new Pair(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, strM143729m));
    }

    @NotNull
    /* renamed from: q */
    public static final ClientSideAnalytics m143741q(@NotNull DestinationGuidanceCarouselItemFragment.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: q0 */
    public static final ClientSideAnalytics m143742q0(@NotNull ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides) {
        Intrinsics.checkNotNullParameter(exploreGuides, "<this>");
        return exploreGuides.getImpression().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: q1 */
    public static final DestinationRecommendationAnalytics m143743q1(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new DestinationRecommendationAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), clientSideAnalytics.getEventType(), C41063f.m123527n());
    }

    /* renamed from: r */
    public static final ClientSideAnalytics m143744r(DestinationCategoryQuery.Data data) {
        DestinationCategoryQuery.DestinationCategory destinationCategory;
        DestinationCategoryQuery.BackgroundImage backgroundImage;
        Image image;
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics;
        if (data == null || (destinationCategory = data.getDestinationCategory()) == null || (backgroundImage = destinationCategory.getBackgroundImage()) == null || (image = backgroundImage.getImage()) == null || (thumbnailClickAnalytics = image.getThumbnailClickAnalytics()) == null) {
            return null;
        }
        return thumbnailClickAnalytics.getClientSideAnalytics();
    }

    /* renamed from: r0 */
    public static final List<EgdsSpannableText.InlineContent> m143745r0(@NotNull BestTimeToGoMonthlyHotelPricingCard.Body body) {
        Intrinsics.checkNotNullParameter(body, "<this>");
        EgdsSpannableText egdsSpannableText = body.getEgdsSpannableText();
        if (egdsSpannableText != null) {
            return egdsSpannableText.m87961d();
        }
        return null;
    }

    @NotNull
    /* renamed from: r1 */
    public static final DestinationsGalleryQuery.Card1 m143746r1(@NotNull ExploreGuidesByFiltersQuery.Card1 card1) {
        DestinationRecommendationCardImage.Image image;
        DestinationRecommendationCardImage.Image image2;
        DestinationRecommendationHeading destinationRecommendationHeading;
        DestinationRecommendationHeading destinationRecommendationHeading2;
        Intrinsics.checkNotNullParameter(card1, "<this>");
        DestinationRecommendationCard destinationRecommendationCard = card1.getDestinationRecommendationCard();
        DestinationRecommendationCard.Heading heading = destinationRecommendationCard.getHeading();
        String str = heading != null ? heading.get__typename() : null;
        if (str == null) {
            str = "";
        }
        DestinationRecommendationCard.Heading heading2 = destinationRecommendationCard.getHeading();
        String title = (heading2 == null || (destinationRecommendationHeading2 = heading2.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading2.getTitle();
        if (title == null) {
            title = "";
        }
        DestinationRecommendationCard.Heading heading3 = destinationRecommendationCard.getHeading();
        String subTitle = (heading3 == null || (destinationRecommendationHeading = heading3.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        DestinationsGalleryQuery.Heading2 heading22 = new DestinationsGalleryQuery.Heading2(str, new ExploreAllGuidesHeading(title, subTitle));
        String description = null;
        DestinationsGalleryQuery.Action action = new DestinationsGalleryQuery.Action(destinationRecommendationCard.getAction().get__typename(), new DestinationsGalleryQuery.OnUILinkAction(new DestinationsGalleryQuery.Resource(destinationRecommendationCard.getAction().getDestinationUILinkAction().getResource().getValue()), uq4.f202407h, new DestinationsGalleryQuery.Analytics(destinationRecommendationCard.getAction().getDestinationUILinkAction().getAnalytics().get__typename(), new ClientSideAnalytics(destinationRecommendationCard.getAction().getDestinationUILinkAction().getAnalytics().getDestinationRecommendationAnalytics().getLinkName(), destinationRecommendationCard.getAction().getDestinationUILinkAction().getAnalytics().getDestinationRecommendationAnalytics().getReferrerId(), destinationRecommendationCard.getAction().getDestinationUILinkAction().getAnalytics().getDestinationRecommendationAnalytics().getEventType()))));
        DestinationsGalleryQuery.Analytics1 analytics1 = new DestinationsGalleryQuery.Analytics1(destinationRecommendationCard.getAnalytics().get__typename(), new ClientSideAnalytics(destinationRecommendationCard.getAnalytics().getDestinationRecommendationAnalytics().getLinkName(), destinationRecommendationCard.getAnalytics().getDestinationRecommendationAnalytics().getReferrerId(), destinationRecommendationCard.getAnalytics().getDestinationRecommendationAnalytics().getEventType()));
        DestinationRecommendationCard.Badge badge = destinationRecommendationCard.getBadge();
        DestinationsGalleryQuery.Badge badge2 = new DestinationsGalleryQuery.Badge(badge != null ? badge.getText() : null);
        String str2 = destinationRecommendationCard.getMedia().get__typename();
        DestinationRecommendationCardImage destinationRecommendationCardImage = destinationRecommendationCard.getMedia().getDestinationRecommendationCardMedia().getDestinationRecommendationCardImage();
        String url = (destinationRecommendationCardImage == null || (image2 = destinationRecommendationCardImage.getImage()) == null) ? null : image2.getUrl();
        if (url == null) {
            url = "";
        }
        DestinationRecommendationCardImage destinationRecommendationCardImage2 = destinationRecommendationCard.getMedia().getDestinationRecommendationCardMedia().getDestinationRecommendationCardImage();
        if (destinationRecommendationCardImage2 != null && (image = destinationRecommendationCardImage2.getImage()) != null) {
            description = image.getDescription();
        }
        if (description == null) {
            description = "";
        }
        return new DestinationsGalleryQuery.Card1(heading22, action, analytics1, new DestinationsGalleryQuery.Media(str2, new DestinationsGalleryQuery.OnDestinationRecommendationCardImage(new DestinationsGalleryQuery.Image1(url, description))), badge2, m143767y1(destinationRecommendationCard));
    }

    @NotNull
    /* renamed from: s */
    public static final String m143747s(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        DestinationHeadingGallery.OnDestinationImageGalleryItem onDestinationImageGalleryItem;
        DestinationHeadingGallery.Image image;
        DestinationHeadingImage destinationHeadingImage;
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        DestinationHeadingGallery.Item item = (DestinationHeadingGallery.Item) CollectionsKt.firstOrNull(destinationHeading.getGallery().getDestinationHeadingGallery().m95982a());
        String url = (item == null || (onDestinationImageGalleryItem = item.getOnDestinationImageGalleryItem()) == null || (image = onDestinationImageGalleryItem.getImage()) == null || (destinationHeadingImage = image.getDestinationHeadingImage()) == null) ? null : destinationHeadingImage.getUrl();
        return url == null ? "" : url;
    }

    /* renamed from: s0 */
    public static final String m143748s0(@NotNull BestTimeToGoMonthlyHotelPricingCard.Body body) {
        List<EgdsSpannableText.InlineContent> listM87961d;
        EgdsSpannableText.InlineContent inlineContent;
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(body, "<this>");
        EgdsSpannableText egdsSpannableText = body.getEgdsSpannableText();
        if (egdsSpannableText == null || (listM87961d = egdsSpannableText.m87961d()) == null || (inlineContent = (EgdsSpannableText.InlineContent) CollectionsKt.firstOrNull(listM87961d)) == null || (egdsStylizedText = inlineContent.getEgdsStylizedText()) == null) {
            return null;
        }
        return egdsStylizedText.getText();
    }

    @NotNull
    /* renamed from: s1 */
    public static final DestinationsGalleryQuery.DiscoverDestinations m143749s1(ExploreGuidesByFiltersQuery.DiscoverDestinations discoverDestinations) {
        List<DestinationsGalleryQuery.Item> listM123527n;
        ExploreGuidesByFiltersQuery.Interaction interaction;
        ClientSideAnalytics clientSideAnalytics;
        ExploreGuidesByFiltersQuery.Interaction interaction2;
        ClientSideAnalytics clientSideAnalytics2;
        ExploreGuidesByFiltersQuery.Interaction interaction3;
        ClientSideAnalytics clientSideAnalytics3;
        ExploreGuidesByFiltersQuery.Interaction interaction4;
        ExploreGuidesByFiltersQuery.Impression impression;
        ClientSideAnalytics clientSideAnalytics4;
        ExploreGuidesByFiltersQuery.Impression impression2;
        ClientSideAnalytics clientSideAnalytics5;
        ExploreGuidesByFiltersQuery.Impression impression3;
        ClientSideAnalytics clientSideAnalytics6;
        ExploreGuidesByFiltersQuery.Impression impression4;
        ExploreGuidesByFiltersQuery.Carousel carousel;
        List<ExploreGuidesByFiltersQuery.Item> listM252745b;
        ExploreGuidesByFiltersQuery.Carousel carousel2;
        ExploreGuidesByFiltersQuery.Heading heading;
        DestinationRecommendationHeading destinationRecommendationHeading;
        ExploreGuidesByFiltersQuery.Heading heading2;
        DestinationRecommendationHeading destinationRecommendationHeading2;
        ExploreGuidesByFiltersQuery.Heading heading3;
        DestinationRecommendationHeading destinationRecommendationHeading3;
        ExploreGuidesByFiltersQuery.Heading heading4;
        vr0 eventType = null;
        String str = (discoverDestinations == null || (heading4 = discoverDestinations.getHeading()) == null) ? null : heading4.get__typename();
        if (str == null) {
            str = "";
        }
        String superTitle = (discoverDestinations == null || (heading3 = discoverDestinations.getHeading()) == null || (destinationRecommendationHeading3 = heading3.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading3.getSuperTitle();
        String title = (discoverDestinations == null || (heading2 = discoverDestinations.getHeading()) == null || (destinationRecommendationHeading2 = heading2.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading2.getTitle();
        if (title == null) {
            title = "";
        }
        DestinationsGalleryQuery.Heading heading5 = new DestinationsGalleryQuery.Heading(str, new DestinationRecommendationHeading(superTitle, title, (discoverDestinations == null || (heading = discoverDestinations.getHeading()) == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getSubTitle()));
        String carouselId = (discoverDestinations == null || (carousel2 = discoverDestinations.getCarousel()) == null) ? null : carousel2.getCarouselId();
        if (discoverDestinations == null || (carousel = discoverDestinations.getCarousel()) == null || (listM252745b = carousel.m252745b()) == null || (listM123527n = m143752t1(listM252745b)) == null) {
            listM123527n = C41063f.m123527n();
        }
        DestinationsGalleryQuery.Carousel carousel3 = new DestinationsGalleryQuery.Carousel(carouselId, listM123527n);
        String str2 = (discoverDestinations == null || (impression4 = discoverDestinations.getImpression()) == null) ? null : impression4.get__typename();
        if (str2 == null) {
            str2 = "";
        }
        String linkName = (discoverDestinations == null || (impression3 = discoverDestinations.getImpression()) == null || (clientSideAnalytics6 = impression3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics6.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        String referrerId = (discoverDestinations == null || (impression2 = discoverDestinations.getImpression()) == null || (clientSideAnalytics5 = impression2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics5.getReferrerId();
        if (referrerId == null) {
            referrerId = "";
        }
        DestinationsGalleryQuery.Impression impression5 = new DestinationsGalleryQuery.Impression(str2, new ClientSideAnalytics(linkName, referrerId, (discoverDestinations == null || (impression = discoverDestinations.getImpression()) == null || (clientSideAnalytics4 = impression.getClientSideAnalytics()) == null) ? null : clientSideAnalytics4.getEventType()));
        String str3 = (discoverDestinations == null || (interaction4 = discoverDestinations.getInteraction()) == null) ? null : interaction4.get__typename();
        if (str3 == null) {
            str3 = "";
        }
        String linkName2 = (discoverDestinations == null || (interaction3 = discoverDestinations.getInteraction()) == null || (clientSideAnalytics3 = interaction3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics3.getLinkName();
        if (linkName2 == null) {
            linkName2 = "";
        }
        String referrerId2 = (discoverDestinations == null || (interaction2 = discoverDestinations.getInteraction()) == null || (clientSideAnalytics2 = interaction2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
        String str4 = referrerId2 != null ? referrerId2 : "";
        if (discoverDestinations != null && (interaction = discoverDestinations.getInteraction()) != null && (clientSideAnalytics = interaction.getClientSideAnalytics()) != null) {
            eventType = clientSideAnalytics.getEventType();
        }
        return new DestinationsGalleryQuery.DiscoverDestinations(heading5, carousel3, impression5, new DestinationsGalleryQuery.Interaction(str3, new ClientSideAnalytics(linkName2, str4, eventType)));
    }

    /* renamed from: t */
    public static final DestinationRecommendationMessaging m143750t(@NotNull DestinationRecommendationNeighborhoodQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        DestinationRecommendationCard.ActionCard actionCard = card.getDestinationRecommendationCard().getActionCard();
        if (actionCard != null) {
            return actionCard.getDestinationRecommendationMessaging();
        }
        return null;
    }

    /* renamed from: t0 */
    public static final DestinationRecommendationAnalytics m143751t0(@NotNull DestinationRecommendationMessaging destinationRecommendationMessaging) {
        DestinationRecommendationMessaging.Link link;
        DestinationRecommendationMessaging.Action action;
        DestinationRecommendationMessaging.Analytics analytics;
        Intrinsics.checkNotNullParameter(destinationRecommendationMessaging, "<this>");
        List<DestinationRecommendationMessaging.Link> listM65885c = destinationRecommendationMessaging.m65885c();
        if (listM65885c == null || (link = (DestinationRecommendationMessaging.Link) CollectionsKt.m123361v0(listM65885c)) == null || (action = link.getAction()) == null || (analytics = action.getAnalytics()) == null) {
            return null;
        }
        return analytics.getDestinationRecommendationAnalytics();
    }

    @NotNull
    /* renamed from: t1 */
    public static final List<DestinationsGalleryQuery.Item> m143752t1(@NotNull List<ExploreGuidesByFiltersQuery.Item> list) {
        ArrayList arrayList;
        vr0 vr0Var;
        ExploreGuidesByFiltersQuery.Card card;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard;
        ExploreGuidesByFiltersQuery.Card card2;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard2;
        ExploreGuidesByFiltersQuery.Card card3;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard3;
        ExploreGuidesByFiltersQuery.Image image;
        ExploreGuidesByFiltersQuery.ThumbnailClickAnalytics thumbnailClickAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        ExploreGuidesByFiltersQuery.Card card4;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard4;
        ExploreGuidesByFiltersQuery.Image image2;
        ExploreGuidesByFiltersQuery.ThumbnailClickAnalytics thumbnailClickAnalytics2;
        ClientSideAnalytics clientSideAnalytics2;
        ExploreGuidesByFiltersQuery.Card card5;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard5;
        ExploreGuidesByFiltersQuery.Image image3;
        ExploreGuidesByFiltersQuery.ThumbnailClickAnalytics thumbnailClickAnalytics3;
        ClientSideAnalytics clientSideAnalytics3;
        ExploreGuidesByFiltersQuery.Card card6;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard6;
        ExploreGuidesByFiltersQuery.Image image4;
        ExploreGuidesByFiltersQuery.ThumbnailClickAnalytics thumbnailClickAnalytics4;
        ExploreGuidesByFiltersQuery.Card card7;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard7;
        ExploreGuidesByFiltersQuery.Image image5;
        ExploreGuidesByFiltersQuery.Card card8;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard8;
        ExploreGuidesByFiltersQuery.Image image6;
        ExploreGuidesByFiltersQuery.Card card9;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard9;
        ExploreGuidesByFiltersQuery.Image image7;
        ExploreGuidesByFiltersQuery.Card card10;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard10;
        ExploreGuidesByFiltersQuery.Card card11;
        ExploreGuidesByFiltersQuery.OnEGDSImageCard onEGDSImageCard11;
        ExploreGuidesByFiltersQuery.Card card12;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ExploreGuidesByFiltersQuery.Item item = (ExploreGuidesByFiltersQuery.Item) it.next();
            String str = item.get__typename();
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem = item.getOnEGDSCardCarouselItem();
            String id4 = onEGDSCardCarouselItem != null ? onEGDSCardCarouselItem.getId() : null;
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem2 = item.getOnEGDSCardCarouselItem();
            String str2 = (onEGDSCardCarouselItem2 == null || (card12 = onEGDSCardCarouselItem2.getCard()) == null) ? null : card12.get__typename();
            if (str2 == null) {
                str2 = "";
            }
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem3 = item.getOnEGDSCardCarouselItem();
            String title = (onEGDSCardCarouselItem3 == null || (card11 = onEGDSCardCarouselItem3.getCard()) == null || (onEGDSImageCard11 = card11.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard11.getTitle();
            if (title == null) {
                title = "";
            }
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem4 = item.getOnEGDSCardCarouselItem();
            String subTitle = (onEGDSCardCarouselItem4 == null || (card10 = onEGDSCardCarouselItem4.getCard()) == null || (onEGDSImageCard10 = card10.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard10.getSubTitle();
            if (subTitle == null) {
                subTitle = "";
            }
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem5 = item.getOnEGDSCardCarouselItem();
            EnumC46996bm aspectRatio = (onEGDSCardCarouselItem5 == null || (card9 = onEGDSCardCarouselItem5.getCard()) == null || (onEGDSImageCard9 = card9.getOnEGDSImageCard()) == null || (image7 = onEGDSImageCard9.getImage()) == null) ? null : image7.getAspectRatio();
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem6 = item.getOnEGDSCardCarouselItem();
            String description = (onEGDSCardCarouselItem6 == null || (card8 = onEGDSCardCarouselItem6.getCard()) == null || (onEGDSImageCard8 = card8.getOnEGDSImageCard()) == null || (image6 = onEGDSImageCard8.getImage()) == null) ? null : image6.getDescription();
            String str3 = description == null ? "" : description;
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem7 = item.getOnEGDSCardCarouselItem();
            String url = (onEGDSCardCarouselItem7 == null || (card7 = onEGDSCardCarouselItem7.getCard()) == null || (onEGDSImageCard7 = card7.getOnEGDSImageCard()) == null || (image5 = onEGDSImageCard7.getImage()) == null) ? null : image5.getUrl();
            Iterator it4 = it;
            String str4 = url == null ? "" : url;
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem8 = item.getOnEGDSCardCarouselItem();
            String str5 = (onEGDSCardCarouselItem8 == null || (card6 = onEGDSCardCarouselItem8.getCard()) == null || (onEGDSImageCard6 = card6.getOnEGDSImageCard()) == null || (image4 = onEGDSImageCard6.getImage()) == null || (thumbnailClickAnalytics4 = image4.getThumbnailClickAnalytics()) == null) ? null : thumbnailClickAnalytics4.get__typename();
            String str6 = str5 != null ? str5 : "";
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem9 = item.getOnEGDSCardCarouselItem();
            String linkName = (onEGDSCardCarouselItem9 == null || (card5 = onEGDSCardCarouselItem9.getCard()) == null || (onEGDSImageCard5 = card5.getOnEGDSImageCard()) == null || (image3 = onEGDSImageCard5.getImage()) == null || (thumbnailClickAnalytics3 = image3.getThumbnailClickAnalytics()) == null || (clientSideAnalytics3 = thumbnailClickAnalytics3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics3.getLinkName();
            String str7 = title;
            String str8 = linkName == null ? "" : linkName;
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem10 = item.getOnEGDSCardCarouselItem();
            String referrerId = (onEGDSCardCarouselItem10 == null || (card4 = onEGDSCardCarouselItem10.getCard()) == null || (onEGDSImageCard4 = card4.getOnEGDSImageCard()) == null || (image2 = onEGDSImageCard4.getImage()) == null || (thumbnailClickAnalytics2 = image2.getThumbnailClickAnalytics()) == null || (clientSideAnalytics2 = thumbnailClickAnalytics2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
            String str9 = subTitle;
            String str10 = referrerId == null ? "" : referrerId;
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem11 = item.getOnEGDSCardCarouselItem();
            if (onEGDSCardCarouselItem11 == null || (card3 = onEGDSCardCarouselItem11.getCard()) == null || (onEGDSImageCard3 = card3.getOnEGDSImageCard()) == null || (image = onEGDSImageCard3.getImage()) == null || (thumbnailClickAnalytics = image.getThumbnailClickAnalytics()) == null || (clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics()) == null) {
                arrayList = arrayList2;
                vr0Var = null;
            } else {
                vr0 eventType = clientSideAnalytics.getEventType();
                arrayList = arrayList2;
                vr0Var = eventType;
            }
            DestinationsGalleryQuery.Image image8 = new DestinationsGalleryQuery.Image(aspectRatio, str3, str4, new DestinationsGalleryQuery.ThumbnailClickAnalytics(str6, new ClientSideAnalytics(str8, str10, vr0Var)));
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem12 = item.getOnEGDSCardCarouselItem();
            String description2 = (onEGDSCardCarouselItem12 == null || (card2 = onEGDSCardCarouselItem12.getCard()) == null || (onEGDSImageCard2 = card2.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard2.getDescription();
            String str11 = description2 == null ? "" : description2;
            ExploreGuidesByFiltersQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem13 = item.getOnEGDSCardCarouselItem();
            String id5 = (onEGDSCardCarouselItem13 == null || (card = onEGDSCardCarouselItem13.getCard()) == null || (onEGDSImageCard = card.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard.getId();
            ArrayList arrayList3 = arrayList;
            arrayList3.add(new DestinationsGalleryQuery.Item(str, new DestinationsGalleryQuery.OnEGDSCardCarouselItem(id4, new DestinationsGalleryQuery.Card(str2, new DestinationsGalleryQuery.OnEGDSImageCard(str7, str9, image8, str11, id5 == null ? "" : id5)))));
            arrayList2 = arrayList3;
            it = it4;
        }
        return arrayList2;
    }

    /* renamed from: u */
    public static final PropertyRecommendationsCardAction m143753u(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.CardAction cardAction;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (cardAction = propertyRecommendationsCard.getCardAction()) == null) {
            return null;
        }
        return cardAction.getPropertyRecommendationsCardAction();
    }

    @NotNull
    /* renamed from: u0 */
    public static final String m143754u0(@NotNull ExploreGuidesByFiltersQuery.Filter filter) {
        Intrinsics.checkNotNullParameter(filter, "<this>");
        String value = filter.getEGDSBasicPillFragment().getValue();
        return value == null ? "" : value;
    }

    @NotNull
    /* renamed from: u1 */
    public static final DestinationHeroData m143755u1(@NotNull DestinationGuideHeadingQuery.DestinationHeading destinationHeading) {
        Intrinsics.checkNotNullParameter(destinationHeading, "<this>");
        return new DestinationHeroData(m143747s(destinationHeading), m143730m0(destinationHeading), m143709f0(destinationHeading), m143656H0(destinationHeading), m143654G0(destinationHeading), m143672P0(destinationHeading), m143700c0(destinationHeading), m143676R0(destinationHeading), m143739p0(destinationHeading), m143651F(destinationHeading));
    }

    /* renamed from: v */
    public static final String m143756v(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.Heading heading;
        PropertyRecommendationsHeading propertyRecommendationsHeading;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (heading = propertyRecommendationsCard.getHeading()) == null || (propertyRecommendationsHeading = heading.getPropertyRecommendationsHeading()) == null) {
            return null;
        }
        return propertyRecommendationsHeading.getTitle();
    }

    /* renamed from: v0 */
    public static final ClientSideAnalytics m143757v0(@NotNull PropertyRecommendationsQuery.Data data) {
        PropertyRecommendationsQuery.Impression impression;
        Intrinsics.checkNotNullParameter(data, "<this>");
        PropertyRecommendationsQuery.RecommendationsModule recommendationsModule = data.getRecommendationsModule();
        if (recommendationsModule == null || (impression = recommendationsModule.getImpression()) == null) {
            return null;
        }
        return impression.getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: v1 */
    public static final DestinationsGalleryQuery.DiscoverDestinations m143758v1(DiscoverDestinationsGalleryQuery.DiscoverDestinations discoverDestinations) {
        List<DestinationsGalleryQuery.Item> listM123527n;
        DiscoverDestinationsGalleryQuery.Interaction interaction;
        ClientSideAnalytics clientSideAnalytics;
        DiscoverDestinationsGalleryQuery.Interaction interaction2;
        ClientSideAnalytics clientSideAnalytics2;
        DiscoverDestinationsGalleryQuery.Interaction interaction3;
        ClientSideAnalytics clientSideAnalytics3;
        DiscoverDestinationsGalleryQuery.Interaction interaction4;
        DiscoverDestinationsGalleryQuery.Impression impression;
        ClientSideAnalytics clientSideAnalytics4;
        DiscoverDestinationsGalleryQuery.Impression impression2;
        ClientSideAnalytics clientSideAnalytics5;
        DiscoverDestinationsGalleryQuery.Impression impression3;
        ClientSideAnalytics clientSideAnalytics6;
        DiscoverDestinationsGalleryQuery.Impression impression4;
        DiscoverDestinationsGalleryQuery.Carousel carousel;
        List<DiscoverDestinationsGalleryQuery.Item> listM252709b;
        DiscoverDestinationsGalleryQuery.Carousel carousel2;
        DiscoverDestinationsGalleryQuery.Heading heading;
        DestinationRecommendationHeading destinationRecommendationHeading;
        DiscoverDestinationsGalleryQuery.Heading heading2;
        DestinationRecommendationHeading destinationRecommendationHeading2;
        DiscoverDestinationsGalleryQuery.Heading heading3;
        DestinationRecommendationHeading destinationRecommendationHeading3;
        DiscoverDestinationsGalleryQuery.Heading heading4;
        vr0 eventType = null;
        String str = (discoverDestinations == null || (heading4 = discoverDestinations.getHeading()) == null) ? null : heading4.get__typename();
        if (str == null) {
            str = "";
        }
        String superTitle = (discoverDestinations == null || (heading3 = discoverDestinations.getHeading()) == null || (destinationRecommendationHeading3 = heading3.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading3.getSuperTitle();
        String title = (discoverDestinations == null || (heading2 = discoverDestinations.getHeading()) == null || (destinationRecommendationHeading2 = heading2.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading2.getTitle();
        if (title == null) {
            title = "";
        }
        DestinationsGalleryQuery.Heading heading5 = new DestinationsGalleryQuery.Heading(str, new DestinationRecommendationHeading(superTitle, title, (discoverDestinations == null || (heading = discoverDestinations.getHeading()) == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getSubTitle()));
        String carouselId = (discoverDestinations == null || (carousel2 = discoverDestinations.getCarousel()) == null) ? null : carousel2.getCarouselId();
        if (discoverDestinations == null || (carousel = discoverDestinations.getCarousel()) == null || (listM252709b = carousel.m252709b()) == null || (listM123527n = m143761w1(listM252709b)) == null) {
            listM123527n = C41063f.m123527n();
        }
        DestinationsGalleryQuery.Carousel carousel3 = new DestinationsGalleryQuery.Carousel(carouselId, listM123527n);
        String str2 = (discoverDestinations == null || (impression4 = discoverDestinations.getImpression()) == null) ? null : impression4.get__typename();
        if (str2 == null) {
            str2 = "";
        }
        String linkName = (discoverDestinations == null || (impression3 = discoverDestinations.getImpression()) == null || (clientSideAnalytics6 = impression3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics6.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        String referrerId = (discoverDestinations == null || (impression2 = discoverDestinations.getImpression()) == null || (clientSideAnalytics5 = impression2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics5.getReferrerId();
        if (referrerId == null) {
            referrerId = "";
        }
        DestinationsGalleryQuery.Impression impression5 = new DestinationsGalleryQuery.Impression(str2, new ClientSideAnalytics(linkName, referrerId, (discoverDestinations == null || (impression = discoverDestinations.getImpression()) == null || (clientSideAnalytics4 = impression.getClientSideAnalytics()) == null) ? null : clientSideAnalytics4.getEventType()));
        String str3 = (discoverDestinations == null || (interaction4 = discoverDestinations.getInteraction()) == null) ? null : interaction4.get__typename();
        if (str3 == null) {
            str3 = "";
        }
        String linkName2 = (discoverDestinations == null || (interaction3 = discoverDestinations.getInteraction()) == null || (clientSideAnalytics3 = interaction3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics3.getLinkName();
        if (linkName2 == null) {
            linkName2 = "";
        }
        String referrerId2 = (discoverDestinations == null || (interaction2 = discoverDestinations.getInteraction()) == null || (clientSideAnalytics2 = interaction2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
        String str4 = referrerId2 != null ? referrerId2 : "";
        if (discoverDestinations != null && (interaction = discoverDestinations.getInteraction()) != null && (clientSideAnalytics = interaction.getClientSideAnalytics()) != null) {
            eventType = clientSideAnalytics.getEventType();
        }
        return new DestinationsGalleryQuery.DiscoverDestinations(heading5, carousel3, impression5, new DestinationsGalleryQuery.Interaction(str3, new ClientSideAnalytics(linkName2, str4, eventType)));
    }

    /* renamed from: w */
    public static final String m143759w(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.Media media;
        PropertyRecommendationsCardMedia propertyRecommendationsCardMedia;
        PropertyRecommendationsCardMedia.Media media2;
        PropertyRecommendationsCardMedia.OnImage onImage;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (media = propertyRecommendationsCard.getMedia()) == null || (propertyRecommendationsCardMedia = media.getPropertyRecommendationsCardMedia()) == null || (media2 = propertyRecommendationsCardMedia.getMedia()) == null || (onImage = media2.getOnImage()) == null) {
            return null;
        }
        return onImage.getUrl();
    }

    /* renamed from: w0 */
    public static final DestinationMapMarker.MarkerPosition m143760w0(DestinationRecommendationMap.Map map, @NotNull String action) {
        DestinationRecommendationMap.Marker marker;
        DestinationMapMarker destinationMapMarker;
        List<DestinationRecommendationMap.Marker> listM66609a;
        Object next;
        List<String> listM65826b;
        Intrinsics.checkNotNullParameter(action, "action");
        String str = (String) CollectionsKt.m123306I0(StringsKt.split$default(action, new String[]{FlightsConstants.MINUS_OPERATOR}, false, 0, 6, null));
        if (str == null) {
            str = "";
        }
        String str2 = "neighborhood-" + str;
        if (map == null || (listM66609a = map.m66609a()) == null) {
            marker = null;
        } else {
            Iterator<T> it = listM66609a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                DestinationMapMarker destinationMapMarker2 = ((DestinationRecommendationMap.Marker) next).getDestinationMapMarker();
                if (destinationMapMarker2 != null && (listM65826b = destinationMapMarker2.m65826b()) != null && listM65826b.contains(str2)) {
                    break;
                }
            }
            marker = (DestinationRecommendationMap.Marker) next;
        }
        if (marker == null || (destinationMapMarker = marker.getDestinationMapMarker()) == null) {
            return null;
        }
        return destinationMapMarker.getMarkerPosition();
    }

    @NotNull
    /* renamed from: w1 */
    public static final List<DestinationsGalleryQuery.Item> m143761w1(@NotNull List<DiscoverDestinationsGalleryQuery.Item> list) {
        ArrayList arrayList;
        vr0 vr0Var;
        DiscoverDestinationsGalleryQuery.Card card;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard;
        DiscoverDestinationsGalleryQuery.Card card2;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard2;
        DiscoverDestinationsGalleryQuery.Card card3;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard3;
        DiscoverDestinationsGalleryQuery.Image image;
        DiscoverDestinationsGalleryQuery.ThumbnailClickAnalytics thumbnailClickAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        DiscoverDestinationsGalleryQuery.Card card4;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard4;
        DiscoverDestinationsGalleryQuery.Image image2;
        DiscoverDestinationsGalleryQuery.ThumbnailClickAnalytics thumbnailClickAnalytics2;
        ClientSideAnalytics clientSideAnalytics2;
        DiscoverDestinationsGalleryQuery.Card card5;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard5;
        DiscoverDestinationsGalleryQuery.Image image3;
        DiscoverDestinationsGalleryQuery.ThumbnailClickAnalytics thumbnailClickAnalytics3;
        ClientSideAnalytics clientSideAnalytics3;
        DiscoverDestinationsGalleryQuery.Card card6;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard6;
        DiscoverDestinationsGalleryQuery.Image image4;
        DiscoverDestinationsGalleryQuery.ThumbnailClickAnalytics thumbnailClickAnalytics4;
        DiscoverDestinationsGalleryQuery.Card card7;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard7;
        DiscoverDestinationsGalleryQuery.Image image5;
        DiscoverDestinationsGalleryQuery.Card card8;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard8;
        DiscoverDestinationsGalleryQuery.Image image6;
        DiscoverDestinationsGalleryQuery.Card card9;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard9;
        DiscoverDestinationsGalleryQuery.Image image7;
        DiscoverDestinationsGalleryQuery.Card card10;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard10;
        DiscoverDestinationsGalleryQuery.Card card11;
        DiscoverDestinationsGalleryQuery.OnEGDSImageCard onEGDSImageCard11;
        DiscoverDestinationsGalleryQuery.Card card12;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DiscoverDestinationsGalleryQuery.Item item = (DiscoverDestinationsGalleryQuery.Item) it.next();
            String str = item.get__typename();
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem = item.getOnEGDSCardCarouselItem();
            String id4 = onEGDSCardCarouselItem != null ? onEGDSCardCarouselItem.getId() : null;
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem2 = item.getOnEGDSCardCarouselItem();
            String str2 = (onEGDSCardCarouselItem2 == null || (card12 = onEGDSCardCarouselItem2.getCard()) == null) ? null : card12.get__typename();
            if (str2 == null) {
                str2 = "";
            }
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem3 = item.getOnEGDSCardCarouselItem();
            String title = (onEGDSCardCarouselItem3 == null || (card11 = onEGDSCardCarouselItem3.getCard()) == null || (onEGDSImageCard11 = card11.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard11.getTitle();
            if (title == null) {
                title = "";
            }
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem4 = item.getOnEGDSCardCarouselItem();
            String subTitle = (onEGDSCardCarouselItem4 == null || (card10 = onEGDSCardCarouselItem4.getCard()) == null || (onEGDSImageCard10 = card10.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard10.getSubTitle();
            if (subTitle == null) {
                subTitle = "";
            }
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem5 = item.getOnEGDSCardCarouselItem();
            EnumC46996bm aspectRatio = (onEGDSCardCarouselItem5 == null || (card9 = onEGDSCardCarouselItem5.getCard()) == null || (onEGDSImageCard9 = card9.getOnEGDSImageCard()) == null || (image7 = onEGDSImageCard9.getImage()) == null) ? null : image7.getAspectRatio();
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem6 = item.getOnEGDSCardCarouselItem();
            String description = (onEGDSCardCarouselItem6 == null || (card8 = onEGDSCardCarouselItem6.getCard()) == null || (onEGDSImageCard8 = card8.getOnEGDSImageCard()) == null || (image6 = onEGDSImageCard8.getImage()) == null) ? null : image6.getDescription();
            String str3 = description == null ? "" : description;
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem7 = item.getOnEGDSCardCarouselItem();
            String url = (onEGDSCardCarouselItem7 == null || (card7 = onEGDSCardCarouselItem7.getCard()) == null || (onEGDSImageCard7 = card7.getOnEGDSImageCard()) == null || (image5 = onEGDSImageCard7.getImage()) == null) ? null : image5.getUrl();
            Iterator it4 = it;
            String str4 = url == null ? "" : url;
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem8 = item.getOnEGDSCardCarouselItem();
            String str5 = (onEGDSCardCarouselItem8 == null || (card6 = onEGDSCardCarouselItem8.getCard()) == null || (onEGDSImageCard6 = card6.getOnEGDSImageCard()) == null || (image4 = onEGDSImageCard6.getImage()) == null || (thumbnailClickAnalytics4 = image4.getThumbnailClickAnalytics()) == null) ? null : thumbnailClickAnalytics4.get__typename();
            String str6 = str5 != null ? str5 : "";
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem9 = item.getOnEGDSCardCarouselItem();
            String linkName = (onEGDSCardCarouselItem9 == null || (card5 = onEGDSCardCarouselItem9.getCard()) == null || (onEGDSImageCard5 = card5.getOnEGDSImageCard()) == null || (image3 = onEGDSImageCard5.getImage()) == null || (thumbnailClickAnalytics3 = image3.getThumbnailClickAnalytics()) == null || (clientSideAnalytics3 = thumbnailClickAnalytics3.getClientSideAnalytics()) == null) ? null : clientSideAnalytics3.getLinkName();
            String str7 = title;
            String str8 = linkName == null ? "" : linkName;
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem10 = item.getOnEGDSCardCarouselItem();
            String referrerId = (onEGDSCardCarouselItem10 == null || (card4 = onEGDSCardCarouselItem10.getCard()) == null || (onEGDSImageCard4 = card4.getOnEGDSImageCard()) == null || (image2 = onEGDSImageCard4.getImage()) == null || (thumbnailClickAnalytics2 = image2.getThumbnailClickAnalytics()) == null || (clientSideAnalytics2 = thumbnailClickAnalytics2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
            String str9 = subTitle;
            String str10 = referrerId == null ? "" : referrerId;
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem11 = item.getOnEGDSCardCarouselItem();
            if (onEGDSCardCarouselItem11 == null || (card3 = onEGDSCardCarouselItem11.getCard()) == null || (onEGDSImageCard3 = card3.getOnEGDSImageCard()) == null || (image = onEGDSImageCard3.getImage()) == null || (thumbnailClickAnalytics = image.getThumbnailClickAnalytics()) == null || (clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics()) == null) {
                arrayList = arrayList2;
                vr0Var = null;
            } else {
                vr0 eventType = clientSideAnalytics.getEventType();
                arrayList = arrayList2;
                vr0Var = eventType;
            }
            DestinationsGalleryQuery.Image image8 = new DestinationsGalleryQuery.Image(aspectRatio, str3, str4, new DestinationsGalleryQuery.ThumbnailClickAnalytics(str6, new ClientSideAnalytics(str8, str10, vr0Var)));
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem12 = item.getOnEGDSCardCarouselItem();
            String description2 = (onEGDSCardCarouselItem12 == null || (card2 = onEGDSCardCarouselItem12.getCard()) == null || (onEGDSImageCard2 = card2.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard2.getDescription();
            String str11 = description2 == null ? "" : description2;
            DiscoverDestinationsGalleryQuery.OnEGDSCardCarouselItem onEGDSCardCarouselItem13 = item.getOnEGDSCardCarouselItem();
            String id5 = (onEGDSCardCarouselItem13 == null || (card = onEGDSCardCarouselItem13.getCard()) == null || (onEGDSImageCard = card.getOnEGDSImageCard()) == null) ? null : onEGDSImageCard.getId();
            ArrayList arrayList3 = arrayList;
            arrayList3.add(new DestinationsGalleryQuery.Item(str, new DestinationsGalleryQuery.OnEGDSCardCarouselItem(id4, new DestinationsGalleryQuery.Card(str2, new DestinationsGalleryQuery.OnEGDSImageCard(str7, str9, image8, str11, id5 == null ? "" : id5)))));
            arrayList2 = arrayList3;
            it = it4;
        }
        return arrayList2;
    }

    /* renamed from: x */
    public static final ClientSideAnalytics m143762x(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.Impression impression;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (impression = propertyRecommendationsCard.getImpression()) == null) {
            return null;
        }
        return impression.getClientSideAnalytics();
    }

    /* renamed from: x0 */
    public static final String m143763x0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.m123365x0(listM221057c, 1)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.m123361v0(listM208341b)) == null || (lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage()) == null) {
            return null;
        }
        return lodgingEnrichedMessage.getValue();
    }

    @NotNull
    /* renamed from: x1 */
    public static final TripsSaveItem m143764x1(@NotNull PropertyRecommendationsCard.TripSaveItem tripSaveItem) {
        Intrinsics.checkNotNullParameter(tripSaveItem, "<this>");
        return new TripsSaveItem(tripSaveItem.getTripsSaveItem().getAttributes(), tripSaveItem.getTripsSaveItem().getInitialChecked(), tripSaveItem.getTripsSaveItem().getItemId(), tripSaveItem.getTripsSaveItem().getRemove(), tripSaveItem.getTripsSaveItem().getSave(), tripSaveItem.getTripsSaveItem().getSource(), tripSaveItem.getTripsSaveItem().getSubscriptionAttributes(), null, tripSaveItem.getTripsSaveItem().getCoachmark());
    }

    /* renamed from: y */
    public static final ClientSideAnalytics m143765y(@NotNull PropertyRecommendationsQuery.Card card) {
        PropertyRecommendationsCard.CardAction cardAction;
        PropertyRecommendationsCardAction propertyRecommendationsCardAction;
        PropertyRecommendationsCardAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard == null || (cardAction = propertyRecommendationsCard.getCardAction()) == null || (propertyRecommendationsCardAction = cardAction.getPropertyRecommendationsCardAction()) == null || (analytics = propertyRecommendationsCardAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: y0 */
    public static final String m143766y0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        DisplayPrice displayPrice;
        DisplayPrice.Price price;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.m123365x0(listM208341b, 1)) == null || (displayPrice = lineItem.getDisplayPrice()) == null || (price = displayPrice.getPrice()) == null) {
            return null;
        }
        return price.getFormatted();
    }

    /* renamed from: y1 */
    public static final DestinationsGalleryQuery.WishlistButton m143767y1(@NotNull DestinationRecommendationCard destinationRecommendationCard) {
        Intrinsics.checkNotNullParameter(destinationRecommendationCard, "<this>");
        DestinationRecommendationCard.WishlistButton wishlistButton = destinationRecommendationCard.getWishlistButton();
        if (wishlistButton != null) {
            return new DestinationsGalleryQuery.WishlistButton(wishlistButton.get__typename(), new WishlistToggle(wishlistButton.getWishlistToggle().getActiveIcon(), wishlistButton.getWishlistToggle().getInactiveIcon(), wishlistButton.getWishlistToggle().getClickAnalytics(), wishlistButton.getWishlistToggle().getImpression(), wishlistButton.getWishlistToggle().getIsSaved(), wishlistButton.getWishlistToggle().getPlaceId()));
        }
        return null;
    }

    /* renamed from: z */
    public static final PropertyRecommendationsCard.LegacyPrice m143768z(@NotNull PropertyRecommendationsQuery.Card card) {
        Intrinsics.checkNotNullParameter(card, "<this>");
        PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
        if (propertyRecommendationsCard != null) {
            return propertyRecommendationsCard.getLegacyPrice();
        }
        return null;
    }

    /* renamed from: z0 */
    public static final String m143769z0(@NotNull PropertyRecommendationsCard.LegacyPrice legacyPrice) {
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        DisplayPrice displayPrice;
        DisplayPrice.Price price;
        Intrinsics.checkNotNullParameter(legacyPrice, "<this>");
        List<PropertyPrice.DisplayMessage> listM221057c = legacyPrice.getPropertyPrice().m221057c();
        if (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.firstOrNull(listM208341b)) == null || (displayPrice = lineItem.getDisplayPrice()) == null || (price = displayPrice.getPrice()) == null) {
            return null;
        }
        return price.getFormatted();
    }

    /* renamed from: z1 */
    public static final WishlistButton m143770z1(@NotNull DestinationsGalleryQuery.Card1 card1) {
        WishlistToggle wishlistToggle;
        Intrinsics.checkNotNullParameter(card1, "<this>");
        DestinationsGalleryQuery.WishlistButton wishlistButton = card1.getWishlistButton();
        if (wishlistButton == null || (wishlistToggle = wishlistButton.getWishlistToggle()) == null) {
            return null;
        }
        boolean isSaved = wishlistToggle.getIsSaved();
        WishlistToggle.ActiveIcon activeIcon = wishlistToggle.getActiveIcon();
        Icon icon = activeIcon != null ? activeIcon.getIcon() : null;
        WishlistToggle.InactiveIcon inactiveIcon = wishlistToggle.getInactiveIcon();
        Icon icon2 = inactiveIcon != null ? inactiveIcon.getIcon() : null;
        ClientSideAnalytics clientSideAnalytics = wishlistToggle.getImpression().getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = wishlistToggle.getClickAnalytics().getClientSideAnalytics();
        String placeId = wishlistToggle.getPlaceId();
        if (placeId == null) {
            placeId = "";
        }
        return new WishlistButton(isSaved, icon, icon2, clientSideAnalytics, clientSideAnalytics2, placeId);
    }
}
