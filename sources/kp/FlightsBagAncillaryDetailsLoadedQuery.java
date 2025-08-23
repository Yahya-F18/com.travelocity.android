package kp;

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
import mp.FlightsBaggageDetailsLoadedFragment;
import org.jetbrains.annotations.NotNull;
import p414lp.C44488b;
import p414lp.C44490d;
import p486op.C58170a;
import qa.InterfaceC62145g;

/* compiled from: FlightsBagAncillaryDetailsLoadedQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000402*,B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b0\u00103¨\u00065"}, m122960d2 = {"Lkp/a;", "Lma/y0;", "Lkp/a$c;", "Lmd0/u40;", "context", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/i91;", "queryState", "<init>", "(Lmd0/u40;Lmd0/b01;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/b01;", "()Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "d", "()Lma/w0;", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kp.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBagAncillaryDetailsLoadedQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f164563f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAncillaryCriteriaInput ancillaryCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* compiled from: FlightsBagAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkp/a$a;", "", "", "__typename", "Lmp/f3;", "flightsBaggageDetailsLoadedFragment", "<init>", "(Ljava/lang/String;Lmp/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/f3;", "()Lmp/f3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp.a$a, reason: from toString */
    public static final /* data */ class BaggageSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsBaggageDetailsLoadedFragment flightsBaggageDetailsLoadedFragment;

        public BaggageSelection(@NotNull String __typename, FlightsBaggageDetailsLoadedFragment flightsBaggageDetailsLoadedFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsBaggageDetailsLoadedFragment = flightsBaggageDetailsLoadedFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsBaggageDetailsLoadedFragment getFlightsBaggageDetailsLoadedFragment() {
            return this.flightsBaggageDetailsLoadedFragment;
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
            if (!(other instanceof BaggageSelection)) {
                return false;
            }
            BaggageSelection baggageSelection = (BaggageSelection) other;
            return Intrinsics.m123810e(this.__typename, baggageSelection.__typename) && Intrinsics.m123810e(this.flightsBaggageDetailsLoadedFragment, baggageSelection.flightsBaggageDetailsLoadedFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsBaggageDetailsLoadedFragment flightsBaggageDetailsLoadedFragment = this.flightsBaggageDetailsLoadedFragment;
            return iHashCode + (flightsBaggageDetailsLoadedFragment == null ? 0 : flightsBaggageDetailsLoadedFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "BaggageSelection(__typename=" + this.__typename + ", flightsBaggageDetailsLoadedFragment=" + this.flightsBaggageDetailsLoadedFragment + ")";
        }
    }

    /* compiled from: FlightsBagAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lkp/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m130547a() {
            return "query FlightsBagAncillaryDetailsLoaded($context: ContextInput!, $ancillaryCriteria: FlightsAncillaryCriteriaInput!, $shoppingContext: ShoppingContextInput, $queryState: FlightsQueryState) { flightsAncillary(context: $context, ancillaryCriteria: $ancillaryCriteria, shoppingContext: $shoppingContext, queryState: $queryState) { baggageSelection { __typename ...FlightsBaggageDetailsLoadedFragment } } }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment FlightsEGDSBasicPill on EGDSBasicPill { accessibility primary selected id disabled icon { __typename ...mark } }  fragment FlightsPillFragment on FlightsPill { actionAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } displayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } pill { __typename ...FlightsEGDSBasicPill } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsStandardSwitchFragment on FlightsStandardSwitch { switch { __typename ...egdsStandardSwitch } toggleOffAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } toggleOnAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment flightsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsStylizedText } text }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment FlightBagsGraphicTextFragment on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } accessibility }  fragment EGDSHeadingFragment on EGDSHeading { accessibility text headingType __typename }  fragment EGDSGraphicTextFragment on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } __typename }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment EGDSParagraphFragment on EGDSParagraph { text style __typename }  fragment EGDSInlineLinkFragment on EGDSInlineLink { action { __typename ...ActionFragment } size text __typename }  fragment EGDSTextFragment on EGDSText { __typename ...EGDSHeadingFragment ...EGDSGraphicTextFragment ...EGDSSpannableTextFragment ...EGDSPlainTextFragment ...EGDSStylizedTextFragment ...EGDSIconTextFragment ...EGDSParagraphFragment ...EGDSStandardLinkFragment ...EGDSInlineLinkFragment }  fragment BagsEGDSCheckBoxFragment on EGDSCheckBox { label { __typename ...EGDSTextFragment } name description state errorMessage enabled required value }  fragment FlightsBaggageCheckboxFragment on FlightsBaggageCheckbox { label { __typename ...egdsTextWrapper } subLabel { __typename ...egdsTextWrapper } checkbox { __typename ...BagsEGDSCheckBoxFragment } deselectAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } selectAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment EGDSExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expandedAccessibilityText collapsedAccessibilityText expandAnalytics { linkName referrerId __typename } threshold minimalHeight __typename }  fragment egdsExpandoListItemFragment on EGDSExpandoListItem { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expandedLabel expanded }  fragment egdsExpandoLinkFragment on EGDSExpandoLink { collapseAnalytics { __typename ...clientSideAnalytics } collapsedAccessibilityText collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } collapseAnalytics { __typename ...clientSideAnalytics } expanded expandedAccessibilityText expandedLabel }  fragment EGDSExpandoFragment on EGDSExpando { __typename ... on EGDSExpandoPeek { __typename ...EGDSExpandoPeekFragment } ... on EGDSExpandoListItem { __typename ...egdsExpandoListItemFragment } ... on EGDSExpandoLink { __typename ...egdsExpandoLinkFragment } }  fragment FlightSelectableBaggageAncillaryOptionFragment on FlightSelectableBaggageAncillaryOption { description disabled label labelSuffix optionType selectableAncillaryToken selected value weight }  fragment FlightsBaggageRadioButtonFragment on FlightsBaggageRadioButton { label { __typename ...egdsSpannableText } subLabel { __typename ...egdsSpannableText } radioButton { __typename ...FlightSelectableBaggageAncillaryOptionFragment } weightLabel { __typename ...egdsSpannableText } weightSubLabel { __typename ...egdsSpannableText } egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment FlightsBaggageRadioButtonGroupFragment on FlightsBaggageRadioButtonGroup { baggageRadioButtons { __typename ...FlightsBaggageRadioButtonFragment } errorMessage groupName label options { __typename ...egdsRadioButton } selected }  fragment FlightSelectableBaggageCardFragment on FlightSelectableBaggageCard { enabled icon { __typename ...iconFragment } label { __typename ...egdsTextWrapper } subLabel { __typename ...egdsTextWrapper } ancillaryApplicability { __typename ...FlightBagsGraphicTextFragment } selectableBaggageAncillary { __typename ...FlightsBaggageCheckboxFragment } bagSelectionExpando { __typename ...EGDSExpandoFragment } weightSelectionRadioGroup { __typename ...FlightsBaggageRadioButtonGroupFragment } baggageType theme egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment ClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment SearchCriteriaFragment on FlightsJourneySearchCriteria { flightsSearchContext { hasCreditRedemptionIntent originalBookingId searchCriteriaMismatch tripType previousOriginalBookingId } travelerDetails { ages count travelerType } }  fragment BagsClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } ... on FlightsTriggerDialogOrSheetAction { dialogAction dialogTriggerDialogId: dialogId } ... on FlightsCreditSelectionAction { originalBookingId } ... on FlightsResourceLinkAction { resource { __typename ...httpURI } egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } } ... on FlightsSelectionAction { value } ... on FlightsSearchCriteriaChangeAction { searchCriteria { __typename ...SearchCriteriaFragment } } ... on FlightsBoundNavigation { jcid mipt pageId stepIndicatorJcid } ... on FlightsNavigateToDetails { dialogId nextPage { __typename ...httpURI } packagesUrl { __typename ...httpURI } } ... on MultiItemSelectProducts { flightsOfferNaturalKeys { flightNaturalKey { offerToken productTokens travelers { age type } } } multiItemPriceToken multiItemSessionId } ... on MultiItemSelectPackage { packageOfferId } ... on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId } jcidValue: jcid checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsBagExperienceActionLinkFragment on FlightsExperienceActionLink { accessibility disabled egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } icon { __typename ...iconFragment } clientAction { __typename ...BagsClientActionFragment } iconPosition primary }  fragment FlightsBagEGDSStandardMessagingCardFragment on EGDSStandardMessagingCard { message graphic { __typename ...iconFragment } background }  fragment FlightsBaggagePerTravelerFragment on FlightsBaggagePerTraveler { additionalInfo { __typename ...flightsSpannableText } ancillaryOptions { __typename ...FlightSelectableBaggageCardFragment } travelerIndex travellerIdentifier { __typename ...flightsSpannableText } sizeAndWeightLimitSheetTrigger { __typename ...FlightsBagExperienceActionLinkFragment } bagAvailabilityMessageCard { __typename ...FlightsBagEGDSStandardMessagingCardFragment } isSelectionAvailable }  fragment FlightsBagExperienceActionButtonFragment on FlightsExperienceActionButton { accessibility primary disabled style clientAction { __typename ...BagsClientActionFragment } egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } icon { __typename ...iconFragment } iconPosition width }  fragment FlightsBagSheetFragment on EGDSSheet { sheetTypes { sheetType viewSize } closeAccessibility closeText icon { token } }  fragment FlightsSheetInfoContentFragment on FlightsSheetInfoContent { heading { __typename ...egdsHeading } message { __typename ...egdsParagraph } }  fragment illustration on Illustration { url id description egdsElementId }  fragment FlightsSheetActionContentFragment on FlightsSheetActionContent { heading { __typename ...egdsHeading } message { __typename ...egdsParagraph } primaryButton { __typename ... on FlightsExperienceActionButton { primary accessibility } } graphic { __typename ...illustration } }  fragment FlightsBagSheetTypeFragment on FlightsSheetType { id title { __typename ...EGDSHeadingFragment } initialState sheet { __typename ...FlightsBagSheetFragment } content { __typename ...FlightsSheetInfoContentFragment ...FlightsSheetActionContentFragment } }  fragment IconSearch on Icon { __typename description id size withBackground theme title }  fragment EGDSStandardMessagingCardFragment on EGDSStandardMessagingCard { egdsElementId graphic { __typename ...UIGraphicFragment } heading impressionTracking { __typename ...clientSideAnalytics } links { action { accessibility analytics { linkName referrerId } resource { value } target } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text } message rightIcon { __typename ...IconSearch } }  fragment FlightsMessageCardContentItem on FlightsCategorizedListItem { primary { text accessibility } secondaryContent { text accessibility } graphic { __typename ...icon } tertiaryContent { __typename ...EGDSStylizedTextFragment } }  fragment FlightsMessageCardContentFragment on FlightsMessageCardContent { content { __typename ...FlightsMessageCardContentItem } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } header { __typename ...FlightsMessageCardContentItem } }  fragment FlightsMessageContentSuccessFragment on FlightsMessageContentSuccess { contentId egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } infoCards { __typename ...EGDSStandardMessagingCardFragment } additionalInformation { heading { __typename ...EGDSHeadingFragment } message { __typename ...EGDSParagraphFragment } } messageCardContent { __typename ...FlightsMessageCardContentFragment } }  fragment FlightsResourceLinkAction on FlightsResourceLinkAction { __typename analyticsList { linkName referrerId } }  fragment FlightsClientActionFragment on FlightsClientAction { __typename accessibility ... on FlightsCreditSelectionAction { originalBookingId } ...FlightsResourceLinkAction }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment FlightsStepperActionFragment on FlightsStepperAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } nextStep }  fragment FlightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } resource { value } }  fragment FlightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsIconFragment on Icon { description id size theme title token withBackground }  fragment FlightsExperienceActionButtonFragment on FlightsExperienceActionButton { accessibility analytics { __typename ...ClientSideAnalyticsFragment } clientAction { __typename ...FlightsClientActionFragment ...FlightsSelectionActionFragment ...FlightsStepperActionFragment ...FlightResourceLinkActionFragment ...FlightsTriggerDialogOrSheetAction ...FlightClickActionFragment } disabled icon { __typename ...FlightsIconFragment } iconPosition egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } primary style width }  fragment FlightInfoSiteErrorFragment on FlightsErrorMessagingPresentation { __typename icon { __typename ...iconFragment } title message displayAnalytics { __typename ...ClientSideAnalyticsFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } ... on FlightsCriticalErrorMessaging { primaryAction { __typename ...FlightsExperienceActionButtonFragment } secondaryAction { __typename ...FlightsExperienceActionButtonFragment } } }  fragment FlightsMessageContentFailureFragment on FlightsMessageContentFailure { contentId egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } errors { __typename ...FlightInfoSiteErrorFragment } }  fragment FlightsSheetMessageContentFragment on FlightsSheetMessageContent { content { __typename ...FlightsMessageContentSuccessFragment ...FlightsMessageContentFailureFragment } flightPills { __typename ...FlightsPillFragment } }  fragment FlightsBagSizeAndWeightLimitSheetFragment on FlightsSheetType { content { __typename ...FlightsSheetMessageContentFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } id sheet { __typename ...FlightsBagSheetFragment } title { __typename ...EGDSHeadingFragment } }  fragment FlightsBaggageAvailableJourneySelectionFragment on FlightsBaggageAvailableJourneySelection { applySameAncillarySwitch { __typename ...FlightsStandardSwitchFragment } ancillariesPerTravelerList { __typename ...FlightsBaggagePerTravelerFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } nextFlightButton { __typename ...FlightsBagExperienceActionButtonFragment } sizeAndWeightLimitSheet { __typename ...FlightsBagSheetTypeFragment } bagAvailabilityMessageCard { __typename ...FlightsBagEGDSStandardMessagingCardFragment } shouldApplyBagDisableLogic infoLink { __typename ...FlightsBagExperienceActionLinkFragment } sheetContent { __typename ...FlightsBagSizeAndWeightLimitSheetFragment } }  fragment FlightsJourneyBaggageSelectionContentFragment on FlightsJourneyBaggageSelectionContent { journeyContent { __typename ...FlightsBaggageAvailableJourneySelectionFragment } }  fragment FlightsBaggageDetailsContentFragment on FlightsBaggageDetailsContent { flightsJourneyPills { __typename ...FlightsPillFragment } journeyAncillaryDetails { __typename ...FlightsJourneyBaggageSelectionContentFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment EGDSLocalizedTextFragment on EGDSBasicLocalizedText { accessibilityTemplate egdsElementId models { key source } template text }  fragment FlightsBagSelectionToastMessagesFragment on FlightsBagSelectionToastMessages { bagSelectionErrorMessage { __typename ...EGDSLocalizedTextFragment } bagDeselectionErrorMessage { __typename ...EGDSLocalizedTextFragment } sameSelectionToggleMessage { __typename ...EGDSLocalizedTextFragment } }  fragment FlightsBaggageDetailsInformationSuccessFragment on FlightsBaggageDetailsInformationSuccess { offerIdentifier content { __typename ...FlightsBaggageDetailsContentFragment } bagSelectionToastMessages { __typename ...FlightsBagSelectionToastMessagesFragment } }  fragment FlightsBaggageDetailsInformationErrorFragment on FlightsBaggageDetailsInformationError { errorMessage { __typename ...FlightInfoSiteErrorFragment } }  fragment FlightsBaggageDetailsLoadedFragment on FlightsBaggageDetailsLoaded { baggageInformation { __typename ...FlightsBaggageDetailsInformationSuccessFragment ...FlightsBaggageDetailsInformationErrorFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsBagAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lkp/a$c;", "Lma/y0$a;", "Lkp/a$d;", "flightsAncillary", "<init>", "(Lkp/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkp/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkp/a$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp.a$c, reason: from toString */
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

    /* compiled from: FlightsBagAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lkp/a$d;", "", "Lkp/a$a;", "baggageSelection", "<init>", "(Lkp/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkp/a$a;", "()Lkp/a$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp.a$d, reason: from toString */
    public static final /* data */ class FlightsAncillary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final BaggageSelection baggageSelection;

        public FlightsAncillary(BaggageSelection baggageSelection) {
            this.baggageSelection = baggageSelection;
        }

        /* renamed from: a, reason: from getter */
        public final BaggageSelection getBaggageSelection() {
            return this.baggageSelection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsAncillary) && Intrinsics.m123810e(this.baggageSelection, ((FlightsAncillary) other).baggageSelection);
        }

        public int hashCode() {
            BaggageSelection baggageSelection = this.baggageSelection;
            if (baggageSelection == null) {
                return 0;
            }
            return baggageSelection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillary(baggageSelection=" + this.baggageSelection + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsBagAncillaryDetailsLoadedQuery(@NotNull ContextInput context, @NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends i91> queryState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        this.context = context;
        this.ancillaryCriteria = ancillaryCriteria;
        this.shoppingContext = shoppingContext;
        this.queryState = queryState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsAncillaryCriteriaInput getAncillaryCriteria() {
        return this.ancillaryCriteria;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C44488b.f178592a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<i91> m130543c() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m130544d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m130547a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagAncillaryDetailsLoadedQuery)) {
            return false;
        }
        FlightsBagAncillaryDetailsLoadedQuery flightsBagAncillaryDetailsLoadedQuery = (FlightsBagAncillaryDetailsLoadedQuery) other;
        return Intrinsics.m123810e(this.context, flightsBagAncillaryDetailsLoadedQuery.context) && Intrinsics.m123810e(this.ancillaryCriteria, flightsBagAncillaryDetailsLoadedQuery.ancillaryCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsBagAncillaryDetailsLoadedQuery.shoppingContext) && Intrinsics.m123810e(this.queryState, flightsBagAncillaryDetailsLoadedQuery.queryState);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.ancillaryCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.queryState.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c5c95e20d8d1501f7ef4f22941689995031447e569c8037fce3591d973bb8127";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsBagAncillaryDetailsLoaded";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C58170a.f231354a.m181956a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C44490d.f178598a.m139998a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsBagAncillaryDetailsLoadedQuery(context=" + this.context + ", ancillaryCriteria=" + this.ancillaryCriteria + ", shoppingContext=" + this.shoppingContext + ", queryState=" + this.queryState + ")";
    }
}
