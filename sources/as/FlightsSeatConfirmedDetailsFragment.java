package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatConfirmedDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Las/r3;", "Lma/m0;", "", "name", "", "travelerIndex", "ancillaryToken", "__typename", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.r3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatConfirmedDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int travelerIndex;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String ancillaryToken;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public FlightsSeatConfirmedDetailsFragment(@NotNull String name, int i14, @NotNull String ancillaryToken, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ancillaryToken, "ancillaryToken");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.name = name;
        this.travelerIndex = i14;
        this.ancillaryToken = ancillaryToken;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAncillaryToken() {
        return this.ancillaryToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: c, reason: from getter */
    public final int getTravelerIndex() {
        return this.travelerIndex;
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
        if (!(other instanceof FlightsSeatConfirmedDetailsFragment)) {
            return false;
        }
        FlightsSeatConfirmedDetailsFragment flightsSeatConfirmedDetailsFragment = (FlightsSeatConfirmedDetailsFragment) other;
        return Intrinsics.m123810e(this.name, flightsSeatConfirmedDetailsFragment.name) && this.travelerIndex == flightsSeatConfirmedDetailsFragment.travelerIndex && Intrinsics.m123810e(this.ancillaryToken, flightsSeatConfirmedDetailsFragment.ancillaryToken) && Intrinsics.m123810e(this.__typename, flightsSeatConfirmedDetailsFragment.__typename);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + Integer.hashCode(this.travelerIndex)) * 31) + this.ancillaryToken.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatConfirmedDetailsFragment(name=" + this.name + ", travelerIndex=" + this.travelerIndex + ", ancillaryToken=" + this.ancillaryToken + ", __typename=" + this.__typename + ")";
    }
}
