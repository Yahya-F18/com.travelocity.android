package cr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import er.FlightsAncillaryDetailsDialogFragment;
import er.FlightsAncillarySelectFragment;
import er.FlightsBaggageAncillaryFooterFragment;
import er.FlightsBaggageAvailableFlightLegSelectionFragment;
import er.FlightsJourneyBaggageSelectionFailureFragment;
import gr.C30585b;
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
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.i91;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p186dr.C22989j;
import p186dr.C22999t;
import p714wr.FlightsDialogSheetFragment;
import qa.InterfaceC62145g;

/* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000e45*6,3789:;<=0B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b3\u00102¨\u0006>"}, m122960d2 = {"Lcr/b;", "Lma/y0;", "Lcr/b$e;", "Lmd0/u40;", "context", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Lmd0/b01;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/b01;", "()Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", PhoneLaunchActivity.TAG, "l", "k", "i", "n", "j", "m", "g", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cr.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BaggageAncillaryDetailsLoadedQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f70525f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAncillaryCriteriaInput ancillaryCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$a;", "", "", "__typename", "Lcr/b$l;", "onFlightsBaggageAncillaryDetailsLoaded", "<init>", "(Ljava/lang/String;Lcr/b$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcr/b$l;", "()Lcr/b$l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$a, reason: from toString */
    public static final /* data */ class BaggageDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded;

        public BaggageDetails(@NotNull String __typename, OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsBaggageAncillaryDetailsLoaded = onFlightsBaggageAncillaryDetailsLoaded;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsBaggageAncillaryDetailsLoaded getOnFlightsBaggageAncillaryDetailsLoaded() {
            return this.onFlightsBaggageAncillaryDetailsLoaded;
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
            if (!(other instanceof BaggageDetails)) {
                return false;
            }
            BaggageDetails baggageDetails = (BaggageDetails) other;
            return Intrinsics.m123810e(this.__typename, baggageDetails.__typename) && Intrinsics.m123810e(this.onFlightsBaggageAncillaryDetailsLoaded, baggageDetails.onFlightsBaggageAncillaryDetailsLoaded);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded = this.onFlightsBaggageAncillaryDetailsLoaded;
            return iHashCode + (onFlightsBaggageAncillaryDetailsLoaded == null ? 0 : onFlightsBaggageAncillaryDetailsLoaded.hashCode());
        }

        @NotNull
        public String toString() {
            return "BaggageDetails(__typename=" + this.__typename + ", onFlightsBaggageAncillaryDetailsLoaded=" + this.onFlightsBaggageAncillaryDetailsLoaded + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$b;", "", "", "__typename", "Lwr/x6;", "flightsDialogSheetFragment", "<init>", "(Ljava/lang/String;Lwr/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/x6;", "()Lwr/x6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$b, reason: from toString */
    public static final /* data */ class BaggageDetailsWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogSheetFragment flightsDialogSheetFragment;

        public BaggageDetailsWrapper(@NotNull String __typename, @NotNull FlightsDialogSheetFragment flightsDialogSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogSheetFragment, "flightsDialogSheetFragment");
            this.__typename = __typename;
            this.flightsDialogSheetFragment = flightsDialogSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogSheetFragment getFlightsDialogSheetFragment() {
            return this.flightsDialogSheetFragment;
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
            if (!(other instanceof BaggageDetailsWrapper)) {
                return false;
            }
            BaggageDetailsWrapper baggageDetailsWrapper = (BaggageDetailsWrapper) other;
            return Intrinsics.m123810e(this.__typename, baggageDetailsWrapper.__typename) && Intrinsics.m123810e(this.flightsDialogSheetFragment, baggageDetailsWrapper.flightsDialogSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BaggageDetailsWrapper(__typename=" + this.__typename + ", flightsDialogSheetFragment=" + this.flightsDialogSheetFragment + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcr/b$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m59892a() {
            return "query BaggageAncillaryDetailsLoaded($context: ContextInput!, $ancillaryCriteria: FlightsAncillaryCriteriaInput!, $queryState: FlightsQueryState, $shoppingContext: ShoppingContextInput) { flightsAncillary(context: $context, ancillaryCriteria: $ancillaryCriteria, shoppingContext: $shoppingContext, queryState: $queryState) { baggageDetails { __typename ... on FlightsBaggageAncillaryDetailsLoaded { baggageDetailsWrapper { __typename ...FlightsDialogSheetFragment } content { journeySelect { __typename ...FlightsAncillarySelectFragment } journeyAncillaryDetails { __typename ... on FlightsJourneyBaggageSelectionSuccess { journeyContent { __typename ...FlightsBaggageAvailableFlightLegSelectionFragment } } ... on FlightsJourneyBaggageSelectionFailure { __typename ...FlightsJourneyBaggageSelectionFailureFragment } } flightsAncillaryDialog { __typename ...FlightsAncillaryDetailsDialogFragment } } footer { __typename ...FlightsBaggageAncillaryFooterFragment } offerIdentifier } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment FlightsResourceLinkActionFragment on FlightsResourceLinkAction { resource { __typename ...uri } }  fragment FlightsRedirectOrDialogFragment on FlightsRedirectOrDialog { nextPage { __typename ...uri } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment InsuranceCriteriaFragment on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId insuranceContinuationToken insuranceOfferToken } checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement jcidWithoutInsurance: jcid }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment flightsSearchCriteriaChangeAction on FlightsSearchCriteriaChangeAction { accessibility searchCriteria { __typename ...flightsJourneySearchCriteria } }  fragment flightsNavigateToDetailsAction on FlightsNavigateToDetails { __typename accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } jcid flightsDetailsStepIndicatorJcid: stepIndicatorJcid obid }  fragment flightsBoundNavigationAction on FlightsBoundNavigation { accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } mipt flightsBoundNavigationJcid: jcid stepIndicatorJcid }  fragment FlightsClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightsDialogCloseActionFragment on FlightsDialogCloseAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment CarNaturalKey on CarNaturalKey { offerToken }  fragment multiItemSelectProducts on MultiItemSelectProducts { analyticsList { __typename ...clientSideAnalytics } flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } multiItemPriceToken }  fragment ClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ...FlightsResourceLinkActionFragment ...FlightsRedirectOrDialogFragment ...FlightsSelectionActionFragment ...InsuranceCriteriaFragment ...flightsSearchCriteriaChangeAction ...flightsNavigateToDetailsAction ...flightsBoundNavigationAction ...FlightsClickActionFragment ...FlightsDialogCloseActionFragment ...multiItemSelectProducts }  fragment icon on Icon { id description size token theme title spotLight }  fragment FlightsActionButtonFragment on FlightsActionButton { accessibility clientAction { __typename ...ClientActionFragment } disabled flightsButtonIconPosition: iconPosition icon { __typename ...icon } primary flightsButtonStyle: style width analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment FlightsActionLinkFragment on FlightsActionLink { accessibility clientAction { __typename ...ClientActionFragment } disabled primary icon { __typename ...iconFragment } analytics { __typename ...clientSideAnalytics } flightsButtonIconPosition: iconPosition }  fragment FlightsDialogTriggerFragment on FlightsDialogTrigger { dialogAction dialogId dynamicDialogId trigger { __typename ...FlightsActionButtonFragment ...FlightsActionLinkFragment } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment flightsReturnToPreviousAction on FlightsReturnToPreviousAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment flightsResourceLinkAction on FlightsResourceLinkAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } target }  fragment flightsResourceRedirectAction on FlightsResourceRedirectAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } }  fragment flightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment FlightsExperienceActionButton on FlightsExperienceActionButton { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } clientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } ...flightsReturnToPreviousAction ...flightsResourceLinkAction ...flightsResourceRedirectAction ...flightsTriggerDialogOrSheetAction } disabled icon { __typename ...icon } iconPosition id primary style width }  fragment EGDSButtonFragment on EGDSButton { __typename ...FlightsDialogTriggerFragment ...FlightsActionButtonFragment ...FlightsExperienceActionButton }  fragment EGDSActionDialogFragment on EGDSActionDialog { __typename footer { __typename buttons { __typename ...EGDSButtonFragment } } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment EGDSDialogFragment on EGDSDialog { __typename closeAnalytics { __typename ...clientSideAnalytics } ...EGDSActionDialogFragment ...egdsFullScreenDialog }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment UIMessagingCardFragment on UIMessagingCard { primary secondaries graphic { __typename ...UIGraphicFragment } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment flightsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsStylizedText } text }  fragment EGDSElementFragment on EGDSElement { __typename ... on EGDSHeading { text headingType } ... on EGDSParagraph { text style } ...egdsStandardLink ...UIMessagingCardFragment ...FlightsActionButtonFragment ...FlightsDialogTriggerFragment ...egdsBulletedList ...flightsSpannableText ...FlightsActionLinkFragment }  fragment FlightsDialogFragment on FlightsDialog { dialog { __typename ...EGDSDialogFragment } content { __typename ...EGDSElementFragment } dialogId egcsDisplayAnalytics { event { __typename ...clickStreamEventFragment } payload } dynamicDialogId displayAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsSideSheetFragment on FlightsSideSheet { title content { __typename ...EGDSElementFragment } footer { __typename ...EGDSElementFragment } }  fragment FlightsDialogSheetFragment on FlightsDialogSheet { dialog { __typename ...FlightsDialogFragment } dialogId dynamicDialogId sheet { __typename ...FlightsSideSheetFragment } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsAncillarySelectFragment on FlightsAncillarySelect { optionLabels selectOptions { __typename ...egdsBasicSelect } }  fragment EGDSHeadingFragment on EGDSHeading { accessibility text headingType __typename }  fragment EGDSGraphicTextFragment on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } __typename }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment EGDSParagraphFragment on EGDSParagraph { text style __typename }  fragment EGDSInlineLinkFragment on EGDSInlineLink { action { __typename ...ActionFragment } size text __typename }  fragment EGDSTextFragment on EGDSText { __typename ...EGDSHeadingFragment ...EGDSGraphicTextFragment ...EGDSSpannableTextFragment ...EGDSPlainTextFragment ...EGDSStylizedTextFragment ...EGDSIconTextFragment ...EGDSParagraphFragment ...EGDSStandardLinkFragment ...EGDSInlineLinkFragment }  fragment FlightsActionCheckboxFragment on FlightsActionCheckbox { clientAction { __typename ...ClientActionFragment } label { __typename ...EGDSTextFragment } state }  fragment flightsEgdsStylizedText on EGDSStylizedText { accessibility size text theme weight decorative __typename }  fragment FlightsCategorizedListItemFragment on FlightsCategorizedListItem { primary { __typename ...EGDSSpannableTextFragment } secondary tertiary secondaryContent { __typename ...EGDSSpannableTextFragment } tertiaryContent { __typename ...flightsEgdsStylizedText } __typename }  fragment FlightsCategorizedListSectionFragment on FlightsCategorizedListSection { accessibilityMessage flightsCategorizedListSectionA11yMessage: accessibilityMessage footnote heading additionalInfo items { __typename ...FlightsCategorizedListItemFragment } __typename }  fragment FlightsCategorizedListFragment on FlightsCategorizedList { sections { __typename ...FlightsCategorizedListSectionFragment } __typename }  fragment FlightSelectableBaggageAncillaryOptionFragment on FlightSelectableBaggageAncillaryOption { description disabled label labelSuffix optionType selectableAncillaryToken selected value weight }  fragment FlightSelectableBaggageAncillaryFragment on FlightSelectableBaggageAncillary { baggageType errorMessage groupName optionType options { __typename ...FlightSelectableBaggageAncillaryOptionFragment } selected subHeading }  fragment FlightsBaggageAncillariesPerTravelerFragment on FlightsBaggageAncillariesPerTraveler { travellerIdentifier travelerIndex errorMessage ancillaryOptions { __typename ...FlightSelectableBaggageAncillaryFragment } }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment FlightsBaggageAvailableFlightLegSelectionFragment on FlightsBaggageAvailableFlightLegSelection { additionalInfo applySameAncillaryCheckBox { __typename ...FlightsActionCheckboxFragment } staticAncillaries { __typename ...FlightsCategorizedListFragment } ancillariesPerTravelerList { __typename ...FlightsBaggageAncillariesPerTravelerFragment } weightConceptMessage { __typename ...EGDSSpannableTextFragment } egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsJourneyBaggageSelectionFailureFragment on FlightsJourneyBaggageSelectionFailure { errorMessage { message { __typename ...EGDSTextFragment } } staticAncillaries { __typename ...FlightsCategorizedListFragment } }  fragment FlightsAncillaryDetailsDialogFragment on FlightsAncillaryDetailsDialog { flightsDialogCompleteSelectionClose { __typename ...FlightsDialogFragment } flightsDialogIncompleteSelectionClose { __typename ...FlightsDialogFragment } flightsContinueBookingDialog { __typename ...FlightsDialogFragment } }  fragment ClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment FlightsBaggageAncillaryFooterFragment on FlightsBaggageAncillaryFooter { globalFooter { label selectedMessage totalPrice } journeyFooter { buttonAction { __typename ...FlightsActionButtonFragment } analytics { __typename ...ClientSideAnalyticsFragment } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcr/b$d;", "", "Lcr/b$k;", "journeySelect", "", "Lcr/b$i;", "journeyAncillaryDetails", "Lcr/b$g;", "flightsAncillaryDialog", "<init>", "(Lcr/b$k;Ljava/util/List;Lcr/b$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcr/b$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcr/b$k;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lcr/b$g;", "()Lcr/b$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final JourneySelect journeySelect;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneyAncillaryDetail> journeyAncillaryDetails;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsAncillaryDialog flightsAncillaryDialog;

        public Content(JourneySelect journeySelect, @NotNull List<JourneyAncillaryDetail> journeyAncillaryDetails, FlightsAncillaryDialog flightsAncillaryDialog) {
            Intrinsics.checkNotNullParameter(journeyAncillaryDetails, "journeyAncillaryDetails");
            this.journeySelect = journeySelect;
            this.journeyAncillaryDetails = journeyAncillaryDetails;
            this.flightsAncillaryDialog = flightsAncillaryDialog;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsAncillaryDialog getFlightsAncillaryDialog() {
            return this.flightsAncillaryDialog;
        }

        @NotNull
        /* renamed from: b */
        public final List<JourneyAncillaryDetail> m59894b() {
            return this.journeyAncillaryDetails;
        }

        /* renamed from: c, reason: from getter */
        public final JourneySelect getJourneySelect() {
            return this.journeySelect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.journeySelect, content.journeySelect) && Intrinsics.m123810e(this.journeyAncillaryDetails, content.journeyAncillaryDetails) && Intrinsics.m123810e(this.flightsAncillaryDialog, content.flightsAncillaryDialog);
        }

        public int hashCode() {
            JourneySelect journeySelect = this.journeySelect;
            int iHashCode = (((journeySelect == null ? 0 : journeySelect.hashCode()) * 31) + this.journeyAncillaryDetails.hashCode()) * 31;
            FlightsAncillaryDialog flightsAncillaryDialog = this.flightsAncillaryDialog;
            return iHashCode + (flightsAncillaryDialog != null ? flightsAncillaryDialog.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(journeySelect=" + this.journeySelect + ", journeyAncillaryDetails=" + this.journeyAncillaryDetails + ", flightsAncillaryDialog=" + this.flightsAncillaryDialog + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcr/b$e;", "Lma/y0$a;", "Lcr/b$f;", "flightsAncillary", "<init>", "(Lcr/b$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcr/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcr/b$f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$e, reason: from toString */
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

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcr/b$f;", "", "Lcr/b$a;", "baggageDetails", "<init>", "(Lcr/b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcr/b$a;", "()Lcr/b$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$f, reason: from toString */
    public static final /* data */ class FlightsAncillary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final BaggageDetails baggageDetails;

        public FlightsAncillary(BaggageDetails baggageDetails) {
            this.baggageDetails = baggageDetails;
        }

        /* renamed from: a, reason: from getter */
        public final BaggageDetails getBaggageDetails() {
            return this.baggageDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsAncillary) && Intrinsics.m123810e(this.baggageDetails, ((FlightsAncillary) other).baggageDetails);
        }

        public int hashCode() {
            BaggageDetails baggageDetails = this.baggageDetails;
            if (baggageDetails == null) {
                return 0;
            }
            return baggageDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillary(baggageDetails=" + this.baggageDetails + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$g;", "", "", "__typename", "Ler/j;", "flightsAncillaryDetailsDialogFragment", "<init>", "(Ljava/lang/String;Ler/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/j;", "()Ler/j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$g, reason: from toString */
    public static final /* data */ class FlightsAncillaryDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillaryDetailsDialogFragment flightsAncillaryDetailsDialogFragment;

        public FlightsAncillaryDialog(@NotNull String __typename, @NotNull FlightsAncillaryDetailsDialogFragment flightsAncillaryDetailsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAncillaryDetailsDialogFragment, "flightsAncillaryDetailsDialogFragment");
            this.__typename = __typename;
            this.flightsAncillaryDetailsDialogFragment = flightsAncillaryDetailsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillaryDetailsDialogFragment getFlightsAncillaryDetailsDialogFragment() {
            return this.flightsAncillaryDetailsDialogFragment;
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
            if (!(other instanceof FlightsAncillaryDialog)) {
                return false;
            }
            FlightsAncillaryDialog flightsAncillaryDialog = (FlightsAncillaryDialog) other;
            return Intrinsics.m123810e(this.__typename, flightsAncillaryDialog.__typename) && Intrinsics.m123810e(this.flightsAncillaryDetailsDialogFragment, flightsAncillaryDialog.flightsAncillaryDetailsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAncillaryDetailsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillaryDialog(__typename=" + this.__typename + ", flightsAncillaryDetailsDialogFragment=" + this.flightsAncillaryDetailsDialogFragment + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$h;", "", "", "__typename", "Ler/u;", "flightsBaggageAncillaryFooterFragment", "<init>", "(Ljava/lang/String;Ler/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/u;", "()Ler/u;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$h, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggageAncillaryFooterFragment flightsBaggageAncillaryFooterFragment;

        public Footer(@NotNull String __typename, @NotNull FlightsBaggageAncillaryFooterFragment flightsBaggageAncillaryFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggageAncillaryFooterFragment, "flightsBaggageAncillaryFooterFragment");
            this.__typename = __typename;
            this.flightsBaggageAncillaryFooterFragment = flightsBaggageAncillaryFooterFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggageAncillaryFooterFragment getFlightsBaggageAncillaryFooterFragment() {
            return this.flightsBaggageAncillaryFooterFragment;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.flightsBaggageAncillaryFooterFragment, footer.flightsBaggageAncillaryFooterFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggageAncillaryFooterFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", flightsBaggageAncillaryFooterFragment=" + this.flightsBaggageAncillaryFooterFragment + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcr/b$i;", "", "", "__typename", "Lcr/b$n;", "onFlightsJourneyBaggageSelectionSuccess", "Lcr/b$m;", "onFlightsJourneyBaggageSelectionFailure", "<init>", "(Ljava/lang/String;Lcr/b$n;Lcr/b$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcr/b$n;", "()Lcr/b$n;", "Lcr/b$m;", "()Lcr/b$m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$i, reason: from toString */
    public static final /* data */ class JourneyAncillaryDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsJourneyBaggageSelectionSuccess onFlightsJourneyBaggageSelectionSuccess;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnFlightsJourneyBaggageSelectionFailure onFlightsJourneyBaggageSelectionFailure;

        public JourneyAncillaryDetail(@NotNull String __typename, OnFlightsJourneyBaggageSelectionSuccess onFlightsJourneyBaggageSelectionSuccess, OnFlightsJourneyBaggageSelectionFailure onFlightsJourneyBaggageSelectionFailure) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsJourneyBaggageSelectionSuccess = onFlightsJourneyBaggageSelectionSuccess;
            this.onFlightsJourneyBaggageSelectionFailure = onFlightsJourneyBaggageSelectionFailure;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsJourneyBaggageSelectionFailure getOnFlightsJourneyBaggageSelectionFailure() {
            return this.onFlightsJourneyBaggageSelectionFailure;
        }

        /* renamed from: b, reason: from getter */
        public final OnFlightsJourneyBaggageSelectionSuccess getOnFlightsJourneyBaggageSelectionSuccess() {
            return this.onFlightsJourneyBaggageSelectionSuccess;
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
            if (!(other instanceof JourneyAncillaryDetail)) {
                return false;
            }
            JourneyAncillaryDetail journeyAncillaryDetail = (JourneyAncillaryDetail) other;
            return Intrinsics.m123810e(this.__typename, journeyAncillaryDetail.__typename) && Intrinsics.m123810e(this.onFlightsJourneyBaggageSelectionSuccess, journeyAncillaryDetail.onFlightsJourneyBaggageSelectionSuccess) && Intrinsics.m123810e(this.onFlightsJourneyBaggageSelectionFailure, journeyAncillaryDetail.onFlightsJourneyBaggageSelectionFailure);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsJourneyBaggageSelectionSuccess onFlightsJourneyBaggageSelectionSuccess = this.onFlightsJourneyBaggageSelectionSuccess;
            int iHashCode2 = (iHashCode + (onFlightsJourneyBaggageSelectionSuccess == null ? 0 : onFlightsJourneyBaggageSelectionSuccess.hashCode())) * 31;
            OnFlightsJourneyBaggageSelectionFailure onFlightsJourneyBaggageSelectionFailure = this.onFlightsJourneyBaggageSelectionFailure;
            return iHashCode2 + (onFlightsJourneyBaggageSelectionFailure != null ? onFlightsJourneyBaggageSelectionFailure.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "JourneyAncillaryDetail(__typename=" + this.__typename + ", onFlightsJourneyBaggageSelectionSuccess=" + this.onFlightsJourneyBaggageSelectionSuccess + ", onFlightsJourneyBaggageSelectionFailure=" + this.onFlightsJourneyBaggageSelectionFailure + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$j;", "", "", "__typename", "Ler/a0;", "flightsBaggageAvailableFlightLegSelectionFragment", "<init>", "(Ljava/lang/String;Ler/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/a0;", "()Ler/a0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$j, reason: from toString */
    public static final /* data */ class JourneyContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggageAvailableFlightLegSelectionFragment flightsBaggageAvailableFlightLegSelectionFragment;

        public JourneyContent(@NotNull String __typename, @NotNull FlightsBaggageAvailableFlightLegSelectionFragment flightsBaggageAvailableFlightLegSelectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggageAvailableFlightLegSelectionFragment, "flightsBaggageAvailableFlightLegSelectionFragment");
            this.__typename = __typename;
            this.flightsBaggageAvailableFlightLegSelectionFragment = flightsBaggageAvailableFlightLegSelectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggageAvailableFlightLegSelectionFragment getFlightsBaggageAvailableFlightLegSelectionFragment() {
            return this.flightsBaggageAvailableFlightLegSelectionFragment;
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
            if (!(other instanceof JourneyContent)) {
                return false;
            }
            JourneyContent journeyContent = (JourneyContent) other;
            return Intrinsics.m123810e(this.__typename, journeyContent.__typename) && Intrinsics.m123810e(this.flightsBaggageAvailableFlightLegSelectionFragment, journeyContent.flightsBaggageAvailableFlightLegSelectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggageAvailableFlightLegSelectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyContent(__typename=" + this.__typename + ", flightsBaggageAvailableFlightLegSelectionFragment=" + this.flightsBaggageAvailableFlightLegSelectionFragment + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$k;", "", "", "__typename", "Ler/o;", "flightsAncillarySelectFragment", "<init>", "(Ljava/lang/String;Ler/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/o;", "()Ler/o;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$k, reason: from toString */
    public static final /* data */ class JourneySelect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillarySelectFragment flightsAncillarySelectFragment;

        public JourneySelect(@NotNull String __typename, @NotNull FlightsAncillarySelectFragment flightsAncillarySelectFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAncillarySelectFragment, "flightsAncillarySelectFragment");
            this.__typename = __typename;
            this.flightsAncillarySelectFragment = flightsAncillarySelectFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillarySelectFragment getFlightsAncillarySelectFragment() {
            return this.flightsAncillarySelectFragment;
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
            if (!(other instanceof JourneySelect)) {
                return false;
            }
            JourneySelect journeySelect = (JourneySelect) other;
            return Intrinsics.m123810e(this.__typename, journeySelect.__typename) && Intrinsics.m123810e(this.flightsAncillarySelectFragment, journeySelect.flightsAncillarySelectFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAncillarySelectFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneySelect(__typename=" + this.__typename + ", flightsAncillarySelectFragment=" + this.flightsAncillarySelectFragment + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\r¨\u0006 "}, m122960d2 = {"Lcr/b$l;", "", "Lcr/b$b;", "baggageDetailsWrapper", "Lcr/b$d;", "content", "Lcr/b$h;", "footer", "", "offerIdentifier", "<init>", "(Lcr/b$b;Lcr/b$d;Lcr/b$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcr/b$b;", "()Lcr/b$b;", "b", "Lcr/b$d;", "()Lcr/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcr/b$h;", "()Lcr/b$h;", "d", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$l, reason: from toString */
    public static final /* data */ class OnFlightsBaggageAncillaryDetailsLoaded {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaggageDetailsWrapper baggageDetailsWrapper;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Footer footer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String offerIdentifier;

        public OnFlightsBaggageAncillaryDetailsLoaded(@NotNull BaggageDetailsWrapper baggageDetailsWrapper, @NotNull Content content, @NotNull Footer footer, String str) {
            Intrinsics.checkNotNullParameter(baggageDetailsWrapper, "baggageDetailsWrapper");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.baggageDetailsWrapper = baggageDetailsWrapper;
            this.content = content;
            this.footer = footer;
            this.offerIdentifier = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BaggageDetailsWrapper getBaggageDetailsWrapper() {
            return this.baggageDetailsWrapper;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        /* renamed from: d, reason: from getter */
        public final String getOfferIdentifier() {
            return this.offerIdentifier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsBaggageAncillaryDetailsLoaded)) {
                return false;
            }
            OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded = (OnFlightsBaggageAncillaryDetailsLoaded) other;
            return Intrinsics.m123810e(this.baggageDetailsWrapper, onFlightsBaggageAncillaryDetailsLoaded.baggageDetailsWrapper) && Intrinsics.m123810e(this.content, onFlightsBaggageAncillaryDetailsLoaded.content) && Intrinsics.m123810e(this.footer, onFlightsBaggageAncillaryDetailsLoaded.footer) && Intrinsics.m123810e(this.offerIdentifier, onFlightsBaggageAncillaryDetailsLoaded.offerIdentifier);
        }

        public int hashCode() {
            int iHashCode = ((((this.baggageDetailsWrapper.hashCode() * 31) + this.content.hashCode()) * 31) + this.footer.hashCode()) * 31;
            String str = this.offerIdentifier;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnFlightsBaggageAncillaryDetailsLoaded(baggageDetailsWrapper=" + this.baggageDetailsWrapper + ", content=" + this.content + ", footer=" + this.footer + ", offerIdentifier=" + this.offerIdentifier + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcr/b$m;", "", "", "__typename", "Ler/h0;", "flightsJourneyBaggageSelectionFailureFragment", "<init>", "(Ljava/lang/String;Ler/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/h0;", "()Ler/h0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$m, reason: from toString */
    public static final /* data */ class OnFlightsJourneyBaggageSelectionFailure {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyBaggageSelectionFailureFragment flightsJourneyBaggageSelectionFailureFragment;

        public OnFlightsJourneyBaggageSelectionFailure(@NotNull String __typename, @NotNull FlightsJourneyBaggageSelectionFailureFragment flightsJourneyBaggageSelectionFailureFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyBaggageSelectionFailureFragment, "flightsJourneyBaggageSelectionFailureFragment");
            this.__typename = __typename;
            this.flightsJourneyBaggageSelectionFailureFragment = flightsJourneyBaggageSelectionFailureFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyBaggageSelectionFailureFragment getFlightsJourneyBaggageSelectionFailureFragment() {
            return this.flightsJourneyBaggageSelectionFailureFragment;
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
            if (!(other instanceof OnFlightsJourneyBaggageSelectionFailure)) {
                return false;
            }
            OnFlightsJourneyBaggageSelectionFailure onFlightsJourneyBaggageSelectionFailure = (OnFlightsJourneyBaggageSelectionFailure) other;
            return Intrinsics.m123810e(this.__typename, onFlightsJourneyBaggageSelectionFailure.__typename) && Intrinsics.m123810e(this.flightsJourneyBaggageSelectionFailureFragment, onFlightsJourneyBaggageSelectionFailure.flightsJourneyBaggageSelectionFailureFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyBaggageSelectionFailureFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsJourneyBaggageSelectionFailure(__typename=" + this.__typename + ", flightsJourneyBaggageSelectionFailureFragment=" + this.flightsJourneyBaggageSelectionFailureFragment + ")";
        }
    }

    /* compiled from: BaggageAncillaryDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcr/b$n;", "", "Lcr/b$j;", "journeyContent", "<init>", "(Lcr/b$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcr/b$j;", "()Lcr/b$j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr.b$n, reason: from toString */
    public static final /* data */ class OnFlightsJourneyBaggageSelectionSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final JourneyContent journeyContent;

        public OnFlightsJourneyBaggageSelectionSuccess(@NotNull JourneyContent journeyContent) {
            Intrinsics.checkNotNullParameter(journeyContent, "journeyContent");
            this.journeyContent = journeyContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final JourneyContent getJourneyContent() {
            return this.journeyContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsJourneyBaggageSelectionSuccess) && Intrinsics.m123810e(this.journeyContent, ((OnFlightsJourneyBaggageSelectionSuccess) other).journeyContent);
        }

        public int hashCode() {
            return this.journeyContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsJourneyBaggageSelectionSuccess(journeyContent=" + this.journeyContent + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaggageAncillaryDetailsLoadedQuery(@NotNull ContextInput context, @NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.ancillaryCriteria = ancillaryCriteria;
        this.queryState = queryState;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsAncillaryCriteriaInput getAncillaryCriteria() {
        return this.ancillaryCriteria;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C22989j.f79610a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<i91> m59886c() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m59887d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m59892a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaggageAncillaryDetailsLoadedQuery)) {
            return false;
        }
        BaggageAncillaryDetailsLoadedQuery baggageAncillaryDetailsLoadedQuery = (BaggageAncillaryDetailsLoadedQuery) other;
        return Intrinsics.m123810e(this.context, baggageAncillaryDetailsLoadedQuery.context) && Intrinsics.m123810e(this.ancillaryCriteria, baggageAncillaryDetailsLoadedQuery.ancillaryCriteria) && Intrinsics.m123810e(this.queryState, baggageAncillaryDetailsLoadedQuery.queryState) && Intrinsics.m123810e(this.shoppingContext, baggageAncillaryDetailsLoadedQuery.shoppingContext);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.ancillaryCriteria.hashCode()) * 31) + this.queryState.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "58cd42c074a2cf69ce3a03234167fae273911a9ea10f3588621fa9fb2667e096";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "BaggageAncillaryDetailsLoaded";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C30585b.f114263a.m91300a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C22999t.f79640a.m67365a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BaggageAncillaryDetailsLoadedQuery(context=" + this.context + ", ancillaryCriteria=" + this.ancillaryCriteria + ", queryState=" + this.queryState + ", shoppingContext=" + this.shoppingContext + ")";
    }

    public /* synthetic */ BaggageAncillaryDetailsLoadedQuery(ContextInput contextInput, FlightsAncillaryCriteriaInput b01Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, b01Var, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
