package p254fz;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.ContextInput;
import md0.DestinationInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p272gz.C31099f;
import p272gz.C31108o;
import p418lz.C45686b;
import p813zj.PreApplySortAndFilterFooter;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilterSection;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchResultCountQuery.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\n1:;9/5<37$B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#Jl\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b&\u0010\u0013J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b/\u00102\u001a\u0004\b5\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00106\u001a\u0004\b7\u00108R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b9\u00104R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104¨\u0006="}, m122960d2 = {"Lfz/b;", "Lma/y0;", "Lfz/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/w23;", "criteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/af0;", "destination", "", "facetCountEnabled", "includeSortAndFilterSignals", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lmd0/af0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lma/w0;Lma/w0;Lmd0/af0;Lma/w0;Lma/w0;)Lfz/b;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lma/w0;", "d", "()Lma/w0;", "h", "Lmd0/af0;", "e", "()Lmd0/af0;", PhoneLaunchActivity.TAG, "g", "j", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySearchResultCountQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> criteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DestinationInput destination;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> facetCountEnabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeSortAndFilterSignals;

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lfz/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m85002a() {
            return "query propertySearchResultCount($context: ContextInput!, $criteria: PropertySearchCriteriaInput, $shoppingContext: ShoppingContextInput, $destination: DestinationInput!, $facetCountEnabled: Boolean = false , $includeSortAndFilterSignals: Boolean = false ) { propertySearch(context: $context, criteria: $criteria, shoppingContext: $shoppingContext, destination: $destination) { universalSortAndFilter { __typename ...shoppingSortAndFilterFooter ... on ShoppingSortAndFilters @include(if: $facetCountEnabled) { __typename filterSections { __typename ...shoppingSortAndFilterSection } sortSections { __typename ...shoppingSortAndFilterSection } ...quickAccessFiltersOnShoppingSortAndFilters } } summary { messagingSheet { __typename ... on ShoppingFiltersMessagingSheet { __typename ...preApplySortAndFilterFooter } } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uisPrimeMessages on ClientSideAnalytics { uisPrimeMessages { messageContent schemaName } }  fragment shoppingSortAndFilterAction on ShoppingSortAndFilterAction { actionType accessibility analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiFloatingActionButton on UIFloatingActionButton { primary action { __typename ...shoppingSortAndFilterAction } accessibility badge disabled icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } }  fragment sortAndFilterModalFooter on ShoppingSortAndFilters { footerLabel containers { __typename ... on ShoppingSortAndFilterDialogContainer { applyAction { __typename ...uiFloatingActionButton } view } } fallbackApplyAction: applyAction { __typename ...uiFloatingActionButton } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment quickAccessButtons on EGDSButton { __typename ...uiPrimaryButton disabled }  fragment quickAccessFooter on ShoppingSortAndFilters { quickAccessFilters { __typename ... on ShoppingSortAndFilterQuickFilter { filterPill { id } applyAction { __typename ...quickAccessButtons } resultCountLabel } } }  fragment shoppingSortAndFilterFooter on ShoppingSortAndFilters { __typename ...sortAndFilterModalFooter ...quickAccessFooter }  fragment shoppingSortAndFilterCommonFields on ShoppingSortAndFilterField { primary secondary }  fragment shoppingSortAndFilterOptionFields on ShoppingSortAndFilterOption { id primary secondary icon { __typename ...icon } analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment sortAndFilterSignalReceiver on SortAndFilterSignalReceiver { signalId }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment egdsPillCommonFields on EGDSPill { accessibility icon { __typename ...icon } primary selected id disabled }  fragment egdsBasicPill on EGDSBasicPill { __typename ...egdsPillCommonFields value selectAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicRemovablePill on EGDSBasicRemovablePill { __typename ...egdsPillCommonFields removeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTriggerPill on EGDSBasicTriggerPill { __typename ...egdsPillCommonFields selectAnalytics { __typename ...clientSideAnalytics } }  fragment egdsPill on EGDSPill { __typename ...egdsBasicPill ...egdsBasicRemovablePill ...egdsBasicTriggerPill }  fragment sortAndFilterSignalEmitter on SortAndFilterSignalEmitter { signalId condition payload { __typename ... on SortAndFilterSelectedFilterPillPayload { filterName { __typename ... on EGDSPlainText { __typename ...egdsPlainText } ... on EGDSLocalizedText { __typename ...egdsBasicLocalizedText } } deselectionSignalId filter { __typename ...egdsPill id } } ... on SortAndFilterBasicFilterPayload { type filterId } } }  fragment shoppingSelectableFilterOption on ShoppingSelectableFilterOption { __typename ...shoppingSortAndFilterOptionFields value description accessibility selected disabled default selectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } deselectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingDropdownField on ShoppingDropdownField { __typename ...shoppingSortAndFilterCommonFields dropdownFilterOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingSelectionExpando on ShoppingSelectionExpando { threshold collapseLabel expandLabel collapseAccessibilityLabel expandAccessibilityLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment shoppingSelectionField on ShoppingSelectionField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMultiSelectionField on ShoppingMultiSelectionField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } multiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment rangeValue on RangeValue { id min max }  fragment shoppingRangeCharacteristics on ShoppingRangeCharacteristics { min max step labels { label value } }  fragment shoppingRangeFilterOption on ShoppingRangeFilterOption { __typename ...shoppingSortAndFilterOptionFields analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selected { __typename ...rangeValue } characteristics { __typename ...shoppingRangeCharacteristics } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } maxAccessibility minAccessibility sliderType }  fragment shoppingRangeField on ShoppingRangeField { __typename ...shoppingSortAndFilterCommonFields range { __typename ...shoppingRangeFilterOption } }  fragment shoppingMultiSelectionTileField on ShoppingMultiSelectionTileField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } tileMultiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMultiSelectionStackedTileField on ShoppingMultiSelectionStackedTileField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } tileMultiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment autoSuggestKeyValuePair on AutoSuggestKeyValuePair { key value }  fragment httpURI on HttpURI { value relativePath }  fragment autoSuggestInfo on AutoSuggestInfo { autoSuggestKeyValuePair { __typename ...autoSuggestKeyValuePair } header payload uri { __typename ...httpURI } }  fragment shoppingTextInputField on ShoppingTextInputField { __typename ...shoppingSortAndFilterCommonFields action { __typename ...shoppingSortAndFilterAction } id label placeholder primary secondary selected typeaheadInfo { __typename ...typeaheadInfo } icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } multiSelections { text value } autoSuggest { __typename ...autoSuggestInfo } textInputReceivers: receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } textInputEmitters: emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingStepInputField on ShoppingStepInputField { __typename ...shoppingSortAndFilterCommonFields accessibility stepInputId: id stepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText increaseAnalytics { __typename ...clientSideAnalytics } increaseText label max min subLabel value } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment date on Date { day month year }  fragment shoppingSelectedFilter on ShoppingSelectedFilter { filter { __typename ...egdsPill } nextSearchCriteria { booleans { id value } counts { id value } dates { id value { __typename ...date } } ranges { __typename ...rangeValue } selections { id value } } emitters { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingSelectedFiltersField on ShoppingSelectedFiltersField { __typename ...shoppingSortAndFilterCommonFields selectedFiltersOrdering receivers { __typename ...sortAndFilterSignalReceiver } shoppingSelectedFilters { __typename ...shoppingSelectedFilter } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment shoppingRangeTextCharacteristics on ShoppingRangeCharacteristics { labels { label value } max maxLabel min minLabel step }  fragment shoppingRangeTextFilterOption on ShoppingRangeFilterOption { id analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selected { __typename ...rangeValue } characteristics { __typename ...shoppingRangeTextCharacteristics } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } maxAccessibility minAccessibility }  fragment shoppingRangeTextInputField on ShoppingRangeTextInputField { __typename ...shoppingSortAndFilterCommonFields numberFormat minValueInput { label validations { __typename ...egdsInputValidation } value readOnly } maxValueInput { label validations { __typename ...egdsInputValidation } value readOnly } minValueAnalytics { __typename ...clientSideAnalytics } maxValueAnalytics { __typename ...clientSideAnalytics } shoppingTextInputRange: range { __typename ...shoppingRangeTextFilterOption } minValueAccessibility { __typename ...egdsBasicLocalizedText } maxValueAccessibility { __typename ...egdsBasicLocalizedText } lowerBoundAccessibility upperBoundAccessibility }  fragment shoppingSortAndFilterField on ShoppingSortAndFilterField { __typename ...shoppingDropdownField ...shoppingSelectionField ...shoppingMultiSelectionField ...shoppingRangeField ...shoppingMultiSelectionTileField ...shoppingMultiSelectionStackedTileField ...shoppingTextInputField ...shoppingStepInputField ...shoppingSelectedFiltersField ...shoppingRangeTextInputField }  fragment shoppingMutexFieldOption on ShoppingMutexFieldOption { mutexOption: option { __typename ...shoppingSortAndFilterField } mutexValue: value { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMutexField on ShoppingMutexField { __typename ...shoppingSortAndFilterCommonFields mutexId: id options { __typename ...shoppingMutexFieldOption } }  fragment shoppingSortAndFilterSection on ShoppingSortAndFilterSection { title fields { __typename ...shoppingSortAndFilterField ...shoppingMutexField } }  fragment shoppingQuickAccessFilterFields on ShoppingQuickAccessFilter { filterPill { __typename ...egdsPill } }  fragment uiToolbar on UIToolbar { primary actions { primary { primary accessibility action { __typename ...shoppingSortAndFilterAction } analytics { __typename ...clientSideAnalytics } } secondaries { primary disabled action { __typename ...shoppingSortAndFilterAction } } } }  fragment shoppingSortAndFilterQuickFilter on ShoppingSortAndFilterQuickFilter { __typename ...shoppingQuickAccessFilterFields fields { __typename ...shoppingSortAndFilterField ...shoppingMutexField } toolbar { __typename ...uiToolbar } }  fragment shoppingSortAndFilterToggleFilter on ShoppingSortAndFilterToggleFilter { filterPill { __typename ...egdsBasicPill ...egdsBasicRemovablePill } option { __typename ... on ShoppingSelectableFilterOption { id value analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } deselectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } ... on ShoppingRangeFilterOption { id selected { __typename ...rangeValue } } } }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment shoppingSortAndFilterButtonTrigger on ShoppingSortAndFilterButtonTrigger { container { __typename ... on ShoppingSortAndFilterDialogContainer { revealAction { __typename ...uiFloatingActionButton analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } view } ... on ShoppingSortAndFilterCenteredSheetAIContainer { toolbar { __typename ...uiToolbar } applyAction { __typename ...uiFloatingActionButton } revealAction { __typename ...uiSecondaryButton } view suggestions { accessibilityLabel egdsElementId icon { __typename ...icon } style text impressionAnalytics { event referrerId linkName } } textInput { errorMessage label leftIcon { __typename ...icon } value } suggestionTitle { __typename ... on EGDSPlainText { text accessibility } } } } }  fragment quickAccessFiltersOnShoppingSortAndFilters on ShoppingSortAndFilters { __typename quickAccessFilters { __typename ...shoppingSortAndFilterQuickFilter ...shoppingSortAndFilterToggleFilter ...shoppingSortAndFilterButtonTrigger } containers { __typename ... on ShoppingSortAndFilterDialogContainer { revealAction { __typename ...uiFloatingActionButton analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } view } } ...shoppingSortAndFilterFooter }  fragment preApplySortAndFilterFooter on ShoppingFiltersMessagingSheet { applyAction { __typename ...quickAccessButtons } clearAll { __typename ...uiSecondaryButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfz/b$b;", "Lma/y0$a;", "Lfz/b$g;", PropertySearchQuery.OPERATION_NAME, "<init>", "(Lfz/b$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfz/b$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfz/b$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearch propertySearch;

        public Data(@NotNull PropertySearch propertySearch) {
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            this.propertySearch = propertySearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearch getPropertySearch() {
            return this.propertySearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertySearch, ((Data) other).propertySearch);
        }

        public int hashCode() {
            return this.propertySearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertySearch=" + this.propertySearch + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfz/b$c;", "", "", "__typename", "Lzj/pa;", "shoppingSortAndFilterSection", "<init>", "(Ljava/lang/String;Lzj/pa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/pa;", "()Lzj/pa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$c, reason: from toString */
    public static final /* data */ class FilterSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterSection shoppingSortAndFilterSection;

        public FilterSection(@NotNull String __typename, @NotNull ShoppingSortAndFilterSection shoppingSortAndFilterSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterSection, "shoppingSortAndFilterSection");
            this.__typename = __typename;
            this.shoppingSortAndFilterSection = shoppingSortAndFilterSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterSection getShoppingSortAndFilterSection() {
            return this.shoppingSortAndFilterSection;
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
            if (!(other instanceof FilterSection)) {
                return false;
            }
            FilterSection filterSection = (FilterSection) other;
            return Intrinsics.m123810e(this.__typename, filterSection.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterSection, filterSection.shoppingSortAndFilterSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilterSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FilterSection(__typename=" + this.__typename + ", shoppingSortAndFilterSection=" + this.shoppingSortAndFilterSection + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfz/b$d;", "", "", "__typename", "Lfz/b$e;", "onShoppingFiltersMessagingSheet", "<init>", "(Ljava/lang/String;Lfz/b$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfz/b$e;", "()Lfz/b$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$d, reason: from toString */
    public static final /* data */ class MessagingSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingFiltersMessagingSheet onShoppingFiltersMessagingSheet;

        public MessagingSheet(@NotNull String __typename, OnShoppingFiltersMessagingSheet onShoppingFiltersMessagingSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingFiltersMessagingSheet = onShoppingFiltersMessagingSheet;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingFiltersMessagingSheet getOnShoppingFiltersMessagingSheet() {
            return this.onShoppingFiltersMessagingSheet;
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
            if (!(other instanceof MessagingSheet)) {
                return false;
            }
            MessagingSheet messagingSheet = (MessagingSheet) other;
            return Intrinsics.m123810e(this.__typename, messagingSheet.__typename) && Intrinsics.m123810e(this.onShoppingFiltersMessagingSheet, messagingSheet.onShoppingFiltersMessagingSheet);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingFiltersMessagingSheet onShoppingFiltersMessagingSheet = this.onShoppingFiltersMessagingSheet;
            return iHashCode + (onShoppingFiltersMessagingSheet == null ? 0 : onShoppingFiltersMessagingSheet.hashCode());
        }

        @NotNull
        public String toString() {
            return "MessagingSheet(__typename=" + this.__typename + ", onShoppingFiltersMessagingSheet=" + this.onShoppingFiltersMessagingSheet + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfz/b$e;", "", "", "__typename", "Lzj/p3;", "preApplySortAndFilterFooter", "<init>", "(Ljava/lang/String;Lzj/p3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/p3;", "()Lzj/p3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$e, reason: from toString */
    public static final /* data */ class OnShoppingFiltersMessagingSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PreApplySortAndFilterFooter preApplySortAndFilterFooter;

        public OnShoppingFiltersMessagingSheet(@NotNull String __typename, @NotNull PreApplySortAndFilterFooter preApplySortAndFilterFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(preApplySortAndFilterFooter, "preApplySortAndFilterFooter");
            this.__typename = __typename;
            this.preApplySortAndFilterFooter = preApplySortAndFilterFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PreApplySortAndFilterFooter getPreApplySortAndFilterFooter() {
            return this.preApplySortAndFilterFooter;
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
            if (!(other instanceof OnShoppingFiltersMessagingSheet)) {
                return false;
            }
            OnShoppingFiltersMessagingSheet onShoppingFiltersMessagingSheet = (OnShoppingFiltersMessagingSheet) other;
            return Intrinsics.m123810e(this.__typename, onShoppingFiltersMessagingSheet.__typename) && Intrinsics.m123810e(this.preApplySortAndFilterFooter, onShoppingFiltersMessagingSheet.preApplySortAndFilterFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.preApplySortAndFilterFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingFiltersMessagingSheet(__typename=" + this.__typename + ", preApplySortAndFilterFooter=" + this.preApplySortAndFilterFooter + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lfz/b$f;", "", "", "__typename", "", "Lfz/b$c;", "filterSections", "Lfz/b$h;", "sortSections", "Lzj/v3;", "quickAccessFiltersOnShoppingSortAndFilters", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lzj/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzj/v3;", "()Lzj/v3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$f, reason: from toString */
    public static final /* data */ class OnShoppingSortAndFilters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<FilterSection> filterSections;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<SortSection> sortSections;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters;

        public OnShoppingSortAndFilters(@NotNull String __typename, List<FilterSection> list, List<SortSection> list2, @NotNull QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(quickAccessFiltersOnShoppingSortAndFilters, "quickAccessFiltersOnShoppingSortAndFilters");
            this.__typename = __typename;
            this.filterSections = list;
            this.sortSections = list2;
            this.quickAccessFiltersOnShoppingSortAndFilters = quickAccessFiltersOnShoppingSortAndFilters;
        }

        /* renamed from: a */
        public final List<FilterSection> m85010a() {
            return this.filterSections;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final QuickAccessFiltersOnShoppingSortAndFilters getQuickAccessFiltersOnShoppingSortAndFilters() {
            return this.quickAccessFiltersOnShoppingSortAndFilters;
        }

        /* renamed from: c */
        public final List<SortSection> m85012c() {
            return this.sortSections;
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
            if (!(other instanceof OnShoppingSortAndFilters)) {
                return false;
            }
            OnShoppingSortAndFilters onShoppingSortAndFilters = (OnShoppingSortAndFilters) other;
            return Intrinsics.m123810e(this.__typename, onShoppingSortAndFilters.__typename) && Intrinsics.m123810e(this.filterSections, onShoppingSortAndFilters.filterSections) && Intrinsics.m123810e(this.sortSections, onShoppingSortAndFilters.sortSections) && Intrinsics.m123810e(this.quickAccessFiltersOnShoppingSortAndFilters, onShoppingSortAndFilters.quickAccessFiltersOnShoppingSortAndFilters);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            List<FilterSection> list = this.filterSections;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<SortSection> list2 = this.sortSections;
            return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.quickAccessFiltersOnShoppingSortAndFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingSortAndFilters(__typename=" + this.__typename + ", filterSections=" + this.filterSections + ", sortSections=" + this.sortSections + ", quickAccessFiltersOnShoppingSortAndFilters=" + this.quickAccessFiltersOnShoppingSortAndFilters + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfz/b$g;", "", "Lfz/b$j;", "universalSortAndFilter", "Lfz/b$i;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lfz/b$j;Lfz/b$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfz/b$j;", "b", "()Lfz/b$j;", "Lfz/b$i;", "()Lfz/b$i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$g, reason: from toString */
    public static final /* data */ class PropertySearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalSortAndFilter universalSortAndFilter;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        public PropertySearch(@NotNull UniversalSortAndFilter universalSortAndFilter, @NotNull Summary summary) {
            Intrinsics.checkNotNullParameter(universalSortAndFilter, "universalSortAndFilter");
            Intrinsics.checkNotNullParameter(summary, "summary");
            this.universalSortAndFilter = universalSortAndFilter;
            this.summary = summary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UniversalSortAndFilter getUniversalSortAndFilter() {
            return this.universalSortAndFilter;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertySearch)) {
                return false;
            }
            PropertySearch propertySearch = (PropertySearch) other;
            return Intrinsics.m123810e(this.universalSortAndFilter, propertySearch.universalSortAndFilter) && Intrinsics.m123810e(this.summary, propertySearch.summary);
        }

        public int hashCode() {
            return (this.universalSortAndFilter.hashCode() * 31) + this.summary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertySearch(universalSortAndFilter=" + this.universalSortAndFilter + ", summary=" + this.summary + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfz/b$h;", "", "", "__typename", "Lzj/pa;", "shoppingSortAndFilterSection", "<init>", "(Ljava/lang/String;Lzj/pa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/pa;", "()Lzj/pa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$h, reason: from toString */
    public static final /* data */ class SortSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterSection shoppingSortAndFilterSection;

        public SortSection(@NotNull String __typename, @NotNull ShoppingSortAndFilterSection shoppingSortAndFilterSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterSection, "shoppingSortAndFilterSection");
            this.__typename = __typename;
            this.shoppingSortAndFilterSection = shoppingSortAndFilterSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterSection getShoppingSortAndFilterSection() {
            return this.shoppingSortAndFilterSection;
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
            if (!(other instanceof SortSection)) {
                return false;
            }
            SortSection sortSection = (SortSection) other;
            return Intrinsics.m123810e(this.__typename, sortSection.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterSection, sortSection.shoppingSortAndFilterSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilterSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "SortSection(__typename=" + this.__typename + ", shoppingSortAndFilterSection=" + this.shoppingSortAndFilterSection + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lfz/b$i;", "", "Lfz/b$d;", "messagingSheet", "<init>", "(Lfz/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfz/b$d;", "()Lfz/b$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$i, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final MessagingSheet messagingSheet;

        public Summary(MessagingSheet messagingSheet) {
            this.messagingSheet = messagingSheet;
        }

        /* renamed from: a, reason: from getter */
        public final MessagingSheet getMessagingSheet() {
            return this.messagingSheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.m123810e(this.messagingSheet, ((Summary) other).messagingSheet);
        }

        public int hashCode() {
            MessagingSheet messagingSheet = this.messagingSheet;
            if (messagingSheet == null) {
                return 0;
            }
            return messagingSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(messagingSheet=" + this.messagingSheet + ")";
        }
    }

    /* compiled from: PropertySearchResultCountQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lfz/b$j;", "", "", "__typename", "Lfz/b$f;", "onShoppingSortAndFilters", "Lzj/fa;", "shoppingSortAndFilterFooter", "<init>", "(Ljava/lang/String;Lfz/b$f;Lzj/fa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfz/b$f;", "()Lfz/b$f;", "Lzj/fa;", "()Lzj/fa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz.b$j, reason: from toString */
    public static final /* data */ class UniversalSortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingSortAndFilters onShoppingSortAndFilters;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterFooter shoppingSortAndFilterFooter;

        public UniversalSortAndFilter(@NotNull String __typename, OnShoppingSortAndFilters onShoppingSortAndFilters, @NotNull ShoppingSortAndFilterFooter shoppingSortAndFilterFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterFooter, "shoppingSortAndFilterFooter");
            this.__typename = __typename;
            this.onShoppingSortAndFilters = onShoppingSortAndFilters;
            this.shoppingSortAndFilterFooter = shoppingSortAndFilterFooter;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingSortAndFilters getOnShoppingSortAndFilters() {
            return this.onShoppingSortAndFilters;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ShoppingSortAndFilterFooter getShoppingSortAndFilterFooter() {
            return this.shoppingSortAndFilterFooter;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UniversalSortAndFilter)) {
                return false;
            }
            UniversalSortAndFilter universalSortAndFilter = (UniversalSortAndFilter) other;
            return Intrinsics.m123810e(this.__typename, universalSortAndFilter.__typename) && Intrinsics.m123810e(this.onShoppingSortAndFilters, universalSortAndFilter.onShoppingSortAndFilters) && Intrinsics.m123810e(this.shoppingSortAndFilterFooter, universalSortAndFilter.shoppingSortAndFilterFooter);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingSortAndFilters onShoppingSortAndFilters = this.onShoppingSortAndFilters;
            return ((iHashCode + (onShoppingSortAndFilters == null ? 0 : onShoppingSortAndFilters.hashCode())) * 31) + this.shoppingSortAndFilterFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalSortAndFilter(__typename=" + this.__typename + ", onShoppingSortAndFilters=" + this.onShoppingSortAndFilters + ", shoppingSortAndFilterFooter=" + this.shoppingSortAndFilterFooter + ")";
        }
    }

    public PropertySearchResultCountQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> criteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<Boolean> facetCountEnabled, @NotNull AbstractC46506w0<Boolean> includeSortAndFilterSignals) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(facetCountEnabled, "facetCountEnabled");
        Intrinsics.checkNotNullParameter(includeSortAndFilterSignals, "includeSortAndFilterSignals");
        this.context = context;
        this.criteria = criteria;
        this.shoppingContext = shoppingContext;
        this.destination = destination;
        this.facetCountEnabled = facetCountEnabled;
        this.includeSortAndFilterSignals = includeSortAndFilterSignals;
    }

    /* renamed from: b */
    public static /* synthetic */ PropertySearchResultCountQuery m84994b(PropertySearchResultCountQuery propertySearchResultCountQuery, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = propertySearchResultCountQuery.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = propertySearchResultCountQuery.criteria;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = propertySearchResultCountQuery.shoppingContext;
        }
        if ((i14 & 8) != 0) {
            destinationInput = propertySearchResultCountQuery.destination;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w03 = propertySearchResultCountQuery.facetCountEnabled;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w04 = propertySearchResultCountQuery.includeSortAndFilterSignals;
        }
        AbstractC46506w0 abstractC46506w05 = abstractC46506w03;
        AbstractC46506w0 abstractC46506w06 = abstractC46506w04;
        return propertySearchResultCountQuery.m84995a(contextInput, abstractC46506w0, abstractC46506w02, destinationInput, abstractC46506w05, abstractC46506w06);
    }

    @NotNull
    /* renamed from: a */
    public final PropertySearchResultCountQuery m84995a(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> criteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<Boolean> facetCountEnabled, @NotNull AbstractC46506w0<Boolean> includeSortAndFilterSignals) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(facetCountEnabled, "facetCountEnabled");
        Intrinsics.checkNotNullParameter(includeSortAndFilterSignals, "includeSortAndFilterSignals");
        return new PropertySearchResultCountQuery(context, criteria, shoppingContext, destination, facetCountEnabled, includeSortAndFilterSignals);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C31099f.f116493a, false, 1, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m84997d() {
        return this.criteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m85002a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DestinationInput getDestination() {
        return this.destination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchResultCountQuery)) {
            return false;
        }
        PropertySearchResultCountQuery propertySearchResultCountQuery = (PropertySearchResultCountQuery) other;
        return Intrinsics.m123810e(this.context, propertySearchResultCountQuery.context) && Intrinsics.m123810e(this.criteria, propertySearchResultCountQuery.criteria) && Intrinsics.m123810e(this.shoppingContext, propertySearchResultCountQuery.shoppingContext) && Intrinsics.m123810e(this.destination, propertySearchResultCountQuery.destination) && Intrinsics.m123810e(this.facetCountEnabled, propertySearchResultCountQuery.facetCountEnabled) && Intrinsics.m123810e(this.includeSortAndFilterSignals, propertySearchResultCountQuery.includeSortAndFilterSignals);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m84999f() {
        return this.facetCountEnabled;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<Boolean> m85000g() {
        return this.includeSortAndFilterSignals;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ShoppingContextInput> m85001h() {
        return this.shoppingContext;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.criteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.facetCountEnabled.hashCode()) * 31) + this.includeSortAndFilterSignals.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b423066c18aba2bbc4bb7f1819c6b09cc2aff7099e53cb4fed58d7b0ebad4f9b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "propertySearchResultCount";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C45686b.f183471a.m143950a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C31108o.f116511a.m92764a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertySearchResultCountQuery(context=" + this.context + ", criteria=" + this.criteria + ", shoppingContext=" + this.shoppingContext + ", destination=" + this.destination + ", facetCountEnabled=" + this.facetCountEnabled + ", includeSortAndFilterSignals=" + this.includeSortAndFilterSignals + ")";
    }

    public /* synthetic */ PropertySearchResultCountQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, destinationInput, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
