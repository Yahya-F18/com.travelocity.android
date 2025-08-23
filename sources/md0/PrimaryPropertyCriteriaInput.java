package md0;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryPropertyCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJN\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lmd0/lw2;", "", "Lma/w0;", "Lmd0/k03;", "dateRange", "Lmd0/af0;", "destination", "Lmd0/qx0;", "flexSearchCriteria", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "<init>", "(Lma/w0;Lmd0/af0;Lma/w0;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lmd0/af0;Lma/w0;Ljava/util/List;)Lmd0/lw2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "Lmd0/af0;", "d", "()Lmd0/af0;", "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lw2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryPropertyCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyDateRangeInput> dateRange;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DestinationInput destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlexibleSearchCriteriaInput> flexSearchCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RoomInput> rooms;

    public PrimaryPropertyCriteriaInput(@NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<FlexibleSearchCriteriaInput> flexSearchCriteria, @NotNull List<RoomInput> rooms) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(flexSearchCriteria, "flexSearchCriteria");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.dateRange = dateRange;
        this.destination = destination;
        this.flexSearchCriteria = flexSearchCriteria;
        this.rooms = rooms;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ PrimaryPropertyCriteriaInput m153513b(PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput, AbstractC46506w0 abstractC46506w0, DestinationInput af0Var, AbstractC46506w0 abstractC46506w02, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = primaryPropertyCriteriaInput.dateRange;
        }
        if ((i14 & 2) != 0) {
            af0Var = primaryPropertyCriteriaInput.destination;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = primaryPropertyCriteriaInput.flexSearchCriteria;
        }
        if ((i14 & 8) != 0) {
            list = primaryPropertyCriteriaInput.rooms;
        }
        return primaryPropertyCriteriaInput.m153514a(abstractC46506w0, af0Var, abstractC46506w02, list);
    }

    @NotNull
    /* renamed from: a */
    public final PrimaryPropertyCriteriaInput m153514a(@NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull DestinationInput destination, @NotNull AbstractC46506w0<FlexibleSearchCriteriaInput> flexSearchCriteria, @NotNull List<RoomInput> rooms) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(flexSearchCriteria, "flexSearchCriteria");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new PrimaryPropertyCriteriaInput(dateRange, destination, flexSearchCriteria, rooms);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PropertyDateRangeInput> m153515c() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DestinationInput getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<FlexibleSearchCriteriaInput> m153517e() {
        return this.flexSearchCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryPropertyCriteriaInput)) {
            return false;
        }
        PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput = (PrimaryPropertyCriteriaInput) other;
        return Intrinsics.m123810e(this.dateRange, primaryPropertyCriteriaInput.dateRange) && Intrinsics.m123810e(this.destination, primaryPropertyCriteriaInput.destination) && Intrinsics.m123810e(this.flexSearchCriteria, primaryPropertyCriteriaInput.flexSearchCriteria) && Intrinsics.m123810e(this.rooms, primaryPropertyCriteriaInput.rooms);
    }

    @NotNull
    /* renamed from: f */
    public final List<RoomInput> m153518f() {
        return this.rooms;
    }

    public int hashCode() {
        return (((((this.dateRange.hashCode() * 31) + this.destination.hashCode()) * 31) + this.flexSearchCriteria.hashCode()) * 31) + this.rooms.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryPropertyCriteriaInput(dateRange=" + this.dateRange + ", destination=" + this.destination + ", flexSearchCriteria=" + this.flexSearchCriteria + ", rooms=" + this.rooms + ")";
    }

    public /* synthetic */ PrimaryPropertyCriteriaInput(AbstractC46506w0 abstractC46506w0, DestinationInput af0Var, AbstractC46506w0 abstractC46506w02, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, af0Var, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, list);
    }
}
