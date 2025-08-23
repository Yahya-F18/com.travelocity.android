package com.expedia.bookings.data.hotels;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaceDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/SpaceDetails;", "", "heading", "", "floorPlan", "Lcom/expedia/bookings/data/hotels/FloorPlan;", "spaces", "", "Lcom/expedia/bookings/data/hotels/Space;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/FloorPlan;Ljava/util/List;Ljava/util/List;)V", "getHeading", "()Ljava/lang/String;", "getFloorPlan", "()Lcom/expedia/bookings/data/hotels/FloorPlan;", "getSpaces", "()Ljava/util/List;", "getSummary", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SpaceDetails {
    private final FloorPlan floorPlan;
    private final String heading;
    private final List<Space> spaces;
    private final List<String> summary;

    public SpaceDetails(String str, FloorPlan floorPlan, List<Space> list, List<String> list2) {
        this.heading = str;
        this.floorPlan = floorPlan;
        this.spaces = list;
        this.summary = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpaceDetails copy$default(SpaceDetails spaceDetails, String str, FloorPlan floorPlan, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = spaceDetails.heading;
        }
        if ((i14 & 2) != 0) {
            floorPlan = spaceDetails.floorPlan;
        }
        if ((i14 & 4) != 0) {
            list = spaceDetails.spaces;
        }
        if ((i14 & 8) != 0) {
            list2 = spaceDetails.summary;
        }
        return spaceDetails.copy(str, floorPlan, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final FloorPlan getFloorPlan() {
        return this.floorPlan;
    }

    public final List<Space> component3() {
        return this.spaces;
    }

    public final List<String> component4() {
        return this.summary;
    }

    @NotNull
    public final SpaceDetails copy(String heading, FloorPlan floorPlan, List<Space> spaces, List<String> summary) {
        return new SpaceDetails(heading, floorPlan, spaces, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpaceDetails)) {
            return false;
        }
        SpaceDetails spaceDetails = (SpaceDetails) other;
        return Intrinsics.m123810e(this.heading, spaceDetails.heading) && Intrinsics.m123810e(this.floorPlan, spaceDetails.floorPlan) && Intrinsics.m123810e(this.spaces, spaceDetails.spaces) && Intrinsics.m123810e(this.summary, spaceDetails.summary);
    }

    public final FloorPlan getFloorPlan() {
        return this.floorPlan;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final List<Space> getSpaces() {
        return this.spaces;
    }

    public final List<String> getSummary() {
        return this.summary;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FloorPlan floorPlan = this.floorPlan;
        int iHashCode2 = (iHashCode + (floorPlan == null ? 0 : floorPlan.hashCode())) * 31;
        List<Space> list = this.spaces;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.summary;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SpaceDetails(heading=" + this.heading + ", floorPlan=" + this.floorPlan + ", spaces=" + this.spaces + ", summary=" + this.summary + ")";
    }
}
