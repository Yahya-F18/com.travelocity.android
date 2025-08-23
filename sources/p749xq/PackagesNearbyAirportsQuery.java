package p749xq;

import br.C6902a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p785yq.C85889b;
import p785yq.C85892e;
import p819zq.NearbyAirportSelectionFragment;
import p819zq.NearbyAirportStandardMessagingCardFragment;
import qa.InterfaceC62145g;

/* compiled from: PackagesNearbyAirportsQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005)*$+'B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006,"}, m122960d2 = {"Lxq/a;", "Lma/y0;", "Lxq/a$c;", "Lmd0/u40;", "context", "", "sessionId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xq.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PackagesNearbyAirportsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f344636d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* compiled from: PackagesNearbyAirportsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/a$a;", "", "", "__typename", "Lzq/j1;", "nearbyAirportStandardMessagingCardFragment", "<init>", "(Ljava/lang/String;Lzq/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/j1;", "()Lzq/j1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.a$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final NearbyAirportStandardMessagingCardFragment nearbyAirportStandardMessagingCardFragment;

        public Card(@NotNull String __typename, @NotNull NearbyAirportStandardMessagingCardFragment nearbyAirportStandardMessagingCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(nearbyAirportStandardMessagingCardFragment, "nearbyAirportStandardMessagingCardFragment");
            this.__typename = __typename;
            this.nearbyAirportStandardMessagingCardFragment = nearbyAirportStandardMessagingCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NearbyAirportStandardMessagingCardFragment getNearbyAirportStandardMessagingCardFragment() {
            return this.nearbyAirportStandardMessagingCardFragment;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.nearbyAirportStandardMessagingCardFragment, card.nearbyAirportStandardMessagingCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.nearbyAirportStandardMessagingCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", nearbyAirportStandardMessagingCardFragment=" + this.nearbyAirportStandardMessagingCardFragment + ")";
        }
    }

    /* compiled from: PackagesNearbyAirportsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lxq/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m263452a() {
            return "query PackagesNearbyAirports($context: ContextInput!, $sessionId: String!) { nearbyAirportsSuggestion(context: $context, sessionId: $sessionId) { card { __typename ...nearbyAirportStandardMessagingCardFragment } sheet { __typename ...nearbyAirportSelectionFragment } } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment nearbyAirportStandardMessagingCardFragment on EGDSStandardMessagingCard { heading background graphic { __typename ...iconFragment } dismiss { __typename ...egdsDismissAction } message impressionTracking { __typename ...clientSideAnalytics } buttons { __typename ...uITertiaryButton } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsSheet on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } sheetType }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment EGDSHeadingFragment on EGDSHeading { accessibility text headingType __typename }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment date on Date { day month year }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment carSearchCriteriaFragment on CarSearchCriteria { primary { __typename ... on PrimaryCarCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment coordinates on Coordinates { latitude longitude }  fragment propertyDateRange on PropertyDateRange { checkInDate { __typename ...date } checkOutDate { __typename ...date } }  fragment primaryPropertyCriteria on PrimaryPropertyCriteria { destination { regionId regionName pinnedPropertyId coordinates { __typename ...coordinates } } dateRange { __typename ...propertyDateRange } flexSearchCriteria { flexibility { bound length unit } flexibleSearchRequirement searchRange { start { __typename ...date } end { __typename ...date } } } rooms { adults children { age } } }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment propertySearchCriteriaFragment on PropertySearchCriteria { primary { __typename ...primaryPropertyCriteria flexSearchCriteria { __typename ... on FlexibleSearchCriteria { flexibility { __typename ... on DatePeriod { bound length unit } } flexibleSearchRequirement searchRange { __typename ...dateRange } } } } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment flightSearchMultiItemShoppingAction on FlightSearchMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } journeyContinuationId multiItemSearchContext { flights { primary { tripType travelers { type age __typename } journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } } __typename } cars { __typename ...carSearchCriteriaFragment } properties { __typename ...propertySearchCriteriaFragment } __typename } __typename }  fragment nearbyAirportOptionsFragment on NearbyAirportOption { badge { __typename ...egdsStandardBadge } action { __typename ...UILinkActionFragment } primary { __typename ...EGDSHeadingFragment } secondaries { __typename ...EGDSStylizedTextFragment } tertiaries { __typename ...EGDSStylizedTextFragment } button { __typename ...uiPrimaryButton } multiItemShoppingAction { __typename ...flightSearchMultiItemShoppingAction } }  fragment nearbyAirportSelectionFragment on NearbyAirportSelection { sheet { __typename ...egdsSheet } sections { title airports { __typename ...nearbyAirportOptionsFragment } } title }";
        }

        public Companion() {
        }
    }

    /* compiled from: PackagesNearbyAirportsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxq/a$c;", "Lma/y0$a;", "Lxq/a$d;", "nearbyAirportsSuggestion", "<init>", "(Lxq/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lxq/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxq/a$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final NearbyAirportsSuggestion nearbyAirportsSuggestion;

        public Data(NearbyAirportsSuggestion nearbyAirportsSuggestion) {
            this.nearbyAirportsSuggestion = nearbyAirportsSuggestion;
        }

        /* renamed from: a, reason: from getter */
        public final NearbyAirportsSuggestion getNearbyAirportsSuggestion() {
            return this.nearbyAirportsSuggestion;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.nearbyAirportsSuggestion, ((Data) other).nearbyAirportsSuggestion);
        }

        public int hashCode() {
            NearbyAirportsSuggestion nearbyAirportsSuggestion = this.nearbyAirportsSuggestion;
            if (nearbyAirportsSuggestion == null) {
                return 0;
            }
            return nearbyAirportsSuggestion.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(nearbyAirportsSuggestion=" + this.nearbyAirportsSuggestion + ")";
        }
    }

    /* compiled from: PackagesNearbyAirportsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lxq/a$d;", "", "Lxq/a$a;", "card", "Lxq/a$e;", "sheet", "<init>", "(Lxq/a$a;Lxq/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxq/a$a;", "()Lxq/a$a;", "b", "Lxq/a$e;", "()Lxq/a$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.a$d, reason: from toString */
    public static final /* data */ class NearbyAirportsSuggestion {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Card card;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Sheet sheet;

        public NearbyAirportsSuggestion(Card card, Sheet sheet) {
            this.card = card;
            this.sheet = sheet;
        }

        /* renamed from: a, reason: from getter */
        public final Card getCard() {
            return this.card;
        }

        /* renamed from: b, reason: from getter */
        public final Sheet getSheet() {
            return this.sheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NearbyAirportsSuggestion)) {
                return false;
            }
            NearbyAirportsSuggestion nearbyAirportsSuggestion = (NearbyAirportsSuggestion) other;
            return Intrinsics.m123810e(this.card, nearbyAirportsSuggestion.card) && Intrinsics.m123810e(this.sheet, nearbyAirportsSuggestion.sheet);
        }

        public int hashCode() {
            Card card = this.card;
            int iHashCode = (card == null ? 0 : card.hashCode()) * 31;
            Sheet sheet = this.sheet;
            return iHashCode + (sheet != null ? sheet.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NearbyAirportsSuggestion(card=" + this.card + ", sheet=" + this.sheet + ")";
        }
    }

    /* compiled from: PackagesNearbyAirportsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/a$e;", "", "", "__typename", "Lzq/e1;", "nearbyAirportSelectionFragment", "<init>", "(Ljava/lang/String;Lzq/e1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/e1;", "()Lzq/e1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.a$e, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final NearbyAirportSelectionFragment nearbyAirportSelectionFragment;

        public Sheet(@NotNull String __typename, @NotNull NearbyAirportSelectionFragment nearbyAirportSelectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(nearbyAirportSelectionFragment, "nearbyAirportSelectionFragment");
            this.__typename = __typename;
            this.nearbyAirportSelectionFragment = nearbyAirportSelectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NearbyAirportSelectionFragment getNearbyAirportSelectionFragment() {
            return this.nearbyAirportSelectionFragment;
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
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.__typename, sheet.__typename) && Intrinsics.m123810e(this.nearbyAirportSelectionFragment, sheet.nearbyAirportSelectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.nearbyAirportSelectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(__typename=" + this.__typename + ", nearbyAirportSelectionFragment=" + this.nearbyAirportSelectionFragment + ")";
        }
    }

    public PackagesNearbyAirportsQuery(@NotNull ContextInput context, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.context = context;
        this.sessionId = sessionId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C85889b.f354201a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m263452a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesNearbyAirportsQuery)) {
            return false;
        }
        PackagesNearbyAirportsQuery packagesNearbyAirportsQuery = (PackagesNearbyAirportsQuery) other;
        return Intrinsics.m123810e(this.context, packagesNearbyAirportsQuery.context) && Intrinsics.m123810e(this.sessionId, packagesNearbyAirportsQuery.sessionId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.sessionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "97f18467fd69a4abed73cb4c27302bd31eaed5d44c5f1a11b2cc87be1691154a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PackagesNearbyAirports";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C6902a.f36120a.m29669a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C85892e.f354210a.m269700a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PackagesNearbyAirportsQuery(context=" + this.context + ", sessionId=" + this.sessionId + ")";
    }
}
