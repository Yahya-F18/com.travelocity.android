package p245fp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gp.C30529f;
import gp.C30534k;
import java.util.List;
import jp.C37724b;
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
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchFilterValuesInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsSortOptionTypeInput;
import md0.FlightsTravelerDetailsInput;
import md0.PaginationInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SideSheetQueryContextInput;
import md0.b41;
import md0.i91;
import md0.q91;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailAndFaresPresentationFragment;
import p415lq.FlightsActionableErrorMessaging;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailsFSRQuery.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006DJFHMAB\u0093\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0005\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0005\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0005\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0005\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u0005¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010'J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020%HÖ\u0001¢\u0006\u0004\b9\u0010'J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u001a\u0010?\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010=HÖ\u0003¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bA\u0010CR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\bF\u0010E\u001a\u0004\bL\u0010GR%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\bM\u0010E\u001a\u0004\bN\u0010GR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00058\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bO\u0010GR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00058\u0006¢\u0006\f\n\u0004\bL\u0010E\u001a\u0004\bP\u0010GR%\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bQ\u0010GR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00058\u0006¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bD\u0010GR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00058\u0006¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bH\u0010GR\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00058\u0006¢\u0006\f\n\u0004\bS\u0010E\u001a\u0004\bS\u0010GR\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00058\u0006¢\u0006\f\n\u0004\bT\u0010E\u001a\u0004\bU\u0010GR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00058\u0006¢\u0006\f\n\u0004\bU\u0010E\u001a\u0004\bM\u0010GR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00058\u0006¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bR\u0010GR\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00058\u0006¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bT\u0010G¨\u0006W"}, m122960d2 = {"Lfp/b;", "Lma/y0;", "Lfp/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/o91;", "flightsSearchContext", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/i91;", "queryState", "Lmd0/r91;", "searchFiltersList", "Lmd0/v91;", "searchPreferences", "Lmd0/dc1;", "sortOption", "Lmd0/qd1;", "travelerDetails", "Lmd0/b41;", "faresSeparationType", "Lmd0/m91;", "flightsSearchComponentCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/ff3;", "sideSheetQueryContext", "Lmd0/q91;", "flightsSearchExperienceType", "Lmd0/fm2;", "searchPagination", "Lmd0/ge3;", "shoppingSearchCriteria", "<init>", "(Lmd0/u40;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "d", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "g", "e", "h", "j", "n", "o", "i", "k", "l", "m", "p", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailsFSRQuery implements InterfaceC46510y0<Data> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: q */
    public static final int f102331q = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> searchFiltersList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSortOptionTypeInput> sortOption;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> travelerDetails;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<b41> faresSeparationType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<q91> flightsSearchExperienceType;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaginationInput> searchPagination;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria;

    /* compiled from: FlightsDetailsFSRQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lfp/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m82579a() {
            return "query FlightsDetailsFSRQuery($context: ContextInput!, $flightsSearchContext: FlightsSearchContextInput, $journeyCriteria: [FlightsJourneyCriteriaInput!]!, $queryState: FlightsQueryState, $searchFiltersList: [FlightsSearchFilterValuesInput!], $searchPreferences: FlightsSearchPreferencesInput, $sortOption: FlightsSortOptionTypeInput, $travelerDetails: [FlightsTravelerDetailsInput!], $faresSeparationType: FlightsFaresSeparationType, $flightsSearchComponentCriteria: FlightsSearchComponentCriteriaInput, $shoppingContext: ShoppingContextInput, $sideSheetQueryContext: SideSheetQueryContextInput, $flightsSearchExperienceType: FlightsSearchExperienceType, $searchPagination: PaginationInput, $shoppingSearchCriteria: ShoppingSearchCriteriaInput) { flightsSearch(context: $context, flightsSearchContext: $flightsSearchContext, journeyCriteria: $journeyCriteria, queryState: $queryState, searchFilterValuesList: $searchFiltersList, searchPreferences: $searchPreferences, sortOption: $sortOption, travelerDetails: $travelerDetails, faresSeparationType: $faresSeparationType, shoppingContext: $shoppingContext, flightsSearchComponentCriteria: $flightsSearchComponentCriteria, searchPagination: $searchPagination, sideSheetQueryContext: $sideSheetQueryContext, flightsSearchExperienceType: $flightsSearchExperienceType, shoppingSearchCriteria: $shoppingSearchCriteria) { detailsAndFaresInformation { journeyContinuationId detailsAndFares { __typename ...FlightsDetailAndFaresPresentationFragment } } failedRequestMessaging { __typename ...FlightsActionableErrorMessaging } } }  fragment FlightsDetailClientSideAnalytics on ClientSideAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsDetailEGDSDialogFragment on EGDSDialog { __typename ... on EGDSFullScreenDialog { toolbar { title closeText } closeAnalytics { __typename ...FlightsDetailClientSideAnalytics } } }  fragment FlightsDetailDialogFragment on FlightsDialog { dialogId dynamicDialogId dialog { __typename ...FlightsDetailEGDSDialogFragment } displayAnalytics { __typename ...FlightsDetailClientSideAnalytics } }  fragment FlightsDetailEGDSPlainText on EGDSPlainText { text accessibility }  fragment FlightsDetailMarkFragment on Mark { description id markSize: size url { __typename ... on HttpURI { __typename relativePath value } } }  fragment FlightsDetailPhrasePartFragment on FlightsPhrasePart { text styles }  fragment FlightsDetailMarkPhrasesFragment on FlightsMarkPhrases { accessibility mark { __typename ...FlightsDetailMarkFragment } text { completeText delimeter items { __typename ...FlightsDetailPhrasePartFragment } } }  fragment FlightsClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } eventType urls }  fragment icon on Icon { id description size token theme title spotLight }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment FlightsIconAndLabelFragment on FlightsIconAndLabel { theme displayAnalyticsList { __typename ...FlightsClientSideAnalyticsFragment } accessibility icon { __typename ...icon } label subLabel subText { __typename ...EGDSStylizedTextFragment } }  fragment FlightDetailEGDSStylizedText on EGDSStylizedText { accessibility text theme weight size }  fragment FlightsDetailCoordinateInformationSearch on CoordinateInformation { flightDetailsWarningInfo { __typename ...FlightsIconAndLabelFragment } subtitle isLayoverAirport titleAndAccessibilityMessage { flightsMessageAndAccessibilityA11yMessage: accessibilityMessage text weight } terminal { __typename ...FlightsDetailEGDSPlainText } journeyDateTime { __typename ...FlightDetailEGDSStylizedText } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment EGClickstreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalytics on FlightsClickStreamAnalytics { event { __typename ...EGClickstreamEvent } payload }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment flightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility egcsAnalytics { __typename ...FlightsClickStreamAnalytics } resource { value } target }  fragment FlightExperienceActionLinkFragment on FlightsExperienceActionLink { accessibility primary disabled egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalytics } icon { __typename ...iconFragment } iconPosition clientAction { __typename ...flightResourceLinkActionFragment } }  fragment FlightsLabelAndLinkFragment on FlightsLabelAndLink { label { __typename ...egdsSpannableText } linkInfo { __typename ...FlightExperienceActionLinkFragment } }  fragment FlightsDetailLabelAndValueFragment on FlightsLabelAndValue { label value accessibilityMessage }  fragment FlightsDetailEgdsTextFragment on EGDSText { __typename ... on EGDSPlainText { text } ... on EGDSStylizedText { decorative text theme weight stylizedSize: size } }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment FlightsDetailEGDSBadgeFragment on EGDSStandardBadge { accessibility impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } size text theme }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment FlightsDetailEGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...UILinkActionFragment } disabled standardLinkIcon: icon { __typename ...icon } iconPosition size text }  fragment FlightsDetailJourneyDetailsBadgeFragment on JourneyDetailsBadge { label { __typename ...FlightsDetailEgdsTextFragment } badge { __typename ...FlightsDetailEGDSBadgeFragment } link { __typename ...FlightsDetailEGDSStandardLinkFragment } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment FlightsDetailJourneyAmenitiesFragment on FlightsJourneyAmenities { accessibilityMessage amenities { __typename ...FlightsIconAndLabelFragment } analytics { __typename ...FlightsAnalytics } title { __typename ...egdsStylizedText } }  fragment FlightsDetailConnectionInformationFragment on FlightsConnectionInformation { flightsConnection { airlineDetails { __typename ...FlightsDetailMarkPhrasesFragment } connectionDeparture { __typename ...FlightsDetailCoordinateInformationSearch } duration durationAccessibilityMessage airlineInfo flightInfoLinks { __typename ...FlightsLabelAndLinkFragment } connectionArrival { __typename ...FlightsDetailCoordinateInformationSearch } detailList { __typename ...FlightsDetailLabelAndValueFragment } badge { __typename ...FlightsDetailJourneyDetailsBadgeFragment } journeyAmenities { __typename ...FlightsDetailJourneyAmenitiesFragment } } }  fragment FlightsDetailAdditionalInformationFragment on AdditionalInformation { layoverInfo { __typename ...FlightsIconAndLabelFragment } }  fragment FlightsDetailJourneySectionFragment on JourneySection { sectionLabel { __typename ...FlightsDetailEGDSPlainText } journeyConnectionInformation { __typename ... on FlightsConnectionInformation { __typename ...FlightsDetailConnectionInformationFragment } ... on AdditionalInformation { __typename ...FlightsDetailAdditionalInformationFragment } } }  fragment FlightsDetailClientActionFragment on FlightsClientAction { analyticsList { __typename ...FlightsDetailClientSideAnalytics } accessibility }  fragment FlightsDetailDialogTriggerTypeFragment on FlightsDialogTriggerType { __typename ... on FlightsExperienceActionButton { accessibility analytics { __typename ...FlightsDetailClientSideAnalytics } clientAction { __typename ...FlightsDetailClientActionFragment } primary style width } }  fragment FlightsDetailExperienceDialogTriggerFragment on FlightsExperienceDialogTrigger { dialogAction trigger { __typename ...FlightsDetailDialogTriggerTypeFragment } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsDetailInterlineFragment on FlightsImagePlacard { heading image { __typename ...image } imageSize onViewedAnalyticsList { __typename ...clientSideAnalytics } }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment FlightsAction on FlightsAction { displayAnalytics { __typename ...FlightsAnalytics } accessibilityMessage analyticsList { __typename ...FlightsAnalytics } displayAction flightsDetailCriteria { journeyContinuationId } journeySearchCriteria { __typename ...flightsJourneySearchCriteria } type displayType stepIndicator { journeyContinuationId } shoppingContext { __typename ...shoppingContext } relativeURI { relativePath value __typename } }  fragment changeFlightDialog on FlightsDialogChangeFlight { __typename title message animation displayedAnalytics { __typename ...FlightsAnalytics } actions { __typename ...FlightsAction } }  fragment flightsDialogPresentation on FlightsDialogPresentation { __typename ...changeFlightDialog }  fragment flightsPhraseDialogNode on FlightsPhraseDialogNode { __typename accessibility actionableIcon { __typename ...icon } analytics { __typename ...FlightsAnalytics } dialog { __typename ...flightsDialogPresentation } styles text }  fragment flightsPhraseLinkNode on FlightsPhraseLinkNode { __typename accessibility analytics { __typename ...FlightsAnalytics } displayAnalytics { __typename ...FlightsAnalytics } icon link scrollAnalytics { __typename ...FlightsAnalytics } styles text }  fragment flightsPhraseTextNode on FlightsPhraseTextNode { __typename styles text }  fragment flightsPhrasePart on FlightsPhrasePart { __typename ...flightsPhraseDialogNode ...flightsPhraseLinkNode ...flightsPhraseTextNode }  fragment flightsPhrase on FlightsPhrase { __typename completeText delimeter items { __typename ...flightsPhrasePart } size theme }  fragment flightsIconPhrases on FlightsIconPhrases { icon { __typename ...icon } text { __typename ...flightsPhrase } }  fragment flightsSustainabilityCard on FlightsSustainabilityCard { cardContent { __typename ...flightsIconPhrases } }  fragment FlightsDetailJourneyDetailsFragment on FlightsJourneyDetails { dialog { __typename ...FlightsDetailDialogFragment } journeySections { __typename ...FlightsDetailJourneySectionFragment } trigger { __typename ...FlightsDetailExperienceDialogTriggerFragment } interlineBannerDetails { __typename ...FlightsDetailInterlineFragment } sustainabilityInfo { __typename ...flightsSustainabilityCard } }  fragment FlightsDetailJourneyDetailsInformationFragment on FlightsJourneyDetailsInformation { content { __typename ...FlightsDetailJourneyDetailsFragment } }  fragment FlightsDetailAndFaresContentFragment on FlightsDetailsAndFaresContent { dialogId dynamicDialogId sections { __typename ...FlightsDetailJourneyDetailsInformationFragment } }  fragment FlightsDetailAndFaresPresentationFragment on FlightsDetailsAndFaresPresentation { content { __typename ...FlightsDetailAndFaresContentFragment } }  fragment FlightsActionableErrorMessaging on FlightsActionableErrorMessaging { title message icon { id } action { __typename ...FlightsAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsDetailsFSRQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfp/b$b;", "Lma/y0$a;", "Lfp/b$f;", "flightsSearch", "<init>", "(Lfp/b$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfp/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfp/b$f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSearch flightsSearch;

        public Data(@NotNull FlightsSearch flightsSearch) {
            Intrinsics.checkNotNullParameter(flightsSearch, "flightsSearch");
            this.flightsSearch = flightsSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSearch getFlightsSearch() {
            return this.flightsSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsSearch, ((Data) other).flightsSearch);
        }

        public int hashCode() {
            return this.flightsSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsSearch=" + this.flightsSearch + ")";
        }
    }

    /* compiled from: FlightsDetailsFSRQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfp/b$c;", "", "", "__typename", "Lhp/i;", "flightsDetailAndFaresPresentationFragment", "<init>", "(Ljava/lang/String;Lhp/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhp/i;", "()Lhp/i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.b$c, reason: from toString */
    public static final /* data */ class DetailsAndFares {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetailAndFaresPresentationFragment flightsDetailAndFaresPresentationFragment;

        public DetailsAndFares(@NotNull String __typename, @NotNull FlightsDetailAndFaresPresentationFragment flightsDetailAndFaresPresentationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDetailAndFaresPresentationFragment, "flightsDetailAndFaresPresentationFragment");
            this.__typename = __typename;
            this.flightsDetailAndFaresPresentationFragment = flightsDetailAndFaresPresentationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetailAndFaresPresentationFragment getFlightsDetailAndFaresPresentationFragment() {
            return this.flightsDetailAndFaresPresentationFragment;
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
            if (!(other instanceof DetailsAndFares)) {
                return false;
            }
            DetailsAndFares detailsAndFares = (DetailsAndFares) other;
            return Intrinsics.m123810e(this.__typename, detailsAndFares.__typename) && Intrinsics.m123810e(this.flightsDetailAndFaresPresentationFragment, detailsAndFares.flightsDetailAndFaresPresentationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDetailAndFaresPresentationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsAndFares(__typename=" + this.__typename + ", flightsDetailAndFaresPresentationFragment=" + this.flightsDetailAndFaresPresentationFragment + ")";
        }
    }

    /* compiled from: FlightsDetailsFSRQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfp/b$d;", "", "", "journeyContinuationId", "Lfp/b$c;", "detailsAndFares", "<init>", "(Ljava/lang/String;Lfp/b$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfp/b$c;", "()Lfp/b$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.b$d, reason: from toString */
    public static final /* data */ class DetailsAndFaresInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String journeyContinuationId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DetailsAndFares detailsAndFares;

        public DetailsAndFaresInformation(@NotNull String journeyContinuationId, DetailsAndFares detailsAndFares) {
            Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
            this.journeyContinuationId = journeyContinuationId;
            this.detailsAndFares = detailsAndFares;
        }

        /* renamed from: a, reason: from getter */
        public final DetailsAndFares getDetailsAndFares() {
            return this.detailsAndFares;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getJourneyContinuationId() {
            return this.journeyContinuationId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsAndFaresInformation)) {
                return false;
            }
            DetailsAndFaresInformation detailsAndFaresInformation = (DetailsAndFaresInformation) other;
            return Intrinsics.m123810e(this.journeyContinuationId, detailsAndFaresInformation.journeyContinuationId) && Intrinsics.m123810e(this.detailsAndFares, detailsAndFaresInformation.detailsAndFares);
        }

        public int hashCode() {
            int iHashCode = this.journeyContinuationId.hashCode() * 31;
            DetailsAndFares detailsAndFares = this.detailsAndFares;
            return iHashCode + (detailsAndFares == null ? 0 : detailsAndFares.hashCode());
        }

        @NotNull
        public String toString() {
            return "DetailsAndFaresInformation(journeyContinuationId=" + this.journeyContinuationId + ", detailsAndFares=" + this.detailsAndFares + ")";
        }
    }

    /* compiled from: FlightsDetailsFSRQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfp/b$e;", "", "", "__typename", "Llq/i2;", "flightsActionableErrorMessaging", "<init>", "(Ljava/lang/String;Llq/i2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/i2;", "()Llq/i2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.b$e, reason: from toString */
    public static final /* data */ class FailedRequestMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionableErrorMessaging flightsActionableErrorMessaging;

        public FailedRequestMessaging(@NotNull String __typename, @NotNull FlightsActionableErrorMessaging flightsActionableErrorMessaging) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionableErrorMessaging, "flightsActionableErrorMessaging");
            this.__typename = __typename;
            this.flightsActionableErrorMessaging = flightsActionableErrorMessaging;
        }

        @NotNull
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
            if (!(other instanceof FailedRequestMessaging)) {
                return false;
            }
            FailedRequestMessaging failedRequestMessaging = (FailedRequestMessaging) other;
            return Intrinsics.m123810e(this.__typename, failedRequestMessaging.__typename) && Intrinsics.m123810e(this.flightsActionableErrorMessaging, failedRequestMessaging.flightsActionableErrorMessaging);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionableErrorMessaging.hashCode();
        }

        @NotNull
        public String toString() {
            return "FailedRequestMessaging(__typename=" + this.__typename + ", flightsActionableErrorMessaging=" + this.flightsActionableErrorMessaging + ")";
        }
    }

    /* compiled from: FlightsDetailsFSRQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfp/b$f;", "", "", "Lfp/b$d;", "detailsAndFaresInformation", "Lfp/b$e;", "failedRequestMessaging", "<init>", "(Ljava/util/List;Lfp/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lfp/b$e;", "()Lfp/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp.b$f, reason: from toString */
    public static final /* data */ class FlightsSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DetailsAndFaresInformation> detailsAndFaresInformation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FailedRequestMessaging failedRequestMessaging;

        public FlightsSearch(List<DetailsAndFaresInformation> list, FailedRequestMessaging failedRequestMessaging) {
            this.detailsAndFaresInformation = list;
            this.failedRequestMessaging = failedRequestMessaging;
        }

        /* renamed from: a */
        public final List<DetailsAndFaresInformation> m82587a() {
            return this.detailsAndFaresInformation;
        }

        /* renamed from: b, reason: from getter */
        public final FailedRequestMessaging getFailedRequestMessaging() {
            return this.failedRequestMessaging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsSearch)) {
                return false;
            }
            FlightsSearch flightsSearch = (FlightsSearch) other;
            return Intrinsics.m123810e(this.detailsAndFaresInformation, flightsSearch.detailsAndFaresInformation) && Intrinsics.m123810e(this.failedRequestMessaging, flightsSearch.failedRequestMessaging);
        }

        public int hashCode() {
            List<DetailsAndFaresInformation> list = this.detailsAndFaresInformation;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            FailedRequestMessaging failedRequestMessaging = this.failedRequestMessaging;
            return iHashCode + (failedRequestMessaging != null ? failedRequestMessaging.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSearch(detailsAndFaresInformation=" + this.detailsAndFaresInformation + ", failedRequestMessaging=" + this.failedRequestMessaging + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsDetailsFSRQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<? extends List<FlightsSearchFilterValuesInput>> searchFiltersList, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull AbstractC46506w0<FlightsSortOptionTypeInput> sortOption, @NotNull AbstractC46506w0<? extends List<FlightsTravelerDetailsInput>> travelerDetails, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(searchFiltersList, "searchFiltersList");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(sortOption, "sortOption");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(flightsSearchComponentCriteria, "flightsSearchComponentCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(sideSheetQueryContext, "sideSheetQueryContext");
        Intrinsics.checkNotNullParameter(flightsSearchExperienceType, "flightsSearchExperienceType");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteria, "shoppingSearchCriteria");
        this.context = context;
        this.flightsSearchContext = flightsSearchContext;
        this.journeyCriteria = journeyCriteria;
        this.queryState = queryState;
        this.searchFiltersList = searchFiltersList;
        this.searchPreferences = searchPreferences;
        this.sortOption = sortOption;
        this.travelerDetails = travelerDetails;
        this.faresSeparationType = faresSeparationType;
        this.flightsSearchComponentCriteria = flightsSearchComponentCriteria;
        this.shoppingContext = shoppingContext;
        this.sideSheetQueryContext = sideSheetQueryContext;
        this.flightsSearchExperienceType = flightsSearchExperienceType;
        this.searchPagination = searchPagination;
        this.shoppingSearchCriteria = shoppingSearchCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C30529f.f114007a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<b41> m82565b() {
        return this.faresSeparationType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsSearchComponentCriteriaInput> m82566c() {
        return this.flightsSearchComponentCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsSearchContextInput> m82567d() {
        return this.flightsSearchContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m82579a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<q91> m82568e() {
        return this.flightsSearchExperienceType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsFSRQuery)) {
            return false;
        }
        FlightsDetailsFSRQuery flightsDetailsFSRQuery = (FlightsDetailsFSRQuery) other;
        return Intrinsics.m123810e(this.context, flightsDetailsFSRQuery.context) && Intrinsics.m123810e(this.flightsSearchContext, flightsDetailsFSRQuery.flightsSearchContext) && Intrinsics.m123810e(this.journeyCriteria, flightsDetailsFSRQuery.journeyCriteria) && Intrinsics.m123810e(this.queryState, flightsDetailsFSRQuery.queryState) && Intrinsics.m123810e(this.searchFiltersList, flightsDetailsFSRQuery.searchFiltersList) && Intrinsics.m123810e(this.searchPreferences, flightsDetailsFSRQuery.searchPreferences) && Intrinsics.m123810e(this.sortOption, flightsDetailsFSRQuery.sortOption) && Intrinsics.m123810e(this.travelerDetails, flightsDetailsFSRQuery.travelerDetails) && Intrinsics.m123810e(this.faresSeparationType, flightsDetailsFSRQuery.faresSeparationType) && Intrinsics.m123810e(this.flightsSearchComponentCriteria, flightsDetailsFSRQuery.flightsSearchComponentCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsDetailsFSRQuery.shoppingContext) && Intrinsics.m123810e(this.sideSheetQueryContext, flightsDetailsFSRQuery.sideSheetQueryContext) && Intrinsics.m123810e(this.flightsSearchExperienceType, flightsDetailsFSRQuery.flightsSearchExperienceType) && Intrinsics.m123810e(this.searchPagination, flightsDetailsFSRQuery.searchPagination) && Intrinsics.m123810e(this.shoppingSearchCriteria, flightsDetailsFSRQuery.shoppingSearchCriteria);
    }

    @NotNull
    /* renamed from: f */
    public final List<FlightsJourneyCriteriaInput> m82569f() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<i91> m82570g() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> m82571h() {
        return this.searchFiltersList;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.context.hashCode() * 31) + this.flightsSearchContext.hashCode()) * 31) + this.journeyCriteria.hashCode()) * 31) + this.queryState.hashCode()) * 31) + this.searchFiltersList.hashCode()) * 31) + this.searchPreferences.hashCode()) * 31) + this.sortOption.hashCode()) * 31) + this.travelerDetails.hashCode()) * 31) + this.faresSeparationType.hashCode()) * 31) + this.flightsSearchComponentCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.sideSheetQueryContext.hashCode()) * 31) + this.flightsSearchExperienceType.hashCode()) * 31) + this.searchPagination.hashCode()) * 31) + this.shoppingSearchCriteria.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<PaginationInput> m82572i() {
        return this.searchPagination;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6f943ae10d166d56cdb6b9aae4ea02b9a24de993abaf742cd2866672e3d460fd";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<FlightsSearchPreferencesInput> m82573j() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<ShoppingContextInput> m82574k() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m82575l() {
        return this.shoppingSearchCriteria;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<SideSheetQueryContextInput> m82576m() {
        return this.sideSheetQueryContext;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<FlightsSortOptionTypeInput> m82577n() {
        return this.sortOption;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsDetailsFSRQuery";
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> m82578o() {
        return this.travelerDetails;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C37724b.f144816a.m112925a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C30534k.f114022a.m91099a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsFSRQuery(context=" + this.context + ", flightsSearchContext=" + this.flightsSearchContext + ", journeyCriteria=" + this.journeyCriteria + ", queryState=" + this.queryState + ", searchFiltersList=" + this.searchFiltersList + ", searchPreferences=" + this.searchPreferences + ", sortOption=" + this.sortOption + ", travelerDetails=" + this.travelerDetails + ", faresSeparationType=" + this.faresSeparationType + ", flightsSearchComponentCriteria=" + this.flightsSearchComponentCriteria + ", shoppingContext=" + this.shoppingContext + ", sideSheetQueryContext=" + this.sideSheetQueryContext + ", flightsSearchExperienceType=" + this.flightsSearchExperienceType + ", searchPagination=" + this.searchPagination + ", shoppingSearchCriteria=" + this.shoppingSearchCriteria + ")";
    }
}
