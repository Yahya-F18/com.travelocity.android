package bb0;

import cb0.C7824e;
import cb0.C7827h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import fb0.C26716b;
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

/* compiled from: SharedUIAndroid_ScheduleTripItemQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*.-'B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b-\u0010,R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u0010\r¨\u00061"}, m122960d2 = {"Lbb0/b;", "Lma/y0;", "Lbb0/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "date", "itemId", "tripId", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bb0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_ScheduleTripItemQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f32675f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> date;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* compiled from: SharedUIAndroid_ScheduleTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbb0/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m27606a() {
            return "query SharedUIAndroid_ScheduleTripItem($context: ContextInput!, $date: String, $itemId: String, $tripId: String!) { tripScheduleItem(context: $context) { scheduleTripItem(context: $context, date: $date, itemId: $itemId, tripId: $tripId) { __typename ...scheduleTripItem } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUISavedBadge on TripsUISavedBadge { accessibility icon { __typename ...icon } size text }  fragment tripsUIPlannedItemCardBadge on TripsUIPlannedItemCardBadge { __typename ...egdsStandardBadge ...tripsUISavedBadge }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIExternalItemImageRating on TripsUIExternalItemImageRating { accessibility rating { __typename ...image } text trailingText }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment tripsUIExternalItemIconRating on TripsUIExternalItemIconRating { accessibility text trailingText rating { __typename ...egdsIconRating } }  fragment tripsUIExternalRating on TripsUIExternalRating { __typename ...tripsUIExternalItemImageRating ...tripsUIExternalItemIconRating }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILinkActionButton on TripsUILinkActionButton { button { __typename ...tripsUIButton } linkAction { __typename ...tripsUiLinkAction } }  fragment tripsGraphQLPair on GraphQLPair { key value }  fragment tripsUIScheduleItemPrimer on TripsUIScheduleItemPrimer { itemId schedulingData { __typename ...tripsGraphQLPair } tripId }  fragment tripsUIScheduleItemButton on TripsUIScheduleItemButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIScheduleItemPrimer } }  fragment tripsUIScheduleItemContentButton on TripsUIScheduleItemContentButton { __typename ...tripsUILinkActionButton ...tripsUIScheduleItemButton }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUIScheduleItemReplayCard on TripsUIScheduleItemReplayCard { background badge { __typename ...tripsUIPlannedItemCardBadge } identifier logo { __typename ...image } media { __typename ...image } primary rating { __typename ...tripsUIExternalRating } secondaries { __typename ...tripsUIEnrichedSecondary } }  fragment date on Date { day month year }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment EGDSBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ...clientSideAnalytics } deselectAnalytics { __typename ...clientSideAnalytics } selected selectedText value }  fragment tripsUIPillFragment on TripsUIPill { accessibility deselectAnalytics { __typename ...tripsUIClickstreamAnalytics } disabled icon { __typename ...icon } identifier primary selectAnalytics { __typename ...tripsUIClickstreamAnalytics } selected value }  fragment tripsUIFlexibleDateOffsetOptions on TripsUIFlexibleDateOffsetOptions { pills { __typename ...EGDSBasicPillFragment } pillsList { __typename ...tripsUIPillFragment } }  fragment tripsUIDateSelectorBottomContainer on TripsUIDateSelectorBottomContainer { __typename ...tripsUIFlexibleDateOffsetOptions }  fragment tripsDateSelectorClickstreamAnalytics on TripsUIDateSelectorClickstreamAnalytics { closeAnalytics { __typename ...tripsUIClickstreamAnalytics } nextPageAnalytics { __typename ...tripsUIClickstreamAnalytics } previousPageAnalytics { __typename ...tripsUIClickstreamAnalytics } submitAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDateSelectorAnalytics on TripsUIDateSelectorAnalytics { closeAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIDateSelectorAttributes on TripsUIDateSelectorAttributes { startDateInputLabel endDateInputLabel startDate { __typename ...date } endDate { __typename ...date } locale minDateRange maxDateRange midnightBookingOffset daysBookableInAdvance bottomContainer { __typename ...tripsUIDateSelectorBottomContainer } buttonText clickstreamAnalytics { __typename ...tripsDateSelectorClickstreamAnalytics } analytics { __typename ...tripsUIDateSelectorAnalytics } isSingleDateSelection }  fragment tripsUIDateSelector on TripsUIDateSelector { analytics { __typename ...tripsUIClickstreamAnalytics } attributes { __typename ...tripsUIDateSelectorAttributes } icon { __typename ...icon } identifier label required value }  fragment tripsUIOption on TripsUIOption { changeAnalytics { __typename ...tripsUIClickstreamAnalytics } identifier label selected value }  fragment tripsUISelect on TripsUISelect { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } disabled errorMessage icon { __typename ...icon } identifier label options { __typename ...tripsUIOption } readOnly required value }  fragment tripsUIScheduleItemContent on TripsUIScheduleItemContent { buttons { __typename ...tripsUIScheduleItemContentButton } card { __typename ...tripsUIScheduleItemReplayCard } date { __typename ...tripsUIDateSelector } endTime { __typename ...tripsUISelect } startTime { __typename ...tripsUISelect } }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIScheduleItemCardSheet on TripsUIScheduleItemCardSheet { content { __typename ...tripsUIScheduleItemContent } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIScheduleItemCard on TripsUIScheduleItemCard { background badge { __typename ...tripsUIPlannedItemCardBadge } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } identifier logo { __typename ...image } media { __typename ...image } primary rating { __typename ...tripsUIExternalRating } scheduleItemAction { __typename ...tripsUIScheduleItemCardSheet } secondaries { __typename ...tripsUIEnrichedSecondary } trailingButton { __typename ...tripsUITertiaryButton } }  fragment tripsUISchedulableItemsListSection on TripsUISchedulableItemsListSection { identifier items { __typename ...tripsUIScheduleItemCard } title }  fragment tripsUISchedulableItemsSection on TripsUISchedulableItemsSection { __typename ...tripsUISchedulableItemsListSection }  fragment tripsUISchedulableItemsListContent on TripsUISchedulableItemsListContent { sections { __typename ...tripsUISchedulableItemsSection } }  fragment tripsUIScheduleItemEmptyStateResponse on TripsUIScheduleItemEmptyStateResponse { action { __typename ...tripsUILinkActionButton } graphic { __typename ...UIGraphicFragment } primary secondaries }  fragment tripsUIScheduleItemErrorStateResponse on TripsUIScheduleItemErrorStateResponse { primary }  fragment scheduleTripItem on TripsUITripScheduleItemResponse { __typename ...tripsUISchedulableItemsListContent ...tripsUIScheduleItemContent ...tripsUIScheduleItemEmptyStateResponse ...tripsUIScheduleItemErrorStateResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_ScheduleTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbb0/b$b;", "Lma/y0$a;", "Lbb0/b$d;", "tripScheduleItem", "<init>", "(Lbb0/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbb0/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbb0/b$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.b$b, reason: from toString */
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

    /* compiled from: SharedUIAndroid_ScheduleTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbb0/b$c;", "", "", "__typename", "Ldb0/a;", "scheduleTripItem", "<init>", "(Ljava/lang/String;Ldb0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/a;", "()Ldb0/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.b$c, reason: from toString */
    public static final /* data */ class ScheduleTripItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final db0.ScheduleTripItem scheduleTripItem;

        public ScheduleTripItem(@NotNull String __typename, @NotNull db0.ScheduleTripItem scheduleTripItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(scheduleTripItem, "scheduleTripItem");
            this.__typename = __typename;
            this.scheduleTripItem = scheduleTripItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final db0.ScheduleTripItem getScheduleTripItem() {
            return this.scheduleTripItem;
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
            if (!(other instanceof ScheduleTripItem)) {
                return false;
            }
            ScheduleTripItem scheduleTripItem = (ScheduleTripItem) other;
            return Intrinsics.m123810e(this.__typename, scheduleTripItem.__typename) && Intrinsics.m123810e(this.scheduleTripItem, scheduleTripItem.scheduleTripItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.scheduleTripItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScheduleTripItem(__typename=" + this.__typename + ", scheduleTripItem=" + this.scheduleTripItem + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ScheduleTripItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lbb0/b$d;", "", "Lbb0/b$c;", "scheduleTripItem", "<init>", "(Lbb0/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbb0/b$c;", "()Lbb0/b$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bb0.b$d, reason: from toString */
    public static final /* data */ class TripScheduleItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ScheduleTripItem scheduleTripItem;

        public TripScheduleItem(@NotNull ScheduleTripItem scheduleTripItem) {
            Intrinsics.checkNotNullParameter(scheduleTripItem, "scheduleTripItem");
            this.scheduleTripItem = scheduleTripItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ScheduleTripItem getScheduleTripItem() {
            return this.scheduleTripItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripScheduleItem) && Intrinsics.m123810e(this.scheduleTripItem, ((TripScheduleItem) other).scheduleTripItem);
        }

        public int hashCode() {
            return this.scheduleTripItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripScheduleItem(scheduleTripItem=" + this.scheduleTripItem + ")";
        }
    }

    public SharedUIAndroid_ScheduleTripItemQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> date, @NotNull AbstractC46506w0<String> itemId, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.context = context;
        this.date = date;
        this.itemId = itemId;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C7824e.f40166a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m27603b() {
        return this.date;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m27604c() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m27606a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_ScheduleTripItemQuery)) {
            return false;
        }
        SharedUIAndroid_ScheduleTripItemQuery sharedUIAndroid_ScheduleTripItemQuery = (SharedUIAndroid_ScheduleTripItemQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_ScheduleTripItemQuery.context) && Intrinsics.m123810e(this.date, sharedUIAndroid_ScheduleTripItemQuery.date) && Intrinsics.m123810e(this.itemId, sharedUIAndroid_ScheduleTripItemQuery.itemId) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_ScheduleTripItemQuery.tripId);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.date.hashCode()) * 31) + this.itemId.hashCode()) * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4a0904a9b60c0a0f1b3c72208888667d0604d0778f45e504cb4ccf65e9fa4e41";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_ScheduleTripItem";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C26716b.f97693a.m79237a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C7827h.f40175a.m32269a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_ScheduleTripItemQuery(context=" + this.context + ", date=" + this.date + ", itemId=" + this.itemId + ", tripId=" + this.tripId + ")";
    }
}
