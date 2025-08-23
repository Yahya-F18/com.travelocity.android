package p709wm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import ke.ClientSideAnalytics;
import kn.C40898o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DiscoveryRecommendationContextInput;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p183dn.PropertyRecommendationsCard;
import p183dn.PropertyRecommendationsFooter;
import p183dn.PropertyRecommendationsHeading;
import p745xm.C83258e5;
import p745xm.C83390z4;
import qa.InterfaceC62145g;

/* compiled from: PropertyRecommendationsQuery.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00075@>;802BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\b>\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\b0\u0010\u0016¨\u0006F"}, m122960d2 = {"Lwm/o;", "Lma/y0;", "Lwm/o$c;", "Lmd0/nh0;", "contentSize", "Lmd0/u40;", "context", "", "Lmd0/si0;", "input", "Lmd0/ki0;", "offeringType", "", "placementId", "Lmd0/ri0;", "recommendationContext", "Lmd0/ti0;", "strategy", "configurationIdentifier", "<init>", "(Lmd0/nh0;Lmd0/u40;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/nh0;", "b", "()Lmd0/nh0;", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lmd0/ki0;", "e", "()Lmd0/ki0;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/ri0;", "g", "()Lmd0/ri0;", "Lmd0/ti0;", "h", "()Lmd0/ti0;", "i", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wm.o, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PropertyRecommendationsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f330660j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final nh0 contentSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<si0> input;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ki0 offeringType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DiscoveryRecommendationContextInput recommendationContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ti0 strategy;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configurationIdentifier;

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/o$a;", "", "", "__typename", "Ldn/o7;", "propertyRecommendationsCard", "<init>", "(Ljava/lang/String;Ldn/o7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/o7;", "()Ldn/o7;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PropertyRecommendationsCard propertyRecommendationsCard;

        public Card(@NotNull String __typename, PropertyRecommendationsCard propertyRecommendationsCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.propertyRecommendationsCard = propertyRecommendationsCard;
        }

        /* renamed from: a, reason: from getter */
        public final PropertyRecommendationsCard getPropertyRecommendationsCard() {
            return this.propertyRecommendationsCard;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.propertyRecommendationsCard, card.propertyRecommendationsCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PropertyRecommendationsCard propertyRecommendationsCard = this.propertyRecommendationsCard;
            return iHashCode + (propertyRecommendationsCard == null ? 0 : propertyRecommendationsCard.hashCode());
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", propertyRecommendationsCard=" + this.propertyRecommendationsCard + ")";
        }
    }

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwm/o$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m252813a() {
            return "query PropertyRecommendations($contentSize: DiscoveryCardContentSize!, $context: ContextInput!, $input: [DiscoveryRecommendationInputContext!]!, $offeringType: DiscoveryOfferingType!, $placementId: String!, $recommendationContext: DiscoveryRecommendationContextInput!, $strategy: DiscoveryRecommendationStrategy!, $configurationIdentifier: String!) { recommendationsModule(contentSize: $contentSize, context: $context, input: $input, offeringType: $offeringType, placementId: $placementId, recommendationContext: $recommendationContext, strategy: $strategy, configurationIdentifier: $configurationIdentifier) { __typename impression { __typename ...clientSideAnalytics } heading { __typename ...propertyRecommendationsHeading } footer { __typename ...propertyRecommendationsFooter } cards { __typename ...propertyRecommendationsCard } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment propertyRecommendationsHeading on DiscoveryHeading { __typename title titleAccessibilityLabel }  fragment propertyRecommendationsFooterAction on EGDSStandardLink { text action { target resource { value } analytics { __typename ...clientSideAnalytics } } }  fragment propertyRecommendationsFooter on DiscoveryFooterSection { action { __typename ...propertyRecommendationsFooterAction } }  fragment propertyRecommendationsCardMedia on DiscoveryMediaItem { __typename media { __typename ... on Image { __typename url } } }  fragment propertyRecommendationsCardRating on ProductRatingSummary { __typename primary accessibilityLabel supportingMessages { __typename ... on EGDSPlainText { __typename text } } }  fragment propertyRecommendationsCardAction on UILinkAction { __typename accessibility target resource { __typename value } analytics { __typename ...clientSideAnalytics } }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment propertyRecommendationsCard on GenericDiscoveryCard { __typename heading { __typename ...propertyRecommendationsHeading } media { __typename ...propertyRecommendationsCardMedia } rating { __typename ...propertyRecommendationsCardRating } cardAction { __typename ...propertyRecommendationsCardAction } impression { __typename ...clientSideAnalytics } legacyPrice { __typename ...propertyPrice } tripSaveItem { __typename ...tripsSaveItem } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwm/o$c;", "Lma/y0$a;", "Lwm/o$g;", "recommendationsModule", "<init>", "(Lwm/o$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwm/o$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwm/o$g;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final RecommendationsModule recommendationsModule;

        public Data(RecommendationsModule recommendationsModule) {
            this.recommendationsModule = recommendationsModule;
        }

        /* renamed from: a, reason: from getter */
        public final RecommendationsModule getRecommendationsModule() {
            return this.recommendationsModule;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.recommendationsModule, ((Data) other).recommendationsModule);
        }

        public int hashCode() {
            RecommendationsModule recommendationsModule = this.recommendationsModule;
            if (recommendationsModule == null) {
                return 0;
            }
            return recommendationsModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(recommendationsModule=" + this.recommendationsModule + ")";
        }
    }

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/o$d;", "", "", "__typename", "Ldn/j8;", "propertyRecommendationsFooter", "<init>", "(Ljava/lang/String;Ldn/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/j8;", "()Ldn/j8;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$d, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PropertyRecommendationsFooter propertyRecommendationsFooter;

        public Footer(@NotNull String __typename, PropertyRecommendationsFooter propertyRecommendationsFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.propertyRecommendationsFooter = propertyRecommendationsFooter;
        }

        /* renamed from: a, reason: from getter */
        public final PropertyRecommendationsFooter getPropertyRecommendationsFooter() {
            return this.propertyRecommendationsFooter;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.propertyRecommendationsFooter, footer.propertyRecommendationsFooter);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PropertyRecommendationsFooter propertyRecommendationsFooter = this.propertyRecommendationsFooter;
            return iHashCode + (propertyRecommendationsFooter == null ? 0 : propertyRecommendationsFooter.hashCode());
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", propertyRecommendationsFooter=" + this.propertyRecommendationsFooter + ")";
        }
    }

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/o$e;", "", "", "__typename", "Ldn/r8;", "propertyRecommendationsHeading", "<init>", "(Ljava/lang/String;Ldn/r8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/r8;", "()Ldn/r8;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$e, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyRecommendationsHeading propertyRecommendationsHeading;

        public Heading(@NotNull String __typename, @NotNull PropertyRecommendationsHeading propertyRecommendationsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyRecommendationsHeading, "propertyRecommendationsHeading");
            this.__typename = __typename;
            this.propertyRecommendationsHeading = propertyRecommendationsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyRecommendationsHeading getPropertyRecommendationsHeading() {
            return this.propertyRecommendationsHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.propertyRecommendationsHeading, heading.propertyRecommendationsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyRecommendationsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", propertyRecommendationsHeading=" + this.propertyRecommendationsHeading + ")";
        }
    }

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/o$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$f, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Impression(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impression.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: PropertyRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u001b\u0010#R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u0018\u0010%¨\u0006&"}, m122960d2 = {"Lwm/o$g;", "", "", "__typename", "Lwm/o$f;", "impression", "Lwm/o$e;", "heading", "Lwm/o$d;", "footer", "", "Lwm/o$a;", "cards", "<init>", "(Ljava/lang/String;Lwm/o$f;Lwm/o$e;Lwm/o$d;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lwm/o$f;", "d", "()Lwm/o$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwm/o$e;", "()Lwm/o$e;", "Lwm/o$d;", "()Lwm/o$d;", "Ljava/util/List;", "()Ljava/util/List;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.o$g, reason: from toString */
    public static final /* data */ class RecommendationsModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Impression impression;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Heading heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Footer footer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Card> cards;

        public RecommendationsModule(@NotNull String __typename, Impression impression, Heading heading, Footer footer, @NotNull List<Card> cards) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cards, "cards");
            this.__typename = __typename;
            this.impression = impression;
            this.heading = heading;
            this.footer = footer;
            this.cards = cards;
        }

        @NotNull
        /* renamed from: a */
        public final List<Card> m252821a() {
            return this.cards;
        }

        /* renamed from: b, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        /* renamed from: c, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        /* renamed from: d, reason: from getter */
        public final Impression getImpression() {
            return this.impression;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendationsModule)) {
                return false;
            }
            RecommendationsModule recommendationsModule = (RecommendationsModule) other;
            return Intrinsics.m123810e(this.__typename, recommendationsModule.__typename) && Intrinsics.m123810e(this.impression, recommendationsModule.impression) && Intrinsics.m123810e(this.heading, recommendationsModule.heading) && Intrinsics.m123810e(this.footer, recommendationsModule.footer) && Intrinsics.m123810e(this.cards, recommendationsModule.cards);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Impression impression = this.impression;
            int iHashCode2 = (iHashCode + (impression == null ? 0 : impression.hashCode())) * 31;
            Heading heading = this.heading;
            int iHashCode3 = (iHashCode2 + (heading == null ? 0 : heading.hashCode())) * 31;
            Footer footer = this.footer;
            return ((iHashCode3 + (footer != null ? footer.hashCode() : 0)) * 31) + this.cards.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendationsModule(__typename=" + this.__typename + ", impression=" + this.impression + ", heading=" + this.heading + ", footer=" + this.footer + ", cards=" + this.cards + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyRecommendationsQuery(@NotNull nh0 contentSize, @NotNull ContextInput context, @NotNull List<? extends si0> input, @NotNull ki0 offeringType, @NotNull String placementId, @NotNull DiscoveryRecommendationContextInput recommendationContext, @NotNull ti0 strategy, @NotNull String configurationIdentifier) {
        Intrinsics.checkNotNullParameter(contentSize, "contentSize");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(offeringType, "offeringType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(recommendationContext, "recommendationContext");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(configurationIdentifier, "configurationIdentifier");
        this.contentSize = contentSize;
        this.context = context;
        this.input = input;
        this.offeringType = offeringType;
        this.placementId = placementId;
        this.recommendationContext = recommendationContext;
        this.strategy = strategy;
        this.configurationIdentifier = configurationIdentifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getConfigurationIdentifier() {
        return this.configurationIdentifier;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C83390z4.f343871a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final nh0 getContentSize() {
        return this.contentSize;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d */
    public final List<si0> m252806d() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m252813a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ki0 getOfferingType() {
        return this.offeringType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyRecommendationsQuery)) {
            return false;
        }
        PropertyRecommendationsQuery propertyRecommendationsQuery = (PropertyRecommendationsQuery) other;
        return this.contentSize == propertyRecommendationsQuery.contentSize && Intrinsics.m123810e(this.context, propertyRecommendationsQuery.context) && Intrinsics.m123810e(this.input, propertyRecommendationsQuery.input) && this.offeringType == propertyRecommendationsQuery.offeringType && Intrinsics.m123810e(this.placementId, propertyRecommendationsQuery.placementId) && Intrinsics.m123810e(this.recommendationContext, propertyRecommendationsQuery.recommendationContext) && this.strategy == propertyRecommendationsQuery.strategy && Intrinsics.m123810e(this.configurationIdentifier, propertyRecommendationsQuery.configurationIdentifier);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DiscoveryRecommendationContextInput getRecommendationContext() {
        return this.recommendationContext;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ti0 getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return (((((((((((((this.contentSize.hashCode() * 31) + this.context.hashCode()) * 31) + this.input.hashCode()) * 31) + this.offeringType.hashCode()) * 31) + this.placementId.hashCode()) * 31) + this.recommendationContext.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.configurationIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f61448477bbda4f7872f3df0d6037e04715ab387e64e8452dc72c00fbb465879";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertyRecommendations";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C40898o.f159236a.m122650a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C83258e5.f343533a.m262644a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertyRecommendationsQuery(contentSize=" + this.contentSize + ", context=" + this.context + ", input=" + this.input + ", offeringType=" + this.offeringType + ", placementId=" + this.placementId + ", recommendationContext=" + this.recommendationContext + ", strategy=" + this.strategy + ", configurationIdentifier=" + this.configurationIdentifier + ")";
    }
}
