package eg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import gg.MishopUIPriceDetailViewFragment;
import gg.PackagesFlightsInformationResponse;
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
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.MishopUIPropertyContentPrimerInput;
import md0.MultiItemProductsInput;
import md0.ShoppedProductInput;
import md0.ShoppingContextInput;
import md0.i91;
import md0.v33;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p241fg.C27146j3;
import p241fg.C27216y2;
import p318ig.C34209d;
import p655uw.OneKeyStandardMessagingCard;
import p755xw.MishopUIText;
import qa.InterfaceC62145g;

/* compiled from: PackageDetailsQuery.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\f<LKNFIDHB>@9BÏ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\n\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\n\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010 J'\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0018H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b1\u0010 J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u00020\u00182\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\n8\u0006¢\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bD\u0010GR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\n8\u0006¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\n8\u0006¢\u0006\f\n\u0004\bK\u0010E\u001a\u0004\b@\u0010GR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bK\u0010 R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bL\u0010PR\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n8\u0006¢\u0006\f\n\u0004\bB\u0010E\u001a\u0004\bN\u0010GR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\n8\u0006¢\u0006\f\n\u0004\bF\u0010E\u001a\u0004\bQ\u0010GR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\n8\u0006¢\u0006\f\n\u0004\b>\u0010E\u001a\u0004\b<\u0010GR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\n8\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bH\u0010GR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\n8\u0006¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bI\u0010G¨\u0006S"}, m122960d2 = {"Leg/d;", "Lma/y0;", "Leg/d$b;", "Lmd0/u40;", "context", "", "Lmd0/ba3;", "shoppedProducts", "Lmd0/bc2;", "propertyContentPrimer", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/v21;", "flightsDetailComponentsCriteria", "", "multiItemPriceToken", "Lmd0/jd2;", "multiItemProductsInput", "multiItemSessionId", "", "isQuerySplitEnabled", "faresOnSearchResultsEnabled", "hideDetailsExpando", "includeFdlNode", "<init>", "(Lmd0/u40;Ljava/util/List;Lmd0/bc2;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lmd0/jd2;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/util/List;", "l", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bc2;", "j", "()Lmd0/bc2;", "d", "Lma/w0;", "k", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "m", "g", "h", "Ljava/lang/String;", "i", "Lmd0/jd2;", "()Lmd0/jd2;", "n", "o", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg.d, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PackageDetailsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShoppedProductInput> shoppedProducts;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final MishopUIPropertyContentPrimerInput propertyContentPrimer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multiItemPriceToken;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiItemProductsInput multiItemProductsInput;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> multiItemSessionId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isQuerySplitEnabled;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> faresOnSearchResultsEnabled;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> hideDetailsExpando;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeFdlNode;

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Leg/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m73311a() {
            return "query packageDetails($context: ContextInput!, $shoppedProducts: [ShoppedProductInput!]!, $propertyContentPrimer: MishopUIPropertyContentPrimerInput!, $queryState: FlightsQueryState, $flightsDetailCriteria: FlightsDetailCriteriaInput, $shoppingContext: ShoppingContextInput, $flightsDetailComponentsCriteria: FlightsDetailComponentsCriteriaInput, $multiItemPriceToken: String!, $multiItemProductsInput: MultiItemProductsInput!, $multiItemSessionId: String, $isQuerySplitEnabled: Boolean! = false , $faresOnSearchResultsEnabled: Boolean! = false , $hideDetailsExpando: Boolean! = false , $includeFdlNode: Boolean! = false ) { packageDetails(context: $context) { oneKeyBanner(multiItemPriceToken: $multiItemPriceToken, products: $multiItemProductsInput) @skip(if: $isQuerySplitEnabled) { __typename ...oneKeyStandardMessagingCard } priceDetails(shoppedProducts: $shoppedProducts, multiItemPriceToken: $multiItemPriceToken, sessionId: $multiItemSessionId) @skip(if: $isQuerySplitEnabled) { __typename ...mishopUIPriceDetailViewFragment } propertyContent(propertyContentPrimer: $propertyContentPrimer) @skip(if: $isQuerySplitEnabled) { __typename ... on MishopUIProduct { header { icon { id description token } primary { text } secondaries { __typename ...mishopUIText } } } } } flightsDetail(queryState: $queryState, context: $context, flightsDetailCriteria: $flightsDetailCriteria, flightsDetailComponentsCriteria: $flightsDetailComponentsCriteria, shoppingContext: $shoppingContext) { __typename ...packagesFlightsInformationResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment insurtechDialogTriggerAction on InsurTechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment insurtechExperienceDialogTrigger on InsurTechExperienceDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } clientAction { __typename ...insurtechDialogTriggerAction } insurtechDialogAction: dialogAction insurtechDialogId: dialogId disabled primary triggerType icon { __typename ...iconFragment } }  fragment oneKeyStandardMessagingCard on EGDSStandardMessagingCard { message heading graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { id description url } } rightIcon { __typename ...icon } links { text action { target resource { value } analytics { __typename ...clientSideAnalytics } } } buttons { __typename ... on UIPrimaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ... on UITertiaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ...insurtechExperienceDialogTrigger } background impressionTracking { __typename ...clientSideAnalytics } }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment groundTransfersNaturalKey on GroundTransfersNaturalKey { offerToken }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment FlightsResourceLinkActionFragment on FlightsResourceLinkAction { resource { __typename ...uri } }  fragment FlightsRedirectOrDialogFragment on FlightsRedirectOrDialog { nextPage { __typename ...uri } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment InsuranceCriteriaFragment on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId insuranceContinuationToken insuranceOfferToken } checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement jcidWithoutInsurance: jcid }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment flightsSearchCriteriaChangeAction on FlightsSearchCriteriaChangeAction { accessibility searchCriteria { __typename ...flightsJourneySearchCriteria } }  fragment flightsNavigateToDetailsAction on FlightsNavigateToDetails { __typename accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } jcid flightsDetailsStepIndicatorJcid: stepIndicatorJcid obid }  fragment flightsBoundNavigationAction on FlightsBoundNavigation { accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } mipt flightsBoundNavigationJcid: jcid stepIndicatorJcid }  fragment FlightsClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightsDialogCloseActionFragment on FlightsDialogCloseAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment CarNaturalKey on CarNaturalKey { offerToken }  fragment multiItemSelectProducts on MultiItemSelectProducts { analyticsList { __typename ...clientSideAnalytics } flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } multiItemPriceToken }  fragment ClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ...FlightsResourceLinkActionFragment ...FlightsRedirectOrDialogFragment ...FlightsSelectionActionFragment ...InsuranceCriteriaFragment ...flightsSearchCriteriaChangeAction ...flightsNavigateToDetailsAction ...flightsBoundNavigationAction ...FlightsClickActionFragment ...FlightsDialogCloseActionFragment ...multiItemSelectProducts }  fragment FlightsActionButtonFragment on FlightsActionButton { accessibility clientAction { __typename ...ClientActionFragment } disabled flightsButtonIconPosition: iconPosition icon { __typename ...icon } primary flightsButtonStyle: style width analytics { __typename ...clientSideAnalytics } }  fragment FlightsActionLinkFragment on FlightsActionLink { accessibility clientAction { __typename ...ClientActionFragment } disabled primary icon { __typename ...iconFragment } analytics { __typename ...clientSideAnalytics } flightsButtonIconPosition: iconPosition }  fragment FlightsDialogTriggerFragment on FlightsDialogTrigger { dialogAction dialogId dynamicDialogId trigger { __typename ...FlightsActionButtonFragment ...FlightsActionLinkFragment } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment flightsReturnToPreviousAction on FlightsReturnToPreviousAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment flightsResourceLinkAction on FlightsResourceLinkAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } target }  fragment flightsResourceRedirectAction on FlightsResourceRedirectAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } }  fragment flightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment FlightsExperienceActionButton on FlightsExperienceActionButton { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } clientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } ...flightsReturnToPreviousAction ...flightsResourceLinkAction ...flightsResourceRedirectAction ...flightsTriggerDialogOrSheetAction } disabled icon { __typename ...icon } iconPosition id primary style width }  fragment EGDSButtonFragment on EGDSButton { __typename ...FlightsDialogTriggerFragment ...FlightsActionButtonFragment ...FlightsExperienceActionButton }  fragment EGDSActionDialogFragment on EGDSActionDialog { __typename footer { __typename buttons { __typename ...EGDSButtonFragment } } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment EGDSDialogFragment on EGDSDialog { __typename closeAnalytics { __typename ...clientSideAnalytics } ...EGDSActionDialogFragment ...egdsFullScreenDialog }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment UIMessagingCardFragment on UIMessagingCard { primary secondaries graphic { __typename ...UIGraphicFragment } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment flightsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsStylizedText } text }  fragment EGDSElementFragment on EGDSElement { __typename ... on EGDSHeading { text headingType } ... on EGDSParagraph { text style } ...egdsStandardLink ...UIMessagingCardFragment ...FlightsActionButtonFragment ...FlightsDialogTriggerFragment ...egdsBulletedList ...flightsSpannableText ...FlightsActionLinkFragment }  fragment FlightsDialogFragment on FlightsDialog { dialog { __typename ...EGDSDialogFragment } content { __typename ...EGDSElementFragment } dialogId egcsDisplayAnalytics { event { __typename ...clickStreamEventFragment } payload } dynamicDialogId displayAnalytics { __typename ...clientSideAnalytics } }  fragment egdsText on EGDSText { text }  fragment additionalInformationPopoverTextSection on AdditionalInformationPopoverTextSection { text { __typename ...egdsText } }  fragment egdsPriceUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment additionalInformationPopoverListSection on AdditionalInformationPopoverListSection { content { __typename items { text } ...egdsPriceUnorderedList ...egdsOrderedList } }  fragment additionalInformationPopoverGridSection on AdditionalInformationPopoverGridSection { subSections { header { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } items { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } enrichedValue { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } } }  fragment additionalInformationPopoverSection on AdditionalInformationPopoverSection { __typename ...additionalInformationPopoverTextSection ...additionalInformationPopoverListSection ...additionalInformationPopoverGridSection }  fragment additionalInformationPopover on AdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } secondaries enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineHeading on PriceLineHeading { primary additionalInfo { __typename ...additionalInformationPopover } icon { __typename ...icon } size }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsStackedDialogFooter on EGDSStackedDialogFooter { buttons { __typename ...egdsButton } }  fragment egdsDialogFooter on EGDSDialogFooter { __typename ...egdsStackedDialogFooter }  fragment pricePresentationAdditionalInformationDialog on PricePresentationAdditionalInformationDialog { closeAnalytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } footer { __typename ...egdsDialogFooter } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment pricePresentationAdditionalInformation on PricePresentationAdditionalInformation { __typename ...pricePresentationAdditionalInformationDialog }  fragment packagePriceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformation } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment priceLineBadge on PriceLineBadge { badge { __typename accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } }  fragment packageInlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...packagePriceLineText } }  fragment packagePricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...packagePriceLineText ...priceLineBadge ...packageInlinePriceLineText }  fragment packagePricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...packagePricePresentationLineItemMessage } secondaryMessages { __typename ...packagePricePresentationLineItemMessage } }  fragment packagePricePresentationLineItem on PricePresentationLineItem { name { __typename ...packagePricePresentationLineItemEntry } enrichedValue { __typename ...packagePricePresentationLineItemEntry } }  fragment packagePricePresentationSubSection on PricePresentationSubSection { header { __typename ...packagePricePresentationLineItem } items { __typename ...packagePricePresentationLineItem } }  fragment packagePricePresentationSection on PricePresentationSection { header { __typename ...packagePricePresentationLineItem } subSections { __typename ...packagePricePresentationSubSection } }  fragment packagePricePresentationFooter on PricePresentationFooter { header messages { __typename ...packagePricePresentationLineItemMessage } }  fragment pricePresentationTitle on PricePresentationTitle { primary }  fragment packagePricePresentation on PricePresentation { header { primary } sections { __typename ...packagePricePresentationSection } footer { __typename ...packagePricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment mishopUIText on MishopUIText { text theme weight }  fragment mishopUIDialogTrigger on MishopUIDialogTrigger { __typename ... on MishopUIDialogAutoOpenTrigger { analytics { __typename ...clientSideAnalytics } dialogName } ... on MishopUIDialogLinkTrigger { analytics { __typename ...clientSideAnalytics } dialogName icon { __typename ...icon } label } ... on MishopUIDialogPriceLockupTrigger { analytics { __typename ...clientSideAnalytics } dialogName priceLockup { accessiblePrice accessibleStrikeThroughDialogTrigger strikeThroughPrice } } }  fragment mishopUIFullscreenDialog on MishopUIFullscreenDialog { closeAnalytics { __typename ...clientSideAnalytics } content { elements { __typename ... on MishopUIPricePresentation { pricePresentation { __typename ...packagePricePresentation } } ... on MishopUIStrikeThroughPriceDisclaimer { text { __typename ...mishopUIText } } } } fillViewport toolbar { iconLabel title } trigger { __typename ...mishopUIDialogTrigger } }  fragment mishopUINonFullscreenDialog on MishopUINonFullscreenDialog { closeAnalytics { __typename ...clientSideAnalytics } content { elements { __typename ... on MishopUIStrikeThroughPriceDisclaimer { text { __typename ...mishopUIText } messageItems } } } footer { buttons { analytics { __typename ...clientSideAnalytics } text type } stacked } trigger { __typename ...mishopUIDialogTrigger } }  fragment mishopUIInstallmentPlan on MishopUIInstallmentPlan { totalPrice }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment homeMultiItemShoppingAction on HomeMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment retryMultiItemShoppingAction on RetryMultiItemShoppingAction { shoppingContext { __typename ...shoppingContext } }  fragment mishopUIButton on MishopUIButton { accessibility action { __typename ...homeMultiItemShoppingAction ...retryMultiItemShoppingAction } analytics { __typename ...clientSideAnalytics } }  fragment packageUISelectPackageButton on PackageUISelectPackageButton { __typename ...mishopUIButton label }  fragment mishopUIExternalLinkButton on MishopUIExternalLinkButton { __typename ...mishopUIButton label }  fragment mishopUIEmptyStateErrorElement on MishopUIEmptyStateErrorElement { action { __typename ...packageUISelectPackageButton ...mishopUIExternalLinkButton } icon { __typename ...icon } primary { text } secondaries { __typename ...mishopUIText } }  fragment mishopUIPriceDetailViewFragment on MishopUIPriceDetailView { __typename ... on MishopUIPriceDetailViewSuccess { checkoutButtonPrimer { accessibility clickAnalytics { __typename ...clientSideAnalytics } errorAnalytics { __typename ...clientSideAnalytics } products { flights { __typename ...FlightNaturalKey } properties { __typename ...PropertyNaturalKey } groundTransfers { __typename ...groundTransfersNaturalKey } activities { offerToken productToken } } responseOptions text totalPrice { __typename ...money } checkoutOptions { type value } } flightsAncillaryAlertDialogList { __typename ...FlightsDialogFragment } pricePresentationAndSummary { pricePresentationDialog { __typename ...mishopUIFullscreenDialog } priceSummary { accessibility displayPrice { __typename ...mishopUIText } title { __typename ...mishopUIText } strikeThroughPriceDialog { __typename ...mishopUINonFullscreenDialog } } } installmentPlan { __typename ...mishopUIInstallmentPlan } reassuranceCard { __typename ...egdsStandardMessagingCard } } ... on MishopUIPriceDetailViewFailure { content { __typename ...mishopUIEmptyStateErrorElement } } }  fragment FlightsAnalytics on FlightsAnalytics { referrerId linkName }  fragment FlightsToggle on FlightsToggle { expandActionable { accessibilityMessage action analytics { __typename ...FlightsAnalytics } icon { __typename ...icon } } collapseActionable { accessibilityMessage action analytics { __typename ...FlightsAnalytics } icon { __typename ...icon } } }  fragment flightsTextSection on FlightsTextSection { displayAction { __typename ...FlightsToggle } messages { completeText } }  fragment FlightsAction on FlightsAction { displayAnalytics { __typename ...FlightsAnalytics } accessibilityMessage analyticsList { __typename ...FlightsAnalytics } displayAction flightsDetailCriteria { journeyContinuationId } journeySearchCriteria { __typename ...flightsJourneySearchCriteria } type displayType stepIndicator { journeyContinuationId } shoppingContext { __typename ...shoppingContext } relativeURI { relativePath value __typename } }  fragment flightsPlacardFields on FlightsPlacard { heading message onViewedAnalytics { __typename ...FlightsAnalytics } actions { __typename ...FlightsAction } backgroundTheme onViewedAnalyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment FlightsMoreInfoLinkFragment on FlightsMoreInfoLink { text { text } sheet { __typename ... on FlightsExpandableBottomSheet { title content { __typename ...egdsParagraph } collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } } } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment flightsPlacard on FlightsPlacard { __typename ...flightsPlacardFields ... on FlightsIconPlacard { icon { id } headingWithMoreInfo { __typename ...FlightsMoreInfoLinkFragment } placardHeading { text } } ... on FlightsImagePlacard { image { url } } ... on FlightsMarkPlacard { mark { id } } ... on FlightsBadgePlacard { badge { __typename ...egdsStandardBadge } headingWithMoreInfo { __typename ...FlightsMoreInfoLinkFragment } } }  fragment pricePresentationAdditionalInformationPopover on PricePresentationAdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformationPopover ...pricePresentationAdditionalInformationDialog } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment inlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...priceLineText } }  fragment pricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...priceLineText ...priceLineBadge ...inlinePriceLineText }  fragment pricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...pricePresentationLineItemMessage } secondaryMessages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationLineItem on PricePresentationLineItem { name { __typename ...pricePresentationLineItemEntry } enrichedValue { __typename ...pricePresentationLineItemEntry } }  fragment pricePresentationSubSection on PricePresentationSubSection { header { __typename ...pricePresentationLineItem } items { __typename ...pricePresentationLineItem } }  fragment pricePresentationSection on PricePresentationSection { header { __typename ...pricePresentationLineItem } subSections { __typename ...pricePresentationSubSection } }  fragment pricePresentationFooter on PricePresentationFooter { header messages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentation on PricePresentation { header { primary } sections { __typename ...pricePresentationSection } footer { __typename ...pricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment standardMessagingCard on EGDSStandardMessagingCard { __typename heading message impressionTracking { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } links { __typename ...egdsStandardLink } rightIcon { __typename ...icon } }  fragment flightsEgdsStylizedText on EGDSStylizedText { accessibility size text theme weight decorative __typename }  fragment FlightsEnrichedMessageItemFragment on FlightsEnrichedMessageItem { __typename leadingGraphic { __typename ...UIGraphicFragment } value { __typename ...flightsEgdsStylizedText } }  fragment EGClickstreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalytics on FlightsClickStreamAnalytics { event { __typename ...EGClickstreamEvent } payload }  fragment FlightsPricingDisclaimerFragment on FlightsPricingDisclaimer { accessibilityDialogTrigger actionDialog { __typename ...EGDSActionDialogFragment } content dialogId graphicAlignment triggerAnalytics { __typename ...FlightsClickStreamAnalytics } }  fragment FlightsPriceMessageItemFragment on FlightsPriceMessageItem { __typename disclaimer { __typename ...FlightsPricingDisclaimerFragment } price { __typename ...flightsEgdsStylizedText } }  fragment FlightsPriceDisplayElementFragment on FlightsPriceDisplayElement { __typename ... on FlightsEnrichedMessageItem { __typename ...FlightsEnrichedMessageItemFragment } ... on FlightsPriceMessageItem { __typename ...FlightsPriceMessageItemFragment } }  fragment FlightsPriceRowFragment on FlightsPriceRow { elements { __typename ...FlightsPriceDisplayElementFragment } }  fragment FlightsPriceDisplayFragment on FlightsPriceDisplay { alignment rows { __typename ...FlightsPriceRowFragment } }  fragment eGUisMicroMessage on EGUisMicroMessage { messageContent schemaName }  fragment clientSideAnalyticsList on ClientSideAnalytics { eventType referrerId linkName uisPrimeMessages { __typename ...eGUisMicroMessage } }  fragment FlightsPriceSummary on FlightsPriceSummary { __typename ... on FlightsLoadedPriceSummary { __typename title viewPriceSummary { __typename ...FlightsAction } pricePresentation { __typename ...pricePresentation } dismiss { analytics { __typename ...FlightsAnalytics } } tripTotalDetails { tripTotal { label price roundedPrice } ratesCurrencyMessage } flightsAncillaryAlertDialogList { __typename ...FlightsDialogFragment } signInMessagingCard { __typename ...standardMessagingCard } bannerMessage { __typename ...pricePresentationLineItem } breakdown { title { __typename label price } entries { __typename label price details { action { displayText } breakdown { title entries { label price } action { displayAction } error { message } } } } } totals { entries { __typename label price } } tripTotalPriceDisplay { __typename ...FlightsPriceDisplayFragment } disclaimers displayAnalytics { __typename ...clientSideAnalytics } responseMetric { name value } } buttonAction { displayAction relativeURI { value relativePath } clientSideAnalyticsList { __typename ...clientSideAnalyticsList } } }  fragment dialogIillustration on Illustration { description illustrationUrl: url }  fragment dialogHeading on EGDSHeading { text headingType __typename }  fragment dialogParagraph on EGDSParagraph { text style __typename }  fragment textStandardListItem on EGDSTextStandardListItem { text __typename }  fragment textListItem on EGDSTextListItem { __typename ...textStandardListItem }  fragment dialogBulletedList on EGDSBulletedList { listItems { __typename ...textListItem } __typename }  fragment priceDropProtectionDialogContent on EGDSElement { __typename ...dialogIillustration ...dialogHeading ...dialogParagraph ...dialogBulletedList ...egdsStandardLink ...FlightsDialogTriggerFragment }  fragment priceDropProtectionDialog on FlightsDialog { dialog { __typename ...EGDSDialogFragment } content { __typename ...priceDropProtectionDialogContent } footer { __typename ...FlightsDialogTriggerFragment ...egdsStandardLink } dialogId displayAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsMessagingCard on FlightsMessagingCard { __typename cardContent { __typename ...standardMessagingCard } displayAnalytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment flightsJourneyDetailsSection on FlightsJourneyDetailsSection { __typename amenities { __typename ...egdsGraphicText } decorator details { __typename ...egdsTextWrapper } graphic { __typename ...UIGraphicFragment } badge { badge { __typename ...egdsBadge } link { __typename ...egdsStandardLink } } messageList { __typename ...egdsStylizedText } }  fragment flightsJourneyDetailsInformation on FlightsJourneyDetailsInformation { expando { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expanded expandAnalytics { __typename ...clientSideAnalytics } expandedLabel __typename } expandoContent { __typename ...flightsJourneyDetailsSection } __typename }  fragment flightsJourneyHeaderInformation on FlightsJourneyHeaderInformation { headerInformation { __typename ...egdsTextWrapper } journeyHeaderInformation { badges { __typename ...egdsBadge } textContent { text } } displayAnalytics { __typename ...clientSideAnalytics } }  fragment flightsJourneyWithDetails on FlightsJourneyWithDetails { details { __typename ...egdsTextWrapper } footnotes { __typename ...egdsTextWrapper } header subheader }  fragment FareActionFragment on FareAction { downgradeDialog { __typename ...FlightsDialogFragment } dialogTrigger { __typename ...FlightsDialogTriggerFragment } action { __typename ...FlightsActionButtonFragment } states }  fragment flightsCategorizedListItem on FlightsCategorizedListItem { displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } primary { __typename ...flightsSpannableText } secondaryContent { __typename ...flightsSpannableText } secondary tertiary tertiaryContent { __typename ...flightsEgdsStylizedText } __typename }  fragment flightsCategorizedListSection on FlightsCategorizedListSection { accessibilityMessage additionalInfo category heading footnote items { __typename ...flightsCategorizedListItem } __typename }  fragment egdsExpandoLinkFragment on EGDSExpandoLink { collapseAnalytics { __typename ...clientSideAnalytics } collapsedAccessibilityText collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } collapseAnalytics { __typename ...clientSideAnalytics } expanded expandedAccessibilityText expandedLabel }  fragment flightsExpandableCategorizedListSection on FlightsExpandableCategorizedListSection { expando { __typename ...egdsExpandoLinkFragment } expandoContent { __typename ...flightsCategorizedListSection } __typename }  fragment flightsCategorizedList on FlightsCategorizedList { sections { __typename ...flightsCategorizedListSection } expandableSection { __typename ...flightsExpandableCategorizedListSection } __typename }  fragment egdsPriceLockup on EGDSPriceLockup { leadingCaption lockupPrice lockupFormattedPoints strikeThroughPrice accessibilityPrice accessibilityStrikeThroughDialogTrigger priceSubtextFirst priceSubtextBold priceSubtextStandard isPointsFirst isStrikeThroughFirst }  fragment farePricing on FarePricing { priceDisplay { __typename ...FlightsPriceDisplayFragment } priceLockup { __typename ...egdsPriceLockup } states }  fragment fareHeading on FareHeading { badge { __typename ...egdsBadge } farePricing { __typename ...farePricing } }  fragment FlightsSwitchToggle on FlightsSwitchToggle { checked checkedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } checkedLabel clientAction { __typename ...ClientActionFragment } enabled label uncheckedAccessibilityLabel uncheckedAnalytics { __typename ...clientSideAnalytics } uncheckedLabel }  fragment PriceMatchPromiseContentSection on ToggleableCardContentSection { infoTrigger { __typename ...FlightsDialogTriggerFragment } price description switchToggle { __typename ...FlightsSwitchToggle } attachSwitchToggle { __typename ...FlightsSwitchToggle } infoDialogTrigger { __typename ...insurtechExperienceDialogTrigger } }  fragment PriceMatchPromiseHeadingSection on ToggleableCardHeadingSection { price badge { __typename ...egdsLoyaltyBadge } graphic { __typename ...UIGraphicFragment } title }  fragment priceMatchPromiseToggleCard on PriceMatchPromiseToggleableCard { contentSection { __typename ...PriceMatchPromiseContentSection } headingSection { __typename ...PriceMatchPromiseHeadingSection } onDisplayAnalytics { __typename ...clientSideAnalytics } priceMatchPromiseState }  fragment farePriceMatchPromisePresentation on FarePriceMatchPromisePresentation { cards { __typename ...priceMatchPromiseToggleCard } priceMatchPromiseState }  fragment flightsFareInformationCard on FareInformationCard { action { __typename ...FareActionFragment } amenities { __typename ...flightsCategorizedList } fareDetails { __typename ...egdsTextWrapper } featuredHeader isSponsored heading { __typename ...fareHeading } highlighted isPopularFare priceMatchPromise { __typename ...farePriceMatchPromisePresentation } state __typename scrollAnalytics { __typename ...clientSideAnalytics } amenityHighlight @include(if: $faresOnSearchResultsEnabled) accessibilityMessage @include(if: $faresOnSearchResultsEnabled) journeyDetails @include(if: $faresOnSearchResultsEnabled) { __typename ...flightsJourneyWithDetails } collapsedStateScrollAnalytics { __typename ...clientSideAnalytics } collapseAnalytics { __typename ...clientSideAnalytics } }  fragment flightsFaresScrollAnalytics on FlightsFaresScrollAnalytics { scrollDown { __typename ...clientSideAnalytics } scrollDownButtonClick { __typename ...clientSideAnalytics } scrollLeft { __typename ...clientSideAnalytics } scrollRight { __typename ...clientSideAnalytics } scrollUp { __typename ...clientSideAnalytics } }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment flightsFaresInformation on FlightsFaresInformation { currentDisplayAnalytics: displayAnalytics { __typename ...clientSideAnalytics } fares { __typename ...flightsFareInformationCard } heading scrollAnalytics { __typename ...clientSideAnalytics } subheading totalFareCount faresScrollDirection faresScrollAnalytics { __typename ...flightsFaresScrollAnalytics } revealFaresToggle @include(if: $faresOnSearchResultsEnabled) { __typename ...egdsExpandoPeekFragment } accessibility @include(if: $faresOnSearchResultsEnabled) }  fragment textWrapper on TextWrapper { accessibilityMessage text { __typename ...egdsTextWrapper } }  fragment flightsDetailsAndFaresSection on FlightsDetailsAndFaresSection { __typename ...FlightsMessagingCard ...flightsJourneyDetailsInformation @skip(if: $hideDetailsExpando) ...flightsJourneyHeaderInformation ...flightsJourneyWithDetails ...flightsFaresInformation ...textWrapper }  fragment flightsDetailsAndFaresContent on FlightsDetailsAndFaresContent { dialogId dynamicDialogId nestedDialogs { __typename ...FlightsDialogFragment } priceMatchPromiseNestedDialogs { __typename ...priceDropProtectionDialog } sections { __typename ...flightsDetailsAndFaresSection } displayAnalytics { __typename ...uisPrimeClientSideAnalytics } }  fragment FlightsDetailEGDSDialogToolbar on EGDSDialogToolbar { closeText title subTitle { __typename ...egdsPlainText } }  fragment FlightsDetailEGDSFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...FlightsDetailEGDSDialogToolbar } }  fragment flightsDetailsAndFaresDialog on FlightsDialog { dialog { __typename ... on EGDSDialog { __typename ...FlightsDetailEGDSFullScreenDialog } } dialogId displayAnalytics { __typename ...clientSideAnalytics } dynamicDialogId }  fragment flightsDetailsAndFaresDialogSheet on FlightsDialogSheet { dialog { __typename ...flightsDetailsAndFaresDialog } }  fragment flightsDetailsAndFaresFooter on FlightsDetailsAndFaresFooter { action { __typename ...FlightsActionButtonFragment } priceDisplay { __typename ...FlightsPriceDisplayFragment } priceLockup { __typename ...egdsPriceLockup } }  fragment clientSideIncludeUisPrimeMessage on ClientSideAnalytics { __typename ...clientSideAnalytics uisPrimeMessages { messageContent schemaName } }  fragment dnfTriggerClientAction on FlightsClientAction { analyticsList { __typename ...clientSideIncludeUisPrimeMessage } }  fragment dnfTriggerFlightsActionButton on FlightsActionButton { clientAction { __typename ...dnfTriggerClientAction } }  fragment dnfTriggerFlightsActionLink on FlightsActionLink { clientAction { __typename ...dnfTriggerClientAction } accessibility primary analytics { __typename ...clientSideAnalytics } }  fragment dnfFlightsDialogTriggerType on FlightsDialogTriggerType { __typename ...dnfTriggerFlightsActionButton ...dnfTriggerFlightsActionLink }  fragment egdsBasicTab on EGDSBasicTab { tabId label accessibility clickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTabs on EGDSBasicTabs { selectedTabId tabs { __typename ...egdsBasicTab } }  fragment flightsDetailsAndFaresPresentation on FlightsDetailsAndFaresPresentation { flightsDetailsAndFares: content { __typename ...flightsDetailsAndFaresContent } flightsFaresWrapper { __typename ...flightsDetailsAndFaresDialogSheet } footer { __typename ...flightsDetailsAndFaresFooter } trigger { __typename ... on FlightsDialogTrigger { dialogId dynamicDialogId trigger { __typename ...dnfFlightsDialogTriggerType } } } preloadedInfo { header journeyDate durationAndStops } airlineTabs { __typename ...egdsBasicTabs } sideSheetInformationText { __typename ...textWrapper } }  fragment FlightsClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } eventType urls }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment FlightsIconAndLabelFragment on FlightsIconAndLabel { theme displayAnalyticsList { __typename ...FlightsClientSideAnalyticsFragment } accessibility icon { __typename ...icon } label subLabel subText { __typename ...EGDSStylizedTextFragment } }  fragment FlightsJourneyHeaders on FlightsJourneyHeaders { __typename heading flightsJourneySubheading headingAccessibilityMessage flightsJourneySubheadingImage { __typename url } flightsJourneySubheadingMark { description url { value __typename } size __typename } journeyDurationAndStopsSubheading { __typename accessibilityMessage size text theme } }  fragment IconSearch on Icon { __typename description id size withBackground theme title }  fragment EGDSStandardMessagingCardFragment on EGDSStandardMessagingCard { egdsElementId graphic { __typename ...UIGraphicFragment } heading impressionTracking { __typename ...clientSideAnalytics } links { action { accessibility analytics { linkName referrerId } resource { value } target } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text } message rightIcon { __typename ...IconSearch } }  fragment FlightsIconAndLabel on FlightsIconAndLabel { icon { __typename ...icon } label subLabel accessibility theme displayAnalytics { __typename ...FlightsAnalytics } displayAnalyticsList { __typename ...clientSideAnalytics } value }  fragment FlightsJourneyAmenities on FlightsJourneyAmenities { accessibilityMessage amenities { __typename ...FlightsIconAndLabel } analytics { __typename ...FlightsAnalytics } }  fragment FlightsJourneyAmenitiesWithLabel on FlightsJourneyAmenitiesWithLabel { label rules { __typename ...FlightsJourneyAmenities } }  fragment FlightsPhraseItems on FlightsPhrasePart { __typename ... on FlightsPhraseTextNode { __typename styles text } ... on FlightsPhraseLinkNode { __typename styles link text } }  fragment BaggageInformation on FlightsBaggageInformation { label bagFeesMoreInfo { items { __typename ...FlightsPhraseItems } } details { baggageDetail detail topic } }  fragment FlightsPMPJourneyFareFragment on FlightsPMPJourneyFare { priceMatchPromiseToggleCard { __typename ...priceMatchPromiseToggleCard } priceDisplay { __typename ...FlightsPriceDisplayFragment } priceLockupWithPMP { __typename ...egdsPriceLockup } selectFareActionWithPMP { __typename ...FlightsAction } }  fragment FlightsFareChoiceInformation on FlightsFareChoiceInformation { heading { longMessage } message tripTypePerTraveler displayAnalytics { __typename ...FlightsAnalytics } fares { __typename name accessibilityMessage identifier upsellOfferToken selected cabinClass cabinClassAndBookingCodes badges { graphic { __typename ...UIGraphicFragment } accessibility text theme } selectFareAction { __typename ...FlightsAction } fareScrollAnalytics { __typename ...FlightsAnalytics } totalPrice chooseFareAction { __typename ...FlightsAction } collapsedRules { amenities { icon { id } label accessibility } } expandedRules { label rules { amenities { icon { id } label accessibility } } } amenityHierarchyRules { __typename ...FlightsJourneyAmenitiesWithLabel } formattedMainPrice { completeText } formattedPrice { completeText } showMoreAmenitiesToggle { __typename ...FlightsToggle } baggageFeesInformation { __typename ...BaggageInformation } recommendation { text type } changeCancellationMessages { heading messages { completeText items { text } } displayAction { __typename ...FlightsToggle } displayAnalytics { __typename ...FlightsAnalytics } onViewedAnalytics { __typename ...FlightsAnalytics } } multiItemPriceToken packageOfferId flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } ...FlightsPMPJourneyFareFragment } dialogs { __typename ...FlightsDialogFragment } priceMatchPromiseDialogs { __typename ...priceDropProtectionDialog } }  fragment FareJourneySummaryFragment on FareSummary { title message detailsAndFares { __typename ...flightsDetailsAndFaresPresentation } upsellNudgingFeatureEnabled flightsFareNudgeMessage { __typename ...FlightsIconAndLabelFragment } additionalDetails { __typename ...flightsCategorizedList } details { __typename displayAction accessibilityMessage analyticsList { __typename ...FlightsAnalytics } displayAnalytics { __typename ...FlightsAnalytics } } flightsSelectedJourneyAvailableFaresInformation { openAccessibility flightsJourneyHeaders { __typename ...FlightsJourneyHeaders } signInMessagingCard { __typename ...EGDSStandardMessagingCardFragment } fareChoiceInformation { __typename ...FlightsFareChoiceInformation } } }  fragment FlightsJourneySummaryLabelAndValueFragment on FlightsLabelAndValue { label accessibilityMessage value __typename }  fragment FlightsChangeAndCancellationFeesFragment on FlightsChangeAndCancellationFees { heading changeAndCancellationDetails { __typename ...FlightsJourneySummaryLabelAndValueFragment } displayAnalytics { __typename ...FlightsAnalytics } __typename }  fragment FareDetailsFragment on FareDetails { fareSummary { __typename ...FareJourneySummaryFragment } changeAndCancellationFees { __typename ...FlightsChangeAndCancellationFeesFragment } defaultBaggageInformation { __typename ...BaggageInformation } }  fragment FlightsStandardBadgeFragment on EGDSBadge { accessibility text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment FlightsStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text disabled egdsElementId }  fragment flightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility egcsAnalytics { __typename ...FlightsClickStreamAnalytics } resource { value } target }  fragment FlightExperienceActionLinkFragment on FlightsExperienceActionLink { accessibility primary disabled egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalytics } icon { __typename ...iconFragment } iconPosition clientAction { __typename ...flightResourceLinkActionFragment } }  fragment FlightsLabelAndLinkFragment on FlightsLabelAndLink { label { __typename ...egdsSpannableText } linkInfo { __typename ...FlightExperienceActionLinkFragment } }  fragment JourneyConnectionFragment on FlightsConnectionInformation { flightsConnection { airlineInfo aircraftModel cabinClassAndBookingCode duration flightInfoLinks { __typename ...FlightsLabelAndLinkFragment } journeyAmenities { __typename ...FlightsJourneyAmenities } flightInfoLinks { __typename ...FlightsLabelAndLinkFragment } connectionDeparture { icon { __typename ...icon } overnightMessage titleAndAccessibilityMessage { text accessibilityMessage } subtitle } connectionArrival { icon { __typename ...icon } overnightMessage titleAndAccessibilityMessage { text accessibilityMessage } subtitle } } }  fragment FlightsJourneySectionsFragment on JourneyPart { connectionAdditionalInformation { durationAndStop nextFlightOriginAirport } flightsConnectionInformation { __typename ...JourneyConnectionFragment } }  fragment FlightDetailsTriggerDialogOrSheetActionFragment on FlightsTriggerDialogOrSheetAction { analyticsList { __typename ...clientSideAnalytics } }  fragment flightsExperienceActionLinkFragment on FlightsExperienceActionLink { __typename accessibility primary clientAction { __typename ...FlightDetailsTriggerDialogOrSheetActionFragment } }  fragment flightsExperienceDialogTriggerFragment on FlightsExperienceDialogTrigger { dynamicDialogId trigger { __typename ...flightsExperienceActionLinkFragment } }  fragment FlightDetailsDialogFragment on FlightsDialog { dialog { __typename ...egdsFullScreenDialog } }  fragment FlightJourneyDetailsFragment on FlightsJourneyDetails { badge { badge { __typename ...FlightsStandardBadgeFragment } link { __typename ...FlightsStandardLinkFragment } } journeyAmenities { __typename ...FlightsIconAndLabelFragment } journeyParts { __typename ...FlightsJourneySectionsFragment } trigger @include(if: $includeFdlNode) { __typename ...flightsExperienceDialogTriggerFragment } dialog @include(if: $includeFdlNode) { __typename ...FlightDetailsDialogFragment } }  fragment FlightsJourneySummaryJourneyInformationFragment on FlightsDetailedJourneyInformation { displayAnalytics { __typename ...FlightsClientSideAnalyticsFragment } badges { __typename ...FlightsStandardBadgeFragment } details @skip(if: $includeFdlNode) { __typename ...FlightsToggle } flightJourneyDetails { __typename ...FlightJourneyDetailsFragment } link { __typename ...FlightsStandardLinkFragment } }  fragment flightsMessageAndAccessibility on FlightsMessageAndAccessibility { accessibilityMessage text }  fragment flightsJourneySummary on FlightsJourneySummary { __typename heading { __typename ...flightsMessageAndAccessibility } basicFlightDetails { __typename ...flightsMessageAndAccessibility } differentDayArrival { __typename ...flightsMessageAndAccessibility } ... on FlightsBargainJourneySummary { arrivalDayInformation formattedPrice { completeText items { styles text } } totalPrice tripTypePerTraveler } }  fragment flightsStandardFareSelectedJourneyDetails on FlightsStandardFareSelectedJourneyDetails { fareDetails { __typename ...FareDetailsFragment } flightsJourneyInformation { __typename ...FlightsJourneySummaryJourneyInformationFragment } changeFlight { __typename ...FlightsAction } changeFare { __typename ...FlightsAction accessibilityActionMessage { onCompletion usage } clientSideAnalyticsList { __typename ...clientSideAnalyticsList } } changeFlightDialog { actions { __typename ...FlightsAction } message displayedAnalytics { __typename ...FlightsAnalytics } } flightsJourneyPolicies { __typename ...flightsTextSection } badges { __typename ...egdsBadge } journeyHighlights { flightsJourneyHeaders { __typename ...FlightsJourneyHeaders } flightsJourneySummary { __typename ...flightsJourneySummary } } onViewedAnalyticsList { __typename ...clientSideAnalyticsList } upsellFareUpdatedMessage { __typename ... on TextWrapper { accessibilityMessage text { text } } } }  fragment flightsBargainFareSelectedJourneyDetails on FlightsBargainFareSelectedJourneyDetails { changeFlight { __typename ...FlightsAction } journeyHighlights { flightsJourneyHeaders { __typename ...FlightsJourneyHeaders } flightsJourneySummary { __typename ...flightsJourneySummary } } flightsJourneyPolicies { __typename ...flightsTextSection } onViewedAnalyticsList { __typename ...clientSideAnalyticsList } }  fragment FlightsNoFlightsFoundActionButtonFragment on FlightsExperienceActionButton { primary style clientAction { analyticsList { __typename ...clientSideAnalytics } } }  fragment FlightsNoFlightsFoundWithAirportMessaging on FlightsNoFlightsFoundMessaging { icon { id description } message title actions: action { __typename ...FlightsNoFlightsFoundActionButtonFragment } }  fragment FlightsErrorMessagingPresentationFields on FlightsErrorMessagingPresentation { title message icon { id } }  fragment FlightsActionableErrorMessaging on FlightsActionableErrorMessaging { title message icon { id } action { __typename ...FlightsAction } }  fragment FlightsNoFlightsFoundWithFilterMessaging on FlightsNoFlightsFoundWithFilterMessaging { clearFiltersAction { __typename ...FlightsAction } }  fragment FlightsErrorInfoMessagingPresentationFragment on FlightsInfoMessagingPresentation { title message icon { id } }  fragment FlightsNoFlightsFoundMessaging on FlightsNoFlightsFoundMessaging { actions: action { __typename ...FlightsExperienceActionButton } displayAnalytics { __typename ...clientSideAnalytics } egcsDisplayAnalytics { event { __typename ...clickStreamEventFragment } payload } icon { id } message title }  fragment ErrorMessaging on FlightsErrorMessagingPresentation { __typename ...FlightsNoFlightsFoundWithAirportMessaging ...FlightsErrorMessagingPresentationFields ...FlightsActionableErrorMessaging ...FlightsNoFlightsFoundWithFilterMessaging ...FlightsErrorInfoMessagingPresentationFragment ...FlightsNoFlightsFoundMessaging }  fragment flightsAirlineAmenityGroup on FlightsAirlineAmenityGroup { headerText amenities { icon { id } label subLabel accessibility } }  fragment egdsFlightsMessagingCard on EGDSStandardMessagingCard { message heading graphic { __typename ...UIGraphicFragment } buttons { __typename ...FlightsDialogTriggerFragment ...insurtechExperienceDialogTrigger } }  fragment priceDropProtectionPresentation on PriceDropProtectionPresentation { __typename ... on PriceMatchPromiseToggleableCard { contentSection { __typename ...PriceMatchPromiseContentSection } headingSection { __typename ...PriceMatchPromiseHeadingSection } onDisplayAnalytics { __typename ...clientSideAnalytics } } ... on FlightsMessagingCard { cardContent { __typename ...egdsFlightsMessagingCard } displayAnalytics { __typename ...clientSideAnalytics } } }  fragment packagesFlightsInformationResponse on FlightsInformationResponse { pageTitle @skip(if: $isQuerySplitEnabled) { title { shortMessage } } brandPolicies @skip(if: $isQuerySplitEnabled) { __typename ...flightsTextSection } banners { __typename ...flightsPlacard } messagingCards { __typename ...flightsPlacard } priceSummary @skip(if: $isQuerySplitEnabled) { __typename ...FlightsPriceSummary } flightsSelectedJourneyDetails @skip(if: $isQuerySplitEnabled) { __typename ...flightsStandardFareSelectedJourneyDetails ...flightsBargainFareSelectedJourneyDetails } freeCancellation { __typename ...flightsPlacard } separateTicketBanner { __typename ...flightsPlacard } serverErrorMessaging @skip(if: $isQuerySplitEnabled) { __typename ...ErrorMessaging } hygieneAmenitiesPresentation @skip(if: $isQuerySplitEnabled) { airlineAmenityGroups { __typename ...flightsAirlineAmenityGroup } disclaimerMessage amenitiesAction { __typename ...flightsTextSection } } flightsInformationPriceMatchPromise @skip(if: $isQuerySplitEnabled) { placementCard { __typename ...priceDropProtectionPresentation } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Leg/d$b;", "Lma/y0$a;", "Leg/d$h;", "packageDetails", "Leg/d$c;", "flightsDetail", "<init>", "(Leg/d$h;Leg/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Leg/d$h;", "b", "()Leg/d$h;", "e", "Leg/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Leg/d$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageDetails packageDetails;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetail flightsDetail;

        public Data(@NotNull PackageDetails packageDetails, @NotNull FlightsDetail flightsDetail) {
            Intrinsics.checkNotNullParameter(packageDetails, "packageDetails");
            Intrinsics.checkNotNullParameter(flightsDetail, "flightsDetail");
            this.packageDetails = packageDetails;
            this.flightsDetail = flightsDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetail getFlightsDetail() {
            return this.flightsDetail;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PackageDetails getPackageDetails() {
            return this.packageDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.packageDetails, data.packageDetails) && Intrinsics.m123810e(this.flightsDetail, data.flightsDetail);
        }

        public int hashCode() {
            return (this.packageDetails.hashCode() * 31) + this.flightsDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(packageDetails=" + this.packageDetails + ", flightsDetail=" + this.flightsDetail + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/d$c;", "", "", "__typename", "Lgg/y;", "packagesFlightsInformationResponse", "<init>", "(Ljava/lang/String;Lgg/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/y;", "()Lgg/y;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$c, reason: from toString */
    public static final /* data */ class FlightsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackagesFlightsInformationResponse packagesFlightsInformationResponse;

        public FlightsDetail(@NotNull String __typename, @NotNull PackagesFlightsInformationResponse packagesFlightsInformationResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packagesFlightsInformationResponse, "packagesFlightsInformationResponse");
            this.__typename = __typename;
            this.packagesFlightsInformationResponse = packagesFlightsInformationResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackagesFlightsInformationResponse getPackagesFlightsInformationResponse() {
            return this.packagesFlightsInformationResponse;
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
            if (!(other instanceof FlightsDetail)) {
                return false;
            }
            FlightsDetail flightsDetail = (FlightsDetail) other;
            return Intrinsics.m123810e(this.__typename, flightsDetail.__typename) && Intrinsics.m123810e(this.packagesFlightsInformationResponse, flightsDetail.packagesFlightsInformationResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packagesFlightsInformationResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetail(__typename=" + this.__typename + ", packagesFlightsInformationResponse=" + this.packagesFlightsInformationResponse + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Leg/d$d;", "", "Leg/d$e;", IconElement.JSON_PROPERTY_ICON, "Leg/d$j;", "primary", "", "Leg/d$l;", "secondaries", "<init>", "(Leg/d$e;Leg/d$j;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/d$e;", "()Leg/d$e;", "b", "Leg/d$j;", "()Leg/d$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$d, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary> secondaries;

        public Header(Icon icon, @NotNull Primary primary, @NotNull List<Secondary> secondaries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.icon = icon;
            this.primary = primary;
            this.secondaries = secondaries;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: c */
        public final List<Secondary> m73318c() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.icon, header.icon) && Intrinsics.m123810e(this.primary, header.primary) && Intrinsics.m123810e(this.secondaries, header.secondaries);
        }

        public int hashCode() {
            Icon icon = this.icon;
            return ((((icon == null ? 0 : icon.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(icon=" + this.icon + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Leg/d$e;", "", "", "id", "description", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$e, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public Icon(@NotNull String id4, @NotNull String description, @NotNull String token) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.description = description;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.description, icon.description) && Intrinsics.m123810e(this.token, icon.token);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.description.hashCode()) * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ", description=" + this.description + ", token=" + this.token + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Leg/d$f;", "", "Leg/d$d;", "header", "<init>", "(Leg/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/d$d;", "()Leg/d$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$f, reason: from toString */
    public static final /* data */ class OnMishopUIProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header header;

        public OnMishopUIProduct(@NotNull Header header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMishopUIProduct) && Intrinsics.m123810e(this.header, ((OnMishopUIProduct) other).header);
        }

        public int hashCode() {
            return this.header.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIProduct(header=" + this.header + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/d$g;", "", "", "__typename", "Luw/z0;", "oneKeyStandardMessagingCard", "<init>", "(Ljava/lang/String;Luw/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luw/z0;", "()Luw/z0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$g, reason: from toString */
    public static final /* data */ class OneKeyBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyStandardMessagingCard oneKeyStandardMessagingCard;

        public OneKeyBanner(@NotNull String __typename, @NotNull OneKeyStandardMessagingCard oneKeyStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyStandardMessagingCard, "oneKeyStandardMessagingCard");
            this.__typename = __typename;
            this.oneKeyStandardMessagingCard = oneKeyStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyStandardMessagingCard getOneKeyStandardMessagingCard() {
            return this.oneKeyStandardMessagingCard;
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
            if (!(other instanceof OneKeyBanner)) {
                return false;
            }
            OneKeyBanner oneKeyBanner = (OneKeyBanner) other;
            return Intrinsics.m123810e(this.__typename, oneKeyBanner.__typename) && Intrinsics.m123810e(this.oneKeyStandardMessagingCard, oneKeyBanner.oneKeyStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyBanner(__typename=" + this.__typename + ", oneKeyStandardMessagingCard=" + this.oneKeyStandardMessagingCard + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Leg/d$h;", "", "Leg/d$g;", "oneKeyBanner", "Leg/d$i;", "priceDetails", "Leg/d$k;", "propertyContent", "<init>", "(Leg/d$g;Leg/d$i;Leg/d$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leg/d$g;", "()Leg/d$g;", "b", "Leg/d$i;", "()Leg/d$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Leg/d$k;", "()Leg/d$k;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$h, reason: from toString */
    public static final /* data */ class PackageDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final OneKeyBanner oneKeyBanner;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PriceDetails priceDetails;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PropertyContent propertyContent;

        public PackageDetails(OneKeyBanner oneKeyBanner, PriceDetails priceDetails, PropertyContent propertyContent) {
            this.oneKeyBanner = oneKeyBanner;
            this.priceDetails = priceDetails;
            this.propertyContent = propertyContent;
        }

        /* renamed from: a, reason: from getter */
        public final OneKeyBanner getOneKeyBanner() {
            return this.oneKeyBanner;
        }

        /* renamed from: b, reason: from getter */
        public final PriceDetails getPriceDetails() {
            return this.priceDetails;
        }

        /* renamed from: c, reason: from getter */
        public final PropertyContent getPropertyContent() {
            return this.propertyContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageDetails)) {
                return false;
            }
            PackageDetails packageDetails = (PackageDetails) other;
            return Intrinsics.m123810e(this.oneKeyBanner, packageDetails.oneKeyBanner) && Intrinsics.m123810e(this.priceDetails, packageDetails.priceDetails) && Intrinsics.m123810e(this.propertyContent, packageDetails.propertyContent);
        }

        public int hashCode() {
            OneKeyBanner oneKeyBanner = this.oneKeyBanner;
            int iHashCode = (oneKeyBanner == null ? 0 : oneKeyBanner.hashCode()) * 31;
            PriceDetails priceDetails = this.priceDetails;
            int iHashCode2 = (iHashCode + (priceDetails == null ? 0 : priceDetails.hashCode())) * 31;
            PropertyContent propertyContent = this.propertyContent;
            return iHashCode2 + (propertyContent != null ? propertyContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PackageDetails(oneKeyBanner=" + this.oneKeyBanner + ", priceDetails=" + this.priceDetails + ", propertyContent=" + this.propertyContent + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/d$i;", "", "", "__typename", "Lgg/a;", "mishopUIPriceDetailViewFragment", "<init>", "(Ljava/lang/String;Lgg/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/a;", "()Lgg/a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$i, reason: from toString */
    public static final /* data */ class PriceDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIPriceDetailViewFragment mishopUIPriceDetailViewFragment;

        public PriceDetails(@NotNull String __typename, @NotNull MishopUIPriceDetailViewFragment mishopUIPriceDetailViewFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIPriceDetailViewFragment, "mishopUIPriceDetailViewFragment");
            this.__typename = __typename;
            this.mishopUIPriceDetailViewFragment = mishopUIPriceDetailViewFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIPriceDetailViewFragment getMishopUIPriceDetailViewFragment() {
            return this.mishopUIPriceDetailViewFragment;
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
            if (!(other instanceof PriceDetails)) {
                return false;
            }
            PriceDetails priceDetails = (PriceDetails) other;
            return Intrinsics.m123810e(this.__typename, priceDetails.__typename) && Intrinsics.m123810e(this.mishopUIPriceDetailViewFragment, priceDetails.mishopUIPriceDetailViewFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIPriceDetailViewFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDetails(__typename=" + this.__typename + ", mishopUIPriceDetailViewFragment=" + this.mishopUIPriceDetailViewFragment + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Leg/d$j;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$j, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Primary(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Primary) && Intrinsics.m123810e(this.text, ((Primary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(text=" + this.text + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/d$k;", "", "", "__typename", "Leg/d$f;", "onMishopUIProduct", "<init>", "(Ljava/lang/String;Leg/d$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Leg/d$f;", "()Leg/d$f;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$k, reason: from toString */
    public static final /* data */ class PropertyContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMishopUIProduct onMishopUIProduct;

        public PropertyContent(@NotNull String __typename, @NotNull OnMishopUIProduct onMishopUIProduct) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMishopUIProduct, "onMishopUIProduct");
            this.__typename = __typename;
            this.onMishopUIProduct = onMishopUIProduct;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMishopUIProduct getOnMishopUIProduct() {
            return this.onMishopUIProduct;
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
            if (!(other instanceof PropertyContent)) {
                return false;
            }
            PropertyContent propertyContent = (PropertyContent) other;
            return Intrinsics.m123810e(this.__typename, propertyContent.__typename) && Intrinsics.m123810e(this.onMishopUIProduct, propertyContent.onMishopUIProduct);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMishopUIProduct.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyContent(__typename=" + this.__typename + ", onMishopUIProduct=" + this.onMishopUIProduct + ")";
        }
    }

    /* compiled from: PackageDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/d$l;", "", "", "__typename", "Lxw/h2;", "mishopUIText", "<init>", "(Ljava/lang/String;Lxw/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/h2;", "()Lxw/h2;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.d$l, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIText mishopUIText;

        public Secondary(@NotNull String __typename, @NotNull MishopUIText mishopUIText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIText, "mishopUIText");
            this.__typename = __typename;
            this.mishopUIText = mishopUIText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIText getMishopUIText() {
            return this.mishopUIText;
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
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.mishopUIText, secondary.mishopUIText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", mishopUIText=" + this.mishopUIText + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackageDetailsQuery(@NotNull ContextInput context, @NotNull List<ShoppedProductInput> shoppedProducts, @NotNull MishopUIPropertyContentPrimerInput propertyContentPrimer, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull String multiItemPriceToken, @NotNull MultiItemProductsInput multiItemProductsInput, @NotNull AbstractC46506w0<String> multiItemSessionId, @NotNull AbstractC46506w0<Boolean> isQuerySplitEnabled, @NotNull AbstractC46506w0<Boolean> faresOnSearchResultsEnabled, @NotNull AbstractC46506w0<Boolean> hideDetailsExpando, @NotNull AbstractC46506w0<Boolean> includeFdlNode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppedProducts, "shoppedProducts");
        Intrinsics.checkNotNullParameter(propertyContentPrimer, "propertyContentPrimer");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(multiItemProductsInput, "multiItemProductsInput");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(isQuerySplitEnabled, "isQuerySplitEnabled");
        Intrinsics.checkNotNullParameter(faresOnSearchResultsEnabled, "faresOnSearchResultsEnabled");
        Intrinsics.checkNotNullParameter(hideDetailsExpando, "hideDetailsExpando");
        Intrinsics.checkNotNullParameter(includeFdlNode, "includeFdlNode");
        this.context = context;
        this.shoppedProducts = shoppedProducts;
        this.propertyContentPrimer = propertyContentPrimer;
        this.queryState = queryState;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.shoppingContext = shoppingContext;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.multiItemPriceToken = multiItemPriceToken;
        this.multiItemProductsInput = multiItemProductsInput;
        this.multiItemSessionId = multiItemSessionId;
        this.isQuerySplitEnabled = isQuerySplitEnabled;
        this.faresOnSearchResultsEnabled = faresOnSearchResultsEnabled;
        this.hideDetailsExpando = hideDetailsExpando;
        this.includeFdlNode = includeFdlNode;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C27216y2.f99610a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m73298b() {
        return this.faresOnSearchResultsEnabled;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m73299c() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m73300d() {
        return this.flightsDetailCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m73311a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m73301e() {
        return this.hideDetailsExpando;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDetailsQuery)) {
            return false;
        }
        PackageDetailsQuery packageDetailsQuery = (PackageDetailsQuery) other;
        return Intrinsics.m123810e(this.context, packageDetailsQuery.context) && Intrinsics.m123810e(this.shoppedProducts, packageDetailsQuery.shoppedProducts) && Intrinsics.m123810e(this.propertyContentPrimer, packageDetailsQuery.propertyContentPrimer) && Intrinsics.m123810e(this.queryState, packageDetailsQuery.queryState) && Intrinsics.m123810e(this.flightsDetailCriteria, packageDetailsQuery.flightsDetailCriteria) && Intrinsics.m123810e(this.shoppingContext, packageDetailsQuery.shoppingContext) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, packageDetailsQuery.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.multiItemPriceToken, packageDetailsQuery.multiItemPriceToken) && Intrinsics.m123810e(this.multiItemProductsInput, packageDetailsQuery.multiItemProductsInput) && Intrinsics.m123810e(this.multiItemSessionId, packageDetailsQuery.multiItemSessionId) && Intrinsics.m123810e(this.isQuerySplitEnabled, packageDetailsQuery.isQuerySplitEnabled) && Intrinsics.m123810e(this.faresOnSearchResultsEnabled, packageDetailsQuery.faresOnSearchResultsEnabled) && Intrinsics.m123810e(this.hideDetailsExpando, packageDetailsQuery.hideDetailsExpando) && Intrinsics.m123810e(this.includeFdlNode, packageDetailsQuery.includeFdlNode);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m73302f() {
        return this.includeFdlNode;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final MultiItemProductsInput getMultiItemProductsInput() {
        return this.multiItemProductsInput;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.context.hashCode() * 31) + this.shoppedProducts.hashCode()) * 31) + this.propertyContentPrimer.hashCode()) * 31) + this.queryState.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.multiItemPriceToken.hashCode()) * 31) + this.multiItemProductsInput.hashCode()) * 31) + this.multiItemSessionId.hashCode()) * 31) + this.isQuerySplitEnabled.hashCode()) * 31) + this.faresOnSearchResultsEnabled.hashCode()) * 31) + this.hideDetailsExpando.hashCode()) * 31) + this.includeFdlNode.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m73305i() {
        return this.multiItemSessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4f679e00907589c47a1aa5fabe9add53cceb07f0a33a526cd9096a1184450572";
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final MishopUIPropertyContentPrimerInput getPropertyContentPrimer() {
        return this.propertyContentPrimer;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<i91> m73307k() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: l */
    public final List<ShoppedProductInput> m73308l() {
        return this.shoppedProducts;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<ShoppingContextInput> m73309m() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<Boolean> m73310n() {
        return this.isQuerySplitEnabled;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "packageDetails";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C34209d.f130005a.m101927a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C27146j3.f99477a.m80546a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PackageDetailsQuery(context=" + this.context + ", shoppedProducts=" + this.shoppedProducts + ", propertyContentPrimer=" + this.propertyContentPrimer + ", queryState=" + this.queryState + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", shoppingContext=" + this.shoppingContext + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", multiItemPriceToken=" + this.multiItemPriceToken + ", multiItemProductsInput=" + this.multiItemProductsInput + ", multiItemSessionId=" + this.multiItemSessionId + ", isQuerySplitEnabled=" + this.isQuerySplitEnabled + ", faresOnSearchResultsEnabled=" + this.faresOnSearchResultsEnabled + ", hideDetailsExpando=" + this.hideDetailsExpando + ", includeFdlNode=" + this.includeFdlNode + ")";
    }

    public /* synthetic */ PackageDetailsQuery(ContextInput contextInput, List list, MishopUIPropertyContentPrimerInput mishopUIPropertyContentPrimerInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, String str, MultiItemProductsInput multiItemProductsInput, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, list, mishopUIPropertyContentPrimerInput, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, str, multiItemProductsInput, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09);
    }
}
