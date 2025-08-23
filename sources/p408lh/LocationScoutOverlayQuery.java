package p408lh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.LocationScoutOverlayRequestInput;
import md0.v33;
import mh.C52244d;
import mh.C52247g;
import org.jetbrains.annotations.NotNull;
import p447nh.LikeSocialInteractionElement;
import p447nh.PhotosSocialInteractionElement;
import p447nh.ReviewsSocialInteractionElement;
import p447nh.SaveSocialInteractionElement;
import p447nh.ShareSocialInteractionElement;
import ph.C60044b;
import qa.InterfaceC62145g;

/* compiled from: LocationScoutOverlayQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004(+,%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Llh/b;", "Lma/y0;", "Llh/b$b;", "Lmd0/u40;", "context", "Lmd0/ey1;", "locationScoutOverlayRequest", "<init>", "(Lmd0/u40;Lmd0/ey1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/ey1;", "()Lmd0/ey1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lh.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LocationScoutOverlayQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f176440d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocationScoutOverlayRequestInput locationScoutOverlayRequest;

    /* compiled from: LocationScoutOverlayQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Llh/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lh.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m138287a() {
            return "query LocationScoutOverlayQuery($context: ContextInput!, $locationScoutOverlayRequest: LocationScoutOverlayRequestInput!) { locationScoutOverlayQuery(context: $context, locationScoutOverlayRequest: $locationScoutOverlayRequest) { socialInteractionElements { __typename ...likeSocialInteractionElement ...shareSocialInteractionElement ...saveSocialInteractionElement ...reviewsSocialInteractionElement ...photosSocialInteractionElement } } }  fragment socialInteractionElementAnalyticEvent on SocialInteractionElementAnalyticEvent { eventName eventVersion payload }  fragment likeSocialInteractionElement on LikeSocialInteractionElement { accessibility count isSelected likeActionAnalytics { __typename ...socialInteractionElementAnalyticEvent } unlikeActionAnalytics { __typename ...socialInteractionElementAnalyticEvent } primaryIcon { id token description } selectedIcon { id description token } }  fragment shareSocialInteractionElement on ShareSocialInteractionElement { accessibility analytics { __typename ...socialInteractionElementAnalyticEvent } count primaryIcon { description id token } primaryText shareImage { __typename ... on Image { description url } } shareLink { value relativePath } shareMessage }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment saveSocialInteractionElement on SaveSocialInteractionElement { accessibility saveText savedText count propertyId socialInteractionTripsSaveItem { removeTripActionAnalytic { __typename ...socialInteractionElementAnalyticEvent } saveTripActionAnalytic { __typename ...socialInteractionElementAnalyticEvent } tripsSaveItem { __typename ...tripsSaveItem } } }  fragment coordinates on Coordinates { latitude longitude }  fragment propertyDateRange on PropertyDateRange { checkInDate { __typename ...date } checkOutDate { __typename ...date } }  fragment primaryPropertyCriteria on PrimaryPropertyCriteria { destination { regionId regionName pinnedPropertyId coordinates { __typename ...coordinates } } dateRange { __typename ...propertyDateRange } flexSearchCriteria { flexibility { bound length unit } flexibleSearchRequirement searchRange { start { __typename ...date } end { __typename ...date } } } rooms { adults children { age } } }  fragment reviewsSocialInteractionElement on ReviewsSocialInteractionElement { accessibility analytics { __typename ...socialInteractionElementAnalyticEvent } primaryIcon { __typename ... on EGDSStandardBadge { text theme } } primaryText propertyId propertySearchCriteria { __typename ...primaryPropertyCriteria } disclaimerText maxReviews toolbarHeader }  fragment photosSocialInteractionElement on PhotosSocialInteractionElement { accessibility analytics { __typename ...socialInteractionElementAnalyticEvent } primaryIcon { description id token } primaryText propertyId propertySearchCriteria { __typename ...primaryPropertyCriteria } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LocationScoutOverlayQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Llh/b$b;", "Lma/y0$a;", "Llh/b$c;", "locationScoutOverlayQuery", "<init>", "(Llh/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llh/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llh/b$c;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lh.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocationScoutOverlayQuery locationScoutOverlayQuery;

        public Data(@NotNull LocationScoutOverlayQuery locationScoutOverlayQuery) {
            Intrinsics.checkNotNullParameter(locationScoutOverlayQuery, "locationScoutOverlayQuery");
            this.locationScoutOverlayQuery = locationScoutOverlayQuery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LocationScoutOverlayQuery getLocationScoutOverlayQuery() {
            return this.locationScoutOverlayQuery;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.locationScoutOverlayQuery, ((Data) other).locationScoutOverlayQuery);
        }

        public int hashCode() {
            return this.locationScoutOverlayQuery.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(locationScoutOverlayQuery=" + this.locationScoutOverlayQuery + ")";
        }
    }

    /* compiled from: LocationScoutOverlayQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Llh/b$c;", "", "", "Llh/b$d;", "socialInteractionElements", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lh.b$c, reason: from toString */
    public static final /* data */ class LocationScoutOverlayQuery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SocialInteractionElement> socialInteractionElements;

        public LocationScoutOverlayQuery(@NotNull List<SocialInteractionElement> socialInteractionElements) {
            Intrinsics.checkNotNullParameter(socialInteractionElements, "socialInteractionElements");
            this.socialInteractionElements = socialInteractionElements;
        }

        @NotNull
        /* renamed from: a */
        public final List<SocialInteractionElement> m138289a() {
            return this.socialInteractionElements;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LocationScoutOverlayQuery) && Intrinsics.m123810e(this.socialInteractionElements, ((LocationScoutOverlayQuery) other).socialInteractionElements);
        }

        public int hashCode() {
            return this.socialInteractionElements.hashCode();
        }

        @NotNull
        public String toString() {
            return "LocationScoutOverlayQuery(socialInteractionElements=" + this.socialInteractionElements + ")";
        }
    }

    /* compiled from: LocationScoutOverlayQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b\u001f\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b\u001c\u0010)¨\u0006*"}, m122960d2 = {"Llh/b$d;", "", "", "__typename", "Lnh/a;", "likeSocialInteractionElement", "Lnh/x;", "shareSocialInteractionElement", "Lnh/r;", "saveSocialInteractionElement", "Lnh/l;", "reviewsSocialInteractionElement", "Lnh/g;", "photosSocialInteractionElement", "<init>", "(Ljava/lang/String;Lnh/a;Lnh/x;Lnh/r;Lnh/l;Lnh/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lnh/a;", "()Lnh/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnh/x;", "e", "()Lnh/x;", "d", "Lnh/r;", "()Lnh/r;", "Lnh/l;", "()Lnh/l;", "Lnh/g;", "()Lnh/g;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lh.b$d, reason: from toString */
    public static final /* data */ class SocialInteractionElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LikeSocialInteractionElement likeSocialInteractionElement;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ShareSocialInteractionElement shareSocialInteractionElement;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SaveSocialInteractionElement saveSocialInteractionElement;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ReviewsSocialInteractionElement reviewsSocialInteractionElement;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PhotosSocialInteractionElement photosSocialInteractionElement;

        public SocialInteractionElement(@NotNull String __typename, LikeSocialInteractionElement likeSocialInteractionElement, ShareSocialInteractionElement shareSocialInteractionElement, SaveSocialInteractionElement saveSocialInteractionElement, ReviewsSocialInteractionElement reviewsSocialInteractionElement, PhotosSocialInteractionElement photosSocialInteractionElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.likeSocialInteractionElement = likeSocialInteractionElement;
            this.shareSocialInteractionElement = shareSocialInteractionElement;
            this.saveSocialInteractionElement = saveSocialInteractionElement;
            this.reviewsSocialInteractionElement = reviewsSocialInteractionElement;
            this.photosSocialInteractionElement = photosSocialInteractionElement;
        }

        /* renamed from: a, reason: from getter */
        public final LikeSocialInteractionElement getLikeSocialInteractionElement() {
            return this.likeSocialInteractionElement;
        }

        /* renamed from: b, reason: from getter */
        public final PhotosSocialInteractionElement getPhotosSocialInteractionElement() {
            return this.photosSocialInteractionElement;
        }

        /* renamed from: c, reason: from getter */
        public final ReviewsSocialInteractionElement getReviewsSocialInteractionElement() {
            return this.reviewsSocialInteractionElement;
        }

        /* renamed from: d, reason: from getter */
        public final SaveSocialInteractionElement getSaveSocialInteractionElement() {
            return this.saveSocialInteractionElement;
        }

        /* renamed from: e, reason: from getter */
        public final ShareSocialInteractionElement getShareSocialInteractionElement() {
            return this.shareSocialInteractionElement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SocialInteractionElement)) {
                return false;
            }
            SocialInteractionElement socialInteractionElement = (SocialInteractionElement) other;
            return Intrinsics.m123810e(this.__typename, socialInteractionElement.__typename) && Intrinsics.m123810e(this.likeSocialInteractionElement, socialInteractionElement.likeSocialInteractionElement) && Intrinsics.m123810e(this.shareSocialInteractionElement, socialInteractionElement.shareSocialInteractionElement) && Intrinsics.m123810e(this.saveSocialInteractionElement, socialInteractionElement.saveSocialInteractionElement) && Intrinsics.m123810e(this.reviewsSocialInteractionElement, socialInteractionElement.reviewsSocialInteractionElement) && Intrinsics.m123810e(this.photosSocialInteractionElement, socialInteractionElement.photosSocialInteractionElement);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LikeSocialInteractionElement likeSocialInteractionElement = this.likeSocialInteractionElement;
            int iHashCode2 = (iHashCode + (likeSocialInteractionElement == null ? 0 : likeSocialInteractionElement.hashCode())) * 31;
            ShareSocialInteractionElement shareSocialInteractionElement = this.shareSocialInteractionElement;
            int iHashCode3 = (iHashCode2 + (shareSocialInteractionElement == null ? 0 : shareSocialInteractionElement.hashCode())) * 31;
            SaveSocialInteractionElement saveSocialInteractionElement = this.saveSocialInteractionElement;
            int iHashCode4 = (iHashCode3 + (saveSocialInteractionElement == null ? 0 : saveSocialInteractionElement.hashCode())) * 31;
            ReviewsSocialInteractionElement reviewsSocialInteractionElement = this.reviewsSocialInteractionElement;
            int iHashCode5 = (iHashCode4 + (reviewsSocialInteractionElement == null ? 0 : reviewsSocialInteractionElement.hashCode())) * 31;
            PhotosSocialInteractionElement photosSocialInteractionElement = this.photosSocialInteractionElement;
            return iHashCode5 + (photosSocialInteractionElement != null ? photosSocialInteractionElement.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SocialInteractionElement(__typename=" + this.__typename + ", likeSocialInteractionElement=" + this.likeSocialInteractionElement + ", shareSocialInteractionElement=" + this.shareSocialInteractionElement + ", saveSocialInteractionElement=" + this.saveSocialInteractionElement + ", reviewsSocialInteractionElement=" + this.reviewsSocialInteractionElement + ", photosSocialInteractionElement=" + this.photosSocialInteractionElement + ")";
        }
    }

    public LocationScoutOverlayQuery(@NotNull ContextInput context, @NotNull LocationScoutOverlayRequestInput locationScoutOverlayRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationScoutOverlayRequest, "locationScoutOverlayRequest");
        this.context = context;
        this.locationScoutOverlayRequest = locationScoutOverlayRequest;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C52244d.f209177a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LocationScoutOverlayRequestInput getLocationScoutOverlayRequest() {
        return this.locationScoutOverlayRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m138287a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationScoutOverlayQuery)) {
            return false;
        }
        LocationScoutOverlayQuery locationScoutOverlayQuery = (LocationScoutOverlayQuery) other;
        return Intrinsics.m123810e(this.context, locationScoutOverlayQuery.context) && Intrinsics.m123810e(this.locationScoutOverlayRequest, locationScoutOverlayQuery.locationScoutOverlayRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.locationScoutOverlayRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "782e9c6983c2d360d493fdf00fc2057ca5fcd619b114cc56b10f3a95264da2e0";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LocationScoutOverlayQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C60044b.f238737a.m187528a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C52247g.f209186a.m164319a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LocationScoutOverlayQuery(context=" + this.context + ", locationScoutOverlayRequest=" + this.locationScoutOverlayRequest + ")";
    }
}
