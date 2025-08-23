package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingItemsBreakdownCardFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f\u0018B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006 "}, m122960d2 = {"Lre/m8;", "Lma/m0;", "", "description", "", "Lre/m8$b;", "itemsBreakdownAnalytics", "itemsBreakdownHeading", "Lre/m8$a;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "b", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.m8, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingItemsBreakdownCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ItemsBreakdownAnalytic> itemsBreakdownAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemsBreakdownHeading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* compiled from: BookingServicingItemsBreakdownCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/m8$a;", "", "", "__typename", "Lre/u0;", "bookingServicingBreakdownItemFragment", "<init>", "(Ljava/lang/String;Lre/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/u0;", "()Lre/u0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.m8$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingBreakdownItemFragment bookingServicingBreakdownItemFragment;

        public Item(@NotNull String __typename, @NotNull BookingServicingBreakdownItemFragment bookingServicingBreakdownItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingBreakdownItemFragment, "bookingServicingBreakdownItemFragment");
            this.__typename = __typename;
            this.bookingServicingBreakdownItemFragment = bookingServicingBreakdownItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingBreakdownItemFragment getBookingServicingBreakdownItemFragment() {
            return this.bookingServicingBreakdownItemFragment;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.bookingServicingBreakdownItemFragment, item.bookingServicingBreakdownItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingBreakdownItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", bookingServicingBreakdownItemFragment=" + this.bookingServicingBreakdownItemFragment + ")";
        }
    }

    /* compiled from: BookingServicingItemsBreakdownCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/m8$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.m8$b, reason: from toString */
    public static final /* data */ class ItemsBreakdownAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ItemsBreakdownAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ItemsBreakdownAnalytic)) {
                return false;
            }
            ItemsBreakdownAnalytic itemsBreakdownAnalytic = (ItemsBreakdownAnalytic) other;
            return Intrinsics.m123810e(this.__typename, itemsBreakdownAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, itemsBreakdownAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemsBreakdownAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public BookingServicingItemsBreakdownCardFragment(@NotNull String description, List<ItemsBreakdownAnalytic> list, @NotNull String itemsBreakdownHeading, @NotNull List<Item> items) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(itemsBreakdownHeading, "itemsBreakdownHeading");
        Intrinsics.checkNotNullParameter(items, "items");
        this.description = description;
        this.itemsBreakdownAnalytics = list;
        this.itemsBreakdownHeading = itemsBreakdownHeading;
        this.items = items;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b */
    public final List<Item> m201599b() {
        return this.items;
    }

    /* renamed from: c */
    public final List<ItemsBreakdownAnalytic> m201600c() {
        return this.itemsBreakdownAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getItemsBreakdownHeading() {
        return this.itemsBreakdownHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingItemsBreakdownCardFragment)) {
            return false;
        }
        BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment = (BookingServicingItemsBreakdownCardFragment) other;
        return Intrinsics.m123810e(this.description, bookingServicingItemsBreakdownCardFragment.description) && Intrinsics.m123810e(this.itemsBreakdownAnalytics, bookingServicingItemsBreakdownCardFragment.itemsBreakdownAnalytics) && Intrinsics.m123810e(this.itemsBreakdownHeading, bookingServicingItemsBreakdownCardFragment.itemsBreakdownHeading) && Intrinsics.m123810e(this.items, bookingServicingItemsBreakdownCardFragment.items);
    }

    public int hashCode() {
        int iHashCode = this.description.hashCode() * 31;
        List<ItemsBreakdownAnalytic> list = this.itemsBreakdownAnalytics;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.itemsBreakdownHeading.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingItemsBreakdownCardFragment(description=" + this.description + ", itemsBreakdownAnalytics=" + this.itemsBreakdownAnalytics + ", itemsBreakdownHeading=" + this.itemsBreakdownHeading + ", items=" + this.items + ")";
    }
}
