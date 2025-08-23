package ud2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UisPrimeData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lud2/i;", "", "", "numOfProducts", "", "Lud2/h;", "hotelProducts", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getNumOfProducts", "b", "Ljava/util/List;", "getHotelProducts", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ud2.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class UisAllHotelProducts {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("numOfProducts")
    public final int numOfProducts;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("hotelProducts")
    @NotNull
    public final List<UisAllHotelProduct> hotelProducts;

    public UisAllHotelProducts(int i14, @NotNull List<UisAllHotelProduct> hotelProducts) {
        Intrinsics.checkNotNullParameter(hotelProducts, "hotelProducts");
        this.numOfProducts = i14;
        this.hotelProducts = hotelProducts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UisAllHotelProducts)) {
            return false;
        }
        UisAllHotelProducts uisAllHotelProducts = (UisAllHotelProducts) other;
        return this.numOfProducts == uisAllHotelProducts.numOfProducts && Intrinsics.m123810e(this.hotelProducts, uisAllHotelProducts.hotelProducts);
    }

    public int hashCode() {
        return (Integer.hashCode(this.numOfProducts) * 31) + this.hotelProducts.hashCode();
    }

    @NotNull
    public String toString() {
        return "UisAllHotelProducts(numOfProducts=" + this.numOfProducts + ", hotelProducts=" + this.hotelProducts + ")";
    }
}
