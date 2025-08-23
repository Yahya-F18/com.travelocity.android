package e60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g60.TripsUIItemCardMenuItemChangeDates;
import g60.TripsUIItemCardMenuItemMoveConnectedItem;
import g60.TripsUIItemCardMenuItemPriceAlerts;
import g60.TripsUIItemCardMenuItemRemoveItemFromTrip;
import g60.TripsUIItemCardMenuItemSaveToTrip;
import g60.TripsUIItemCardMenuItemUpdateTrip;
import g60.TripsUIItemCardMenuViewPackage;
import g60.TripsUIMenuItemLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItemCardMenuItem.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b \u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\"\u00102\u001a\u0004\b#\u00103R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b'\u00106R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b+\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b/\u0010<¨\u0006="}, m122960d2 = {"Le60/s2;", "Lma/m0;", "", "__typename", "Lg60/t;", "tripsUIItemCardMenuItemChangeDates", "Lg60/y;", "tripsUIItemCardMenuItemMoveConnectedItem", "Lg60/d0;", "tripsUIItemCardMenuItemPriceAlerts", "Lg60/i0;", "tripsUIItemCardMenuItemRemoveItemFromTrip", "Lg60/n0;", "tripsUIItemCardMenuItemSaveToTrip", "Lg60/s0;", "tripsUIItemCardMenuItemUpdateTrip", "Lg60/y0;", "tripsUIItemCardMenuViewPackage", "Lg60/d1;", "tripsUIMenuItemLink", "<init>", "(Ljava/lang/String;Lg60/t;Lg60/y;Lg60/d0;Lg60/i0;Lg60/n0;Lg60/s0;Lg60/y0;Lg60/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "Lg60/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lg60/t;", PhoneLaunchActivity.TAG, "Lg60/y;", "b", "()Lg60/y;", "g", "Lg60/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lg60/d0;", "h", "Lg60/i0;", "()Lg60/i0;", "Lg60/n0;", "()Lg60/n0;", "j", "Lg60/s0;", "()Lg60/s0;", "k", "Lg60/y0;", "()Lg60/y0;", "l", "Lg60/d1;", "()Lg60/d1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.s2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItemCardMenuItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuItemChangeDates tripsUIItemCardMenuItemChangeDates;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuItemPriceAlerts tripsUIItemCardMenuItemPriceAlerts;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuItemSaveToTrip tripsUIItemCardMenuItemSaveToTrip;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TripsUIMenuItemLink tripsUIMenuItemLink;

    public TripsUIItemCardMenuItem(@NotNull String __typename, TripsUIItemCardMenuItemChangeDates tripsUIItemCardMenuItemChangeDates, TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, TripsUIItemCardMenuItemPriceAlerts tripsUIItemCardMenuItemPriceAlerts, TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip, TripsUIItemCardMenuItemSaveToTrip tripsUIItemCardMenuItemSaveToTrip, TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip, TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage, TripsUIMenuItemLink tripsUIMenuItemLink) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIItemCardMenuItemChangeDates = tripsUIItemCardMenuItemChangeDates;
        this.tripsUIItemCardMenuItemMoveConnectedItem = tripsUIItemCardMenuItemMoveConnectedItem;
        this.tripsUIItemCardMenuItemPriceAlerts = tripsUIItemCardMenuItemPriceAlerts;
        this.tripsUIItemCardMenuItemRemoveItemFromTrip = tripsUIItemCardMenuItemRemoveItemFromTrip;
        this.tripsUIItemCardMenuItemSaveToTrip = tripsUIItemCardMenuItemSaveToTrip;
        this.tripsUIItemCardMenuItemUpdateTrip = tripsUIItemCardMenuItemUpdateTrip;
        this.tripsUIItemCardMenuViewPackage = tripsUIItemCardMenuViewPackage;
        this.tripsUIMenuItemLink = tripsUIMenuItemLink;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIItemCardMenuItemChangeDates getTripsUIItemCardMenuItemChangeDates() {
        return this.tripsUIItemCardMenuItemChangeDates;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIItemCardMenuItemMoveConnectedItem getTripsUIItemCardMenuItemMoveConnectedItem() {
        return this.tripsUIItemCardMenuItemMoveConnectedItem;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIItemCardMenuItemPriceAlerts getTripsUIItemCardMenuItemPriceAlerts() {
        return this.tripsUIItemCardMenuItemPriceAlerts;
    }

    /* renamed from: d, reason: from getter */
    public final TripsUIItemCardMenuItemRemoveItemFromTrip getTripsUIItemCardMenuItemRemoveItemFromTrip() {
        return this.tripsUIItemCardMenuItemRemoveItemFromTrip;
    }

    /* renamed from: e, reason: from getter */
    public final TripsUIItemCardMenuItemSaveToTrip getTripsUIItemCardMenuItemSaveToTrip() {
        return this.tripsUIItemCardMenuItemSaveToTrip;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItemCardMenuItem)) {
            return false;
        }
        TripsUIItemCardMenuItem tripsUIItemCardMenuItem = (TripsUIItemCardMenuItem) other;
        return Intrinsics.m123810e(this.__typename, tripsUIItemCardMenuItem.__typename) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemChangeDates, tripsUIItemCardMenuItem.tripsUIItemCardMenuItemChangeDates) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemMoveConnectedItem, tripsUIItemCardMenuItem.tripsUIItemCardMenuItemMoveConnectedItem) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemPriceAlerts, tripsUIItemCardMenuItem.tripsUIItemCardMenuItemPriceAlerts) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemRemoveItemFromTrip, tripsUIItemCardMenuItem.tripsUIItemCardMenuItemRemoveItemFromTrip) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemSaveToTrip, tripsUIItemCardMenuItem.tripsUIItemCardMenuItemSaveToTrip) && Intrinsics.m123810e(this.tripsUIItemCardMenuItemUpdateTrip, tripsUIItemCardMenuItem.tripsUIItemCardMenuItemUpdateTrip) && Intrinsics.m123810e(this.tripsUIItemCardMenuViewPackage, tripsUIItemCardMenuItem.tripsUIItemCardMenuViewPackage) && Intrinsics.m123810e(this.tripsUIMenuItemLink, tripsUIItemCardMenuItem.tripsUIMenuItemLink);
    }

    /* renamed from: f, reason: from getter */
    public final TripsUIItemCardMenuItemUpdateTrip getTripsUIItemCardMenuItemUpdateTrip() {
        return this.tripsUIItemCardMenuItemUpdateTrip;
    }

    /* renamed from: g, reason: from getter */
    public final TripsUIItemCardMenuViewPackage getTripsUIItemCardMenuViewPackage() {
        return this.tripsUIItemCardMenuViewPackage;
    }

    /* renamed from: h, reason: from getter */
    public final TripsUIMenuItemLink getTripsUIMenuItemLink() {
        return this.tripsUIMenuItemLink;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIItemCardMenuItemChangeDates tripsUIItemCardMenuItemChangeDates = this.tripsUIItemCardMenuItemChangeDates;
        int iHashCode2 = (iHashCode + (tripsUIItemCardMenuItemChangeDates == null ? 0 : tripsUIItemCardMenuItemChangeDates.hashCode())) * 31;
        TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem = this.tripsUIItemCardMenuItemMoveConnectedItem;
        int iHashCode3 = (iHashCode2 + (tripsUIItemCardMenuItemMoveConnectedItem == null ? 0 : tripsUIItemCardMenuItemMoveConnectedItem.hashCode())) * 31;
        TripsUIItemCardMenuItemPriceAlerts tripsUIItemCardMenuItemPriceAlerts = this.tripsUIItemCardMenuItemPriceAlerts;
        int iHashCode4 = (iHashCode3 + (tripsUIItemCardMenuItemPriceAlerts == null ? 0 : tripsUIItemCardMenuItemPriceAlerts.hashCode())) * 31;
        TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip = this.tripsUIItemCardMenuItemRemoveItemFromTrip;
        int iHashCode5 = (iHashCode4 + (tripsUIItemCardMenuItemRemoveItemFromTrip == null ? 0 : tripsUIItemCardMenuItemRemoveItemFromTrip.hashCode())) * 31;
        TripsUIItemCardMenuItemSaveToTrip tripsUIItemCardMenuItemSaveToTrip = this.tripsUIItemCardMenuItemSaveToTrip;
        int iHashCode6 = (iHashCode5 + (tripsUIItemCardMenuItemSaveToTrip == null ? 0 : tripsUIItemCardMenuItemSaveToTrip.hashCode())) * 31;
        TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip = this.tripsUIItemCardMenuItemUpdateTrip;
        int iHashCode7 = (iHashCode6 + (tripsUIItemCardMenuItemUpdateTrip == null ? 0 : tripsUIItemCardMenuItemUpdateTrip.hashCode())) * 31;
        TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage = this.tripsUIItemCardMenuViewPackage;
        int iHashCode8 = (iHashCode7 + (tripsUIItemCardMenuViewPackage == null ? 0 : tripsUIItemCardMenuViewPackage.hashCode())) * 31;
        TripsUIMenuItemLink tripsUIMenuItemLink = this.tripsUIMenuItemLink;
        return iHashCode8 + (tripsUIMenuItemLink != null ? tripsUIMenuItemLink.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "TripsUIItemCardMenuItem(__typename=" + this.__typename + ", tripsUIItemCardMenuItemChangeDates=" + this.tripsUIItemCardMenuItemChangeDates + ", tripsUIItemCardMenuItemMoveConnectedItem=" + this.tripsUIItemCardMenuItemMoveConnectedItem + ", tripsUIItemCardMenuItemPriceAlerts=" + this.tripsUIItemCardMenuItemPriceAlerts + ", tripsUIItemCardMenuItemRemoveItemFromTrip=" + this.tripsUIItemCardMenuItemRemoveItemFromTrip + ", tripsUIItemCardMenuItemSaveToTrip=" + this.tripsUIItemCardMenuItemSaveToTrip + ", tripsUIItemCardMenuItemUpdateTrip=" + this.tripsUIItemCardMenuItemUpdateTrip + ", tripsUIItemCardMenuViewPackage=" + this.tripsUIItemCardMenuViewPackage + ", tripsUIMenuItemLink=" + this.tripsUIMenuItemLink + ")";
    }
}
