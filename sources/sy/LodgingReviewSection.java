package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardGuestRatingSection;

/* compiled from: LodgingReviewSection.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001c B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lsy/t8;", "Lma/m0;", "", "Lsy/t8$a;", "items", "Lsy/t8$b;", "itemsHeader", "Lsy/t8$c;", "rating", "<init>", "(Ljava/util/List;Lsy/t8$b;Lsy/t8$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lsy/t8$b;", "b", "()Lsy/t8$b;", PhoneLaunchActivity.TAG, "Lsy/t8$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/t8$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.t8, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingReviewSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Item> items;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ItemsHeader itemsHeader;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Rating rating;

    /* compiled from: LodgingReviewSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/t8$a;", "", "", "__typename", "Lge/ja;", "egdsTextListItem", "<init>", "(Ljava/lang/String;Lge/ja;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ja;", "()Lge/ja;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.t8$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextListItem egdsTextListItem;

        public Item(@NotNull String __typename, @NotNull EgdsTextListItem egdsTextListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextListItem, "egdsTextListItem");
            this.__typename = __typename;
            this.egdsTextListItem = egdsTextListItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextListItem getEgdsTextListItem() {
            return this.egdsTextListItem;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.egdsTextListItem, item.egdsTextListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", egdsTextListItem=" + this.egdsTextListItem + ")";
        }
    }

    /* compiled from: LodgingReviewSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/t8$b;", "", "", "__typename", "Lsy/f7;", "lodgingOfferSelectionHeader", "<init>", "(Ljava/lang/String;Lsy/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/f7;", "()Lsy/f7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.t8$b, reason: from toString */
    public static final /* data */ class ItemsHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferSelectionHeader lodgingOfferSelectionHeader;

        public ItemsHeader(@NotNull String __typename, @NotNull LodgingOfferSelectionHeader lodgingOfferSelectionHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferSelectionHeader, "lodgingOfferSelectionHeader");
            this.__typename = __typename;
            this.lodgingOfferSelectionHeader = lodgingOfferSelectionHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferSelectionHeader getLodgingOfferSelectionHeader() {
            return this.lodgingOfferSelectionHeader;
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
            if (!(other instanceof ItemsHeader)) {
                return false;
            }
            ItemsHeader itemsHeader = (ItemsHeader) other;
            return Intrinsics.m123810e(this.__typename, itemsHeader.__typename) && Intrinsics.m123810e(this.lodgingOfferSelectionHeader, itemsHeader.lodgingOfferSelectionHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferSelectionHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemsHeader(__typename=" + this.__typename + ", lodgingOfferSelectionHeader=" + this.lodgingOfferSelectionHeader + ")";
        }
    }

    /* compiled from: LodgingReviewSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/t8$c;", "", "", "__typename", "Loy/q2;", "lodgingCardGuestRatingSection", "<init>", "(Ljava/lang/String;Loy/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/q2;", "()Loy/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.t8$c, reason: from toString */
    public static final /* data */ class Rating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardGuestRatingSection lodgingCardGuestRatingSection;

        public Rating(@NotNull String __typename, @NotNull LodgingCardGuestRatingSection lodgingCardGuestRatingSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardGuestRatingSection, "lodgingCardGuestRatingSection");
            this.__typename = __typename;
            this.lodgingCardGuestRatingSection = lodgingCardGuestRatingSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardGuestRatingSection getLodgingCardGuestRatingSection() {
            return this.lodgingCardGuestRatingSection;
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
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.m123810e(this.__typename, rating.__typename) && Intrinsics.m123810e(this.lodgingCardGuestRatingSection, rating.lodgingCardGuestRatingSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardGuestRatingSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rating(__typename=" + this.__typename + ", lodgingCardGuestRatingSection=" + this.lodgingCardGuestRatingSection + ")";
        }
    }

    public LodgingReviewSection(List<Item> list, ItemsHeader itemsHeader, Rating rating) {
        this.items = list;
        this.itemsHeader = itemsHeader;
        this.rating = rating;
    }

    /* renamed from: a */
    public final List<Item> m221999a() {
        return this.items;
    }

    /* renamed from: b, reason: from getter */
    public final ItemsHeader getItemsHeader() {
        return this.itemsHeader;
    }

    /* renamed from: c, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingReviewSection)) {
            return false;
        }
        LodgingReviewSection lodgingReviewSection = (LodgingReviewSection) other;
        return Intrinsics.m123810e(this.items, lodgingReviewSection.items) && Intrinsics.m123810e(this.itemsHeader, lodgingReviewSection.itemsHeader) && Intrinsics.m123810e(this.rating, lodgingReviewSection.rating);
    }

    public int hashCode() {
        List<Item> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ItemsHeader itemsHeader = this.itemsHeader;
        int iHashCode2 = (iHashCode + (itemsHeader == null ? 0 : itemsHeader.hashCode())) * 31;
        Rating rating = this.rating;
        return iHashCode2 + (rating != null ? rating.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingReviewSection(items=" + this.items + ", itemsHeader=" + this.itemsHeader + ", rating=" + this.rating + ")";
    }
}
