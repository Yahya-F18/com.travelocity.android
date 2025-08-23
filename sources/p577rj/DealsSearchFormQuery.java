package p577rj;

import ck.DealsShoppingProductJoinListContainer;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DealsShoppingCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p319ih.DealErrorResponse;
import p672vj.C77831a;
import qa.InterfaceC62145g;
import sj.C68784b;
import sj.C68791i;
import tj.DealsLink;
import tj.DealsShoppingProductContentSectionGroupContainer;

/* compiled from: DealsSearchFormQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\t+,-.(/01%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00062"}, m122960d2 = {"Lrj/a;", "Lma/y0;", "Lrj/a$c;", "Lmd0/u40;", "context", "Lmd0/pd0;", "dealsShoppingCriteria", "<init>", "(Lmd0/u40;Lmd0/pd0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/pd0;", "()Lmd0/pd0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "h", "g", "i", PhoneLaunchActivity.TAG, "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DealsSearchFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsShoppingCriteriaInput dealsShoppingCriteria;

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrj/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m204845a() {
            return "query dealsSearchFormQuery($context: ContextInput!, $dealsShoppingCriteria: DealsShoppingCriteriaInput!) { dealsGroup(context: $context, dealsShoppingCriteria: $dealsShoppingCriteria) { dealsSearchInfo { searchData { contentContainers { __typename ...dealsShoppingProductContentSectionGroupContainer } links { __typename ...dealsLink } shoppingJoinListContainer { __typename ...dealsShoppingProductJoinListContainer } } errorResponse { __typename ...dealErrorResponse } } } }  fragment shoppingActionTrigger on ShoppingActionTrigger { accessibility actionId triggerType }  fragment dealsShoppingButton on ShoppingButton { __typename actions { __typename ...shoppingActionTrigger } primary accessibility }  fragment dealsShoppingProductFormAction on ShoppingProductFormAction { __typename ... on ShoppingButton { __typename ...dealsShoppingButton } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment TypeaheadInfoFragment on TypeaheadInfo { client isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType regionId typeaheadFeatures emptyResultsPlaceholder }  fragment OpenTypeaheadActionFragment on OpenTypeaheadAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } info { __typename ...TypeaheadInfoFragment } }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment icon on Icon { id description size token theme title spotLight }  fragment EGDSMinLengthInputValidationFragment on EGDSMinLengthInputValidation { errorMessage minLength }  fragment EGDSMaxLengthInputValidationFragment on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment EGDSErrorSummaryFragment on EGDSErrorSummary { egdsElementId goToErrorLinkText goToFirstErrorLinkText heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } }  fragment EGDSTravelersInputValidationFragment on EGDSTravelersInputValidation { type maxCount errorMessage errorSummary { __typename ...EGDSErrorSummaryFragment } infantsInSeatPerAdult minAgeToHoldInfant }  fragment EGDSRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment EGDSSameValueInputValidationFragment on EGDSSameValueInputValidation { errorMessage }  fragment EGDSRangeInputValidationFragment on EGDSRangeInputValidation { min max errorMessage }  fragment EGDSInputValidationFragment on EGDSInputValidation { __typename ...EGDSMinLengthInputValidationFragment ...EGDSMaxLengthInputValidationFragment ...EGDSTravelersInputValidationFragment ...EGDSRequiredInputValidationFragment ...EGDSSameValueInputValidationFragment ...EGDSRangeInputValidationFragment }  fragment egdsSearchFormSelectedLocation on EGDSSearchFormSelectedLocation { text value }  fragment coordinates on Coordinates { latitude longitude }  fragment egdsSearchFormLocationField on EGDSSearchFormLocationField { action { __typename ...OpenTypeaheadActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } changeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } closeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } regionId value multiLocations { __typename ...egdsSearchFormSelectedLocation } debounceRate airportCode coordinates { __typename ...coordinates } pinnedPropertyId }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelerStepInputFragment on EGDSTravelerStepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText decreaseTextTemplate { __typename ...egdsLocalizedText } egdsElementId increaseAnalytics { __typename ...clientSideAnalytics } increaseText increaseTextTemplate { __typename ...egdsLocalizedText } key label max min step subLabel value }  fragment EGDSBasicOptionFragment on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelerChildAgeSelectFragment on EGDSTravelerChildAgeSelect { disabled errorMessage label options { __typename ...EGDSBasicOptionFragment } labelTemplate { __typename ...egdsBasicLocalizedText } }  fragment EGDSTravelerChildrenFragment on EGDSTravelerChildren { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerInfantFragment on EGDSTravelerInfant { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerSelectorRoomFragment on EGDSTravelerSelectorRoom { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } label { __typename ...egdsLocalizedText } removeRoomButton { __typename ...egdsButton } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSRoomsTravelerSelectorFragment on EGDSRoomsTravelerSelector { title doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } addAnotherRoomButton { __typename ...egdsButton } egdsElementId maxRoomCount rooms { __typename ...EGDSTravelerSelectorRoomFragment } validations { __typename ...EGDSInputValidationFragment } }  fragment EGDSBasicCheckBoxFragment on EGDSBasicCheckBox { description enabled errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelersFragment on EGDSTravelers { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } pets { __typename ...EGDSBasicCheckBoxFragment } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSBasicTravelerSelectorFragment on EGDSBasicTravelerSelector { doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } title subTitles travelers { __typename ...EGDSTravelersFragment } egdsElementId validations { __typename ...EGDSInputValidationFragment } }  fragment EGDSOpenTravelerSelectorActionFragment on EGDSOpenTravelerSelectorAction { analytics { __typename ...clientSideAnalytics } travelerSelector { __typename ...EGDSRoomsTravelerSelectorFragment ...EGDSBasicTravelerSelectorFragment } }  fragment searchToolsCompositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } models { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment searchToolsEgdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...searchToolsCompositeLocalizedTextModel } template text }  fragment searchToolsEgdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...searchToolsEgdsCompositeLocalizedText }  fragment egdsSearchFormTravelersField on EGDSSearchFormTravelersField { action { __typename ...EGDSOpenTravelerSelectorActionFragment } travelSelectorElementId: egdsElementId errorMessage instructions travelSelectorLabel: label labelTemplate { __typename ...searchToolsEgdsLocalizedText } leftIcon { __typename ...icon } placeholder required readOnly rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } value }  fragment dealsShoppingProductFormInputElement on ShoppingProductFormInputElement { __typename ...egdsSearchFormLocationField ...egdsSearchFormTravelersField }  fragment dealsShoppingProductForm on ShoppingProductForm { action { __typename ...dealsShoppingProductFormAction } analytics { __typename ...uisPrimeClientSideAnalytics } formInput { __typename ...dealsShoppingProductFormInputElement } }  fragment dealsShoppingProductContentSectionGroupContent on ShoppingProductContentSectionGroupContent { __typename ... on ShoppingProductForm { __typename ...dealsShoppingProductForm } }  fragment dealsShoppingProductContentSectionGroupContainer on ShoppingProductContentSectionGroupContainer { contentId content { __typename ...dealsShoppingProductContentSectionGroupContent } }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment dealsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } accessibility }  fragment dealsText on DealsText { __typename ... on EGDSGraphicText { __typename ...dealsGraphicText } }  fragment dealsLink on DealsLink { actionId text { __typename ...dealsText } onClickAnalytics { __typename ...clientSideAnalytics } }  fragment dealsShoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment dealsShoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename ... on HttpURI { value relativePath } } }  fragment dealsShoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } } }  fragment dealsShoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...dealsShoppingOverlay } }  fragment dealsShoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...dealsShoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...dealsShoppingNavigateToURI } } overlays { __typename ...dealsShoppingOverlayContainer } }  fragment egdsParagraph on EGDSParagraph { text style }  fragment dealErrorResponse on ShoppingDealsErrorResponse { description { __typename ...egdsParagraph } displayAnalytics { __typename ...clientSideAnalytics } recoveryButton { __typename ...dealsShoppingButton } errorType errorStateId graphic { __typename ...UIGraphicFragment } graphics { __typename ...UIGraphicFragment } heading { text } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrj/a$b;", "", "", "__typename", "Ltj/k;", "dealsShoppingProductContentSectionGroupContainer", "<init>", "(Ljava/lang/String;Ltj/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltj/k;", "()Ltj/k;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$b, reason: from toString */
    public static final /* data */ class ContentContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsShoppingProductContentSectionGroupContainer dealsShoppingProductContentSectionGroupContainer;

        public ContentContainer(@NotNull String __typename, @NotNull DealsShoppingProductContentSectionGroupContainer dealsShoppingProductContentSectionGroupContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsShoppingProductContentSectionGroupContainer, "dealsShoppingProductContentSectionGroupContainer");
            this.__typename = __typename;
            this.dealsShoppingProductContentSectionGroupContainer = dealsShoppingProductContentSectionGroupContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsShoppingProductContentSectionGroupContainer getDealsShoppingProductContentSectionGroupContainer() {
            return this.dealsShoppingProductContentSectionGroupContainer;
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
            if (!(other instanceof ContentContainer)) {
                return false;
            }
            ContentContainer contentContainer = (ContentContainer) other;
            return Intrinsics.m123810e(this.__typename, contentContainer.__typename) && Intrinsics.m123810e(this.dealsShoppingProductContentSectionGroupContainer, contentContainer.dealsShoppingProductContentSectionGroupContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsShoppingProductContentSectionGroupContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentContainer(__typename=" + this.__typename + ", dealsShoppingProductContentSectionGroupContainer=" + this.dealsShoppingProductContentSectionGroupContainer + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrj/a$c;", "Lma/y0$a;", "Lrj/a$d;", "dealsGroup", "<init>", "(Lrj/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrj/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrj/a$d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DealsGroup dealsGroup;

        public Data(DealsGroup dealsGroup) {
            this.dealsGroup = dealsGroup;
        }

        /* renamed from: a, reason: from getter */
        public final DealsGroup getDealsGroup() {
            return this.dealsGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.dealsGroup, ((Data) other).dealsGroup);
        }

        public int hashCode() {
            DealsGroup dealsGroup = this.dealsGroup;
            if (dealsGroup == null) {
                return 0;
            }
            return dealsGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(dealsGroup=" + this.dealsGroup + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrj/a$d;", "", "Lrj/a$e;", "dealsSearchInfo", "<init>", "(Lrj/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrj/a$e;", "()Lrj/a$e;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$d, reason: from toString */
    public static final /* data */ class DealsGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsSearchInfo dealsSearchInfo;

        public DealsGroup(@NotNull DealsSearchInfo dealsSearchInfo) {
            Intrinsics.checkNotNullParameter(dealsSearchInfo, "dealsSearchInfo");
            this.dealsSearchInfo = dealsSearchInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsSearchInfo getDealsSearchInfo() {
            return this.dealsSearchInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DealsGroup) && Intrinsics.m123810e(this.dealsSearchInfo, ((DealsGroup) other).dealsSearchInfo);
        }

        public int hashCode() {
            return this.dealsSearchInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsGroup(dealsSearchInfo=" + this.dealsSearchInfo + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrj/a$e;", "", "Lrj/a$h;", "searchData", "Lrj/a$f;", "errorResponse", "<init>", "(Lrj/a$h;Lrj/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrj/a$h;", "b", "()Lrj/a$h;", "Lrj/a$f;", "()Lrj/a$f;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$e, reason: from toString */
    public static final /* data */ class DealsSearchInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SearchData searchData;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ErrorResponse errorResponse;

        public DealsSearchInfo(SearchData searchData, ErrorResponse errorResponse) {
            this.searchData = searchData;
            this.errorResponse = errorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final ErrorResponse getErrorResponse() {
            return this.errorResponse;
        }

        /* renamed from: b, reason: from getter */
        public final SearchData getSearchData() {
            return this.searchData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DealsSearchInfo)) {
                return false;
            }
            DealsSearchInfo dealsSearchInfo = (DealsSearchInfo) other;
            return Intrinsics.m123810e(this.searchData, dealsSearchInfo.searchData) && Intrinsics.m123810e(this.errorResponse, dealsSearchInfo.errorResponse);
        }

        public int hashCode() {
            SearchData searchData = this.searchData;
            int iHashCode = (searchData == null ? 0 : searchData.hashCode()) * 31;
            ErrorResponse errorResponse = this.errorResponse;
            return iHashCode + (errorResponse != null ? errorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DealsSearchInfo(searchData=" + this.searchData + ", errorResponse=" + this.errorResponse + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrj/a$f;", "", "", "__typename", "Lih/e;", "dealErrorResponse", "<init>", "(Ljava/lang/String;Lih/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lih/e;", "()Lih/e;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$f, reason: from toString */
    public static final /* data */ class ErrorResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DealErrorResponse dealErrorResponse;

        public ErrorResponse(@NotNull String __typename, DealErrorResponse dealErrorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dealErrorResponse = dealErrorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final DealErrorResponse getDealErrorResponse() {
            return this.dealErrorResponse;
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
            if (!(other instanceof ErrorResponse)) {
                return false;
            }
            ErrorResponse errorResponse = (ErrorResponse) other;
            return Intrinsics.m123810e(this.__typename, errorResponse.__typename) && Intrinsics.m123810e(this.dealErrorResponse, errorResponse.dealErrorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DealErrorResponse dealErrorResponse = this.dealErrorResponse;
            return iHashCode + (dealErrorResponse == null ? 0 : dealErrorResponse.hashCode());
        }

        @NotNull
        public String toString() {
            return "ErrorResponse(__typename=" + this.__typename + ", dealErrorResponse=" + this.dealErrorResponse + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrj/a$g;", "", "", "__typename", "Ltj/d;", "dealsLink", "<init>", "(Ljava/lang/String;Ltj/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltj/d;", "()Ltj/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$g, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsLink dealsLink;

        public Link(@NotNull String __typename, @NotNull DealsLink dealsLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsLink, "dealsLink");
            this.__typename = __typename;
            this.dealsLink = dealsLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsLink getDealsLink() {
            return this.dealsLink;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.dealsLink, link.dealsLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", dealsLink=" + this.dealsLink + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lrj/a$h;", "", "", "Lrj/a$b;", "contentContainers", "Lrj/a$g;", OTUXParamsKeys.OT_UX_LINKS, "Lrj/a$i;", "shoppingJoinListContainer", "<init>", "(Ljava/util/List;Ljava/util/List;Lrj/a$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrj/a$i;", "()Lrj/a$i;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$h, reason: from toString */
    public static final /* data */ class SearchData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ContentContainer> contentContainers;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Link> links;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingJoinListContainer shoppingJoinListContainer;

        public SearchData(@NotNull List<ContentContainer> contentContainers, @NotNull List<Link> links, @NotNull ShoppingJoinListContainer shoppingJoinListContainer) {
            Intrinsics.checkNotNullParameter(contentContainers, "contentContainers");
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(shoppingJoinListContainer, "shoppingJoinListContainer");
            this.contentContainers = contentContainers;
            this.links = links;
            this.shoppingJoinListContainer = shoppingJoinListContainer;
        }

        @NotNull
        /* renamed from: a */
        public final List<ContentContainer> m204856a() {
            return this.contentContainers;
        }

        @NotNull
        /* renamed from: b */
        public final List<Link> m204857b() {
            return this.links;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ShoppingJoinListContainer getShoppingJoinListContainer() {
            return this.shoppingJoinListContainer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchData)) {
                return false;
            }
            SearchData searchData = (SearchData) other;
            return Intrinsics.m123810e(this.contentContainers, searchData.contentContainers) && Intrinsics.m123810e(this.links, searchData.links) && Intrinsics.m123810e(this.shoppingJoinListContainer, searchData.shoppingJoinListContainer);
        }

        public int hashCode() {
            return (((this.contentContainers.hashCode() * 31) + this.links.hashCode()) * 31) + this.shoppingJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchData(contentContainers=" + this.contentContainers + ", links=" + this.links + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ")";
        }
    }

    /* compiled from: DealsSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrj/a$i;", "", "", "__typename", "Lck/p;", "dealsShoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lck/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lck/p;", "()Lck/p;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj.a$i, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsShoppingProductJoinListContainer dealsShoppingProductJoinListContainer;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull DealsShoppingProductJoinListContainer dealsShoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsShoppingProductJoinListContainer, "dealsShoppingProductJoinListContainer");
            this.__typename = __typename;
            this.dealsShoppingProductJoinListContainer = dealsShoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsShoppingProductJoinListContainer getDealsShoppingProductJoinListContainer() {
            return this.dealsShoppingProductJoinListContainer;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.dealsShoppingProductJoinListContainer, shoppingJoinListContainer.dealsShoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsShoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", dealsShoppingProductJoinListContainer=" + this.dealsShoppingProductJoinListContainer + ")";
        }
    }

    public DealsSearchFormQuery(@NotNull ContextInput context, @NotNull DealsShoppingCriteriaInput dealsShoppingCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dealsShoppingCriteria, "dealsShoppingCriteria");
        this.context = context;
        this.dealsShoppingCriteria = dealsShoppingCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68784b.f275692a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealsShoppingCriteriaInput getDealsShoppingCriteria() {
        return this.dealsShoppingCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m204845a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsSearchFormQuery)) {
            return false;
        }
        DealsSearchFormQuery dealsSearchFormQuery = (DealsSearchFormQuery) other;
        return Intrinsics.m123810e(this.context, dealsSearchFormQuery.context) && Intrinsics.m123810e(this.dealsShoppingCriteria, dealsSearchFormQuery.dealsShoppingCriteria);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.dealsShoppingCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "558d861a21152be7f40b62058cdd0112fe29f0014b16c1f3de0d638bd6410864";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "dealsSearchFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C77831a.f318849a.m244734a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68791i.f275706a.m215005a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DealsSearchFormQuery(context=" + this.context + ", dealsShoppingCriteria=" + this.dealsShoppingCriteria + ")";
    }
}
