package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemDetails.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001a\u0010\u000f¨\u0006 "}, m122960d2 = {"Lpi/q;", "Lma/m0;", "", "display_name", "item_image_url", "item_url", "", "qty", "sku", "unit_price", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "I", "h", "i", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.q, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ItemDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String display_name;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String item_image_url;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String item_url;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int qty;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sku;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int unit_price;

    public ItemDetails(@NotNull String display_name, @NotNull String item_image_url, @NotNull String item_url, int i14, @NotNull String sku, int i15) {
        Intrinsics.checkNotNullParameter(display_name, "display_name");
        Intrinsics.checkNotNullParameter(item_image_url, "item_image_url");
        Intrinsics.checkNotNullParameter(item_url, "item_url");
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.display_name = display_name;
        this.item_image_url = item_image_url;
        this.item_url = item_url;
        this.qty = i14;
        this.sku = sku;
        this.unit_price = i15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDisplay_name() {
        return this.display_name;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItem_image_url() {
        return this.item_image_url;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getItem_url() {
        return this.item_url;
    }

    /* renamed from: d, reason: from getter */
    public final int getQty() {
        return this.qty;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemDetails)) {
            return false;
        }
        ItemDetails itemDetails = (ItemDetails) other;
        return Intrinsics.m123810e(this.display_name, itemDetails.display_name) && Intrinsics.m123810e(this.item_image_url, itemDetails.item_image_url) && Intrinsics.m123810e(this.item_url, itemDetails.item_url) && this.qty == itemDetails.qty && Intrinsics.m123810e(this.sku, itemDetails.sku) && this.unit_price == itemDetails.unit_price;
    }

    /* renamed from: f, reason: from getter */
    public final int getUnit_price() {
        return this.unit_price;
    }

    public int hashCode() {
        return (((((((((this.display_name.hashCode() * 31) + this.item_image_url.hashCode()) * 31) + this.item_url.hashCode()) * 31) + Integer.hashCode(this.qty)) * 31) + this.sku.hashCode()) * 31) + Integer.hashCode(this.unit_price);
    }

    @NotNull
    public String toString() {
        return "ItemDetails(display_name=" + this.display_name + ", item_image_url=" + this.item_image_url + ", item_url=" + this.item_url + ", qty=" + this.qty + ", sku=" + this.sku + ", unit_price=" + this.unit_price + ")";
    }
}
