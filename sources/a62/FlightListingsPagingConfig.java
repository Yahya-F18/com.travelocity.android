package a62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PaginationInput;
import md0.b41;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightListingsPagingConfig.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"La62/j;", "", "Lmd0/fm2;", "pagingInput", "Lmd0/b41;", "faresSeparationType", "", "pagingConfigIndex", "<init>", "(Lmd0/fm2;Lmd0/b41;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fm2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/fm2;", "b", "Lmd0/b41;", "()Lmd0/b41;", "I", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingsPagingConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PaginationInput pagingInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final b41 faresSeparationType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int pagingConfigIndex;

    public FlightListingsPagingConfig(PaginationInput paginationInput, b41 b41Var, int i14) {
        this.pagingInput = paginationInput;
        this.faresSeparationType = b41Var;
        this.pagingConfigIndex = i14;
    }

    /* renamed from: a, reason: from getter */
    public final b41 getFaresSeparationType() {
        return this.faresSeparationType;
    }

    /* renamed from: b, reason: from getter */
    public final int getPagingConfigIndex() {
        return this.pagingConfigIndex;
    }

    /* renamed from: c, reason: from getter */
    public final PaginationInput getPagingInput() {
        return this.pagingInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingsPagingConfig)) {
            return false;
        }
        FlightListingsPagingConfig flightListingsPagingConfig = (FlightListingsPagingConfig) other;
        return Intrinsics.m123810e(this.pagingInput, flightListingsPagingConfig.pagingInput) && this.faresSeparationType == flightListingsPagingConfig.faresSeparationType && this.pagingConfigIndex == flightListingsPagingConfig.pagingConfigIndex;
    }

    public int hashCode() {
        PaginationInput paginationInput = this.pagingInput;
        int iHashCode = (paginationInput == null ? 0 : paginationInput.hashCode()) * 31;
        b41 b41Var = this.faresSeparationType;
        return ((iHashCode + (b41Var != null ? b41Var.hashCode() : 0)) * 31) + Integer.hashCode(this.pagingConfigIndex);
    }

    @NotNull
    public String toString() {
        return "FlightListingsPagingConfig(pagingInput=" + this.pagingInput + ", faresSeparationType=" + this.faresSeparationType + ", pagingConfigIndex=" + this.pagingConfigIndex + ")";
    }
}
