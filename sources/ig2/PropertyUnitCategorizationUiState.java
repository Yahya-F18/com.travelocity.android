package ig2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oh2.PillFilterState;
import org.jetbrains.annotations.NotNull;
import sy.PropertyUnitCategorization;

/* compiled from: PropertyUnitCategorizationViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010\u000f¨\u0006#"}, m122960d2 = {"Lig2/z6;", "", "", "Lsy/np$b;", "filteredCategorizedListings", "Loh2/b;", "pillFilterState", "", "showMoreRooms", "showListingsToggle", "", "listingsToggleLabel", "<init>", "(Ljava/util/List;Loh2/b;ZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Loh2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loh2/b;", "Z", "getShowMoreRooms", "()Z", "d", "e", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.z6, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyUnitCategorizationUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PropertyUnitCategorization.CategorizedListing> filteredCategorizedListings;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PillFilterState pillFilterState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showMoreRooms;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showListingsToggle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String listingsToggleLabel;

    public PropertyUnitCategorizationUiState(@NotNull List<PropertyUnitCategorization.CategorizedListing> filteredCategorizedListings, @NotNull PillFilterState pillFilterState, boolean z14, boolean z15, @NotNull String listingsToggleLabel) {
        Intrinsics.checkNotNullParameter(filteredCategorizedListings, "filteredCategorizedListings");
        Intrinsics.checkNotNullParameter(pillFilterState, "pillFilterState");
        Intrinsics.checkNotNullParameter(listingsToggleLabel, "listingsToggleLabel");
        this.filteredCategorizedListings = filteredCategorizedListings;
        this.pillFilterState = pillFilterState;
        this.showMoreRooms = z14;
        this.showListingsToggle = z15;
        this.listingsToggleLabel = listingsToggleLabel;
    }

    @NotNull
    /* renamed from: a */
    public final List<PropertyUnitCategorization.CategorizedListing> m102787a() {
        return this.filteredCategorizedListings;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getListingsToggleLabel() {
        return this.listingsToggleLabel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PillFilterState getPillFilterState() {
        return this.pillFilterState;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowListingsToggle() {
        return this.showListingsToggle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyUnitCategorizationUiState)) {
            return false;
        }
        PropertyUnitCategorizationUiState propertyUnitCategorizationUiState = (PropertyUnitCategorizationUiState) other;
        return Intrinsics.m123810e(this.filteredCategorizedListings, propertyUnitCategorizationUiState.filteredCategorizedListings) && Intrinsics.m123810e(this.pillFilterState, propertyUnitCategorizationUiState.pillFilterState) && this.showMoreRooms == propertyUnitCategorizationUiState.showMoreRooms && this.showListingsToggle == propertyUnitCategorizationUiState.showListingsToggle && Intrinsics.m123810e(this.listingsToggleLabel, propertyUnitCategorizationUiState.listingsToggleLabel);
    }

    public int hashCode() {
        return (((((((this.filteredCategorizedListings.hashCode() * 31) + this.pillFilterState.hashCode()) * 31) + Boolean.hashCode(this.showMoreRooms)) * 31) + Boolean.hashCode(this.showListingsToggle)) * 31) + this.listingsToggleLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyUnitCategorizationUiState(filteredCategorizedListings=" + this.filteredCategorizedListings + ", pillFilterState=" + this.pillFilterState + ", showMoreRooms=" + this.showMoreRooms + ", showListingsToggle=" + this.showListingsToggle + ", listingsToggleLabel=" + this.listingsToggleLabel + ")";
    }
}
