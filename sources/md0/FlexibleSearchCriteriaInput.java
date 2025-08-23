package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexibleSearchCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001bR%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u001b¨\u0006!"}, m122960d2 = {"Lmd0/qx0;", "", "Lma/w0;", "", "Lmd0/ic0;", ShoppingDeeplinkValues.PARAMS_FLEXIBILITY, "", "flexibleSearchMonths", "", ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT, "Lmd0/rx0;", "flexibleSearchTripDurationType", "numFlexibleDays", "Lmd0/lc0;", ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES, "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qx0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlexibleSearchCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<DatePeriodInput>> flexibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Integer>> flexibleSearchMonths;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> flexibleSearchRequirement;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<rx0> flexibleSearchTripDurationType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> numFlexibleDays;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<DateRangeInput>> searchRange;

    public FlexibleSearchCriteriaInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<DatePeriodInput>> m156457a() {
        return this.flexibility;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<Integer>> m156458b() {
        return this.flexibleSearchMonths;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m156459c() {
        return this.flexibleSearchRequirement;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<rx0> m156460d() {
        return this.flexibleSearchTripDurationType;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Integer> m156461e() {
        return this.numFlexibleDays;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexibleSearchCriteriaInput)) {
            return false;
        }
        FlexibleSearchCriteriaInput flexibleSearchCriteriaInput = (FlexibleSearchCriteriaInput) other;
        return Intrinsics.m123810e(this.flexibility, flexibleSearchCriteriaInput.flexibility) && Intrinsics.m123810e(this.flexibleSearchMonths, flexibleSearchCriteriaInput.flexibleSearchMonths) && Intrinsics.m123810e(this.flexibleSearchRequirement, flexibleSearchCriteriaInput.flexibleSearchRequirement) && Intrinsics.m123810e(this.flexibleSearchTripDurationType, flexibleSearchCriteriaInput.flexibleSearchTripDurationType) && Intrinsics.m123810e(this.numFlexibleDays, flexibleSearchCriteriaInput.numFlexibleDays) && Intrinsics.m123810e(this.searchRange, flexibleSearchCriteriaInput.searchRange);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<DateRangeInput>> m156462f() {
        return this.searchRange;
    }

    public int hashCode() {
        return (((((((((this.flexibility.hashCode() * 31) + this.flexibleSearchMonths.hashCode()) * 31) + this.flexibleSearchRequirement.hashCode()) * 31) + this.flexibleSearchTripDurationType.hashCode()) * 31) + this.numFlexibleDays.hashCode()) * 31) + this.searchRange.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlexibleSearchCriteriaInput(flexibility=" + this.flexibility + ", flexibleSearchMonths=" + this.flexibleSearchMonths + ", flexibleSearchRequirement=" + this.flexibleSearchRequirement + ", flexibleSearchTripDurationType=" + this.flexibleSearchTripDurationType + ", numFlexibleDays=" + this.numFlexibleDays + ", searchRange=" + this.searchRange + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlexibleSearchCriteriaInput(@NotNull AbstractC46506w0<? extends List<DatePeriodInput>> flexibility, @NotNull AbstractC46506w0<? extends List<Integer>> flexibleSearchMonths, @NotNull AbstractC46506w0<? extends List<String>> flexibleSearchRequirement, @NotNull AbstractC46506w0<? extends rx0> flexibleSearchTripDurationType, @NotNull AbstractC46506w0<Integer> numFlexibleDays, @NotNull AbstractC46506w0<? extends List<DateRangeInput>> searchRange) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        Intrinsics.checkNotNullParameter(flexibleSearchMonths, "flexibleSearchMonths");
        Intrinsics.checkNotNullParameter(flexibleSearchRequirement, "flexibleSearchRequirement");
        Intrinsics.checkNotNullParameter(flexibleSearchTripDurationType, "flexibleSearchTripDurationType");
        Intrinsics.checkNotNullParameter(numFlexibleDays, "numFlexibleDays");
        Intrinsics.checkNotNullParameter(searchRange, "searchRange");
        this.flexibility = flexibility;
        this.flexibleSearchMonths = flexibleSearchMonths;
        this.flexibleSearchRequirement = flexibleSearchRequirement;
        this.flexibleSearchTripDurationType = flexibleSearchTripDurationType;
        this.numFlexibleDays = numFlexibleDays;
        this.searchRange = searchRange;
    }

    public /* synthetic */ FlexibleSearchCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
