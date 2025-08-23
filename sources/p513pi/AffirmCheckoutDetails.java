package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffirmCheckoutDetails.kt */
@kotlin.Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001d!B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0018\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010\u0012¨\u0006("}, m122960d2 = {"Lpi/a;", "Lma/m0;", "", "currency", "", "Lpi/a$a;", "items", "Lpi/a$b;", "merchant", "Lpi/a$c;", Key.METADATA, "", "total", "<init>", "(Ljava/lang/String;Ljava/util/List;Lpi/a$b;Lpi/a$c;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lpi/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpi/a$b;", "g", "Lpi/a$c;", "()Lpi/a$c;", "h", "I", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AffirmCheckoutDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String currency;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Merchant merchant;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Metadata metadata;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int total;

    /* compiled from: AffirmCheckoutDetails.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/a$a;", "", "", "__typename", "Lpi/q;", "itemDetails", "<init>", "(Ljava/lang/String;Lpi/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/q;", "()Lpi/q;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.a$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ItemDetails itemDetails;

        public Item(@NotNull String __typename, @NotNull ItemDetails itemDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(itemDetails, "itemDetails");
            this.__typename = __typename;
            this.itemDetails = itemDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ItemDetails getItemDetails() {
            return this.itemDetails;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.itemDetails, item.itemDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.itemDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", itemDetails=" + this.itemDetails + ")";
        }
    }

    /* compiled from: AffirmCheckoutDetails.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/a$b;", "", "", "__typename", "Lpi/s;", "merchantDetails", "<init>", "(Ljava/lang/String;Lpi/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/s;", "()Lpi/s;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.a$b, reason: from toString */
    public static final /* data */ class Merchant {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MerchantDetails merchantDetails;

        public Merchant(@NotNull String __typename, @NotNull MerchantDetails merchantDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
            this.__typename = __typename;
            this.merchantDetails = merchantDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MerchantDetails getMerchantDetails() {
            return this.merchantDetails;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Merchant)) {
                return false;
            }
            Merchant merchant = (Merchant) other;
            return Intrinsics.m123810e(this.__typename, merchant.__typename) && Intrinsics.m123810e(this.merchantDetails, merchant.merchantDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.merchantDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Merchant(__typename=" + this.__typename + ", merchantDetails=" + this.merchantDetails + ")";
        }
    }

    /* compiled from: AffirmCheckoutDetails.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/a$c;", "", "", "__typename", "Lpi/u;", Key.METADATA, "<init>", "(Ljava/lang/String;Lpi/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/u;", "()Lpi/u;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.a$c, reason: from toString */
    public static final /* data */ class Metadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p513pi.Metadata metadata;

        public Metadata(@NotNull String __typename, @NotNull p513pi.Metadata metadata) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            this.__typename = __typename;
            this.metadata = metadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p513pi.Metadata getMetadata() {
            return this.metadata;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return Intrinsics.m123810e(this.__typename, metadata.__typename) && Intrinsics.m123810e(this.metadata, metadata.metadata);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.metadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "Metadata(__typename=" + this.__typename + ", metadata=" + this.metadata + ")";
        }
    }

    public AffirmCheckoutDetails(@NotNull String currency, @NotNull List<Item> items, @NotNull Merchant merchant, @NotNull Metadata metadata, int i14) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(merchant, "merchant");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.currency = currency;
        this.items = items;
        this.merchant = merchant;
        this.metadata = metadata;
        this.total = i14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    /* renamed from: b */
    public final List<Item> m187627b() {
        return this.items;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Merchant getMerchant() {
        return this.merchant;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    /* renamed from: e, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffirmCheckoutDetails)) {
            return false;
        }
        AffirmCheckoutDetails affirmCheckoutDetails = (AffirmCheckoutDetails) other;
        return Intrinsics.m123810e(this.currency, affirmCheckoutDetails.currency) && Intrinsics.m123810e(this.items, affirmCheckoutDetails.items) && Intrinsics.m123810e(this.merchant, affirmCheckoutDetails.merchant) && Intrinsics.m123810e(this.metadata, affirmCheckoutDetails.metadata) && this.total == affirmCheckoutDetails.total;
    }

    public int hashCode() {
        return (((((((this.currency.hashCode() * 31) + this.items.hashCode()) * 31) + this.merchant.hashCode()) * 31) + this.metadata.hashCode()) * 31) + Integer.hashCode(this.total);
    }

    @NotNull
    public String toString() {
        return "AffirmCheckoutDetails(currency=" + this.currency + ", items=" + this.items + ", merchant=" + this.merchant + ", metadata=" + this.metadata + ", total=" + this.total + ")";
    }
}
