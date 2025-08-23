package g80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIManageTripParticipantResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lg80/p0;", "Lma/m0;", "", "__typename", "Lg80/i0;", "tripsUILeaveTripSuccessResponse", "Lg80/m0;", "tripsUIManageTripParticipantFailureResponse", "Lg80/r0;", "tripsUIRemoveTripParticipantSuccessResponse", "<init>", "(Ljava/lang/String;Lg80/i0;Lg80/m0;Lg80/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lg80/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lg80/i0;", PhoneLaunchActivity.TAG, "Lg80/m0;", "b", "()Lg80/m0;", "g", "Lg80/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lg80/r0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g80.p0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIManageTripParticipantResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUILeaveTripSuccessResponse tripsUILeaveTripSuccessResponse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIManageTripParticipantFailureResponse tripsUIManageTripParticipantFailureResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIRemoveTripParticipantSuccessResponse tripsUIRemoveTripParticipantSuccessResponse;

    public TripsUIManageTripParticipantResponse(@NotNull String __typename, TripsUILeaveTripSuccessResponse tripsUILeaveTripSuccessResponse, TripsUIManageTripParticipantFailureResponse tripsUIManageTripParticipantFailureResponse, TripsUIRemoveTripParticipantSuccessResponse tripsUIRemoveTripParticipantSuccessResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUILeaveTripSuccessResponse = tripsUILeaveTripSuccessResponse;
        this.tripsUIManageTripParticipantFailureResponse = tripsUIManageTripParticipantFailureResponse;
        this.tripsUIRemoveTripParticipantSuccessResponse = tripsUIRemoveTripParticipantSuccessResponse;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUILeaveTripSuccessResponse getTripsUILeaveTripSuccessResponse() {
        return this.tripsUILeaveTripSuccessResponse;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIManageTripParticipantFailureResponse getTripsUIManageTripParticipantFailureResponse() {
        return this.tripsUIManageTripParticipantFailureResponse;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIRemoveTripParticipantSuccessResponse getTripsUIRemoveTripParticipantSuccessResponse() {
        return this.tripsUIRemoveTripParticipantSuccessResponse;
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
        if (!(other instanceof TripsUIManageTripParticipantResponse)) {
            return false;
        }
        TripsUIManageTripParticipantResponse tripsUIManageTripParticipantResponse = (TripsUIManageTripParticipantResponse) other;
        return Intrinsics.m123810e(this.__typename, tripsUIManageTripParticipantResponse.__typename) && Intrinsics.m123810e(this.tripsUILeaveTripSuccessResponse, tripsUIManageTripParticipantResponse.tripsUILeaveTripSuccessResponse) && Intrinsics.m123810e(this.tripsUIManageTripParticipantFailureResponse, tripsUIManageTripParticipantResponse.tripsUIManageTripParticipantFailureResponse) && Intrinsics.m123810e(this.tripsUIRemoveTripParticipantSuccessResponse, tripsUIManageTripParticipantResponse.tripsUIRemoveTripParticipantSuccessResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUILeaveTripSuccessResponse tripsUILeaveTripSuccessResponse = this.tripsUILeaveTripSuccessResponse;
        int iHashCode2 = (iHashCode + (tripsUILeaveTripSuccessResponse == null ? 0 : tripsUILeaveTripSuccessResponse.hashCode())) * 31;
        TripsUIManageTripParticipantFailureResponse tripsUIManageTripParticipantFailureResponse = this.tripsUIManageTripParticipantFailureResponse;
        int iHashCode3 = (iHashCode2 + (tripsUIManageTripParticipantFailureResponse == null ? 0 : tripsUIManageTripParticipantFailureResponse.hashCode())) * 31;
        TripsUIRemoveTripParticipantSuccessResponse tripsUIRemoveTripParticipantSuccessResponse = this.tripsUIRemoveTripParticipantSuccessResponse;
        return iHashCode3 + (tripsUIRemoveTripParticipantSuccessResponse != null ? tripsUIRemoveTripParticipantSuccessResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIManageTripParticipantResponse(__typename=" + this.__typename + ", tripsUILeaveTripSuccessResponse=" + this.tripsUILeaveTripSuccessResponse + ", tripsUIManageTripParticipantFailureResponse=" + this.tripsUIManageTripParticipantFailureResponse + ", tripsUIRemoveTripParticipantSuccessResponse=" + this.tripsUIRemoveTripParticipantSuccessResponse + ")";
    }
}
