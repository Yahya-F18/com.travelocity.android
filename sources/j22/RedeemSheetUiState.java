package j22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: RedeemSheetUiState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lj22/s0;", "", "", "isRedeemSheetVisible", "isErrorVisible", "isLoadingVisible", "isSuccessSheetVisible", "<init>", "(ZZZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZZ)Lj22/s0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j22.s0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RedeemSheetUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isRedeemSheetVisible;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isErrorVisible;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isLoadingVisible;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isSuccessSheetVisible;

    public RedeemSheetUiState() {
        this(false, false, false, false, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ RedeemSheetUiState m107856b(RedeemSheetUiState redeemSheetUiState, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = redeemSheetUiState.isRedeemSheetVisible;
        }
        if ((i14 & 2) != 0) {
            z15 = redeemSheetUiState.isErrorVisible;
        }
        if ((i14 & 4) != 0) {
            z16 = redeemSheetUiState.isLoadingVisible;
        }
        if ((i14 & 8) != 0) {
            z17 = redeemSheetUiState.isSuccessSheetVisible;
        }
        return redeemSheetUiState.m107857a(z14, z15, z16, z17);
    }

    @NotNull
    /* renamed from: a */
    public final RedeemSheetUiState m107857a(boolean isRedeemSheetVisible, boolean isErrorVisible, boolean isLoadingVisible, boolean isSuccessSheetVisible) {
        return new RedeemSheetUiState(isRedeemSheetVisible, isErrorVisible, isLoadingVisible, isSuccessSheetVisible);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsErrorVisible() {
        return this.isErrorVisible;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsLoadingVisible() {
        return this.isLoadingVisible;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsRedeemSheetVisible() {
        return this.isRedeemSheetVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemSheetUiState)) {
            return false;
        }
        RedeemSheetUiState redeemSheetUiState = (RedeemSheetUiState) other;
        return this.isRedeemSheetVisible == redeemSheetUiState.isRedeemSheetVisible && this.isErrorVisible == redeemSheetUiState.isErrorVisible && this.isLoadingVisible == redeemSheetUiState.isLoadingVisible && this.isSuccessSheetVisible == redeemSheetUiState.isSuccessSheetVisible;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsSuccessSheetVisible() {
        return this.isSuccessSheetVisible;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isRedeemSheetVisible) * 31) + Boolean.hashCode(this.isErrorVisible)) * 31) + Boolean.hashCode(this.isLoadingVisible)) * 31) + Boolean.hashCode(this.isSuccessSheetVisible);
    }

    @NotNull
    public String toString() {
        return "RedeemSheetUiState(isRedeemSheetVisible=" + this.isRedeemSheetVisible + ", isErrorVisible=" + this.isErrorVisible + ", isLoadingVisible=" + this.isLoadingVisible + ", isSuccessSheetVisible=" + this.isSuccessSheetVisible + ")";
    }

    public RedeemSheetUiState(boolean z14, boolean z15, boolean z16, boolean z17) {
        this.isRedeemSheetVisible = z14;
        this.isErrorVisible = z15;
        this.isLoadingVisible = z16;
        this.isSuccessSheetVisible = z17;
    }

    public /* synthetic */ RedeemSheetUiState(boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17);
    }
}
