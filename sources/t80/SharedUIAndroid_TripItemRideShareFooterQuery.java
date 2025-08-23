package t80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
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
import md0.TripsUIRideShareLocationInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import u80.C75060a;
import u80.C75063d;
import v80.TripsUITripItemRideShareFooterResponse;
import x80.C81821a;

/* compiled from: SharedUIAndroid_TripItemRideShareFooterQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,./)BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010\u000fR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b.\u00101\u001a\u0004\b/\u00102R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u00102¨\u00064"}, m122960d2 = {"Lt80/a;", "Lma/y0;", "Lt80/a$b;", "Lmd0/u40;", "context", "", "tripId", "tripItemId", "Lma/w0;", "Lmd0/ak4;", "pickupLocation", "dropoffLocation", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t80.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItemRideShareFooterQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f288164g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripItemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUIRideShareLocationInput> pickupLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUIRideShareLocationInput> dropoffLocation;

    /* compiled from: SharedUIAndroid_TripItemRideShareFooterQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lt80/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m224313a() {
            return "query SharedUIAndroid_TripItemRideShareFooter($context: ContextInput!, $tripId: String!, $tripItemId: String!, $pickupLocation: TripsUIRideShareLocationInput, $dropoffLocation: TripsUIRideShareLocationInput) { tripItemRideShare(context: $context, tripId: $tripId, tripItemId: $tripItemId) { footer(pickupLocation: $pickupLocation, dropoffLocation: $dropoffLocation) { __typename ...tripsUITripItemRideShareFooterResponse } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITripItemRideShareFooterResponse on TripsUITripItemRideShareFooterResponse { button { __typename ...tripsUIButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItemRideShareFooterQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lt80/a$b;", "Lma/y0$a;", "Lt80/a$d;", "tripItemRideShare", "<init>", "(Lt80/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lt80/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt80/a$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemRideShare tripItemRideShare;

        public Data(@NotNull TripItemRideShare tripItemRideShare) {
            Intrinsics.checkNotNullParameter(tripItemRideShare, "tripItemRideShare");
            this.tripItemRideShare = tripItemRideShare;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemRideShare getTripItemRideShare() {
            return this.tripItemRideShare;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItemRideShare, ((Data) other).tripItemRideShare);
        }

        public int hashCode() {
            return this.tripItemRideShare.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItemRideShare=" + this.tripItemRideShare + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemRideShareFooterQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt80/a$c;", "", "", "__typename", "Lv80/v;", "tripsUITripItemRideShareFooterResponse", "<init>", "(Ljava/lang/String;Lv80/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv80/v;", "()Lv80/v;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.a$c, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITripItemRideShareFooterResponse tripsUITripItemRideShareFooterResponse;

        public Footer(@NotNull String __typename, @NotNull TripsUITripItemRideShareFooterResponse tripsUITripItemRideShareFooterResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITripItemRideShareFooterResponse, "tripsUITripItemRideShareFooterResponse");
            this.__typename = __typename;
            this.tripsUITripItemRideShareFooterResponse = tripsUITripItemRideShareFooterResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITripItemRideShareFooterResponse getTripsUITripItemRideShareFooterResponse() {
            return this.tripsUITripItemRideShareFooterResponse;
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
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.tripsUITripItemRideShareFooterResponse, footer.tripsUITripItemRideShareFooterResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITripItemRideShareFooterResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", tripsUITripItemRideShareFooterResponse=" + this.tripsUITripItemRideShareFooterResponse + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemRideShareFooterQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lt80/a$d;", "", "Lt80/a$c;", "footer", "<init>", "(Lt80/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt80/a$c;", "()Lt80/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t80.a$d, reason: from toString */
    public static final /* data */ class TripItemRideShare {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Footer footer;

        public TripItemRideShare(@NotNull Footer footer) {
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.footer = footer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripItemRideShare) && Intrinsics.m123810e(this.footer, ((TripItemRideShare) other).footer);
        }

        public int hashCode() {
            return this.footer.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItemRideShare(footer=" + this.footer + ")";
        }
    }

    public SharedUIAndroid_TripItemRideShareFooterQuery(@NotNull ContextInput context, @NotNull String tripId, @NotNull String tripItemId, @NotNull AbstractC46506w0<TripsUIRideShareLocationInput> pickupLocation, @NotNull AbstractC46506w0<TripsUIRideShareLocationInput> dropoffLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(pickupLocation, "pickupLocation");
        Intrinsics.checkNotNullParameter(dropoffLocation, "dropoffLocation");
        this.context = context;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C75060a.f303075a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<TripsUIRideShareLocationInput> m224309b() {
        return this.dropoffLocation;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TripsUIRideShareLocationInput> m224310c() {
        return this.pickupLocation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m224313a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItemRideShareFooterQuery)) {
            return false;
        }
        SharedUIAndroid_TripItemRideShareFooterQuery sharedUIAndroid_TripItemRideShareFooterQuery = (SharedUIAndroid_TripItemRideShareFooterQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItemRideShareFooterQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripItemRideShareFooterQuery.tripId) && Intrinsics.m123810e(this.tripItemId, sharedUIAndroid_TripItemRideShareFooterQuery.tripItemId) && Intrinsics.m123810e(this.pickupLocation, sharedUIAndroid_TripItemRideShareFooterQuery.pickupLocation) && Intrinsics.m123810e(this.dropoffLocation, sharedUIAndroid_TripItemRideShareFooterQuery.dropoffLocation);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.pickupLocation.hashCode()) * 31) + this.dropoffLocation.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "53ce0249bf22aebf9d7ea8eddb024b09a1f529aa2bb508c87f30ada8037a1c9c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItemRideShareFooter";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C81821a.f338378a.m259204a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C75063d.f303084a.m235310a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItemRideShareFooterQuery(context=" + this.context + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", pickupLocation=" + this.pickupLocation + ", dropoffLocation=" + this.dropoffLocation + ")";
    }
}
