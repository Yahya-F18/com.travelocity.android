package p061cj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import dj.C22080q1;
import dj.C22088s1;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p211ej.BookingServicingHeadsUpFragment;
import p267gj.C30182n;
import qa.InterfaceC62145g;

/* compiled from: BookingServicingHeadsUpQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-'0*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lcj/n;", "Lma/y0;", "Lcj/n$c;", "Lmd0/u40;", "context", "Lmd0/jr;", "criteriaInput", "Lmd0/nt;", "strategy", "<init>", "(Lmd0/u40;Lmd0/jr;Lmd0/nt;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/jr;", "()Lmd0/jr;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/nt;", "()Lmd0/nt;", "d", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cj.n, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingHeadsUpQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f42428e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingHeadsUpCriteriaInput criteriaInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingStrategyInput strategy;

    /* compiled from: BookingServicingHeadsUpQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/n$a;", "", "Lcj/n$d;", "presentation", "<init>", "(Lcj/n$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/n$d;", "()Lcj/n$d;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.n$a, reason: from toString */
    public static final /* data */ class BookingServicingHeadsUp {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Presentation presentation;

        public BookingServicingHeadsUp(Presentation presentation) {
            this.presentation = presentation;
        }

        /* renamed from: a, reason: from getter */
        public final Presentation getPresentation() {
            return this.presentation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BookingServicingHeadsUp) && Intrinsics.m123810e(this.presentation, ((BookingServicingHeadsUp) other).presentation);
        }

        public int hashCode() {
            Presentation presentation = this.presentation;
            if (presentation == null) {
                return 0;
            }
            return presentation.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingServicingHeadsUp(presentation=" + this.presentation + ")";
        }
    }

    /* compiled from: BookingServicingHeadsUpQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcj/n$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.n$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m33896a() {
            return "query bookingServicingHeadsUpQuery($context: ContextInput!, $criteriaInput: BookingServicingHeadsUpCriteriaInput!, $strategy: BookingServicingStrategyInput!) { bookingServicingHeadsUp(context: $context) { presentation(context: $context, criteriaInput: $criteriaInput, strategy: $strategy) { __typename ...BookingServicingHeadsUpFragment } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment bookingServicingUiPrimaryButton on UIPrimaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiSecondaryButton on UISecondaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiTertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiButtons on EGDSButton { __typename ...bookingServicingUiPrimaryButton ...bookingServicingUiSecondaryButton ...bookingServicingUiTertiaryButton }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment bookingServicingCancelFlightInputType on BookingServicingCancelFlightInputType { airRecordLocator cancelType obid tripId tripViewId tripItemId }  fragment bookingServicingCancelView on BookingServicingCancelView { cancelInputs { __typename ...bookingServicingCancelFlightInputType } cancelView }  fragment bookingServicingPreviousView on BookingServicingPreviousView { accessibility }  fragment flightsJourneyCriteriaInputType on FlightsJourneyCriteriaInputType { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferencesInputType on FlightsSearchPreferencesInputType { advancedFilters airline cabinClass }  fragment primaryFlightCriteriaInputType on PrimaryFlightCriteriaInputType { journeyCriterias { __typename ...flightsJourneyCriteriaInputType } searchPreferences { __typename ...flightsSearchPreferencesInputType } travelers { age type } tripType }  fragment flightSearchCriteriaInputType on FlightSearchCriteriaInputType { primary { __typename ...primaryFlightCriteriaInputType } }  fragment bookingChangeFlightInputType on BookingChangeFlightInputType { airRecordLocator client conversationId flightSearchCriteria { __typename ...flightSearchCriteriaInputType } opaqueId selectedChanges { name value } tripId tripItemId tripViewId }  fragment bookingServicingChangeView on BookingServicingChangeView { changeView changeInputs { __typename ...bookingChangeFlightInputType } }  fragment bookingServicingAcceptFlightInputType on BookingServicingAcceptFlightInputType { airRecordLocator obid tripId tripItemId tripViewId }  fragment bookingServicingAcceptView on BookingServicingAcceptView { acceptInputs { __typename ...bookingServicingAcceptFlightInputType } acceptView }  fragment bookingServicingSearchFlightCriteriaInputType on BookingServicingSearchFlightCriteriaInputType { jcid obid tripType }  fragment bookingServicingSearchCriteriaInputType on BookingServicingSearchCriteriaInputType { flightCriteriaInput { __typename ...bookingServicingSearchFlightCriteriaInputType } }  fragment bookingServicingStrategyType on BookingServicingStrategyType { flow path intent }  fragment bookingServicingSearchView on BookingServicingSearchView { searchInputs { __typename ...bookingServicingSearchCriteriaInputType } strategy { __typename ...bookingServicingStrategyType } }  fragment bookingServicingFlightHeadsUpCriteriaInputType on BookingServicingFlightHeadsUpCriteriaInputType { airRecordLocator obid tripId tripItemId tripViewId }  fragment bookingServicingLodgingHeadsUpCriteriaInputType on BookingServicingLodgingHeadsUpCriteriaInputType { orderLineGuid orderNumber tripId tripItemId tripViewId }  fragment bookingServicingHeadsUpCriteriaInputType on BookingServicingHeadsUpCriteriaInputType { flightCriteriaInput { __typename ...bookingServicingFlightHeadsUpCriteriaInputType } lodgingCriteriaInput { __typename ...bookingServicingLodgingHeadsUpCriteriaInputType } }  fragment bookingServicingHeadsUpView on BookingServicingHeadsUpView { criteriaInput { __typename ...bookingServicingHeadsUpCriteriaInputType } strategy { __typename ...bookingServicingStrategyType } }  fragment BookingServicingClientActionFragment on BookingServicingClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ... on BookingServicingCancellationAction { __typename } ... on BookingServicingChangeRedirectAction { redirectURI { __typename ...uri } } ... on BookingServicingCloseAction { __typename } ... on BookingServicingRefetch { __typename } ... on BookingServicingResourceLinkAction { __typename resource { __typename ...uri } } ... on BookingServicingAppNavigation { __typename accessibility destination { __typename ...bookingServicingCancelView ...bookingServicingPreviousView ...bookingServicingChangeView ...bookingServicingAcceptView ...bookingServicingSearchView ...bookingServicingHeadsUpView } } ... on BookingServicingDeeplinkAction { __typename accessibility deeplink { value } } }  fragment BookingServicingButtonFragment on BookingServicingButton { button { __typename ...bookingServicingUiButtons } clientAction { __typename ...BookingServicingClientActionFragment } iconPosition }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment bookingServicingErrorFragment on BookingServicingError { servicingButtons: buttons { __typename ...BookingServicingButtonFragment } description displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } errorHeading: heading }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment bookingServicingInformationCardFragment on BookingServicingInformationCard { displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } heading links { __typename ...egdsStandardLink } texts }  fragment BookingServicingInformationElementFragment on BookingServicingInformationElement { descriptions successDisplayAnalytics: displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } heading links { __typename ...egdsStandardLink } }  fragment bookingServicingHeadingFragment on BookingServicingHeading { heading link { __typename ...egdsStandardLink } }  fragment bookingServicingFooterFragment on BookingServicingFooter { buttons { __typename ...BookingServicingButtonFragment } text }  fragment bookingServicingHeadsUpSuccessFragment on BookingServicingHeadsUpSuccess { contents { __typename ...bookingServicingInformationCardFragment } elements { __typename ...BookingServicingInformationElementFragment } displayAnalytics { __typename ...clientSideAnalytics } successHeading: heading { __typename ...bookingServicingHeadingFragment } footer { __typename ...bookingServicingFooterFragment } }  fragment bookingServicingHeadsUpContentFragment on BookingServicingHeadsUpContent { __typename ...bookingServicingErrorFragment ...bookingServicingHeadsUpSuccessFragment }  fragment BookingServicingCardCallToActionFragment on BookingServicingCardCallToAction { buttons { __typename ...BookingServicingButtonFragment } footerText }  fragment BookingServicingBasicCheckBox on EGDSBasicCheckBox { description enabled value errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment BookingServicingCheckboxesAreaFragment on BookingServicingCheckboxesArea { checkAll { __typename ...BookingServicingBasicCheckBox } individuals { __typename ...BookingServicingBasicCheckBox } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment BookingServicingTextFragment on BookingServicingText { primary { __typename ...egdsTextWrapper } secondary { __typename ...egdsTextWrapper } }  fragment BookingServicingTextsFragment on BookingServicingTexts { texts { __typename ...BookingServicingTextFragment } }  fragment bookingServicingSearchForm on BookingServicingSearchForm { __typename }  fragment bookingServicingLink on BookingServicingLink { action { __typename ...BookingServicingClientActionFragment } analyticsPayload displayAnalytics { __typename ...clientSideAnalytics } link { __typename ...egdsStandardLink } }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDatePickerContent on EGDSDatePickerContent { accessibility dateKey text theme }  fragment date on Date { day month year }  fragment EGDSSingleDatePickerFragment on EGDSSingleDatePicker { buttonText clearButtonText clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } dateFormat datePickerContent { __typename ...egdsDatePickerContent } firstDayOfWeek footerText selectedStartDate { __typename ...date } showClearDatesButton startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDatePlaceholderText submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } __typename }  fragment bookingServicingCustomTriggerFragment on BookingServicingCustomTrigger { __typename ...bookingServicingUiPrimaryButton ...bookingServicingUiSecondaryButton ...bookingServicingUiTertiaryButton }  fragment bookingServicingDatePickerValidationFragment on BookingServicingDatePickerValidation { message ruleName }  fragment bookingServicingCustomTriggerDatePickerFragment on BookingServicingCustomTriggerDatePicker { accessibility datePicker { __typename ...EGDSSingleDatePickerFragment } trigger { __typename ...bookingServicingCustomTriggerFragment } validationMessages { __typename ...bookingServicingDatePickerValidationFragment } }  fragment graphqlPair on GraphQLPair { key value }  fragment BookingServicingCustomTriggerTravelerSelectorFragment on BookingServicingCustomTriggerTravelerSelector { accessibility selector { __typename ...graphqlPair } trigger { __typename ...bookingServicingCustomTriggerFragment } }  fragment bookingServicingCardElement on BookingServicingCardElement { __typename ...BookingServicingCardCallToActionFragment ...BookingServicingCheckboxesAreaFragment ...BookingServicingTextFragment ...BookingServicingTextsFragment ...bookingServicingSearchForm ...bookingServicingLink ...bookingServicingCustomTriggerDatePickerFragment ...BookingServicingCustomTriggerTravelerSelectorFragment }  fragment bookingServicingCardFragment on BookingServicingCard { title graphic { __typename ...UIGraphicFragment } content { __typename ...bookingServicingCardElement } callToAction { __typename ...BookingServicingCardCallToActionFragment } displayAnalytics { __typename ...clientSideAnalytics } }  fragment bookingServicingElement on BookingServicingElement { __typename ...bookingServicingCardFragment ...BookingServicingTextFragment ...BookingServicingButtonFragment }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment bookingServicingExitDialog on BookingServicingExitDialog { accessibility content { __typename ...bookingServicingElement } displayAnalyticsList { __typename ...uisPrimeClientSideAnalytics } graphic { __typename ...UIGraphicFragment } sheet { __typename ... on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } closeAccessibility closeText } } }  fragment bookingServicingToolbarDialogFragment on BookingServicingToolbarDialog { __typename ...bookingServicingExitDialog }  fragment BookingServicingToolbarNavigationFragment on BookingServicingToolbarNavigation { action { __typename ...BookingServicingClientActionFragment } buttonId buttonLabel iconLabel navigationType }  fragment BookingServicingToolbarFragment on BookingServicingToolbar { type title subtitle dialog { __typename ...bookingServicingToolbarDialogFragment } navigation { __typename ...BookingServicingToolbarNavigationFragment } }  fragment BookingServicingHeadsUpFragment on BookingServicingHeadsUp { content { __typename ...bookingServicingHeadsUpContentFragment } toolbar { __typename ...BookingServicingToolbarFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BookingServicingHeadsUpQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcj/n$c;", "Lma/y0$a;", "Lcj/n$a;", "bookingServicingHeadsUp", "<init>", "(Lcj/n$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcj/n$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcj/n$a;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.n$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingHeadsUp bookingServicingHeadsUp;

        public Data(@NotNull BookingServicingHeadsUp bookingServicingHeadsUp) {
            Intrinsics.checkNotNullParameter(bookingServicingHeadsUp, "bookingServicingHeadsUp");
            this.bookingServicingHeadsUp = bookingServicingHeadsUp;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingHeadsUp getBookingServicingHeadsUp() {
            return this.bookingServicingHeadsUp;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.bookingServicingHeadsUp, ((Data) other).bookingServicingHeadsUp);
        }

        public int hashCode() {
            return this.bookingServicingHeadsUp.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(bookingServicingHeadsUp=" + this.bookingServicingHeadsUp + ")";
        }
    }

    /* compiled from: BookingServicingHeadsUpQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcj/n$d;", "", "", "__typename", "Lej/m;", "bookingServicingHeadsUpFragment", "<init>", "(Ljava/lang/String;Lej/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lej/m;", "()Lej/m;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.n$d, reason: from toString */
    public static final /* data */ class Presentation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment;

        public Presentation(@NotNull String __typename, @NotNull BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingHeadsUpFragment, "bookingServicingHeadsUpFragment");
            this.__typename = __typename;
            this.bookingServicingHeadsUpFragment = bookingServicingHeadsUpFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingHeadsUpFragment getBookingServicingHeadsUpFragment() {
            return this.bookingServicingHeadsUpFragment;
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
            if (!(other instanceof Presentation)) {
                return false;
            }
            Presentation presentation = (Presentation) other;
            return Intrinsics.m123810e(this.__typename, presentation.__typename) && Intrinsics.m123810e(this.bookingServicingHeadsUpFragment, presentation.bookingServicingHeadsUpFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingHeadsUpFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Presentation(__typename=" + this.__typename + ", bookingServicingHeadsUpFragment=" + this.bookingServicingHeadsUpFragment + ")";
        }
    }

    public BookingServicingHeadsUpQuery(@NotNull ContextInput context, @NotNull BookingServicingHeadsUpCriteriaInput criteriaInput, @NotNull BookingServicingStrategyInput strategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.context = context;
        this.criteriaInput = criteriaInput;
        this.strategy = strategy;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C22080q1.f76292a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BookingServicingHeadsUpCriteriaInput getCriteriaInput() {
        return this.criteriaInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BookingServicingStrategyInput getStrategy() {
        return this.strategy;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m33896a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingHeadsUpQuery)) {
            return false;
        }
        BookingServicingHeadsUpQuery bookingServicingHeadsUpQuery = (BookingServicingHeadsUpQuery) other;
        return Intrinsics.m123810e(this.context, bookingServicingHeadsUpQuery.context) && Intrinsics.m123810e(this.criteriaInput, bookingServicingHeadsUpQuery.criteriaInput) && Intrinsics.m123810e(this.strategy, bookingServicingHeadsUpQuery.strategy);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.criteriaInput.hashCode()) * 31) + this.strategy.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7c25468b2711f93fce21f25d1d6f80821a1631bc25c1c93b126c2904cfb0ed9a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "bookingServicingHeadsUpQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C30182n.f112786a.m90071a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C22088s1.f76316a.m64732a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BookingServicingHeadsUpQuery(context=" + this.context + ", criteriaInput=" + this.criteriaInput + ", strategy=" + this.strategy + ")";
    }
}
