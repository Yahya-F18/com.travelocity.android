package ud2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UisPrimeData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0011¨\u0006'"}, m122960d2 = {"Lud2/h;", "", "", "productId", "", "productType", "", "sponsored", "Lud2/g;", "pinned", "adCopy", "sortPosition", "<init>", "(ILjava/lang/String;ZLud2/g;ZI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getProductId", "b", "Ljava/lang/String;", "getProductType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getSponsored", "()Z", "d", "Lud2/g;", "getPinned", "()Lud2/g;", "e", "getAdCopy", PhoneLaunchActivity.TAG, "getSortPosition", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ud2.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class UisAllHotelProduct {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("productId")
    public final int productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("productType")
    @NotNull
    public final String productType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("sponsored")
    public final boolean sponsored;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("pinned")
    @NotNull
    public final PinnedResultData pinned;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("adCopy")
    public final boolean adCopy;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("sortPosition")
    public final int sortPosition;

    public UisAllHotelProduct(int i14, @NotNull String productType, boolean z14, @NotNull PinnedResultData pinned, boolean z15, int i15) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        this.productId = i14;
        this.productType = productType;
        this.sponsored = z14;
        this.pinned = pinned;
        this.adCopy = z15;
        this.sortPosition = i15;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UisAllHotelProduct)) {
            return false;
        }
        UisAllHotelProduct uisAllHotelProduct = (UisAllHotelProduct) other;
        return this.productId == uisAllHotelProduct.productId && Intrinsics.m123810e(this.productType, uisAllHotelProduct.productType) && this.sponsored == uisAllHotelProduct.sponsored && Intrinsics.m123810e(this.pinned, uisAllHotelProduct.pinned) && this.adCopy == uisAllHotelProduct.adCopy && this.sortPosition == uisAllHotelProduct.sortPosition;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.productId) * 31) + this.productType.hashCode()) * 31) + Boolean.hashCode(this.sponsored)) * 31) + this.pinned.hashCode()) * 31) + Boolean.hashCode(this.adCopy)) * 31) + Integer.hashCode(this.sortPosition);
    }

    @NotNull
    public String toString() {
        return "UisAllHotelProduct(productId=" + this.productId + ", productType=" + this.productType + ", sponsored=" + this.sponsored + ", pinned=" + this.pinned + ", adCopy=" + this.adCopy + ", sortPosition=" + this.sortPosition + ")";
    }
}
