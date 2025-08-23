package hr;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ir.C35406b;
import ir.C35408d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lr.C45090a;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.p01;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailFailure;
import p356jr.FlightsMerchHubAncillaryAvailSuccess;
import qa.InterfaceC62145g;

/* compiled from: FlightsMerchHubAncillaryAvailabilityQuery.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000414+.BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b4\u00103¨\u00066"}, m122960d2 = {"Lhr/a;", "Lma/y0;", "Lhr/a$c;", "Lmd0/b01;", "ancillaryCriteria", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/p01;", "requestedAncillaries", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/b01;Lmd0/u40;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/b01;", "()Lmd0/b01;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsMerchHubAncillaryAvailabilityQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f123249f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAncillaryCriteriaInput ancillaryCriteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<p01>> requestedAncillaries;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: FlightsMerchHubAncillaryAvailabilityQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhr/a$a;", "", "", "__typename", "Ljr/r;", "flightsMerchHubAncillaryAvailSuccess", "Ljr/f;", "flightsMerchHubAncillaryAvailFailure", "<init>", "(Ljava/lang/String;Ljr/r;Ljr/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljr/r;", "()Ljr/r;", "Ljr/f;", "()Ljr/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.a$a, reason: from toString */
    public static final /* data */ class CheckAvailability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsMerchHubAncillaryAvailSuccess flightsMerchHubAncillaryAvailSuccess;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsMerchHubAncillaryAvailFailure flightsMerchHubAncillaryAvailFailure;

        public CheckAvailability(@NotNull String __typename, FlightsMerchHubAncillaryAvailSuccess flightsMerchHubAncillaryAvailSuccess, FlightsMerchHubAncillaryAvailFailure flightsMerchHubAncillaryAvailFailure) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsMerchHubAncillaryAvailSuccess = flightsMerchHubAncillaryAvailSuccess;
            this.flightsMerchHubAncillaryAvailFailure = flightsMerchHubAncillaryAvailFailure;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsMerchHubAncillaryAvailFailure getFlightsMerchHubAncillaryAvailFailure() {
            return this.flightsMerchHubAncillaryAvailFailure;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsMerchHubAncillaryAvailSuccess getFlightsMerchHubAncillaryAvailSuccess() {
            return this.flightsMerchHubAncillaryAvailSuccess;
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
            if (!(other instanceof CheckAvailability)) {
                return false;
            }
            CheckAvailability checkAvailability = (CheckAvailability) other;
            return Intrinsics.m123810e(this.__typename, checkAvailability.__typename) && Intrinsics.m123810e(this.flightsMerchHubAncillaryAvailSuccess, checkAvailability.flightsMerchHubAncillaryAvailSuccess) && Intrinsics.m123810e(this.flightsMerchHubAncillaryAvailFailure, checkAvailability.flightsMerchHubAncillaryAvailFailure);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsMerchHubAncillaryAvailSuccess flightsMerchHubAncillaryAvailSuccess = this.flightsMerchHubAncillaryAvailSuccess;
            int iHashCode2 = (iHashCode + (flightsMerchHubAncillaryAvailSuccess == null ? 0 : flightsMerchHubAncillaryAvailSuccess.hashCode())) * 31;
            FlightsMerchHubAncillaryAvailFailure flightsMerchHubAncillaryAvailFailure = this.flightsMerchHubAncillaryAvailFailure;
            return iHashCode2 + (flightsMerchHubAncillaryAvailFailure != null ? flightsMerchHubAncillaryAvailFailure.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CheckAvailability(__typename=" + this.__typename + ", flightsMerchHubAncillaryAvailSuccess=" + this.flightsMerchHubAncillaryAvailSuccess + ", flightsMerchHubAncillaryAvailFailure=" + this.flightsMerchHubAncillaryAvailFailure + ")";
        }
    }

    /* compiled from: FlightsMerchHubAncillaryAvailabilityQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhr/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m97178a() {
            return "query FlightsMerchHubAncillaryAvailability($ancillaryCriteria: FlightsAncillaryCriteriaInput!, $context: ContextInput!, $requestedAncillaries: [FlightsAncillaryType!], $shoppingContext: ShoppingContextInput) { flightsMerchandising(ancillaryCriteria: $ancillaryCriteria, context: $context, requestedAncillaries: $requestedAncillaries, queryState: LOADED, shoppingContext: $shoppingContext) { checkAvailability { __typename ...FlightsMerchHubAncillaryAvailSuccess ...FlightsMerchHubAncillaryAvailFailure } } }  fragment FlightsMerchHubAncillaryAvailSuccess on FlightsMerchandisingAvailCheckSuccessResponse { action { __typename ... on FlightsResourceLinkAction { accessibility analyticsList { linkName referrerId } resource { __typename ... on HttpURI { relativePath value } } } ... on FlightsMerchandisingBookAction { accessibility analyticsList { linkName referrerId } } } loadingDialog { content { __typename ... on EGDSParagraph { text } } } }  fragment merchHubErrorButton on FlightsExperienceActionButton { accessibility analytics { linkName referrerId } clientAction { __typename ... on FlightsTriggerDialogOrSheetAction { accessibility analyticsList { linkName referrerId } dialogAction dialogId } } primary style }  fragment FlightsMerchHubAncillaryAvailFailure on FlightsMerchandisingAvailCheckFailureResponse { content { sheet { content { graphic { __typename ... on Icon { id spotLight title withBackground } } heading message primaryButton { __typename ...merchHubErrorButton } tertiaryButton { __typename ...merchHubErrorButton } } } } action { __typename ... on FlightsTriggerDialogOrSheetAction { accessibility analyticsList { linkName referrerId } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightsMerchHubAncillaryAvailabilityQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhr/a$c;", "Lma/y0$a;", "Lhr/a$d;", "flightsMerchandising", "<init>", "(Lhr/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhr/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhr/a$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsMerchandising flightsMerchandising;

        public Data(@NotNull FlightsMerchandising flightsMerchandising) {
            Intrinsics.checkNotNullParameter(flightsMerchandising, "flightsMerchandising");
            this.flightsMerchandising = flightsMerchandising;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsMerchandising getFlightsMerchandising() {
            return this.flightsMerchandising;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsMerchandising, ((Data) other).flightsMerchandising);
        }

        public int hashCode() {
            return this.flightsMerchandising.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsMerchandising=" + this.flightsMerchandising + ")";
        }
    }

    /* compiled from: FlightsMerchHubAncillaryAvailabilityQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhr/a$d;", "", "Lhr/a$a;", "checkAvailability", "<init>", "(Lhr/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhr/a$a;", "()Lhr/a$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr.a$d, reason: from toString */
    public static final /* data */ class FlightsMerchandising {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheckAvailability checkAvailability;

        public FlightsMerchandising(@NotNull CheckAvailability checkAvailability) {
            Intrinsics.checkNotNullParameter(checkAvailability, "checkAvailability");
            this.checkAvailability = checkAvailability;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheckAvailability getCheckAvailability() {
            return this.checkAvailability;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsMerchandising) && Intrinsics.m123810e(this.checkAvailability, ((FlightsMerchandising) other).checkAvailability);
        }

        public int hashCode() {
            return this.checkAvailability.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsMerchandising(checkAvailability=" + this.checkAvailability + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsMerchHubAncillaryAvailabilityQuery(@NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<? extends p01>> requestedAncillaries, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestedAncillaries, "requestedAncillaries");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.ancillaryCriteria = ancillaryCriteria;
        this.context = context;
        this.requestedAncillaries = requestedAncillaries;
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
        return C46463b.m146340d(C35406b.f135262a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<p01>> m97173c() {
        return this.requestedAncillaries;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m97174d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m97178a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsMerchHubAncillaryAvailabilityQuery)) {
            return false;
        }
        FlightsMerchHubAncillaryAvailabilityQuery flightsMerchHubAncillaryAvailabilityQuery = (FlightsMerchHubAncillaryAvailabilityQuery) other;
        return Intrinsics.m123810e(this.ancillaryCriteria, flightsMerchHubAncillaryAvailabilityQuery.ancillaryCriteria) && Intrinsics.m123810e(this.context, flightsMerchHubAncillaryAvailabilityQuery.context) && Intrinsics.m123810e(this.requestedAncillaries, flightsMerchHubAncillaryAvailabilityQuery.requestedAncillaries) && Intrinsics.m123810e(this.shoppingContext, flightsMerchHubAncillaryAvailabilityQuery.shoppingContext);
    }

    public int hashCode() {
        return (((((this.ancillaryCriteria.hashCode() * 31) + this.context.hashCode()) * 31) + this.requestedAncillaries.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a2c3910fd1e660ed305c02071a460dfcc602f20eb02ce4f7a4ddaa5b580dad85";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightsMerchHubAncillaryAvailability";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C45090a.f181164a.m142345a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C35408d.f135268a.m105785a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightsMerchHubAncillaryAvailabilityQuery(ancillaryCriteria=" + this.ancillaryCriteria + ", context=" + this.context + ", requestedAncillaries=" + this.requestedAncillaries + ", shoppingContext=" + this.shoppingContext + ")";
    }

    public /* synthetic */ FlightsMerchHubAncillaryAvailabilityQuery(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsAncillaryCriteriaInput, contextInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
