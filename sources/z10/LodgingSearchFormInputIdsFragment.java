package z10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormInputIdsFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001e"}, m122960d2 = {"Lz10/d0;", "Lma/m0;", "", "dateRangeInputId", "destinationInputId", "", "shoppingSearchCriteriaIds", "travelerSelectorId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z10.d0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingSearchFormInputIdsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateRangeInputId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String destinationInputId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> shoppingSearchCriteriaIds;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelerSelectorId;

    public LodgingSearchFormInputIdsFragment(@NotNull String dateRangeInputId, @NotNull String destinationInputId, List<String> list, @NotNull String travelerSelectorId) {
        Intrinsics.checkNotNullParameter(dateRangeInputId, "dateRangeInputId");
        Intrinsics.checkNotNullParameter(destinationInputId, "destinationInputId");
        Intrinsics.checkNotNullParameter(travelerSelectorId, "travelerSelectorId");
        this.dateRangeInputId = dateRangeInputId;
        this.destinationInputId = destinationInputId;
        this.shoppingSearchCriteriaIds = list;
        this.travelerSelectorId = travelerSelectorId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDateRangeInputId() {
        return this.dateRangeInputId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDestinationInputId() {
        return this.destinationInputId;
    }

    /* renamed from: c */
    public final List<String> m271282c() {
        return this.shoppingSearchCriteriaIds;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTravelerSelectorId() {
        return this.travelerSelectorId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingSearchFormInputIdsFragment)) {
            return false;
        }
        LodgingSearchFormInputIdsFragment lodgingSearchFormInputIdsFragment = (LodgingSearchFormInputIdsFragment) other;
        return Intrinsics.m123810e(this.dateRangeInputId, lodgingSearchFormInputIdsFragment.dateRangeInputId) && Intrinsics.m123810e(this.destinationInputId, lodgingSearchFormInputIdsFragment.destinationInputId) && Intrinsics.m123810e(this.shoppingSearchCriteriaIds, lodgingSearchFormInputIdsFragment.shoppingSearchCriteriaIds) && Intrinsics.m123810e(this.travelerSelectorId, lodgingSearchFormInputIdsFragment.travelerSelectorId);
    }

    public int hashCode() {
        int iHashCode = ((this.dateRangeInputId.hashCode() * 31) + this.destinationInputId.hashCode()) * 31;
        List<String> list = this.shoppingSearchCriteriaIds;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.travelerSelectorId.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingSearchFormInputIdsFragment(dateRangeInputId=" + this.dateRangeInputId + ", destinationInputId=" + this.destinationInputId + ", shoppingSearchCriteriaIds=" + this.shoppingSearchCriteriaIds + ", travelerSelectorId=" + this.travelerSelectorId + ")";
    }
}
