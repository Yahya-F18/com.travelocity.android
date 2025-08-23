package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySeatContentFragment.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\f \")1.\u001d+2$-03BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b \u0010&R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b$\u0010,R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b)\u0010\u0014R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,¨\u00064"}, m122960d2 = {"Las/j1;", "Lma/m0;", "Las/j1$e;", "seatMapGridDetails", "Las/j1$a;", "cabinToastMessages", "Las/j1$g;", "seatSelectionMessages", "", "Las/j1$c;", "displayAnalytics", "Las/j1$i;", "seatsConfirmedDetails", "", "__typename", "Las/j1$d;", "egcsDisplayAnalytics", "<init>", "(Las/j1$e;Las/j1$a;Las/j1$g;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Las/j1$e;", "()Las/j1$e;", "e", "Las/j1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Las/j1$a;", PhoneLaunchActivity.TAG, "Las/j1$g;", "()Las/j1$g;", "getSeatSelectionMessages$annotations", "()V", "g", "Ljava/util/List;", "b", "()Ljava/util/List;", "h", "i", "Ljava/lang/String;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "k", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.j1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySeatContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatMapGridDetails seatMapGridDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CabinToastMessages cabinToastMessages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatSelectionMessages seatSelectionMessages;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<SeatsConfirmedDetail> seatsConfirmedDetails;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Las/j1$a;", "", "Las/j1$b;", "continueSeatSelectionMessage", "Las/j1$l;", "selectSeatForNextFlightMessage", "<init>", "(Las/j1$b;Las/j1$l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Las/j1$b;", "()Las/j1$b;", "b", "Las/j1$l;", "()Las/j1$l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$a, reason: from toString */
    public static final /* data */ class CabinToastMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContinueSeatSelectionMessage continueSeatSelectionMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectSeatForNextFlightMessage selectSeatForNextFlightMessage;

        public CabinToastMessages(@NotNull ContinueSeatSelectionMessage continueSeatSelectionMessage, @NotNull SelectSeatForNextFlightMessage selectSeatForNextFlightMessage) {
            Intrinsics.checkNotNullParameter(continueSeatSelectionMessage, "continueSeatSelectionMessage");
            Intrinsics.checkNotNullParameter(selectSeatForNextFlightMessage, "selectSeatForNextFlightMessage");
            this.continueSeatSelectionMessage = continueSeatSelectionMessage;
            this.selectSeatForNextFlightMessage = selectSeatForNextFlightMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ContinueSeatSelectionMessage getContinueSeatSelectionMessage() {
            return this.continueSeatSelectionMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SelectSeatForNextFlightMessage getSelectSeatForNextFlightMessage() {
            return this.selectSeatForNextFlightMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CabinToastMessages)) {
                return false;
            }
            CabinToastMessages cabinToastMessages = (CabinToastMessages) other;
            return Intrinsics.m123810e(this.continueSeatSelectionMessage, cabinToastMessages.continueSeatSelectionMessage) && Intrinsics.m123810e(this.selectSeatForNextFlightMessage, cabinToastMessages.selectSeatForNextFlightMessage);
        }

        public int hashCode() {
            return (this.continueSeatSelectionMessage.hashCode() * 31) + this.selectSeatForNextFlightMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "CabinToastMessages(continueSeatSelectionMessage=" + this.continueSeatSelectionMessage + ", selectSeatForNextFlightMessage=" + this.selectSeatForNextFlightMessage + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$b;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$b, reason: from toString */
    public static final /* data */ class ContinueSeatSelectionMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public ContinueSeatSelectionMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof ContinueSeatSelectionMessage)) {
                return false;
            }
            ContinueSeatSelectionMessage continueSeatSelectionMessage = (ContinueSeatSelectionMessage) other;
            return Intrinsics.m123810e(this.__typename, continueSeatSelectionMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, continueSeatSelectionMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContinueSeatSelectionMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$d;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$d, reason: from toString */
    public static final /* data */ class EgcsDisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsDisplayAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsDisplayAnalytic)) {
                return false;
            }
            EgcsDisplayAnalytic egcsDisplayAnalytic = (EgcsDisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsDisplayAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsDisplayAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsDisplayAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$e;", "", "", "__typename", "Las/b5;", "flightsSeatMapGridDetailsFragment", "<init>", "(Ljava/lang/String;Las/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/b5;", "()Las/b5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$e, reason: from toString */
    public static final /* data */ class SeatMapGridDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatMapGridDetailsFragment flightsSeatMapGridDetailsFragment;

        public SeatMapGridDetails(@NotNull String __typename, @NotNull FlightsSeatMapGridDetailsFragment flightsSeatMapGridDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatMapGridDetailsFragment, "flightsSeatMapGridDetailsFragment");
            this.__typename = __typename;
            this.flightsSeatMapGridDetailsFragment = flightsSeatMapGridDetailsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatMapGridDetailsFragment getFlightsSeatMapGridDetailsFragment() {
            return this.flightsSeatMapGridDetailsFragment;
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
            if (!(other instanceof SeatMapGridDetails)) {
                return false;
            }
            SeatMapGridDetails seatMapGridDetails = (SeatMapGridDetails) other;
            return Intrinsics.m123810e(this.__typename, seatMapGridDetails.__typename) && Intrinsics.m123810e(this.flightsSeatMapGridDetailsFragment, seatMapGridDetails.flightsSeatMapGridDetailsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatMapGridDetailsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatMapGridDetails(__typename=" + this.__typename + ", flightsSeatMapGridDetailsFragment=" + this.flightsSeatMapGridDetailsFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$f;", "", "", "__typename", "Las/i5;", "flightsSimpleLocalizationTemplateFragment", "<init>", "(Ljava/lang/String;Las/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/i5;", "()Las/i5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$f, reason: from toString */
    public static final /* data */ class SeatSelected {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment;

        public SeatSelected(@NotNull String __typename, @NotNull FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSimpleLocalizationTemplateFragment, "flightsSimpleLocalizationTemplateFragment");
            this.__typename = __typename;
            this.flightsSimpleLocalizationTemplateFragment = flightsSimpleLocalizationTemplateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSimpleLocalizationTemplateFragment getFlightsSimpleLocalizationTemplateFragment() {
            return this.flightsSimpleLocalizationTemplateFragment;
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
            if (!(other instanceof SeatSelected)) {
                return false;
            }
            SeatSelected seatSelected = (SeatSelected) other;
            return Intrinsics.m123810e(this.__typename, seatSelected.__typename) && Intrinsics.m123810e(this.flightsSimpleLocalizationTemplateFragment, seatSelected.flightsSimpleLocalizationTemplateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSimpleLocalizationTemplateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatSelected(__typename=" + this.__typename + ", flightsSimpleLocalizationTemplateFragment=" + this.flightsSimpleLocalizationTemplateFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u000f¨\u0006%"}, m122960d2 = {"Las/j1$g;", "", "Las/j1$f;", "seatSelected", "Las/j1$h;", "seatUnselected", "Las/j1$j;", "seatsSelectedForFlight", "Las/j1$k;", "seatsSelectedForTrip", "", "__typename", "<init>", "(Las/j1$f;Las/j1$h;Las/j1$j;Las/j1$k;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Las/j1$f;", "()Las/j1$f;", "b", "Las/j1$h;", "()Las/j1$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/j1$j;", "()Las/j1$j;", "d", "Las/j1$k;", "()Las/j1$k;", "e", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$g, reason: from toString */
    public static final /* data */ class SeatSelectionMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatSelected seatSelected;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SeatUnselected seatUnselected;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatsSelectedForFlight seatsSelectedForFlight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatsSelectedForTrip seatsSelectedForTrip;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public SeatSelectionMessages(@NotNull SeatSelected seatSelected, SeatUnselected seatUnselected, @NotNull SeatsSelectedForFlight seatsSelectedForFlight, @NotNull SeatsSelectedForTrip seatsSelectedForTrip, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(seatSelected, "seatSelected");
            Intrinsics.checkNotNullParameter(seatsSelectedForFlight, "seatsSelectedForFlight");
            Intrinsics.checkNotNullParameter(seatsSelectedForTrip, "seatsSelectedForTrip");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.seatSelected = seatSelected;
            this.seatUnselected = seatUnselected;
            this.seatsSelectedForFlight = seatsSelectedForFlight;
            this.seatsSelectedForTrip = seatsSelectedForTrip;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SeatSelected getSeatSelected() {
            return this.seatSelected;
        }

        /* renamed from: b, reason: from getter */
        public final SeatUnselected getSeatUnselected() {
            return this.seatUnselected;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final SeatsSelectedForFlight getSeatsSelectedForFlight() {
            return this.seatsSelectedForFlight;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final SeatsSelectedForTrip getSeatsSelectedForTrip() {
            return this.seatsSelectedForTrip;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatSelectionMessages)) {
                return false;
            }
            SeatSelectionMessages seatSelectionMessages = (SeatSelectionMessages) other;
            return Intrinsics.m123810e(this.seatSelected, seatSelectionMessages.seatSelected) && Intrinsics.m123810e(this.seatUnselected, seatSelectionMessages.seatUnselected) && Intrinsics.m123810e(this.seatsSelectedForFlight, seatSelectionMessages.seatsSelectedForFlight) && Intrinsics.m123810e(this.seatsSelectedForTrip, seatSelectionMessages.seatsSelectedForTrip) && Intrinsics.m123810e(this.__typename, seatSelectionMessages.__typename);
        }

        public int hashCode() {
            int iHashCode = this.seatSelected.hashCode() * 31;
            SeatUnselected seatUnselected = this.seatUnselected;
            return ((((((iHashCode + (seatUnselected == null ? 0 : seatUnselected.hashCode())) * 31) + this.seatsSelectedForFlight.hashCode()) * 31) + this.seatsSelectedForTrip.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatSelectionMessages(seatSelected=" + this.seatSelected + ", seatUnselected=" + this.seatUnselected + ", seatsSelectedForFlight=" + this.seatsSelectedForFlight + ", seatsSelectedForTrip=" + this.seatsSelectedForTrip + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$h;", "", "", "__typename", "Las/i5;", "flightsSimpleLocalizationTemplateFragment", "<init>", "(Ljava/lang/String;Las/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/i5;", "()Las/i5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$h, reason: from toString */
    public static final /* data */ class SeatUnselected {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment;

        public SeatUnselected(@NotNull String __typename, @NotNull FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSimpleLocalizationTemplateFragment, "flightsSimpleLocalizationTemplateFragment");
            this.__typename = __typename;
            this.flightsSimpleLocalizationTemplateFragment = flightsSimpleLocalizationTemplateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSimpleLocalizationTemplateFragment getFlightsSimpleLocalizationTemplateFragment() {
            return this.flightsSimpleLocalizationTemplateFragment;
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
            if (!(other instanceof SeatUnselected)) {
                return false;
            }
            SeatUnselected seatUnselected = (SeatUnselected) other;
            return Intrinsics.m123810e(this.__typename, seatUnselected.__typename) && Intrinsics.m123810e(this.flightsSimpleLocalizationTemplateFragment, seatUnselected.flightsSimpleLocalizationTemplateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSimpleLocalizationTemplateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatUnselected(__typename=" + this.__typename + ", flightsSimpleLocalizationTemplateFragment=" + this.flightsSimpleLocalizationTemplateFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$i;", "", "", "__typename", "Las/r3;", "flightsSeatConfirmedDetailsFragment", "<init>", "(Ljava/lang/String;Las/r3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/r3;", "()Las/r3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$i, reason: from toString */
    public static final /* data */ class SeatsConfirmedDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatConfirmedDetailsFragment flightsSeatConfirmedDetailsFragment;

        public SeatsConfirmedDetail(@NotNull String __typename, @NotNull FlightsSeatConfirmedDetailsFragment flightsSeatConfirmedDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatConfirmedDetailsFragment, "flightsSeatConfirmedDetailsFragment");
            this.__typename = __typename;
            this.flightsSeatConfirmedDetailsFragment = flightsSeatConfirmedDetailsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatConfirmedDetailsFragment getFlightsSeatConfirmedDetailsFragment() {
            return this.flightsSeatConfirmedDetailsFragment;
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
            if (!(other instanceof SeatsConfirmedDetail)) {
                return false;
            }
            SeatsConfirmedDetail seatsConfirmedDetail = (SeatsConfirmedDetail) other;
            return Intrinsics.m123810e(this.__typename, seatsConfirmedDetail.__typename) && Intrinsics.m123810e(this.flightsSeatConfirmedDetailsFragment, seatsConfirmedDetail.flightsSeatConfirmedDetailsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatConfirmedDetailsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatsConfirmedDetail(__typename=" + this.__typename + ", flightsSeatConfirmedDetailsFragment=" + this.flightsSeatConfirmedDetailsFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$j;", "", "", "__typename", "Las/i5;", "flightsSimpleLocalizationTemplateFragment", "<init>", "(Ljava/lang/String;Las/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/i5;", "()Las/i5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$j, reason: from toString */
    public static final /* data */ class SeatsSelectedForFlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment;

        public SeatsSelectedForFlight(@NotNull String __typename, @NotNull FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSimpleLocalizationTemplateFragment, "flightsSimpleLocalizationTemplateFragment");
            this.__typename = __typename;
            this.flightsSimpleLocalizationTemplateFragment = flightsSimpleLocalizationTemplateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSimpleLocalizationTemplateFragment getFlightsSimpleLocalizationTemplateFragment() {
            return this.flightsSimpleLocalizationTemplateFragment;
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
            if (!(other instanceof SeatsSelectedForFlight)) {
                return false;
            }
            SeatsSelectedForFlight seatsSelectedForFlight = (SeatsSelectedForFlight) other;
            return Intrinsics.m123810e(this.__typename, seatsSelectedForFlight.__typename) && Intrinsics.m123810e(this.flightsSimpleLocalizationTemplateFragment, seatsSelectedForFlight.flightsSimpleLocalizationTemplateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSimpleLocalizationTemplateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatsSelectedForFlight(__typename=" + this.__typename + ", flightsSimpleLocalizationTemplateFragment=" + this.flightsSimpleLocalizationTemplateFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$k;", "", "", "__typename", "Las/i5;", "flightsSimpleLocalizationTemplateFragment", "<init>", "(Ljava/lang/String;Las/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/i5;", "()Las/i5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$k, reason: from toString */
    public static final /* data */ class SeatsSelectedForTrip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment;

        public SeatsSelectedForTrip(@NotNull String __typename, @NotNull FlightsSimpleLocalizationTemplateFragment flightsSimpleLocalizationTemplateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSimpleLocalizationTemplateFragment, "flightsSimpleLocalizationTemplateFragment");
            this.__typename = __typename;
            this.flightsSimpleLocalizationTemplateFragment = flightsSimpleLocalizationTemplateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSimpleLocalizationTemplateFragment getFlightsSimpleLocalizationTemplateFragment() {
            return this.flightsSimpleLocalizationTemplateFragment;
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
            if (!(other instanceof SeatsSelectedForTrip)) {
                return false;
            }
            SeatsSelectedForTrip seatsSelectedForTrip = (SeatsSelectedForTrip) other;
            return Intrinsics.m123810e(this.__typename, seatsSelectedForTrip.__typename) && Intrinsics.m123810e(this.flightsSimpleLocalizationTemplateFragment, seatsSelectedForTrip.flightsSimpleLocalizationTemplateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSimpleLocalizationTemplateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatsSelectedForTrip(__typename=" + this.__typename + ", flightsSimpleLocalizationTemplateFragment=" + this.flightsSimpleLocalizationTemplateFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/j1$l;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.j1$l, reason: from toString */
    public static final /* data */ class SelectSeatForNextFlightMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SelectSeatForNextFlightMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SelectSeatForNextFlightMessage)) {
                return false;
            }
            SelectSeatForNextFlightMessage selectSeatForNextFlightMessage = (SelectSeatForNextFlightMessage) other;
            return Intrinsics.m123810e(this.__typename, selectSeatForNextFlightMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, selectSeatForNextFlightMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectSeatForNextFlightMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    public FlightsJourneySeatContentFragment(@NotNull SeatMapGridDetails seatMapGridDetails, CabinToastMessages cabinToastMessages, @NotNull SeatSelectionMessages seatSelectionMessages, @NotNull List<DisplayAnalytic> displayAnalytics, List<SeatsConfirmedDetail> list, @NotNull String __typename, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics) {
        Intrinsics.checkNotNullParameter(seatMapGridDetails, "seatMapGridDetails");
        Intrinsics.checkNotNullParameter(seatSelectionMessages, "seatSelectionMessages");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        this.seatMapGridDetails = seatMapGridDetails;
        this.cabinToastMessages = cabinToastMessages;
        this.seatSelectionMessages = seatSelectionMessages;
        this.displayAnalytics = displayAnalytics;
        this.seatsConfirmedDetails = list;
        this.__typename = __typename;
        this.egcsDisplayAnalytics = egcsDisplayAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final CabinToastMessages getCabinToastMessages() {
        return this.cabinToastMessages;
    }

    @NotNull
    /* renamed from: b */
    public final List<DisplayAnalytic> m24539b() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<EgcsDisplayAnalytic> m24540c() {
        return this.egcsDisplayAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SeatMapGridDetails getSeatMapGridDetails() {
        return this.seatMapGridDetails;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SeatSelectionMessages getSeatSelectionMessages() {
        return this.seatSelectionMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySeatContentFragment)) {
            return false;
        }
        FlightsJourneySeatContentFragment flightsJourneySeatContentFragment = (FlightsJourneySeatContentFragment) other;
        return Intrinsics.m123810e(this.seatMapGridDetails, flightsJourneySeatContentFragment.seatMapGridDetails) && Intrinsics.m123810e(this.cabinToastMessages, flightsJourneySeatContentFragment.cabinToastMessages) && Intrinsics.m123810e(this.seatSelectionMessages, flightsJourneySeatContentFragment.seatSelectionMessages) && Intrinsics.m123810e(this.displayAnalytics, flightsJourneySeatContentFragment.displayAnalytics) && Intrinsics.m123810e(this.seatsConfirmedDetails, flightsJourneySeatContentFragment.seatsConfirmedDetails) && Intrinsics.m123810e(this.__typename, flightsJourneySeatContentFragment.__typename) && Intrinsics.m123810e(this.egcsDisplayAnalytics, flightsJourneySeatContentFragment.egcsDisplayAnalytics);
    }

    /* renamed from: f */
    public final List<SeatsConfirmedDetail> m24543f() {
        return this.seatsConfirmedDetails;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.seatMapGridDetails.hashCode() * 31;
        CabinToastMessages cabinToastMessages = this.cabinToastMessages;
        int iHashCode2 = (((((iHashCode + (cabinToastMessages == null ? 0 : cabinToastMessages.hashCode())) * 31) + this.seatSelectionMessages.hashCode()) * 31) + this.displayAnalytics.hashCode()) * 31;
        List<SeatsConfirmedDetail> list = this.seatsConfirmedDetails;
        return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.__typename.hashCode()) * 31) + this.egcsDisplayAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySeatContentFragment(seatMapGridDetails=" + this.seatMapGridDetails + ", cabinToastMessages=" + this.cabinToastMessages + ", seatSelectionMessages=" + this.seatSelectionMessages + ", displayAnalytics=" + this.displayAnalytics + ", seatsConfirmedDetails=" + this.seatsConfirmedDetails + ", __typename=" + this.__typename + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
    }
}
