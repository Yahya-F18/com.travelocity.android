package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityResponse.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lo03/f4;", "Lma/m0;", "", "__typename", "Lo03/e6;", "identitySuccessResponse", "Lo03/a2;", "identityErrorResponse", "Lo03/d4;", "identityResendPasscodeSubmitResponse", "Lo03/h4;", "identityRetrieveATOResponse", "<init>", "(Ljava/lang/String;Lo03/e6;Lo03/a2;Lo03/d4;Lo03/h4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lo03/e6;", "()Lo03/e6;", PhoneLaunchActivity.TAG, "Lo03/a2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo03/a2;", "g", "Lo03/d4;", "b", "()Lo03/d4;", "h", "Lo03/h4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo03/h4;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.f4, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final IdentitySuccessResponse identitySuccessResponse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final IdentityErrorResponse identityErrorResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final IdentityResendPasscodeSubmitResponse identityResendPasscodeSubmitResponse;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final IdentityRetrieveATOResponse identityRetrieveATOResponse;

    public IdentityResponse(@NotNull String __typename, IdentitySuccessResponse identitySuccessResponse, IdentityErrorResponse identityErrorResponse, IdentityResendPasscodeSubmitResponse identityResendPasscodeSubmitResponse, IdentityRetrieveATOResponse identityRetrieveATOResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.identitySuccessResponse = identitySuccessResponse;
        this.identityErrorResponse = identityErrorResponse;
        this.identityResendPasscodeSubmitResponse = identityResendPasscodeSubmitResponse;
        this.identityRetrieveATOResponse = identityRetrieveATOResponse;
    }

    /* renamed from: a, reason: from getter */
    public final IdentityErrorResponse getIdentityErrorResponse() {
        return this.identityErrorResponse;
    }

    /* renamed from: b, reason: from getter */
    public final IdentityResendPasscodeSubmitResponse getIdentityResendPasscodeSubmitResponse() {
        return this.identityResendPasscodeSubmitResponse;
    }

    /* renamed from: c, reason: from getter */
    public final IdentityRetrieveATOResponse getIdentityRetrieveATOResponse() {
        return this.identityRetrieveATOResponse;
    }

    /* renamed from: d, reason: from getter */
    public final IdentitySuccessResponse getIdentitySuccessResponse() {
        return this.identitySuccessResponse;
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
        if (!(other instanceof IdentityResponse)) {
            return false;
        }
        IdentityResponse identityResponse = (IdentityResponse) other;
        return Intrinsics.m123810e(this.__typename, identityResponse.__typename) && Intrinsics.m123810e(this.identitySuccessResponse, identityResponse.identitySuccessResponse) && Intrinsics.m123810e(this.identityErrorResponse, identityResponse.identityErrorResponse) && Intrinsics.m123810e(this.identityResendPasscodeSubmitResponse, identityResponse.identityResendPasscodeSubmitResponse) && Intrinsics.m123810e(this.identityRetrieveATOResponse, identityResponse.identityRetrieveATOResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        IdentitySuccessResponse identitySuccessResponse = this.identitySuccessResponse;
        int iHashCode2 = (iHashCode + (identitySuccessResponse == null ? 0 : identitySuccessResponse.hashCode())) * 31;
        IdentityErrorResponse identityErrorResponse = this.identityErrorResponse;
        int iHashCode3 = (iHashCode2 + (identityErrorResponse == null ? 0 : identityErrorResponse.hashCode())) * 31;
        IdentityResendPasscodeSubmitResponse identityResendPasscodeSubmitResponse = this.identityResendPasscodeSubmitResponse;
        int iHashCode4 = (iHashCode3 + (identityResendPasscodeSubmitResponse == null ? 0 : identityResendPasscodeSubmitResponse.hashCode())) * 31;
        IdentityRetrieveATOResponse identityRetrieveATOResponse = this.identityRetrieveATOResponse;
        return iHashCode4 + (identityRetrieveATOResponse != null ? identityRetrieveATOResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityResponse(__typename=" + this.__typename + ", identitySuccessResponse=" + this.identitySuccessResponse + ", identityErrorResponse=" + this.identityErrorResponse + ", identityResendPasscodeSubmitResponse=" + this.identityResendPasscodeSubmitResponse + ", identityRetrieveATOResponse=" + this.identityRetrieveATOResponse + ")";
    }
}
