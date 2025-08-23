package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUISavePointOfInterestCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0019"}, m122960d2 = {"Lmd0/nk4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "Lmd0/m50;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "location", "b", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "propertyId", "d", "Ljava/lang/String;", "regionId", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.nk4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsUISavePointOfInterestCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> location;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> propertyId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String regionId;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<CoordinatesInput> m154458a() {
        return this.location;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m154459b() {
        return this.name;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m154460c() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUISavePointOfInterestCriteriaInput)) {
            return false;
        }
        TripsUISavePointOfInterestCriteriaInput tripsUISavePointOfInterestCriteriaInput = (TripsUISavePointOfInterestCriteriaInput) other;
        return Intrinsics.m123810e(this.location, tripsUISavePointOfInterestCriteriaInput.location) && Intrinsics.m123810e(this.name, tripsUISavePointOfInterestCriteriaInput.name) && Intrinsics.m123810e(this.propertyId, tripsUISavePointOfInterestCriteriaInput.propertyId) && Intrinsics.m123810e(this.regionId, tripsUISavePointOfInterestCriteriaInput.regionId);
    }

    public int hashCode() {
        return (((((this.location.hashCode() * 31) + this.name.hashCode()) * 31) + this.propertyId.hashCode()) * 31) + this.regionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUISavePointOfInterestCriteriaInput(location=" + this.location + ", name=" + this.name + ", propertyId=" + this.propertyId + ", regionId=" + this.regionId + ")";
    }
}
