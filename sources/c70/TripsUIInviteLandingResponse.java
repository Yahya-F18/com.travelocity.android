package c70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIInviteLandingResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lc70/m;", "Lma/m0;", "", "__typename", "Lc70/j;", "tripsUIInviteLandingRedirectResponse", "Lc70/c;", "tripsUIInviteLandingFailureResponse", "Lc70/o;", "tripsUIInviteLandingSuccessResponse", "<init>", "(Ljava/lang/String;Lc70/j;Lc70/c;Lc70/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lc70/j;", "b", "()Lc70/j;", PhoneLaunchActivity.TAG, "Lc70/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc70/c;", "g", "Lc70/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lc70/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c70.m, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIInviteLandingResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIInviteLandingRedirectResponse tripsUIInviteLandingRedirectResponse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIInviteLandingFailureResponse tripsUIInviteLandingFailureResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse;

    public TripsUIInviteLandingResponse(@NotNull String __typename, TripsUIInviteLandingRedirectResponse tripsUIInviteLandingRedirectResponse, TripsUIInviteLandingFailureResponse tripsUIInviteLandingFailureResponse, TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIInviteLandingRedirectResponse = tripsUIInviteLandingRedirectResponse;
        this.tripsUIInviteLandingFailureResponse = tripsUIInviteLandingFailureResponse;
        this.tripsUIInviteLandingSuccessResponse = tripsUIInviteLandingSuccessResponse;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIInviteLandingFailureResponse getTripsUIInviteLandingFailureResponse() {
        return this.tripsUIInviteLandingFailureResponse;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIInviteLandingRedirectResponse getTripsUIInviteLandingRedirectResponse() {
        return this.tripsUIInviteLandingRedirectResponse;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIInviteLandingSuccessResponse getTripsUIInviteLandingSuccessResponse() {
        return this.tripsUIInviteLandingSuccessResponse;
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
        if (!(other instanceof TripsUIInviteLandingResponse)) {
            return false;
        }
        TripsUIInviteLandingResponse tripsUIInviteLandingResponse = (TripsUIInviteLandingResponse) other;
        return Intrinsics.m123810e(this.__typename, tripsUIInviteLandingResponse.__typename) && Intrinsics.m123810e(this.tripsUIInviteLandingRedirectResponse, tripsUIInviteLandingResponse.tripsUIInviteLandingRedirectResponse) && Intrinsics.m123810e(this.tripsUIInviteLandingFailureResponse, tripsUIInviteLandingResponse.tripsUIInviteLandingFailureResponse) && Intrinsics.m123810e(this.tripsUIInviteLandingSuccessResponse, tripsUIInviteLandingResponse.tripsUIInviteLandingSuccessResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIInviteLandingRedirectResponse tripsUIInviteLandingRedirectResponse = this.tripsUIInviteLandingRedirectResponse;
        int iHashCode2 = (iHashCode + (tripsUIInviteLandingRedirectResponse == null ? 0 : tripsUIInviteLandingRedirectResponse.hashCode())) * 31;
        TripsUIInviteLandingFailureResponse tripsUIInviteLandingFailureResponse = this.tripsUIInviteLandingFailureResponse;
        int iHashCode3 = (iHashCode2 + (tripsUIInviteLandingFailureResponse == null ? 0 : tripsUIInviteLandingFailureResponse.hashCode())) * 31;
        TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse = this.tripsUIInviteLandingSuccessResponse;
        return iHashCode3 + (tripsUIInviteLandingSuccessResponse != null ? tripsUIInviteLandingSuccessResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIInviteLandingResponse(__typename=" + this.__typename + ", tripsUIInviteLandingRedirectResponse=" + this.tripsUIInviteLandingRedirectResponse + ", tripsUIInviteLandingFailureResponse=" + this.tripsUIInviteLandingFailureResponse + ", tripsUIInviteLandingSuccessResponse=" + this.tripsUIInviteLandingSuccessResponse + ")";
    }
}
