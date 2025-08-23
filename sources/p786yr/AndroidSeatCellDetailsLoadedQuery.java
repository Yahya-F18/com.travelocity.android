package p786yr;

import as.FlightsSeatCellDetailsLoadedFragment;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.i91;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p161cs.C20584a;
import p820zr.C88414a;
import p820zr.C88420d;
import qa.InterfaceC62145g;

/* compiled from: AndroidSeatCellDetailsLoadedQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,03*B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b3\u00102¨\u00065"}, m122960d2 = {"Lyr/a;", "Lma/y0;", "Lyr/a$b;", "Lmd0/u40;", "context", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Lmd0/b01;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/b01;", "()Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yr.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class AndroidSeatCellDetailsLoadedQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f354639f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAncillaryCriteriaInput ancillaryCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: AndroidSeatCellDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lyr/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m269973a() {
            return "query AndroidSeatCellDetailsLoaded($context: ContextInput!, $ancillaryCriteria: FlightsAncillaryCriteriaInput!, $queryState: FlightsQueryState, $shoppingContext: ShoppingContextInput) { flightsAncillary(context: $context, ancillaryCriteria: $ancillaryCriteria, queryState: $queryState, shoppingContext: $shoppingContext) { seatCellDetails { __typename ...FlightsSeatCellDetailsLoadedFragment } } }  fragment FlightsIconFragment on Icon { description id size theme title token withBackground }  fragment EGDSTextIconListFragment on EGDSTextIconList { egdsElementId listItems { text accessibilityLabel subText style icon { __typename ...FlightsIconFragment } } size }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment ClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment FlightAmenitiesFragment on FlightAmenities { amenities { __typename ...EGDSTextIconListFragment } title { __typename ...EGDSSpannableTextFragment } displayAnalytics { __typename ...ClientSideAnalyticsFragment } }  fragment EGDSTextStandardListItemFragment on EGDSTextStandardListItem { text __typename }  fragment EGDSTextIconListItemFragment on EGDSTextIconListItem { icon { __typename ...iconFragment } text __typename }  fragment EGDSTextListItemFragment on EGDSTextListItem { __typename ...EGDSTextStandardListItemFragment ...EGDSTextIconListItemFragment }  fragment EGDSUnorderedListFragment on EGDSUnorderedList { listItems { __typename ...EGDSTextListItemFragment } textListSize: size __typename }  fragment FlightsSeatFeaturesFragment on FlightSeatFeatures { title { __typename ...EGDSSpannableTextFragment } features { __typename ...EGDSUnorderedListFragment } displayAnalytics { __typename ...ClientSideAnalyticsFragment } }  fragment ImageFragment on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...ClientSideAnalyticsFragment } }  fragment FlightMediaItemfragment on FlightMediaItem { media { __typename ...ImageFragment } }  fragment FlightsSeatCarouselFragment on EGDSCarousel { carouselId items { __typename ... on EGDSMediaCarouselItem { media { __typename ...FlightMediaItemfragment } } } }  fragment FlightsSeatImagesFragment on FlightSeatImages { displayAnalytics { __typename ...ClientSideAnalyticsFragment } images { __typename ...FlightsSeatCarouselFragment } }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment FlightsInfoMessagingPresentationFragment on FlightsInfoMessagingPresentation { icon { __typename ...FlightsIconFragment } message title egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsResourceLinkAction on FlightsResourceLinkAction { __typename analyticsList { linkName referrerId } }  fragment FlightsClientActionFragment on FlightsClientAction { __typename accessibility ... on FlightsCreditSelectionAction { originalBookingId } ...FlightsResourceLinkAction }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment FlightsStepperActionFragment on FlightsStepperAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } nextStep }  fragment FlightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } resource { value } }  fragment FlightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment FlightClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsExperienceActionButtonFragment on FlightsExperienceActionButton { accessibility analytics { __typename ...ClientSideAnalyticsFragment } clientAction { __typename ...FlightsClientActionFragment ...FlightsSelectionActionFragment ...FlightsStepperActionFragment ...FlightResourceLinkActionFragment ...FlightsTriggerDialogOrSheetAction ...FlightClickActionFragment } disabled icon { __typename ...FlightsIconFragment } iconPosition egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } primary style width }  fragment FlightsToolbarActionItemFragment on EGDSToolbarActionItem { accessibility clickAnalytics analytics { __typename ...ClientSideAnalyticsFragment } isEnabled navigationType title { __typename ...EGDSSpannableTextFragment } icon { __typename ...FlightsIconFragment } }  fragment FlightsDialogSpannableToolbarFragment on EGDSDialogSpannableToolbar { closeText navigationType title actions { __typename ...FlightsToolbarActionItemFragment } }  fragment FlightsSpannableDialogFragment on EGDSSpannableDialog { closeAnalytics { __typename ...ClientSideAnalyticsFragment } toolbar { __typename ...FlightsDialogSpannableToolbarFragment } }  fragment FlightSeatDetailsDialogFragment on EGDSDialog { __typename ...FlightsSpannableDialogFragment }  fragment FlightsSeatDetailsDialogFragment on FlightsDialog { dialog { __typename ...FlightSeatDetailsDialogFragment } dialogId displayAnalytics { __typename ...ClientSideAnalyticsFragment } dynamicDialogId }  fragment FlightsExpandableBottomSheetFragment on FlightsExpandableBottomSheet { collapseAnalytics { __typename ...ClientSideAnalyticsFragment } expandAnalytics { __typename ...ClientSideAnalyticsFragment } }  fragment FlightsSeatDetailsDialogSheetFragment on FlightsDialogSheet { dialog { __typename ...FlightsSeatDetailsDialogFragment } dialogId dynamicDialogId sheetInfo { __typename ...FlightsExpandableBottomSheetFragment } }  fragment FlightsSeatCellDetailsLoadedFragment on FlightsSeatCellDetailsLoaded { content { __typename ... on FlightsSeatAncillaryMediaContentSuccess { airplaneAmenities { __typename ...FlightAmenitiesFragment } seatFeatures { __typename ...FlightsSeatFeaturesFragment } seatImages { __typename ...FlightsSeatImagesFragment } displayAnalytics { __typename ...ClientSideAnalyticsFragment } mediaContentNotAvailable { __typename ...FlightsInfoMessagingPresentationFragment } } ... on FlightsSeatAncillaryMediaContentError { displayAnalytics { __typename ...ClientSideAnalyticsFragment } icon { __typename ...FlightsIconFragment } reloadButton { __typename ...FlightsExperienceActionButtonFragment } subText text } } seatDetailsWrapper { __typename ...FlightsSeatDetailsDialogSheetFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidSeatCellDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyr/a$b;", "Lma/y0$a;", "Lyr/a$c;", "flightsAncillary", "<init>", "(Lyr/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lyr/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyr/a$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillary flightsAncillary;

        public Data(@NotNull FlightsAncillary flightsAncillary) {
            Intrinsics.checkNotNullParameter(flightsAncillary, "flightsAncillary");
            this.flightsAncillary = flightsAncillary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillary getFlightsAncillary() {
            return this.flightsAncillary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsAncillary, ((Data) other).flightsAncillary);
        }

        public int hashCode() {
            return this.flightsAncillary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsAncillary=" + this.flightsAncillary + ")";
        }
    }

    /* compiled from: AndroidSeatCellDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lyr/a$c;", "", "Lyr/a$d;", "seatCellDetails", "<init>", "(Lyr/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyr/a$d;", "()Lyr/a$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.a$c, reason: from toString */
    public static final /* data */ class FlightsAncillary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SeatCellDetails seatCellDetails;

        public FlightsAncillary(SeatCellDetails seatCellDetails) {
            this.seatCellDetails = seatCellDetails;
        }

        /* renamed from: a, reason: from getter */
        public final SeatCellDetails getSeatCellDetails() {
            return this.seatCellDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsAncillary) && Intrinsics.m123810e(this.seatCellDetails, ((FlightsAncillary) other).seatCellDetails);
        }

        public int hashCode() {
            SeatCellDetails seatCellDetails = this.seatCellDetails;
            if (seatCellDetails == null) {
                return 0;
            }
            return seatCellDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillary(seatCellDetails=" + this.seatCellDetails + ")";
        }
    }

    /* compiled from: AndroidSeatCellDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/a$d;", "", "", "__typename", "Las/s2;", "flightsSeatCellDetailsLoadedFragment", "<init>", "(Ljava/lang/String;Las/s2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/s2;", "()Las/s2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.a$d, reason: from toString */
    public static final /* data */ class SeatCellDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment;

        public SeatCellDetails(@NotNull String __typename, FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsSeatCellDetailsLoadedFragment = flightsSeatCellDetailsLoadedFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsSeatCellDetailsLoadedFragment getFlightsSeatCellDetailsLoadedFragment() {
            return this.flightsSeatCellDetailsLoadedFragment;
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
            if (!(other instanceof SeatCellDetails)) {
                return false;
            }
            SeatCellDetails seatCellDetails = (SeatCellDetails) other;
            return Intrinsics.m123810e(this.__typename, seatCellDetails.__typename) && Intrinsics.m123810e(this.flightsSeatCellDetailsLoadedFragment, seatCellDetails.flightsSeatCellDetailsLoadedFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = this.flightsSeatCellDetailsLoadedFragment;
            return iHashCode + (flightsSeatCellDetailsLoadedFragment == null ? 0 : flightsSeatCellDetailsLoadedFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "SeatCellDetails(__typename=" + this.__typename + ", flightsSeatCellDetailsLoadedFragment=" + this.flightsSeatCellDetailsLoadedFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSeatCellDetailsLoadedQuery(@NotNull ContextInput context, @NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.ancillaryCriteria = ancillaryCriteria;
        this.queryState = queryState;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsAncillaryCriteriaInput getAncillaryCriteria() {
        return this.ancillaryCriteria;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C88414a.f366013a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<i91> m269971c() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m269972d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m269973a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSeatCellDetailsLoadedQuery)) {
            return false;
        }
        AndroidSeatCellDetailsLoadedQuery androidSeatCellDetailsLoadedQuery = (AndroidSeatCellDetailsLoadedQuery) other;
        return Intrinsics.m123810e(this.context, androidSeatCellDetailsLoadedQuery.context) && Intrinsics.m123810e(this.ancillaryCriteria, androidSeatCellDetailsLoadedQuery.ancillaryCriteria) && Intrinsics.m123810e(this.queryState, androidSeatCellDetailsLoadedQuery.queryState) && Intrinsics.m123810e(this.shoppingContext, androidSeatCellDetailsLoadedQuery.shoppingContext);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.ancillaryCriteria.hashCode()) * 31) + this.queryState.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "25b1a1ba7ed1fd4d0dba4335bf2dfa2cae4693d9c9fca5eebb2fca1b482231bd";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AndroidSeatCellDetailsLoaded";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C20584a.f70916a.m60361a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C88420d.f366029a.m278177a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidSeatCellDetailsLoadedQuery(context=" + this.context + ", ancillaryCriteria=" + this.ancillaryCriteria + ", queryState=" + this.queryState + ", shoppingContext=" + this.shoppingContext + ")";
    }
}
