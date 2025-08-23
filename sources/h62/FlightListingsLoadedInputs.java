package h62;

import a62.FlightListingsPagingConfig;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightListingsQueryInputs.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lh62/b;", "", "Lh62/c;", "queryInputs", "La62/j;", "pagingConfig", "<init>", "(Lh62/c;La62/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh62/c;", "b", "()Lh62/c;", "La62/j;", "()La62/j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h62.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingsLoadedInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightListingsQueryInputs queryInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightListingsPagingConfig pagingConfig;

    public FlightListingsLoadedInputs(@NotNull FlightListingsQueryInputs queryInputs, FlightListingsPagingConfig flightListingsPagingConfig) {
        Intrinsics.checkNotNullParameter(queryInputs, "queryInputs");
        this.queryInputs = queryInputs;
        this.pagingConfig = flightListingsPagingConfig;
    }

    /* renamed from: a, reason: from getter */
    public final FlightListingsPagingConfig getPagingConfig() {
        return this.pagingConfig;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightListingsQueryInputs getQueryInputs() {
        return this.queryInputs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingsLoadedInputs)) {
            return false;
        }
        FlightListingsLoadedInputs flightListingsLoadedInputs = (FlightListingsLoadedInputs) other;
        return Intrinsics.m123810e(this.queryInputs, flightListingsLoadedInputs.queryInputs) && Intrinsics.m123810e(this.pagingConfig, flightListingsLoadedInputs.pagingConfig);
    }

    public int hashCode() {
        int iHashCode = this.queryInputs.hashCode() * 31;
        FlightListingsPagingConfig flightListingsPagingConfig = this.pagingConfig;
        return iHashCode + (flightListingsPagingConfig == null ? 0 : flightListingsPagingConfig.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightListingsLoadedInputs(queryInputs=" + this.queryInputs + ", pagingConfig=" + this.pagingConfig + ")";
    }
}
