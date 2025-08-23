package p061cj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import dj.C22036f1;
import dj.C22040g1;
import java.io.IOException;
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
import md0.BookingServicingChangeLodgingInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p267gj.C30179k;
import qa.InterfaceC62145g;
import re.BookingServicingChangeLodgingResponseFragment;

/* compiled from: BookingServicingChangeLodgingQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00041(*.B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b(\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lcj/k;", "Lma/y0;", "Lcj/k$d;", "Lmd0/u40;", "context", "Lma/w0;", "", "", "confirmedChangeTypes", "Lmd0/gp;", "input", "<init>", "(Lmd0/u40;Lma/w0;Lmd0/gp;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/gp;", "()Lmd0/gp;", "d", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cj.k, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingChangeLodgingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f42404e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> confirmedChangeTypes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingChangeLodgingInput input;

    /* compiled from: BookingServicingChangeLodgingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/k$a;", "", "Lcj/k$b;", "changeLodging", "<init>", "(Lcj/k$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/k$b;", "()Lcj/k$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.k$a, reason: from toString */
    public static final /* data */ class BookingServicingChangeLodging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangeLodging changeLodging;

        public BookingServicingChangeLodging(@NotNull ChangeLodging changeLodging) {
            Intrinsics.checkNotNullParameter(changeLodging, "changeLodging");
            this.changeLodging = changeLodging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChangeLodging getChangeLodging() {
            return this.changeLodging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BookingServicingChangeLodging) && Intrinsics.m123810e(this.changeLodging, ((BookingServicingChangeLodging) other).changeLodging);
        }

        public int hashCode() {
            return this.changeLodging.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingServicingChangeLodging(changeLodging=" + this.changeLodging + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcj/k$b;", "", "", "__typename", "Lre/y1;", "bookingServicingChangeLodgingResponseFragment", "<init>", "(Ljava/lang/String;Lre/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/y1;", "()Lre/y1;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.k$b, reason: from toString */
    public static final /* data */ class ChangeLodging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingChangeLodgingResponseFragment bookingServicingChangeLodgingResponseFragment;

        public ChangeLodging(@NotNull String __typename, @NotNull BookingServicingChangeLodgingResponseFragment bookingServicingChangeLodgingResponseFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingChangeLodgingResponseFragment, "bookingServicingChangeLodgingResponseFragment");
            this.__typename = __typename;
            this.bookingServicingChangeLodgingResponseFragment = bookingServicingChangeLodgingResponseFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingChangeLodgingResponseFragment getBookingServicingChangeLodgingResponseFragment() {
            return this.bookingServicingChangeLodgingResponseFragment;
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
            if (!(other instanceof ChangeLodging)) {
                return false;
            }
            ChangeLodging changeLodging = (ChangeLodging) other;
            return Intrinsics.m123810e(this.__typename, changeLodging.__typename) && Intrinsics.m123810e(this.bookingServicingChangeLodgingResponseFragment, changeLodging.bookingServicingChangeLodgingResponseFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingChangeLodgingResponseFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeLodging(__typename=" + this.__typename + ", bookingServicingChangeLodgingResponseFragment=" + this.bookingServicingChangeLodgingResponseFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcj/k$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.k$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m33877a() {
            return "query BookingServicingChangeLodging($context: ContextInput!, $confirmedChangeTypes: [String!], $input: BookingServicingChangeLodgingInput!) { bookingServicingChangeLodging(context: $context) { changeLodging(input: $input, confirmedChangeTypes: $confirmedChangeTypes) { __typename ...BookingServicingChangeLodgingResponseFragment } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment BookingServicingMessagingElementFragment on BookingServicingMessagingElement { component { __typename ...egdsStandardMessagingCard ...uiBanner } messagingElementsAnalytics: displayAnalytics { __typename ...clientSideAnalytics } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment bookingServicingUiPrimaryButton on UIPrimaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiSecondaryButton on UISecondaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiTertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiButtons on EGDSButton { __typename ...bookingServicingUiPrimaryButton ...bookingServicingUiSecondaryButton ...bookingServicingUiTertiaryButton }  fragment bookingServicingCancelFlightInputType on BookingServicingCancelFlightInputType { airRecordLocator cancelType obid tripId tripViewId tripItemId }  fragment bookingServicingCancelView on BookingServicingCancelView { cancelInputs { __typename ...bookingServicingCancelFlightInputType } cancelView }  fragment bookingServicingPreviousView on BookingServicingPreviousView { accessibility }  fragment flightsJourneyCriteriaInputType on FlightsJourneyCriteriaInputType { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferencesInputType on FlightsSearchPreferencesInputType { advancedFilters airline cabinClass }  fragment primaryFlightCriteriaInputType on PrimaryFlightCriteriaInputType { journeyCriterias { __typename ...flightsJourneyCriteriaInputType } searchPreferences { __typename ...flightsSearchPreferencesInputType } travelers { age type } tripType }  fragment flightSearchCriteriaInputType on FlightSearchCriteriaInputType { primary { __typename ...primaryFlightCriteriaInputType } }  fragment bookingChangeFlightInputType on BookingChangeFlightInputType { airRecordLocator client conversationId flightSearchCriteria { __typename ...flightSearchCriteriaInputType } opaqueId selectedChanges { name value } tripId tripItemId tripViewId }  fragment bookingServicingChangeView on BookingServicingChangeView { changeView changeInputs { __typename ...bookingChangeFlightInputType } }  fragment bookingServicingAcceptFlightInputType on BookingServicingAcceptFlightInputType { airRecordLocator obid tripId tripItemId tripViewId }  fragment bookingServicingAcceptView on BookingServicingAcceptView { acceptInputs { __typename ...bookingServicingAcceptFlightInputType } acceptView }  fragment bookingServicingSearchFlightCriteriaInputType on BookingServicingSearchFlightCriteriaInputType { jcid obid tripType }  fragment bookingServicingSearchCriteriaInputType on BookingServicingSearchCriteriaInputType { flightCriteriaInput { __typename ...bookingServicingSearchFlightCriteriaInputType } }  fragment bookingServicingStrategyType on BookingServicingStrategyType { flow path intent }  fragment bookingServicingSearchView on BookingServicingSearchView { searchInputs { __typename ...bookingServicingSearchCriteriaInputType } strategy { __typename ...bookingServicingStrategyType } }  fragment bookingServicingFlightHeadsUpCriteriaInputType on BookingServicingFlightHeadsUpCriteriaInputType { airRecordLocator obid tripId tripItemId tripViewId }  fragment bookingServicingLodgingHeadsUpCriteriaInputType on BookingServicingLodgingHeadsUpCriteriaInputType { orderLineGuid orderNumber tripId tripItemId tripViewId }  fragment bookingServicingHeadsUpCriteriaInputType on BookingServicingHeadsUpCriteriaInputType { flightCriteriaInput { __typename ...bookingServicingFlightHeadsUpCriteriaInputType } lodgingCriteriaInput { __typename ...bookingServicingLodgingHeadsUpCriteriaInputType } }  fragment bookingServicingHeadsUpView on BookingServicingHeadsUpView { criteriaInput { __typename ...bookingServicingHeadsUpCriteriaInputType } strategy { __typename ...bookingServicingStrategyType } }  fragment BookingServicingClientActionFragment on BookingServicingClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ... on BookingServicingCancellationAction { __typename } ... on BookingServicingChangeRedirectAction { redirectURI { __typename ...uri } } ... on BookingServicingCloseAction { __typename } ... on BookingServicingRefetch { __typename } ... on BookingServicingResourceLinkAction { __typename resource { __typename ...uri } } ... on BookingServicingAppNavigation { __typename accessibility destination { __typename ...bookingServicingCancelView ...bookingServicingPreviousView ...bookingServicingChangeView ...bookingServicingAcceptView ...bookingServicingSearchView ...bookingServicingHeadsUpView } } ... on BookingServicingDeeplinkAction { __typename accessibility deeplink { value } } }  fragment BookingServicingButtonFragment on BookingServicingButton { button { __typename ...bookingServicingUiButtons } clientAction { __typename ...BookingServicingClientActionFragment } iconPosition }  fragment BookingServicingCardCallToActionFragment on BookingServicingCardCallToAction { buttons { __typename ...BookingServicingButtonFragment } footerText }  fragment BookingServicingBasicCheckBox on EGDSBasicCheckBox { description enabled value errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment BookingServicingCheckboxesAreaFragment on BookingServicingCheckboxesArea { checkAll { __typename ...BookingServicingBasicCheckBox } individuals { __typename ...BookingServicingBasicCheckBox } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment BookingServicingTextFragment on BookingServicingText { primary { __typename ...egdsTextWrapper } secondary { __typename ...egdsTextWrapper } }  fragment BookingServicingTextsFragment on BookingServicingTexts { texts { __typename ...BookingServicingTextFragment } }  fragment bookingServicingSearchForm on BookingServicingSearchForm { __typename }  fragment bookingServicingLink on BookingServicingLink { action { __typename ...BookingServicingClientActionFragment } analyticsPayload displayAnalytics { __typename ...clientSideAnalytics } link { __typename ...egdsStandardLink } }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDatePickerContent on EGDSDatePickerContent { accessibility dateKey text theme }  fragment date on Date { day month year }  fragment EGDSSingleDatePickerFragment on EGDSSingleDatePicker { buttonText clearButtonText clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } dateFormat datePickerContent { __typename ...egdsDatePickerContent } firstDayOfWeek footerText selectedStartDate { __typename ...date } showClearDatesButton startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDatePlaceholderText submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } __typename }  fragment bookingServicingCustomTriggerFragment on BookingServicingCustomTrigger { __typename ...bookingServicingUiPrimaryButton ...bookingServicingUiSecondaryButton ...bookingServicingUiTertiaryButton }  fragment bookingServicingDatePickerValidationFragment on BookingServicingDatePickerValidation { message ruleName }  fragment bookingServicingCustomTriggerDatePickerFragment on BookingServicingCustomTriggerDatePicker { accessibility datePicker { __typename ...EGDSSingleDatePickerFragment } trigger { __typename ...bookingServicingCustomTriggerFragment } validationMessages { __typename ...bookingServicingDatePickerValidationFragment } }  fragment graphqlPair on GraphQLPair { key value }  fragment BookingServicingCustomTriggerTravelerSelectorFragment on BookingServicingCustomTriggerTravelerSelector { accessibility selector { __typename ...graphqlPair } trigger { __typename ...bookingServicingCustomTriggerFragment } }  fragment bookingServicingCardElement on BookingServicingCardElement { __typename ...BookingServicingCardCallToActionFragment ...BookingServicingCheckboxesAreaFragment ...BookingServicingTextFragment ...BookingServicingTextsFragment ...bookingServicingSearchForm ...bookingServicingLink ...bookingServicingCustomTriggerDatePickerFragment ...BookingServicingCustomTriggerTravelerSelectorFragment }  fragment bookingServicingCardFragment on BookingServicingCard { title graphic { __typename ...UIGraphicFragment } content { __typename ...bookingServicingCardElement } callToAction { __typename ...BookingServicingCardCallToActionFragment } displayAnalytics { __typename ...clientSideAnalytics } }  fragment propertyDateRange on PropertyDateRange { checkInDate { __typename ...date } checkOutDate { __typename ...date } }  fragment coordinates on Coordinates { latitude longitude }  fragment bookingServicingPrimaryPropertyCriteria on PrimaryPropertyCriteria { dateRange { __typename ...propertyDateRange } destination { regionId regionName pinnedPropertyId coordinates { __typename ...coordinates } excludedPropertyIds mapBounds { __typename ...coordinates } } rooms { adults children { age } } }  fragment bookingServicingBooleanValue on BooleanValue { id value }  fragment bookingServicingNumberValue on NumberValue { id value }  fragment bookingServicingDateValue on DateValue { id value { __typename ...date } }  fragment rangeValue on RangeValue { id min max }  fragment bookingServicingSelectedValue on SelectedValue { id value }  fragment bookingServicingShoppingSearchCriteria on ShoppingSearchCriteria { booleans { __typename ...bookingServicingBooleanValue } counts { __typename ...bookingServicingNumberValue } dates { __typename ...bookingServicingDateValue } ranges { __typename ...rangeValue } selections { __typename ...bookingServicingSelectedValue } }  fragment bookingServicingPropertySearchCriteria on PropertySearchCriteria { primary { __typename ...bookingServicingPrimaryPropertyCriteria } secondary { __typename ...bookingServicingShoppingSearchCriteria } }  fragment bookingServicingInformationCardFragment on BookingServicingInformationCard { displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } heading links { __typename ...egdsStandardLink } texts }  fragment BookingServicingInformationElementFragment on BookingServicingInformationElement { descriptions successDisplayAnalytics: displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } heading links { __typename ...egdsStandardLink } }  fragment bookingServicingHeadingFragment on BookingServicingHeading { heading link { __typename ...egdsStandardLink } }  fragment bookingServicingFooterFragment on BookingServicingFooter { buttons { __typename ...BookingServicingButtonFragment } text }  fragment bookingServicingHeadsUpSuccessFragment on BookingServicingHeadsUpSuccess { contents { __typename ...bookingServicingInformationCardFragment } elements { __typename ...BookingServicingInformationElementFragment } displayAnalytics { __typename ...clientSideAnalytics } successHeading: heading { __typename ...bookingServicingHeadingFragment } footer { __typename ...bookingServicingFooterFragment } }  fragment bookingServicingElement on BookingServicingElement { __typename ...bookingServicingCardFragment ...BookingServicingTextFragment ...BookingServicingButtonFragment }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment bookingServicingExitDialog on BookingServicingExitDialog { accessibility content { __typename ...bookingServicingElement } displayAnalyticsList { __typename ...uisPrimeClientSideAnalytics } graphic { __typename ...UIGraphicFragment } sheet { __typename ... on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } closeAccessibility closeText } } }  fragment bookingServicingToolbarDialogFragment on BookingServicingToolbarDialog { __typename ...bookingServicingExitDialog }  fragment BookingServicingToolbarNavigationFragment on BookingServicingToolbarNavigation { action { __typename ...BookingServicingClientActionFragment } buttonId buttonLabel iconLabel navigationType }  fragment BookingServicingToolbarFragment on BookingServicingToolbar { type title subtitle dialog { __typename ...bookingServicingToolbarDialogFragment } navigation { __typename ...BookingServicingToolbarNavigationFragment } }  fragment bookingServicingHeadsUpOverlayContentFragment on BookingServicingHeadsUpOverlayContent { content { __typename ...bookingServicingHeadsUpSuccessFragment } toolbar { __typename ...BookingServicingToolbarFragment } }  fragment bookingServicingPlainOverlayContentFragment on BookingServicingPlainOverlayContent { buttons { __typename ...BookingServicingButtonFragment } text { __typename ...egdsSpannableText } }  fragment bookingServicingOverlayContentFragment on BookingServicingOverlayContent { __typename ...bookingServicingHeadsUpOverlayContentFragment ...bookingServicingPlainOverlayContentFragment }  fragment bookingServicingOverlayContentContainerFragment on BookingServicingOverlayContentContainer { content { __typename ...bookingServicingOverlayContentFragment } contentId }  fragment bookingServicingShoppingActionTriggerFragment on ShoppingActionTrigger { accessibility actionId triggerType }  fragment bookingServicingShoppingOverlayFragment on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment bookingServicingShoppingOverlayContainerFragment on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...bookingServicingShoppingOverlayFragment } }  fragment bookingServicingShoppingJoinListContainerFragment on ShoppingJoinListContainer { actions { __typename actionId analytics { __typename ...clientSideAnalytics } ... on ShoppingNavigateToOverlay { overlayId } } overlays { __typename ...bookingServicingShoppingOverlayContainerFragment } }  fragment bookingServicingChangeLodgingSuccessFragment on BookingServicingChangeLodgingSuccess { banner { __typename ...BookingServicingMessagingElementFragment } cards { __typename ...bookingServicingCardFragment } criteria { __typename ...bookingServicingPropertySearchCriteria } successDisplayAnalytics: displayAnalytics { __typename ...clientSideAnalytics } heading subheading overlayContent { __typename ...bookingServicingOverlayContentContainerFragment } overlayTrigger { __typename ...bookingServicingShoppingActionTriggerFragment } shoppingJoinListContainer { __typename ...bookingServicingShoppingJoinListContainerFragment } }  fragment bookingServicingErrorFragment on BookingServicingError { servicingButtons: buttons { __typename ...BookingServicingButtonFragment } description displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } errorHeading: heading }  fragment BookingServicingChangeLodgingContentFragment on BookingServicingChangeLodgingContent { __typename ...bookingServicingChangeLodgingSuccessFragment ...bookingServicingErrorFragment }  fragment BookingServicingChangeLodgingResponseFragment on BookingServicingChangeLodgingResponse { content { __typename ...BookingServicingChangeLodgingContentFragment } toolbar { __typename ...BookingServicingToolbarFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BookingServicingChangeLodgingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcj/k$d;", "Lma/y0$a;", "Lcj/k$a;", "bookingServicingChangeLodging", "<init>", "(Lcj/k$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcj/k$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcj/k$a;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.k$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingChangeLodging bookingServicingChangeLodging;

        public Data(@NotNull BookingServicingChangeLodging bookingServicingChangeLodging) {
            Intrinsics.checkNotNullParameter(bookingServicingChangeLodging, "bookingServicingChangeLodging");
            this.bookingServicingChangeLodging = bookingServicingChangeLodging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingChangeLodging getBookingServicingChangeLodging() {
            return this.bookingServicingChangeLodging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.bookingServicingChangeLodging, ((Data) other).bookingServicingChangeLodging);
        }

        public int hashCode() {
            return this.bookingServicingChangeLodging.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(bookingServicingChangeLodging=" + this.bookingServicingChangeLodging + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingChangeLodgingQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<String>> confirmedChangeTypes, @NotNull BookingServicingChangeLodgingInput input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirmedChangeTypes, "confirmedChangeTypes");
        Intrinsics.checkNotNullParameter(input, "input");
        this.context = context;
        this.confirmedChangeTypes = confirmedChangeTypes;
        this.input = input;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<String>> m33871a() {
        return this.confirmedChangeTypes;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C22036f1.f76182a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BookingServicingChangeLodgingInput getInput() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m33877a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingChangeLodgingQuery)) {
            return false;
        }
        BookingServicingChangeLodgingQuery bookingServicingChangeLodgingQuery = (BookingServicingChangeLodgingQuery) other;
        return Intrinsics.m123810e(this.context, bookingServicingChangeLodgingQuery.context) && Intrinsics.m123810e(this.confirmedChangeTypes, bookingServicingChangeLodgingQuery.confirmedChangeTypes) && Intrinsics.m123810e(this.input, bookingServicingChangeLodgingQuery.input);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.confirmedChangeTypes.hashCode()) * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "83fbbedb489f2fd91fd380dad3deaeab15e87950df586666bc6e38278801fbbb";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "BookingServicingChangeLodging";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C30179k.f112771a.m90068a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C22040g1.f76194a.m64647a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BookingServicingChangeLodgingQuery(context=" + this.context + ", confirmedChangeTypes=" + this.confirmedChangeTypes + ", input=" + this.input + ")";
    }
}
