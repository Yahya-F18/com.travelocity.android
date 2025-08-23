package f40;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import g40.C28866b;
import g40.C28867c;
import h40.TripsUIAcceptRequestToJoinTripResponse;
import j40.C36116a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_acceptRequestToJoinTripQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003'%(B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b(\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006,"}, m122960d2 = {"Lf40/a;", "Lma/y0;", "Lf40/a$c;", "", "tripId", "requestToJoinId", "Lmd0/u40;", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/u40;", "()Lmd0/u40;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f40.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_acceptRequestToJoinTripQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f95727e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String requestToJoinId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: SharedUIAndroid_acceptRequestToJoinTripQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lf40/a$a;", "", "", "__typename", "Lh40/o;", "tripsUIAcceptRequestToJoinTripResponse", "<init>", "(Ljava/lang/String;Lh40/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lh40/o;", "()Lh40/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f40.a$a, reason: from toString */
    public static final /* data */ class AcceptRequestToJoinTrip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIAcceptRequestToJoinTripResponse tripsUIAcceptRequestToJoinTripResponse;

        public AcceptRequestToJoinTrip(@NotNull String __typename, @NotNull TripsUIAcceptRequestToJoinTripResponse tripsUIAcceptRequestToJoinTripResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIAcceptRequestToJoinTripResponse, "tripsUIAcceptRequestToJoinTripResponse");
            this.__typename = __typename;
            this.tripsUIAcceptRequestToJoinTripResponse = tripsUIAcceptRequestToJoinTripResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIAcceptRequestToJoinTripResponse getTripsUIAcceptRequestToJoinTripResponse() {
            return this.tripsUIAcceptRequestToJoinTripResponse;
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
            if (!(other instanceof AcceptRequestToJoinTrip)) {
                return false;
            }
            AcceptRequestToJoinTrip acceptRequestToJoinTrip = (AcceptRequestToJoinTrip) other;
            return Intrinsics.m123810e(this.__typename, acceptRequestToJoinTrip.__typename) && Intrinsics.m123810e(this.tripsUIAcceptRequestToJoinTripResponse, acceptRequestToJoinTrip.tripsUIAcceptRequestToJoinTripResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIAcceptRequestToJoinTripResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "AcceptRequestToJoinTrip(__typename=" + this.__typename + ", tripsUIAcceptRequestToJoinTripResponse=" + this.tripsUIAcceptRequestToJoinTripResponse + ")";
        }
    }

    /* compiled from: SharedUIAndroid_acceptRequestToJoinTripQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lf40/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f40.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m78270a() {
            return "query SharedUIAndroid_acceptRequestToJoinTripQuery($tripId: String!, $requestToJoinId: String!, $context: ContextInput!) { acceptRequestToJoinTrip(tripId: $tripId, requestToJoinId: $requestToJoinId, context: $context) { __typename ...tripsUIAcceptRequestToJoinTripResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIAcceptRequestToJoinTripPrimer on TripsUIAcceptRequestToJoinTripPrimer { requestToJoinId tripId }  fragment tripsUIAcceptRequestToJoinTripButton on TripsUIAcceptRequestToJoinTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIAcceptRequestToJoinTripPrimer } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDeclineRequestToJoinTripButton on TripsUIDeclineRequestToJoinTripButton { button { __typename ...tripsUIButton } toast { __typename ...tripsUIToast } }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIAcceptRequestToJoinTripDialog on TripsUIAcceptRequestToJoinTripDialog { acceptButton { __typename ...tripsUIAcceptRequestToJoinTripButton } declineButton { __typename ...tripsUIDeclineRequestToJoinTripButton } dialog { __typename ...tripsUIDialog } primary secondaries }  fragment tripsUIAcceptRequestToJoinTripFailureResponse on TripsUIAcceptRequestToJoinTripFailureResponse { toast { __typename ...tripsUIToast } }  fragment tripsUIAcceptRequestToJoinTripResponse on TripsUIAcceptRequestToJoinTripResponse { __typename ...tripsUIAcceptRequestToJoinTripDialog ...tripsUIAcceptRequestToJoinTripFailureResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_acceptRequestToJoinTripQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lf40/a$c;", "Lma/y0$a;", "Lf40/a$a;", "acceptRequestToJoinTrip", "<init>", "(Lf40/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lf40/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lf40/a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f40.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AcceptRequestToJoinTrip acceptRequestToJoinTrip;

        public Data(@NotNull AcceptRequestToJoinTrip acceptRequestToJoinTrip) {
            Intrinsics.checkNotNullParameter(acceptRequestToJoinTrip, "acceptRequestToJoinTrip");
            this.acceptRequestToJoinTrip = acceptRequestToJoinTrip;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AcceptRequestToJoinTrip getAcceptRequestToJoinTrip() {
            return this.acceptRequestToJoinTrip;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.acceptRequestToJoinTrip, ((Data) other).acceptRequestToJoinTrip);
        }

        public int hashCode() {
            return this.acceptRequestToJoinTrip.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(acceptRequestToJoinTrip=" + this.acceptRequestToJoinTrip + ")";
        }
    }

    public SharedUIAndroid_acceptRequestToJoinTripQuery(@NotNull String tripId, @NotNull String requestToJoinId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(requestToJoinId, "requestToJoinId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.tripId = tripId;
        this.requestToJoinId = requestToJoinId;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C28866b.f107053a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRequestToJoinId() {
        return this.requestToJoinId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m78270a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_acceptRequestToJoinTripQuery)) {
            return false;
        }
        SharedUIAndroid_acceptRequestToJoinTripQuery sharedUIAndroid_acceptRequestToJoinTripQuery = (SharedUIAndroid_acceptRequestToJoinTripQuery) other;
        return Intrinsics.m123810e(this.tripId, sharedUIAndroid_acceptRequestToJoinTripQuery.tripId) && Intrinsics.m123810e(this.requestToJoinId, sharedUIAndroid_acceptRequestToJoinTripQuery.requestToJoinId) && Intrinsics.m123810e(this.context, sharedUIAndroid_acceptRequestToJoinTripQuery.context);
    }

    public int hashCode() {
        return (((this.tripId.hashCode() * 31) + this.requestToJoinId.hashCode()) * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "72bb2255fbb0c41589fdded8bfcdb3e1741f90590afc4c45cbf91f1f35228a48";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_acceptRequestToJoinTripQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C36116a.f138582a.m108146a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C28867c.f107056a.m85995a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_acceptRequestToJoinTripQuery(tripId=" + this.tripId + ", requestToJoinId=" + this.requestToJoinId + ", context=" + this.context + ")";
    }
}
