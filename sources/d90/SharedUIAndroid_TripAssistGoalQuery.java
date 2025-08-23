package d90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import e90.C24340a;
import e90.C24342c;
import f90.TripAssistGoalFailureResponse;
import f90.TripAssistGoalSuccessResponse;
import h90.C31573a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.aq3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripAssistGoalQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003),&B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010\f¨\u0006/"}, m122960d2 = {"Ld90/a;", "Lma/y0;", "Ld90/a$b;", "Lmd0/u40;", "context", "Lmd0/aq3;", "tripAssistGoalType", "", "tripViewId", "<init>", "(Lmd0/u40;Lmd0/aq3;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/aq3;", "()Lmd0/aq3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripAssistGoalQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f73704e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final aq3 tripAssistGoalType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripViewId;

    /* compiled from: SharedUIAndroid_TripAssistGoalQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ld90/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d90.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m62761a() {
            return "query SharedUIAndroid_TripAssistGoalQuery($context: ContextInput!, $tripAssistGoalType: TripAssistGoalType!, $tripViewId: String!) { tripAssistGoal(context: $context, tripAssistGoalType: $tripAssistGoalType, tripViewId: $tripViewId) { __typename ...tripAssistGoalSuccessResponse ...tripAssistGoalFailureResponse } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUILinkActionWithUisPrimeAnalytics on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsUITextLinkAction on TripsUITextLinkAction { __typename text action { __typename resource { value } ...tripsUILinkActionWithUisPrimeAnalytics } }  fragment tripAssistGoalMessagingCardAction on TripAssistGoalMessagingCardAction { __typename ...tripsUITextLinkAction }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment illustration on Illustration { url id description egdsElementId }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsMessagingCard on TripsMessagingCard { heading message accessibility graphic { __typename ... on Icon { __typename ...iconFragment } ... on Illustration { __typename ...illustration } } analytics { __typename ...uisPrimeClientSideAnalytics } background trailingGraphic { __typename ... on Icon { __typename ...iconFragment } } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripAssistGoalMessagingCard on TripAssistGoalMessagingCard { actions { __typename ...tripAssistGoalMessagingCardAction } card { __typename ...tripsMessagingCard } }  fragment tripAssistGoalSuccessResponse on TripAssistGoalSuccessResponse { heading tasks { __typename ...tripAssistGoalMessagingCard } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment tripsUIRefreshAction on TripsUIRefreshAction { accessibility analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } primary }  fragment tripAssistGoalFailureResponse on TripAssistGoalFailureResponse { accessibility impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } primary refreshButton { __typename ...tripsUIRefreshAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripAssistGoalQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ld90/a$b;", "Lma/y0$a;", "Ld90/a$c;", "tripAssistGoal", "<init>", "(Ld90/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ld90/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ld90/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d90.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripAssistGoal tripAssistGoal;

        public Data(@NotNull TripAssistGoal tripAssistGoal) {
            Intrinsics.checkNotNullParameter(tripAssistGoal, "tripAssistGoal");
            this.tripAssistGoal = tripAssistGoal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripAssistGoal getTripAssistGoal() {
            return this.tripAssistGoal;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripAssistGoal, ((Data) other).tripAssistGoal);
        }

        public int hashCode() {
            return this.tripAssistGoal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripAssistGoal=" + this.tripAssistGoal + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripAssistGoalQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ld90/a$c;", "", "", "__typename", "Lf90/k;", "tripAssistGoalSuccessResponse", "Lf90/a;", "tripAssistGoalFailureResponse", "<init>", "(Ljava/lang/String;Lf90/k;Lf90/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lf90/k;", "()Lf90/k;", "Lf90/a;", "()Lf90/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d90.a$c, reason: from toString */
    public static final /* data */ class TripAssistGoal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripAssistGoalSuccessResponse tripAssistGoalSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripAssistGoalFailureResponse tripAssistGoalFailureResponse;

        public TripAssistGoal(@NotNull String __typename, TripAssistGoalSuccessResponse tripAssistGoalSuccessResponse, TripAssistGoalFailureResponse tripAssistGoalFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripAssistGoalSuccessResponse = tripAssistGoalSuccessResponse;
            this.tripAssistGoalFailureResponse = tripAssistGoalFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripAssistGoalFailureResponse getTripAssistGoalFailureResponse() {
            return this.tripAssistGoalFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final TripAssistGoalSuccessResponse getTripAssistGoalSuccessResponse() {
            return this.tripAssistGoalSuccessResponse;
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
            if (!(other instanceof TripAssistGoal)) {
                return false;
            }
            TripAssistGoal tripAssistGoal = (TripAssistGoal) other;
            return Intrinsics.m123810e(this.__typename, tripAssistGoal.__typename) && Intrinsics.m123810e(this.tripAssistGoalSuccessResponse, tripAssistGoal.tripAssistGoalSuccessResponse) && Intrinsics.m123810e(this.tripAssistGoalFailureResponse, tripAssistGoal.tripAssistGoalFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripAssistGoalSuccessResponse tripAssistGoalSuccessResponse = this.tripAssistGoalSuccessResponse;
            int iHashCode2 = (iHashCode + (tripAssistGoalSuccessResponse == null ? 0 : tripAssistGoalSuccessResponse.hashCode())) * 31;
            TripAssistGoalFailureResponse tripAssistGoalFailureResponse = this.tripAssistGoalFailureResponse;
            return iHashCode2 + (tripAssistGoalFailureResponse != null ? tripAssistGoalFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripAssistGoal(__typename=" + this.__typename + ", tripAssistGoalSuccessResponse=" + this.tripAssistGoalSuccessResponse + ", tripAssistGoalFailureResponse=" + this.tripAssistGoalFailureResponse + ")";
        }
    }

    public SharedUIAndroid_TripAssistGoalQuery(@NotNull ContextInput context, @NotNull aq3 tripAssistGoalType, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripAssistGoalType, "tripAssistGoalType");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.context = context;
        this.tripAssistGoalType = tripAssistGoalType;
        this.tripViewId = tripViewId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C24340a.f86482a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final aq3 getTripAssistGoalType() {
        return this.tripAssistGoalType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m62761a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripAssistGoalQuery)) {
            return false;
        }
        SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQuery = (SharedUIAndroid_TripAssistGoalQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripAssistGoalQuery.context) && this.tripAssistGoalType == sharedUIAndroid_TripAssistGoalQuery.tripAssistGoalType && Intrinsics.m123810e(this.tripViewId, sharedUIAndroid_TripAssistGoalQuery.tripViewId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.tripAssistGoalType.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "22272be88abb292e6b1f04f6ff75c0047a1ee561d042c687d73ecdfcaf2296dd";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripAssistGoalQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31573a.f118602a.m93804a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C24342c.f86488a.m71945a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripAssistGoalQuery(context=" + this.context + ", tripAssistGoalType=" + this.tripAssistGoalType + ", tripViewId=" + this.tripViewId + ")";
    }
}
