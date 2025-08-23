package p709wm;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kn.C40893j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.CostEstimatorInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p183dn.CostEstimatesFragment;
import p183dn.EstimatorSheetFragment;
import p183dn.ExploreEstimatorBasicStepInputFragment;
import p183dn.ExploreEstimatorButtonFragment;
import p183dn.ExploreEstimatorTextInputFieldFragment;
import p183dn.ExploreEstimatorTypeAheadFragment;
import p745xm.C83269g2;
import p745xm.C83357u1;
import qa.InterfaceC62145g;

/* compiled from: DestinationTripCostEstimatorQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000f,-+./01234567%(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00068"}, m122960d2 = {"Lwm/j;", "Lma/y0;", "Lwm/j$d;", "Lmd0/u40;", "context", "Lmd0/q50;", "costEstimatorInput", "<init>", "(Lmd0/u40;Lmd0/q50;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/q50;", "()Lmd0/q50;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "o", "g", "n", "e", PhoneLaunchActivity.TAG, "j", "k", "l", "h", "i", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wm.j, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DestinationTripCostEstimatorQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CostEstimatorInput costEstimatorInput;

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$a;", "", "", "__typename", "Ldn/k6;", "exploreEstimatorButtonFragment", "<init>", "(Ljava/lang/String;Ldn/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/k6;", "()Ldn/k6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorButtonFragment exploreEstimatorButtonFragment;

        public Button(@NotNull String __typename, @NotNull ExploreEstimatorButtonFragment exploreEstimatorButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorButtonFragment, "exploreEstimatorButtonFragment");
            this.__typename = __typename;
            this.exploreEstimatorButtonFragment = exploreEstimatorButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorButtonFragment getExploreEstimatorButtonFragment() {
            return this.exploreEstimatorButtonFragment;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.exploreEstimatorButtonFragment, button.exploreEstimatorButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", exploreEstimatorButtonFragment=" + this.exploreEstimatorButtonFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwm/j$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m252593a() {
            return "query destinationTripCostEstimator($context: ContextInput!, $costEstimatorInput: CostEstimatorInput!) { tripCostEstimator(context: $context, costEstimatorInput: $costEstimatorInput) { analyticsPayload heading subHeading costEstimates { __typename ...costEstimatesFragment } estimateDisplaySection { __typename ...estimateDisplaySection } sourceTypeahead { __typename ...exploreEstimatorTypeAheadFragment } destinationTypeahead { __typename ...exploreEstimatorTypeAheadFragment } durationTextInput { __typename ...exploreEstimatorTextInputFieldFragment } numDaysStepInput { __typename ...exploreEstimatorBasicStepInputFragment } numRoomsStepInput { __typename ...exploreEstimatorBasicStepInputFragment } numTravelersStepInput { __typename ...exploreEstimatorBasicStepInputFragment } estimatorCTASection { __typename ...estimatorCTASection } estimatorSheet { __typename ...estimatorSheetFragment } serverSideErrorDialog { analyticsPayload title message button { __typename ...exploreEstimatorButtonFragment } } } }  fragment costInsightDataFragment on CostInsightData { avgCost maxCost minCost }  fragment costInsightCollectionFragment on CostInsightCollection { key value { __typename ...costInsightDataFragment } }  fragment costEstimatesFragment on CostEstimates { month flightInsights { __typename ...costInsightCollectionFragment } foodInsight { __typename ...costInsightDataFragment } stayInsights { __typename ...costInsightCollectionFragment } }  fragment icon on Icon { id description size token theme title spotLight }  fragment costEstimatePerCategoryFragment on CostEstimatePerCategory { estimate icon { __typename ...icon } }  fragment EGDSMoreInfoTriggerAction on EGDSMoreInfoTriggerAction { text sheet { closeText } }  fragment egdsMoreInfoTrigger on EGDSMoreInfoTrigger { text accessibility triggerAction { __typename ...EGDSMoreInfoTriggerAction } }  fragment estimateDisplaySection on EstimatorDisplaySection { analyticsPayload totalTripEstimate perTravelerEstimate estimatePerCategory { __typename ...costEstimatePerCategoryFragment } moreInfoTrigger { moreInfo { __typename ...egdsMoreInfoTrigger } moreInfoAnalytics moreInfoTriggerActionAnalytics } }  fragment tripCostEstimatorTypeAhead on EGDSTypeaheadInputField { typeaheadInfo { client isDestination personalize maxNumberOfResults domain trending typeaheadFeatures lineOfBusiness regionId regionType } renderType readOnly placeholder label leftIcon { token id size theme } }  fragment exploreEstimatorTypeAheadFragment on ExploreEstimatorTypeaheadInputField { analyticsPayload typeahead { __typename ...tripCostEstimatorTypeAhead } }  fragment egdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment exploreEstimatorTextInputFieldFragment on ExploreEstimatorTextInputField { analyticsPayload textInputField { __typename ...egdsTextInputField } }  fragment egdsBasicStepInputFragment on EGDSBasicStepInput { decreaseText egdsElementId increaseText key label max min step subLabel value }  fragment exploreEstimatorBasicStepInputFragment on ExploreEstimatorBasicStepInput { basicStepInput { __typename ...egdsBasicStepInputFragment } decreaseAnalytics increaseAnalytics }  fragment uiLinkActionFragment on UILinkAction { __typename accessibility resource { __typename value } target }  fragment uiActionFragment on UIAction { __typename ... on UILinkAction { __typename ...uiLinkActionFragment } }  fragment exploreEstimatorButtonFragment on ExploreEstimatorButton { analyticsPayload title uiAction { __typename ...uiActionFragment } }  fragment tripCostEstimatorDateFragment on Date { day month year }  fragment estimatorPackagesButtonFragment on EstimatorPackagesButton { originAirport destinationAirport destinationRegionId numberOfRooms numberOfTravelers startDate { __typename ...tripCostEstimatorDateFragment } endDate { __typename ...tripCostEstimatorDateFragment } packagesButton { __typename ...exploreEstimatorButtonFragment } }  fragment estimatorCTASection on EstimatorCTASection { getEstimateButton { __typename ...exploreEstimatorButtonFragment } viewHotelsSuggestion { __typename ...exploreEstimatorButtonFragment } viewPackagesSuggestion { __typename ...estimatorPackagesButtonFragment } }  fragment tripCostEstimatorToggleButton on EGDSToggleButton { egdsElementId primary name subText selected }  fragment estimatorSheetFragment on EstimatorSheet { toolbar { title { primary } } sheetCloseAnalyticsPayload monthsToggleButtonGroup { monthSelectionTitle options { toggleButton { __typename ...tripCostEstimatorToggleButton } selectedAnalytics unSelectedAnalytics } } stayDurationLabel sheetDoneButton { __typename ...exploreEstimatorButtonFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$c;", "", "", "__typename", "Ldn/b1;", "costEstimatesFragment", "<init>", "(Ljava/lang/String;Ldn/b1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/b1;", "()Ldn/b1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$c, reason: from toString */
    public static final /* data */ class CostEstimates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CostEstimatesFragment costEstimatesFragment;

        public CostEstimates(@NotNull String __typename, @NotNull CostEstimatesFragment costEstimatesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(costEstimatesFragment, "costEstimatesFragment");
            this.__typename = __typename;
            this.costEstimatesFragment = costEstimatesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CostEstimatesFragment getCostEstimatesFragment() {
            return this.costEstimatesFragment;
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
            if (!(other instanceof CostEstimates)) {
                return false;
            }
            CostEstimates costEstimates = (CostEstimates) other;
            return Intrinsics.m123810e(this.__typename, costEstimates.__typename) && Intrinsics.m123810e(this.costEstimatesFragment, costEstimates.costEstimatesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.costEstimatesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CostEstimates(__typename=" + this.__typename + ", costEstimatesFragment=" + this.costEstimatesFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwm/j$d;", "Lma/y0$a;", "Lwm/j$o;", "tripCostEstimator", "<init>", "(Lwm/j$o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwm/j$o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwm/j$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripCostEstimator tripCostEstimator;

        public Data(@NotNull TripCostEstimator tripCostEstimator) {
            Intrinsics.checkNotNullParameter(tripCostEstimator, "tripCostEstimator");
            this.tripCostEstimator = tripCostEstimator;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripCostEstimator getTripCostEstimator() {
            return this.tripCostEstimator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripCostEstimator, ((Data) other).tripCostEstimator);
        }

        public int hashCode() {
            return this.tripCostEstimator.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripCostEstimator=" + this.tripCostEstimator + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$e;", "", "", "__typename", "Ldn/q6;", "exploreEstimatorTypeAheadFragment", "<init>", "(Ljava/lang/String;Ldn/q6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/q6;", "()Ldn/q6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$e, reason: from toString */
    public static final /* data */ class DestinationTypeahead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorTypeAheadFragment exploreEstimatorTypeAheadFragment;

        public DestinationTypeahead(@NotNull String __typename, @NotNull ExploreEstimatorTypeAheadFragment exploreEstimatorTypeAheadFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorTypeAheadFragment, "exploreEstimatorTypeAheadFragment");
            this.__typename = __typename;
            this.exploreEstimatorTypeAheadFragment = exploreEstimatorTypeAheadFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorTypeAheadFragment getExploreEstimatorTypeAheadFragment() {
            return this.exploreEstimatorTypeAheadFragment;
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
            if (!(other instanceof DestinationTypeahead)) {
                return false;
            }
            DestinationTypeahead destinationTypeahead = (DestinationTypeahead) other;
            return Intrinsics.m123810e(this.__typename, destinationTypeahead.__typename) && Intrinsics.m123810e(this.exploreEstimatorTypeAheadFragment, destinationTypeahead.exploreEstimatorTypeAheadFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorTypeAheadFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationTypeahead(__typename=" + this.__typename + ", exploreEstimatorTypeAheadFragment=" + this.exploreEstimatorTypeAheadFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$f;", "", "", "__typename", "Ldn/n6;", "exploreEstimatorTextInputFieldFragment", "<init>", "(Ljava/lang/String;Ldn/n6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/n6;", "()Ldn/n6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$f, reason: from toString */
    public static final /* data */ class DurationTextInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorTextInputFieldFragment exploreEstimatorTextInputFieldFragment;

        public DurationTextInput(@NotNull String __typename, @NotNull ExploreEstimatorTextInputFieldFragment exploreEstimatorTextInputFieldFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorTextInputFieldFragment, "exploreEstimatorTextInputFieldFragment");
            this.__typename = __typename;
            this.exploreEstimatorTextInputFieldFragment = exploreEstimatorTextInputFieldFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorTextInputFieldFragment getExploreEstimatorTextInputFieldFragment() {
            return this.exploreEstimatorTextInputFieldFragment;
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
            if (!(other instanceof DurationTextInput)) {
                return false;
            }
            DurationTextInput durationTextInput = (DurationTextInput) other;
            return Intrinsics.m123810e(this.__typename, durationTextInput.__typename) && Intrinsics.m123810e(this.exploreEstimatorTextInputFieldFragment, durationTextInput.exploreEstimatorTextInputFieldFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorTextInputFieldFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DurationTextInput(__typename=" + this.__typename + ", exploreEstimatorTextInputFieldFragment=" + this.exploreEstimatorTextInputFieldFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$g;", "", "", "__typename", "Ldn/i5;", "estimateDisplaySection", "<init>", "(Ljava/lang/String;Ldn/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/i5;", "()Ldn/i5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$g, reason: from toString */
    public static final /* data */ class EstimateDisplaySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p183dn.EstimateDisplaySection estimateDisplaySection;

        public EstimateDisplaySection(@NotNull String __typename, @NotNull p183dn.EstimateDisplaySection estimateDisplaySection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(estimateDisplaySection, "estimateDisplaySection");
            this.__typename = __typename;
            this.estimateDisplaySection = estimateDisplaySection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p183dn.EstimateDisplaySection getEstimateDisplaySection() {
            return this.estimateDisplaySection;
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
            if (!(other instanceof EstimateDisplaySection)) {
                return false;
            }
            EstimateDisplaySection estimateDisplaySection = (EstimateDisplaySection) other;
            return Intrinsics.m123810e(this.__typename, estimateDisplaySection.__typename) && Intrinsics.m123810e(this.estimateDisplaySection, estimateDisplaySection.estimateDisplaySection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.estimateDisplaySection.hashCode();
        }

        @NotNull
        public String toString() {
            return "EstimateDisplaySection(__typename=" + this.__typename + ", estimateDisplaySection=" + this.estimateDisplaySection + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$h;", "", "", "__typename", "Ldn/n5;", "estimatorCTASection", "<init>", "(Ljava/lang/String;Ldn/n5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/n5;", "()Ldn/n5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$h, reason: from toString */
    public static final /* data */ class EstimatorCTASection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p183dn.EstimatorCTASection estimatorCTASection;

        public EstimatorCTASection(@NotNull String __typename, @NotNull p183dn.EstimatorCTASection estimatorCTASection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(estimatorCTASection, "estimatorCTASection");
            this.__typename = __typename;
            this.estimatorCTASection = estimatorCTASection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p183dn.EstimatorCTASection getEstimatorCTASection() {
            return this.estimatorCTASection;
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
            if (!(other instanceof EstimatorCTASection)) {
                return false;
            }
            EstimatorCTASection estimatorCTASection = (EstimatorCTASection) other;
            return Intrinsics.m123810e(this.__typename, estimatorCTASection.__typename) && Intrinsics.m123810e(this.estimatorCTASection, estimatorCTASection.estimatorCTASection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.estimatorCTASection.hashCode();
        }

        @NotNull
        public String toString() {
            return "EstimatorCTASection(__typename=" + this.__typename + ", estimatorCTASection=" + this.estimatorCTASection + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$i;", "", "", "__typename", "Ldn/x5;", "estimatorSheetFragment", "<init>", "(Ljava/lang/String;Ldn/x5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/x5;", "()Ldn/x5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$i, reason: from toString */
    public static final /* data */ class EstimatorSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EstimatorSheetFragment estimatorSheetFragment;

        public EstimatorSheet(@NotNull String __typename, @NotNull EstimatorSheetFragment estimatorSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(estimatorSheetFragment, "estimatorSheetFragment");
            this.__typename = __typename;
            this.estimatorSheetFragment = estimatorSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EstimatorSheetFragment getEstimatorSheetFragment() {
            return this.estimatorSheetFragment;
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
            if (!(other instanceof EstimatorSheet)) {
                return false;
            }
            EstimatorSheet estimatorSheet = (EstimatorSheet) other;
            return Intrinsics.m123810e(this.__typename, estimatorSheet.__typename) && Intrinsics.m123810e(this.estimatorSheetFragment, estimatorSheet.estimatorSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.estimatorSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EstimatorSheet(__typename=" + this.__typename + ", estimatorSheetFragment=" + this.estimatorSheetFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$j;", "", "", "__typename", "Ldn/h6;", "exploreEstimatorBasicStepInputFragment", "<init>", "(Ljava/lang/String;Ldn/h6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/h6;", "()Ldn/h6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$j, reason: from toString */
    public static final /* data */ class NumDaysStepInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorBasicStepInputFragment exploreEstimatorBasicStepInputFragment;

        public NumDaysStepInput(@NotNull String __typename, @NotNull ExploreEstimatorBasicStepInputFragment exploreEstimatorBasicStepInputFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorBasicStepInputFragment, "exploreEstimatorBasicStepInputFragment");
            this.__typename = __typename;
            this.exploreEstimatorBasicStepInputFragment = exploreEstimatorBasicStepInputFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorBasicStepInputFragment getExploreEstimatorBasicStepInputFragment() {
            return this.exploreEstimatorBasicStepInputFragment;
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
            if (!(other instanceof NumDaysStepInput)) {
                return false;
            }
            NumDaysStepInput numDaysStepInput = (NumDaysStepInput) other;
            return Intrinsics.m123810e(this.__typename, numDaysStepInput.__typename) && Intrinsics.m123810e(this.exploreEstimatorBasicStepInputFragment, numDaysStepInput.exploreEstimatorBasicStepInputFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorBasicStepInputFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NumDaysStepInput(__typename=" + this.__typename + ", exploreEstimatorBasicStepInputFragment=" + this.exploreEstimatorBasicStepInputFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$k;", "", "", "__typename", "Ldn/h6;", "exploreEstimatorBasicStepInputFragment", "<init>", "(Ljava/lang/String;Ldn/h6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/h6;", "()Ldn/h6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$k, reason: from toString */
    public static final /* data */ class NumRoomsStepInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorBasicStepInputFragment exploreEstimatorBasicStepInputFragment;

        public NumRoomsStepInput(@NotNull String __typename, @NotNull ExploreEstimatorBasicStepInputFragment exploreEstimatorBasicStepInputFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorBasicStepInputFragment, "exploreEstimatorBasicStepInputFragment");
            this.__typename = __typename;
            this.exploreEstimatorBasicStepInputFragment = exploreEstimatorBasicStepInputFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorBasicStepInputFragment getExploreEstimatorBasicStepInputFragment() {
            return this.exploreEstimatorBasicStepInputFragment;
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
            if (!(other instanceof NumRoomsStepInput)) {
                return false;
            }
            NumRoomsStepInput numRoomsStepInput = (NumRoomsStepInput) other;
            return Intrinsics.m123810e(this.__typename, numRoomsStepInput.__typename) && Intrinsics.m123810e(this.exploreEstimatorBasicStepInputFragment, numRoomsStepInput.exploreEstimatorBasicStepInputFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorBasicStepInputFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NumRoomsStepInput(__typename=" + this.__typename + ", exploreEstimatorBasicStepInputFragment=" + this.exploreEstimatorBasicStepInputFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$l;", "", "", "__typename", "Ldn/h6;", "exploreEstimatorBasicStepInputFragment", "<init>", "(Ljava/lang/String;Ldn/h6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/h6;", "()Ldn/h6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$l, reason: from toString */
    public static final /* data */ class NumTravelersStepInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorBasicStepInputFragment exploreEstimatorBasicStepInputFragment;

        public NumTravelersStepInput(@NotNull String __typename, @NotNull ExploreEstimatorBasicStepInputFragment exploreEstimatorBasicStepInputFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorBasicStepInputFragment, "exploreEstimatorBasicStepInputFragment");
            this.__typename = __typename;
            this.exploreEstimatorBasicStepInputFragment = exploreEstimatorBasicStepInputFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorBasicStepInputFragment getExploreEstimatorBasicStepInputFragment() {
            return this.exploreEstimatorBasicStepInputFragment;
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
            if (!(other instanceof NumTravelersStepInput)) {
                return false;
            }
            NumTravelersStepInput numTravelersStepInput = (NumTravelersStepInput) other;
            return Intrinsics.m123810e(this.__typename, numTravelersStepInput.__typename) && Intrinsics.m123810e(this.exploreEstimatorBasicStepInputFragment, numTravelersStepInput.exploreEstimatorBasicStepInputFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorBasicStepInputFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NumTravelersStepInput(__typename=" + this.__typename + ", exploreEstimatorBasicStepInputFragment=" + this.exploreEstimatorBasicStepInputFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lwm/j$m;", "", "", "analyticsPayload", "title", GrowthMobileProviderImpl.MESSAGE, "Lwm/j$a;", "button", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwm/j$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwm/j$a;", "()Lwm/j$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$m, reason: from toString */
    public static final /* data */ class ServerSideErrorDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String analyticsPayload;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Button button;

        public ServerSideErrorDialog(String str, String str2, String str3, Button button) {
            this.analyticsPayload = str;
            this.title = str2;
            this.message = str3;
            this.button = button;
        }

        /* renamed from: a, reason: from getter */
        public final String getAnalyticsPayload() {
            return this.analyticsPayload;
        }

        /* renamed from: b, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerSideErrorDialog)) {
                return false;
            }
            ServerSideErrorDialog serverSideErrorDialog = (ServerSideErrorDialog) other;
            return Intrinsics.m123810e(this.analyticsPayload, serverSideErrorDialog.analyticsPayload) && Intrinsics.m123810e(this.title, serverSideErrorDialog.title) && Intrinsics.m123810e(this.message, serverSideErrorDialog.message) && Intrinsics.m123810e(this.button, serverSideErrorDialog.button);
        }

        public int hashCode() {
            String str = this.analyticsPayload;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.message;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Button button = this.button;
            return iHashCode3 + (button != null ? button.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ServerSideErrorDialog(analyticsPayload=" + this.analyticsPayload + ", title=" + this.title + ", message=" + this.message + ", button=" + this.button + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/j$n;", "", "", "__typename", "Ldn/q6;", "exploreEstimatorTypeAheadFragment", "<init>", "(Ljava/lang/String;Ldn/q6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/q6;", "()Ldn/q6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$n, reason: from toString */
    public static final /* data */ class SourceTypeahead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorTypeAheadFragment exploreEstimatorTypeAheadFragment;

        public SourceTypeahead(@NotNull String __typename, @NotNull ExploreEstimatorTypeAheadFragment exploreEstimatorTypeAheadFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorTypeAheadFragment, "exploreEstimatorTypeAheadFragment");
            this.__typename = __typename;
            this.exploreEstimatorTypeAheadFragment = exploreEstimatorTypeAheadFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorTypeAheadFragment getExploreEstimatorTypeAheadFragment() {
            return this.exploreEstimatorTypeAheadFragment;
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
            if (!(other instanceof SourceTypeahead)) {
                return false;
            }
            SourceTypeahead sourceTypeahead = (SourceTypeahead) other;
            return Intrinsics.m123810e(this.__typename, sourceTypeahead.__typename) && Intrinsics.m123810e(this.exploreEstimatorTypeAheadFragment, sourceTypeahead.exploreEstimatorTypeAheadFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorTypeAheadFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SourceTypeahead(__typename=" + this.__typename + ", exploreEstimatorTypeAheadFragment=" + this.exploreEstimatorTypeAheadFragment + ")";
        }
    }

    /* compiled from: DestinationTripCostEstimatorQuery.kt */
    @Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b*\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b)\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b+\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010:\u001a\u0004\b-\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b3\u0010GR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b5\u0010H\u001a\u0004\b7\u0010IR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b,\u0010J\u001a\u0004\bE\u0010K¨\u0006L"}, m122960d2 = {"Lwm/j$o;", "", "", "analyticsPayload", "heading", "subHeading", "Lwm/j$c;", "costEstimates", "Lwm/j$g;", "estimateDisplaySection", "Lwm/j$n;", "sourceTypeahead", "Lwm/j$e;", "destinationTypeahead", "Lwm/j$f;", "durationTextInput", "Lwm/j$j;", "numDaysStepInput", "Lwm/j$k;", "numRoomsStepInput", "Lwm/j$l;", "numTravelersStepInput", "Lwm/j$h;", "estimatorCTASection", "Lwm/j$i;", "estimatorSheet", "Lwm/j$m;", "serverSideErrorDialog", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwm/j$c;Lwm/j$g;Lwm/j$n;Lwm/j$e;Lwm/j$f;Lwm/j$j;Lwm/j$k;Lwm/j$l;Lwm/j$h;Lwm/j$i;Lwm/j$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "n", "d", "Lwm/j$c;", "()Lwm/j$c;", "e", "Lwm/j$g;", "()Lwm/j$g;", PhoneLaunchActivity.TAG, "Lwm/j$n;", "m", "()Lwm/j$n;", "g", "Lwm/j$e;", "()Lwm/j$e;", "Lwm/j$f;", "()Lwm/j$f;", "i", "Lwm/j$j;", "()Lwm/j$j;", "j", "Lwm/j$k;", "()Lwm/j$k;", "k", "Lwm/j$l;", "()Lwm/j$l;", "l", "Lwm/j$h;", "()Lwm/j$h;", "Lwm/j$i;", "()Lwm/j$i;", "Lwm/j$m;", "()Lwm/j$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.j$o, reason: from toString */
    public static final /* data */ class TripCostEstimator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String analyticsPayload;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String subHeading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CostEstimates costEstimates;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EstimateDisplaySection estimateDisplaySection;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SourceTypeahead sourceTypeahead;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final DestinationTypeahead destinationTypeahead;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final DurationTextInput durationTextInput;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final NumDaysStepInput numDaysStepInput;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final NumRoomsStepInput numRoomsStepInput;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final NumTravelersStepInput numTravelersStepInput;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final EstimatorCTASection estimatorCTASection;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final EstimatorSheet estimatorSheet;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final ServerSideErrorDialog serverSideErrorDialog;

        public TripCostEstimator(String str, String str2, String str3, CostEstimates costEstimates, EstimateDisplaySection estimateDisplaySection, SourceTypeahead sourceTypeahead, DestinationTypeahead destinationTypeahead, DurationTextInput durationTextInput, NumDaysStepInput numDaysStepInput, NumRoomsStepInput numRoomsStepInput, NumTravelersStepInput numTravelersStepInput, EstimatorCTASection estimatorCTASection, EstimatorSheet estimatorSheet, ServerSideErrorDialog serverSideErrorDialog) {
            this.analyticsPayload = str;
            this.heading = str2;
            this.subHeading = str3;
            this.costEstimates = costEstimates;
            this.estimateDisplaySection = estimateDisplaySection;
            this.sourceTypeahead = sourceTypeahead;
            this.destinationTypeahead = destinationTypeahead;
            this.durationTextInput = durationTextInput;
            this.numDaysStepInput = numDaysStepInput;
            this.numRoomsStepInput = numRoomsStepInput;
            this.numTravelersStepInput = numTravelersStepInput;
            this.estimatorCTASection = estimatorCTASection;
            this.estimatorSheet = estimatorSheet;
            this.serverSideErrorDialog = serverSideErrorDialog;
        }

        /* renamed from: a, reason: from getter */
        public final String getAnalyticsPayload() {
            return this.analyticsPayload;
        }

        /* renamed from: b, reason: from getter */
        public final CostEstimates getCostEstimates() {
            return this.costEstimates;
        }

        /* renamed from: c, reason: from getter */
        public final DestinationTypeahead getDestinationTypeahead() {
            return this.destinationTypeahead;
        }

        /* renamed from: d, reason: from getter */
        public final DurationTextInput getDurationTextInput() {
            return this.durationTextInput;
        }

        /* renamed from: e, reason: from getter */
        public final EstimateDisplaySection getEstimateDisplaySection() {
            return this.estimateDisplaySection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripCostEstimator)) {
                return false;
            }
            TripCostEstimator tripCostEstimator = (TripCostEstimator) other;
            return Intrinsics.m123810e(this.analyticsPayload, tripCostEstimator.analyticsPayload) && Intrinsics.m123810e(this.heading, tripCostEstimator.heading) && Intrinsics.m123810e(this.subHeading, tripCostEstimator.subHeading) && Intrinsics.m123810e(this.costEstimates, tripCostEstimator.costEstimates) && Intrinsics.m123810e(this.estimateDisplaySection, tripCostEstimator.estimateDisplaySection) && Intrinsics.m123810e(this.sourceTypeahead, tripCostEstimator.sourceTypeahead) && Intrinsics.m123810e(this.destinationTypeahead, tripCostEstimator.destinationTypeahead) && Intrinsics.m123810e(this.durationTextInput, tripCostEstimator.durationTextInput) && Intrinsics.m123810e(this.numDaysStepInput, tripCostEstimator.numDaysStepInput) && Intrinsics.m123810e(this.numRoomsStepInput, tripCostEstimator.numRoomsStepInput) && Intrinsics.m123810e(this.numTravelersStepInput, tripCostEstimator.numTravelersStepInput) && Intrinsics.m123810e(this.estimatorCTASection, tripCostEstimator.estimatorCTASection) && Intrinsics.m123810e(this.estimatorSheet, tripCostEstimator.estimatorSheet) && Intrinsics.m123810e(this.serverSideErrorDialog, tripCostEstimator.serverSideErrorDialog);
        }

        /* renamed from: f, reason: from getter */
        public final EstimatorCTASection getEstimatorCTASection() {
            return this.estimatorCTASection;
        }

        /* renamed from: g, reason: from getter */
        public final EstimatorSheet getEstimatorSheet() {
            return this.estimatorSheet;
        }

        /* renamed from: h, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        public int hashCode() {
            String str = this.analyticsPayload;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.heading;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subHeading;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            CostEstimates costEstimates = this.costEstimates;
            int iHashCode4 = (iHashCode3 + (costEstimates == null ? 0 : costEstimates.hashCode())) * 31;
            EstimateDisplaySection estimateDisplaySection = this.estimateDisplaySection;
            int iHashCode5 = (iHashCode4 + (estimateDisplaySection == null ? 0 : estimateDisplaySection.hashCode())) * 31;
            SourceTypeahead sourceTypeahead = this.sourceTypeahead;
            int iHashCode6 = (iHashCode5 + (sourceTypeahead == null ? 0 : sourceTypeahead.hashCode())) * 31;
            DestinationTypeahead destinationTypeahead = this.destinationTypeahead;
            int iHashCode7 = (iHashCode6 + (destinationTypeahead == null ? 0 : destinationTypeahead.hashCode())) * 31;
            DurationTextInput durationTextInput = this.durationTextInput;
            int iHashCode8 = (iHashCode7 + (durationTextInput == null ? 0 : durationTextInput.hashCode())) * 31;
            NumDaysStepInput numDaysStepInput = this.numDaysStepInput;
            int iHashCode9 = (iHashCode8 + (numDaysStepInput == null ? 0 : numDaysStepInput.hashCode())) * 31;
            NumRoomsStepInput numRoomsStepInput = this.numRoomsStepInput;
            int iHashCode10 = (iHashCode9 + (numRoomsStepInput == null ? 0 : numRoomsStepInput.hashCode())) * 31;
            NumTravelersStepInput numTravelersStepInput = this.numTravelersStepInput;
            int iHashCode11 = (iHashCode10 + (numTravelersStepInput == null ? 0 : numTravelersStepInput.hashCode())) * 31;
            EstimatorCTASection estimatorCTASection = this.estimatorCTASection;
            int iHashCode12 = (iHashCode11 + (estimatorCTASection == null ? 0 : estimatorCTASection.hashCode())) * 31;
            EstimatorSheet estimatorSheet = this.estimatorSheet;
            int iHashCode13 = (iHashCode12 + (estimatorSheet == null ? 0 : estimatorSheet.hashCode())) * 31;
            ServerSideErrorDialog serverSideErrorDialog = this.serverSideErrorDialog;
            return iHashCode13 + (serverSideErrorDialog != null ? serverSideErrorDialog.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final NumDaysStepInput getNumDaysStepInput() {
            return this.numDaysStepInput;
        }

        /* renamed from: j, reason: from getter */
        public final NumRoomsStepInput getNumRoomsStepInput() {
            return this.numRoomsStepInput;
        }

        /* renamed from: k, reason: from getter */
        public final NumTravelersStepInput getNumTravelersStepInput() {
            return this.numTravelersStepInput;
        }

        /* renamed from: l, reason: from getter */
        public final ServerSideErrorDialog getServerSideErrorDialog() {
            return this.serverSideErrorDialog;
        }

        /* renamed from: m, reason: from getter */
        public final SourceTypeahead getSourceTypeahead() {
            return this.sourceTypeahead;
        }

        /* renamed from: n, reason: from getter */
        public final String getSubHeading() {
            return this.subHeading;
        }

        @NotNull
        public String toString() {
            return "TripCostEstimator(analyticsPayload=" + this.analyticsPayload + ", heading=" + this.heading + ", subHeading=" + this.subHeading + ", costEstimates=" + this.costEstimates + ", estimateDisplaySection=" + this.estimateDisplaySection + ", sourceTypeahead=" + this.sourceTypeahead + ", destinationTypeahead=" + this.destinationTypeahead + ", durationTextInput=" + this.durationTextInput + ", numDaysStepInput=" + this.numDaysStepInput + ", numRoomsStepInput=" + this.numRoomsStepInput + ", numTravelersStepInput=" + this.numTravelersStepInput + ", estimatorCTASection=" + this.estimatorCTASection + ", estimatorSheet=" + this.estimatorSheet + ", serverSideErrorDialog=" + this.serverSideErrorDialog + ")";
        }
    }

    public DestinationTripCostEstimatorQuery(@NotNull ContextInput context, @NotNull CostEstimatorInput costEstimatorInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(costEstimatorInput, "costEstimatorInput");
        this.context = context;
        this.costEstimatorInput = costEstimatorInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C83357u1.f343787a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CostEstimatorInput getCostEstimatorInput() {
        return this.costEstimatorInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m252593a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTripCostEstimatorQuery)) {
            return false;
        }
        DestinationTripCostEstimatorQuery destinationTripCostEstimatorQuery = (DestinationTripCostEstimatorQuery) other;
        return Intrinsics.m123810e(this.context, destinationTripCostEstimatorQuery.context) && Intrinsics.m123810e(this.costEstimatorInput, destinationTripCostEstimatorQuery.costEstimatorInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.costEstimatorInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "00ae005d58d368fee4709766f6767add0ee3073dae3e8f06417618911548b8c9";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "destinationTripCostEstimator";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C40893j.f159149a.m122645a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C83269g2.f343560a.m262665a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DestinationTripCostEstimatorQuery(context=" + this.context + ", costEstimatorInput=" + this.costEstimatorInput + ")";
    }
}
