package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.b21;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCategorizedListSection.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000fB[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJr\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b$\u0010\u0012R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b!\u0010 R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b%\u0010 R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b&\u0010\u0012¨\u0006("}, m122960d2 = {"Lwr/a5;", "Lma/m0;", "", "accessibilityMessage", "", "additionalInfo", "Lmd0/b21;", "category", "heading", "footnote", "Lwr/a5$a;", "items", "__typename", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmd0/b21;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Lmd0/b21;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lwr/a5;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lmd0/b21;", "()Lmd0/b21;", "g", "h", "i", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.a5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsCategorizedListSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> additionalInfo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final b21 category;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> footnote;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsCategorizedListSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lwr/a5$a;", "", "", "__typename", "Lwr/t4;", "flightsCategorizedListItem", "<init>", "(Ljava/lang/String;Lwr/t4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lwr/t4;)Lwr/a5$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lwr/t4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/t4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.a5$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedListItem flightsCategorizedListItem;

        public Item(@NotNull String __typename, @NotNull FlightsCategorizedListItem flightsCategorizedListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsCategorizedListItem, "flightsCategorizedListItem");
            this.__typename = __typename;
            this.flightsCategorizedListItem = flightsCategorizedListItem;
        }

        /* renamed from: b */
        public static /* synthetic */ Item m253649b(Item item, String str, FlightsCategorizedListItem flightsCategorizedListItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = item.__typename;
            }
            if ((i14 & 2) != 0) {
                flightsCategorizedListItem = item.flightsCategorizedListItem;
            }
            return item.m253650a(str, flightsCategorizedListItem);
        }

        @NotNull
        /* renamed from: a */
        public final Item m253650a(@NotNull String __typename, @NotNull FlightsCategorizedListItem flightsCategorizedListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsCategorizedListItem, "flightsCategorizedListItem");
            return new Item(__typename, flightsCategorizedListItem);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightsCategorizedListItem getFlightsCategorizedListItem() {
            return this.flightsCategorizedListItem;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.flightsCategorizedListItem, item.flightsCategorizedListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", flightsCategorizedListItem=" + this.flightsCategorizedListItem + ")";
        }
    }

    public FlightsCategorizedListSection(String str, List<String> list, b21 b21Var, String str2, List<String> list2, @NotNull List<Item> items, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.accessibilityMessage = str;
        this.additionalInfo = list;
        this.category = b21Var;
        this.heading = str2;
        this.footnote = list2;
        this.items = items;
        this.__typename = __typename;
    }

    /* renamed from: b */
    public static /* synthetic */ FlightsCategorizedListSection m253640b(FlightsCategorizedListSection flightsCategorizedListSection, String str, List list, b21 b21Var, String str2, List list2, List list3, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsCategorizedListSection.accessibilityMessage;
        }
        if ((i14 & 2) != 0) {
            list = flightsCategorizedListSection.additionalInfo;
        }
        if ((i14 & 4) != 0) {
            b21Var = flightsCategorizedListSection.category;
        }
        if ((i14 & 8) != 0) {
            str2 = flightsCategorizedListSection.heading;
        }
        if ((i14 & 16) != 0) {
            list2 = flightsCategorizedListSection.footnote;
        }
        if ((i14 & 32) != 0) {
            list3 = flightsCategorizedListSection.items;
        }
        if ((i14 & 64) != 0) {
            str3 = flightsCategorizedListSection.__typename;
        }
        List list4 = list3;
        String str4 = str3;
        List list5 = list2;
        b21 b21Var2 = b21Var;
        return flightsCategorizedListSection.m253641a(str, list, b21Var2, str2, list5, list4, str4);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsCategorizedListSection m253641a(String accessibilityMessage, List<String> additionalInfo, b21 category, String heading, List<String> footnote, @NotNull List<Item> items, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new FlightsCategorizedListSection(accessibilityMessage, additionalInfo, category, heading, footnote, items, __typename);
    }

    /* renamed from: c, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    /* renamed from: d */
    public final List<String> m253643d() {
        return this.additionalInfo;
    }

    /* renamed from: e, reason: from getter */
    public final b21 getCategory() {
        return this.category;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCategorizedListSection)) {
            return false;
        }
        FlightsCategorizedListSection flightsCategorizedListSection = (FlightsCategorizedListSection) other;
        return Intrinsics.m123810e(this.accessibilityMessage, flightsCategorizedListSection.accessibilityMessage) && Intrinsics.m123810e(this.additionalInfo, flightsCategorizedListSection.additionalInfo) && this.category == flightsCategorizedListSection.category && Intrinsics.m123810e(this.heading, flightsCategorizedListSection.heading) && Intrinsics.m123810e(this.footnote, flightsCategorizedListSection.footnote) && Intrinsics.m123810e(this.items, flightsCategorizedListSection.items) && Intrinsics.m123810e(this.__typename, flightsCategorizedListSection.__typename);
    }

    /* renamed from: f */
    public final List<String> m253645f() {
        return this.footnote;
    }

    /* renamed from: g, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: h */
    public final List<Item> m253647h() {
        return this.items;
    }

    public int hashCode() {
        String str = this.accessibilityMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.additionalInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        b21 b21Var = this.category;
        int iHashCode3 = (iHashCode2 + (b21Var == null ? 0 : b21Var.hashCode())) * 31;
        String str2 = this.heading;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.footnote;
        return ((((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.items.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "FlightsCategorizedListSection(accessibilityMessage=" + this.accessibilityMessage + ", additionalInfo=" + this.additionalInfo + ", category=" + this.category + ", heading=" + this.heading + ", footnote=" + this.footnote + ", items=" + this.items + ", __typename=" + this.__typename + ")";
    }
}
