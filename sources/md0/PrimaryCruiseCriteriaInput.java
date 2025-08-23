package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryCruiseCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001bR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u001b¨\u0006!"}, m122960d2 = {"Lmd0/yv2;", "", "Lma/w0;", "", "adultCount", "childCount", "", "Lmd0/db0;", "children", "Lmd0/lc0;", "departureDateRange", "", "destinations", "Lmd0/eb0;", "durationRange", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.yv2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryCruiseCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> adultCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> childCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CruiseChildInput>> children;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateRangeInput> departureDateRange;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> destinations;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CruiseDurationRangeInput> durationRange;

    public PrimaryCruiseCriteriaInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Integer> m163075a() {
        return this.adultCount;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Integer> m163076b() {
        return this.childCount;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<CruiseChildInput>> m163077c() {
        return this.children;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<DateRangeInput> m163078d() {
        return this.departureDateRange;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<String>> m163079e() {
        return this.destinations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryCruiseCriteriaInput)) {
            return false;
        }
        PrimaryCruiseCriteriaInput primaryCruiseCriteriaInput = (PrimaryCruiseCriteriaInput) other;
        return Intrinsics.m123810e(this.adultCount, primaryCruiseCriteriaInput.adultCount) && Intrinsics.m123810e(this.childCount, primaryCruiseCriteriaInput.childCount) && Intrinsics.m123810e(this.children, primaryCruiseCriteriaInput.children) && Intrinsics.m123810e(this.departureDateRange, primaryCruiseCriteriaInput.departureDateRange) && Intrinsics.m123810e(this.destinations, primaryCruiseCriteriaInput.destinations) && Intrinsics.m123810e(this.durationRange, primaryCruiseCriteriaInput.durationRange);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<CruiseDurationRangeInput> m163080f() {
        return this.durationRange;
    }

    public int hashCode() {
        return (((((((((this.adultCount.hashCode() * 31) + this.childCount.hashCode()) * 31) + this.children.hashCode()) * 31) + this.departureDateRange.hashCode()) * 31) + this.destinations.hashCode()) * 31) + this.durationRange.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryCruiseCriteriaInput(adultCount=" + this.adultCount + ", childCount=" + this.childCount + ", children=" + this.children + ", departureDateRange=" + this.departureDateRange + ", destinations=" + this.destinations + ", durationRange=" + this.durationRange + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrimaryCruiseCriteriaInput(@NotNull AbstractC46506w0<Integer> adultCount, @NotNull AbstractC46506w0<Integer> childCount, @NotNull AbstractC46506w0<? extends List<CruiseChildInput>> children, @NotNull AbstractC46506w0<DateRangeInput> departureDateRange, @NotNull AbstractC46506w0<? extends List<String>> destinations, @NotNull AbstractC46506w0<CruiseDurationRangeInput> durationRange) {
        Intrinsics.checkNotNullParameter(adultCount, "adultCount");
        Intrinsics.checkNotNullParameter(childCount, "childCount");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(departureDateRange, "departureDateRange");
        Intrinsics.checkNotNullParameter(destinations, "destinations");
        Intrinsics.checkNotNullParameter(durationRange, "durationRange");
        this.adultCount = adultCount;
        this.childCount = childCount;
        this.children = children;
        this.departureDateRange = departureDateRange;
        this.destinations = destinations;
        this.durationRange = durationRange;
    }

    public /* synthetic */ PrimaryCruiseCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
