package p582rp;

import as.FlightsSeatConfirmedDetailsFragment;
import as.FlightsSeatMapGridDetailsFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsFragment;

/* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\u0015\u0013\u0016\u0017\u0018\u0019\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, m122960d2 = {"Lrp/g;", "Lma/m0;", "Lrp/g$e;", "journeySeatContent", "<init>", "(Lrp/g$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrp/g$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrp/g$e;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rp.g, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySeatMapCabinSectionsSuccessFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final JourneySeatContent journeySeatContent;

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/g$a;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$a, reason: from toString */
    public static final /* data */ class CabinClass {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public CabinClass(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof CabinClass)) {
                return false;
            }
            CabinClass cabinClass = (CabinClass) other;
            return Intrinsics.m123810e(this.__typename, cabinClass.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, cabinClass.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "CabinClass(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/g$b;", "", "", "__typename", "Lrp/a;", "cabinToastMessagesFragment", "<init>", "(Ljava/lang/String;Lrp/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrp/a;", "()Lrp/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$b, reason: from toString */
    public static final /* data */ class CabinToastMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CabinToastMessagesFragment cabinToastMessagesFragment;

        public CabinToastMessages(@NotNull String __typename, @NotNull CabinToastMessagesFragment cabinToastMessagesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cabinToastMessagesFragment, "cabinToastMessagesFragment");
            this.__typename = __typename;
            this.cabinToastMessagesFragment = cabinToastMessagesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CabinToastMessagesFragment getCabinToastMessagesFragment() {
            return this.cabinToastMessagesFragment;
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
            if (!(other instanceof CabinToastMessages)) {
                return false;
            }
            CabinToastMessages cabinToastMessages = (CabinToastMessages) other;
            return Intrinsics.m123810e(this.__typename, cabinToastMessages.__typename) && Intrinsics.m123810e(this.cabinToastMessagesFragment, cabinToastMessages.cabinToastMessagesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.cabinToastMessagesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CabinToastMessages(__typename=" + this.__typename + ", cabinToastMessagesFragment=" + this.cabinToastMessagesFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/g$c;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalyticsFragment clientSideAnalyticsFragment;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalyticsFragment clientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsFragment, "clientSideAnalyticsFragment");
            this.__typename = __typename;
            this.clientSideAnalyticsFragment = clientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalyticsFragment getClientSideAnalyticsFragment() {
            return this.clientSideAnalyticsFragment;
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
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsFragment, displayAnalytic.clientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalyticsFragment=" + this.clientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/g$d;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$d, reason: from toString */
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

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b(\u0010#R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b$\u0010#¨\u0006)"}, m122960d2 = {"Lrp/g$e;", "", "Lrp/g$a;", "cabinClass", "Lrp/g$b;", "cabinToastMessages", "", "Lrp/g$c;", "displayAnalytics", "Lrp/g$f;", "seatMapGridDetails", "Lrp/g$g;", "seatsConfirmedDetails", "Lrp/g$d;", "egcsDisplayAnalytics", "<init>", "(Lrp/g$a;Lrp/g$b;Ljava/util/List;Lrp/g$f;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrp/g$a;", "()Lrp/g$a;", "b", "Lrp/g$b;", "()Lrp/g$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Lrp/g$f;", "e", "()Lrp/g$f;", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$e, reason: from toString */
    public static final /* data */ class JourneySeatContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CabinClass cabinClass;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CabinToastMessages cabinToastMessages;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DisplayAnalytic> displayAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatMapGridDetails seatMapGridDetails;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<SeatsConfirmedDetail> seatsConfirmedDetails;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<EgcsDisplayAnalytic> egcsDisplayAnalytics;

        public JourneySeatContent(CabinClass cabinClass, CabinToastMessages cabinToastMessages, @NotNull List<DisplayAnalytic> displayAnalytics, @NotNull SeatMapGridDetails seatMapGridDetails, List<SeatsConfirmedDetail> list, @NotNull List<EgcsDisplayAnalytic> egcsDisplayAnalytics) {
            Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
            Intrinsics.checkNotNullParameter(seatMapGridDetails, "seatMapGridDetails");
            Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
            this.cabinClass = cabinClass;
            this.cabinToastMessages = cabinToastMessages;
            this.displayAnalytics = displayAnalytics;
            this.seatMapGridDetails = seatMapGridDetails;
            this.seatsConfirmedDetails = list;
            this.egcsDisplayAnalytics = egcsDisplayAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final CabinClass getCabinClass() {
            return this.cabinClass;
        }

        /* renamed from: b, reason: from getter */
        public final CabinToastMessages getCabinToastMessages() {
            return this.cabinToastMessages;
        }

        @NotNull
        /* renamed from: c */
        public final List<DisplayAnalytic> m206618c() {
            return this.displayAnalytics;
        }

        @NotNull
        /* renamed from: d */
        public final List<EgcsDisplayAnalytic> m206619d() {
            return this.egcsDisplayAnalytics;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final SeatMapGridDetails getSeatMapGridDetails() {
            return this.seatMapGridDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneySeatContent)) {
                return false;
            }
            JourneySeatContent journeySeatContent = (JourneySeatContent) other;
            return Intrinsics.m123810e(this.cabinClass, journeySeatContent.cabinClass) && Intrinsics.m123810e(this.cabinToastMessages, journeySeatContent.cabinToastMessages) && Intrinsics.m123810e(this.displayAnalytics, journeySeatContent.displayAnalytics) && Intrinsics.m123810e(this.seatMapGridDetails, journeySeatContent.seatMapGridDetails) && Intrinsics.m123810e(this.seatsConfirmedDetails, journeySeatContent.seatsConfirmedDetails) && Intrinsics.m123810e(this.egcsDisplayAnalytics, journeySeatContent.egcsDisplayAnalytics);
        }

        /* renamed from: f */
        public final List<SeatsConfirmedDetail> m206621f() {
            return this.seatsConfirmedDetails;
        }

        public int hashCode() {
            CabinClass cabinClass = this.cabinClass;
            int iHashCode = (cabinClass == null ? 0 : cabinClass.hashCode()) * 31;
            CabinToastMessages cabinToastMessages = this.cabinToastMessages;
            int iHashCode2 = (((((iHashCode + (cabinToastMessages == null ? 0 : cabinToastMessages.hashCode())) * 31) + this.displayAnalytics.hashCode()) * 31) + this.seatMapGridDetails.hashCode()) * 31;
            List<SeatsConfirmedDetail> list = this.seatsConfirmedDetails;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.egcsDisplayAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneySeatContent(cabinClass=" + this.cabinClass + ", cabinToastMessages=" + this.cabinToastMessages + ", displayAnalytics=" + this.displayAnalytics + ", seatMapGridDetails=" + this.seatMapGridDetails + ", seatsConfirmedDetails=" + this.seatsConfirmedDetails + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
        }
    }

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/g$f;", "", "", "__typename", "Las/b5;", "flightsSeatMapGridDetailsFragment", "<init>", "(Ljava/lang/String;Las/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/b5;", "()Las/b5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$f, reason: from toString */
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

    /* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrp/g$g;", "", "", "__typename", "Las/r3;", "flightsSeatConfirmedDetailsFragment", "<init>", "(Ljava/lang/String;Las/r3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/r3;", "()Las/r3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rp.g$g, reason: from toString */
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

    public FlightsJourneySeatMapCabinSectionsSuccessFragment(@NotNull JourneySeatContent journeySeatContent) {
        Intrinsics.checkNotNullParameter(journeySeatContent, "journeySeatContent");
        this.journeySeatContent = journeySeatContent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final JourneySeatContent getJourneySeatContent() {
        return this.journeySeatContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsJourneySeatMapCabinSectionsSuccessFragment) && Intrinsics.m123810e(this.journeySeatContent, ((FlightsJourneySeatMapCabinSectionsSuccessFragment) other).journeySeatContent);
    }

    public int hashCode() {
        return this.journeySeatContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySeatMapCabinSectionsSuccessFragment(journeySeatContent=" + this.journeySeatContent + ")";
    }
}
