package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryCruiseSailingDetailsCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0007R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0016\u0010\u0007R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0004¨\u0006\u001f"}, m122960d2 = {"Lmd0/zv2;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "adultCount", "Lma/w0;", "b", "Lma/w0;", "()Lma/w0;", "cabinExperience", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "cabinType", "d", "childCount", "", "Lmd0/db0;", "e", "children", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "sailingToken", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zv2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryCruiseSailingDetailsCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int adultCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> cabinExperience;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> cabinType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int childCount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CruiseChildInput>> children;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sailingToken;

    /* renamed from: a, reason: from getter */
    public final int getAdultCount() {
        return this.adultCount;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m163622b() {
        return this.cabinExperience;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m163623c() {
        return this.cabinType;
    }

    /* renamed from: d, reason: from getter */
    public final int getChildCount() {
        return this.childCount;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<CruiseChildInput>> m163625e() {
        return this.children;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryCruiseSailingDetailsCriteriaInput)) {
            return false;
        }
        PrimaryCruiseSailingDetailsCriteriaInput primaryCruiseSailingDetailsCriteriaInput = (PrimaryCruiseSailingDetailsCriteriaInput) other;
        return this.adultCount == primaryCruiseSailingDetailsCriteriaInput.adultCount && Intrinsics.m123810e(this.cabinExperience, primaryCruiseSailingDetailsCriteriaInput.cabinExperience) && Intrinsics.m123810e(this.cabinType, primaryCruiseSailingDetailsCriteriaInput.cabinType) && this.childCount == primaryCruiseSailingDetailsCriteriaInput.childCount && Intrinsics.m123810e(this.children, primaryCruiseSailingDetailsCriteriaInput.children) && Intrinsics.m123810e(this.sailingToken, primaryCruiseSailingDetailsCriteriaInput.sailingToken);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSailingToken() {
        return this.sailingToken;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.adultCount) * 31) + this.cabinExperience.hashCode()) * 31) + this.cabinType.hashCode()) * 31) + Integer.hashCode(this.childCount)) * 31) + this.children.hashCode()) * 31) + this.sailingToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryCruiseSailingDetailsCriteriaInput(adultCount=" + this.adultCount + ", cabinExperience=" + this.cabinExperience + ", cabinType=" + this.cabinType + ", childCount=" + this.childCount + ", children=" + this.children + ", sailingToken=" + this.sailingToken + ")";
    }
}
