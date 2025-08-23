package com.expedia.bookings.apollographql.fragment;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileBulletedListAPI.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileBulletedListAPI;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/ProfileBulletedListAPI$ListItem;", "listItems", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/expedia/bookings/apollographql/fragment/ProfileBulletedListAPI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getListItems", "ListItem", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileBulletedListAPI implements InterfaceC46486m0 {

    @NotNull
    private final List<ListItem> listItems;

    /* compiled from: ProfileBulletedListAPI.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileBulletedListAPI$ListItem;", "", "__typename", "", "egdsPlainTextAPI", "Lcom/expedia/bookings/apollographql/fragment/EgdsPlainTextAPI;", "egdsSpannableTextAPI", "Lcom/expedia/bookings/apollographql/fragment/EgdsSpannableTextAPI;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsPlainTextAPI;Lcom/expedia/bookings/apollographql/fragment/EgdsSpannableTextAPI;)V", "get__typename", "()Ljava/lang/String;", "getEgdsPlainTextAPI", "()Lcom/expedia/bookings/apollographql/fragment/EgdsPlainTextAPI;", "getEgdsSpannableTextAPI", "()Lcom/expedia/bookings/apollographql/fragment/EgdsSpannableTextAPI;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ListItem {

        @NotNull
        private final String __typename;
        private final EgdsPlainTextAPI egdsPlainTextAPI;
        private final EgdsSpannableTextAPI egdsSpannableTextAPI;

        public ListItem(@NotNull String __typename, EgdsPlainTextAPI egdsPlainTextAPI, EgdsSpannableTextAPI egdsSpannableTextAPI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsPlainTextAPI = egdsPlainTextAPI;
            this.egdsSpannableTextAPI = egdsSpannableTextAPI;
        }

        public static /* synthetic */ ListItem copy$default(ListItem listItem, String str, EgdsPlainTextAPI egdsPlainTextAPI, EgdsSpannableTextAPI egdsSpannableTextAPI, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = listItem.__typename;
            }
            if ((i14 & 2) != 0) {
                egdsPlainTextAPI = listItem.egdsPlainTextAPI;
            }
            if ((i14 & 4) != 0) {
                egdsSpannableTextAPI = listItem.egdsSpannableTextAPI;
            }
            return listItem.copy(str, egdsPlainTextAPI, egdsSpannableTextAPI);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final EgdsPlainTextAPI getEgdsPlainTextAPI() {
            return this.egdsPlainTextAPI;
        }

        /* renamed from: component3, reason: from getter */
        public final EgdsSpannableTextAPI getEgdsSpannableTextAPI() {
            return this.egdsSpannableTextAPI;
        }

        @NotNull
        public final ListItem copy(@NotNull String __typename, EgdsPlainTextAPI egdsPlainTextAPI, EgdsSpannableTextAPI egdsSpannableTextAPI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new ListItem(__typename, egdsPlainTextAPI, egdsSpannableTextAPI);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListItem)) {
                return false;
            }
            ListItem listItem = (ListItem) other;
            return Intrinsics.m123810e(this.__typename, listItem.__typename) && Intrinsics.m123810e(this.egdsPlainTextAPI, listItem.egdsPlainTextAPI) && Intrinsics.m123810e(this.egdsSpannableTextAPI, listItem.egdsSpannableTextAPI);
        }

        public final EgdsPlainTextAPI getEgdsPlainTextAPI() {
            return this.egdsPlainTextAPI;
        }

        public final EgdsSpannableTextAPI getEgdsSpannableTextAPI() {
            return this.egdsSpannableTextAPI;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsPlainTextAPI egdsPlainTextAPI = this.egdsPlainTextAPI;
            int iHashCode2 = (iHashCode + (egdsPlainTextAPI == null ? 0 : egdsPlainTextAPI.hashCode())) * 31;
            EgdsSpannableTextAPI egdsSpannableTextAPI = this.egdsSpannableTextAPI;
            return iHashCode2 + (egdsSpannableTextAPI != null ? egdsSpannableTextAPI.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ListItem(__typename=" + this.__typename + ", egdsPlainTextAPI=" + this.egdsPlainTextAPI + ", egdsSpannableTextAPI=" + this.egdsSpannableTextAPI + ")";
        }
    }

    public ProfileBulletedListAPI(@NotNull List<ListItem> listItems) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        this.listItems = listItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileBulletedListAPI copy$default(ProfileBulletedListAPI profileBulletedListAPI, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = profileBulletedListAPI.listItems;
        }
        return profileBulletedListAPI.copy(list);
    }

    @NotNull
    public final List<ListItem> component1() {
        return this.listItems;
    }

    @NotNull
    public final ProfileBulletedListAPI copy(@NotNull List<ListItem> listItems) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        return new ProfileBulletedListAPI(listItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProfileBulletedListAPI) && Intrinsics.m123810e(this.listItems, ((ProfileBulletedListAPI) other).listItems);
    }

    @NotNull
    public final List<ListItem> getListItems() {
        return this.listItems;
    }

    public int hashCode() {
        return this.listItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileBulletedListAPI(listItems=" + this.listItems + ")";
    }
}
