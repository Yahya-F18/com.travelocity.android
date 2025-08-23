package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCrossSortOptionTypeInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lmd0/s21;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lmd0/r21;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "crossSortOption", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.s21, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsCrossSortOptionTypeInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsCrossSortOptionInput> crossSortOption;

    @NotNull
    /* renamed from: a */
    public final List<FlightsCrossSortOptionInput> m157095a() {
        return this.crossSortOption;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsCrossSortOptionTypeInput) && Intrinsics.m123810e(this.crossSortOption, ((FlightsCrossSortOptionTypeInput) other).crossSortOption);
    }

    public int hashCode() {
        return this.crossSortOption.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsCrossSortOptionTypeInput(crossSortOption=" + this.crossSortOption + ")";
    }
}
