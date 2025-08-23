package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsFragment;

/* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\f\u0019\u001b\u001c\u0015\u001d\u001e\u0013\u001f !\u0017\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006#"}, m122960d2 = {"Las/s2;", "Lma/m0;", "Las/s2$b;", "content", "Las/s2$j;", "seatDetailsWrapper", "<init>", "(Las/s2$b;Las/s2$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Las/s2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Las/s2$b;", "e", "Las/s2$j;", "b", "()Las/s2$j;", "j", "h", "k", "l", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.s2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatCellDetailsLoadedFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeatDetailsWrapper seatDetailsWrapper;

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$a;", "", "", "__typename", "Las/e0;", "flightAmenitiesFragment", "<init>", "(Ljava/lang/String;Las/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/e0;", "()Las/e0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$a, reason: from toString */
    public static final /* data */ class AirplaneAmenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightAmenitiesFragment flightAmenitiesFragment;

        public AirplaneAmenities(@NotNull String __typename, @NotNull FlightAmenitiesFragment flightAmenitiesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightAmenitiesFragment, "flightAmenitiesFragment");
            this.__typename = __typename;
            this.flightAmenitiesFragment = flightAmenitiesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightAmenitiesFragment getFlightAmenitiesFragment() {
            return this.flightAmenitiesFragment;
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
            if (!(other instanceof AirplaneAmenities)) {
                return false;
            }
            AirplaneAmenities airplaneAmenities = (AirplaneAmenities) other;
            return Intrinsics.m123810e(this.__typename, airplaneAmenities.__typename) && Intrinsics.m123810e(this.flightAmenitiesFragment, airplaneAmenities.flightAmenitiesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightAmenitiesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AirplaneAmenities(__typename=" + this.__typename + ", flightAmenitiesFragment=" + this.flightAmenitiesFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Las/s2$b;", "", "", "__typename", "Las/s2$h;", "onFlightsSeatAncillaryMediaContentSuccess", "Las/s2$g;", "onFlightsSeatAncillaryMediaContentError", "<init>", "(Ljava/lang/String;Las/s2$h;Las/s2$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Las/s2$h;", "()Las/s2$h;", "Las/s2$g;", "()Las/s2$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError;

        public Content(@NotNull String __typename, OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess, OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsSeatAncillaryMediaContentSuccess = onFlightsSeatAncillaryMediaContentSuccess;
            this.onFlightsSeatAncillaryMediaContentError = onFlightsSeatAncillaryMediaContentError;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsSeatAncillaryMediaContentError getOnFlightsSeatAncillaryMediaContentError() {
            return this.onFlightsSeatAncillaryMediaContentError;
        }

        /* renamed from: b, reason: from getter */
        public final OnFlightsSeatAncillaryMediaContentSuccess getOnFlightsSeatAncillaryMediaContentSuccess() {
            return this.onFlightsSeatAncillaryMediaContentSuccess;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onFlightsSeatAncillaryMediaContentSuccess, content.onFlightsSeatAncillaryMediaContentSuccess) && Intrinsics.m123810e(this.onFlightsSeatAncillaryMediaContentError, content.onFlightsSeatAncillaryMediaContentError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess = this.onFlightsSeatAncillaryMediaContentSuccess;
            int iHashCode2 = (iHashCode + (onFlightsSeatAncillaryMediaContentSuccess == null ? 0 : onFlightsSeatAncillaryMediaContentSuccess.hashCode())) * 31;
            OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError = this.onFlightsSeatAncillaryMediaContentError;
            return iHashCode2 + (onFlightsSeatAncillaryMediaContentError != null ? onFlightsSeatAncillaryMediaContentError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onFlightsSeatAncillaryMediaContentSuccess=" + this.onFlightsSeatAncillaryMediaContentSuccess + ", onFlightsSeatAncillaryMediaContentError=" + this.onFlightsSeatAncillaryMediaContentError + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$c;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalyticsFragment clientSideAnalyticsFragment;

        public DisplayAnalytic1(@NotNull String __typename, @NotNull ClientSideAnalyticsFragment clientSideAnalyticsFragment) {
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
            if (!(other instanceof DisplayAnalytic1)) {
                return false;
            }
            DisplayAnalytic1 displayAnalytic1 = (DisplayAnalytic1) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic1.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsFragment, displayAnalytic1.clientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic1(__typename=" + this.__typename + ", clientSideAnalyticsFragment=" + this.clientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$d;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$d, reason: from toString */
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

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$e;", "", "", "__typename", "Las/d1;", "flightsIconFragment", "<init>", "(Ljava/lang/String;Las/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/d1;", "()Las/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$e, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconFragment flightsIconFragment;

        public Icon(@NotNull String __typename, @NotNull FlightsIconFragment flightsIconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconFragment, "flightsIconFragment");
            this.__typename = __typename;
            this.flightsIconFragment = flightsIconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconFragment getFlightsIconFragment() {
            return this.flightsIconFragment;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.flightsIconFragment, icon.flightsIconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", flightsIconFragment=" + this.flightsIconFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$f;", "", "", "__typename", "Las/f1;", "flightsInfoMessagingPresentationFragment", "<init>", "(Ljava/lang/String;Las/f1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f1;", "()Las/f1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$f, reason: from toString */
    public static final /* data */ class MediaContentNotAvailable {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsInfoMessagingPresentationFragment flightsInfoMessagingPresentationFragment;

        public MediaContentNotAvailable(@NotNull String __typename, @NotNull FlightsInfoMessagingPresentationFragment flightsInfoMessagingPresentationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsInfoMessagingPresentationFragment, "flightsInfoMessagingPresentationFragment");
            this.__typename = __typename;
            this.flightsInfoMessagingPresentationFragment = flightsInfoMessagingPresentationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsInfoMessagingPresentationFragment getFlightsInfoMessagingPresentationFragment() {
            return this.flightsInfoMessagingPresentationFragment;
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
            if (!(other instanceof MediaContentNotAvailable)) {
                return false;
            }
            MediaContentNotAvailable mediaContentNotAvailable = (MediaContentNotAvailable) other;
            return Intrinsics.m123810e(this.__typename, mediaContentNotAvailable.__typename) && Intrinsics.m123810e(this.flightsInfoMessagingPresentationFragment, mediaContentNotAvailable.flightsInfoMessagingPresentationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsInfoMessagingPresentationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaContentNotAvailable(__typename=" + this.__typename + ", flightsInfoMessagingPresentationFragment=" + this.flightsInfoMessagingPresentationFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000fR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Las/s2$g;", "", "", "Las/s2$c;", "displayAnalytics", "Las/s2$e;", IconElement.JSON_PROPERTY_ICON, "Las/s2$i;", "reloadButton", "", "subText", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/util/List;Las/s2$e;Las/s2$i;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Las/s2$e;", "()Las/s2$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/s2$i;", "()Las/s2$i;", "d", "Ljava/lang/String;", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$g, reason: from toString */
    public static final /* data */ class OnFlightsSeatAncillaryMediaContentError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DisplayAnalytic1> displayAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReloadButton reloadButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnFlightsSeatAncillaryMediaContentError(List<DisplayAnalytic1> list, @NotNull Icon icon, @NotNull ReloadButton reloadButton, @NotNull String subText, @NotNull String text) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(reloadButton, "reloadButton");
            Intrinsics.checkNotNullParameter(subText, "subText");
            Intrinsics.checkNotNullParameter(text, "text");
            this.displayAnalytics = list;
            this.icon = icon;
            this.reloadButton = reloadButton;
            this.subText = subText;
            this.text = text;
        }

        /* renamed from: a */
        public final List<DisplayAnalytic1> m24796a() {
            return this.displayAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ReloadButton getReloadButton() {
            return this.reloadButton;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsSeatAncillaryMediaContentError)) {
                return false;
            }
            OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError = (OnFlightsSeatAncillaryMediaContentError) other;
            return Intrinsics.m123810e(this.displayAnalytics, onFlightsSeatAncillaryMediaContentError.displayAnalytics) && Intrinsics.m123810e(this.icon, onFlightsSeatAncillaryMediaContentError.icon) && Intrinsics.m123810e(this.reloadButton, onFlightsSeatAncillaryMediaContentError.reloadButton) && Intrinsics.m123810e(this.subText, onFlightsSeatAncillaryMediaContentError.subText) && Intrinsics.m123810e(this.text, onFlightsSeatAncillaryMediaContentError.text);
        }

        public int hashCode() {
            List<DisplayAnalytic1> list = this.displayAnalytics;
            return ((((((((list == null ? 0 : list.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.reloadButton.hashCode()) * 31) + this.subText.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsSeatAncillaryMediaContentError(displayAnalytics=" + this.displayAnalytics + ", icon=" + this.icon + ", reloadButton=" + this.reloadButton + ", subText=" + this.subText + ", text=" + this.text + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u001c\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b \u0010'¨\u0006("}, m122960d2 = {"Las/s2$h;", "", "Las/s2$a;", "airplaneAmenities", "Las/s2$k;", "seatFeatures", "Las/s2$l;", "seatImages", "", "Las/s2$d;", "displayAnalytics", "Las/s2$f;", "mediaContentNotAvailable", "<init>", "(Las/s2$a;Las/s2$k;Las/s2$l;Ljava/util/List;Las/s2$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Las/s2$a;", "()Las/s2$a;", "b", "Las/s2$k;", "d", "()Las/s2$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/s2$l;", "e", "()Las/s2$l;", "Ljava/util/List;", "()Ljava/util/List;", "Las/s2$f;", "()Las/s2$f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$h, reason: from toString */
    public static final /* data */ class OnFlightsSeatAncillaryMediaContentSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AirplaneAmenities airplaneAmenities;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SeatFeatures seatFeatures;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SeatImages seatImages;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<DisplayAnalytic> displayAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final MediaContentNotAvailable mediaContentNotAvailable;

        public OnFlightsSeatAncillaryMediaContentSuccess(AirplaneAmenities airplaneAmenities, SeatFeatures seatFeatures, SeatImages seatImages, List<DisplayAnalytic> list, MediaContentNotAvailable mediaContentNotAvailable) {
            this.airplaneAmenities = airplaneAmenities;
            this.seatFeatures = seatFeatures;
            this.seatImages = seatImages;
            this.displayAnalytics = list;
            this.mediaContentNotAvailable = mediaContentNotAvailable;
        }

        /* renamed from: a, reason: from getter */
        public final AirplaneAmenities getAirplaneAmenities() {
            return this.airplaneAmenities;
        }

        /* renamed from: b */
        public final List<DisplayAnalytic> m24802b() {
            return this.displayAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final MediaContentNotAvailable getMediaContentNotAvailable() {
            return this.mediaContentNotAvailable;
        }

        /* renamed from: d, reason: from getter */
        public final SeatFeatures getSeatFeatures() {
            return this.seatFeatures;
        }

        /* renamed from: e, reason: from getter */
        public final SeatImages getSeatImages() {
            return this.seatImages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsSeatAncillaryMediaContentSuccess)) {
                return false;
            }
            OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess = (OnFlightsSeatAncillaryMediaContentSuccess) other;
            return Intrinsics.m123810e(this.airplaneAmenities, onFlightsSeatAncillaryMediaContentSuccess.airplaneAmenities) && Intrinsics.m123810e(this.seatFeatures, onFlightsSeatAncillaryMediaContentSuccess.seatFeatures) && Intrinsics.m123810e(this.seatImages, onFlightsSeatAncillaryMediaContentSuccess.seatImages) && Intrinsics.m123810e(this.displayAnalytics, onFlightsSeatAncillaryMediaContentSuccess.displayAnalytics) && Intrinsics.m123810e(this.mediaContentNotAvailable, onFlightsSeatAncillaryMediaContentSuccess.mediaContentNotAvailable);
        }

        public int hashCode() {
            AirplaneAmenities airplaneAmenities = this.airplaneAmenities;
            int iHashCode = (airplaneAmenities == null ? 0 : airplaneAmenities.hashCode()) * 31;
            SeatFeatures seatFeatures = this.seatFeatures;
            int iHashCode2 = (iHashCode + (seatFeatures == null ? 0 : seatFeatures.hashCode())) * 31;
            SeatImages seatImages = this.seatImages;
            int iHashCode3 = (iHashCode2 + (seatImages == null ? 0 : seatImages.hashCode())) * 31;
            List<DisplayAnalytic> list = this.displayAnalytics;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            MediaContentNotAvailable mediaContentNotAvailable = this.mediaContentNotAvailable;
            return iHashCode4 + (mediaContentNotAvailable != null ? mediaContentNotAvailable.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnFlightsSeatAncillaryMediaContentSuccess(airplaneAmenities=" + this.airplaneAmenities + ", seatFeatures=" + this.seatFeatures + ", seatImages=" + this.seatImages + ", displayAnalytics=" + this.displayAnalytics + ", mediaContentNotAvailable=" + this.mediaContentNotAvailable + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$i;", "", "", "__typename", "Las/x0;", "flightsExperienceActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x0;", "()Las/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$i, reason: from toString */
    public static final /* data */ class ReloadButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment;

        public ReloadButton(@NotNull String __typename, @NotNull FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceActionButtonFragment, "flightsExperienceActionButtonFragment");
            this.__typename = __typename;
            this.flightsExperienceActionButtonFragment = flightsExperienceActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceActionButtonFragment getFlightsExperienceActionButtonFragment() {
            return this.flightsExperienceActionButtonFragment;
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
            if (!(other instanceof ReloadButton)) {
                return false;
            }
            ReloadButton reloadButton = (ReloadButton) other;
            return Intrinsics.m123810e(this.__typename, reloadButton.__typename) && Intrinsics.m123810e(this.flightsExperienceActionButtonFragment, reloadButton.flightsExperienceActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReloadButton(__typename=" + this.__typename + ", flightsExperienceActionButtonFragment=" + this.flightsExperienceActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$j;", "", "", "__typename", "Las/x3;", "flightsSeatDetailsDialogSheetFragment", "<init>", "(Ljava/lang/String;Las/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x3;", "()Las/x3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$j, reason: from toString */
    public static final /* data */ class SeatDetailsWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatDetailsDialogSheetFragment flightsSeatDetailsDialogSheetFragment;

        public SeatDetailsWrapper(@NotNull String __typename, @NotNull FlightsSeatDetailsDialogSheetFragment flightsSeatDetailsDialogSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatDetailsDialogSheetFragment, "flightsSeatDetailsDialogSheetFragment");
            this.__typename = __typename;
            this.flightsSeatDetailsDialogSheetFragment = flightsSeatDetailsDialogSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatDetailsDialogSheetFragment getFlightsSeatDetailsDialogSheetFragment() {
            return this.flightsSeatDetailsDialogSheetFragment;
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
            if (!(other instanceof SeatDetailsWrapper)) {
                return false;
            }
            SeatDetailsWrapper seatDetailsWrapper = (SeatDetailsWrapper) other;
            return Intrinsics.m123810e(this.__typename, seatDetailsWrapper.__typename) && Intrinsics.m123810e(this.flightsSeatDetailsDialogSheetFragment, seatDetailsWrapper.flightsSeatDetailsDialogSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatDetailsDialogSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatDetailsWrapper(__typename=" + this.__typename + ", flightsSeatDetailsDialogSheetFragment=" + this.flightsSeatDetailsDialogSheetFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$k;", "", "", "__typename", "Las/b4;", "flightsSeatFeaturesFragment", "<init>", "(Ljava/lang/String;Las/b4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/b4;", "()Las/b4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$k, reason: from toString */
    public static final /* data */ class SeatFeatures {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatFeaturesFragment flightsSeatFeaturesFragment;

        public SeatFeatures(@NotNull String __typename, @NotNull FlightsSeatFeaturesFragment flightsSeatFeaturesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatFeaturesFragment, "flightsSeatFeaturesFragment");
            this.__typename = __typename;
            this.flightsSeatFeaturesFragment = flightsSeatFeaturesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatFeaturesFragment getFlightsSeatFeaturesFragment() {
            return this.flightsSeatFeaturesFragment;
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
            if (!(other instanceof SeatFeatures)) {
                return false;
            }
            SeatFeatures seatFeatures = (SeatFeatures) other;
            return Intrinsics.m123810e(this.__typename, seatFeatures.__typename) && Intrinsics.m123810e(this.flightsSeatFeaturesFragment, seatFeatures.flightsSeatFeaturesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatFeaturesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatFeatures(__typename=" + this.__typename + ", flightsSeatFeaturesFragment=" + this.flightsSeatFeaturesFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellDetailsLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/s2$l;", "", "", "__typename", "Las/g4;", "flightsSeatImagesFragment", "<init>", "(Ljava/lang/String;Las/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/g4;", "()Las/g4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.s2$l, reason: from toString */
    public static final /* data */ class SeatImages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatImagesFragment flightsSeatImagesFragment;

        public SeatImages(@NotNull String __typename, @NotNull FlightsSeatImagesFragment flightsSeatImagesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatImagesFragment, "flightsSeatImagesFragment");
            this.__typename = __typename;
            this.flightsSeatImagesFragment = flightsSeatImagesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatImagesFragment getFlightsSeatImagesFragment() {
            return this.flightsSeatImagesFragment;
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
            if (!(other instanceof SeatImages)) {
                return false;
            }
            SeatImages seatImages = (SeatImages) other;
            return Intrinsics.m123810e(this.__typename, seatImages.__typename) && Intrinsics.m123810e(this.flightsSeatImagesFragment, seatImages.flightsSeatImagesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatImagesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatImages(__typename=" + this.__typename + ", flightsSeatImagesFragment=" + this.flightsSeatImagesFragment + ")";
        }
    }

    public FlightsSeatCellDetailsLoadedFragment(@NotNull Content content, @NotNull SeatDetailsWrapper seatDetailsWrapper) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(seatDetailsWrapper, "seatDetailsWrapper");
        this.content = content;
        this.seatDetailsWrapper = seatDetailsWrapper;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SeatDetailsWrapper getSeatDetailsWrapper() {
        return this.seatDetailsWrapper;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatCellDetailsLoadedFragment)) {
            return false;
        }
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = (FlightsSeatCellDetailsLoadedFragment) other;
        return Intrinsics.m123810e(this.content, flightsSeatCellDetailsLoadedFragment.content) && Intrinsics.m123810e(this.seatDetailsWrapper, flightsSeatCellDetailsLoadedFragment.seatDetailsWrapper);
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.seatDetailsWrapper.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatCellDetailsLoadedFragment(content=" + this.content + ", seatDetailsWrapper=" + this.seatDetailsWrapper + ")";
    }
}
