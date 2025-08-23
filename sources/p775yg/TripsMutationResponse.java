package p775yg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMutationResponse.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Lyg/p;", "Lma/m0;", "", "__typename", "Lyg/j;", "tripsMutationActionFailureResponse", "Lyg/m;", "tripsMutationActionSuccessResponse", "Lyg/r;", "tripsMutationToastFailureResponse", "Lyg/u;", "tripsMutationToastSuccessResponse", "<init>", "(Ljava/lang/String;Lyg/j;Lyg/m;Lyg/r;Lyg/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lyg/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyg/j;", PhoneLaunchActivity.TAG, "Lyg/m;", "b", "()Lyg/m;", "g", "Lyg/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyg/r;", "h", "Lyg/u;", "()Lyg/u;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yg.p, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class TripsMutationResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsMutationActionFailureResponse tripsMutationActionFailureResponse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsMutationActionSuccessResponse tripsMutationActionSuccessResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsMutationToastFailureResponse tripsMutationToastFailureResponse;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsMutationToastSuccessResponse tripsMutationToastSuccessResponse;

    public TripsMutationResponse(@NotNull String __typename, TripsMutationActionFailureResponse tripsMutationActionFailureResponse, TripsMutationActionSuccessResponse tripsMutationActionSuccessResponse, TripsMutationToastFailureResponse tripsMutationToastFailureResponse, TripsMutationToastSuccessResponse tripsMutationToastSuccessResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsMutationActionFailureResponse = tripsMutationActionFailureResponse;
        this.tripsMutationActionSuccessResponse = tripsMutationActionSuccessResponse;
        this.tripsMutationToastFailureResponse = tripsMutationToastFailureResponse;
        this.tripsMutationToastSuccessResponse = tripsMutationToastSuccessResponse;
    }

    /* renamed from: a, reason: from getter */
    public final TripsMutationActionFailureResponse getTripsMutationActionFailureResponse() {
        return this.tripsMutationActionFailureResponse;
    }

    /* renamed from: b, reason: from getter */
    public final TripsMutationActionSuccessResponse getTripsMutationActionSuccessResponse() {
        return this.tripsMutationActionSuccessResponse;
    }

    /* renamed from: c, reason: from getter */
    public final TripsMutationToastFailureResponse getTripsMutationToastFailureResponse() {
        return this.tripsMutationToastFailureResponse;
    }

    /* renamed from: d, reason: from getter */
    public final TripsMutationToastSuccessResponse getTripsMutationToastSuccessResponse() {
        return this.tripsMutationToastSuccessResponse;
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
        if (!(other instanceof TripsMutationResponse)) {
            return false;
        }
        TripsMutationResponse tripsMutationResponse = (TripsMutationResponse) other;
        return Intrinsics.m123810e(this.__typename, tripsMutationResponse.__typename) && Intrinsics.m123810e(this.tripsMutationActionFailureResponse, tripsMutationResponse.tripsMutationActionFailureResponse) && Intrinsics.m123810e(this.tripsMutationActionSuccessResponse, tripsMutationResponse.tripsMutationActionSuccessResponse) && Intrinsics.m123810e(this.tripsMutationToastFailureResponse, tripsMutationResponse.tripsMutationToastFailureResponse) && Intrinsics.m123810e(this.tripsMutationToastSuccessResponse, tripsMutationResponse.tripsMutationToastSuccessResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsMutationActionFailureResponse tripsMutationActionFailureResponse = this.tripsMutationActionFailureResponse;
        int iHashCode2 = (iHashCode + (tripsMutationActionFailureResponse == null ? 0 : tripsMutationActionFailureResponse.hashCode())) * 31;
        TripsMutationActionSuccessResponse tripsMutationActionSuccessResponse = this.tripsMutationActionSuccessResponse;
        int iHashCode3 = (iHashCode2 + (tripsMutationActionSuccessResponse == null ? 0 : tripsMutationActionSuccessResponse.hashCode())) * 31;
        TripsMutationToastFailureResponse tripsMutationToastFailureResponse = this.tripsMutationToastFailureResponse;
        int iHashCode4 = (iHashCode3 + (tripsMutationToastFailureResponse == null ? 0 : tripsMutationToastFailureResponse.hashCode())) * 31;
        TripsMutationToastSuccessResponse tripsMutationToastSuccessResponse = this.tripsMutationToastSuccessResponse;
        return iHashCode4 + (tripsMutationToastSuccessResponse != null ? tripsMutationToastSuccessResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsMutationResponse(__typename=" + this.__typename + ", tripsMutationActionFailureResponse=" + this.tripsMutationActionFailureResponse + ", tripsMutationActionSuccessResponse=" + this.tripsMutationActionSuccessResponse + ", tripsMutationToastFailureResponse=" + this.tripsMutationToastFailureResponse + ", tripsMutationToastSuccessResponse=" + this.tripsMutationToastSuccessResponse + ")";
    }
}
