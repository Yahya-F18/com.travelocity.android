package bb0;

import cb0.C7820a;
import cb0.C7823d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import db0.TripsUITripScheduleItemResponse;
import fb0.C26715a;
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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_ScheduleItineraryItemQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*/-'B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b/\u0010,¨\u00061"}, m122960d2 = {"Lbb0/a;", "Lma/y0;", "Lbb0/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "date", "itineraryId", "itineraryItemId", "<init>", "(Lmd0/u40;Lma/w0;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bb0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_ScheduleItineraryItemQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f32665f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> date;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itineraryId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itineraryItemId;

    /* compiled from: SharedUIAndroid_ScheduleItineraryItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbb0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m27597a() {
            return "query SharedUIAndroid_ScheduleItineraryItem($context: ContextInput!, $date: String, $itineraryId: String!, $itineraryItemId: String) { tripScheduleItem(context: $context) { scheduleItineraryItem(context: $context, date: $date, itineraryId: $itineraryId, itineraryItemId: $itineraryItemId) { __typename ...tripsUITripScheduleItemResponse } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILinkActionButton on TripsUILinkActionButton { button { __typename ...tripsUIButton } linkAction { __typename ...tripsUiLinkAction } }  fragment tripsGraphQLPair on GraphQLPair { key value }  fragment tripsUIScheduleItemPrimer on TripsUIScheduleItemPrimer { itemId schedulingData { __typename ...tripsGraphQLPair } tripId }  fragment tripsUIScheduleItemButton on TripsUIScheduleItemButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIScheduleItemPrimer } }  fragment tripsUIScheduleItemContentButton on TripsUIScheduleItemContentButton { __typename ...tripsUILinkActionButton ...tripsUIScheduleItemButton }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUISavedBadge on TripsUISavedBadge { accessibility icon { __typename ...icon } size text }  fragment tripsUIPlannedItemCardBadge on TripsUIPlannedItemCardBadge { __typename ...egdsStandardBadge ...tripsUISavedBadge }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIExternalItemImageRating on TripsUIExternalItemImageRating { accessibility rating { __typename ...image } text trailingText }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment tripsUIExternalItemIconRating on TripsUIExternalItemIconRating { accessibility text trailingText rating { __typename ...egdsIconRating } }  fragment tripsUIExternalRating on TripsUIExternalRating { __typename ...tripsUIExternalItemImageRating ...tripsUIExternalItemIconRating }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUIScheduleItemReplayCard on TripsUIScheduleItemReplayCard { background badge { __typename ...tripsUIPlannedItemCardBadge } identifier logo { __typename ...image } media { __typename ...image } primary rating { __typename ...tripsUIExternalRating } secondaries { __typename ...tripsUIEnrichedSecondary } }  fragment date on Date { day month year }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment EGDSBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ...clientSideAnalytics } deselectAnalytics { __typename ...clientSideAnalytics } selected selectedText value }  fragment tripsUIPillFragment on TripsUIPill { accessibility deselectAnalytics { __typename ...tripsUIClickstreamAnalytics } disabled icon { __typename ...icon } identifier primary selectAnalytics { __typename ...tripsUIClickstreamAnalytics } selected value }  fragment tripsUIFlexibleDateOffsetOptions on TripsUIFlexibleDateOffsetOptions { pills { __typename ...EGDSBasicPillFragment } pillsList { __typename ...tripsUIPillFragment } }  fragment tripsUIDateSelectorBottomContainer on TripsUIDateSelectorBottomContainer { __typename ...tripsUIFlexibleDateOffsetOptions }  fragment tripsDateSelectorClickstreamAnalytics on TripsUIDateSelectorClickstreamAnalytics { closeAnalytics { __typename ...tripsUIClickstreamAnalytics } nextPageAnalytics { __typename ...tripsUIClickstreamAnalytics } previousPageAnalytics { __typename ...tripsUIClickstreamAnalytics } submitAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDateSelectorAnalytics on TripsUIDateSelectorAnalytics { closeAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIDateSelectorAttributes on TripsUIDateSelectorAttributes { startDateInputLabel endDateInputLabel startDate { __typename ...date } endDate { __typename ...date } locale minDateRange maxDateRange midnightBookingOffset daysBookableInAdvance bottomContainer { __typename ...tripsUIDateSelectorBottomContainer } buttonText clickstreamAnalytics { __typename ...tripsDateSelectorClickstreamAnalytics } analytics { __typename ...tripsUIDateSelectorAnalytics } isSingleDateSelection }  fragment tripsUIDateSelector on TripsUIDateSelector { analytics { __typename ...tripsUIClickstreamAnalytics } attributes { __typename ...tripsUIDateSelectorAttributes } icon { __typename ...icon } identifier label required value }  fragment tripsUIOption on TripsUIOption { changeAnalytics { __typename ...tripsUIClickstreamAnalytics } identifier label selected value }  fragment tripsUISelect on TripsUISelect { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } disabled errorMessage icon { __typename ...icon } identifier label options { __typename ...tripsUIOption } readOnly required value }  fragment tripsUIScheduleItemContent on TripsUIScheduleItemContent { buttons { __typename ...tripsUIScheduleItemContentButton } card { __typename ...tripsUIScheduleItemReplayCard } date { __typename ...tripsUIDateSelector } endTime { __typename ...tripsUISelect } startTime { __typename ...tripsUISelect } }  fragment tripsUIScheduleItemEmptyStateResponse on TripsUIScheduleItemEmptyStateResponse { action { __typename ...tripsUILinkActionButton } graphic { __typename ...UIGraphicFragment } primary secondaries }  fragment tripsUIScheduleItemErrorStateResponse on TripsUIScheduleItemErrorStateResponse { primary }  fragment tripsUITripScheduleItemResponse on TripsUITripScheduleItemResponse { __typename ...tripsUIScheduleItemContent ...tripsUIScheduleItemEmptyStateResponse ...tripsUIScheduleItemErrorStateResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_ScheduleItineraryItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbb0/a$b;", "Lma/y0$a;", "Lbb0/a$d;", "tripScheduleItem", "<init>", "(Lbb0/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbb0/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbb0/a$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripScheduleItem tripScheduleItem;

        public Data(@NotNull TripScheduleItem tripScheduleItem) {
            Intrinsics.checkNotNullParameter(tripScheduleItem, "tripScheduleItem");
            this.tripScheduleItem = tripScheduleItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripScheduleItem getTripScheduleItem() {
            return this.tripScheduleItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripScheduleItem, ((Data) other).tripScheduleItem);
        }

        public int hashCode() {
            return this.tripScheduleItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripScheduleItem=" + this.tripScheduleItem + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ScheduleItineraryItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbb0/a$c;", "", "", "__typename", "Ldb0/q1;", "tripsUITripScheduleItemResponse", "<init>", "(Ljava/lang/String;Ldb0/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/q1;", "()Ldb0/q1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.a$c, reason: from toString */
    public static final /* data */ class ScheduleItineraryItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITripScheduleItemResponse tripsUITripScheduleItemResponse;

        public ScheduleItineraryItem(@NotNull String __typename, @NotNull TripsUITripScheduleItemResponse tripsUITripScheduleItemResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITripScheduleItemResponse, "tripsUITripScheduleItemResponse");
            this.__typename = __typename;
            this.tripsUITripScheduleItemResponse = tripsUITripScheduleItemResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITripScheduleItemResponse getTripsUITripScheduleItemResponse() {
            return this.tripsUITripScheduleItemResponse;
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
            if (!(other instanceof ScheduleItineraryItem)) {
                return false;
            }
            ScheduleItineraryItem scheduleItineraryItem = (ScheduleItineraryItem) other;
            return Intrinsics.m123810e(this.__typename, scheduleItineraryItem.__typename) && Intrinsics.m123810e(this.tripsUITripScheduleItemResponse, scheduleItineraryItem.tripsUITripScheduleItemResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITripScheduleItemResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScheduleItineraryItem(__typename=" + this.__typename + ", tripsUITripScheduleItemResponse=" + this.tripsUITripScheduleItemResponse + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ScheduleItineraryItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lbb0/a$d;", "", "Lbb0/a$c;", "scheduleItineraryItem", "<init>", "(Lbb0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbb0/a$c;", "()Lbb0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.a$d, reason: from toString */
    public static final /* data */ class TripScheduleItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ScheduleItineraryItem scheduleItineraryItem;

        public TripScheduleItem(@NotNull ScheduleItineraryItem scheduleItineraryItem) {
            Intrinsics.checkNotNullParameter(scheduleItineraryItem, "scheduleItineraryItem");
            this.scheduleItineraryItem = scheduleItineraryItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ScheduleItineraryItem getScheduleItineraryItem() {
            return this.scheduleItineraryItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripScheduleItem) && Intrinsics.m123810e(this.scheduleItineraryItem, ((TripScheduleItem) other).scheduleItineraryItem);
        }

        public int hashCode() {
            return this.scheduleItineraryItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripScheduleItem(scheduleItineraryItem=" + this.scheduleItineraryItem + ")";
        }
    }

    public SharedUIAndroid_ScheduleItineraryItemQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> date, @NotNull String itineraryId, @NotNull AbstractC46506w0<String> itineraryItemId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        Intrinsics.checkNotNullParameter(itineraryItemId, "itineraryItemId");
        this.context = context;
        this.date = date;
        this.itineraryId = itineraryId;
        this.itineraryItemId = itineraryItemId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C7820a.f40156a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m27594b() {
        return this.date;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getItineraryId() {
        return this.itineraryId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m27596d() {
        return this.itineraryItemId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m27597a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_ScheduleItineraryItemQuery)) {
            return false;
        }
        SharedUIAndroid_ScheduleItineraryItemQuery sharedUIAndroid_ScheduleItineraryItemQuery = (SharedUIAndroid_ScheduleItineraryItemQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_ScheduleItineraryItemQuery.context) && Intrinsics.m123810e(this.date, sharedUIAndroid_ScheduleItineraryItemQuery.date) && Intrinsics.m123810e(this.itineraryId, sharedUIAndroid_ScheduleItineraryItemQuery.itineraryId) && Intrinsics.m123810e(this.itineraryItemId, sharedUIAndroid_ScheduleItineraryItemQuery.itineraryItemId);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.date.hashCode()) * 31) + this.itineraryId.hashCode()) * 31) + this.itineraryItemId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e35b9683b78f1a403977ca04a60bb0dd3728b1c8f7ed202dcbd38441bd31dc39";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_ScheduleItineraryItem";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C26715a.f97688a.m79236a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C7823d.f40165a.m32262a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_ScheduleItineraryItemQuery(context=" + this.context + ", date=" + this.date + ", itineraryId=" + this.itineraryId + ", itineraryItemId=" + this.itineraryItemId + ")";
    }
}
