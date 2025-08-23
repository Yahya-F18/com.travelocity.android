package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x50.TripsUIMenu;

/* compiled from: TripsUIItineraryCardMenu.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lu90/k3;", "Lma/m0;", "", "Lu90/k3$a;", "items", "Lu90/k3$b;", "menu", "<init>", "(Ljava/util/List;Lu90/k3$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lu90/k3$b;", "b", "()Lu90/k3$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.k3, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryCardMenu implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Menu menu;

    /* compiled from: TripsUIItineraryCardMenu.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b\u0019\u0010)¨\u0006*"}, m122960d2 = {"Lu90/k3$a;", "", "", "__typename", "Lu90/j;", "refreshItineraryItem", "Lu90/o;", "removeItineraryItem", "Lu90/w6;", "unSaveItemFromItinerary", "Lu90/x0;", "tripsUIItemCardMenuItemEditNote", "Lu90/a;", "deleteItineraryNote", "<init>", "(Ljava/lang/String;Lu90/j;Lu90/o;Lu90/w6;Lu90/x0;Lu90/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lu90/j;", "()Lu90/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lu90/o;", "()Lu90/o;", "d", "Lu90/w6;", "e", "()Lu90/w6;", "Lu90/x0;", "()Lu90/x0;", "Lu90/a;", "()Lu90/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.k3$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final RefreshItineraryItem refreshItineraryItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final RemoveItineraryItem removeItineraryItem;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UnSaveItemFromItinerary unSaveItemFromItinerary;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final DeleteItineraryNote deleteItineraryNote;

        public Item(@NotNull String __typename, RefreshItineraryItem refreshItineraryItem, RemoveItineraryItem removeItineraryItem, UnSaveItemFromItinerary unSaveItemFromItinerary, TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote, DeleteItineraryNote deleteItineraryNote) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.refreshItineraryItem = refreshItineraryItem;
            this.removeItineraryItem = removeItineraryItem;
            this.unSaveItemFromItinerary = unSaveItemFromItinerary;
            this.tripsUIItemCardMenuItemEditNote = tripsUIItemCardMenuItemEditNote;
            this.deleteItineraryNote = deleteItineraryNote;
        }

        /* renamed from: a, reason: from getter */
        public final DeleteItineraryNote getDeleteItineraryNote() {
            return this.deleteItineraryNote;
        }

        /* renamed from: b, reason: from getter */
        public final RefreshItineraryItem getRefreshItineraryItem() {
            return this.refreshItineraryItem;
        }

        /* renamed from: c, reason: from getter */
        public final RemoveItineraryItem getRemoveItineraryItem() {
            return this.removeItineraryItem;
        }

        /* renamed from: d, reason: from getter */
        public final TripsUIItemCardMenuItemEditNote getTripsUIItemCardMenuItemEditNote() {
            return this.tripsUIItemCardMenuItemEditNote;
        }

        /* renamed from: e, reason: from getter */
        public final UnSaveItemFromItinerary getUnSaveItemFromItinerary() {
            return this.unSaveItemFromItinerary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.refreshItineraryItem, item.refreshItineraryItem) && Intrinsics.m123810e(this.removeItineraryItem, item.removeItineraryItem) && Intrinsics.m123810e(this.unSaveItemFromItinerary, item.unSaveItemFromItinerary) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemEditNote, item.tripsUIItemCardMenuItemEditNote) && Intrinsics.m123810e(this.deleteItineraryNote, item.deleteItineraryNote);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            RefreshItineraryItem refreshItineraryItem = this.refreshItineraryItem;
            int iHashCode2 = (iHashCode + (refreshItineraryItem == null ? 0 : refreshItineraryItem.hashCode())) * 31;
            RemoveItineraryItem removeItineraryItem = this.removeItineraryItem;
            int iHashCode3 = (iHashCode2 + (removeItineraryItem == null ? 0 : removeItineraryItem.hashCode())) * 31;
            UnSaveItemFromItinerary unSaveItemFromItinerary = this.unSaveItemFromItinerary;
            int iHashCode4 = (iHashCode3 + (unSaveItemFromItinerary == null ? 0 : unSaveItemFromItinerary.hashCode())) * 31;
            TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote = this.tripsUIItemCardMenuItemEditNote;
            int iHashCode5 = (iHashCode4 + (tripsUIItemCardMenuItemEditNote == null ? 0 : tripsUIItemCardMenuItemEditNote.hashCode())) * 31;
            DeleteItineraryNote deleteItineraryNote = this.deleteItineraryNote;
            return iHashCode5 + (deleteItineraryNote != null ? deleteItineraryNote.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", refreshItineraryItem=" + this.refreshItineraryItem + ", removeItineraryItem=" + this.removeItineraryItem + ", unSaveItemFromItinerary=" + this.unSaveItemFromItinerary + ", tripsUIItemCardMenuItemEditNote=" + this.tripsUIItemCardMenuItemEditNote + ", deleteItineraryNote=" + this.deleteItineraryNote + ")";
        }
    }

    /* compiled from: TripsUIItineraryCardMenu.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/k3$b;", "", "", "__typename", "Lx50/f;", "tripsUIMenu", "<init>", "(Ljava/lang/String;Lx50/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx50/f;", "()Lx50/f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.k3$b, reason: from toString */
    public static final /* data */ class Menu {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIMenu tripsUIMenu;

        public Menu(@NotNull String __typename, @NotNull TripsUIMenu tripsUIMenu) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIMenu, "tripsUIMenu");
            this.__typename = __typename;
            this.tripsUIMenu = tripsUIMenu;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIMenu getTripsUIMenu() {
            return this.tripsUIMenu;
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
            if (!(other instanceof Menu)) {
                return false;
            }
            Menu menu = (Menu) other;
            return Intrinsics.m123810e(this.__typename, menu.__typename) && Intrinsics.m123810e(this.tripsUIMenu, menu.tripsUIMenu);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIMenu.hashCode();
        }

        @NotNull
        public String toString() {
            return "Menu(__typename=" + this.__typename + ", tripsUIMenu=" + this.tripsUIMenu + ")";
        }
    }

    public TripsUIItineraryCardMenu(@NotNull List<Item> items, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.items = items;
        this.menu = menu;
    }

    @NotNull
    /* renamed from: a */
    public final List<Item> m235652a() {
        return this.items;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Menu getMenu() {
        return this.menu;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItineraryCardMenu)) {
            return false;
        }
        TripsUIItineraryCardMenu tripsUIItineraryCardMenu = (TripsUIItineraryCardMenu) other;
        return Intrinsics.m123810e(this.items, tripsUIItineraryCardMenu.items) && Intrinsics.m123810e(this.menu, tripsUIItineraryCardMenu.menu);
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.menu.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryCardMenu(items=" + this.items + ", menu=" + this.menu + ")";
    }
}
