package kb2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.SavedTripSummarySection;

/* compiled from: TripsSaveCohesionSheetViewData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lkb2/b0;", "", "", "Ls30/p0$b;", "headingGroup", "Lkb2/k;", "primaryButton", "Lkb2/c1;", "thumbnail", "Lkb2/e0;", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/util/List;Lkb2/k;Lkb2/c1;Lkb2/e0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lkb2/k;", "()Lkb2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkb2/c1;", "()Lkb2/c1;", "d", "Lkb2/e0;", "getAccessibility", "()Lkb2/e0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.b0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SavedTripSummarySectionViewData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SavedTripSummarySection.HeadingGroup> headingGroup;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DescriptiveSheetButton primaryButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TripsImageVM thumbnail;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SummaryAccessibility accessibility;

    public SavedTripSummarySectionViewData(@NotNull List<SavedTripSummarySection.HeadingGroup> headingGroup, DescriptiveSheetButton descriptiveSheetButton, TripsImageVM tripsImageVM, SummaryAccessibility summaryAccessibility) {
        Intrinsics.checkNotNullParameter(headingGroup, "headingGroup");
        this.headingGroup = headingGroup;
        this.primaryButton = descriptiveSheetButton;
        this.thumbnail = tripsImageVM;
        this.accessibility = summaryAccessibility;
    }

    @NotNull
    /* renamed from: a */
    public final List<SavedTripSummarySection.HeadingGroup> m116603a() {
        return this.headingGroup;
    }

    /* renamed from: b, reason: from getter */
    public final DescriptiveSheetButton getPrimaryButton() {
        return this.primaryButton;
    }

    /* renamed from: c, reason: from getter */
    public final TripsImageVM getThumbnail() {
        return this.thumbnail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedTripSummarySectionViewData)) {
            return false;
        }
        SavedTripSummarySectionViewData savedTripSummarySectionViewData = (SavedTripSummarySectionViewData) other;
        return Intrinsics.m123810e(this.headingGroup, savedTripSummarySectionViewData.headingGroup) && Intrinsics.m123810e(this.primaryButton, savedTripSummarySectionViewData.primaryButton) && Intrinsics.m123810e(this.thumbnail, savedTripSummarySectionViewData.thumbnail) && Intrinsics.m123810e(this.accessibility, savedTripSummarySectionViewData.accessibility);
    }

    public int hashCode() {
        int iHashCode = this.headingGroup.hashCode() * 31;
        DescriptiveSheetButton descriptiveSheetButton = this.primaryButton;
        int iHashCode2 = (iHashCode + (descriptiveSheetButton == null ? 0 : descriptiveSheetButton.hashCode())) * 31;
        TripsImageVM tripsImageVM = this.thumbnail;
        int iHashCode3 = (iHashCode2 + (tripsImageVM == null ? 0 : tripsImageVM.hashCode())) * 31;
        SummaryAccessibility summaryAccessibility = this.accessibility;
        return iHashCode3 + (summaryAccessibility != null ? summaryAccessibility.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SavedTripSummarySectionViewData(headingGroup=" + this.headingGroup + ", primaryButton=" + this.primaryButton + ", thumbnail=" + this.thumbnail + ", accessibility=" + this.accessibility + ")";
    }
}
