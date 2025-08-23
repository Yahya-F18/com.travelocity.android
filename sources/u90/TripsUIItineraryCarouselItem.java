package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItineraryCarouselItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lu90/s3;", "Lma/m0;", "", "__typename", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lu90/a4;", "tripsUIItineraryExploreMoreItem", "Lu90/l5;", "tripsUIItinerarySavedItem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lu90/a4;Lu90/l5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lu90/a4;", "b", "()Lu90/a4;", "g", "Lu90/l5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lu90/l5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.s3, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryCarouselItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIItinerarySavedItem tripsUIItinerarySavedItem;

    public TripsUIItineraryCarouselItem(@NotNull String __typename, @NotNull String identifier, TripsUIItineraryExploreMoreItem c75093a4, TripsUIItinerarySavedItem c75183l5) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.__typename = __typename;
        this.identifier = identifier;
        this.tripsUIItineraryExploreMoreItem = c75093a4;
        this.tripsUIItinerarySavedItem = c75183l5;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIItineraryExploreMoreItem getTripsUIItineraryExploreMoreItem() {
        return this.tripsUIItineraryExploreMoreItem;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIItinerarySavedItem getTripsUIItinerarySavedItem() {
        return this.tripsUIItinerarySavedItem;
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
        if (!(other instanceof TripsUIItineraryCarouselItem)) {
            return false;
        }
        TripsUIItineraryCarouselItem tripsUIItineraryCarouselItem = (TripsUIItineraryCarouselItem) other;
        return Intrinsics.m123810e(this.__typename, tripsUIItineraryCarouselItem.__typename) && Intrinsics.m123810e(this.identifier, tripsUIItineraryCarouselItem.identifier) && Intrinsics.m123810e(this.tripsUIItineraryExploreMoreItem, tripsUIItineraryCarouselItem.tripsUIItineraryExploreMoreItem) && Intrinsics.m123810e(this.tripsUIItinerarySavedItem, tripsUIItineraryCarouselItem.tripsUIItinerarySavedItem);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.identifier.hashCode()) * 31;
        TripsUIItineraryExploreMoreItem c75093a4 = this.tripsUIItineraryExploreMoreItem;
        int iHashCode2 = (iHashCode + (c75093a4 == null ? 0 : c75093a4.hashCode())) * 31;
        TripsUIItinerarySavedItem c75183l5 = this.tripsUIItinerarySavedItem;
        return iHashCode2 + (c75183l5 != null ? c75183l5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryCarouselItem(__typename=" + this.__typename + ", identifier=" + this.identifier + ", tripsUIItineraryExploreMoreItem=" + this.tripsUIItineraryExploreMoreItem + ", tripsUIItinerarySavedItem=" + this.tripsUIItinerarySavedItem + ")";
    }
}
