package wa0;

import ab0.C0424a;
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
import md0.TripsUITripItemContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import xa0.C81901a;
import xa0.C81903c;
import ya0.TripsUIPlanningFailureResponse;
import ya0.TripsUIPlanningSuccessResponse;
import ya0.TripsUIPlanningUnauthenticatedResponse;

/* compiled from: SharedUIAndroid_TripPlanningQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003),&B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006-"}, m122960d2 = {"Lwa0/a;", "Lma/y0;", "Lwa0/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/ln4;", "tripItemContext", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wa0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripPlanningQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f324422d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUITripItemContextInput> tripItemContext;

    /* compiled from: SharedUIAndroid_TripPlanningQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwa0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wa0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248115a() {
            return "query SharedUIAndroid_TripPlanningQuery($context: ContextInput!, $tripItemContext: TripsUITripItemContextInput) { tripPlanning(context: $context, tripItemContext: $tripItemContext) { __typename ...tripsUIPlanningFailureResponse ...tripsUIPlanningUnauthenticatedResponse ...tripsUIPlanningSuccessResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUIPlanningFailureResponse on TripsUIPlanningFailureResponse { primary tryAgainButton { __typename ...tripsUIPrimaryButton } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment tripsUILinkButton on TripsUILinkButton { button { __typename ...tripsUIButton } action { __typename ...uiLinkAction } }  fragment tripsUIPlanningUnauthenticatedResponse on TripsUIPlanningUnauthenticatedResponse { primary signInButton { __typename ...tripsUILinkButton } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUITripContext on TripsUITripContext { fromTripId toTripId }  fragment tripsUIUpdateTripItemTripPrimer on TripsUIUpdateTripItemTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUIPlanningTripCard on TripsUIPlanningTripCard { accessibility image { __typename ...image } primary secondaries saveIcon { __typename ...icon } action { __typename ...tripsUIUpdateTripItemTripPrimer } analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsUIPlanningSuccessResponse on TripsUIPlanningSuccessResponse { primary cards { __typename ...tripsUIPlanningTripCard } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripPlanningQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwa0/a$b;", "Lma/y0$a;", "Lwa0/a$c;", "tripPlanning", "<init>", "(Lwa0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwa0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwa0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wa0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripPlanning tripPlanning;

        public Data(@NotNull TripPlanning tripPlanning) {
            Intrinsics.checkNotNullParameter(tripPlanning, "tripPlanning");
            this.tripPlanning = tripPlanning;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripPlanning getTripPlanning() {
            return this.tripPlanning;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripPlanning, ((Data) other).tripPlanning);
        }

        public int hashCode() {
            return this.tripPlanning.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripPlanning=" + this.tripPlanning + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripPlanningQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwa0/a$c;", "", "", "__typename", "Lya0/a;", "tripsUIPlanningFailureResponse", "Lya0/m;", "tripsUIPlanningUnauthenticatedResponse", "Lya0/d;", "tripsUIPlanningSuccessResponse", "<init>", "(Ljava/lang/String;Lya0/a;Lya0/m;Lya0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lya0/a;", "()Lya0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lya0/m;", "()Lya0/m;", "Lya0/d;", "()Lya0/d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wa0.a$c, reason: from toString */
    public static final /* data */ class TripPlanning {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIPlanningUnauthenticatedResponse tripsUIPlanningUnauthenticatedResponse;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponse;

        public TripPlanning(@NotNull String __typename, TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse, TripsUIPlanningUnauthenticatedResponse tripsUIPlanningUnauthenticatedResponse, TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIPlanningFailureResponse = tripsUIPlanningFailureResponse;
            this.tripsUIPlanningUnauthenticatedResponse = tripsUIPlanningUnauthenticatedResponse;
            this.tripsUIPlanningSuccessResponse = tripsUIPlanningSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIPlanningFailureResponse getTripsUIPlanningFailureResponse() {
            return this.tripsUIPlanningFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIPlanningSuccessResponse getTripsUIPlanningSuccessResponse() {
            return this.tripsUIPlanningSuccessResponse;
        }

        /* renamed from: c, reason: from getter */
        public final TripsUIPlanningUnauthenticatedResponse getTripsUIPlanningUnauthenticatedResponse() {
            return this.tripsUIPlanningUnauthenticatedResponse;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripPlanning)) {
                return false;
            }
            TripPlanning tripPlanning = (TripPlanning) other;
            return Intrinsics.m123810e(this.__typename, tripPlanning.__typename) && Intrinsics.m123810e(this.tripsUIPlanningFailureResponse, tripPlanning.tripsUIPlanningFailureResponse) && Intrinsics.m123810e(this.tripsUIPlanningUnauthenticatedResponse, tripPlanning.tripsUIPlanningUnauthenticatedResponse) && Intrinsics.m123810e(this.tripsUIPlanningSuccessResponse, tripPlanning.tripsUIPlanningSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse = this.tripsUIPlanningFailureResponse;
            int iHashCode2 = (iHashCode + (tripsUIPlanningFailureResponse == null ? 0 : tripsUIPlanningFailureResponse.hashCode())) * 31;
            TripsUIPlanningUnauthenticatedResponse tripsUIPlanningUnauthenticatedResponse = this.tripsUIPlanningUnauthenticatedResponse;
            int iHashCode3 = (iHashCode2 + (tripsUIPlanningUnauthenticatedResponse == null ? 0 : tripsUIPlanningUnauthenticatedResponse.hashCode())) * 31;
            TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponse = this.tripsUIPlanningSuccessResponse;
            return iHashCode3 + (tripsUIPlanningSuccessResponse != null ? tripsUIPlanningSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripPlanning(__typename=" + this.__typename + ", tripsUIPlanningFailureResponse=" + this.tripsUIPlanningFailureResponse + ", tripsUIPlanningUnauthenticatedResponse=" + this.tripsUIPlanningUnauthenticatedResponse + ", tripsUIPlanningSuccessResponse=" + this.tripsUIPlanningSuccessResponse + ")";
        }
    }

    public SharedUIAndroid_TripPlanningQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<TripsUITripItemContextInput> tripItemContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripItemContext, "tripItemContext");
        this.context = context;
        this.tripItemContext = tripItemContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C81901a.f338726a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<TripsUITripItemContextInput> m248114b() {
        return this.tripItemContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248115a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripPlanningQuery)) {
            return false;
        }
        SharedUIAndroid_TripPlanningQuery sharedUIAndroid_TripPlanningQuery = (SharedUIAndroid_TripPlanningQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripPlanningQuery.context) && Intrinsics.m123810e(this.tripItemContext, sharedUIAndroid_TripPlanningQuery.tripItemContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.tripItemContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d50ec4fb7c64cf0873d3419a2b23988ee24df2fe7c9c34225c0c009e681c2cb7";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripPlanningQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C0424a.f2032a.m1232a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81903c.f338732a.m259377a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripPlanningQuery(context=" + this.context + ", tripItemContext=" + this.tripItemContext + ")";
    }
}
