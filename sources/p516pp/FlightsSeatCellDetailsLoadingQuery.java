package p516pp;

import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import as.FlightsSeatDetailsDialogSheetFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import p415lq.ClientSideAnalyticsFragment;
import p547qp.C62842b0;
import p547qp.C62864r;
import p620tp.C73836b;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b,45672809:*B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b0\u00103¨\u0006;"}, m122960d2 = {"Lpp/b;", "Lma/y0;", "Lpp/b$b;", "Lmd0/u40;", "context", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/i91;", "queryState", "<init>", "(Lmd0/u40;Lmd0/b01;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/b01;", "()Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "d", "()Lma/w0;", "e", "j", "h", "k", "g", PhoneLaunchActivity.TAG, "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pp.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatCellDetailsLoadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f241800f = 8;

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

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lpp/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m189772a() {
            return "query flightsSeatCellDetailsLoading($context: ContextInput!, $ancillaryCriteria: FlightsAncillaryCriteriaInput!, $shoppingContext: ShoppingContextInput, $queryState: FlightsQueryState) { flightsAncillary(context: $context, ancillaryCriteria: $ancillaryCriteria, shoppingContext: $shoppingContext, queryState: $queryState) { seatCellDetails { __typename ... on FlightsSeatCellDetailsLoading { seatDetailsWrapper { __typename ...FlightsSeatDetailsDialogSheetFragment } error { __typename ... on FlightsSeatAncillaryMediaContentError { displayAnalytics { __typename ...ClientSideAnalyticsFragment } icon { __typename ...FlightsIconFragment } reloadButton { __typename ...FlightsExperienceActionButtonFragment } subText text } } } } } }  fragment ClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment FlightsIconFragment on Icon { description id size theme title token withBackground }  fragment FlightsToolbarActionItemFragment on EGDSToolbarActionItem { accessibility clickAnalytics analytics { __typename ...ClientSideAnalyticsFragment } isEnabled navigationType title { __typename ...EGDSSpannableTextFragment } icon { __typename ...FlightsIconFragment } }  fragment FlightsDialogSpannableToolbarFragment on EGDSDialogSpannableToolbar { closeText navigationType title actions { __typename ...FlightsToolbarActionItemFragment } }  fragment FlightsSpannableDialogFragment on EGDSSpannableDialog { closeAnalytics { __typename ...ClientSideAnalyticsFragment } toolbar { __typename ...FlightsDialogSpannableToolbarFragment } }  fragment FlightSeatDetailsDialogFragment on EGDSDialog { __typename ...FlightsSpannableDialogFragment }  fragment FlightsSeatDetailsDialogFragment on FlightsDialog { dialog { __typename ...FlightSeatDetailsDialogFragment } dialogId displayAnalytics { __typename ...ClientSideAnalyticsFragment } dynamicDialogId }  fragment FlightsExpandableBottomSheetFragment on FlightsExpandableBottomSheet { collapseAnalytics { __typename ...ClientSideAnalyticsFragment } expandAnalytics { __typename ...ClientSideAnalyticsFragment } }  fragment FlightsSeatDetailsDialogSheetFragment on FlightsDialogSheet { dialog { __typename ...FlightsSeatDetailsDialogFragment } dialogId dynamicDialogId sheetInfo { __typename ...FlightsExpandableBottomSheetFragment } }  fragment FlightsResourceLinkAction on FlightsResourceLinkAction { __typename analyticsList { linkName referrerId } }  fragment FlightsClientActionFragment on FlightsClientAction { __typename accessibility ... on FlightsCreditSelectionAction { originalBookingId } ...FlightsResourceLinkAction }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment FlightsStepperActionFragment on FlightsStepperAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } nextStep }  fragment FlightResourceLinkActionFragment on FlightsResourceLinkAction { accessibility analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } resource { value } }  fragment FlightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction analyticsList { __typename ...ClientSideAnalyticsFragment } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment FlightClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment FlightsExperienceActionButtonFragment on FlightsExperienceActionButton { accessibility analytics { __typename ...ClientSideAnalyticsFragment } clientAction { __typename ...FlightsClientActionFragment ...FlightsSelectionActionFragment ...FlightsStepperActionFragment ...FlightResourceLinkActionFragment ...FlightsTriggerDialogOrSheetAction ...FlightClickActionFragment } disabled icon { __typename ...FlightsIconFragment } iconPosition egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } primary style width }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lpp/b$b;", "Lma/y0$a;", "Lpp/b$e;", "flightsAncillary", "<init>", "(Lpp/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpp/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpp/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$b, reason: from toString */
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

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpp/b$c;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalyticsFragment clientSideAnalyticsFragment;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalyticsFragment clientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsFragment, "clientSideAnalyticsFragment");
            this.__typename = __typename;
            this.clientSideAnalyticsFragment = clientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalyticsFragment getClientSideAnalyticsFragment() {
            return this.clientSideAnalyticsFragment;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsFragment, displayAnalytic.clientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalyticsFragment=" + this.clientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpp/b$d;", "", "", "__typename", "Lpp/b$g;", "onFlightsSeatAncillaryMediaContentError", "<init>", "(Ljava/lang/String;Lpp/b$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpp/b$g;", "()Lpp/b$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$d, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError;

        public Error(@NotNull String __typename, @NotNull OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onFlightsSeatAncillaryMediaContentError, "onFlightsSeatAncillaryMediaContentError");
            this.__typename = __typename;
            this.onFlightsSeatAncillaryMediaContentError = onFlightsSeatAncillaryMediaContentError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnFlightsSeatAncillaryMediaContentError getOnFlightsSeatAncillaryMediaContentError() {
            return this.onFlightsSeatAncillaryMediaContentError;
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
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.__typename, error.__typename) && Intrinsics.m123810e(this.onFlightsSeatAncillaryMediaContentError, error.onFlightsSeatAncillaryMediaContentError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onFlightsSeatAncillaryMediaContentError.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(__typename=" + this.__typename + ", onFlightsSeatAncillaryMediaContentError=" + this.onFlightsSeatAncillaryMediaContentError + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lpp/b$e;", "", "Lpp/b$j;", "seatCellDetails", "<init>", "(Lpp/b$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpp/b$j;", "()Lpp/b$j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$e, reason: from toString */
    public static final /* data */ class FlightsAncillary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SeatCellDetails seatCellDetails;

        public FlightsAncillary(SeatCellDetails seatCellDetails) {
            this.seatCellDetails = seatCellDetails;
        }

        /* renamed from: a, reason: from getter */
        public final SeatCellDetails getSeatCellDetails() {
            return this.seatCellDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsAncillary) && Intrinsics.m123810e(this.seatCellDetails, ((FlightsAncillary) other).seatCellDetails);
        }

        public int hashCode() {
            SeatCellDetails seatCellDetails = this.seatCellDetails;
            if (seatCellDetails == null) {
                return 0;
            }
            return seatCellDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillary(seatCellDetails=" + this.seatCellDetails + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpp/b$f;", "", "", "__typename", "Las/d1;", "flightsIconFragment", "<init>", "(Ljava/lang/String;Las/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/d1;", "()Las/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$f, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconFragment flightsIconFragment;

        public Icon(@NotNull String __typename, @NotNull FlightsIconFragment flightsIconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconFragment, "flightsIconFragment");
            this.__typename = __typename;
            this.flightsIconFragment = flightsIconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconFragment getFlightsIconFragment() {
            return this.flightsIconFragment;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.flightsIconFragment, icon.flightsIconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", flightsIconFragment=" + this.flightsIconFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000fR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Lpp/b$g;", "", "", "Lpp/b$c;", "displayAnalytics", "Lpp/b$f;", IconElement.JSON_PROPERTY_ICON, "Lpp/b$i;", "reloadButton", "", "subText", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/util/List;Lpp/b$f;Lpp/b$i;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lpp/b$f;", "()Lpp/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpp/b$i;", "()Lpp/b$i;", "d", "Ljava/lang/String;", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$g, reason: from toString */
    public static final /* data */ class OnFlightsSeatAncillaryMediaContentError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DisplayAnalytic> displayAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReloadButton reloadButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnFlightsSeatAncillaryMediaContentError(List<DisplayAnalytic> list, @NotNull Icon icon, @NotNull ReloadButton reloadButton, @NotNull String subText, @NotNull String text) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(reloadButton, "reloadButton");
            Intrinsics.checkNotNullParameter(subText, "subText");
            Intrinsics.checkNotNullParameter(text, "text");
            this.displayAnalytics = list;
            this.icon = icon;
            this.reloadButton = reloadButton;
            this.subText = subText;
            this.text = text;
        }

        /* renamed from: a */
        public final List<DisplayAnalytic> m189781a() {
            return this.displayAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ReloadButton getReloadButton() {
            return this.reloadButton;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsSeatAncillaryMediaContentError)) {
                return false;
            }
            OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError = (OnFlightsSeatAncillaryMediaContentError) other;
            return Intrinsics.m123810e(this.displayAnalytics, onFlightsSeatAncillaryMediaContentError.displayAnalytics) && Intrinsics.m123810e(this.icon, onFlightsSeatAncillaryMediaContentError.icon) && Intrinsics.m123810e(this.reloadButton, onFlightsSeatAncillaryMediaContentError.reloadButton) && Intrinsics.m123810e(this.subText, onFlightsSeatAncillaryMediaContentError.subText) && Intrinsics.m123810e(this.text, onFlightsSeatAncillaryMediaContentError.text);
        }

        public int hashCode() {
            List<DisplayAnalytic> list = this.displayAnalytics;
            return ((((((((list == null ? 0 : list.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.reloadButton.hashCode()) * 31) + this.subText.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsSeatAncillaryMediaContentError(displayAnalytics=" + this.displayAnalytics + ", icon=" + this.icon + ", reloadButton=" + this.reloadButton + ", subText=" + this.subText + ", text=" + this.text + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lpp/b$h;", "", "Lpp/b$k;", "seatDetailsWrapper", "Lpp/b$d;", "error", "<init>", "(Lpp/b$k;Lpp/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpp/b$k;", "b", "()Lpp/b$k;", "Lpp/b$d;", "()Lpp/b$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$h, reason: from toString */
    public static final /* data */ class OnFlightsSeatCellDetailsLoading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatDetailsWrapper seatDetailsWrapper;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Error error;

        public OnFlightsSeatCellDetailsLoading(@NotNull SeatDetailsWrapper seatDetailsWrapper, Error error) {
            Intrinsics.checkNotNullParameter(seatDetailsWrapper, "seatDetailsWrapper");
            this.seatDetailsWrapper = seatDetailsWrapper;
            this.error = error;
        }

        /* renamed from: a, reason: from getter */
        public final Error getError() {
            return this.error;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SeatDetailsWrapper getSeatDetailsWrapper() {
            return this.seatDetailsWrapper;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsSeatCellDetailsLoading)) {
                return false;
            }
            OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading = (OnFlightsSeatCellDetailsLoading) other;
            return Intrinsics.m123810e(this.seatDetailsWrapper, onFlightsSeatCellDetailsLoading.seatDetailsWrapper) && Intrinsics.m123810e(this.error, onFlightsSeatCellDetailsLoading.error);
        }

        public int hashCode() {
            int iHashCode = this.seatDetailsWrapper.hashCode() * 31;
            Error error = this.error;
            return iHashCode + (error == null ? 0 : error.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnFlightsSeatCellDetailsLoading(seatDetailsWrapper=" + this.seatDetailsWrapper + ", error=" + this.error + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpp/b$i;", "", "", "__typename", "Las/x0;", "flightsExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x0;", "()Las/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$i, reason: from toString */
    public static final /* data */ class ReloadButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;

        public ReloadButton(@NotNull String __typename, @NotNull FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceActionButtonFragment, "flightsExperienceActionButtonFragment");
            this.__typename = __typename;
            this.flightsExperienceActionButtonFragment = flightsExperienceActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceActionButtonFragment getFlightsExperienceActionButtonFragment() {
            return this.flightsExperienceActionButtonFragment;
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
            if (!(other instanceof ReloadButton)) {
                return false;
            }
            ReloadButton reloadButton = (ReloadButton) other;
            return Intrinsics.m123810e(this.__typename, reloadButton.__typename) && Intrinsics.m123810e(this.flightsExperienceActionButtonFragment, reloadButton.flightsExperienceActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReloadButton(__typename=" + this.__typename + ", flightsExperienceActionButtonFragment=" + this.flightsExperienceActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpp/b$j;", "", "", "__typename", "Lpp/b$h;", "onFlightsSeatCellDetailsLoading", "<init>", "(Ljava/lang/String;Lpp/b$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpp/b$h;", "()Lpp/b$h;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$j, reason: from toString */
    public static final /* data */ class SeatCellDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading;

        public SeatCellDetails(@NotNull String __typename, OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsSeatCellDetailsLoading = onFlightsSeatCellDetailsLoading;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsSeatCellDetailsLoading getOnFlightsSeatCellDetailsLoading() {
            return this.onFlightsSeatCellDetailsLoading;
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
            if (!(other instanceof SeatCellDetails)) {
                return false;
            }
            SeatCellDetails seatCellDetails = (SeatCellDetails) other;
            return Intrinsics.m123810e(this.__typename, seatCellDetails.__typename) && Intrinsics.m123810e(this.onFlightsSeatCellDetailsLoading, seatCellDetails.onFlightsSeatCellDetailsLoading);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsSeatCellDetailsLoading onFlightsSeatCellDetailsLoading = this.onFlightsSeatCellDetailsLoading;
            return iHashCode + (onFlightsSeatCellDetailsLoading == null ? 0 : onFlightsSeatCellDetailsLoading.hashCode());
        }

        @NotNull
        public String toString() {
            return "SeatCellDetails(__typename=" + this.__typename + ", onFlightsSeatCellDetailsLoading=" + this.onFlightsSeatCellDetailsLoading + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpp/b$k;", "", "", "__typename", "Las/x3;", "flightsSeatDetailsDialogSheetFragment", "<init>", "(Ljava/lang/String;Las/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x3;", "()Las/x3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pp.b$k, reason: from toString */
    public static final /* data */ class SeatDetailsWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatDetailsDialogSheetFragment flightsSeatDetailsDialogSheetFragment;

        public SeatDetailsWrapper(@NotNull String __typename, @NotNull FlightsSeatDetailsDialogSheetFragment flightsSeatDetailsDialogSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatDetailsDialogSheetFragment, "flightsSeatDetailsDialogSheetFragment");
            this.__typename = __typename;
            this.flightsSeatDetailsDialogSheetFragment = flightsSeatDetailsDialogSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatDetailsDialogSheetFragment getFlightsSeatDetailsDialogSheetFragment() {
            return this.flightsSeatDetailsDialogSheetFragment;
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
            if (!(other instanceof SeatDetailsWrapper)) {
                return false;
            }
            SeatDetailsWrapper seatDetailsWrapper = (SeatDetailsWrapper) other;
            return Intrinsics.m123810e(this.__typename, seatDetailsWrapper.__typename) && Intrinsics.m123810e(this.flightsSeatDetailsDialogSheetFragment, seatDetailsWrapper.flightsSeatDetailsDialogSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatDetailsDialogSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatDetailsWrapper(__typename=" + this.__typename + ", flightsSeatDetailsDialogSheetFragment=" + this.flightsSeatDetailsDialogSheetFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSeatCellDetailsLoadingQuery(@NotNull ContextInput context, @NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends i91> queryState) {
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
        return C46463b.m146340d(C62864r.f250754a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<i91> m189770c() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m189771d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m189772a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatCellDetailsLoadingQuery)) {
            return false;
        }
        FlightsSeatCellDetailsLoadingQuery flightsSeatCellDetailsLoadingQuery = (FlightsSeatCellDetailsLoadingQuery) other;
        return Intrinsics.m123810e(this.context, flightsSeatCellDetailsLoadingQuery.context) && Intrinsics.m123810e(this.ancillaryCriteria, flightsSeatCellDetailsLoadingQuery.ancillaryCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsSeatCellDetailsLoadingQuery.shoppingContext) && Intrinsics.m123810e(this.queryState, flightsSeatCellDetailsLoadingQuery.queryState);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.ancillaryCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.queryState.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ab18a9d45a39134529bc0b715416053a4eb8e0517264522320050d5db03d0452";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "flightsSeatCellDetailsLoading";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C73836b.f298320a.m232911a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C62842b0.f250694a.m195719a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsSeatCellDetailsLoadingQuery(context=" + this.context + ", ancillaryCriteria=" + this.ancillaryCriteria + ", shoppingContext=" + this.shoppingContext + ", queryState=" + this.queryState + ")";
    }
}
