package nn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltySaveYourWayViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lnn1/j1;", "", "", "isSaveApplied", "", "checkoutSessionId", "financialAdjustmentId", "errorText", "pleaseTryAgain", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "e", "()Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nn1.j1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LoyaltySYWDataOnRadioOptionsUpdate {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isSaveApplied;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String financialAdjustmentId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pleaseTryAgain;

    public LoyaltySYWDataOnRadioOptionsUpdate(boolean z14, @NotNull String checkoutSessionId, @NotNull String financialAdjustmentId, @NotNull String errorText, @NotNull String pleaseTryAgain) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(financialAdjustmentId, "financialAdjustmentId");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(pleaseTryAgain, "pleaseTryAgain");
        this.isSaveApplied = z14;
        this.checkoutSessionId = checkoutSessionId;
        this.financialAdjustmentId = financialAdjustmentId;
        this.errorText = errorText;
        this.pleaseTryAgain = pleaseTryAgain;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFinancialAdjustmentId() {
        return this.financialAdjustmentId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPleaseTryAgain() {
        return this.pleaseTryAgain;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsSaveApplied() {
        return this.isSaveApplied;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltySYWDataOnRadioOptionsUpdate)) {
            return false;
        }
        LoyaltySYWDataOnRadioOptionsUpdate loyaltySYWDataOnRadioOptionsUpdate = (LoyaltySYWDataOnRadioOptionsUpdate) other;
        return this.isSaveApplied == loyaltySYWDataOnRadioOptionsUpdate.isSaveApplied && Intrinsics.m123810e(this.checkoutSessionId, loyaltySYWDataOnRadioOptionsUpdate.checkoutSessionId) && Intrinsics.m123810e(this.financialAdjustmentId, loyaltySYWDataOnRadioOptionsUpdate.financialAdjustmentId) && Intrinsics.m123810e(this.errorText, loyaltySYWDataOnRadioOptionsUpdate.errorText) && Intrinsics.m123810e(this.pleaseTryAgain, loyaltySYWDataOnRadioOptionsUpdate.pleaseTryAgain);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isSaveApplied) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.financialAdjustmentId.hashCode()) * 31) + this.errorText.hashCode()) * 31) + this.pleaseTryAgain.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoyaltySYWDataOnRadioOptionsUpdate(isSaveApplied=" + this.isSaveApplied + ", checkoutSessionId=" + this.checkoutSessionId + ", financialAdjustmentId=" + this.financialAdjustmentId + ", errorText=" + this.errorText + ", pleaseTryAgain=" + this.pleaseTryAgain + ")";
    }
}
