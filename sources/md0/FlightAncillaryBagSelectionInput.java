package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightAncillaryBagSelectionInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0007R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, m122960d2 = {"Lmd0/tx0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "availableOptionsCount", "b", "I", "selectedBagIndex", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "selectedBagPrice", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.tx0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightAncillaryBagSelectionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> availableOptionsCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int selectedBagIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Double> selectedBagPrice;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Integer> m158821a() {
        return this.availableOptionsCount;
    }

    /* renamed from: b, reason: from getter */
    public final int getSelectedBagIndex() {
        return this.selectedBagIndex;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Double> m158823c() {
        return this.selectedBagPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightAncillaryBagSelectionInput)) {
            return false;
        }
        FlightAncillaryBagSelectionInput flightAncillaryBagSelectionInput = (FlightAncillaryBagSelectionInput) other;
        return Intrinsics.m123810e(this.availableOptionsCount, flightAncillaryBagSelectionInput.availableOptionsCount) && this.selectedBagIndex == flightAncillaryBagSelectionInput.selectedBagIndex && Intrinsics.m123810e(this.selectedBagPrice, flightAncillaryBagSelectionInput.selectedBagPrice);
    }

    public int hashCode() {
        return (((this.availableOptionsCount.hashCode() * 31) + Integer.hashCode(this.selectedBagIndex)) * 31) + this.selectedBagPrice.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightAncillaryBagSelectionInput(availableOptionsCount=" + this.availableOptionsCount + ", selectedBagIndex=" + this.selectedBagIndex + ", selectedBagPrice=" + this.selectedBagPrice + ")";
    }
}
