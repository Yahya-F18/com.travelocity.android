package p457nx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.op1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p496ox.C58480i;
import p496ox.C58485n;
import p587rx.APIPriceInsightsSubscriptionDetail;
import p719wx.C81025c;
import p756xx.APIDealsTrackingCard;
import qa.InterfaceC62145g;

/* compiled from: PriceInsightSubscriptionsQuery.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006*./-0'B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u00061"}, m122960d2 = {"Lnx/c;", "Lma/y0;", "Lnx/c$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/op1;", "trackingCardTypes", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nx.c, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PriceInsightSubscriptionsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<op1>> trackingCardTypes;

    /* compiled from: PriceInsightSubscriptionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lnx/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m175613a() {
            return "query priceInsightSubscriptions($context: ContextInput!, $trackingCardTypes: [InsightsTrackingCardType!]) { priceInsights(context: $context) { priceInsightsTrackingCarousel(trackingCardTypes: $trackingCardTypes) { heading elements { __typename ...APIPriceInsightsSubscriptionDetail } items { __typename ...APIDealsTrackingCard ...APIPriceInsightsSubscriptionDetail } } } }  fragment APIClientAccessibility on ClientAccessibility { text }  fragment APIPriceInsightsSubscriptionDetail on PriceInsightsCarouselTrackingCard { displayAnalyticsList { event referrerId } onClickAnalyticsList { referrerId linkName } primary secondaries subscriptionId displayIndex action { accessibility resource { value } target analytics { linkName referrerId } } livePriceUnavailableLabel { text icon { id token title theme size } } accessibility { __typename ...APIClientAccessibility } loadingLivePriceAccessibility { __typename ...APIClientAccessibility } livePriceUnavailableAccessibility { __typename ...APIClientAccessibility } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egcsClickStreamEvent on EGClickstreamAnalytics { event { __typename ...clickStreamEventFragment } payload }  fragment APIDealsTrackingCard on DealsTrackingCard { dealsTrackingCardAction: action { __typename ...shoppingProductJoinListContainer } dealsBadge { __typename ...egdsBadge } notificationBadge { visible } priceSection { mainPrice { __typename ...egdsStylizedText } primaryText { __typename ...egdsStylizedText } secondaryText { __typename ...egdsStylizedText } } dealsTrackingCardPrimary: primary { __typename ...egdsHeading } secondaries subscriptionId dealsTrackingAccessibility: accessibility { __typename ...APIClientAccessibility } displayAnalytics { __typename ...egcsClickStreamEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PriceInsightSubscriptionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lnx/c$b;", "Lma/y0$a;", "Lnx/c$e;", "priceInsights", "<init>", "(Lnx/c$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnx/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnx/c$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PriceInsights priceInsights;

        public Data(PriceInsights priceInsights) {
            this.priceInsights = priceInsights;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsights getPriceInsights() {
            return this.priceInsights;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.priceInsights, ((Data) other).priceInsights);
        }

        public int hashCode() {
            PriceInsights priceInsights = this.priceInsights;
            if (priceInsights == null) {
                return 0;
            }
            return priceInsights.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(priceInsights=" + this.priceInsights + ")";
        }
    }

    /* compiled from: PriceInsightSubscriptionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnx/c$c;", "", "", "__typename", "Lrx/s4;", "aPIPriceInsightsSubscriptionDetail", "<init>", "(Ljava/lang/String;Lrx/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/s4;", "()Lrx/s4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.c$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsSubscriptionDetail aPIPriceInsightsSubscriptionDetail;

        public Element(@NotNull String __typename, @NotNull APIPriceInsightsSubscriptionDetail aPIPriceInsightsSubscriptionDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsSubscriptionDetail, "aPIPriceInsightsSubscriptionDetail");
            this.__typename = __typename;
            this.aPIPriceInsightsSubscriptionDetail = aPIPriceInsightsSubscriptionDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsSubscriptionDetail getAPIPriceInsightsSubscriptionDetail() {
            return this.aPIPriceInsightsSubscriptionDetail;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsSubscriptionDetail, element.aPIPriceInsightsSubscriptionDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsSubscriptionDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", aPIPriceInsightsSubscriptionDetail=" + this.aPIPriceInsightsSubscriptionDetail + ")";
        }
    }

    /* compiled from: PriceInsightSubscriptionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lnx/c$d;", "", "", "__typename", "Lxx/a;", "aPIDealsTrackingCard", "Lrx/s4;", "aPIPriceInsightsSubscriptionDetail", "<init>", "(Ljava/lang/String;Lxx/a;Lrx/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxx/a;", "()Lxx/a;", "Lrx/s4;", "()Lrx/s4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.c$d, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final APIDealsTrackingCard aPIDealsTrackingCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final APIPriceInsightsSubscriptionDetail aPIPriceInsightsSubscriptionDetail;

        public Item(@NotNull String __typename, APIDealsTrackingCard c84309a, APIPriceInsightsSubscriptionDetail c66599s4) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.aPIDealsTrackingCard = c84309a;
            this.aPIPriceInsightsSubscriptionDetail = c66599s4;
        }

        /* renamed from: a, reason: from getter */
        public final APIDealsTrackingCard getAPIDealsTrackingCard() {
            return this.aPIDealsTrackingCard;
        }

        /* renamed from: b, reason: from getter */
        public final APIPriceInsightsSubscriptionDetail getAPIPriceInsightsSubscriptionDetail() {
            return this.aPIPriceInsightsSubscriptionDetail;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.aPIDealsTrackingCard, item.aPIDealsTrackingCard) && Intrinsics.m123810e(this.aPIPriceInsightsSubscriptionDetail, item.aPIPriceInsightsSubscriptionDetail);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            APIDealsTrackingCard c84309a = this.aPIDealsTrackingCard;
            int iHashCode2 = (iHashCode + (c84309a == null ? 0 : c84309a.hashCode())) * 31;
            APIPriceInsightsSubscriptionDetail c66599s4 = this.aPIPriceInsightsSubscriptionDetail;
            return iHashCode2 + (c66599s4 != null ? c66599s4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", aPIDealsTrackingCard=" + this.aPIDealsTrackingCard + ", aPIPriceInsightsSubscriptionDetail=" + this.aPIPriceInsightsSubscriptionDetail + ")";
        }
    }

    /* compiled from: PriceInsightSubscriptionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lnx/c$e;", "", "Lnx/c$f;", "priceInsightsTrackingCarousel", "<init>", "(Lnx/c$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnx/c$f;", "()Lnx/c$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.c$e, reason: from toString */
    public static final /* data */ class PriceInsights {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PriceInsightsTrackingCarousel priceInsightsTrackingCarousel;

        public PriceInsights(PriceInsightsTrackingCarousel priceInsightsTrackingCarousel) {
            this.priceInsightsTrackingCarousel = priceInsightsTrackingCarousel;
        }

        /* renamed from: a, reason: from getter */
        public final PriceInsightsTrackingCarousel getPriceInsightsTrackingCarousel() {
            return this.priceInsightsTrackingCarousel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceInsights) && Intrinsics.m123810e(this.priceInsightsTrackingCarousel, ((PriceInsights) other).priceInsightsTrackingCarousel);
        }

        public int hashCode() {
            PriceInsightsTrackingCarousel priceInsightsTrackingCarousel = this.priceInsightsTrackingCarousel;
            if (priceInsightsTrackingCarousel == null) {
                return 0;
            }
            return priceInsightsTrackingCarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsights(priceInsightsTrackingCarousel=" + this.priceInsightsTrackingCarousel + ")";
        }
    }

    /* compiled from: PriceInsightSubscriptionsQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lnx/c$f;", "", "", "heading", "", "Lnx/c$c;", "elements", "Lnx/c$d;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "getElements$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx.c$f, reason: from toString */
    public static final /* data */ class PriceInsightsTrackingCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element> elements;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public PriceInsightsTrackingCarousel(String str, @NotNull List<Element> elements, @NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(items, "items");
            this.heading = str;
            this.elements = elements;
            this.items = items;
        }

        @NotNull
        /* renamed from: a */
        public final List<Element> m175621a() {
            return this.elements;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: c */
        public final List<Item> m175623c() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceInsightsTrackingCarousel)) {
                return false;
            }
            PriceInsightsTrackingCarousel priceInsightsTrackingCarousel = (PriceInsightsTrackingCarousel) other;
            return Intrinsics.m123810e(this.heading, priceInsightsTrackingCarousel.heading) && Intrinsics.m123810e(this.elements, priceInsightsTrackingCarousel.elements) && Intrinsics.m123810e(this.items, priceInsightsTrackingCarousel.items);
        }

        public int hashCode() {
            String str = this.heading;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.elements.hashCode()) * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsightsTrackingCarousel(heading=" + this.heading + ", elements=" + this.elements + ", items=" + this.items + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriceInsightSubscriptionsQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<? extends op1>> trackingCardTypes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trackingCardTypes, "trackingCardTypes");
        this.context = context;
        this.trackingCardTypes = trackingCardTypes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C58480i.f232594a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<op1>> m175612b() {
        return this.trackingCardTypes;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m175613a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightSubscriptionsQuery)) {
            return false;
        }
        PriceInsightSubscriptionsQuery priceInsightSubscriptionsQuery = (PriceInsightSubscriptionsQuery) other;
        return Intrinsics.m123810e(this.context, priceInsightSubscriptionsQuery.context) && Intrinsics.m123810e(this.trackingCardTypes, priceInsightSubscriptionsQuery.trackingCardTypes);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.trackingCardTypes.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "daef0a10d543a8f374f8f1d3ee5bfdcca3059c6286d6e60e94cc28ac99168212";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "priceInsightSubscriptions";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C81025c.f334705a.m256277a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C58485n.f232604a.m182838a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PriceInsightSubscriptionsQuery(context=" + this.context + ", trackingCardTypes=" + this.trackingCardTypes + ")";
    }
}
