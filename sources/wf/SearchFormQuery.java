package wf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsErrorSummary;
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
import md0.PropertySearchCriteriaInput;
import md0.v33;
import mg.LodgingSearchForm;
import org.jetbrains.annotations.NotNull;
import p289hf.EgdsSearchForm;
import p738xf.C82653a;
import p738xf.C82657e;
import p774yf.C85326a;
import qa.InterfaceC62145g;

/* compiled from: SearchFormQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005)-.,&B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006/"}, m122960d2 = {"Lwf/a;", "Lma/y0;", "Lwf/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/w23;", "propertySearchCriteriaInput", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wf.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SearchFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput;

    /* compiled from: SearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwf/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wf.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m250161a() {
            return "query SearchFormQuery($context: ContextInput!, $propertySearchCriteriaInput: PropertySearchCriteriaInput) { searchForm(context: $context) { lodging(propertySearchCriteria: $propertySearchCriteriaInput) { __typename ...egdsSearchForm ...lodgingSearchForm errorSummary { __typename ...egdsErrorSummary } } } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsInputField on EGDSInputField { label value placeholder errorMessage leftIcon { __typename ...icon } rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiAction on UIAction { analytics { __typename ...clientSideAnalytics } accessibility }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsTravelerSelector on EGDSTravelerSelector { title doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment egdsTravelerInfantSeatSelection on EGDSTravelerInfantSeatSelection { egdsElementId label labelTemplate { __typename ...egdsLocalizedText } }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment egdsRadioGroup on EGDSRadioGroup { errorMessage groupName options { __typename ...egdsRadioButton } selected }  fragment egdsStepInputFields on EGDSStepInput { decreaseText increaseText key label max min step subLabel value }  fragment egdsTravelerStepInput on EGDSTravelerStepInput { increaseTextTemplate { __typename ...egdsLocalizedText } increaseAnalytics { __typename ...clientSideAnalytics } decreaseTextTemplate { __typename ...egdsLocalizedText } decreaseAnalytics { __typename ...clientSideAnalytics } }  fragment egdsStepInput on EGDSStepInput { __typename ...egdsStepInputFields ...egdsTravelerStepInput ...egdsElement }  fragment egdsOption on EGDSOption { label selected value }  fragment egdsSelect on EGDSSelect { disabled icon { __typename ...icon } label options { __typename ...egdsOption } }  fragment egdsTravelerChildAgeSelect on EGDSTravelerChildAgeSelect { disabled errorMessage label options { __typename ...egdsOption } labelTemplate { __typename ...egdsBasicLocalizedText } }  fragment egdsTravelerChildren on EGDSTravelerChildren { ageTemplate { __typename ...egdsSelect ...egdsTravelerChildAgeSelect } }  fragment egdsTraveler on EGDSTraveler { __typename ...egdsTravelerChildren ages { __typename ...egdsSelect } count { __typename ...egdsStepInputFields } }  fragment egdsTravelerSelectorRoom on EGDSTravelerSelectorRoom { adults { __typename ...egdsStepInput } children { __typename ...egdsTraveler } infants { __typename ...egdsTraveler } label { __typename ...egdsLocalizedText } removeRoomButton { __typename ...egdsButton } travelerNote { __typename ...egdsLocalizedText } }  fragment egdsRoomsTravelerSelector on EGDSRoomsTravelerSelector { addAnotherRoomButton { __typename ...egdsButton } doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } egdsElementId infantSeatSelection { __typename ...egdsTravelerInfantSeatSelection ...egdsRadioGroup } maxRoomCount rooms { __typename ...egdsTravelerSelectorRoom } validations { __typename errorMessage ... on EGDSTravelersInputValidation { type } } }  fragment EGDSTravelerStepInputFragment on EGDSTravelerStepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText decreaseTextTemplate { __typename ...egdsLocalizedText } egdsElementId increaseAnalytics { __typename ...clientSideAnalytics } increaseText increaseTextTemplate { __typename ...egdsLocalizedText } key label max min step subLabel value }  fragment EGDSBasicOptionFragment on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelerChildAgeSelectFragment on EGDSTravelerChildAgeSelect { disabled errorMessage label options { __typename ...EGDSBasicOptionFragment } labelTemplate { __typename ...egdsBasicLocalizedText } }  fragment EGDSTravelerChildrenFragment on EGDSTravelerChildren { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerInfantFragment on EGDSTravelerInfant { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSBasicCheckBoxFragment on EGDSBasicCheckBox { description enabled errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelersFragment on EGDSTravelers { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } pets { __typename ...EGDSBasicCheckBoxFragment } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSMinLengthInputValidationFragment on EGDSMinLengthInputValidation { errorMessage minLength }  fragment EGDSMaxLengthInputValidationFragment on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment EGDSErrorSummaryFragment on EGDSErrorSummary { egdsElementId goToErrorLinkText goToFirstErrorLinkText heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } }  fragment EGDSTravelersInputValidationFragment on EGDSTravelersInputValidation { type maxCount errorMessage errorSummary { __typename ...EGDSErrorSummaryFragment } infantsInSeatPerAdult minAgeToHoldInfant }  fragment EGDSRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment EGDSSameValueInputValidationFragment on EGDSSameValueInputValidation { errorMessage }  fragment EGDSRangeInputValidationFragment on EGDSRangeInputValidation { min max errorMessage }  fragment EGDSInputValidationFragment on EGDSInputValidation { __typename ...EGDSMinLengthInputValidationFragment ...EGDSMaxLengthInputValidationFragment ...EGDSTravelersInputValidationFragment ...EGDSRequiredInputValidationFragment ...EGDSSameValueInputValidationFragment ...EGDSRangeInputValidationFragment }  fragment EGDSBasicTravelerSelectorFragment on EGDSBasicTravelerSelector { doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } title subTitles travelers { __typename ...EGDSTravelersFragment } egdsElementId validations { __typename ...EGDSInputValidationFragment } }  fragment egdsOpenTravelerSelectorAction on EGDSOpenTravelerSelectorAction { travelerSelector { __typename ...egdsTravelerSelector ...egdsRoomsTravelerSelector ...EGDSBasicTravelerSelectorFragment } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment openTypeaheadAction on OpenTypeaheadAction { info { __typename ...typeaheadInfo } }  fragment date on Date { day month year }  fragment egdsDatePicker on EGDSDatePicker { buttonText footerText selectedStartDate { __typename ...date } startDatePlaceholderText validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } }  fragment egdsDateRangePicker on EGDSDateRangePicker { endDatePlaceholderText maxNumberOfDaysSelected sameDaySelectionAllowed selectedEndDate { __typename ...date } }  fragment egdsOpenDatePickerAction on EGDSOpenDatePickerAction { datePicker { __typename ...egdsDatePicker ...egdsDateRangePicker } }  fragment booleanValue on BooleanValue { id value }  fragment numberValue on NumberValue { id value }  fragment dateValue on DateValue { id value { __typename ...date } }  fragment rangeValue on RangeValue { id min max }  fragment selectedValue on SelectedValue { id value }  fragment shoppingSearchCriteria on ShoppingSearchCriteria { booleans { __typename ...booleanValue } counts { __typename ...numberValue } dates { __typename ...dateValue } ranges { __typename ...rangeValue } selections { __typename ...selectedValue } }  fragment egdsSearchInputs on EGDSSearchInputs { shoppingSearchCriteria { __typename ...shoppingSearchCriteria } }  fragment egdsSubmitSearchFormAction on EGDSSubmitSearchFormAction { fixedInputs { __typename ...egdsSearchInputs } }  fragment egdsSearchFormAction on EGDSSearchFormAction { __typename ...uiAction ...egdsOpenTravelerSelectorAction ...openTypeaheadAction ...egdsOpenDatePickerAction ...egdsSubmitSearchFormAction }  fragment egdsSearchFormField on EGDSSearchFormField { action { __typename ...egdsSearchFormAction } }  fragment egdsSearchFormElement on EGDSSearchFormElement { __typename ...egdsElement ...egdsInputField ...egdsSearchFormField }  fragment egdsSearchForm on EGDSSearchForm { elements { __typename ...egdsSearchFormElement } }  fragment egdsSearchFormButton on EGDSSearchFormButton { style onClick { __typename ...egdsSearchFormAction } }  fragment lodgingSearchFormInputIds on LodgingSearchFormInputIds { dateRangeInputId destinationInputId shoppingSearchCriteriaIds travelerSelectorId }  fragment lodgingSearchForm on LodgingSearchForm { button { __typename ...egdsButton ...egdsSearchFormButton } lodgingSearchFormInputIds { __typename ...lodgingSearchFormInputIds } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsErrorSummary on EGDSErrorSummary { egdsElementId heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwf/a$b;", "Lma/y0$a;", "Lwf/a$e;", "searchForm", "<init>", "(Lwf/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwf/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwf/a$e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wf.a$b, reason: from toString */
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

    /* compiled from: SearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwf/a$c;", "", "", "__typename", "Lge/t2;", "egdsErrorSummary", "<init>", "(Ljava/lang/String;Lge/t2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/t2;", "()Lge/t2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wf.a$c, reason: from toString */
    public static final /* data */ class ErrorSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsErrorSummary egdsErrorSummary;

        public ErrorSummary(@NotNull String __typename, @NotNull EgdsErrorSummary egdsErrorSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsErrorSummary, "egdsErrorSummary");
            this.__typename = __typename;
            this.egdsErrorSummary = egdsErrorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsErrorSummary getEgdsErrorSummary() {
            return this.egdsErrorSummary;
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
            if (!(other instanceof ErrorSummary)) {
                return false;
            }
            ErrorSummary errorSummary = (ErrorSummary) other;
            return Intrinsics.m123810e(this.__typename, errorSummary.__typename) && Intrinsics.m123810e(this.egdsErrorSummary, errorSummary.egdsErrorSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsErrorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(__typename=" + this.__typename + ", egdsErrorSummary=" + this.egdsErrorSummary + ")";
        }
    }

    /* compiled from: SearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwf/a$d;", "", "", "__typename", "Lwf/a$c;", "errorSummary", "Lhf/f;", "egdsSearchForm", "Lmg/a;", "lodgingSearchForm", "<init>", "(Ljava/lang/String;Lwf/a$c;Lhf/f;Lmg/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lwf/a$c;", "()Lwf/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhf/f;", "()Lhf/f;", "Lmg/a;", "()Lmg/a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wf.a$d, reason: from toString */
    public static final /* data */ class Lodging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ErrorSummary errorSummary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchForm egdsSearchForm;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LodgingSearchForm lodgingSearchForm;

        public Lodging(@NotNull String __typename, ErrorSummary errorSummary, @NotNull EgdsSearchForm egdsSearchForm, LodgingSearchForm c52191a) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchForm, "egdsSearchForm");
            this.__typename = __typename;
            this.errorSummary = errorSummary;
            this.egdsSearchForm = egdsSearchForm;
            this.lodgingSearchForm = c52191a;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchForm getEgdsSearchForm() {
            return this.egdsSearchForm;
        }

        /* renamed from: b, reason: from getter */
        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        /* renamed from: c, reason: from getter */
        public final LodgingSearchForm getLodgingSearchForm() {
            return this.lodgingSearchForm;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lodging)) {
                return false;
            }
            Lodging lodging = (Lodging) other;
            return Intrinsics.m123810e(this.__typename, lodging.__typename) && Intrinsics.m123810e(this.errorSummary, lodging.errorSummary) && Intrinsics.m123810e(this.egdsSearchForm, lodging.egdsSearchForm) && Intrinsics.m123810e(this.lodgingSearchForm, lodging.lodgingSearchForm);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ErrorSummary errorSummary = this.errorSummary;
            int iHashCode2 = (((iHashCode + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31) + this.egdsSearchForm.hashCode()) * 31;
            LodgingSearchForm c52191a = this.lodgingSearchForm;
            return iHashCode2 + (c52191a != null ? c52191a.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Lodging(__typename=" + this.__typename + ", errorSummary=" + this.errorSummary + ", egdsSearchForm=" + this.egdsSearchForm + ", lodgingSearchForm=" + this.lodgingSearchForm + ")";
        }
    }

    /* compiled from: SearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwf/a$e;", "", "Lwf/a$d;", "lodging", "<init>", "(Lwf/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwf/a$d;", "()Lwf/a$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wf.a$e, reason: from toString */
    public static final /* data */ class SearchForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Lodging lodging;

        public SearchForm(@NotNull Lodging lodging) {
            Intrinsics.checkNotNullParameter(lodging, "lodging");
            this.lodging = lodging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Lodging getLodging() {
            return this.lodging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchForm) && Intrinsics.m123810e(this.lodging, ((SearchForm) other).lodging);
        }

        public int hashCode() {
            return this.lodging.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchForm(lodging=" + this.lodging + ")";
        }
    }

    public SearchFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "propertySearchCriteriaInput");
        this.context = context;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82653a.f341263a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m250160b() {
        return this.propertySearchCriteriaInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m250161a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFormQuery)) {
            return false;
        }
        SearchFormQuery searchFormQuery = (SearchFormQuery) other;
        return Intrinsics.m123810e(this.context, searchFormQuery.context) && Intrinsics.m123810e(this.propertySearchCriteriaInput, searchFormQuery.propertySearchCriteriaInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.propertySearchCriteriaInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5a7a08e140c65224d100983863c12cf89a5dfaaaff4aea7fd9c4594ae20929ad";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SearchFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C85326a.f352117a.m268123a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82657e.f341271a.m261122a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SearchFormQuery(context=" + this.context + ", propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ")";
    }
}
