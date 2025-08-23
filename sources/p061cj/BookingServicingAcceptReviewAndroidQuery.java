package p061cj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import dj.C22019b0;
import dj.C22107y;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.BookingServicingAcceptFlightInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p267gj.C30174f;
import qa.InterfaceC62145g;
import re.BookingServicingReviewAcceptContentFragment;
import re.BookingServicingToolbarFragment;

/* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006,%-+.(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006/"}, m122960d2 = {"Lcj/f;", "Lma/y0;", "Lcj/f$d;", "Lmd0/u40;", "context", "Lmd0/bo;", "criteriaInput", "<init>", "(Lmd0/u40;Lmd0/bo;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/bo;", "()Lmd0/bo;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cj.f, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingAcceptReviewAndroidQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f42340d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingAcceptFlightInput criteriaInput;

    /* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/f$a;", "", "Lcj/f$e;", "reviewAccept", "<init>", "(Lcj/f$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/f$e;", "()Lcj/f$e;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.f$a, reason: from toString */
    public static final /* data */ class BookingServicingAccept {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewAccept reviewAccept;

        public BookingServicingAccept(@NotNull ReviewAccept reviewAccept) {
            Intrinsics.checkNotNullParameter(reviewAccept, "reviewAccept");
            this.reviewAccept = reviewAccept;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ReviewAccept getReviewAccept() {
            return this.reviewAccept;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BookingServicingAccept) && Intrinsics.m123810e(this.reviewAccept, ((BookingServicingAccept) other).reviewAccept);
        }

        public int hashCode() {
            return this.reviewAccept.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingServicingAccept(reviewAccept=" + this.reviewAccept + ")";
        }
    }

    /* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcj/f$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m33815a() {
            return "query BookingServicingAcceptReviewAndroidQuery($context: ContextInput!, $criteriaInput: BookingServicingAcceptFlightInput!) { bookingServicingAccept(context: $context, criteria: $criteriaInput) { reviewAccept { content { __typename ...bookingServicingReviewAcceptContentFragment } toolbar { __typename ...BookingServicingToolbarFragment } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment bookingServicingUiPrimaryButton on UIPrimaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiSecondaryButton on UISecondaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiTertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment bookingServicingUiButtons on EGDSButton { __typename ...bookingServicingUiPrimaryButton ...bookingServicingUiSecondaryButton ...bookingServicingUiTertiaryButton }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment bookingServicingCancelFlightInputType on BookingServicingCancelFlightInputType { airRecordLocator cancelType obid tripId tripViewId tripItemId }  fragment bookingServicingCancelView on BookingServicingCancelView { cancelInputs { __typename ...bookingServicingCancelFlightInputType } cancelView }  fragment bookingServicingPreviousView on BookingServicingPreviousView { accessibility }  fragment flightsJourneyCriteriaInputType on FlightsJourneyCriteriaInputType { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferencesInputType on FlightsSearchPreferencesInputType { advancedFilters airline cabinClass }  fragment primaryFlightCriteriaInputType on PrimaryFlightCriteriaInputType { journeyCriterias { __typename ...flightsJourneyCriteriaInputType } searchPreferences { __typename ...flightsSearchPreferencesInputType } travelers { age type } tripType }  fragment flightSearchCriteriaInputType on FlightSearchCriteriaInputType { primary { __typename ...primaryFlightCriteriaInputType } }  fragment bookingChangeFlightInputType on BookingChangeFlightInputType { airRecordLocator client conversationId flightSearchCriteria { __typename ...flightSearchCriteriaInputType } opaqueId selectedChanges { name value } tripId tripItemId tripViewId }  fragment bookingServicingChangeView on BookingServicingChangeView { changeView changeInputs { __typename ...bookingChangeFlightInputType } }  fragment bookingServicingAcceptFlightInputType on BookingServicingAcceptFlightInputType { airRecordLocator obid tripId tripItemId tripViewId }  fragment bookingServicingAcceptView on BookingServicingAcceptView { acceptInputs { __typename ...bookingServicingAcceptFlightInputType } acceptView }  fragment bookingServicingSearchFlightCriteriaInputType on BookingServicingSearchFlightCriteriaInputType { jcid obid tripType }  fragment bookingServicingSearchCriteriaInputType on BookingServicingSearchCriteriaInputType { flightCriteriaInput { __typename ...bookingServicingSearchFlightCriteriaInputType } }  fragment bookingServicingStrategyType on BookingServicingStrategyType { flow path intent }  fragment bookingServicingSearchView on BookingServicingSearchView { searchInputs { __typename ...bookingServicingSearchCriteriaInputType } strategy { __typename ...bookingServicingStrategyType } }  fragment bookingServicingFlightHeadsUpCriteriaInputType on BookingServicingFlightHeadsUpCriteriaInputType { airRecordLocator obid tripId tripItemId tripViewId }  fragment bookingServicingLodgingHeadsUpCriteriaInputType on BookingServicingLodgingHeadsUpCriteriaInputType { orderLineGuid orderNumber tripId tripItemId tripViewId }  fragment bookingServicingHeadsUpCriteriaInputType on BookingServicingHeadsUpCriteriaInputType { flightCriteriaInput { __typename ...bookingServicingFlightHeadsUpCriteriaInputType } lodgingCriteriaInput { __typename ...bookingServicingLodgingHeadsUpCriteriaInputType } }  fragment bookingServicingHeadsUpView on BookingServicingHeadsUpView { criteriaInput { __typename ...bookingServicingHeadsUpCriteriaInputType } strategy { __typename ...bookingServicingStrategyType } }  fragment BookingServicingClientActionFragment on BookingServicingClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ... on BookingServicingCancellationAction { __typename } ... on BookingServicingChangeRedirectAction { redirectURI { __typename ...uri } } ... on BookingServicingCloseAction { __typename } ... on BookingServicingRefetch { __typename } ... on BookingServicingResourceLinkAction { __typename resource { __typename ...uri } } ... on BookingServicingAppNavigation { __typename accessibility destination { __typename ...bookingServicingCancelView ...bookingServicingPreviousView ...bookingServicingChangeView ...bookingServicingAcceptView ...bookingServicingSearchView ...bookingServicingHeadsUpView } } ... on BookingServicingDeeplinkAction { __typename accessibility deeplink { value } } }  fragment BookingServicingButtonFragment on BookingServicingButton { button { __typename ...bookingServicingUiButtons } clientAction { __typename ...BookingServicingClientActionFragment } iconPosition }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment bookingServicingErrorFragment on BookingServicingError { servicingButtons: buttons { __typename ...BookingServicingButtonFragment } description displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } errorHeading: heading }  fragment bookingServicingFooterFragment on BookingServicingFooter { buttons { __typename ...BookingServicingButtonFragment } text }  fragment BookingServicingCardCallToActionFragment on BookingServicingCardCallToAction { buttons { __typename ...BookingServicingButtonFragment } footerText }  fragment BookingServicingBasicCheckBox on EGDSBasicCheckBox { description enabled value errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment BookingServicingCheckboxesAreaFragment on BookingServicingCheckboxesArea { checkAll { __typename ...BookingServicingBasicCheckBox } individuals { __typename ...BookingServicingBasicCheckBox } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment BookingServicingTextFragment on BookingServicingText { primary { __typename ...egdsTextWrapper } secondary { __typename ...egdsTextWrapper } }  fragment BookingServicingTextsFragment on BookingServicingTexts { texts { __typename ...BookingServicingTextFragment } }  fragment bookingServicingSearchForm on BookingServicingSearchForm { __typename }  fragment bookingServicingLink on BookingServicingLink { action { __typename ...BookingServicingClientActionFragment } analyticsPayload displayAnalytics { __typename ...clientSideAnalytics } link { __typename ...egdsStandardLink } }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDatePickerContent on EGDSDatePickerContent { accessibility dateKey text theme }  fragment date on Date { day month year }  fragment EGDSSingleDatePickerFragment on EGDSSingleDatePicker { buttonText clearButtonText clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } dateFormat datePickerContent { __typename ...egdsDatePickerContent } firstDayOfWeek footerText selectedStartDate { __typename ...date } showClearDatesButton startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDatePlaceholderText submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } __typename }  fragment bookingServicingCustomTriggerFragment on BookingServicingCustomTrigger { __typename ...bookingServicingUiPrimaryButton ...bookingServicingUiSecondaryButton ...bookingServicingUiTertiaryButton }  fragment bookingServicingDatePickerValidationFragment on BookingServicingDatePickerValidation { message ruleName }  fragment bookingServicingCustomTriggerDatePickerFragment on BookingServicingCustomTriggerDatePicker { accessibility datePicker { __typename ...EGDSSingleDatePickerFragment } trigger { __typename ...bookingServicingCustomTriggerFragment } validationMessages { __typename ...bookingServicingDatePickerValidationFragment } }  fragment graphqlPair on GraphQLPair { key value }  fragment BookingServicingCustomTriggerTravelerSelectorFragment on BookingServicingCustomTriggerTravelerSelector { accessibility selector { __typename ...graphqlPair } trigger { __typename ...bookingServicingCustomTriggerFragment } }  fragment bookingServicingCardElement on BookingServicingCardElement { __typename ...BookingServicingCardCallToActionFragment ...BookingServicingCheckboxesAreaFragment ...BookingServicingTextFragment ...BookingServicingTextsFragment ...bookingServicingSearchForm ...bookingServicingLink ...bookingServicingCustomTriggerDatePickerFragment ...BookingServicingCustomTriggerTravelerSelectorFragment }  fragment bookingServicingCardFragment on BookingServicingCard { title graphic { __typename ...UIGraphicFragment } content { __typename ...bookingServicingCardElement } callToAction { __typename ...BookingServicingCardCallToActionFragment } displayAnalytics { __typename ...clientSideAnalytics } }  fragment egdsText on EGDSText { text }  fragment additionalInformationPopoverTextSection on AdditionalInformationPopoverTextSection { text { __typename ...egdsText } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsPriceUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment additionalInformationPopoverListSection on AdditionalInformationPopoverListSection { content { __typename items { text } ...egdsPriceUnorderedList ...egdsOrderedList } }  fragment additionalInformationPopoverGridSection on AdditionalInformationPopoverGridSection { subSections { header { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } items { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } enrichedValue { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } } }  fragment additionalInformationPopoverSection on AdditionalInformationPopoverSection { __typename ...additionalInformationPopoverTextSection ...additionalInformationPopoverListSection ...additionalInformationPopoverGridSection }  fragment additionalInformationPopover on AdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } secondaries enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineHeading on PriceLineHeading { primary additionalInfo { __typename ...additionalInformationPopover } icon { __typename ...icon } size }  fragment pricePresentationAdditionalInformationPopover on PricePresentationAdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsStackedDialogFooter on EGDSStackedDialogFooter { buttons { __typename ...egdsButton } }  fragment egdsDialogFooter on EGDSDialogFooter { __typename ...egdsStackedDialogFooter }  fragment pricePresentationAdditionalInformationDialog on PricePresentationAdditionalInformationDialog { closeAnalytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } footer { __typename ...egdsDialogFooter } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment priceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformationPopover ...pricePresentationAdditionalInformationDialog } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment priceLineBadge on PriceLineBadge { badge { __typename accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } }  fragment inlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...priceLineText } }  fragment pricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...priceLineText ...priceLineBadge ...inlinePriceLineText }  fragment pricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...pricePresentationLineItemMessage } secondaryMessages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationLineItem on PricePresentationLineItem { name { __typename ...pricePresentationLineItemEntry } enrichedValue { __typename ...pricePresentationLineItemEntry } }  fragment pricePresentationSubSection on PricePresentationSubSection { header { __typename ...pricePresentationLineItem } items { __typename ...pricePresentationLineItem } }  fragment pricePresentationSection on PricePresentationSection { header { __typename ...pricePresentationLineItem } subSections { __typename ...pricePresentationSubSection } }  fragment pricePresentationFooter on PricePresentationFooter { header messages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationTitle on PricePresentationTitle { primary }  fragment pricePresentation on PricePresentation { header { primary } sections { __typename ...pricePresentationSection } footer { __typename ...pricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment egdsExpandoLinkFragment on EGDSExpandoLink { collapseAnalytics { __typename ...clientSideAnalytics } collapsedAccessibilityText collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } collapseAnalytics { __typename ...clientSideAnalytics } expanded expandedAccessibilityText expandedLabel }  fragment BookingServicingPriceDetailsFragment on BookingServicingPriceDetails { content { __typename ...pricePresentation } expando { collapsedLabel { __typename ...BookingServicingTextFragment } expando { __typename expanded expandAnalytics { __typename ...clientSideAnalytics } collapseAnalytics { __typename ...clientSideAnalytics } ...egdsExpandoLinkFragment } displayAnalytics { __typename ...clientSideAnalytics } } }  fragment bookingServicingBreakdownItemFragment on BookingServicingBreakdownItem { accessibilityMessage name value }  fragment BookingServicingFlightRefundSummaryCardFragment on BookingServicingFlightRefundSummaryCard { descriptionMessages { __typename ...egdsSpannableText } refundSummaryAnalytics: displayAnalytics { __typename ...clientSideAnalytics } refundSummaryHeading: heading refundDetails { __typename ...BookingServicingPriceDetailsFragment } totalRefundAmount { __typename ...bookingServicingBreakdownItemFragment } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment FlightsClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } eventType urls }  fragment FlightsStandardBadgeFragment on EGDSBadge { accessibility text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment FlightsToggle on FlightsToggle { expandActionable { accessibilityMessage action analytics { __typename ...FlightsAnalytics } icon { __typename ...icon } } collapseActionable { accessibilityMessage action analytics { __typename ...FlightsAnalytics } icon { __typename ...icon } } }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment FlightsStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text disabled egdsElementId }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment FlightsIconAndLabelFragment on FlightsIconAndLabel { theme displayAnalyticsList { __typename ...FlightsClientSideAnalyticsFragment } accessibility icon { __typename ...icon } label subLabel subText { __typename ...EGDSStylizedTextFragment } }  fragment EGClickstreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalytics on FlightsClickStreamAnalytics { event { __typename ...EGClickstreamEvent } payload }  fragment flightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility egcsAnalytics { __typename ...FlightsClickStreamAnalytics } resource { value } target }  fragment FlightExperienceActionLinkFragment on FlightsExperienceActionLink { accessibility primary disabled egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalytics } icon { __typename ...iconFragment } iconPosition clientAction { __typename ...flightResourceLinkActionFragment } }  fragment FlightsLabelAndLinkFragment on FlightsLabelAndLink { label { __typename ...egdsSpannableText } linkInfo { __typename ...FlightExperienceActionLinkFragment } }  fragment FlightsIconAndLabel on FlightsIconAndLabel { icon { __typename ...icon } label subLabel accessibility theme displayAnalytics { __typename ...FlightsAnalytics } displayAnalyticsList { __typename ...clientSideAnalytics } value }  fragment FlightsJourneyAmenities on FlightsJourneyAmenities { accessibilityMessage amenities { __typename ...FlightsIconAndLabel } analytics { __typename ...FlightsAnalytics } }  fragment JourneyConnectionFragment on FlightsConnectionInformation { flightsConnection { airlineInfo aircraftModel cabinClassAndBookingCode duration flightInfoLinks { __typename ...FlightsLabelAndLinkFragment } journeyAmenities { __typename ...FlightsJourneyAmenities } flightInfoLinks { __typename ...FlightsLabelAndLinkFragment } connectionDeparture { icon { __typename ...icon } overnightMessage titleAndAccessibilityMessage { text accessibilityMessage } subtitle } connectionArrival { icon { __typename ...icon } overnightMessage titleAndAccessibilityMessage { text accessibilityMessage } subtitle } } }  fragment flightsConnectionInformationFragment on FlightsConnectionInformation { __typename ...JourneyConnectionFragment }  fragment flightsAdditionalInfoFragment on AdditionalInformation { durationAndStop nextFlightOriginAirport }  fragment journeyConnectionInformationFragment on JourneyConnectionInformation { __typename ...flightsConnectionInformationFragment ...flightsAdditionalInfoFragment }  fragment flightsJourneySectionFragment on JourneySection { journeyConnectionInformation { __typename ...journeyConnectionInformationFragment } }  fragment bookingServicingFlightJourneyDetailsFragment on FlightsJourneyDetails { badge { badge { __typename ...FlightsStandardBadgeFragment } link { __typename ...FlightsStandardLinkFragment } } journeyAmenities { __typename ...FlightsIconAndLabelFragment } journeySections { __typename ...flightsJourneySectionFragment } }  fragment BookingServicingJourneyDetailsExpandableFragment on FlightsDetailedJourneyInformation { displayAnalytics { __typename ...FlightsClientSideAnalyticsFragment } badges { __typename ...FlightsStandardBadgeFragment } details { __typename ...FlightsToggle } flightJourneyDetails { __typename ...bookingServicingFlightJourneyDetailsFragment } link { __typename ...FlightsStandardLinkFragment } }  fragment BookingServicingFlightLegDetailsFragment on BookingServicingFlightLegDetails { badge { __typename ...egdsBadge } departureDate departureTime departureTimeAccessibilityMessage flightInfo { __typename ...egdsGraphicText } originAndDestination originAndDestinationAccessibilityMessage stopOverDetails flightsDetailedJourneyInformation { __typename ...BookingServicingJourneyDetailsExpandableFragment } }  fragment egdsExpandoListItemFragment on EGDSExpandoListItem { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expandedLabel expanded }  fragment BookingServicingFlightsTripSummaryCardFragment on BookingServicingFlightsTripSummaryCard { badge { __typename ...egdsBadge } tripSummaryDescription: description { __typename ...egdsSpannableText } tripSummaryAnalytics: displayAnalytics { __typename ...clientSideAnalytics } tripSummaryHeading: heading legs { __typename ...BookingServicingFlightLegDetailsFragment } subheading travelers { __typename ...egdsGraphicText } travelersTripType tripSummaryExpando: expando { __typename ...egdsExpandoListItemFragment } }  fragment BookingServicingItemsBreakdownCardFragment on BookingServicingItemsBreakdownCard { description itemsBreakdownAnalytics: displayAnalytics { __typename ...clientSideAnalytics } itemsBreakdownHeading: heading items { __typename ...bookingServicingBreakdownItemFragment } }  fragment bookingServicingMessagesFragment on BookingServicingMessages { messagesAnalytics: displayAnalytics { __typename ...clientSideAnalytics } heading messages { __typename ...bookingServicingCardFragment } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment BookingServicingMessagingElementFragment on BookingServicingMessagingElement { component { __typename ...egdsStandardMessagingCard ...uiBanner } messagingElementsAnalytics: displayAnalytics { __typename ...clientSideAnalytics } }  fragment BookingServicingGraphicTextFragment on BookingServicingGraphicText { graphic { __typename ...UIGraphicFragment } text }  fragment BookingServicingFlightsDetailedCardTravelersFragment on BookingServicingFlightsDetailedCardTravelers { heading travelers { __typename ...BookingServicingGraphicTextFragment } }  fragment BookingServicingFlightsDetailedCardDescriptionFragment on BookingServicingFlightsDetailedCardDescription { heading description { __typename ...egdsSpannableText } travelReferenceNumbers { __typename ...egdsSpannableText } }  fragment BookingServicingFlightsDetailedCardFlightDetailsFragment on BookingServicingFlightsDetailedCardFlightDetails { legs { __typename ...BookingServicingFlightLegDetailsFragment } travelerTripSummary }  fragment BookingServicingFlightsDetailedCardSectionContentFragment on BookingServicingFlightsDetailedCardSectionContent { __typename ...BookingServicingFlightsDetailedCardTravelersFragment ...BookingServicingFlightsDetailedCardDescriptionFragment ...BookingServicingFlightsDetailedCardFlightDetailsFragment }  fragment BookingServicingFlightsDetailedCardSectionFragment on BookingServicingFlightsDetailedCardSection { contents { __typename ...BookingServicingFlightsDetailedCardSectionContentFragment } }  fragment BookingServicingFlightsTripDetailedCardFragment on BookingServicingFlightsTripDetailedCard { tripDetailedCardAnalytics: displayAnalytics { __typename ...clientSideAnalytics } sections { __typename ...BookingServicingFlightsDetailedCardSectionFragment } }  fragment bookingServicingExternalComponent on BookingServicingExternalComponent { ref }  fragment bookingServicingSummaryFragment on BookingServicingSummary { __typename ...bookingServicingCardFragment ...BookingServicingFlightRefundSummaryCardFragment ...BookingServicingFlightsTripSummaryCardFragment ...BookingServicingItemsBreakdownCardFragment ...bookingServicingMessagesFragment ...BookingServicingMessagingElementFragment ...BookingServicingFlightsTripDetailedCardFragment ...bookingServicingExternalComponent }  fragment bookingServicingSummaryPresentationFragment on BookingServicingSummaryPresentation { heading displayAnalytics { __typename ...clientSideAnalytics } content { __typename ...bookingServicingSummaryFragment } }  fragment bookingServicingReviewAcceptSuccessFragment on BookingServicingReviewAcceptSuccess { footer { __typename ...bookingServicingFooterFragment } presentation { __typename ...bookingServicingSummaryPresentationFragment } }  fragment bookingServicingReviewAcceptContentFragment on BookingServicingReviewAcceptContent { __typename ...bookingServicingErrorFragment ...bookingServicingReviewAcceptSuccessFragment }  fragment bookingServicingElement on BookingServicingElement { __typename ...bookingServicingCardFragment ...BookingServicingTextFragment ...BookingServicingButtonFragment }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment bookingServicingExitDialog on BookingServicingExitDialog { accessibility content { __typename ...bookingServicingElement } displayAnalyticsList { __typename ...uisPrimeClientSideAnalytics } graphic { __typename ...UIGraphicFragment } sheet { __typename ... on EGDSSheet { closeAnalytics { __typename ...uisPrimeClientSideAnalytics } closeAccessibility closeText } } }  fragment bookingServicingToolbarDialogFragment on BookingServicingToolbarDialog { __typename ...bookingServicingExitDialog }  fragment BookingServicingToolbarNavigationFragment on BookingServicingToolbarNavigation { action { __typename ...BookingServicingClientActionFragment } buttonId buttonLabel iconLabel navigationType }  fragment BookingServicingToolbarFragment on BookingServicingToolbar { type title subtitle dialog { __typename ...bookingServicingToolbarDialogFragment } navigation { __typename ...BookingServicingToolbarNavigationFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcj/f$c;", "", "", "__typename", "Lre/bb;", "bookingServicingReviewAcceptContentFragment", "<init>", "(Ljava/lang/String;Lre/bb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/bb;", "()Lre/bb;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.f$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingReviewAcceptContentFragment bookingServicingReviewAcceptContentFragment;

        public Content(@NotNull String __typename, @NotNull BookingServicingReviewAcceptContentFragment bookingServicingReviewAcceptContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingReviewAcceptContentFragment, "bookingServicingReviewAcceptContentFragment");
            this.__typename = __typename;
            this.bookingServicingReviewAcceptContentFragment = bookingServicingReviewAcceptContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingReviewAcceptContentFragment getBookingServicingReviewAcceptContentFragment() {
            return this.bookingServicingReviewAcceptContentFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.bookingServicingReviewAcceptContentFragment, content.bookingServicingReviewAcceptContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingReviewAcceptContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", bookingServicingReviewAcceptContentFragment=" + this.bookingServicingReviewAcceptContentFragment + ")";
        }
    }

    /* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcj/f$d;", "Lma/y0$a;", "Lcj/f$a;", "bookingServicingAccept", "<init>", "(Lcj/f$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcj/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcj/f$a;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.f$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingAccept bookingServicingAccept;

        public Data(@NotNull BookingServicingAccept bookingServicingAccept) {
            Intrinsics.checkNotNullParameter(bookingServicingAccept, "bookingServicingAccept");
            this.bookingServicingAccept = bookingServicingAccept;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingAccept getBookingServicingAccept() {
            return this.bookingServicingAccept;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.bookingServicingAccept, ((Data) other).bookingServicingAccept);
        }

        public int hashCode() {
            return this.bookingServicingAccept.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(bookingServicingAccept=" + this.bookingServicingAccept + ")";
        }
    }

    /* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcj/f$e;", "", "Lcj/f$c;", "content", "Lcj/f$f;", "toolbar", "<init>", "(Lcj/f$c;Lcj/f$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/f$c;", "()Lcj/f$c;", "b", "Lcj/f$f;", "()Lcj/f$f;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.f$e, reason: from toString */
    public static final /* data */ class ReviewAccept {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toolbar toolbar;

        public ReviewAccept(@NotNull Content content, @NotNull Toolbar toolbar) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            this.content = content;
            this.toolbar = toolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Toolbar getToolbar() {
            return this.toolbar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewAccept)) {
                return false;
            }
            ReviewAccept reviewAccept = (ReviewAccept) other;
            return Intrinsics.m123810e(this.content, reviewAccept.content) && Intrinsics.m123810e(this.toolbar, reviewAccept.toolbar);
        }

        public int hashCode() {
            return (this.content.hashCode() * 31) + this.toolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewAccept(content=" + this.content + ", toolbar=" + this.toolbar + ")";
        }
    }

    /* compiled from: BookingServicingAcceptReviewAndroidQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcj/f$f;", "", "", "__typename", "Lre/pe;", "bookingServicingToolbarFragment", "<init>", "(Ljava/lang/String;Lre/pe;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pe;", "()Lre/pe;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.f$f, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingToolbarFragment bookingServicingToolbarFragment;

        public Toolbar(@NotNull String __typename, @NotNull BookingServicingToolbarFragment bookingServicingToolbarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingToolbarFragment, "bookingServicingToolbarFragment");
            this.__typename = __typename;
            this.bookingServicingToolbarFragment = bookingServicingToolbarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingToolbarFragment getBookingServicingToolbarFragment() {
            return this.bookingServicingToolbarFragment;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.bookingServicingToolbarFragment, toolbar.bookingServicingToolbarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingToolbarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", bookingServicingToolbarFragment=" + this.bookingServicingToolbarFragment + ")";
        }
    }

    public BookingServicingAcceptReviewAndroidQuery(@NotNull ContextInput context, @NotNull BookingServicingAcceptFlightInput criteriaInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        this.context = context;
        this.criteriaInput = criteriaInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C22107y.f76363a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BookingServicingAcceptFlightInput getCriteriaInput() {
        return this.criteriaInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m33815a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingAcceptReviewAndroidQuery)) {
            return false;
        }
        BookingServicingAcceptReviewAndroidQuery bookingServicingAcceptReviewAndroidQuery = (BookingServicingAcceptReviewAndroidQuery) other;
        return Intrinsics.m123810e(this.context, bookingServicingAcceptReviewAndroidQuery.context) && Intrinsics.m123810e(this.criteriaInput, bookingServicingAcceptReviewAndroidQuery.criteriaInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.criteriaInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3580bf6b487d531a734f1f40e1326dfc7b2a09c9469f9bee64a004a6e21d58af";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "BookingServicingAcceptReviewAndroidQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C30174f.f112733a.m90063a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C22019b0.f76139a.m64609a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BookingServicingAcceptReviewAndroidQuery(context=" + this.context + ", criteriaInput=" + this.criteriaInput + ")";
    }
}
