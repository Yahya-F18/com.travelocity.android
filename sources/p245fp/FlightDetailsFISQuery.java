package p245fp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gp.C30524a;
import gp.C30528e;
import jp.C37723a;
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
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailSelectedJourneyDetailsInformation;
import p415lq.FlightsActionableErrorMessaging;
import qa.InterfaceC62145g;

/* compiled from: FlightDetailsFISQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005/234,BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b2\u00101R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00101R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b3\u00101¨\u00066"}, m122960d2 = {"Lfp/a;", "Lma/y0;", "Lfp/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/hq1;", "insuranceCriteria", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightDetailsFISQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f102317g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;

    /* compiled from: FlightDetailsFISQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lfp/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m82556a() {
            return "query FlightDetailsFISQuery($context: ContextInput!, $flightsDetailComponentsCriteria: FlightsDetailComponentsCriteriaInput, $flightsDetailCriteria: FlightsDetailCriteriaInput, $shoppingContext: ShoppingContextInput, $insuranceCriteria: InsuranceCriteriaInput) { flightsDetail(context: $context, flightsDetailComponentsCriteria: $flightsDetailComponentsCriteria, flightsDetailCriteria: $flightsDetailCriteria, queryState: LOADED, shoppingContext: $shoppingContext, insuranceCriteria: $insuranceCriteria) { flightsSelectedJourneyInformation { __typename ...FlightsDetailSelectedJourneyDetailsInformation } serverErrorMessaging { __typename ...FlightsActionableErrorMessaging } } }  fragment FlightsDetailMarkFragment on Mark { description id markSize: size url { __typename ... on HttpURI { __typename relativePath value } } }  fragment FlightsDetailPhrasePartFragment on FlightsPhrasePart { text styles }  fragment FlightsDetailMarkPhrasesFragment on FlightsMarkPhrases { accessibility mark { __typename ...FlightsDetailMarkFragment } text { completeText delimeter items { __typename ...FlightsDetailPhrasePartFragment } } }  fragment FlightsDetailClientSideAnalytics on ClientSideAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsDetailEGDSDialogFragment on EGDSDialog { __typename ... on EGDSFullScreenDialog { toolbar { title closeText } closeAnalytics { __typename ...FlightsDetailClientSideAnalytics } } }  fragment FlightsDetailDialogFragment on FlightsDialog { dialogId dynamicDialogId dialog { __typename ...FlightsDetailEGDSDialogFragment } displayAnalytics { __typename ...FlightsDetailClientSideAnalytics } }  fragment FlightsDetailClientActionFragment on FlightsClientAction { analyticsList { __typename ...FlightsDetailClientSideAnalytics } accessibility }  fragment FlightsDetailDialogTriggerTypeFragment on FlightsDialogTriggerType { __typename ... on FlightsExperienceActionButton { accessibility analytics { __typename ...FlightsDetailClientSideAnalytics } clientAction { __typename ...FlightsDetailClientActionFragment } primary style width } }  fragment FlightsDetailExperienceDialogTriggerFragment on FlightsExperienceDialogTrigger { dialogAction trigger { __typename ...FlightsDetailDialogTriggerTypeFragment } }  fragment FlightsDetailEGDSPlainText on EGDSPlainText { text accessibility }  fragment FlightsClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } eventType urls }  fragment icon on Icon { id description size token theme title spotLight }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment FlightsIconAndLabelFragment on FlightsIconAndLabel { theme displayAnalyticsList { __typename ...FlightsClientSideAnalyticsFragment } accessibility icon { __typename ...icon } label subLabel subText { __typename ...EGDSStylizedTextFragment } }  fragment FlightDetailEGDSStylizedText on EGDSStylizedText { accessibility text theme weight size }  fragment FlightsDetailCoordinateInformationSearch on CoordinateInformation { flightDetailsWarningInfo { __typename ...FlightsIconAndLabelFragment } subtitle isLayoverAirport titleAndAccessibilityMessage { flightsMessageAndAccessibilityA11yMessage: accessibilityMessage text weight } terminal { __typename ...FlightsDetailEGDSPlainText } journeyDateTime { __typename ...FlightDetailEGDSStylizedText } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment EGClickstreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalytics on FlightsClickStreamAnalytics { event { __typename ...EGClickstreamEvent } payload }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment flightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility egcsAnalytics { __typename ...FlightsClickStreamAnalytics } resource { value } target }  fragment FlightExperienceActionLinkFragment on FlightsExperienceActionLink { accessibility primary disabled egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalytics } icon { __typename ...iconFragment } iconPosition clientAction { __typename ...flightResourceLinkActionFragment } }  fragment FlightsLabelAndLinkFragment on FlightsLabelAndLink { label { __typename ...egdsSpannableText } linkInfo { __typename ...FlightExperienceActionLinkFragment } }  fragment FlightsDetailLabelAndValueFragment on FlightsLabelAndValue { label value accessibilityMessage }  fragment FlightsDetailEgdsTextFragment on EGDSText { __typename ... on EGDSPlainText { text } ... on EGDSStylizedText { decorative text theme weight stylizedSize: size } }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment FlightsDetailEGDSBadgeFragment on EGDSStandardBadge { accessibility impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } size text theme }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment FlightsDetailEGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...UILinkActionFragment } disabled standardLinkIcon: icon { __typename ...icon } iconPosition size text }  fragment FlightsDetailJourneyDetailsBadgeFragment on JourneyDetailsBadge { label { __typename ...FlightsDetailEgdsTextFragment } badge { __typename ...FlightsDetailEGDSBadgeFragment } link { __typename ...FlightsDetailEGDSStandardLinkFragment } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment FlightsDetailJourneyAmenitiesFragment on FlightsJourneyAmenities { accessibilityMessage amenities { __typename ...FlightsIconAndLabelFragment } analytics { __typename ...FlightsAnalytics } title { __typename ...egdsStylizedText } }  fragment FlightsDetailConnectionInformationFragment on FlightsConnectionInformation { flightsConnection { airlineDetails { __typename ...FlightsDetailMarkPhrasesFragment } connectionDeparture { __typename ...FlightsDetailCoordinateInformationSearch } duration durationAccessibilityMessage airlineInfo flightInfoLinks { __typename ...FlightsLabelAndLinkFragment } connectionArrival { __typename ...FlightsDetailCoordinateInformationSearch } detailList { __typename ...FlightsDetailLabelAndValueFragment } badge { __typename ...FlightsDetailJourneyDetailsBadgeFragment } journeyAmenities { __typename ...FlightsDetailJourneyAmenitiesFragment } } }  fragment FlightsDetailAdditionalInformationFragment on AdditionalInformation { layoverInfo { __typename ...FlightsIconAndLabelFragment } }  fragment FlightsDetailJourneySectionFragment on JourneySection { sectionLabel { __typename ...FlightsDetailEGDSPlainText } journeyConnectionInformation { __typename ... on FlightsConnectionInformation { __typename ...FlightsDetailConnectionInformationFragment } ... on AdditionalInformation { __typename ...FlightsDetailAdditionalInformationFragment } } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsDetailInterlineFragment on FlightsImagePlacard { heading image { __typename ...image } imageSize onViewedAnalyticsList { __typename ...clientSideAnalytics } }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment FlightsAction on FlightsAction { displayAnalytics { __typename ...FlightsAnalytics } accessibilityMessage analyticsList { __typename ...FlightsAnalytics } displayAction flightsDetailCriteria { journeyContinuationId } journeySearchCriteria { __typename ...flightsJourneySearchCriteria } type displayType stepIndicator { journeyContinuationId } shoppingContext { __typename ...shoppingContext } relativeURI { relativePath value __typename } }  fragment changeFlightDialog on FlightsDialogChangeFlight { __typename title message animation displayedAnalytics { __typename ...FlightsAnalytics } actions { __typename ...FlightsAction } }  fragment flightsDialogPresentation on FlightsDialogPresentation { __typename ...changeFlightDialog }  fragment flightsPhraseDialogNode on FlightsPhraseDialogNode { __typename accessibility actionableIcon { __typename ...icon } analytics { __typename ...FlightsAnalytics } dialog { __typename ...flightsDialogPresentation } styles text }  fragment flightsPhraseLinkNode on FlightsPhraseLinkNode { __typename accessibility analytics { __typename ...FlightsAnalytics } displayAnalytics { __typename ...FlightsAnalytics } icon link scrollAnalytics { __typename ...FlightsAnalytics } styles text }  fragment flightsPhraseTextNode on FlightsPhraseTextNode { __typename styles text }  fragment flightsPhrasePart on FlightsPhrasePart { __typename ...flightsPhraseDialogNode ...flightsPhraseLinkNode ...flightsPhraseTextNode }  fragment flightsPhrase on FlightsPhrase { __typename completeText delimeter items { __typename ...flightsPhrasePart } size theme }  fragment flightsIconPhrases on FlightsIconPhrases { icon { __typename ...icon } text { __typename ...flightsPhrase } }  fragment flightsSustainabilityCard on FlightsSustainabilityCard { cardContent { __typename ...flightsIconPhrases } }  fragment FlightsDetailJourneyInformationFragment on FlightsDetailedJourneyInformation { __typename flightJourneyDetails { dialog { __typename ...FlightsDetailDialogFragment } trigger { __typename ...FlightsDetailExperienceDialogTriggerFragment } __typename journeySections { __typename ...FlightsDetailJourneySectionFragment } interlineBannerDetails { __typename ...FlightsDetailInterlineFragment } sustainabilityInfo { __typename ...flightsSustainabilityCard } } }  fragment FlightsDetailStandardFareWithNoFareDetailsFragment on FlightsStandardFareSelectedJourneyDetailsWithoutFareInformation { __typename flightsJourneyInformation { __typename ...FlightsDetailJourneyInformationFragment } }  fragment FlightsDetailSelectedJourneyDetailsFragment on FlightsSelectedJourneyDetails { __typename ...FlightsDetailStandardFareWithNoFareDetailsFragment }  fragment FlightsDetailDetailPills on FlightsSelectedJourneyPill { __typename id primary { __typename ...FlightsDetailMarkPhrasesFragment } accessibility content { __typename ...FlightsDetailSelectedJourneyDetailsFragment } selectAnalytics { __typename ...FlightsClientSideAnalyticsFragment } }  fragment FlightsDetailSelectedJourneyInformation on FlightsSelectedJourneySection { selectedId detailPills { __typename ...FlightsDetailDetailPills } }  fragment FlightsDetailSelectedJourneyDetailsInformation on FlightsSelectedJourneyDetailsInformation { flightsSelectedJourneyInformation { __typename ...FlightsDetailSelectedJourneyInformation } }  fragment FlightsActionableErrorMessaging on FlightsActionableErrorMessaging { title message icon { id } action { __typename ...FlightsAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightDetailsFISQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfp/a$b;", "Lma/y0$a;", "Lfp/a$c;", "flightsDetail", "<init>", "(Lfp/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfp/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfp/a$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetail flightsDetail;

        public Data(@NotNull FlightsDetail flightsDetail) {
            Intrinsics.checkNotNullParameter(flightsDetail, "flightsDetail");
            this.flightsDetail = flightsDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetail getFlightsDetail() {
            return this.flightsDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsDetail, ((Data) other).flightsDetail);
        }

        public int hashCode() {
            return this.flightsDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsDetail=" + this.flightsDetail + ")";
        }
    }

    /* compiled from: FlightDetailsFISQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfp/a$c;", "", "Lfp/a$d;", "flightsSelectedJourneyInformation", "Lfp/a$e;", "serverErrorMessaging", "<init>", "(Lfp/a$d;Lfp/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfp/a$d;", "()Lfp/a$d;", "b", "Lfp/a$e;", "()Lfp/a$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.a$c, reason: from toString */
    public static final /* data */ class FlightsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final FlightsSelectedJourneyInformation flightsSelectedJourneyInformation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ServerErrorMessaging serverErrorMessaging;

        public FlightsDetail(FlightsSelectedJourneyInformation flightsSelectedJourneyInformation, ServerErrorMessaging serverErrorMessaging) {
            this.flightsSelectedJourneyInformation = flightsSelectedJourneyInformation;
            this.serverErrorMessaging = serverErrorMessaging;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsSelectedJourneyInformation getFlightsSelectedJourneyInformation() {
            return this.flightsSelectedJourneyInformation;
        }

        /* renamed from: b, reason: from getter */
        public final ServerErrorMessaging getServerErrorMessaging() {
            return this.serverErrorMessaging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsDetail)) {
                return false;
            }
            FlightsDetail flightsDetail = (FlightsDetail) other;
            return Intrinsics.m123810e(this.flightsSelectedJourneyInformation, flightsDetail.flightsSelectedJourneyInformation) && Intrinsics.m123810e(this.serverErrorMessaging, flightsDetail.serverErrorMessaging);
        }

        public int hashCode() {
            FlightsSelectedJourneyInformation flightsSelectedJourneyInformation = this.flightsSelectedJourneyInformation;
            int iHashCode = (flightsSelectedJourneyInformation == null ? 0 : flightsSelectedJourneyInformation.hashCode()) * 31;
            ServerErrorMessaging serverErrorMessaging = this.serverErrorMessaging;
            return iHashCode + (serverErrorMessaging != null ? serverErrorMessaging.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsDetail(flightsSelectedJourneyInformation=" + this.flightsSelectedJourneyInformation + ", serverErrorMessaging=" + this.serverErrorMessaging + ")";
        }
    }

    /* compiled from: FlightDetailsFISQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfp/a$d;", "", "", "__typename", "Lhp/m3;", "flightsDetailSelectedJourneyDetailsInformation", "<init>", "(Ljava/lang/String;Lhp/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/m3;", "()Lhp/m3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.a$d, reason: from toString */
    public static final /* data */ class FlightsSelectedJourneyInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailSelectedJourneyDetailsInformation flightsDetailSelectedJourneyDetailsInformation;

        public FlightsSelectedJourneyInformation(@NotNull String __typename, @NotNull FlightsDetailSelectedJourneyDetailsInformation flightsDetailSelectedJourneyDetailsInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailSelectedJourneyDetailsInformation, "flightsDetailSelectedJourneyDetailsInformation");
            this.__typename = __typename;
            this.flightsDetailSelectedJourneyDetailsInformation = flightsDetailSelectedJourneyDetailsInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailSelectedJourneyDetailsInformation getFlightsDetailSelectedJourneyDetailsInformation() {
            return this.flightsDetailSelectedJourneyDetailsInformation;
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
            if (!(other instanceof FlightsSelectedJourneyInformation)) {
                return false;
            }
            FlightsSelectedJourneyInformation flightsSelectedJourneyInformation = (FlightsSelectedJourneyInformation) other;
            return Intrinsics.m123810e(this.__typename, flightsSelectedJourneyInformation.__typename) && Intrinsics.m123810e(this.flightsDetailSelectedJourneyDetailsInformation, flightsSelectedJourneyInformation.flightsDetailSelectedJourneyDetailsInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailSelectedJourneyDetailsInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsSelectedJourneyInformation(__typename=" + this.__typename + ", flightsDetailSelectedJourneyDetailsInformation=" + this.flightsDetailSelectedJourneyDetailsInformation + ")";
        }
    }

    /* compiled from: FlightDetailsFISQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfp/a$e;", "", "", "__typename", "Llq/i2;", "flightsActionableErrorMessaging", "<init>", "(Ljava/lang/String;Llq/i2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/i2;", "()Llq/i2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.a$e, reason: from toString */
    public static final /* data */ class ServerErrorMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsActionableErrorMessaging flightsActionableErrorMessaging;

        public ServerErrorMessaging(@NotNull String __typename, FlightsActionableErrorMessaging flightsActionableErrorMessaging) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsActionableErrorMessaging = flightsActionableErrorMessaging;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsActionableErrorMessaging getFlightsActionableErrorMessaging() {
            return this.flightsActionableErrorMessaging;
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
            if (!(other instanceof ServerErrorMessaging)) {
                return false;
            }
            ServerErrorMessaging serverErrorMessaging = (ServerErrorMessaging) other;
            return Intrinsics.m123810e(this.__typename, serverErrorMessaging.__typename) && Intrinsics.m123810e(this.flightsActionableErrorMessaging, serverErrorMessaging.flightsActionableErrorMessaging);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsActionableErrorMessaging flightsActionableErrorMessaging = this.flightsActionableErrorMessaging;
            return iHashCode + (flightsActionableErrorMessaging == null ? 0 : flightsActionableErrorMessaging.hashCode());
        }

        @NotNull
        public String toString() {
            return "ServerErrorMessaging(__typename=" + this.__typename + ", flightsActionableErrorMessaging=" + this.flightsActionableErrorMessaging + ")";
        }
    }

    public FlightDetailsFISQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        this.context = context;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.shoppingContext = shoppingContext;
        this.insuranceCriteria = insuranceCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C30524a.f113994a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m82552b() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m82553c() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<InsuranceCriteriaInput> m82554d() {
        return this.insuranceCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m82556a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ShoppingContextInput> m82555e() {
        return this.shoppingContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsFISQuery)) {
            return false;
        }
        FlightDetailsFISQuery flightDetailsFISQuery = (FlightDetailsFISQuery) other;
        return Intrinsics.m123810e(this.context, flightDetailsFISQuery.context) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightDetailsFISQuery.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightDetailsFISQuery.flightsDetailCriteria) && Intrinsics.m123810e(this.shoppingContext, flightDetailsFISQuery.shoppingContext) && Intrinsics.m123810e(this.insuranceCriteria, flightDetailsFISQuery.insuranceCriteria);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.insuranceCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c5841b50d341ba99310f3affc429d7f9bb40ed86a30a1cb52ba187e82cb66770";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightDetailsFISQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C37723a.f144810a.m112924a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C30528e.f114006a.m91088a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightDetailsFISQuery(context=" + this.context + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", shoppingContext=" + this.shoppingContext + ", insuranceCriteria=" + this.insuranceCriteria + ")";
    }
}
