package md0;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSortOptionTypeInput.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006 "}, m122960d2 = {"Lmd0/dc1;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "", "Lmd0/r21;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "crossSortOptionList", "Lmd0/s21;", "b", "crossSortOptionType", "Lmd0/ec1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ec1;", "()Lmd0/ec1;", "sortOrder", "Lmd0/fc1;", "d", "Lmd0/fc1;", "()Lmd0/fc1;", ShareLogConstants.SORT_TYPE, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dc1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsSortOptionTypeInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsCrossSortOptionInput>> crossSortOptionList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsCrossSortOptionTypeInput> crossSortOptionType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ec1 sortOrder;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final fc1 sortType;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<FlightsCrossSortOptionInput>> m148784a() {
        return this.crossSortOptionList;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsCrossSortOptionTypeInput> m148785b() {
        return this.crossSortOptionType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ec1 getSortOrder() {
        return this.sortOrder;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final fc1 getSortType() {
        return this.sortType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSortOptionTypeInput)) {
            return false;
        }
        FlightsSortOptionTypeInput flightsSortOptionTypeInput = (FlightsSortOptionTypeInput) other;
        return Intrinsics.m123810e(this.crossSortOptionList, flightsSortOptionTypeInput.crossSortOptionList) && Intrinsics.m123810e(this.crossSortOptionType, flightsSortOptionTypeInput.crossSortOptionType) && this.sortOrder == flightsSortOptionTypeInput.sortOrder && this.sortType == flightsSortOptionTypeInput.sortType;
    }

    public int hashCode() {
        return (((((this.crossSortOptionList.hashCode() * 31) + this.crossSortOptionType.hashCode()) * 31) + this.sortOrder.hashCode()) * 31) + this.sortType.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSortOptionTypeInput(crossSortOptionList=" + this.crossSortOptionList + ", crossSortOptionType=" + this.crossSortOptionType + ", sortOrder=" + this.sortOrder + ", sortType=" + this.sortType + ")";
    }
}
