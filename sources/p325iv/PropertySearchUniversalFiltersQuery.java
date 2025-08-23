package p325iv;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyShopOptionsInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p360jv.C38201j1;
import p360jv.C38216o1;
import p364jz.PrimaryPropertyCriteria;
import p813zj.ShoppingSortAndFilterContentFragment;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilters;
import qa.InterfaceC62145g;
import tv.C74194c;

/* compiled from: PropertySearchUniversalFiltersQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00077;E9@C,B¹\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ'\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+JÆ\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00072\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00072\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b.\u0010\u001bJ\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b4\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b7\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010?R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\bB\u0010?R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00078\u0006¢\u0006\f\n\u0004\bE\u0010=\u001a\u0004\b@\u0010?R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\f\n\u0004\bF\u0010=\u001a\u0004\bG\u0010?R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bF\u0010?R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bC\u0010?R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bE\u0010?¨\u0006H"}, m122960d2 = {"Liv/c;", "Lma/y0;", "Liv/c$c;", "Lmd0/u40;", "context", "Lmd0/af0;", "destination", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lmd0/h33;", "propertyShopOptions", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/w23;", "criteria", "", "returnPropertyType", "includeSortAndFilterSignals", "dynamicFooterEnabled", "includeCriteria", "<init>", "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/af0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Liv/c;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lmd0/af0;", "e", "()Lmd0/af0;", "Lma/w0;", "i", "()Lma/w0;", "d", "j", "k", PhoneLaunchActivity.TAG, "m", "g", "h", "l", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv.c, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySearchUniversalFiltersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DestinationInput destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyMarketingInfoInput> marketing;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> criteria;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> returnPropertyType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeSortAndFilterSignals;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> dynamicFooterEnabled;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeCriteria;

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Liv/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m106643a() {
            return "query PropertySearchUniversalFiltersQuery($context: ContextInput!, $destination: DestinationInput!, $marketing: PropertyMarketingInfoInput, $productShoppingCriteriaInput: ProductShoppingCriteriaInput, $propertyShopOptions: PropertyShopOptionsInput, $shoppingContext: ShoppingContextInput, $criteria: PropertySearchCriteriaInput, $returnPropertyType: Boolean = false , $includeSortAndFilterSignals: Boolean = false , $dynamicFooterEnabled: Boolean = false , $includeCriteria: Boolean = false ) { propertySearch(context: $context, criteria: $criteria, destination: $destination, propertyShopOptions: $propertyShopOptions, marketing: $marketing, productShoppingCriteriaInput: $productShoppingCriteriaInput, shoppingContext: $shoppingContext, returnPropertyType: $returnPropertyType) { universalSortAndFilter { __typename ...shoppingSortAndFilters ...shoppingSortAndFilterFooter @include(if: $dynamicFooterEnabled) ...shoppingSortAndFilterContentFragment } criteria @include(if: $includeCriteria) { primary { __typename ...primaryPropertyCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uisPrimeMessages on ClientSideAnalytics { uisPrimeMessages { messageContent schemaName } }  fragment shoppingSortAndFilterAction on ShoppingSortAndFilterAction { actionType accessibility analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment uiToolbar on UIToolbar { primary actions { primary { primary accessibility action { __typename ...shoppingSortAndFilterAction } analytics { __typename ...clientSideAnalytics } } secondaries { primary disabled action { __typename ...shoppingSortAndFilterAction } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiFloatingActionButton on UIFloatingActionButton { primary action { __typename ...shoppingSortAndFilterAction } accessibility badge disabled icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } }  fragment shoppingSortAndFilterCommonFields on ShoppingSortAndFilterField { primary secondary }  fragment shoppingSortAndFilterOptionFields on ShoppingSortAndFilterOption { id primary secondary icon { __typename ...icon } analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } }  fragment sortAndFilterSignalReceiver on SortAndFilterSignalReceiver { signalId }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment egdsPillCommonFields on EGDSPill { accessibility icon { __typename ...icon } primary selected id disabled }  fragment egdsBasicPill on EGDSBasicPill { __typename ...egdsPillCommonFields value selectAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicRemovablePill on EGDSBasicRemovablePill { __typename ...egdsPillCommonFields removeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTriggerPill on EGDSBasicTriggerPill { __typename ...egdsPillCommonFields selectAnalytics { __typename ...clientSideAnalytics } }  fragment egdsPill on EGDSPill { __typename ...egdsBasicPill ...egdsBasicRemovablePill ...egdsBasicTriggerPill }  fragment sortAndFilterSignalEmitter on SortAndFilterSignalEmitter { signalId condition payload { __typename ... on SortAndFilterSelectedFilterPillPayload { filterName { __typename ... on EGDSPlainText { __typename ...egdsPlainText } ... on EGDSLocalizedText { __typename ...egdsBasicLocalizedText } } deselectionSignalId filter { __typename ...egdsPill id } } ... on SortAndFilterBasicFilterPayload { type filterId } } }  fragment shoppingSelectableFilterOption on ShoppingSelectableFilterOption { __typename ...shoppingSortAndFilterOptionFields value description accessibility selected disabled default selectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } deselectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingDropdownField on ShoppingDropdownField { __typename ...shoppingSortAndFilterCommonFields dropdownFilterOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingSelectionExpando on ShoppingSelectionExpando { threshold collapseLabel expandLabel collapseAccessibilityLabel expandAccessibilityLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment shoppingSelectionField on ShoppingSelectionField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMultiSelectionField on ShoppingMultiSelectionField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } multiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment rangeValue on RangeValue { id min max }  fragment shoppingRangeCharacteristics on ShoppingRangeCharacteristics { min max step labels { label value } }  fragment shoppingRangeFilterOption on ShoppingRangeFilterOption { __typename ...shoppingSortAndFilterOptionFields analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selected { __typename ...rangeValue } characteristics { __typename ...shoppingRangeCharacteristics } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } maxAccessibility minAccessibility sliderType }  fragment shoppingRangeField on ShoppingRangeField { __typename ...shoppingSortAndFilterCommonFields range { __typename ...shoppingRangeFilterOption } }  fragment shoppingMultiSelectionTileField on ShoppingMultiSelectionTileField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } tileMultiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMultiSelectionStackedTileField on ShoppingMultiSelectionStackedTileField { __typename ...shoppingSortAndFilterCommonFields expando { __typename ...shoppingSelectionExpando } tileMultiSelectionOptions: options { __typename ...shoppingSelectableFilterOption } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment autoSuggestKeyValuePair on AutoSuggestKeyValuePair { key value }  fragment httpURI on HttpURI { value relativePath }  fragment autoSuggestInfo on AutoSuggestInfo { autoSuggestKeyValuePair { __typename ...autoSuggestKeyValuePair } header payload uri { __typename ...httpURI } }  fragment shoppingTextInputField on ShoppingTextInputField { __typename ...shoppingSortAndFilterCommonFields action { __typename ...shoppingSortAndFilterAction } id label placeholder primary secondary selected typeaheadInfo { __typename ...typeaheadInfo } icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } multiSelections { text value } autoSuggest { __typename ...autoSuggestInfo } textInputReceivers: receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } textInputEmitters: emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingStepInputField on ShoppingStepInputField { __typename ...shoppingSortAndFilterCommonFields accessibility stepInputId: id stepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText increaseAnalytics { __typename ...clientSideAnalytics } increaseText label max min subLabel value } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } }  fragment date on Date { day month year }  fragment shoppingSelectedFilter on ShoppingSelectedFilter { filter { __typename ...egdsPill } nextSearchCriteria { booleans { id value } counts { id value } dates { id value { __typename ...date } } ranges { __typename ...rangeValue } selections { id value } } emitters { __typename ...sortAndFilterSignalEmitter } }  fragment shoppingSelectedFiltersField on ShoppingSelectedFiltersField { __typename ...shoppingSortAndFilterCommonFields selectedFiltersOrdering receivers { __typename ...sortAndFilterSignalReceiver } shoppingSelectedFilters { __typename ...shoppingSelectedFilter } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment shoppingRangeTextCharacteristics on ShoppingRangeCharacteristics { labels { label value } max maxLabel min minLabel step }  fragment shoppingRangeTextFilterOption on ShoppingRangeFilterOption { id analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selected { __typename ...rangeValue } characteristics { __typename ...shoppingRangeTextCharacteristics } receivers @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalReceiver } emitters @include(if: $includeSortAndFilterSignals) { __typename ...sortAndFilterSignalEmitter } maxAccessibility minAccessibility }  fragment shoppingRangeTextInputField on ShoppingRangeTextInputField { __typename ...shoppingSortAndFilterCommonFields numberFormat minValueInput { label validations { __typename ...egdsInputValidation } value readOnly } maxValueInput { label validations { __typename ...egdsInputValidation } value readOnly } minValueAnalytics { __typename ...clientSideAnalytics } maxValueAnalytics { __typename ...clientSideAnalytics } shoppingTextInputRange: range { __typename ...shoppingRangeTextFilterOption } minValueAccessibility { __typename ...egdsBasicLocalizedText } maxValueAccessibility { __typename ...egdsBasicLocalizedText } lowerBoundAccessibility upperBoundAccessibility }  fragment shoppingSortAndFilterField on ShoppingSortAndFilterField { __typename ...shoppingDropdownField ...shoppingSelectionField ...shoppingMultiSelectionField ...shoppingRangeField ...shoppingMultiSelectionTileField ...shoppingMultiSelectionStackedTileField ...shoppingTextInputField ...shoppingStepInputField ...shoppingSelectedFiltersField ...shoppingRangeTextInputField }  fragment shoppingMutexFieldOption on ShoppingMutexFieldOption { mutexOption: option { __typename ...shoppingSortAndFilterField } mutexValue: value { __typename ...shoppingSelectableFilterOption } }  fragment shoppingMutexField on ShoppingMutexField { __typename ...shoppingSortAndFilterCommonFields mutexId: id options { __typename ...shoppingMutexFieldOption } }  fragment shoppingSortAndFilterSection on ShoppingSortAndFilterSection { title fields { __typename ...shoppingSortAndFilterField ...shoppingMutexField } }  fragment shoppingQuickAccessFilterFields on ShoppingQuickAccessFilter { filterPill { __typename ...egdsPill } }  fragment shoppingSortAndFilterQuickFilter on ShoppingSortAndFilterQuickFilter { __typename ...shoppingQuickAccessFilterFields fields { __typename ...shoppingSortAndFilterField ...shoppingMutexField } toolbar { __typename ...uiToolbar } }  fragment shoppingSortAndFilterToggleFilter on ShoppingSortAndFilterToggleFilter { filterPill { __typename ...egdsBasicPill ...egdsBasicRemovablePill } option { __typename ... on ShoppingSelectableFilterOption { id value analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } selectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } deselectAnalytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } ... on ShoppingRangeFilterOption { id selected { __typename ...rangeValue } } } }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment shoppingSortAndFilterButtonTrigger on ShoppingSortAndFilterButtonTrigger { container { __typename ... on ShoppingSortAndFilterDialogContainer { revealAction { __typename ...uiFloatingActionButton analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } view } ... on ShoppingSortAndFilterCenteredSheetAIContainer { toolbar { __typename ...uiToolbar } applyAction { __typename ...uiFloatingActionButton } revealAction { __typename ...uiSecondaryButton } view suggestions { accessibilityLabel egdsElementId icon { __typename ...icon } style text impressionAnalytics { event referrerId linkName } } textInput { errorMessage label leftIcon { __typename ...icon } value } suggestionTitle { __typename ... on EGDSPlainText { text accessibility } } } } }  fragment sortAndFilterModalFooter on ShoppingSortAndFilters { footerLabel containers { __typename ... on ShoppingSortAndFilterDialogContainer { applyAction { __typename ...uiFloatingActionButton } view } } fallbackApplyAction: applyAction { __typename ...uiFloatingActionButton } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment quickAccessButtons on EGDSButton { __typename ...uiPrimaryButton disabled }  fragment quickAccessFooter on ShoppingSortAndFilters { quickAccessFilters { __typename ... on ShoppingSortAndFilterQuickFilter { filterPill { id } applyAction { __typename ...quickAccessButtons } resultCountLabel } } }  fragment shoppingSortAndFilterFooter on ShoppingSortAndFilters { __typename ...sortAndFilterModalFooter ...quickAccessFooter }  fragment quickAccessFiltersOnShoppingSortAndFilters on ShoppingSortAndFilters { __typename quickAccessFilters { __typename ...shoppingSortAndFilterQuickFilter ...shoppingSortAndFilterToggleFilter ...shoppingSortAndFilterButtonTrigger } containers { __typename ... on ShoppingSortAndFilterDialogContainer { revealAction { __typename ...uiFloatingActionButton analytics { __typename ...clientSideAnalytics ...uisPrimeMessages } } view } } ...shoppingSortAndFilterFooter }  fragment shoppingSortAndFilters on ShoppingSortAndFilters { __typename toolbar { __typename ...uiToolbar } revealAction { __typename ...uiFloatingActionButton } applyAction { __typename ...uiFloatingActionButton } filterSections { __typename ...shoppingSortAndFilterSection } sortSections { __typename ...shoppingSortAndFilterSection } containers { __typename ... on ShoppingSortAndFilterDialogContainer { toolbar { __typename ...uiToolbar } revealAction { __typename ...uiFloatingActionButton } applyAction { __typename ...uiFloatingActionButton } view } } tnlFields { key value } footerLabel ...quickAccessFiltersOnShoppingSortAndFilters }  fragment shoppingCoachmark on ShoppingCoachmark { dismissTimeoutMS weight }  fragment shoppingActionTriggerFragment on ShoppingActionTrigger { actionId triggerType }  fragment shoppingSortAndFilterContentFragment on ShoppingSortAndFilters { contents { __typename ... on ShoppingSortAndFilterContentContainer { contentId content { __typename ... on ShoppingSortAndFilterNotification { closeButton { accessibility actionId primary } primary { __typename ... on EGDSPlainText { text } } secondaries { __typename ... on EGDSPlainText { text } } } } } } shoppingJoinListContainer { __typename ... on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { actionId overlayId analytics { __typename ... on ClientSideAnalytics { linkName referrerId } } closeAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId } } } } overlays { overlayId contentId overlay { __typename ...shoppingCoachmark } } } } containers { __typename ... on ShoppingSortAndFilterDialogContainer { revealButtonActions { __typename ...shoppingActionTriggerFragment } } } }  fragment coordinates on Coordinates { latitude longitude }  fragment propertyDateRange on PropertyDateRange { checkInDate { __typename ...date } checkOutDate { __typename ...date } }  fragment primaryPropertyCriteria on PrimaryPropertyCriteria { destination { regionId regionName pinnedPropertyId coordinates { __typename ...coordinates } } dateRange { __typename ...propertyDateRange } flexSearchCriteria { flexibility { bound length unit } flexibleSearchRequirement searchRange { start { __typename ...date } end { __typename ...date } } } rooms { adults children { age } } }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liv/c$b;", "", "Liv/c$d;", "primary", "Liv/c$f;", "secondary", "<init>", "(Liv/c$d;Liv/c$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/c$d;", "()Liv/c$d;", "b", "Liv/c$f;", "()Liv/c$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$b, reason: from toString */
    public static final /* data */ class Criteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Secondary secondary;

        public Criteria(@NotNull Primary primary, Secondary secondary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
            this.secondary = secondary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        /* renamed from: b, reason: from getter */
        public final Secondary getSecondary() {
            return this.secondary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Criteria)) {
                return false;
            }
            Criteria criteria = (Criteria) other;
            return Intrinsics.m123810e(this.primary, criteria.primary) && Intrinsics.m123810e(this.secondary, criteria.secondary);
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            Secondary secondary = this.secondary;
            return iHashCode + (secondary == null ? 0 : secondary.hashCode());
        }

        @NotNull
        public String toString() {
            return "Criteria(primary=" + this.primary + ", secondary=" + this.secondary + ")";
        }
    }

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Liv/c$c;", "Lma/y0$a;", "Liv/c$e;", PropertySearchQuery.OPERATION_NAME, "<init>", "(Liv/c$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Liv/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liv/c$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$c, reason: from toString */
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

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/c$d;", "", "", "__typename", "Ljz/a;", "primaryPropertyCriteria", "<init>", "(Ljava/lang/String;Ljz/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljz/a;", "()Ljz/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$d, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrimaryPropertyCriteria primaryPropertyCriteria;

        public Primary(@NotNull String __typename, @NotNull PrimaryPropertyCriteria primaryPropertyCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(primaryPropertyCriteria, "primaryPropertyCriteria");
            this.__typename = __typename;
            this.primaryPropertyCriteria = primaryPropertyCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrimaryPropertyCriteria getPrimaryPropertyCriteria() {
            return this.primaryPropertyCriteria;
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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.primaryPropertyCriteria, primary.primaryPropertyCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.primaryPropertyCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", primaryPropertyCriteria=" + this.primaryPropertyCriteria + ")";
        }
    }

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liv/c$e;", "", "Liv/c$g;", "universalSortAndFilter", "Liv/c$b;", "criteria", "<init>", "(Liv/c$g;Liv/c$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv/c$g;", "b", "()Liv/c$g;", "Liv/c$b;", "()Liv/c$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$e, reason: from toString */
    public static final /* data */ class PropertySearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalSortAndFilter universalSortAndFilter;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Criteria criteria;

        public PropertySearch(@NotNull UniversalSortAndFilter universalSortAndFilter, Criteria criteria) {
            Intrinsics.checkNotNullParameter(universalSortAndFilter, "universalSortAndFilter");
            this.universalSortAndFilter = universalSortAndFilter;
            this.criteria = criteria;
        }

        /* renamed from: a, reason: from getter */
        public final Criteria getCriteria() {
            return this.criteria;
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
            return Intrinsics.m123810e(this.universalSortAndFilter, propertySearch.universalSortAndFilter) && Intrinsics.m123810e(this.criteria, propertySearch.criteria);
        }

        public int hashCode() {
            int iHashCode = this.universalSortAndFilter.hashCode() * 31;
            Criteria criteria = this.criteria;
            return iHashCode + (criteria == null ? 0 : criteria.hashCode());
        }

        @NotNull
        public String toString() {
            return "PropertySearch(universalSortAndFilter=" + this.universalSortAndFilter + ", criteria=" + this.criteria + ")";
        }
    }

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Liv/c$f;", "", "", "__typename", "Ll10/j2;", "shoppingSearchCriteriaFragment", "<init>", "(Ljava/lang/String;Ll10/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j2;", "()Ll10/j2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$f, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;

        public Secondary(@NotNull String __typename, @NotNull ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaFragment, "shoppingSearchCriteriaFragment");
            this.__typename = __typename;
            this.shoppingSearchCriteriaFragment = shoppingSearchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCriteriaFragment getShoppingSearchCriteriaFragment() {
            return this.shoppingSearchCriteriaFragment;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.shoppingSearchCriteriaFragment, secondary.shoppingSearchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSearchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", shoppingSearchCriteriaFragment=" + this.shoppingSearchCriteriaFragment + ")";
        }
    }

    /* compiled from: PropertySearchUniversalFiltersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Liv/c$g;", "", "", "__typename", "Lzj/cb;", "shoppingSortAndFilters", "Lzj/fa;", "shoppingSortAndFilterFooter", "Lzj/f9;", "shoppingSortAndFilterContentFragment", "<init>", "(Ljava/lang/String;Lzj/cb;Lzj/fa;Lzj/f9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lzj/cb;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/cb;", "Lzj/fa;", "()Lzj/fa;", "Lzj/f9;", "()Lzj/f9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv.c$g, reason: from toString */
    public static final /* data */ class UniversalSortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilters shoppingSortAndFilters;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ShoppingSortAndFilterFooter shoppingSortAndFilterFooter;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterContentFragment shoppingSortAndFilterContentFragment;

        public UniversalSortAndFilter(@NotNull String __typename, @NotNull ShoppingSortAndFilters shoppingSortAndFilters, ShoppingSortAndFilterFooter shoppingSortAndFilterFooter, @NotNull ShoppingSortAndFilterContentFragment shoppingSortAndFilterContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilters, "shoppingSortAndFilters");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterContentFragment, "shoppingSortAndFilterContentFragment");
            this.__typename = __typename;
            this.shoppingSortAndFilters = shoppingSortAndFilters;
            this.shoppingSortAndFilterFooter = shoppingSortAndFilterFooter;
            this.shoppingSortAndFilterContentFragment = shoppingSortAndFilterContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterContentFragment getShoppingSortAndFilterContentFragment() {
            return this.shoppingSortAndFilterContentFragment;
        }

        /* renamed from: b, reason: from getter */
        public final ShoppingSortAndFilterFooter getShoppingSortAndFilterFooter() {
            return this.shoppingSortAndFilterFooter;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ShoppingSortAndFilters getShoppingSortAndFilters() {
            return this.shoppingSortAndFilters;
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
            if (!(other instanceof UniversalSortAndFilter)) {
                return false;
            }
            UniversalSortAndFilter universalSortAndFilter = (UniversalSortAndFilter) other;
            return Intrinsics.m123810e(this.__typename, universalSortAndFilter.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilters, universalSortAndFilter.shoppingSortAndFilters) && Intrinsics.m123810e(this.shoppingSortAndFilterFooter, universalSortAndFilter.shoppingSortAndFilterFooter) && Intrinsics.m123810e(this.shoppingSortAndFilterContentFragment, universalSortAndFilter.shoppingSortAndFilterContentFragment);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.shoppingSortAndFilters.hashCode()) * 31;
            ShoppingSortAndFilterFooter shoppingSortAndFilterFooter = this.shoppingSortAndFilterFooter;
            return ((iHashCode + (shoppingSortAndFilterFooter == null ? 0 : shoppingSortAndFilterFooter.hashCode())) * 31) + this.shoppingSortAndFilterContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalSortAndFilter(__typename=" + this.__typename + ", shoppingSortAndFilters=" + this.shoppingSortAndFilters + ", shoppingSortAndFilterFooter=" + this.shoppingSortAndFilterFooter + ", shoppingSortAndFilterContentFragment=" + this.shoppingSortAndFilterContentFragment + ")";
        }
    }

    public PropertySearchUniversalFiltersQuery(@NotNull ContextInput context, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, @NotNull AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput, @NotNull AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> criteria, @NotNull AbstractC46506w0<Boolean> returnPropertyType, @NotNull AbstractC46506w0<Boolean> includeSortAndFilterSignals, @NotNull AbstractC46506w0<Boolean> dynamicFooterEnabled, @NotNull AbstractC46506w0<Boolean> includeCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(productShoppingCriteriaInput, "productShoppingCriteriaInput");
        Intrinsics.checkNotNullParameter(propertyShopOptions, "propertyShopOptions");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(returnPropertyType, "returnPropertyType");
        Intrinsics.checkNotNullParameter(includeSortAndFilterSignals, "includeSortAndFilterSignals");
        Intrinsics.checkNotNullParameter(dynamicFooterEnabled, "dynamicFooterEnabled");
        Intrinsics.checkNotNullParameter(includeCriteria, "includeCriteria");
        this.context = context;
        this.destination = destination;
        this.marketing = marketing;
        this.productShoppingCriteriaInput = productShoppingCriteriaInput;
        this.propertyShopOptions = propertyShopOptions;
        this.shoppingContext = shoppingContext;
        this.criteria = criteria;
        this.returnPropertyType = returnPropertyType;
        this.includeSortAndFilterSignals = includeSortAndFilterSignals;
        this.dynamicFooterEnabled = dynamicFooterEnabled;
        this.includeCriteria = includeCriteria;
    }

    /* renamed from: b */
    public static /* synthetic */ PropertySearchUniversalFiltersQuery m106630b(PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery, ContextInput contextInput, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = propertySearchUniversalFiltersQuery.context;
        }
        if ((i14 & 2) != 0) {
            destinationInput = propertySearchUniversalFiltersQuery.destination;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = propertySearchUniversalFiltersQuery.marketing;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w02 = propertySearchUniversalFiltersQuery.productShoppingCriteriaInput;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w03 = propertySearchUniversalFiltersQuery.propertyShopOptions;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w04 = propertySearchUniversalFiltersQuery.shoppingContext;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w05 = propertySearchUniversalFiltersQuery.criteria;
        }
        if ((i14 & 128) != 0) {
            abstractC46506w06 = propertySearchUniversalFiltersQuery.returnPropertyType;
        }
        if ((i14 & 256) != 0) {
            abstractC46506w07 = propertySearchUniversalFiltersQuery.includeSortAndFilterSignals;
        }
        if ((i14 & 512) != 0) {
            abstractC46506w08 = propertySearchUniversalFiltersQuery.dynamicFooterEnabled;
        }
        if ((i14 & 1024) != 0) {
            abstractC46506w09 = propertySearchUniversalFiltersQuery.includeCriteria;
        }
        AbstractC46506w0 abstractC46506w010 = abstractC46506w08;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w09;
        AbstractC46506w0 abstractC46506w012 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w013 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w014 = abstractC46506w04;
        AbstractC46506w0 abstractC46506w015 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w016 = abstractC46506w03;
        AbstractC46506w0 abstractC46506w017 = abstractC46506w0;
        return propertySearchUniversalFiltersQuery.m106631a(contextInput, destinationInput, abstractC46506w017, abstractC46506w02, abstractC46506w016, abstractC46506w014, abstractC46506w015, abstractC46506w012, abstractC46506w013, abstractC46506w010, abstractC46506w011);
    }

    @NotNull
    /* renamed from: a */
    public final PropertySearchUniversalFiltersQuery m106631a(@NotNull ContextInput context, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, @NotNull AbstractC46506w0<ProductShoppingCriteriaInput> productShoppingCriteriaInput, @NotNull AbstractC46506w0<PropertyShopOptionsInput> propertyShopOptions, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> criteria, @NotNull AbstractC46506w0<Boolean> returnPropertyType, @NotNull AbstractC46506w0<Boolean> includeSortAndFilterSignals, @NotNull AbstractC46506w0<Boolean> dynamicFooterEnabled, @NotNull AbstractC46506w0<Boolean> includeCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(productShoppingCriteriaInput, "productShoppingCriteriaInput");
        Intrinsics.checkNotNullParameter(propertyShopOptions, "propertyShopOptions");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(returnPropertyType, "returnPropertyType");
        Intrinsics.checkNotNullParameter(includeSortAndFilterSignals, "includeSortAndFilterSignals");
        Intrinsics.checkNotNullParameter(dynamicFooterEnabled, "dynamicFooterEnabled");
        Intrinsics.checkNotNullParameter(includeCriteria, "includeCriteria");
        return new PropertySearchUniversalFiltersQuery(context, destination, marketing, productShoppingCriteriaInput, propertyShopOptions, shoppingContext, criteria, returnPropertyType, includeSortAndFilterSignals, dynamicFooterEnabled, includeCriteria);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38201j1.f147718a, false, 1, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m106633d() {
        return this.criteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m106643a();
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
        if (!(other instanceof PropertySearchUniversalFiltersQuery)) {
            return false;
        }
        PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery = (PropertySearchUniversalFiltersQuery) other;
        return Intrinsics.m123810e(this.context, propertySearchUniversalFiltersQuery.context) && Intrinsics.m123810e(this.destination, propertySearchUniversalFiltersQuery.destination) && Intrinsics.m123810e(this.marketing, propertySearchUniversalFiltersQuery.marketing) && Intrinsics.m123810e(this.productShoppingCriteriaInput, propertySearchUniversalFiltersQuery.productShoppingCriteriaInput) && Intrinsics.m123810e(this.propertyShopOptions, propertySearchUniversalFiltersQuery.propertyShopOptions) && Intrinsics.m123810e(this.shoppingContext, propertySearchUniversalFiltersQuery.shoppingContext) && Intrinsics.m123810e(this.criteria, propertySearchUniversalFiltersQuery.criteria) && Intrinsics.m123810e(this.returnPropertyType, propertySearchUniversalFiltersQuery.returnPropertyType) && Intrinsics.m123810e(this.includeSortAndFilterSignals, propertySearchUniversalFiltersQuery.includeSortAndFilterSignals) && Intrinsics.m123810e(this.dynamicFooterEnabled, propertySearchUniversalFiltersQuery.dynamicFooterEnabled) && Intrinsics.m123810e(this.includeCriteria, propertySearchUniversalFiltersQuery.includeCriteria);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m106635f() {
        return this.dynamicFooterEnabled;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<Boolean> m106636g() {
        return this.includeCriteria;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<Boolean> m106637h() {
        return this.includeSortAndFilterSignals;
    }

    public int hashCode() {
        return (((((((((((((((((((this.context.hashCode() * 31) + this.destination.hashCode()) * 31) + this.marketing.hashCode()) * 31) + this.productShoppingCriteriaInput.hashCode()) * 31) + this.propertyShopOptions.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.criteria.hashCode()) * 31) + this.returnPropertyType.hashCode()) * 31) + this.includeSortAndFilterSignals.hashCode()) * 31) + this.dynamicFooterEnabled.hashCode()) * 31) + this.includeCriteria.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<PropertyMarketingInfoInput> m106638i() {
        return this.marketing;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1546b325fa584109ff6a11412adb9d65836b942019bc4192c4d9b4cb4051f281";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<ProductShoppingCriteriaInput> m106639j() {
        return this.productShoppingCriteriaInput;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<PropertyShopOptionsInput> m106640k() {
        return this.propertyShopOptions;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<Boolean> m106641l() {
        return this.returnPropertyType;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<ShoppingContextInput> m106642m() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertySearchUniversalFiltersQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74194c.f299849a.m233873a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38216o1.f147751a.m114444a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertySearchUniversalFiltersQuery(context=" + this.context + ", destination=" + this.destination + ", marketing=" + this.marketing + ", productShoppingCriteriaInput=" + this.productShoppingCriteriaInput + ", propertyShopOptions=" + this.propertyShopOptions + ", shoppingContext=" + this.shoppingContext + ", criteria=" + this.criteria + ", returnPropertyType=" + this.returnPropertyType + ", includeSortAndFilterSignals=" + this.includeSortAndFilterSignals + ", dynamicFooterEnabled=" + this.dynamicFooterEnabled + ", includeCriteria=" + this.includeCriteria + ")";
    }

    public /* synthetic */ PropertySearchUniversalFiltersQuery(ContextInput contextInput, DestinationInput destinationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, destinationInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09);
    }
}
