package tk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ltk0/h0;", "", "", "confirmationStatus", PackagesConstants.PACKAGES_CHECKOUT_URL, "checkoutSessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.h0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UpdateAndBookInputParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String confirmationStatus;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String checkoutUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String checkoutSessionId;

    public UpdateAndBookInputParams(String str, String str2, String str3) {
        this.confirmationStatus = str;
        this.checkoutUrl = str2;
        this.checkoutSessionId = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    /* renamed from: c, reason: from getter */
    public final String getConfirmationStatus() {
        return this.confirmationStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAndBookInputParams)) {
            return false;
        }
        UpdateAndBookInputParams updateAndBookInputParams = (UpdateAndBookInputParams) other;
        return Intrinsics.m123810e(this.confirmationStatus, updateAndBookInputParams.confirmationStatus) && Intrinsics.m123810e(this.checkoutUrl, updateAndBookInputParams.checkoutUrl) && Intrinsics.m123810e(this.checkoutSessionId, updateAndBookInputParams.checkoutSessionId);
    }

    public int hashCode() {
        String str = this.confirmationStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checkoutUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.checkoutSessionId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpdateAndBookInputParams(confirmationStatus=" + this.confirmationStatus + ", checkoutUrl=" + this.checkoutUrl + ", checkoutSessionId=" + this.checkoutSessionId + ")";
    }
}
