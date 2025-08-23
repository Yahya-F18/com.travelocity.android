package hc0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ic0.C34034f;
import ic0.C34036h;
import java.io.IOException;
import jc0.TripsUICustomerNotificationPrimer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lc0.C43610b;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import md0.z04;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripsPrimersCustomerNotificationQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,0*'B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lhc0/b;", "Lma/y0;", "Lhc0/b$c;", "Lmd0/u40;", "context", "Lmd0/z04;", "tripsScreen", "Lma/w0;", "", "tripId", "<init>", "(Lmd0/u40;Lmd0/z04;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/z04;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/z04;", "Lma/w0;", "()Lma/w0;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hc0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripsPrimersCustomerNotificationQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f119595e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final z04 tripsScreen;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripId;

    /* compiled from: SharedUIAndroid_TripsPrimersCustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhc0/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m94444a() {
            return "query SharedUIAndroid_TripsPrimersCustomerNotificationQuery($context: ContextInput!, $tripsScreen: TripsScreen!, $tripId: String) { tripsPrimer(context: $context, tripsScreen: $tripsScreen) { customerNotification(tripId: $tripId) { __typename ...tripsUICustomerNotificationPrimer } } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsJourneyCriteriaLocation on TripsUICustomerNotificationOptionalContextJourneyCriteriaLocation { airportTLA propertyId regionId }  fragment tripsJourneyCriteria on TripsUICustomerNotificationOptionalContextJourneyCriteria { dateRange { __typename ...dateRange } destination { __typename ...tripsJourneyCriteriaLocation } origin { __typename ...tripsJourneyCriteriaLocation } tripScheduleChangeStatus }  fragment tripContext on TripsUICustomerNotificationTripContext { tripId itemId }  fragment tripsUICustomerNotificationOptionalContext on TripsUICustomerNotificationOptionalContext { itineraryNumber journeyCriteria { __typename ...tripsJourneyCriteria } regionId tripContext { __typename ...tripContext } }  fragment tripsUICustomerNotificationPrimer on TripsUICustomerNotificationPrimer { funnelLocation lineOfBusiness notificationLocation optionalContext { __typename ...tripsUICustomerNotificationOptionalContext } xPageId }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripsPrimersCustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhc0/b$b;", "", "", "__typename", "Ljc0/n;", "tripsUICustomerNotificationPrimer", "<init>", "(Ljava/lang/String;Ljc0/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljc0/n;", "()Ljc0/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.b$b, reason: from toString */
    public static final /* data */ class CustomerNotification {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICustomerNotificationPrimer tripsUICustomerNotificationPrimer;

        public CustomerNotification(@NotNull String __typename, @NotNull TripsUICustomerNotificationPrimer tripsUICustomerNotificationPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICustomerNotificationPrimer, "tripsUICustomerNotificationPrimer");
            this.__typename = __typename;
            this.tripsUICustomerNotificationPrimer = tripsUICustomerNotificationPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICustomerNotificationPrimer getTripsUICustomerNotificationPrimer() {
            return this.tripsUICustomerNotificationPrimer;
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
            if (!(other instanceof CustomerNotification)) {
                return false;
            }
            CustomerNotification customerNotification = (CustomerNotification) other;
            return Intrinsics.m123810e(this.__typename, customerNotification.__typename) && Intrinsics.m123810e(this.tripsUICustomerNotificationPrimer, customerNotification.tripsUICustomerNotificationPrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICustomerNotificationPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomerNotification(__typename=" + this.__typename + ", tripsUICustomerNotificationPrimer=" + this.tripsUICustomerNotificationPrimer + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripsPrimersCustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhc0/b$c;", "Lma/y0$a;", "Lhc0/b$d;", "tripsPrimer", "<init>", "(Lhc0/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhc0/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhc0/b$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPrimer tripsPrimer;

        public Data(@NotNull TripsPrimer tripsPrimer) {
            Intrinsics.checkNotNullParameter(tripsPrimer, "tripsPrimer");
            this.tripsPrimer = tripsPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPrimer getTripsPrimer() {
            return this.tripsPrimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripsPrimer, ((Data) other).tripsPrimer);
        }

        public int hashCode() {
            return this.tripsPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripsPrimer=" + this.tripsPrimer + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripsPrimersCustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhc0/b$d;", "", "Lhc0/b$b;", "customerNotification", "<init>", "(Lhc0/b$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhc0/b$b;", "()Lhc0/b$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hc0.b$d, reason: from toString */
    public static final /* data */ class TripsPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotification customerNotification;

        public TripsPrimer(@NotNull CustomerNotification customerNotification) {
            Intrinsics.checkNotNullParameter(customerNotification, "customerNotification");
            this.customerNotification = customerNotification;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotification getCustomerNotification() {
            return this.customerNotification;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsPrimer) && Intrinsics.m123810e(this.customerNotification, ((TripsPrimer) other).customerNotification);
        }

        public int hashCode() {
            return this.customerNotification.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsPrimer(customerNotification=" + this.customerNotification + ")";
        }
    }

    public SharedUIAndroid_TripsPrimersCustomerNotificationQuery(@NotNull ContextInput context, @NotNull z04 tripsScreen, @NotNull AbstractC46506w0<String> tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.context = context;
        this.tripsScreen = tripsScreen;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C34034f.f129257a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m94442b() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m94444a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripsPrimersCustomerNotificationQuery)) {
            return false;
        }
        SharedUIAndroid_TripsPrimersCustomerNotificationQuery sharedUIAndroid_TripsPrimersCustomerNotificationQuery = (SharedUIAndroid_TripsPrimersCustomerNotificationQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripsPrimersCustomerNotificationQuery.context) && this.tripsScreen == sharedUIAndroid_TripsPrimersCustomerNotificationQuery.tripsScreen && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripsPrimersCustomerNotificationQuery.tripId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.tripsScreen.hashCode()) * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b5118985ebf4a5927592b70b6e76b62edfd0af3895472d71e7d8f8d0cf9d5cf5";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripsPrimersCustomerNotificationQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C43610b.f174634a.m137014a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C34036h.f129263a.m101378a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripsPrimersCustomerNotificationQuery(context=" + this.context + ", tripsScreen=" + this.tripsScreen + ", tripId=" + this.tripId + ")";
    }
}
