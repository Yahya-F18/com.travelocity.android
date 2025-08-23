package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUISaveGoogleLocationCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lmd0/gk4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "googleId", "Lmd0/m50;", "b", "Lmd0/m50;", "()Lmd0/m50;", "location", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "name", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gk4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsUISaveGoogleLocationCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String googleId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CoordinatesInput location;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> name;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getGoogleId() {
        return this.googleId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CoordinatesInput getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m150587c() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUISaveGoogleLocationCriteriaInput)) {
            return false;
        }
        TripsUISaveGoogleLocationCriteriaInput tripsUISaveGoogleLocationCriteriaInput = (TripsUISaveGoogleLocationCriteriaInput) other;
        return Intrinsics.m123810e(this.googleId, tripsUISaveGoogleLocationCriteriaInput.googleId) && Intrinsics.m123810e(this.location, tripsUISaveGoogleLocationCriteriaInput.location) && Intrinsics.m123810e(this.name, tripsUISaveGoogleLocationCriteriaInput.name);
    }

    public int hashCode() {
        return (((this.googleId.hashCode() * 31) + this.location.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUISaveGoogleLocationCriteriaInput(googleId=" + this.googleId + ", location=" + this.location + ", name=" + this.name + ")";
    }
}
