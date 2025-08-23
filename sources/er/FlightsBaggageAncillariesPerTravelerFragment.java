package er;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageAncillariesPerTravelerFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Ler/r;", "Lma/m0;", "", "travellerIdentifier", "", "travelerIndex", "errorMessage", "", "Ler/r$a;", "ancillaryOptions", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er.r, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageAncillariesPerTravelerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String travellerIdentifier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int travelerIndex;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<AncillaryOption> ancillaryOptions;

    /* compiled from: FlightsBaggageAncillariesPerTravelerFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/r$a;", "", "", "__typename", "Ler/a;", "flightSelectableBaggageAncillaryFragment", "<init>", "(Ljava/lang/String;Ler/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/a;", "()Ler/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.r$a, reason: from toString */
    public static final /* data */ class AncillaryOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSelectableBaggageAncillaryFragment flightSelectableBaggageAncillaryFragment;

        public AncillaryOption(@NotNull String __typename, @NotNull FlightSelectableBaggageAncillaryFragment flightSelectableBaggageAncillaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightSelectableBaggageAncillaryFragment, "flightSelectableBaggageAncillaryFragment");
            this.__typename = __typename;
            this.flightSelectableBaggageAncillaryFragment = flightSelectableBaggageAncillaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSelectableBaggageAncillaryFragment getFlightSelectableBaggageAncillaryFragment() {
            return this.flightSelectableBaggageAncillaryFragment;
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
            if (!(other instanceof AncillaryOption)) {
                return false;
            }
            AncillaryOption ancillaryOption = (AncillaryOption) other;
            return Intrinsics.m123810e(this.__typename, ancillaryOption.__typename) && Intrinsics.m123810e(this.flightSelectableBaggageAncillaryFragment, ancillaryOption.flightSelectableBaggageAncillaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightSelectableBaggageAncillaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AncillaryOption(__typename=" + this.__typename + ", flightSelectableBaggageAncillaryFragment=" + this.flightSelectableBaggageAncillaryFragment + ")";
        }
    }

    public FlightsBaggageAncillariesPerTravelerFragment(String str, int i14, String str2, List<AncillaryOption> list) {
        this.travellerIdentifier = str;
        this.travelerIndex = i14;
        this.errorMessage = str2;
        this.ancillaryOptions = list;
    }

    /* renamed from: a */
    public final List<AncillaryOption> m75679a() {
        return this.ancillaryOptions;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final int getTravelerIndex() {
        return this.travelerIndex;
    }

    /* renamed from: d, reason: from getter */
    public final String getTravellerIdentifier() {
        return this.travellerIdentifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageAncillariesPerTravelerFragment)) {
            return false;
        }
        FlightsBaggageAncillariesPerTravelerFragment flightsBaggageAncillariesPerTravelerFragment = (FlightsBaggageAncillariesPerTravelerFragment) other;
        return Intrinsics.m123810e(this.travellerIdentifier, flightsBaggageAncillariesPerTravelerFragment.travellerIdentifier) && this.travelerIndex == flightsBaggageAncillariesPerTravelerFragment.travelerIndex && Intrinsics.m123810e(this.errorMessage, flightsBaggageAncillariesPerTravelerFragment.errorMessage) && Intrinsics.m123810e(this.ancillaryOptions, flightsBaggageAncillariesPerTravelerFragment.ancillaryOptions);
    }

    public int hashCode() {
        String str = this.travellerIdentifier;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.travelerIndex)) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<AncillaryOption> list = this.ancillaryOptions;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageAncillariesPerTravelerFragment(travellerIdentifier=" + this.travellerIdentifier + ", travelerIndex=" + this.travelerIndex + ", errorMessage=" + this.errorMessage + ", ancillaryOptions=" + this.ancillaryOptions + ")";
    }
}
