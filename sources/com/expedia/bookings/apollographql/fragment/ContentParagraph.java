package com.expedia.bookings.apollographql.fragment;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentParagraph.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ@\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;", "Lma/m0;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/apollographql/fragment/ContentParagraph$Item;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "getItems", "Item", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ContentParagraph implements InterfaceC46486m0 {
    private final List<Item> items;
    private final String primary;
    private final List<String> secondaries;

    /* compiled from: ContentParagraph.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ContentParagraph$Item;", "", "__typename", "", "contentTextItem", "Lcom/expedia/bookings/apollographql/fragment/ContentTextItem;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ContentTextItem;)V", "get__typename", "()Ljava/lang/String;", "getContentTextItem", "()Lcom/expedia/bookings/apollographql/fragment/ContentTextItem;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Item {

        @NotNull
        private final String __typename;
        private final ContentTextItem contentTextItem;

        public Item(@NotNull String __typename, ContentTextItem contentTextItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.contentTextItem = contentTextItem;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, ContentTextItem contentTextItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = item.__typename;
            }
            if ((i14 & 2) != 0) {
                contentTextItem = item.contentTextItem;
            }
            return item.copy(str, contentTextItem);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final ContentTextItem getContentTextItem() {
            return this.contentTextItem;
        }

        @NotNull
        public final Item copy(@NotNull String __typename, ContentTextItem contentTextItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Item(__typename, contentTextItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.contentTextItem, item.contentTextItem);
        }

        public final ContentTextItem getContentTextItem() {
            return this.contentTextItem;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ContentTextItem contentTextItem = this.contentTextItem;
            return iHashCode + (contentTextItem == null ? 0 : contentTextItem.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", contentTextItem=" + this.contentTextItem + ")";
        }
    }

    public ContentParagraph(String str, List<String> list, List<Item> list2) {
        this.primary = str;
        this.secondaries = list;
        this.items = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentParagraph copy$default(ContentParagraph contentParagraph, String str, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = contentParagraph.primary;
        }
        if ((i14 & 2) != 0) {
            list = contentParagraph.secondaries;
        }
        if ((i14 & 4) != 0) {
            list2 = contentParagraph.items;
        }
        return contentParagraph.copy(str, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public final List<String> component2() {
        return this.secondaries;
    }

    public final List<Item> component3() {
        return this.items;
    }

    @NotNull
    public final ContentParagraph copy(String primary, List<String> secondaries, List<Item> items) {
        return new ContentParagraph(primary, secondaries, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentParagraph)) {
            return false;
        }
        ContentParagraph contentParagraph = (ContentParagraph) other;
        return Intrinsics.m123810e(this.primary, contentParagraph.primary) && Intrinsics.m123810e(this.secondaries, contentParagraph.secondaries) && Intrinsics.m123810e(this.items, contentParagraph.items);
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Item> list2 = this.items;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ContentParagraph(primary=" + this.primary + ", secondaries=" + this.secondaries + ", items=" + this.items + ")";
    }
}
