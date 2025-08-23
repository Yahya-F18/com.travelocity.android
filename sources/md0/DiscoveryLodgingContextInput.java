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

/* compiled from: DiscoveryLodgingContextInput.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001cR%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001c¨\u0006\""}, m122960d2 = {"Lmd0/fi0;", "", "Lma/w0;", "Lmd0/fc0;", "checkin", "checkout", "Lmd0/vh0;", "discoveryFlexFilters", "", "propertyId", "", "Lmd0/ui0;", ShareLogConstants.ROOMS, "Lmd0/ge3;", "searchCriteria", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.fi0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DiscoveryLodgingContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> checkin;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> checkout;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DiscoveryFlexFiltersInput> discoveryFlexFilters;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> propertyId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<DiscoveryRoomInput>> rooms;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria;

    public DiscoveryLodgingContextInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<DateInput> m149991a() {
        return this.checkin;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<DateInput> m149992b() {
        return this.checkout;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DiscoveryFlexFiltersInput> m149993c() {
        return this.discoveryFlexFilters;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m149994d() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<DiscoveryRoomInput>> m149995e() {
        return this.rooms;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryLodgingContextInput)) {
            return false;
        }
        DiscoveryLodgingContextInput discoveryLodgingContextInput = (DiscoveryLodgingContextInput) other;
        return Intrinsics.m123810e(this.checkin, discoveryLodgingContextInput.checkin) && Intrinsics.m123810e(this.checkout, discoveryLodgingContextInput.checkout) && Intrinsics.m123810e(this.discoveryFlexFilters, discoveryLodgingContextInput.discoveryFlexFilters) && Intrinsics.m123810e(this.propertyId, discoveryLodgingContextInput.propertyId) && Intrinsics.m123810e(this.rooms, discoveryLodgingContextInput.rooms) && Intrinsics.m123810e(this.searchCriteria, discoveryLodgingContextInput.searchCriteria);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m149996f() {
        return this.searchCriteria;
    }

    public int hashCode() {
        return (((((((((this.checkin.hashCode() * 31) + this.checkout.hashCode()) * 31) + this.discoveryFlexFilters.hashCode()) * 31) + this.propertyId.hashCode()) * 31) + this.rooms.hashCode()) * 31) + this.searchCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoveryLodgingContextInput(checkin=" + this.checkin + ", checkout=" + this.checkout + ", discoveryFlexFilters=" + this.discoveryFlexFilters + ", propertyId=" + this.propertyId + ", rooms=" + this.rooms + ", searchCriteria=" + this.searchCriteria + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryLodgingContextInput(@NotNull AbstractC46506w0<DateInput> checkin, @NotNull AbstractC46506w0<DateInput> checkout, @NotNull AbstractC46506w0<DiscoveryFlexFiltersInput> discoveryFlexFilters, @NotNull AbstractC46506w0<String> propertyId, @NotNull AbstractC46506w0<? extends List<DiscoveryRoomInput>> rooms, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria) {
        Intrinsics.checkNotNullParameter(checkin, "checkin");
        Intrinsics.checkNotNullParameter(checkout, "checkout");
        Intrinsics.checkNotNullParameter(discoveryFlexFilters, "discoveryFlexFilters");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        this.checkin = checkin;
        this.checkout = checkout;
        this.discoveryFlexFilters = discoveryFlexFilters;
        this.propertyId = propertyId;
        this.rooms = rooms;
        this.searchCriteria = searchCriteria;
    }

    public /* synthetic */ DiscoveryLodgingContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
