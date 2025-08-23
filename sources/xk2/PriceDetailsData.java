package xk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.FreeCancellation;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006&"}, m122960d2 = {"Lxk2/g;", "", "", "priceLinkTitle", "", "Lxk2/i;", "lineItems", "totalItems", "header", "Lxk2/c;", "footer", "Lsy/f3;", "freeCancellation", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lxk2/c;Lsy/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPriceLinkTitle", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lxk2/c;", "()Lxk2/c;", PhoneLaunchActivity.TAG, "Lsy/f3;", "()Lsy/f3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceDetailsData {

    /* renamed from: g */
    public static final int f343254g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String priceLinkTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<PriceDetailsLineItem> lineItems;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<PriceDetailsLineItem> totalItems;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Footer footer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FreeCancellation freeCancellation;

    public PriceDetailsData(String str, List<PriceDetailsLineItem> list, List<PriceDetailsLineItem> list2, String str2, @NotNull Footer footer, FreeCancellation freeCancellation) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.priceLinkTitle = str;
        this.lineItems = list;
        this.totalItems = list2;
        this.header = str2;
        this.footer = footer;
        this.freeCancellation = freeCancellation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* renamed from: b, reason: from getter */
    public final FreeCancellation getFreeCancellation() {
        return this.freeCancellation;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: d */
    public final List<PriceDetailsLineItem> m262386d() {
        return this.lineItems;
    }

    /* renamed from: e */
    public final List<PriceDetailsLineItem> m262387e() {
        return this.totalItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsData)) {
            return false;
        }
        PriceDetailsData priceDetailsData = (PriceDetailsData) other;
        return Intrinsics.m123810e(this.priceLinkTitle, priceDetailsData.priceLinkTitle) && Intrinsics.m123810e(this.lineItems, priceDetailsData.lineItems) && Intrinsics.m123810e(this.totalItems, priceDetailsData.totalItems) && Intrinsics.m123810e(this.header, priceDetailsData.header) && Intrinsics.m123810e(this.footer, priceDetailsData.footer) && Intrinsics.m123810e(this.freeCancellation, priceDetailsData.freeCancellation);
    }

    public int hashCode() {
        String str = this.priceLinkTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PriceDetailsLineItem> list = this.lineItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PriceDetailsLineItem> list2 = this.totalItems;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.header;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.footer.hashCode()) * 31;
        FreeCancellation freeCancellation = this.freeCancellation;
        return iHashCode4 + (freeCancellation != null ? freeCancellation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDetailsData(priceLinkTitle=" + this.priceLinkTitle + ", lineItems=" + this.lineItems + ", totalItems=" + this.totalItems + ", header=" + this.header + ", footer=" + this.footer + ", freeCancellation=" + this.freeCancellation + ")";
    }
}
