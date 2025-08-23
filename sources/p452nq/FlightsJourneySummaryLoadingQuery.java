package p452nq;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p487oq.C58201d;
import p487oq.C58205h;
import p517pq.FlightsBargainFareLoadingFragment;
import p517pq.FlightsStandardFareLoadingFragment;
import p583rq.C65863b;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySummaryLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005-021*BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b0\u0010/R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b1\u0010/¨\u00063"}, m122960d2 = {"Lnq/b;", "Lma/y0;", "Lnq/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySummaryLoadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f221516f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: FlightsJourneySummaryLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lnq/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m174280a() {
            return "query FlightsJourneySummaryLoadingQuery($context: ContextInput!, $flightsDetailComponentsCriteria: FlightsDetailComponentsCriteriaInput, $flightsDetailCriteria: FlightsDetailCriteriaInput, $shoppingContext: ShoppingContextInput) { flightsDetail(context: $context, flightsDetailCriteria: $flightsDetailCriteria, flightsDetailComponentsCriteria: $flightsDetailComponentsCriteria, queryState: LOADING, shoppingContext: $shoppingContext) { flightsSelectedJourneyInformation { flightsSelectedJourneyDetails { __typename ...FlightsStandardFareLoadingFragment ...FlightsBargainFareLoadingFragment } } } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment JourneySummaryHeaders on FlightsJourneyHeaders { heading flightsJourneySubheading headingAccessibilityMessage flightsJourneySubheadingMark { url { value } size description } journeyDurationAndStopsSubheading { accessibilityMessage size text theme } flightsJourneyDate { __typename ...egdsPlainText } }  fragment StandardOfferJourneyHighlights on FlightsJourneyHighlights { flightsJourneyHeaders { __typename ...JourneySummaryHeaders } }  fragment FlightsStandardFareLoadingFragment on FlightsStandardFareSelectedJourneyDetailsWithoutFareInformation { journeyHighlights { __typename ...StandardOfferJourneyHighlights } }  fragment JourneySummaryDetail on FlightsBargainJourneySummary { basicFlightDetails { accessibilityMessage text } differentDayArrival { text } heading { text theme accessibilityMessage } arrivalDayInformation }  fragment BargainOfferJourneyHighlights on FlightsJourneyHighlights { flightsJourneyHeaders { __typename ...JourneySummaryHeaders } flightsJourneySummaryDetail { __typename ...JourneySummaryDetail } }  fragment FlightsBargainFareLoadingFragment on FlightsBargainFareSelectedJourneyDetails { journeyHighlights { __typename ...BargainOfferJourneyHighlights } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsJourneySummaryLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lnq/b$b;", "Lma/y0$a;", "Lnq/b$c;", "flightsDetail", "<init>", "(Lnq/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnq/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnq/b$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDetail flightsDetail;

        public Data(@NotNull FlightsDetail flightsDetail) {
            Intrinsics.checkNotNullParameter(flightsDetail, "flightsDetail");
            this.flightsDetail = flightsDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDetail getFlightsDetail() {
            return this.flightsDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsDetail, ((Data) other).flightsDetail);
        }

        public int hashCode() {
            return this.flightsDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsDetail=" + this.flightsDetail + ")";
        }
    }

    /* compiled from: FlightsJourneySummaryLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lnq/b$c;", "", "Lnq/b$e;", "flightsSelectedJourneyInformation", "<init>", "(Lnq/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnq/b$e;", "()Lnq/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq.b$c, reason: from toString */
    public static final /* data */ class FlightsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final FlightsSelectedJourneyInformation flightsSelectedJourneyInformation;

        public FlightsDetail(FlightsSelectedJourneyInformation flightsSelectedJourneyInformation) {
            this.flightsSelectedJourneyInformation = flightsSelectedJourneyInformation;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsSelectedJourneyInformation getFlightsSelectedJourneyInformation() {
            return this.flightsSelectedJourneyInformation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsDetail) && Intrinsics.m123810e(this.flightsSelectedJourneyInformation, ((FlightsDetail) other).flightsSelectedJourneyInformation);
        }

        public int hashCode() {
            FlightsSelectedJourneyInformation flightsSelectedJourneyInformation = this.flightsSelectedJourneyInformation;
            if (flightsSelectedJourneyInformation == null) {
                return 0;
            }
            return flightsSelectedJourneyInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetail(flightsSelectedJourneyInformation=" + this.flightsSelectedJourneyInformation + ")";
        }
    }

    /* compiled from: FlightsJourneySummaryLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lnq/b$d;", "", "", "__typename", "Lpq/o0;", "flightsStandardFareLoadingFragment", "Lpq/m;", "flightsBargainFareLoadingFragment", "<init>", "(Ljava/lang/String;Lpq/o0;Lpq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lpq/o0;", "()Lpq/o0;", "Lpq/m;", "()Lpq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq.b$d, reason: from toString */
    public static final /* data */ class FlightsSelectedJourneyDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsStandardFareLoadingFragment flightsStandardFareLoadingFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsBargainFareLoadingFragment flightsBargainFareLoadingFragment;

        public FlightsSelectedJourneyDetail(@NotNull String __typename, FlightsStandardFareLoadingFragment flightsStandardFareLoadingFragment, FlightsBargainFareLoadingFragment flightsBargainFareLoadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsStandardFareLoadingFragment = flightsStandardFareLoadingFragment;
            this.flightsBargainFareLoadingFragment = flightsBargainFareLoadingFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsBargainFareLoadingFragment getFlightsBargainFareLoadingFragment() {
            return this.flightsBargainFareLoadingFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsStandardFareLoadingFragment getFlightsStandardFareLoadingFragment() {
            return this.flightsStandardFareLoadingFragment;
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
            if (!(other instanceof FlightsSelectedJourneyDetail)) {
                return false;
            }
            FlightsSelectedJourneyDetail flightsSelectedJourneyDetail = (FlightsSelectedJourneyDetail) other;
            return Intrinsics.m123810e(this.__typename, flightsSelectedJourneyDetail.__typename) && Intrinsics.m123810e(this.flightsStandardFareLoadingFragment, flightsSelectedJourneyDetail.flightsStandardFareLoadingFragment) && Intrinsics.m123810e(this.flightsBargainFareLoadingFragment, flightsSelectedJourneyDetail.flightsBargainFareLoadingFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsStandardFareLoadingFragment flightsStandardFareLoadingFragment = this.flightsStandardFareLoadingFragment;
            int iHashCode2 = (iHashCode + (flightsStandardFareLoadingFragment == null ? 0 : flightsStandardFareLoadingFragment.hashCode())) * 31;
            FlightsBargainFareLoadingFragment flightsBargainFareLoadingFragment = this.flightsBargainFareLoadingFragment;
            return iHashCode2 + (flightsBargainFareLoadingFragment != null ? flightsBargainFareLoadingFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSelectedJourneyDetail(__typename=" + this.__typename + ", flightsStandardFareLoadingFragment=" + this.flightsStandardFareLoadingFragment + ", flightsBargainFareLoadingFragment=" + this.flightsBargainFareLoadingFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySummaryLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lnq/b$e;", "", "", "Lnq/b$d;", "flightsSelectedJourneyDetails", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nq.b$e, reason: from toString */
    public static final /* data */ class FlightsSelectedJourneyInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<FlightsSelectedJourneyDetail> flightsSelectedJourneyDetails;

        public FlightsSelectedJourneyInformation(List<FlightsSelectedJourneyDetail> list) {
            this.flightsSelectedJourneyDetails = list;
        }

        /* renamed from: a */
        public final List<FlightsSelectedJourneyDetail> m174286a() {
            return this.flightsSelectedJourneyDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsSelectedJourneyInformation) && Intrinsics.m123810e(this.flightsSelectedJourneyDetails, ((FlightsSelectedJourneyInformation) other).flightsSelectedJourneyDetails);
        }

        public int hashCode() {
            List<FlightsSelectedJourneyDetail> list = this.flightsSelectedJourneyDetails;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsSelectedJourneyInformation(flightsSelectedJourneyDetails=" + this.flightsSelectedJourneyDetails + ")";
        }
    }

    public FlightsJourneySummaryLoadingQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C58201d.f231515a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m174277b() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m174278c() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m174279d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m174280a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySummaryLoadingQuery)) {
            return false;
        }
        FlightsJourneySummaryLoadingQuery flightsJourneySummaryLoadingQuery = (FlightsJourneySummaryLoadingQuery) other;
        return Intrinsics.m123810e(this.context, flightsJourneySummaryLoadingQuery.context) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightsJourneySummaryLoadingQuery.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightsJourneySummaryLoadingQuery.flightsDetailCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsJourneySummaryLoadingQuery.shoppingContext);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "77daf3f23757242f3a921349638728b7df35701410ab51fc3ea3fe93409520b8";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsJourneySummaryLoadingQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C65863b.f264513a.m206756a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C58205h.f231527a.m182097a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySummaryLoadingQuery(context=" + this.context + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", shoppingContext=" + this.shoppingContext + ")";
    }
}
