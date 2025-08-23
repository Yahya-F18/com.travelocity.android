package p573rf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.InsuranceCriteriaInput;
import md0.i91;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p601sf.C68632k;
import p601sf.C68638q;
import p670vf.C77735c;
import qa.InterfaceC62145g;
import tf.FlightsSelectedJourneyMetadata;
import tf.FlightsUiComponentsMetadata;

/* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007/41356,BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b3\u00102R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b/\u00102R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b4\u00102¨\u00067"}, m122960d2 = {"Lrf/c;", "Lma/y0;", "Lrf/c$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/hq1;", "insuranceCriteria", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "e", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "g", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidFlightsRateDetailFlightsDetailLoadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrf/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m204412a() {
            return "query androidFlightsRateDetailFlightsDetailLoading($context: ContextInput!, $queryState: FlightsQueryState, $flightsDetailCriteria: FlightsDetailCriteriaInput, $flightsDetailComponentsCriteria: FlightsDetailComponentsCriteriaInput, $insuranceCriteria: InsuranceCriteriaInput) { flightsDetail(queryState: $queryState, context: $context, flightsDetailCriteria: $flightsDetailCriteria, flightsDetailComponentsCriteria: $flightsDetailComponentsCriteria, insuranceCriteria: $insuranceCriteria) { __typename ... on FlightsInformationResponse { flightsClientMetadata { selectedJourneyMetadata { __typename ...FlightsSelectedJourneyMetadata } uiComponentsMetadata { __typename ...FlightsUiComponentsMetadata } } } } }  fragment FlightsSelectedJourneyMetadata on SelectedJourneyMetadata { journeyContinuationId }  fragment FlightsInformationSupportedAncillaryInfo on FlightsSupportedAncillaryInfo { journeyContinuationId ancillaryTypes }  fragment FlightsUiComponentsMetadata on UIComponentsMetadata { flightsJourneyPlaybackExperience flightsSupportedAncillaries { __typename ...FlightsInformationSupportedAncillaryInfo } stepIndicator { journeyContinuationId } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrf/c$b;", "Lma/y0$a;", "Lrf/c$d;", "flightsDetail", "<init>", "(Lrf/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrf/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrf/c$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$b, reason: from toString */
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

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrf/c$c;", "", "Lrf/c$f;", "selectedJourneyMetadata", "Lrf/c$g;", "uiComponentsMetadata", "<init>", "(Lrf/c$f;Lrf/c$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrf/c$f;", "()Lrf/c$f;", "b", "Lrf/c$g;", "()Lrf/c$g;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$c, reason: from toString */
    public static final /* data */ class FlightsClientMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectedJourneyMetadata selectedJourneyMetadata;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiComponentsMetadata uiComponentsMetadata;

        public FlightsClientMetadata(@NotNull SelectedJourneyMetadata selectedJourneyMetadata, UiComponentsMetadata uiComponentsMetadata) {
            Intrinsics.checkNotNullParameter(selectedJourneyMetadata, "selectedJourneyMetadata");
            this.selectedJourneyMetadata = selectedJourneyMetadata;
            this.uiComponentsMetadata = uiComponentsMetadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SelectedJourneyMetadata getSelectedJourneyMetadata() {
            return this.selectedJourneyMetadata;
        }

        /* renamed from: b, reason: from getter */
        public final UiComponentsMetadata getUiComponentsMetadata() {
            return this.uiComponentsMetadata;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsClientMetadata)) {
                return false;
            }
            FlightsClientMetadata flightsClientMetadata = (FlightsClientMetadata) other;
            return Intrinsics.m123810e(this.selectedJourneyMetadata, flightsClientMetadata.selectedJourneyMetadata) && Intrinsics.m123810e(this.uiComponentsMetadata, flightsClientMetadata.uiComponentsMetadata);
        }

        public int hashCode() {
            int iHashCode = this.selectedJourneyMetadata.hashCode() * 31;
            UiComponentsMetadata uiComponentsMetadata = this.uiComponentsMetadata;
            return iHashCode + (uiComponentsMetadata == null ? 0 : uiComponentsMetadata.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlightsClientMetadata(selectedJourneyMetadata=" + this.selectedJourneyMetadata + ", uiComponentsMetadata=" + this.uiComponentsMetadata + ")";
        }
    }

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrf/c$d;", "", "", "__typename", "Lrf/c$e;", "onFlightsInformationResponse", "<init>", "(Ljava/lang/String;Lrf/c$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrf/c$e;", "()Lrf/c$e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$d, reason: from toString */
    public static final /* data */ class FlightsDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnFlightsInformationResponse onFlightsInformationResponse;

        public FlightsDetail(@NotNull String __typename, @NotNull OnFlightsInformationResponse onFlightsInformationResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onFlightsInformationResponse, "onFlightsInformationResponse");
            this.__typename = __typename;
            this.onFlightsInformationResponse = onFlightsInformationResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnFlightsInformationResponse getOnFlightsInformationResponse() {
            return this.onFlightsInformationResponse;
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
            return Intrinsics.m123810e(this.__typename, flightsDetail.__typename) && Intrinsics.m123810e(this.onFlightsInformationResponse, flightsDetail.onFlightsInformationResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onFlightsInformationResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetail(__typename=" + this.__typename + ", onFlightsInformationResponse=" + this.onFlightsInformationResponse + ")";
        }
    }

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrf/c$e;", "", "Lrf/c$c;", "flightsClientMetadata", "<init>", "(Lrf/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrf/c$c;", "()Lrf/c$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$e, reason: from toString */
    public static final /* data */ class OnFlightsInformationResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientMetadata flightsClientMetadata;

        public OnFlightsInformationResponse(@NotNull FlightsClientMetadata flightsClientMetadata) {
            Intrinsics.checkNotNullParameter(flightsClientMetadata, "flightsClientMetadata");
            this.flightsClientMetadata = flightsClientMetadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClientMetadata getFlightsClientMetadata() {
            return this.flightsClientMetadata;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnFlightsInformationResponse) && Intrinsics.m123810e(this.flightsClientMetadata, ((OnFlightsInformationResponse) other).flightsClientMetadata);
        }

        public int hashCode() {
            return this.flightsClientMetadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsInformationResponse(flightsClientMetadata=" + this.flightsClientMetadata + ")";
        }
    }

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrf/c$f;", "", "", "__typename", "Ltf/c;", "flightsSelectedJourneyMetadata", "<init>", "(Ljava/lang/String;Ltf/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltf/c;", "()Ltf/c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$f, reason: from toString */
    public static final /* data */ class SelectedJourneyMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSelectedJourneyMetadata flightsSelectedJourneyMetadata;

        public SelectedJourneyMetadata(@NotNull String __typename, @NotNull FlightsSelectedJourneyMetadata flightsSelectedJourneyMetadata) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSelectedJourneyMetadata, "flightsSelectedJourneyMetadata");
            this.__typename = __typename;
            this.flightsSelectedJourneyMetadata = flightsSelectedJourneyMetadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSelectedJourneyMetadata getFlightsSelectedJourneyMetadata() {
            return this.flightsSelectedJourneyMetadata;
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
            if (!(other instanceof SelectedJourneyMetadata)) {
                return false;
            }
            SelectedJourneyMetadata selectedJourneyMetadata = (SelectedJourneyMetadata) other;
            return Intrinsics.m123810e(this.__typename, selectedJourneyMetadata.__typename) && Intrinsics.m123810e(this.flightsSelectedJourneyMetadata, selectedJourneyMetadata.flightsSelectedJourneyMetadata);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSelectedJourneyMetadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedJourneyMetadata(__typename=" + this.__typename + ", flightsSelectedJourneyMetadata=" + this.flightsSelectedJourneyMetadata + ")";
        }
    }

    /* compiled from: AndroidFlightsRateDetailFlightsDetailLoadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrf/c$g;", "", "", "__typename", "Ltf/e;", "flightsUiComponentsMetadata", "<init>", "(Ljava/lang/String;Ltf/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltf/e;", "()Ltf/e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf.c$g, reason: from toString */
    public static final /* data */ class UiComponentsMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsUiComponentsMetadata flightsUiComponentsMetadata;

        public UiComponentsMetadata(@NotNull String __typename, @NotNull FlightsUiComponentsMetadata flightsUiComponentsMetadata) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsUiComponentsMetadata, "flightsUiComponentsMetadata");
            this.__typename = __typename;
            this.flightsUiComponentsMetadata = flightsUiComponentsMetadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsUiComponentsMetadata getFlightsUiComponentsMetadata() {
            return this.flightsUiComponentsMetadata;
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
            if (!(other instanceof UiComponentsMetadata)) {
                return false;
            }
            UiComponentsMetadata uiComponentsMetadata = (UiComponentsMetadata) other;
            return Intrinsics.m123810e(this.__typename, uiComponentsMetadata.__typename) && Intrinsics.m123810e(this.flightsUiComponentsMetadata, uiComponentsMetadata.flightsUiComponentsMetadata);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsUiComponentsMetadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "UiComponentsMetadata(__typename=" + this.__typename + ", flightsUiComponentsMetadata=" + this.flightsUiComponentsMetadata + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidFlightsRateDetailFlightsDetailLoadingQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        this.context = context;
        this.queryState = queryState;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.insuranceCriteria = insuranceCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68632k.f275046a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m204408b() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m204409c() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<InsuranceCriteriaInput> m204410d() {
        return this.insuranceCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m204412a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<i91> m204411e() {
        return this.queryState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidFlightsRateDetailFlightsDetailLoadingQuery)) {
            return false;
        }
        AndroidFlightsRateDetailFlightsDetailLoadingQuery androidFlightsRateDetailFlightsDetailLoadingQuery = (AndroidFlightsRateDetailFlightsDetailLoadingQuery) other;
        return Intrinsics.m123810e(this.context, androidFlightsRateDetailFlightsDetailLoadingQuery.context) && Intrinsics.m123810e(this.queryState, androidFlightsRateDetailFlightsDetailLoadingQuery.queryState) && Intrinsics.m123810e(this.flightsDetailCriteria, androidFlightsRateDetailFlightsDetailLoadingQuery.flightsDetailCriteria) && Intrinsics.m123810e(this.flightsDetailComponentsCriteria, androidFlightsRateDetailFlightsDetailLoadingQuery.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.insuranceCriteria, androidFlightsRateDetailFlightsDetailLoadingQuery.insuranceCriteria);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.queryState.hashCode()) * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.flightsDetailComponentsCriteria.hashCode()) * 31) + this.insuranceCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ec457cb45a16933101bccaf864c1561bc8ada6f98a92400ad204517648b69cec";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidFlightsRateDetailFlightsDetailLoading";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C77735c.f317168a.m243845a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68638q.f275058a.m214595a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidFlightsRateDetailFlightsDetailLoadingQuery(context=" + this.context + ", queryState=" + this.queryState + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", insuranceCriteria=" + this.insuranceCriteria + ")";
    }
}
