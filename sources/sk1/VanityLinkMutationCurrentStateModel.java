package sk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCreateCustomLinkSuccessResponse;
import p378kc.AffiliatesSwitch;

/* compiled from: VanityLinkMutationCurrentStateModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lsk1/d;", "", "", "errorMessage", "Lkc/r8;", "customLinkData", "Lkc/wr;", "affiliatesSwitch", "<init>", "(Ljava/lang/String;Lkc/r8;Lkc/wr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/r8;", "()Lkc/r8;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkc/wr;", "getAffiliatesSwitch", "()Lkc/wr;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class VanityLinkMutationCurrentStateModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AffiliatesCreateCustomLinkSuccessResponse customLinkData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AffiliatesSwitch affiliatesSwitch;

    public VanityLinkMutationCurrentStateModel() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesCreateCustomLinkSuccessResponse getCustomLinkData() {
        return this.customLinkData;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VanityLinkMutationCurrentStateModel)) {
            return false;
        }
        VanityLinkMutationCurrentStateModel vanityLinkMutationCurrentStateModel = (VanityLinkMutationCurrentStateModel) other;
        return Intrinsics.m123810e(this.errorMessage, vanityLinkMutationCurrentStateModel.errorMessage) && Intrinsics.m123810e(this.customLinkData, vanityLinkMutationCurrentStateModel.customLinkData) && Intrinsics.m123810e(this.affiliatesSwitch, vanityLinkMutationCurrentStateModel.affiliatesSwitch);
    }

    public int hashCode() {
        int iHashCode = this.errorMessage.hashCode() * 31;
        AffiliatesCreateCustomLinkSuccessResponse affiliatesCreateCustomLinkSuccessResponse = this.customLinkData;
        int iHashCode2 = (iHashCode + (affiliatesCreateCustomLinkSuccessResponse == null ? 0 : affiliatesCreateCustomLinkSuccessResponse.hashCode())) * 31;
        AffiliatesSwitch affiliatesSwitch = this.affiliatesSwitch;
        return iHashCode2 + (affiliatesSwitch != null ? affiliatesSwitch.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VanityLinkMutationCurrentStateModel(errorMessage=" + this.errorMessage + ", customLinkData=" + this.customLinkData + ", affiliatesSwitch=" + this.affiliatesSwitch + ")";
    }

    public VanityLinkMutationCurrentStateModel(@NotNull String errorMessage, AffiliatesCreateCustomLinkSuccessResponse affiliatesCreateCustomLinkSuccessResponse, AffiliatesSwitch affiliatesSwitch) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.customLinkData = affiliatesCreateCustomLinkSuccessResponse;
        this.affiliatesSwitch = affiliatesSwitch;
    }

    public /* synthetic */ VanityLinkMutationCurrentStateModel(String str, AffiliatesCreateCustomLinkSuccessResponse affiliatesCreateCustomLinkSuccessResponse, AffiliatesSwitch affiliatesSwitch, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? null : affiliatesCreateCustomLinkSuccessResponse, (i14 & 4) != 0 ? null : affiliatesSwitch);
    }
}
