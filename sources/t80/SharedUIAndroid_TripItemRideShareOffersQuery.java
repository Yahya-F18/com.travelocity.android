package t80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.TripsUIRideShareDeviceInfoInput;
import md0.TripsUIRideShareLocationInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import u80.C75064e;
import u80.C75067h;
import v80.TripItemRideShareOffersSuccess;
import v80.TripsUITripItemRideShareOffersErrorResponse;
import x80.C81822b;

/* compiled from: SharedUIAndroid_TripItemRideShareOffersQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004.31+BU\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b2\u0010\u0011R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b.\u00105R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0006¢\u0006\f\n\u0004\b0\u00104\u001a\u0004\b3\u00105R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b1\u00105¨\u00067"}, m122960d2 = {"Lt80/b;", "Lma/y0;", "Lt80/b$b;", "Lmd0/u40;", "context", "", "tripId", "tripItemId", "Lma/w0;", "Lmd0/zj4;", "deviceInfo", "Lmd0/ak4;", "pickupLocation", "dropoffLocation", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Lma/w0;", "()Lma/w0;", "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t80.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItemRideShareOffersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f288175h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripItemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUIRideShareDeviceInfoInput> deviceInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUIRideShareLocationInput> pickupLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUIRideShareLocationInput> dropoffLocation;

    /* compiled from: SharedUIAndroid_TripItemRideShareOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lt80/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m224324a() {
            return "query SharedUIAndroid_TripItemRideShareOffers($context: ContextInput!, $tripId: String!, $tripItemId: String!, $deviceInfo: TripsUIRideShareDeviceInfoInput, $pickupLocation: TripsUIRideShareLocationInput, $dropoffLocation: TripsUIRideShareLocationInput) { tripItemRideShare(context: $context, tripId: $tripId, tripItemId: $tripItemId) { offers(deviceInfo: $deviceInfo, pickupLocation: $pickupLocation, dropoffLocation: $dropoffLocation) { __typename ...tripItemRideShareOffersSuccess ...tripsUITripItemRideShareOffersErrorResponse } } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment tripsUIIconText on TripsUIIconText { accessibility icon { __typename ...iconFragment } text }  fragment tripsUITripItemRideShareOfferPrimary on TripsUITripItemRideShareOfferPrimary { iconText { __typename ...tripsUIIconText } text }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUITripItemRideShareOfferCard on TripsUITripItemRideShareOfferCard { action { __typename ...tripsUiLinkAction } graphic { __typename ...UIGraphicFragment } primary { __typename ...tripsUITripItemRideShareOfferPrimary } secondaries { __typename ...tripsUIEnrichedSecondary } trailingIcon { __typename ...icon } }  fragment tripItemRideShareOffersSuccess on TripsUITripItemRideShareOffersSuccessResponse { heading impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } offerCards { __typename ...tripsUITripItemRideShareOfferCard } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITripItemRideShareOffersErrorResponse on TripsUITripItemRideShareOffersErrorResponse { primary secondaries graphic { __typename ...UIGraphicFragment } button { __typename ...tripsUIButton } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItemRideShareOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lt80/b$b;", "Lma/y0$a;", "Lt80/b$d;", "tripItemRideShare", "<init>", "(Lt80/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lt80/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt80/b$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemRideShare tripItemRideShare;

        public Data(@NotNull TripItemRideShare tripItemRideShare) {
            Intrinsics.checkNotNullParameter(tripItemRideShare, "tripItemRideShare");
            this.tripItemRideShare = tripItemRideShare;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemRideShare getTripItemRideShare() {
            return this.tripItemRideShare;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItemRideShare, ((Data) other).tripItemRideShare);
        }

        public int hashCode() {
            return this.tripItemRideShare.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItemRideShare=" + this.tripItemRideShare + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemRideShareOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lt80/b$c;", "", "", "__typename", "Lv80/a;", "tripItemRideShareOffersSuccess", "Lv80/i0;", "tripsUITripItemRideShareOffersErrorResponse", "<init>", "(Ljava/lang/String;Lv80/a;Lv80/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lv80/a;", "()Lv80/a;", "Lv80/i0;", "()Lv80/i0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.b$c, reason: from toString */
    public static final /* data */ class Offers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripItemRideShareOffersSuccess tripItemRideShareOffersSuccess;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUITripItemRideShareOffersErrorResponse tripsUITripItemRideShareOffersErrorResponse;

        public Offers(@NotNull String __typename, TripItemRideShareOffersSuccess tripItemRideShareOffersSuccess, TripsUITripItemRideShareOffersErrorResponse tripsUITripItemRideShareOffersErrorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripItemRideShareOffersSuccess = tripItemRideShareOffersSuccess;
            this.tripsUITripItemRideShareOffersErrorResponse = tripsUITripItemRideShareOffersErrorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripItemRideShareOffersSuccess getTripItemRideShareOffersSuccess() {
            return this.tripItemRideShareOffersSuccess;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUITripItemRideShareOffersErrorResponse getTripsUITripItemRideShareOffersErrorResponse() {
            return this.tripsUITripItemRideShareOffersErrorResponse;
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
            if (!(other instanceof Offers)) {
                return false;
            }
            Offers offers = (Offers) other;
            return Intrinsics.m123810e(this.__typename, offers.__typename) && Intrinsics.m123810e(this.tripItemRideShareOffersSuccess, offers.tripItemRideShareOffersSuccess) && Intrinsics.m123810e(this.tripsUITripItemRideShareOffersErrorResponse, offers.tripsUITripItemRideShareOffersErrorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripItemRideShareOffersSuccess tripItemRideShareOffersSuccess = this.tripItemRideShareOffersSuccess;
            int iHashCode2 = (iHashCode + (tripItemRideShareOffersSuccess == null ? 0 : tripItemRideShareOffersSuccess.hashCode())) * 31;
            TripsUITripItemRideShareOffersErrorResponse tripsUITripItemRideShareOffersErrorResponse = this.tripsUITripItemRideShareOffersErrorResponse;
            return iHashCode2 + (tripsUITripItemRideShareOffersErrorResponse != null ? tripsUITripItemRideShareOffersErrorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Offers(__typename=" + this.__typename + ", tripItemRideShareOffersSuccess=" + this.tripItemRideShareOffersSuccess + ", tripsUITripItemRideShareOffersErrorResponse=" + this.tripsUITripItemRideShareOffersErrorResponse + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemRideShareOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lt80/b$d;", "", "Lt80/b$c;", "offers", "<init>", "(Lt80/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt80/b$c;", "()Lt80/b$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.b$d, reason: from toString */
    public static final /* data */ class TripItemRideShare {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Offers offers;

        public TripItemRideShare(@NotNull Offers offers) {
            Intrinsics.checkNotNullParameter(offers, "offers");
            this.offers = offers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Offers getOffers() {
            return this.offers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripItemRideShare) && Intrinsics.m123810e(this.offers, ((TripItemRideShare) other).offers);
        }

        public int hashCode() {
            return this.offers.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItemRideShare(offers=" + this.offers + ")";
        }
    }

    public SharedUIAndroid_TripItemRideShareOffersQuery(@NotNull ContextInput context, @NotNull String tripId, @NotNull String tripItemId, @NotNull AbstractC46506w0<TripsUIRideShareDeviceInfoInput> deviceInfo, @NotNull AbstractC46506w0<TripsUIRideShareLocationInput> pickupLocation, @NotNull AbstractC46506w0<TripsUIRideShareLocationInput> dropoffLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(pickupLocation, "pickupLocation");
        Intrinsics.checkNotNullParameter(dropoffLocation, "dropoffLocation");
        this.context = context;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.deviceInfo = deviceInfo;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C75064e.f303085a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<TripsUIRideShareDeviceInfoInput> m224319b() {
        return this.deviceInfo;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TripsUIRideShareLocationInput> m224320c() {
        return this.dropoffLocation;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<TripsUIRideShareLocationInput> m224321d() {
        return this.pickupLocation;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m224324a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItemRideShareOffersQuery)) {
            return false;
        }
        SharedUIAndroid_TripItemRideShareOffersQuery sharedUIAndroid_TripItemRideShareOffersQuery = (SharedUIAndroid_TripItemRideShareOffersQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItemRideShareOffersQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripItemRideShareOffersQuery.tripId) && Intrinsics.m123810e(this.tripItemId, sharedUIAndroid_TripItemRideShareOffersQuery.tripItemId) && Intrinsics.m123810e(this.deviceInfo, sharedUIAndroid_TripItemRideShareOffersQuery.deviceInfo) && Intrinsics.m123810e(this.pickupLocation, sharedUIAndroid_TripItemRideShareOffersQuery.pickupLocation) && Intrinsics.m123810e(this.dropoffLocation, sharedUIAndroid_TripItemRideShareOffersQuery.dropoffLocation);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.deviceInfo.hashCode()) * 31) + this.pickupLocation.hashCode()) * 31) + this.dropoffLocation.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "143972a3948bd74be4a837b1823a20b9acb99d2100fe9ebb7f2016f78cb1029d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItemRideShareOffers";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C81822b.f338383a.m259205a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C75067h.f303094a.m235317a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItemRideShareOffersQuery(context=" + this.context + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", deviceInfo=" + this.deviceInfo + ", pickupLocation=" + this.pickupLocation + ", dropoffLocation=" + this.dropoffLocation + ")";
    }
}
