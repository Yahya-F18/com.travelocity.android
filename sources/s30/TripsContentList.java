package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.zt3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContentList.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B9\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Ls30/v5;", "Lma/m0;", "", "Ls30/v5$a;", "items", "", "primary", "secondaries", "Lmd0/zt3;", "theme", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lmd0/zt3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/zt3;", "()Lmd0/zt3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.v5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsContentList implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Item> items;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final zt3 theme;

    /* compiled from: TripsContentList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/v5$a;", "", "", "__typename", "Ls30/op;", "tripsViewContentLineItem", "<init>", "(Ljava/lang/String;Ls30/op;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/op;", "()Ls30/op;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.v5$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsViewContentLineItem tripsViewContentLineItem;

        public Item(@NotNull String __typename, @NotNull TripsViewContentLineItem tripsViewContentLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsViewContentLineItem, "tripsViewContentLineItem");
            this.__typename = __typename;
            this.tripsViewContentLineItem = tripsViewContentLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsViewContentLineItem getTripsViewContentLineItem() {
            return this.tripsViewContentLineItem;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.tripsViewContentLineItem, item.tripsViewContentLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsViewContentLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", tripsViewContentLineItem=" + this.tripsViewContentLineItem + ")";
        }
    }

    public TripsContentList(List<Item> list, String str, List<String> list2, @NotNull zt3 theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.items = list;
        this.primary = str;
        this.secondaries = list2;
        this.theme = theme;
    }

    /* renamed from: a */
    public final List<Item> m212712a() {
        return this.items;
    }

    /* renamed from: b, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: c */
    public final List<String> m212714c() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final zt3 getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsContentList)) {
            return false;
        }
        TripsContentList tripsContentList = (TripsContentList) other;
        return Intrinsics.m123810e(this.items, tripsContentList.items) && Intrinsics.m123810e(this.primary, tripsContentList.primary) && Intrinsics.m123810e(this.secondaries, tripsContentList.secondaries) && this.theme == tripsContentList.theme;
    }

    public int hashCode() {
        List<Item> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.primary;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.secondaries;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsContentList(items=" + this.items + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", theme=" + this.theme + ")";
    }
}
