package ta0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIAvatarGroupItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lta0/d;", "Lma/m0;", "", "__typename", "Lta0/f;", "tripsUIIconAvatarGroupItem", "Lta0/i;", "tripsUIImageAvatarGroupItem", "Lta0/k2;", "tripsUITextAvatarGroupItem", "<init>", "(Ljava/lang/String;Lta0/f;Lta0/i;Lta0/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lta0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lta0/f;", PhoneLaunchActivity.TAG, "Lta0/i;", "b", "()Lta0/i;", "g", "Lta0/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lta0/k2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIAvatarGroupItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIIconAvatarGroupItem tripsUIIconAvatarGroupItem;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIImageAvatarGroupItem tripsUIImageAvatarGroupItem;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUITextAvatarGroupItem tripsUITextAvatarGroupItem;

    public TripsUIAvatarGroupItem(@NotNull String __typename, TripsUIIconAvatarGroupItem tripsUIIconAvatarGroupItem, TripsUIImageAvatarGroupItem tripsUIImageAvatarGroupItem, TripsUITextAvatarGroupItem tripsUITextAvatarGroupItem) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIIconAvatarGroupItem = tripsUIIconAvatarGroupItem;
        this.tripsUIImageAvatarGroupItem = tripsUIImageAvatarGroupItem;
        this.tripsUITextAvatarGroupItem = tripsUITextAvatarGroupItem;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIIconAvatarGroupItem getTripsUIIconAvatarGroupItem() {
        return this.tripsUIIconAvatarGroupItem;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIImageAvatarGroupItem getTripsUIImageAvatarGroupItem() {
        return this.tripsUIImageAvatarGroupItem;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUITextAvatarGroupItem getTripsUITextAvatarGroupItem() {
        return this.tripsUITextAvatarGroupItem;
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
        if (!(other instanceof TripsUIAvatarGroupItem)) {
            return false;
        }
        TripsUIAvatarGroupItem tripsUIAvatarGroupItem = (TripsUIAvatarGroupItem) other;
        return Intrinsics.m123810e(this.__typename, tripsUIAvatarGroupItem.__typename) && Intrinsics.m123810e(this.tripsUIIconAvatarGroupItem, tripsUIAvatarGroupItem.tripsUIIconAvatarGroupItem) && Intrinsics.m123810e(this.tripsUIImageAvatarGroupItem, tripsUIAvatarGroupItem.tripsUIImageAvatarGroupItem) && Intrinsics.m123810e(this.tripsUITextAvatarGroupItem, tripsUIAvatarGroupItem.tripsUITextAvatarGroupItem);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIIconAvatarGroupItem tripsUIIconAvatarGroupItem = this.tripsUIIconAvatarGroupItem;
        int iHashCode2 = (iHashCode + (tripsUIIconAvatarGroupItem == null ? 0 : tripsUIIconAvatarGroupItem.hashCode())) * 31;
        TripsUIImageAvatarGroupItem tripsUIImageAvatarGroupItem = this.tripsUIImageAvatarGroupItem;
        int iHashCode3 = (iHashCode2 + (tripsUIImageAvatarGroupItem == null ? 0 : tripsUIImageAvatarGroupItem.hashCode())) * 31;
        TripsUITextAvatarGroupItem tripsUITextAvatarGroupItem = this.tripsUITextAvatarGroupItem;
        return iHashCode3 + (tripsUITextAvatarGroupItem != null ? tripsUITextAvatarGroupItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIAvatarGroupItem(__typename=" + this.__typename + ", tripsUIIconAvatarGroupItem=" + this.tripsUIIconAvatarGroupItem + ", tripsUIImageAvatarGroupItem=" + this.tripsUIImageAvatarGroupItem + ", tripsUITextAvatarGroupItem=" + this.tripsUITextAvatarGroupItem + ")";
    }
}
