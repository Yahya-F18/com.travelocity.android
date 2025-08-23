package q00;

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
import md0.ActivitiySearchCriteriaInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import r00.C63506b;
import r00.C63508d;
import s00.ActivitySearchFormFragment;
import u00.C74603a;

/* compiled from: ActivitySearchFormQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-.')B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b-\u0010,¨\u0006/"}, m122960d2 = {"Lq00/a;", "Lma/y0;", "Lq00/a$c;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/v;", "activitySearchCriteria", "", "includePlayback", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q00.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ActivitySearchFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f245460e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivitiySearchCriteriaInput> activitySearchCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includePlayback;

    /* compiled from: ActivitySearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq00/a$a;", "", "", "__typename", "Ls00/a;", "activitySearchFormFragment", "<init>", "(Ljava/lang/String;Ls00/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/a;", "()Ls00/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.a$a, reason: from toString */
    public static final /* data */ class Activity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivitySearchFormFragment activitySearchFormFragment;

        public Activity(@NotNull String __typename, ActivitySearchFormFragment activitySearchFormFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activitySearchFormFragment = activitySearchFormFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ActivitySearchFormFragment getActivitySearchFormFragment() {
            return this.activitySearchFormFragment;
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
            if (!(other instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) other;
            return Intrinsics.m123810e(this.__typename, activity.__typename) && Intrinsics.m123810e(this.activitySearchFormFragment, activity.activitySearchFormFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivitySearchFormFragment activitySearchFormFragment = this.activitySearchFormFragment;
            return iHashCode + (activitySearchFormFragment == null ? 0 : activitySearchFormFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Activity(__typename=" + this.__typename + ", activitySearchFormFragment=" + this.activitySearchFormFragment + ")";
        }
    }

    /* compiled from: ActivitySearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lq00/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m192537a() {
            return "query ActivitySearchFormQuery($context: ContextInput!, $activitySearchCriteria: ActivitiySearchCriteriaInput, $includePlayback: Boolean = false ) { searchForm(context: $context) { activity(activitySearchCriteria: $activitySearchCriteria) { __typename ...ActivitySearchFormFragment } } }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment EGDSErrorSummaryFragment on EGDSErrorSummary { egdsElementId goToErrorLinkText goToFirstErrorLinkText heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment TypeaheadInfoFragment on TypeaheadInfo { client isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType regionId typeaheadFeatures emptyResultsPlaceholder }  fragment OpenTypeaheadActionFragment on OpenTypeaheadAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } info { __typename ...TypeaheadInfoFragment } }  fragment icon on Icon { id description size token theme title spotLight }  fragment EGDSMinLengthInputValidationFragment on EGDSMinLengthInputValidation { errorMessage minLength }  fragment EGDSMaxLengthInputValidationFragment on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment EGDSTravelersInputValidationFragment on EGDSTravelersInputValidation { type maxCount errorMessage errorSummary { __typename ...EGDSErrorSummaryFragment } infantsInSeatPerAdult minAgeToHoldInfant }  fragment EGDSRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment EGDSSameValueInputValidationFragment on EGDSSameValueInputValidation { errorMessage }  fragment EGDSRangeInputValidationFragment on EGDSRangeInputValidation { min max errorMessage }  fragment EGDSInputValidationFragment on EGDSInputValidation { __typename ...EGDSMinLengthInputValidationFragment ...EGDSMaxLengthInputValidationFragment ...EGDSTravelersInputValidationFragment ...EGDSRequiredInputValidationFragment ...EGDSSameValueInputValidationFragment ...EGDSRangeInputValidationFragment }  fragment egdsSearchFormSelectedLocation on EGDSSearchFormSelectedLocation { text value }  fragment coordinates on Coordinates { latitude longitude }  fragment egdsSearchFormLocationField on EGDSSearchFormLocationField { action { __typename ...OpenTypeaheadActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } changeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } closeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } regionId value multiLocations { __typename ...egdsSearchFormSelectedLocation } debounceRate airportCode coordinates { __typename ...coordinates } pinnedPropertyId }  fragment egdsDatePickerContent on EGDSDatePickerContent { accessibility dateKey text theme }  fragment date on Date { day month year }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } deselectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } selected selectedText value }  fragment EGDSDatePickerFlexibilityCalendarContentFragment on EGDSDatePickerFlexibilityCalendarContent { title { __typename ...egdsPlainTextFragment } formElementId flexibleDateOptions { __typename ...egdsBasicPillFragment } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsBasicTab on EGDSBasicTab { tabId label accessibility clickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTabs on EGDSBasicTabs { selectedTabId tabs { __typename ...egdsBasicTab } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment EGDSDatePickerFlexibleNightsFragment on EGDSDatePickerFlexibleNights { heading includeWeekend { __typename ...egdsBasicCheckBox } options { __typename ...egdsBasicPillFragment } }  fragment egdsToggleButton on EGDSToggleButton { primary subText name icon { __typename ...icon } selected selectedAnalytics { __typename ...clientSideAnalytics } unselectedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsToggleButtonGroup on EGDSToggleButtonGroup { options { __typename ...egdsToggleButton } }  fragment EGDSDatePickerFlexibleMonthsFragment on EGDSDatePickerFlexibleMonths { heading subHeading toggleOptions: options { __typename ...egdsToggleButtonGroup } }  fragment EGDSDatePickerFlexibilityDatesContentFragment on EGDSDatePickerFlexibilityDatesContent { nightsSelection { __typename ...EGDSDatePickerFlexibleNightsFragment } monthsSelection { __typename ...EGDSDatePickerFlexibleMonthsFragment } }  fragment EGDSDatePickerFlexibilityContentFragment on EGDSDatePickerFlexibilityContent { calendarContent { __typename ...EGDSDatePickerFlexibilityCalendarContentFragment } contentSelector { __typename ...egdsBasicTabs } flexibleDatesContent { __typename ...EGDSDatePickerFlexibilityDatesContentFragment } flexibilityLabel { __typename ...egdsCardinalLocalizedText } }  fragment EGDSDateRangePickerFragment on EGDSDateRangePicker { buttonText clearButtonText dateFormat dateRangeFormat { template models { source } } datePickerContent { __typename ...egdsDatePickerContent } endDatePlaceholderText firstDayOfWeek footerText maxNumberOfDaysSelected sameDaySelectionAllowed selectedEndDate { __typename ...date } selectedStartDate { __typename ...date } showClearDatesButton startDatePlaceholderText validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } endDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } nextButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } previousButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } flexibleDateContent { __typename ...EGDSDatePickerFlexibilityContentFragment } }  fragment EGDSSingleDatePickerFragment on EGDSSingleDatePicker { buttonText clearButtonText clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } dateFormat datePickerContent { __typename ...egdsDatePickerContent } firstDayOfWeek footerText selectedStartDate { __typename ...date } showClearDatesButton startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDatePlaceholderText submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } __typename }  fragment EGDSOpenDatePickerActionFragment on EGDSOpenDatePickerAction { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } datePicker { __typename ...EGDSDateRangePickerFragment ...EGDSSingleDatePickerFragment } }  fragment egdsSearchFormDatePickerField on EGDSSearchFormDatePickerField { action { __typename ...EGDSOpenDatePickerActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } value }  fragment EGDSSubmitSearchFormActionFragment on EGDSSubmitSearchFormAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } }  fragment EGDSSearchFormButtonFragment on EGDSSearchFormButton { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } disabled icon { __typename ...icon } onClick { __typename ...EGDSSubmitSearchFormActionFragment } primary style }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment egdsTextGraphicFragment on EGDSText { __typename ... on EGDSGraphicText { text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { text accessibility } ... on EGDSBasicLocalizedText { text template accessibilityTemplate models { key source } egdsElementId } ... on EGDSCardinalLocalizedText { text accessibilityText egdsElementId models { key source } templates { category template } } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment EGDSSearchPlaybackFragment on EGDSSearchPlayback { primary { __typename text ... on EGDSSpannableText { __typename ...EGDSSpannableTextFragment } } primaryTemplate { __typename ...egdsLocalizedText } secondaries { __typename ...egdsTextGraphicFragment } showAction { __typename ... on EGDSShowSearchFormAction { accessibility analytics { linkName referrerId } icon { token id } } } hideButton { __typename ...egdsButton } }  fragment SearchLocationAnalyticsFragment on SearchLocationAnalytics { close itemSelected open recommendationSelected recommendationsPresented }  fragment UIPrimaryFloatingActionButtonFragment on UIPrimaryFloatingActionButton { accessibility action { analytics { __typename ...clientSideAnalytics } } badge disabled egdsElementId icon { __typename ...icon } primary }  fragment SearchLocationContentFragment on SearchLocationContent { categories { address airport alternate attraction city history hotel metroStation nearby popular trainStation trending trendingSearch } clearInput { __typename ...UIPrimaryFloatingActionButtonFragment } close { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } egdsElementId primary } currentLocation { disabledAccessibility disabledText locationText } }  fragment SearchLocationFragment on SearchLocation { analytics { __typename ...SearchLocationAnalyticsFragment } content { __typename ...SearchLocationContentFragment } }  fragment ActivitySearchFormFragment on ActivitySearchForm { errorSummary { __typename ...EGDSErrorSummaryFragment } elements { __typename ...egdsSearchFormLocationField ...egdsSearchFormDatePickerField } search { __typename ...EGDSSearchFormButtonFragment } playback @include(if: $includePlayback) { __typename ...EGDSSearchPlaybackFragment } searchLocation { __typename ...SearchLocationFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ActivitySearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lq00/a$c;", "Lma/y0$a;", "Lq00/a$d;", "searchForm", "<init>", "(Lq00/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq00/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lq00/a$d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchForm searchForm;

        public Data(@NotNull SearchForm searchForm) {
            Intrinsics.checkNotNullParameter(searchForm, "searchForm");
            this.searchForm = searchForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchForm getSearchForm() {
            return this.searchForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.searchForm, ((Data) other).searchForm);
        }

        public int hashCode() {
            return this.searchForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(searchForm=" + this.searchForm + ")";
        }
    }

    /* compiled from: ActivitySearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lq00/a$d;", "", "Lq00/a$a;", "activity", "<init>", "(Lq00/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq00/a$a;", "()Lq00/a$a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q00.a$d, reason: from toString */
    public static final /* data */ class SearchForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Activity activity;

        public SearchForm(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activity = activity;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Activity getActivity() {
            return this.activity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchForm) && Intrinsics.m123810e(this.activity, ((SearchForm) other).activity);
        }

        public int hashCode() {
            return this.activity.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchForm(activity=" + this.activity + ")";
        }
    }

    public ActivitySearchFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<ActivitiySearchCriteriaInput> activitySearchCriteria, @NotNull AbstractC46506w0<Boolean> includePlayback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activitySearchCriteria, "activitySearchCriteria");
        Intrinsics.checkNotNullParameter(includePlayback, "includePlayback");
        this.context = context;
        this.activitySearchCriteria = activitySearchCriteria;
        this.includePlayback = includePlayback;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ActivitiySearchCriteriaInput> m192532a() {
        return this.activitySearchCriteria;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C63506b.f253344a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m192534c() {
        return this.includePlayback;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m192537a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivitySearchFormQuery)) {
            return false;
        }
        ActivitySearchFormQuery activitySearchFormQuery = (ActivitySearchFormQuery) other;
        return Intrinsics.m123810e(this.context, activitySearchFormQuery.context) && Intrinsics.m123810e(this.activitySearchCriteria, activitySearchFormQuery.activitySearchCriteria) && Intrinsics.m123810e(this.includePlayback, activitySearchFormQuery.includePlayback);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.activitySearchCriteria.hashCode()) * 31) + this.includePlayback.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ee71a144dcbe641894229f60fd92f71a6542afb76577cc5fc562423e6f108b27";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ActivitySearchFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74603a.f301653a.m234694a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C63508d.f253350a.m197743a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ActivitySearchFormQuery(context=" + this.context + ", activitySearchCriteria=" + this.activitySearchCriteria + ", includePlayback=" + this.includePlayback + ")";
    }
}
