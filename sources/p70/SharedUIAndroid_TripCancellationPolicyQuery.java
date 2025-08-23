package p70;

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
import md0.TripViewIdInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import q70.C62078a;
import q70.C62080c;
import qa.InterfaceC62145g;
import r70.TripCancellationPolicyFailureResponse;
import r70.TripCancellationPolicySuccessResponse;
import t70.C71852a;

/* compiled from: SharedUIAndroid_TripCancellationPolicyQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lp70/a;", "Lma/y0;", "Lp70/a$b;", "Lmd0/u40;", "context", "Lmd0/cs3;", "primaryId", "Lma/w0;", "secondaryId", "<init>", "(Lmd0/u40;Lmd0/cs3;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/cs3;", "()Lmd0/cs3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p70.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripCancellationPolicyQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f237038e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripViewIdInput primaryId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripViewIdInput> secondaryId;

    /* compiled from: SharedUIAndroid_TripCancellationPolicyQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lp70/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p70.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m186592a() {
            return "query SharedUIAndroid_TripCancellationPolicyQuery($context: ContextInput!, $primaryId: TripViewIdInput!, $secondaryId: TripViewIdInput) { tripsCancellationPolicy(context: $context, primaryId: $primaryId, secondaryId: $secondaryId) { __typename ...tripCancellationPolicySuccessResponse ...tripCancellationPolicyFailureResponse } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsUITimelineStepTrack on TripsUITimelineStepTrack { text { __typename ...egdsPlainText } position }  fragment tripsUITimelineStep on TripsUITimelineStep { state text track { __typename ...tripsUITimelineStepTrack } }  fragment tripsUIStepIndicator on TripsUIStepIndicator { accessibility timelineSteps { __typename ...tripsUITimelineStep } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment tripsUITimelineDates on TripsUITimelineDates { tripTime tripDate }  fragment tripsUITimelineInfo on TripsUITimelineInfo { title message }  fragment tripsUITimelineContent on TripsUITimelineContent { timelineDates { __typename ...tripsUITimelineDates } timelineInfo { __typename ...tripsUITimelineInfo } }  fragment tripsUICancellationPolicyContent on TripsUICancellationPolicyContent { primary stepIndicator { __typename ...tripsUIStepIndicator } secondaries { __typename ...egdsStylizedTextFragment } timelineContent { __typename ...tripsUITimelineContent } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsVAInitAction on TripsVAInitAction { text applicationName analytics { __typename ...uisPrimeClientSideAnalytics } clientOverrides { __typename conversationProperties { __typename launchPoint skipWelcome } enableAutoOpenChatWidget enableProactiveConversation intentArguments { __typename id value } subscribedEvents } accessibilityVA: accessibility clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUISecondaryButton on TripsUISecondaryButton { __typename ...tripsUIButton }  fragment tripsUIManageBookingButton on TripsUIManageBookingButton { action { __typename ...uiLinkAction ...tripsVAInitAction } button { __typename ...tripsUISecondaryButton } }  fragment tripsUITrackRefundButton on TripsUITrackRefundButton { action { __typename ...tripsVAInitAction } button { __typename ...tripsUIButton } }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICancellationPolicyDetailsSheet on TripsUICancellationPolicyDetailsSheet { impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } accessibility toolbar { __typename ...tripsUISheetToolbar } content { __typename ...tripsUICancellationPolicyContent } }  fragment tripsUICancellationPolicyDetailsButton on TripsUIViewPolicyDetailsButton { button { __typename ...tripsUIButton } action { __typename ...tripsUICancellationPolicyDetailsSheet } }  fragment tripCancellationPolicySuccessResponse on TripsUICancellationPolicySuccessResponse { content { __typename ...tripsUICancellationPolicyContent } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } manageBookingButton { __typename ...tripsUIManageBookingButton } trackRefundButton { __typename ...tripsUITrackRefundButton } viewPolicyDetailsButton { __typename ...tripsUICancellationPolicyDetailsButton } }  fragment tripsUIRefreshAction on TripsUIRefreshAction { accessibility analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } primary }  fragment tripCancellationPolicyFailureResponse on TripsUICancellationPolicyFailureResponse { text refreshAction { __typename ...tripsUIRefreshAction } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripCancellationPolicyQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lp70/a$b;", "Lma/y0$a;", "Lp70/a$c;", "tripsCancellationPolicy", "<init>", "(Lp70/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lp70/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp70/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p70.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCancellationPolicy tripsCancellationPolicy;

        public Data(@NotNull TripsCancellationPolicy tripsCancellationPolicy) {
            Intrinsics.checkNotNullParameter(tripsCancellationPolicy, "tripsCancellationPolicy");
            this.tripsCancellationPolicy = tripsCancellationPolicy;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCancellationPolicy getTripsCancellationPolicy() {
            return this.tripsCancellationPolicy;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripsCancellationPolicy, ((Data) other).tripsCancellationPolicy);
        }

        public int hashCode() {
            return this.tripsCancellationPolicy.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripsCancellationPolicy=" + this.tripsCancellationPolicy + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripCancellationPolicyQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lp70/a$c;", "", "", "__typename", "Lr70/e;", "tripCancellationPolicySuccessResponse", "Lr70/a;", "tripCancellationPolicyFailureResponse", "<init>", "(Ljava/lang/String;Lr70/e;Lr70/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lr70/e;", "()Lr70/e;", "Lr70/a;", "()Lr70/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p70.a$c, reason: from toString */
    public static final /* data */ class TripsCancellationPolicy {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripCancellationPolicyFailureResponse tripCancellationPolicyFailureResponse;

        public TripsCancellationPolicy(@NotNull String __typename, TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, TripCancellationPolicyFailureResponse tripCancellationPolicyFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripCancellationPolicySuccessResponse = tripCancellationPolicySuccessResponse;
            this.tripCancellationPolicyFailureResponse = tripCancellationPolicyFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripCancellationPolicyFailureResponse getTripCancellationPolicyFailureResponse() {
            return this.tripCancellationPolicyFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final TripCancellationPolicySuccessResponse getTripCancellationPolicySuccessResponse() {
            return this.tripCancellationPolicySuccessResponse;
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
            if (!(other instanceof TripsCancellationPolicy)) {
                return false;
            }
            TripsCancellationPolicy tripsCancellationPolicy = (TripsCancellationPolicy) other;
            return Intrinsics.m123810e(this.__typename, tripsCancellationPolicy.__typename) && Intrinsics.m123810e(this.tripCancellationPolicySuccessResponse, tripsCancellationPolicy.tripCancellationPolicySuccessResponse) && Intrinsics.m123810e(this.tripCancellationPolicyFailureResponse, tripsCancellationPolicy.tripCancellationPolicyFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse = this.tripCancellationPolicySuccessResponse;
            int iHashCode2 = (iHashCode + (tripCancellationPolicySuccessResponse == null ? 0 : tripCancellationPolicySuccessResponse.hashCode())) * 31;
            TripCancellationPolicyFailureResponse tripCancellationPolicyFailureResponse = this.tripCancellationPolicyFailureResponse;
            return iHashCode2 + (tripCancellationPolicyFailureResponse != null ? tripCancellationPolicyFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsCancellationPolicy(__typename=" + this.__typename + ", tripCancellationPolicySuccessResponse=" + this.tripCancellationPolicySuccessResponse + ", tripCancellationPolicyFailureResponse=" + this.tripCancellationPolicyFailureResponse + ")";
        }
    }

    public SharedUIAndroid_TripCancellationPolicyQuery(@NotNull ContextInput context, @NotNull TripViewIdInput primaryId, @NotNull AbstractC46506w0<TripViewIdInput> secondaryId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(secondaryId, "secondaryId");
        this.context = context;
        this.primaryId = primaryId;
        this.secondaryId = secondaryId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C62078a.f246866a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripViewIdInput getPrimaryId() {
        return this.primaryId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TripViewIdInput> m186591c() {
        return this.secondaryId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m186592a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripCancellationPolicyQuery)) {
            return false;
        }
        SharedUIAndroid_TripCancellationPolicyQuery sharedUIAndroid_TripCancellationPolicyQuery = (SharedUIAndroid_TripCancellationPolicyQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripCancellationPolicyQuery.context) && Intrinsics.m123810e(this.primaryId, sharedUIAndroid_TripCancellationPolicyQuery.primaryId) && Intrinsics.m123810e(this.secondaryId, sharedUIAndroid_TripCancellationPolicyQuery.secondaryId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.primaryId.hashCode()) * 31) + this.secondaryId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "060c785f4505a092979daa6e1621c328e72b6dc615401898876d125516b096cf";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripCancellationPolicyQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C71852a.f288015a.m224247a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C62080c.f246872a.m193473a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripCancellationPolicyQuery(context=" + this.context + ", primaryId=" + this.primaryId + ", secondaryId=" + this.secondaryId + ")";
    }
}
